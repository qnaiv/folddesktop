package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Per-device settings for Minimal Phone / E-Ink features + Obsidian Vault folder + JSON Backup/Restore.
 * Defaults to ON only on Minimal Phone (Build.MODEL contains "MP01") and OFF on other devices (e.g. razr fold).
 */
public class MinimalOptionsActivity extends Activity {

    private static final String PREFS = "minimal_opts";
    private static final String KEY_SLEEP_ENABLED = "sleep_enabled";
    private static final String KEY_NEWS_TAB_ENABLED = "news_tab_enabled";
    private static final String KEY_BRIEF_HOME_ENABLED = "brief_home_enabled";
    private static final String KEY_EINK_AUTO_MODE_ENABLED = "eink_auto_mode_enabled";
    private static final String KEY_SYSTEM_EINK_OPT_ENABLED = "system_eink_opt_enabled";
    private static final String KEY_QUICK_LAUNCHER_ENABLED = "quick_launcher_enabled";
    private static final String KEY_STICKY_MEMO_ENABLED = "sticky_memo_enabled";
    private static final String KEY_POWER_SAVE_ENABLED = "power_save_enabled";
    private static final String KEY_PINNED_MEMO = "pinned_memo";
    private static final String KEY_OBSIDIAN_TREE_URI = "obsidian_tree_uri";

    private static final int REQ_PICK_OBSIDIAN_DIR = 9101;
    private static final int REQ_EXPORT_BACKUP = 9102;
    private static final int REQ_IMPORT_BACKUP = 9103;

    private static final String[] BACKUP_PREF_FILES = new String[]{
            "focus", "habit", "launcher", "minimal_opts"
    };

    private TextView sleepStateView;
    private TextView sleepPowerOffStateView;
    private TextView sleepPowerOffSubView;
    private TextView quickLauncherStateView;
    private TextView stickyMemoStateView;
    private TextView newsTabStateView;
    private TextView briefHomeStateView;
    private TextView einkAutoModeStateView;
    private TextView systemEinkOptStateView;
    private TextView powerSaveStateView;
    private TextView obsidianFolderBadge;
    private TextView pinnedMemoSubView;
    private TextView aiKeyStateView;
    private TextView aiKeySubView;
    private TextView aiKeyLearnStateView;
    private TextView aiKeyLearnSubView;
    private TextView aiKeyThemeStateView;
    private TextView aiKeyPermStateView;
    private TextView aiKeyPermSubView;
    private final java.util.Map<String, TextView> aiOptionViews = new java.util.LinkedHashMap<>();
    private static final String ADB_GRANT_COMMAND =
            "adb shell pm grant com.qnaiv.folddesktop android.permission.WRITE_SECURE_SETTINGS";
    private final android.os.Handler uiHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    private int learnPolls;

    public static boolean isMinimalPhoneDevice() {
        String model = Build.MODEL;
        return model != null && model.toUpperCase(Locale.ROOT).contains("MP01");
    }

    private static Context currentAppContext() {
        try {
            return (Context) Class.forName("android.app.ActivityThread")
                    .getMethod("currentApplication")
                    .invoke(null);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static SharedPreferences prefs(Context ctx) {
        if (ctx == null) ctx = currentAppContext();
        return ctx != null ? ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE) : null;
    }

    public static boolean isSleepEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_SLEEP_ENABLED, def) : def;
    }

    public static void setSleepEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_SLEEP_ENABLED, enabled).apply();
        applyDreamComponentState(context, enabled);
    }

    public static void applyDreamComponentState(Context context, boolean enabled) {
        try {
            PackageManager pm = context.getPackageManager();
            ComponentName cn = new ComponentName(context, MinimalDreamService.class);
            int newState = enabled
                    ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED
                    : PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
            pm.setComponentEnabledSetting(cn, newState, PackageManager.DONT_KILL_APP);
        } catch (Throwable ignored) {
        }
    }

    public static boolean isQuickLauncherEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_QUICK_LAUNCHER_ENABLED, def) : def;
    }

    public static void setQuickLauncherEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_QUICK_LAUNCHER_ENABLED, enabled).apply();
    }

    public static boolean isStickyMemoOnSleepEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_STICKY_MEMO_ENABLED, def) : def;
    }

    public static void setStickyMemoOnSleepEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_STICKY_MEMO_ENABLED, enabled).apply();
    }

    public static String getPinnedMemo(Context context) {
        SharedPreferences sp = prefs(context);
        return sp != null ? sp.getString(KEY_PINNED_MEMO, "") : "";
    }

    public static void setPinnedMemo(Context context, String memo) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putString(KEY_PINNED_MEMO, memo != null ? memo.trim() : "").apply();
    }

    public static String getObsidianTreeUri(Context context) {
        SharedPreferences sp = prefs(context);
        return sp != null ? sp.getString(KEY_OBSIDIAN_TREE_URI, "") : "";
    }

    public static void setObsidianTreeUri(Context context, String uri) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putString(KEY_OBSIDIAN_TREE_URI, uri != null ? uri : "").apply();
    }

    public static boolean isNewsTabEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_NEWS_TAB_ENABLED, def) : def;
    }

    public static void setNewsTabEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_NEWS_TAB_ENABLED, enabled).apply();
    }

    public static boolean isBriefHomeEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_BRIEF_HOME_ENABLED, def) : def;
    }

    public static void setBriefHomeEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_BRIEF_HOME_ENABLED, enabled).apply();
    }

    public static boolean isEinkAutoModeEnabled(Context context) {
        if (!isMinimalPhoneDevice()) return false;
        SharedPreferences sp = prefs(context);
        return sp != null ? sp.getBoolean(KEY_EINK_AUTO_MODE_ENABLED, true) : true;
    }

    public static void setEinkAutoModeEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_EINK_AUTO_MODE_ENABLED, enabled).apply();
        if (!enabled && context != null) {
            MinimalEinkHelper.setSlowModeNow(context);
        }
    }

    public static boolean isSystemEinkOptEnabled(Context context) {
        return false;
    }

    public static void setSystemEinkOptEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_SYSTEM_EINK_OPT_ENABLED, enabled).apply();
        MinimalSleepService.refreshConfig();
        if (!enabled && context != null) {
            MinimalEinkHelper.setSlowModeNow(context);
        }
    }

    public static boolean isPowerSaveEnabled(Context context) {
        SharedPreferences sp = prefs(context);
        boolean def = isMinimalPhoneDevice();
        return sp != null ? sp.getBoolean(KEY_POWER_SAVE_ENABLED, def) : def;
    }

    public static void setPowerSaveEnabled(Context context, boolean enabled) {
        SharedPreferences sp = prefs(context);
        if (sp != null) sp.edit().putBoolean(KEY_POWER_SAVE_ENABLED, enabled).apply();
        if (enabled && context != null) {
            applyPowerSaveStopBackground(context);
        }
    }

    public static void applyPowerSaveStopBackground(Context context) {
        try {
            // Cancel 15-minute LocationLog background alarm (request code 7331)
            AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
            if (am != null) {
                Class<?> rcvCls = Class.forName("com.qnaiv.folddesktop.LocAlarmReceiver");
                Intent i = new Intent(context, rcvCls);
                PendingIntent pi = PendingIntent.getBroadcast(
                        context, 7331, i,
                        PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
                if (pi != null) {
                    am.cancel(pi);
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            Class<?> dockCls = Class.forName("com.qnaiv.folddesktop.OverlayDockService");
            context.stopService(new Intent(context, dockCls));
        } catch (Throwable ignored) {
        }
    }

    /** Called from Eink2Kt.E2MenuBar smali to build the menu tab list dynamically. */
    public static List<String> getEink2MenuLabels() {
        if (isNewsTabEnabled(null)) {
            return Arrays.asList("ホーム", "予定", "集中", "ニュース", "設定");
        }
        return Arrays.asList("ホーム", "予定", "集中", "設定");
    }

    public static final class OpenAction implements Function0<Unit> {
        public static final OpenAction INSTANCE = new OpenAction();
        private OpenAction() {}

        @Override
        public Unit invoke() {
            Context ctx = currentAppContext();
            if (ctx != null) {
                try {
                    Intent intent = new Intent(ctx, MinimalOptionsActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    ctx.startActivity(intent);
                } catch (Throwable ignored) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        applyDreamComponentState(this, isSleepEnabled(this));
        if (isPowerSaveEnabled(this)) {
            applyPowerSaveStopBackground(this);
        }

        LinearLayout outer = new LinearLayout(this);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.setBackgroundColor(Color.WHITE);
        int padH = dp(18);

        // Top bar
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(padH, dp(16), padH, dp(12));

        TextView titleTv = new TextView(this);
        titleTv.setText("Minimal / E-Ink 設定・バックアップ");
        titleTv.setTextColor(Color.BLACK);
        titleTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17f);
        titleTv.setTypeface(Typeface.DEFAULT_BOLD);
        topBar.addView(titleTv, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView backBtn = makeButton("戻る");
        backBtn.setOnClickListener(v -> finish());
        topBar.addView(backBtn);

        outer.addView(topBar);
        outer.addView(makeRule(dp(1) + 1, Color.BLACK));

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(padH, dp(8), padH, dp(24));
        scroll.addView(root);
        outer.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        TextView deviceNote = new TextView(this);
        String model = Build.MODEL != null ? Build.MODEL : "Unknown";
        deviceNote.setText("端末: " + model + (isMinimalPhoneDevice()
                ? "（Minimal Phone 判定：初期値 ON）"
                : "（通常端末判定：初期値 OFF）")
                + "\n※ここのON/OFF設定は端末別に保存され、razr fold 等の他端末には同期されません。");
        deviceNote.setTextColor(0xFF444444);
        deviceNote.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        deviceNote.setLineSpacing(dp(2), 1.05f);
        deviceNote.setPadding(0, dp(6), 0, dp(12));
        root.addView(deviceNote);
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 1. Sleep Screen
        sleepStateView = new TextView(this);
        root.addView(makeActionRow(
                "E-Ink スリープ画面",
                "スリープ時に朝刊ニュース・天気・28日草グラフ・付箋を表示（OFF時はOSからも無効化）",
                sleepStateView,
                null,
                () -> {
                    setSleepEnabled(this, !isSleepEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 1b. Sleep Deep Power-Off Accessibility Helper
        sleepPowerOffStateView = new TextView(this);
        sleepPowerOffSubView = new TextView(this);
        root.addView(makeActionRow(
                "スリープ描画後の完全消灯制御",
                "",
                sleepPowerOffStateView,
                sleepPowerOffSubView,
                () -> {
                    try {
                        startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                    } catch (Throwable ignored) {
                    }
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 1c. AI key -> E-Ink mode toggle (Razr Fold, like TCL's NXTPAPER key)
        aiKeyStateView = new TextView(this);
        aiKeySubView = new TextView(this);
        root.addView(makeActionRow(
                "AIボタンでE-Inkモード切替",
                "AIボタン1回でE-Inkテーマ⇔元のテーマを切り替え（上の「完全消灯制御」のユーザー補助を使います）",
                aiKeyStateView,
                aiKeySubView,
                () -> {
                    boolean next = !AiKeyToggle.isEnabled(this);
                    AiKeyToggle.setEnabled(this, next);
                    if (next && !MinimalSleepService.isEnabled(this)) {
                        Toast.makeText(this, "ユーザー補助で「Fold Desktop Sleep PowerOff」をONにしてください", Toast.LENGTH_LONG).show();
                        try {
                            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                        } catch (Throwable ignored) {
                        }
                    } else if (next && !AiKeyToggle.hasLearnedKey(this)) {
                        Toast.makeText(this, "次に「AIボタンを登録」でボタンを覚えさせてください", Toast.LENGTH_LONG).show();
                    }
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        aiKeyLearnStateView = new TextView(this);
        aiKeyLearnSubView = new TextView(this);
        root.addView(makeActionRow(
                "AIボタンを登録",
                "押してから30秒以内にAIボタンを1回押すと、そのボタンを覚えます",
                aiKeyLearnStateView,
                aiKeyLearnSubView,
                () -> {
                    if (!MinimalSleepService.isEnabled(this)) {
                        Toast.makeText(this, "先にユーザー補助で「Fold Desktop Sleep PowerOff」をONにしてください", Toast.LENGTH_LONG).show();
                        try {
                            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                        } catch (Throwable ignored) {
                        }
                        return;
                    }
                    AiKeyToggle.startLearning(this);
                    Toast.makeText(this, "AIボタンを1回押してください", Toast.LENGTH_SHORT).show();
                    learnPolls = 0;
                    pollLearning();
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        aiKeyPermStateView = new TextView(this);
        aiKeyPermSubView = new TextView(this);
        root.addView(makeActionRow(
                "画面全体を変える権限",
                "",
                aiKeyPermStateView,
                aiKeyPermSubView,
                () -> {
                    try {
                        android.content.ClipboardManager cm = (android.content.ClipboardManager)
                                getSystemService(Context.CLIPBOARD_SERVICE);
                        cm.setPrimaryClip(android.content.ClipData.newPlainText("adb", ADB_GRANT_COMMAND));
                        Toast.makeText(this, "adbコマンドをコピーしました", Toast.LENGTH_SHORT).show();
                    } catch (Throwable ignored) {
                    }
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        addAiOptionRow(root, AiKeyToggle.OPT_GRAYSCALE, "白黒にする",
                "どのアプリも白黒表示に（OSの色補正）");
        addAiOptionRow(root, AiKeyToggle.OPT_NO_ANIM, "アニメーションを止める",
                "画面の切り替えやスクロールの動きをなくす");
        addAiOptionRow(root, AiKeyToggle.OPT_60HZ, "60Hzに抑える",
                "画面の書き換えを60Hzまでに（端末によっては効きません）");
        addAiOptionRow(root, AiKeyToggle.OPT_WARM, "紙っぽい暖色",
                "夜間モードを重ねて黄みがかった紙の色に");
        addAiOptionRow(root, AiKeyToggle.OPT_BOLD_TEXT, "文字を濃く",
                "高コントラストのテキストにする");

        aiKeyThemeStateView = new TextView(this);
        root.addView(makeActionRow(
                "E-Inkモードでのランチャーのテーマ",
                "タップで「変えない」「eink テーマ2」「電子ペーパー」を切り替え",
                aiKeyThemeStateView,
                null,
                () -> {
                    AiKeyToggle.cycleLauncherTheme(this);
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        TextView aiKeyTryBadge = new TextView(this);
        aiKeyTryBadge.setText("切替 →");
        styleBadge(aiKeyTryBadge, false);
        root.addView(makeActionRow(
                "E-Inkモードを今すぐ切り替える",
                "AIボタンと同じ切り替えをここから試せます",
                aiKeyTryBadge,
                null,
                () -> {
                    AiKeyToggle.toggle(this);
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 2. Direct Keystroke Launcher
        quickLauncherStateView = new TextView(this);
        root.addView(makeActionRow(
                "ダイレクト打鍵ランチャー（物理キー）",
                "ホーム画面で文字キーを押すだけで即アプリ検索・Obsidianメモ・Web検索を起動",
                quickLauncherStateView,
                null,
                () -> {
                    setQuickLauncherEnabled(this, !isQuickLauncherEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 3. Sleep Screen Sticky Memo
        stickyMemoStateView = new TextView(this);
        pinnedMemoSubView = new TextView(this);
        root.addView(makeActionRow(
                "スリープ画面に付箋メモを表示",
                "",
                stickyMemoStateView,
                pinnedMemoSubView,
                () -> {
                    setStickyMemoOnSleepEnabled(this, !isStickyMemoOnSleepEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 4. Obsidian Vault Folder Picker
        obsidianFolderBadge = new TextView(this);
        root.addView(makeActionRow(
                "Obsidian メモ保存先フォルダ",
                "選択すると「.メモ内容」で YYYY-MM-DD.md へバックグラウンド直接追記します",
                obsidianFolderBadge,
                null,
                () -> {
                    try {
                        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
                        i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                                | Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                                | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
                        startActivityForResult(i, REQ_PICK_OBSIDIAN_DIR);
                    } catch (Throwable t) {
                        Toast.makeText(this, "フォルダ選択を開けませんでした", Toast.LENGTH_SHORT).show();
                    }
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 5. Eink2 News Tab
        newsTabStateView = new TextView(this);
        root.addView(makeActionRow(
                "Eink2「ニュース」タブ",
                "Eink2テーマの上部メニューバーに「ニュース」タブを追加",
                newsTabStateView,
                null,
                () -> {
                    setNewsTabEnabled(this, !isNewsTabEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 5b. Eink2 Morning Brief Home (Proposal C)
        briefHomeStateView = new TextView(this);
        root.addView(makeActionRow(
                "朝刊ブリーフィング ホーム（Eink2 案C）",
                "ホーム画面を「予定＋ニュース3件＋1行7日草グラフ＋最小ドック」に切り替え",
                briefHomeStateView,
                null,
                () -> {
                    setBriefHomeEnabled(this, !isBriefHomeEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 5c. Minimal Phone E-Ink Auto Refresh Mode Optimization
        einkAutoModeStateView = new TextView(this);
        root.addView(makeActionRow(
                "E-Ink 自動描画モード最適化（MP01）",
                "入力・スクロール中だけ高速モード(3)に自動切替し、静止時は高画質(1)に戻します",
                einkAutoModeStateView,
                null,
                () -> {
                    setEinkAutoModeEnabled(this, !isEinkAutoModeEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 5c. System-wide E-Ink Auto Optimize & Anti-Fade (MP01)
        systemEinkOptStateView = new TextView(this);
        root.addView(makeActionRow(
                "他アプリ含むE-Ink最適化・薄れ自動回復",
                "スクロール/打鍵中だけ高速(3)→停止0.4秒で高精細(1)復帰＋連続スクロール後の静止時に自動フルリフレッシュ（標準HybridはOFF推奨）",
                systemEinkOptStateView,
                null,
                () -> {
                    setSystemEinkOptEnabled(this, !isSystemEinkOptEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 6. Background Power Saver
        powerSaveStateView = new TextView(this);
        root.addView(makeActionRow(
                "バックグラウンド省電力モード",
                "定期的な位置情報ログ（GPS/通信）と最前面ドック常駐を休止し、待機電力とメモリを節約",
                powerSaveStateView,
                null,
                () -> {
                    setPowerSaveEnabled(this, !isPowerSaveEnabled(this));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 7. JSON Backup Export
        TextView exportBadge = new TextView(this);
        exportBadge.setText("書き出し →");
        styleBadge(exportBadge, false);
        root.addView(makeActionRow(
                "設定・草グラフを JSON バックアップ",
                "集中履歴（草グラフ）・習慣・ホーム配置を1つのJSONファイルに保存",
                exportBadge,
                null,
                this::startExportBackup));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 8. JSON Backup Import
        TextView importBadge = new TextView(this);
        importBadge.setText("読み込み →");
        styleBadge(importBadge, false);
        root.addView(makeActionRow(
                "JSON バックアップから復元",
                "保存したJSONファイルから集中・習慣・ホーム設定を復元",
                importBadge,
                null,
                this::startImportBackup));
        root.addView(makeRule(1, 0xFFDDDDDD));

        // 9. System Screensaver Settings shortcut
        TextView sysDreamState = new TextView(this);
        sysDreamState.setText("開く →");
        styleBadge(sysDreamState, false);
        root.addView(makeActionRow(
                "OSのスクリーンセーバー設定",
                "Android標準のスクリーンセーバー選択画面を開く",
                sysDreamState,
                null,
                () -> {
                    try {
                        startActivity(new Intent(Settings.ACTION_DREAM_SETTINGS));
                    } catch (Throwable ignored) {
                    }
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));

        setContentView(outer);
        refreshStates();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStates();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) return;
        Uri uri = data.getData();

        if (requestCode == REQ_PICK_OBSIDIAN_DIR) {
            try {
                int flags = data.getFlags() & (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                if (flags == 0) {
                    flags = Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION;
                }
                getContentResolver().takePersistableUriPermission(uri, flags);
                setObsidianTreeUri(this, uri.toString());
                Toast.makeText(this, "Obsidian保存先フォルダを設定しました", Toast.LENGTH_SHORT).show();
                refreshStates();
            } catch (Throwable t) {
                Toast.makeText(this, "フォルダ権限の取得に失敗しました", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQ_EXPORT_BACKUP) {
            exportBackupToUri(uri);
        } else if (requestCode == REQ_IMPORT_BACKUP) {
            importBackupFromUri(uri);
        }
    }

    private void startExportBackup() {
        try {
            String date = new SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(new Date());
            Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("application/json");
            i.putExtra(Intent.EXTRA_TITLE, "folddesktop_backup_" + date + ".json");
            startActivityForResult(i, REQ_EXPORT_BACKUP);
        } catch (Throwable t) {
            Toast.makeText(this, "ファイル保存画面を開けませんでした", Toast.LENGTH_SHORT).show();
        }
    }

    private void startImportBackup() {
        try {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("*/*");
            startActivityForResult(i, REQ_IMPORT_BACKUP);
        } catch (Throwable t) {
            Toast.makeText(this, "ファイル選択画面を開けませんでした", Toast.LENGTH_SHORT).show();
        }
    }

    private void exportBackupToUri(Uri uri) {
        try {
            JSONObject root = new JSONObject();
            root.put("version", 1);
            root.put("exportedAt", System.currentTimeMillis());

            JSONObject prefsRoot = new JSONObject();
            for (String name : BACKUP_PREF_FILES) {
                SharedPreferences sp = getSharedPreferences(name, Context.MODE_PRIVATE);
                JSONObject fileObj = new JSONObject();
                for (Map.Entry<String, ?> entry : sp.getAll().entrySet()) {
                    String k = entry.getKey();
                    Object v = entry.getValue();
                    if (v == null) continue;
                    JSONObject item = new JSONObject();
                    if (v instanceof Boolean) {
                        item.put("t", "bool");
                        item.put("v", v);
                    } else if (v instanceof Integer) {
                        item.put("t", "int");
                        item.put("v", v);
                    } else if (v instanceof Long) {
                        item.put("t", "long");
                        item.put("v", v);
                    } else if (v instanceof Float) {
                        item.put("t", "float");
                        item.put("v", ((Float) v).doubleValue());
                    } else if (v instanceof String) {
                        item.put("t", "string");
                        item.put("v", v);
                    } else if (v instanceof Set) {
                        item.put("t", "set");
                        JSONArray arr = new JSONArray();
                        for (Object s : (Set<?>) v) arr.put(String.valueOf(s));
                        item.put("v", arr);
                    }
                    fileObj.put(k, item);
                }
                prefsRoot.put(name, fileObj);
            }
            root.put("prefs", prefsRoot);

            try (OutputStream os = getContentResolver().openOutputStream(uri, "wt")) {
                if (os == null) throw new IllegalStateException("No stream");
                os.write(root.toString(2).getBytes(StandardCharsets.UTF_8));
                os.flush();
            }
            Toast.makeText(this, "バックアップを書き出しました", Toast.LENGTH_SHORT).show();
        } catch (Throwable t) {
            Toast.makeText(this, "書き出しエラー: " + t.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void importBackupFromUri(Uri uri) {
        try {
            String raw;
            try (InputStream is = getContentResolver().openInputStream(uri)) {
                if (is == null) throw new IllegalStateException("No stream");
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[4096];
                int n;
                while ((n = is.read(buf)) != -1) bos.write(buf, 0, n);
                raw = new String(bos.toByteArray(), StandardCharsets.UTF_8);
            }

            JSONObject root = new JSONObject(raw);
            JSONObject prefsRoot = root.getJSONObject("prefs");
            Iterator<String> fileNames = prefsRoot.keys();
            while (fileNames.hasNext()) {
                String fileName = fileNames.next();
                JSONObject fileObj = prefsRoot.optJSONObject(fileName);
                if (fileObj == null) continue;
                SharedPreferences.Editor ed = getSharedPreferences(fileName, Context.MODE_PRIVATE).edit();
                Iterator<String> keys = fileObj.keys();
                while (keys.hasNext()) {
                    String k = keys.next();
                    JSONObject item = fileObj.optJSONObject(k);
                    if (item == null) continue;
                    String type = item.optString("t", "");
                    switch (type) {
                        case "bool":
                            ed.putBoolean(k, item.getBoolean("v"));
                            break;
                        case "int":
                            ed.putInt(k, item.getInt("v"));
                            break;
                        case "long":
                            ed.putLong(k, item.getLong("v"));
                            break;
                        case "float":
                            ed.putFloat(k, (float) item.getDouble("v"));
                            break;
                        case "string":
                            ed.putString(k, item.getString("v"));
                            break;
                        case "set":
                            JSONArray arr = item.optJSONArray("v");
                            Set<String> set = new HashSet<>();
                            if (arr != null) {
                                for (int i = 0; i < arr.length(); i++) set.add(arr.getString(i));
                            }
                            ed.putStringSet(k, set);
                            break;
                    }
                }
                ed.apply();
            }
            applyDreamComponentState(this, isSleepEnabled(this));
            refreshStates();
            Toast.makeText(this, "バックアップから復元しました", Toast.LENGTH_LONG).show();
        } catch (Throwable t) {
            Toast.makeText(this, "復元エラー: " + t.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void refreshStates() {
        boolean sleepOn = isSleepEnabled(this);
        sleepStateView.setText(sleepOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(sleepStateView, sleepOn);

        boolean a11yOn = MinimalSleepService.isEnabled(this);
        sleepPowerOffStateView.setText(a11yOn ? "有効" : "許可 →");
        styleBadge(sleepPowerOffStateView, a11yOn);
        String lastSleep = "";
        try {
            lastSleep = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getString(MinimalDreamService.KEY_LAST_RESULT, "");
        } catch (Throwable ignored) {
        }
        sleepPowerOffSubView.setText("1.5秒で描画を確定しディスプレイ電源を完全OFF（0mW待機・指紋解除維持）にします"
                + (lastSleep == null || lastSleep.isEmpty() ? "" : "\n前回のスリープ: " + lastSleep));

        boolean aiOn = AiKeyToggle.isEnabled(this);
        aiKeyStateView.setText(aiOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(aiKeyStateView, aiOn);
        aiKeySubView.setText("AIボタン1回でスマホ全体をE-Ink風に、もう1回で元に戻します。\n" + (!a11yOn
                ? "ユーザー補助がOFFのため、今はボタンを受け取れません"
                : (AiKeyToggle.isActive(this) ? "いまはE-Inkモードです" : "いまは通常表示です")));
        boolean learning = AiKeyToggle.isLearning();
        boolean learned = AiKeyToggle.hasLearnedKey(this);
        aiKeyLearnStateView.setText(learning ? "待機中…" : (learned ? "登録済み" : "登録 →"));
        styleBadge(aiKeyLearnStateView, learned && !learning);
        String seen = AiKeyToggle.lastSeenLabel(this);
        aiKeyLearnSubView.setText("押してから30秒以内にAIボタンを1回押すと覚えます。\n登録キー: " + AiKeyToggle.learnedKeyLabel(this)
                + (TextUtils.isEmpty(seen) ? "" : "\n最後に受け取った特殊キー: " + seen));
        aiKeyThemeStateView.setText(AiKeyToggle.themeLabel(AiKeyToggle.getLauncherTheme(this)));
        styleBadge(aiKeyThemeStateView, !AiKeyToggle.THEME_NONE.equals(AiKeyToggle.getLauncherTheme(this)));
        boolean grayPerm = AiKeyToggle.canWriteSecureSettings(this);
        aiKeyPermStateView.setText(grayPerm ? "許可済み" : "adbが必要");
        styleBadge(aiKeyPermStateView, grayPerm);
        aiKeyPermSubView.setText(grayPerm
                ? "白黒・アニメーション・60Hzなどを切り替えられます。"
                : "PCかスマホのワイヤレスデバッグ（Shizukuなど）で一度だけ実行してください。タップでコマンドをコピー:\n" + ADB_GRANT_COMMAND);
        for (java.util.Map.Entry<String, TextView> e : aiOptionViews.entrySet()) {
            boolean on = AiKeyToggle.isOptionOn(this, e.getKey());
            e.getValue().setText(on ? "入 (ON)" : "切 (OFF)");
            styleBadge(e.getValue(), on);
        }

        boolean qlOn = isQuickLauncherEnabled(this);
        quickLauncherStateView.setText(qlOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(quickLauncherStateView, qlOn);

        boolean stickyOn = isStickyMemoOnSleepEnabled(this);
        stickyMemoStateView.setText(stickyOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(stickyMemoStateView, stickyOn);
        String pinned = getPinnedMemo(this);
        pinnedMemoSubView.setText(TextUtils.isEmpty(pinned)
                ? "ランチャーで「!メモ」と打つとスリープ画面に1行ピン留め表示（現在：なし）"
                : "現在の付箋: 「" + pinned + "」（ランチャーで ! のみ入力で消去）");

        String tree = getObsidianTreeUri(this);
        boolean hasVault = !TextUtils.isEmpty(tree);
        obsidianFolderBadge.setText(hasVault ? "設定済み" : "選択 →");
        styleBadge(obsidianFolderBadge, hasVault);

        boolean newsOn = isNewsTabEnabled(this);
        newsTabStateView.setText(newsOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(newsTabStateView, newsOn);

        boolean briefOn = isBriefHomeEnabled(this);
        briefHomeStateView.setText(briefOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(briefHomeStateView, briefOn);

        boolean autoEinkOn = isEinkAutoModeEnabled(this);
        einkAutoModeStateView.setText(autoEinkOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(einkAutoModeStateView, autoEinkOn);

        boolean sysEinkOn = isSystemEinkOptEnabled(this);
        systemEinkOptStateView.setText(sysEinkOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(systemEinkOptStateView, sysEinkOn);

        boolean psOn = isPowerSaveEnabled(this);
        powerSaveStateView.setText(psOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(powerSaveStateView, psOn);
    }

    private void addAiOptionRow(LinearLayout root, String opt, String title, String subtitle) {
        TextView badge = new TextView(this);
        aiOptionViews.put(opt, badge);
        root.addView(makeActionRow(
                "E-Inkモード: " + title,
                subtitle + "（次にE-Inkモードにしたときから反映）",
                badge,
                null,
                () -> {
                    AiKeyToggle.setOption(this, opt, !AiKeyToggle.isOptionOn(this, opt));
                    refreshStates();
                }));
        root.addView(makeRule(1, 0xFFDDDDDD));
    }

    private void pollLearning() {
        uiHandler.postDelayed(() -> {
            if (isFinishing()) return;
            refreshStates();
            learnPolls++;
            if (AiKeyToggle.isLearning() && learnPolls < 32) {
                pollLearning();
            }
        }, 1000L);
    }

    private View makeActionRow(String title, String subtitle, TextView rightBadge,
                               TextView dynamicSubView, Runnable onTap) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(13), 0, dp(13));
        row.setOnClickListener(v -> onTap.run());

        LinearLayout textCol = new LinearLayout(this);
        textCol.setOrientation(LinearLayout.VERTICAL);
        textCol.setPadding(0, 0, dp(12), 0);

        TextView t = new TextView(this);
        t.setText(title);
        t.setTextColor(Color.BLACK);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        textCol.addView(t);

        TextView sub = dynamicSubView != null ? dynamicSubView : new TextView(this);
        if (dynamicSubView == null) {
            sub.setText(subtitle);
        }
        sub.setTextColor(0xFF555555);
        sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        sub.setPadding(0, dp(3), 0, 0);
        textCol.addView(sub);

        row.addView(textCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        row.addView(rightBadge);
        return row;
    }

    private void styleBadge(TextView tv, boolean active) {
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setPadding(dp(11), dp(6), dp(11), dp(6));
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(6));
        if (active) {
            bg.setColor(Color.BLACK);
            tv.setTextColor(Color.WHITE);
        } else {
            bg.setColor(Color.WHITE);
            bg.setStroke(dp(1) + 1, Color.BLACK);
            tv.setTextColor(Color.BLACK);
        }
        tv.setBackground(bg);
    }

    private TextView makeButton(String label) {
        TextView tv = new TextView(this);
        tv.setText(label);
        styleBadge(tv, false);
        return tv;
    }

    private View makeRule(int heightPx, int color) {
        View v = new View(this);
        v.setBackgroundColor(color);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, heightPx));
        return v;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
