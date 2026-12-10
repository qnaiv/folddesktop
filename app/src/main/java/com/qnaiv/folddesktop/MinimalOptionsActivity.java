package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.util.Arrays;
import java.util.List;

/**
 * Per-device settings for Minimal Phone / E-Ink features.
 * Defaults to ON only on Minimal Phone (Build.MODEL == "MP01") and OFF on other devices (e.g. razr fold).
 * Stored in "minimal_opts" SharedPreferences (not synced via GitHub sync.json).
 */
public class MinimalOptionsActivity extends Activity {

    private static final String PREFS = "minimal_opts";
    private static final String KEY_SLEEP_ENABLED = "sleep_enabled";
    private static final String KEY_NEWS_TAB_ENABLED = "news_tab_enabled";

    private TextView sleepStateView;
    private TextView newsTabStateView;

    public static boolean isMinimalPhoneDevice() {
        String model = Build.MODEL;
        return model != null && model.toUpperCase().contains("MP01");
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

    public static boolean isSleepEnabled(Context context) {
        if (context == null) context = currentAppContext();
        boolean def = isMinimalPhoneDevice();
        if (context == null) return def;
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_SLEEP_ENABLED, def);
    }

    public static void setSleepEnabled(Context context, boolean enabled) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_SLEEP_ENABLED, enabled).apply();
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

    public static boolean isNewsTabEnabled(Context context) {
        if (context == null) context = currentAppContext();
        boolean def = isMinimalPhoneDevice();
        if (context == null) return def;
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_NEWS_TAB_ENABLED, def);
    }

    public static void setNewsTabEnabled(Context context, boolean enabled) {
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_NEWS_TAB_ENABLED, enabled).apply();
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

        // Sync OS component state on open
        applyDreamComponentState(this, isSleepEnabled(this));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        int padH = dp(18);
        root.setPadding(padH, dp(18), padH, dp(18));

        // Top bar
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(0, 0, 0, dp(12));

        TextView titleTv = new TextView(this);
        titleTv.setText("Minimal / E-Ink 設定");
        titleTv.setTextColor(Color.BLACK);
        titleTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        titleTv.setTypeface(Typeface.DEFAULT_BOLD);
        topBar.addView(titleTv, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView backBtn = makeButton("戻る");
        backBtn.setOnClickListener(v -> finish());
        topBar.addView(backBtn);

        root.addView(topBar);
        root.addView(makeRule(dp(1) + 1, Color.BLACK));

        TextView deviceNote = new TextView(this);
        String model = Build.MODEL != null ? Build.MODEL : "Unknown";
        deviceNote.setText("この端末: " + model + (isMinimalPhoneDevice()
                ? "（Minimal Phone 判定：初期値 ON）"
                : "（通常端末判定：初期値 OFF）")
                + "\n※この設定は端末ごとに独立して保存され、GitHub同期では上書きされません。");
        deviceNote.setTextColor(0xFF444444);
        deviceNote.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
        deviceNote.setLineSpacing(dp(3), 1.05f);
        deviceNote.setPadding(0, dp(12), 0, dp(14));
        root.addView(deviceNote);

        root.addView(makeRule(1, 0xFFDDDDDD));

        // Toggle 1: Sleep screen (DreamService)
        sleepStateView = new TextView(this);
        View sleepRow = makeToggleRow(
                "E-Ink スリープ画面",
                "スリープ時に朝刊ニュース・天気・28日草グラフを表示（OFF時はOSからも無効化）",
                sleepStateView,
                () -> {
                    boolean next = !isSleepEnabled(this);
                    setSleepEnabled(this, next);
                    refreshStates();
                });
        root.addView(sleepRow);
        root.addView(makeRule(1, 0xFFDDDDDD));

        // Toggle 2: Eink2 News tab
        newsTabStateView = new TextView(this);
        View newsRow = makeToggleRow(
                "Eink2「ニュース」タブ",
                "Eink2テーマの上部メニューバーに「ニュース」タブを表示",
                newsTabStateView,
                () -> {
                    boolean next = !isNewsTabEnabled(this);
                    setNewsTabEnabled(this, next);
                    refreshStates();
                });
        root.addView(newsRow);
        root.addView(makeRule(1, 0xFFDDDDDD));

        // Shortcut to Android system Dream / Screensaver settings
        TextView sysDreamState = new TextView(this);
        sysDreamState.setText("開く →");
        styleBadge(sysDreamState, false);
        View sysDreamRow = makeActionRow(
                "OSのスクリーンセーバー設定",
                "Android標準のスクリーンセーバー選択画面を開きます",
                sysDreamState,
                () -> {
                    try {
                        startActivity(new Intent(Settings.ACTION_DREAM_SETTINGS));
                    } catch (Throwable ignored) {
                    }
                });
        root.addView(sysDreamRow);
        root.addView(makeRule(1, 0xFFDDDDDD));

        setContentView(root);
        refreshStates();
    }

    private void refreshStates() {
        boolean sleepOn = isSleepEnabled(this);
        sleepStateView.setText(sleepOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(sleepStateView, sleepOn);

        boolean newsOn = isNewsTabEnabled(this);
        newsTabStateView.setText(newsOn ? "入 (ON)" : "切 (OFF)");
        styleBadge(newsTabStateView, newsOn);
    }

    private View makeToggleRow(String title, String subtitle, TextView stateBadge, Runnable onTap) {
        return makeActionRow(title, subtitle, stateBadge, onTap);
    }

    private View makeActionRow(String title, String subtitle, TextView rightBadge, Runnable onTap) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(14), 0, dp(14));
        row.setOnClickListener(v -> onTap.run());

        LinearLayout textCol = new LinearLayout(this);
        textCol.setOrientation(LinearLayout.VERTICAL);
        textCol.setPadding(0, 0, dp(12), 0);

        TextView t = new TextView(this);
        t.setText(title);
        t.setTextColor(Color.BLACK);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        textCol.addView(t);

        TextView sub = new TextView(this);
        sub.setText(subtitle);
        sub.setTextColor(0xFF555555);
        sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        sub.setPadding(0, dp(3), 0, 0);
        textCol.addView(sub);

        row.addView(textCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        row.addView(rightBadge);
        return row;
    }

    private void styleBadge(TextView tv, boolean active) {
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setPadding(dp(12), dp(6), dp(12), dp(6));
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
