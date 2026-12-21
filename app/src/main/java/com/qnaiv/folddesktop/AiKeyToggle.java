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

/**
 * Hardware-key "E-Ink mode" toggle, in the spirit of TCL's NXTPAPER key.
 *
 * The Razr Fold's AI key (Moto AI) is caught through MinimalSleepService's key-event filter
 * (AccessibilityService.onKeyEvent). Motorola does not document the key's code, so the key is
 * learned on the phone: arm learning in MinimalOptionsActivity, press the AI key once, and the
 * code is stored. A single press then flips between the "E-Ink" launcher theme and the theme the
 * user had before. Optionally the whole screen is turned black-and-white with the system
 * "color correction: grayscale" setting, which needs WRITE_SECURE_SETTINGS granted once over adb:
 *   adb shell pm grant com.qnaiv.folddesktop android.permission.WRITE_SECURE_SETTINGS
 */
public final class AiKeyToggle {

    private static final String TAG = "AiKeyToggle";
    private static final String PREFS = "minimal_opts";

    private static final String KEY_ENABLED = "ai_key_eink_enabled";
    private static final String KEY_CODE = "ai_key_code";
    private static final String KEY_SCAN = "ai_key_scan";
    private static final String KEY_TARGET_THEME = "ai_key_target_theme";
    private static final String KEY_GRAYSCALE = "ai_key_grayscale";
    private static final String KEY_PREV_THEME = "ai_key_prev_theme";
    private static final String KEY_GRAY_APPLIED = "ai_key_gray_applied";
    private static final String KEY_PREV_DALT_ENABLED = "ai_key_prev_dalt_enabled";
    private static final String KEY_PREV_DALT_MODE = "ai_key_prev_dalt_mode";
    private static final String KEY_LAST_SEEN = "ai_key_last_seen";

    /** Launcher themes that count as "E-Ink mode". */
    public static final String THEME_EINK2 = "eink2";
    public static final String THEME_EPAPER = "epaper";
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

    public static String getTargetTheme(Context ctx) {
        String t = prefs(ctx).getString(KEY_TARGET_THEME, THEME_EINK2);
        return THEME_EPAPER.equals(t) ? THEME_EPAPER : THEME_EINK2;
    }

    public static void cycleTargetTheme(Context ctx) {
        String next = THEME_EINK2.equals(getTargetTheme(ctx)) ? THEME_EPAPER : THEME_EINK2;
        prefs(ctx).edit().putString(KEY_TARGET_THEME, next).apply();
    }

    public static String themeLabel(String id) {
        return THEME_EPAPER.equals(id) ? "電子ペーパー" : "eink テーマ2";
    }

    public static boolean isGrayscaleWanted(Context ctx) {
        return prefs(ctx).getBoolean(KEY_GRAYSCALE, false);
    }

    public static void setGrayscaleWanted(Context ctx, boolean wanted) {
        prefs(ctx).edit().putBoolean(KEY_GRAYSCALE, wanted).apply();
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

    public static boolean isEinkThemeActive(Context ctx) {
        String cur = currentThemeId(ctx);
        return THEME_EINK2.equals(cur) || THEME_EPAPER.equals(cur);
    }

    /** Flips E-Ink mode. Must run on the main thread. */
    public static void toggle(Context ctx) {
        Context app = ctx.getApplicationContext();
        SharedPreferences sp = prefs(app);
        try {
            if (isEinkThemeActive(app)) {
                String back = sp.getString(KEY_PREV_THEME, THEME_FALLBACK);
                if (back == null || THEME_EINK2.equals(back) || THEME_EPAPER.equals(back)) {
                    back = THEME_FALLBACK;
                }
                applyTheme(app, back);
                restoreGrayscale(app);
                toast(app, "カラー表示に戻しました");
            } else {
                String cur = currentThemeId(app);
                sp.edit().putString(KEY_PREV_THEME, cur != null ? cur : THEME_FALLBACK).apply();
                String target = getTargetTheme(app);
                applyTheme(app, target);
                boolean gray = applyGrayscaleIfWanted(app);
                toast(app, "E-Inkモード（" + themeLabel(target) + (gray ? "・白黒" : "") + "）");
            }
        } catch (Throwable t) {
            Log.w(TAG, "toggle failed", t);
            toast(app, "E-Inkモードを切り替えられませんでした");
        }
    }

    private static String currentThemeId(Context ctx) {
        // ThemeState is only filled once the launcher has loaded the theme, so read the stored id.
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

    private static boolean applyGrayscaleIfWanted(Context ctx) {
        if (!isGrayscaleWanted(ctx) || !canWriteSecureSettings(ctx)) return false;
        SharedPreferences sp = prefs(ctx);
        try {
            if (!sp.getBoolean(KEY_GRAY_APPLIED, false)) {
                int prevEnabled = Settings.Secure.getInt(ctx.getContentResolver(), SECURE_DALT_ENABLED, 0);
                int prevMode = Settings.Secure.getInt(ctx.getContentResolver(), SECURE_DALT_MODE, -1);
                sp.edit()
                        .putInt(KEY_PREV_DALT_ENABLED, prevEnabled)
                        .putInt(KEY_PREV_DALT_MODE, prevMode)
                        .putBoolean(KEY_GRAY_APPLIED, true)
                        .apply();
            }
            Settings.Secure.putInt(ctx.getContentResolver(), SECURE_DALT_MODE, DALT_MONOCHROMACY);
            Settings.Secure.putInt(ctx.getContentResolver(), SECURE_DALT_ENABLED, 1);
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "grayscale on failed", t);
            return false;
        }
    }

    private static void restoreGrayscale(Context ctx) {
        SharedPreferences sp = prefs(ctx);
        if (!sp.getBoolean(KEY_GRAY_APPLIED, false)) return;
        try {
            int prevEnabled = sp.getInt(KEY_PREV_DALT_ENABLED, 0);
            int prevMode = sp.getInt(KEY_PREV_DALT_MODE, -1);
            if (prevMode >= 0) {
                Settings.Secure.putInt(ctx.getContentResolver(), SECURE_DALT_MODE, prevMode);
            }
            Settings.Secure.putInt(ctx.getContentResolver(), SECURE_DALT_ENABLED, prevEnabled);
        } catch (Throwable t) {
            Log.w(TAG, "grayscale restore failed", t);
        }
        sp.edit().putBoolean(KEY_GRAY_APPLIED, false).apply();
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
