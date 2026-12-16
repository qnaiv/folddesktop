package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Small native-view helpers shared by the sleep/usage/restriction screens. */
public final class SleepUi {

    public static final int BG = 0xFFFBF9F4;        // light paper
    public static final int INK = 0xFF1C1A17;       // near-black text
    public static final int MUTED = 0xFF6E675C;     // secondary text
    public static final int LINE = 0xFFD8D2C4;      // hairline
    public static final int ACCENT = 0xFFB3541E;    // persimmon-ish accent

    private SleepUi() {}

    public static int dp(Context ctx, float v) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v,
                ctx.getResources().getDisplayMetrics());
    }

    public static TextView tv(Context ctx, String text, float sp, boolean bold, int color) {
        TextView t = new TextView(ctx);
        t.setText(text);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        return t;
    }

    public static TextView tv(Context ctx, String text, float sp, boolean bold) {
        return tv(ctx, text, sp, bold, INK);
    }

    public static void padTop(View v, Context ctx, float dpVal) {
        v.setPadding(v.getPaddingLeft(), v.getPaddingTop() + dp(ctx, dpVal),
                v.getPaddingRight(), v.getPaddingBottom());
    }

    public static View divider(Context ctx) {
        View v = new View(ctx);
        v.setBackgroundColor(LINE);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, Math.max(1, dp(ctx, 1)));
        lp.topMargin = dp(ctx, 10);
        lp.bottomMargin = dp(ctx, 10);
        v.setLayoutParams(lp);
        return v;
    }

    public static Button button(Context ctx, String label) {
        Button b = new Button(ctx);
        b.setText(label);
        b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        b.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        return b;
    }

    public static String appLabel(Context ctx, String pkg) {
        try {
            PackageManager pm = ctx.getPackageManager();
            ApplicationInfo ai = pm.getApplicationInfo(pkg, 0);
            CharSequence label = pm.getApplicationLabel(ai);
            if (label != null && label.length() > 0) return label.toString();
        } catch (Throwable ignored) {
        }
        return pkg;
    }

    public static String formatDuration(long ms) {
        long min = Math.max(0, ms / 60_000L);
        long h = min / 60;
        long m = min % 60;
        if (h > 0) return h + "時間" + (m > 0 ? m + "分" : "");
        return m + "分";
    }

    public static String formatMinutes(long totalMin) {
        long h = totalMin / 60;
        long m = totalMin % 60;
        if (h > 0) return h + "時間" + (m > 0 ? m + "分" : "");
        return m + "分";
    }

    public static String formatTimeOfDay(long ms) {
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.setTimeInMillis(ms);
        return String.format(java.util.Locale.JAPAN, "%d:%02d",
                c.get(java.util.Calendar.HOUR_OF_DAY), c.get(java.util.Calendar.MINUTE));
    }
}
