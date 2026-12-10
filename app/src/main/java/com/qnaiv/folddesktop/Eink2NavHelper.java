package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.BatteryManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Shared E-Ink top menu bar matching Eink2Kt.E2MenuBar so ScheduleActivity and NewsActivity
 * behave as seamless sibling tabs of ホーム / 予定 / 集中 / ニュース / 設定.
 */
public final class Eink2NavHelper {

    private Eink2NavHelper() {}

    public static View buildMenuBar(final Activity activity, final String activeTab) {
        LinearLayout wrapper = new LinearLayout(activity);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        wrapper.setBackgroundColor(Color.WHITE);

        LinearLayout bar = new LinearLayout(activity);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(activity, 12), dp(activity, 8), dp(activity, 12), dp(activity, 8));

        // "FD" black square badge
        TextView fd = new TextView(activity);
        fd.setText("FD");
        fd.setTextColor(Color.WHITE);
        fd.setBackgroundColor(Color.BLACK);
        fd.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        fd.setTypeface(Typeface.DEFAULT_BOLD);
        fd.setPadding(dp(activity, 5), dp(activity, 2), dp(activity, 5), dp(activity, 2));
        fd.setOnClickListener(v -> navigateTo(activity, "ホーム"));
        LinearLayout.LayoutParams fdLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        fdLp.rightMargin = dp(activity, 10);
        bar.addView(fd, fdLp);

        List<String> labels = MinimalOptionsActivity.getEink2MenuLabels();
        for (final String label : labels) {
            boolean isActive = label.equals(activeTab);
            TextView tab = new TextView(activity);
            tab.setText(label);
            tab.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            tab.setTypeface(isActive ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tab.setPadding(dp(activity, 7), dp(activity, 3), dp(activity, 7), dp(activity, 3));
            if (isActive) {
                tab.setBackgroundColor(Color.BLACK);
                tab.setTextColor(Color.WHITE);
            } else {
                tab.setBackgroundColor(Color.WHITE);
                tab.setTextColor(Color.BLACK);
                tab.setOnClickListener(v -> navigateTo(activity, label));
            }
            LinearLayout.LayoutParams tabLp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tabLp.rightMargin = dp(activity, 4);
            bar.addView(tab, tabLp);
        }

        View spacer = new View(activity);
        bar.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1f));

        // Clock + Battery on the right (matching E2MenuBar)
        TextView status = new TextView(activity);
        status.setText(readClockAndBattery(activity));
        status.setTextColor(Color.BLACK);
        status.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        status.setFontFeatureSettings("tnum");
        bar.addView(status);

        wrapper.addView(bar);

        View rule = new View(activity);
        rule.setBackgroundColor(Color.BLACK);
        wrapper.addView(rule, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(activity, 1) + 1));

        return wrapper;
    }

    public static void navigateTo(Activity current, String targetTab) {
        try {
            if ("予定".equals(targetTab)) {
                if (!(current instanceof ScheduleActivity)) {
                    Intent i = new Intent(current, ScheduleActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    current.startActivity(i);
                    current.overridePendingTransition(0, 0);
                    if (!(current.getClass().getName().endsWith("MainActivity"))) {
                        current.finish();
                        current.overridePendingTransition(0, 0);
                    }
                }
                return;
            }
            if ("ニュース".equals(targetTab)) {
                if (!(current instanceof NewsActivity)) {
                    Intent i = new Intent(current, NewsActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    current.startActivity(i);
                    current.overridePendingTransition(0, 0);
                    if (!(current.getClass().getName().endsWith("MainActivity"))) {
                        current.finish();
                        current.overridePendingTransition(0, 0);
                    }
                }
                return;
            }

            // Reset FocusNav.pomoOpen when going back to ホーム or 設定
            if ("ホーム".equals(targetTab) || "設定".equals(targetTab)) {
                try {
                    Class<?> fnCls = Class.forName("com.qnaiv.folddesktop.FocusNav");
                    Object fnInst = fnCls.getField("INSTANCE").get(null);
                    fnCls.getMethod("setPomoOpen", boolean.class).invoke(fnInst, false);
                } catch (Throwable ignored) {
                }
            }

            Class<?> mainCls = Class.forName("com.qnaiv.folddesktop.MainActivity");
            Intent intent = new Intent(current, mainCls);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if ("集中".equals(targetTab)) {
                intent.putExtra("open_pomo", true);
            } else if ("設定".equals(targetTab)) {
                intent.putExtra("open_settings", true);
            }
            current.startActivity(intent);
            current.overridePendingTransition(0, 0);
            if (!current.getClass().equals(mainCls)) {
                current.finish();
                current.overridePendingTransition(0, 0);
            }
        } catch (Throwable ignored) {
        }
    }

    private static String readClockAndBattery(Context ctx) {
        String time = new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
        try {
            BatteryManager bm = (BatteryManager) ctx.getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                int pct = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                if (pct >= 0) {
                    return time + "  " + pct + "%";
                }
            }
        } catch (Throwable ignored) {
        }
        return time;
    }

    public static int dp(Context ctx, int value) {
        return Math.round(value * ctx.getResources().getDisplayMetrics().density);
    }
}
