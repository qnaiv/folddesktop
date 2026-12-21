package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.Toast;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Hardware-key "E-Ink mode" toggle, in the spirit of TCL's NXTPAPER key.
 *
 * The Razr Fold's AI key (Moto AI) is caught through MinimalSleepService's key-event filter
 * (AccessibilityService.onKeyEvent). Motorola does not document the key's code, so the key is
 * learned on the phone: arm learning in MinimalOptionsActivity, press the AI key once, and the
 * code is stored. A single press then makes the whole phone E-Ink-like (system grayscale, no
 * animations, 60 Hz, and optionally a warm tint, high-contrast text and an E-Ink launcher theme),
 * and the next press puts every changed setting back to its earlier value. The system changes need
 * WRITE_SECURE_SETTINGS, granted once with adb (on the phone itself via wireless debugging):
 *   adb shell pm grant com.qnaiv.folddesktop android.permission.WRITE_SECURE_SETTINGS
 */
public final class AiKeyToggle {

    private static final String TAG = "AiKeyToggle";
    private static final String PREFS = "minimal_opts";

    private static final String KEY_ENABLED = "ai_key_eink_enabled";
    private static final String KEY_CODE = "ai_key_code";
    private static final String KEY_SCAN = "ai_key_scan";
    private static final String KEY_TARGET_THEME = "ai_eink_launcher_theme";
    private static final String KEY_PREV_THEME = "ai_key_prev_theme";
    private static final String KEY_ACTIVE = "ai_eink_active";
    private static final String KEY_THEME_APPLIED = "ai_eink_theme_applied";
    private static final String KEY_SAVED_KEYS = "ai_eink_saved_keys";
    private static final String NULL_MARK = "\u0000null";
    private static final String KEY_LAST_SEEN = "ai_key_last_seen";

    /** Launcher themes that count as "E-Ink mode". */
    public static final String THEME_EINK2 = "eink2";
    public static final String THEME_EPAPER = "epaper";
    public static final String THEME_NONE = "none";
    private static final String THEME_FALLBACK = "kinari";

    private static final String SECURE_DALT_ENABLED = "accessibility_display_daltonizer_enabled";
    private static final String SECURE_DALT_MODE = "accessibility_display_daltonizer";
    /** AccessibilityManager.DALTONIZER_SIMULATE_MONOCHROMACY */
    private static final int DALT_MONOCHROMACY = 0;

    private static final Handler HANDLER = new Handler(Looper.getMainLooper());

    /** True while the next key press should be stored as the AI key. */
    private static volatile boolean learning;
    /** Key code of the press being consumed, so its ACTION_UP is consumed too. */
    private static volatile int swallowing = Integer.MIN_VALUE;

    private AiKeyToggle() {}

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    // ---- settings -------------------------------------------------------------------------

    public static boolean isEnabled(Context ctx) {
        return prefs(ctx).getBoolean(KEY_ENABLED, false);
    }

    public static void setEnabled(Context ctx, boolean enabled) {
        prefs(ctx).edit().putBoolean(KEY_ENABLED, enabled).apply();
        MinimalSleepService.refreshConfig();
    }

    public static boolean hasLearnedKey(Context ctx) {
        return prefs(ctx).contains(KEY_CODE);
    }

    public static String learnedKeyLabel(Context ctx) {
        SharedPreferences sp = prefs(ctx);
        if (!sp.contains(KEY_CODE)) return "未登録";
        return describe(sp.getInt(KEY_CODE, 0), sp.getInt(KEY_SCAN, 0));
    }

    public static String lastSeenLabel(Context ctx) {
        return prefs(ctx).getString(KEY_LAST_SEEN, "");
    }

    public static void clearLearnedKey(Context ctx) {
        prefs(ctx).edit().remove(KEY_CODE).remove(KEY_SCAN).apply();
    }

    public static void startLearning(Context ctx) {
        learning = true;
        MinimalSleepService.refreshConfig();
        HANDLER.removeCallbacks(STOP_LEARNING);
        HANDLER.postDelayed(STOP_LEARNING, 30_000L);
    }

    public static boolean isLearning() {
        return learning;
    }

    private static final Runnable STOP_LEARNING = () -> learning = false;

    public static final String OPT_GRAYSCALE = "grayscale";
    public static final String OPT_NO_ANIM = "no_anim";
    public static final String OPT_60HZ = "hz60";
    public static final String OPT_WARM = "warm";
    public static final String OPT_BOLD_TEXT = "bold_text";

    /** Grayscale, no animations and 60 Hz are on unless turned off; warm tint and bold text are off. */
    public static boolean isOptionOn(Context ctx, String opt) {
        boolean def = OPT_GRAYSCALE.equals(opt) || OPT_NO_ANIM.equals(opt) || OPT_60HZ.equals(opt);
        return prefs(ctx).getBoolean("ai_opt_" + opt, def);
    }

    public static void setOption(Context ctx, String opt, boolean on) {
        prefs(ctx).edit().putBoolean("ai_opt_" + opt, on).apply();
    }

    /** Launcher theme used in E-Ink mode: none (default), eink2 or epaper. */
    public static String getLauncherTheme(Context ctx) {
        String t = prefs(ctx).getString(KEY_TARGET_THEME, THEME_NONE);
        if (THEME_EINK2.equals(t) || THEME_EPAPER.equals(t)) return t;
        return THEME_NONE;
    }

    public static void cycleLauncherTheme(Context ctx) {
        String cur = getLauncherTheme(ctx);
        String next = THEME_NONE.equals(cur) ? THEME_EINK2 : (THEME_EINK2.equals(cur) ? THEME_EPAPER : THEME_NONE);
        prefs(ctx).edit().putString(KEY_TARGET_THEME, next).apply();
    }

    public static String themeLabel(String id) {
        if (THEME_EPAPER.equals(id)) return "電子ペーパー";
        if (THEME_EINK2.equals(id)) return "eink テーマ2";
        return "変えない";
    }

    public static boolean canWriteSecureSettings(Context ctx) {
        return ctx.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS")
                == PackageManager.PERMISSION_GRANTED;
    }

    /** Whether the key filter in MinimalSleepService should be on at all. */
    public static boolean needsKeyFilter(Context ctx) {
        return learning || isEnabled(ctx);
    }

    // ---- key handling (called from MinimalSleepService.onKeyEvent) ------------------------

    public static boolean onKeyEvent(Context ctx, KeyEvent event) {
        if (ctx == null || event == null) return false;
        int code = event.getKeyCode();
        int scan = event.getScanCode();
        int action = event.getAction();

        if (action == KeyEvent.ACTION_UP && swallowing != Integer.MIN_VALUE && code == swallowing) {
            swallowing = Integer.MIN_VALUE;
            return true;
        }

        if (learning) {
            if (isReservedKey(code)) return false;
            if (action != KeyEvent.ACTION_DOWN) return false;
            learning = false;
            HANDLER.removeCallbacks(STOP_LEARNING);
            prefs(ctx).edit().putInt(KEY_CODE, code).putInt(KEY_SCAN, scan).apply();
            swallowing = code;
            toast(ctx, "AIボタンを登録しました（" + describe(code, scan) + "）");
            MinimalSleepService.refreshConfig();
            return true;
        }

        if (action == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0 && !isReservedKey(code)) {
            // Remember the last unusual key so the settings screen can show whether the AI key
            // reaches the app at all.
            if (!isCommonKey(code)) {
                prefs(ctx).edit().putString(KEY_LAST_SEEN, describe(code, scan)).apply();
            }
        }

        if (!isEnabled(ctx) || !matchesLearnedKey(ctx, code, scan)) return false;

        if (action == KeyEvent.ACTION_DOWN) {
            if (event.getRepeatCount() == 0) {
                swallowing = code;
                final Context app = ctx.getApplicationContext();
                HANDLER.post(() -> toggle(app));
            }
            return true;
        }
        return true;
    }

    private static boolean matchesLearnedKey(Context ctx, int code, int scan) {
        SharedPreferences sp = prefs(ctx);
        if (!sp.contains(KEY_CODE)) return false;
        int lc = sp.getInt(KEY_CODE, 0);
        int ls = sp.getInt(KEY_SCAN, 0);
        if (lc != KeyEvent.KEYCODE_UNKNOWN) return code == lc;
        return ls != 0 && scan == ls;
    }

    /** Keys that must never be learned or swallowed. */
    private static boolean isReservedKey(int code) {
        switch (code) {
            case KeyEvent.KEYCODE_POWER:
            case KeyEvent.KEYCODE_VOLUME_UP:
            case KeyEvent.KEYCODE_VOLUME_DOWN:
            case KeyEvent.KEYCODE_VOLUME_MUTE:
            case KeyEvent.KEYCODE_BACK:
            case KeyEvent.KEYCODE_HOME:
            case KeyEvent.KEYCODE_APP_SWITCH:
            case KeyEvent.KEYCODE_WAKEUP:
            case KeyEvent.KEYCODE_SLEEP:
                return true;
            default:
                return false;
        }
    }

    /** Letters, digits and ordinary keyboard keys: not worth remembering as "last seen". */
    private static boolean isCommonKey(int code) {
        return (code >= KeyEvent.KEYCODE_0 && code <= KeyEvent.KEYCODE_9)
                || (code >= KeyEvent.KEYCODE_A && code <= KeyEvent.KEYCODE_Z)
                || (code >= KeyEvent.KEYCODE_COMMA && code <= KeyEvent.KEYCODE_AT)
                || code == KeyEvent.KEYCODE_DEL
                || code == KeyEvent.KEYCODE_FORWARD_DEL
                || code == KeyEvent.KEYCODE_SPACE
                || code == KeyEvent.KEYCODE_ENTER
                || code == KeyEvent.KEYCODE_TAB
                || code == KeyEvent.KEYCODE_SHIFT_LEFT
                || code == KeyEvent.KEYCODE_SHIFT_RIGHT
                || (code >= KeyEvent.KEYCODE_DPAD_UP && code <= KeyEvent.KEYCODE_DPAD_CENTER);
    }

    private static String describe(int code, int scan) {
        String name;
        try {
            name = KeyEvent.keyCodeToString(code);
        } catch (Throwable t) {
            name = String.valueOf(code);
        }
        return name + " / scan " + scan;
    }

    // ---- the toggle itself ----------------------------------------------------------------

    /**
     * One system change that E-Ink mode makes. The value from before E-Ink mode is stored
     * under "ai_prev_<table>_<key>" and put back when the mode is turned off.
     */
    private static final class Change {
        final String table; // "secure", "global" or "system"
        final String key;
        final String value;

        Change(String table, String key, String value) {
            this.table = table;
            this.key = key;
            this.value = value;
        }
    }

    public static boolean isActive(Context ctx) {
        return prefs(ctx).getBoolean(KEY_ACTIVE, false);
    }

    /** Flips E-Ink mode. Must run on the main thread. */
    public static void toggle(Context ctx) {
        Context app = ctx.getApplicationContext();
        try {
            if (isActive(app)) {
                turnOff(app);
                toast(app, "E-Inkモードを終了しました");
            } else {
                String result = turnOn(app);
                toast(app, result);
            }
        } catch (Throwable t) {
            Log.w(TAG, "toggle failed", t);
            toast(app, "E-Inkモードを切り替えられませんでした");
        }
    }

    private static List<Change> wantedChanges(Context ctx) {
        List<Change> out = new ArrayList<>();
        if (isOptionOn(ctx, OPT_GRAYSCALE)) {
            out.add(new Change("secure", SECURE_DALT_MODE, String.valueOf(DALT_MONOCHROMACY)));
            out.add(new Change("secure", SECURE_DALT_ENABLED, "1"));
        }
        if (isOptionOn(ctx, OPT_NO_ANIM)) {
            out.add(new Change("global", "window_animation_scale", "0"));
            out.add(new Change("global", "transition_animation_scale", "0"));
            out.add(new Change("global", "animator_duration_scale", "0"));
        }
        if (isOptionOn(ctx, OPT_60HZ)) {
            out.add(new Change("system", "peak_refresh_rate", "60.0"));
            out.add(new Change("system", "min_refresh_rate", "60.0"));
        }
        if (isOptionOn(ctx, OPT_WARM)) {
            out.add(new Change("secure", "night_display_activated", "1"));
        }
        if (isOptionOn(ctx, OPT_BOLD_TEXT)) {
            out.add(new Change("secure", "high_text_contrast_enabled", "1"));
        }
        return out;
    }

    private static String turnOn(Context ctx) {
        SharedPreferences sp = prefs(ctx);
        boolean perm = canWriteSecureSettings(ctx);
        int applied = 0;
        int failed = 0;
        Set<String> saved = new HashSet<>(sp.getStringSet(KEY_SAVED_KEYS, new HashSet<>()));
        if (perm) {
            SharedPreferences.Editor ed = sp.edit();
            for (Change c : wantedChanges(ctx)) {
                String id = c.table + "|" + c.key;
                if (!saved.contains(id)) {
                    String old = readSetting(ctx, c.table, c.key);
                    ed.putString("ai_prev_" + id, old != null ? old : NULL_MARK);
                    saved.add(id);
                }
                if (writeSetting(ctx, c.table, c.key, c.value)) applied++; else failed++;
            }
            ed.putStringSet(KEY_SAVED_KEYS, saved).apply();
        }

        String theme = getLauncherTheme(ctx);
        boolean themed = false;
        if (!THEME_NONE.equals(theme)) {
            String cur = currentThemeId(ctx);
            if (!THEME_EINK2.equals(cur) && !THEME_EPAPER.equals(cur)) {
                sp.edit().putString(KEY_PREV_THEME, cur != null ? cur : THEME_FALLBACK).apply();
            }
            try {
                applyTheme(ctx, theme);
                themed = true;
            } catch (Throwable t) {
                Log.w(TAG, "theme apply failed", t);
            }
        }

        if (!perm && !themed) {
            return "画面全体を変えるには、adbで権限を渡してください";
        }
        sp.edit().putBoolean(KEY_ACTIVE, true).putBoolean(KEY_THEME_APPLIED, themed).apply();
        if (!perm) {
            return "E-Inkモード（ランチャーのみ。画面全体はadbで権限を渡すと変わります）";
        }
        return failed == 0 ? "E-Inkモード" : "E-Inkモード（" + failed + "件は端末が受け付けませんでした）";
    }

    private static void turnOff(Context ctx) {
        SharedPreferences sp = prefs(ctx);
        Set<String> saved = new HashSet<>(sp.getStringSet(KEY_SAVED_KEYS, new HashSet<>()));
        SharedPreferences.Editor ed = sp.edit();
        if (canWriteSecureSettings(ctx)) {
            for (String id : saved) {
                int bar = id.indexOf('|');
                if (bar < 0) continue;
                String table = id.substring(0, bar);
                String key = id.substring(bar + 1);
                String old = sp.getString("ai_prev_" + id, NULL_MARK);
                writeSetting(ctx, table, key, NULL_MARK.equals(old) ? null : old);
                ed.remove("ai_prev_" + id);
            }
            ed.remove(KEY_SAVED_KEYS);
        }
        if (sp.getBoolean(KEY_THEME_APPLIED, false)) {
            String back = sp.getString(KEY_PREV_THEME, THEME_FALLBACK);
            if (back == null || THEME_EINK2.equals(back) || THEME_EPAPER.equals(back)) {
                back = THEME_FALLBACK;
            }
            try {
                applyTheme(ctx, back);
            } catch (Throwable t) {
                Log.w(TAG, "theme restore failed", t);
            }
        }
        ed.putBoolean(KEY_ACTIVE, false).putBoolean(KEY_THEME_APPLIED, false).apply();
    }

    private static String readSetting(Context ctx, String table, String key) {
        try {
            switch (table) {
                case "secure":
                    return Settings.Secure.getString(ctx.getContentResolver(), key);
                case "global":
                    return Settings.Global.getString(ctx.getContentResolver(), key);
                default:
                    return Settings.System.getString(ctx.getContentResolver(), key);
            }
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean writeSetting(Context ctx, String table, String key, String value) {
        try {
            switch (table) {
                case "secure":
                    return Settings.Secure.putString(ctx.getContentResolver(), key, value);
                case "global":
                    return Settings.Global.putString(ctx.getContentResolver(), key, value);
                default:
                    return Settings.System.putString(ctx.getContentResolver(), key, value);
            }
        } catch (Throwable t) {
            Log.w(TAG, "write " + table + "/" + key + " failed", t);
            return false;
        }
    }

    private static String currentThemeId(Context ctx) {
        try {
            return ctx.getSharedPreferences("launcher", Context.MODE_PRIVATE)
                    .getString("color_theme", THEME_FALLBACK);
        } catch (Throwable t) {
            return THEME_FALLBACK;
        }
    }

    private static void applyTheme(Context ctx, String id) throws Exception {
        Class<?> themeKt = Class.forName("com.qnaiv.folddesktop.ThemeKt");
        Class<?> colorTheme = Class.forName("com.qnaiv.folddesktop.ColorTheme");
        Method byId = themeKt.getMethod("colorThemeById", String.class);
        Object theme = byId.invoke(null, id);
        Method apply = themeKt.getMethod("applyColorTheme", Context.class, colorTheme, boolean.class);
        apply.invoke(null, ctx, theme, true);
    }

    private static void toast(Context ctx, String msg) {
        HANDLER.post(() -> {
            try {
                Toast.makeText(ctx.getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
            } catch (Throwable ignored) {
            }
        });
    }
}
