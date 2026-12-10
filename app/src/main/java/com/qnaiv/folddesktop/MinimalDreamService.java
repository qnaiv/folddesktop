package com.qnaiv.folddesktop;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.BatteryManager;
import android.provider.CalendarContract;
import android.service.dreams.DreamService;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * E-Ink optimized DreamService (sleep/lock screen) for Minimal Phone.
 * Updates once per minute (ACTION_TIME_TICK) without forcing backlight on.
 */
public class MinimalDreamService extends DreamService {

    private TextView timeView;
    private TextView dateBatteryView;
    private TextView weatherView;
    private TextView calendarView;
    private TextView notifView;

    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("M月d日 (E)", Locale.JAPANESE);
    private final SimpleDateFormat eventTimeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());

    private boolean receiverRegistered = false;

    private final BroadcastReceiver timeTickReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            updateDisplay();
        }
    };

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(false);
        setFullscreen(true);
        setScreenBright(false);

        int pad = dp(24);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFFFFFFFF);
        root.setPadding(pad, dp(32), pad, dp(24));

        timeView = new TextView(this);
        timeView.setTextColor(0xFF000000);
        timeView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 64f);
        timeView.setTypeface(Typeface.DEFAULT_BOLD);
        timeView.setGravity(Gravity.START);
        root.addView(timeView);

        dateBatteryView = new TextView(this);
        dateBatteryView.setTextColor(0xFF222222);
        dateBatteryView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        dateBatteryView.setPadding(0, dp(2), 0, dp(12));
        root.addView(dateBatteryView);

        weatherView = new TextView(this);
        weatherView.setTextColor(0xFF222222);
        weatherView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
        weatherView.setPadding(0, 0, 0, dp(16));
        root.addView(weatherView);

        root.addView(makeDivider());

        TextView calHeader = makeSectionHeader("予定");
        root.addView(calHeader);

        calendarView = new TextView(this);
        calendarView.setTextColor(0xFF000000);
        calendarView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
        calendarView.setLineSpacing(dp(4), 1.0f);
        calendarView.setPadding(0, dp(4), 0, dp(16));
        root.addView(calendarView);

        root.addView(makeDivider());

        TextView notifHeader = makeSectionHeader("通知");
        root.addView(notifHeader);

        notifView = new TextView(this);
        notifView.setTextColor(0xFF000000);
        notifView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
        notifView.setLineSpacing(dp(4), 1.0f);
        notifView.setPadding(0, dp(4), 0, 0);
        root.addView(notifView);

        setContentView(root);
        updateDisplay();
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        if (!receiverRegistered) {
            registerReceiver(timeTickReceiver, new IntentFilter(Intent.ACTION_TIME_TICK));
            receiverRegistered = true;
        }
        updateDisplay();
    }

    @Override
    public void onDreamingStopped() {
        if (receiverRegistered) {
            try {
                unregisterReceiver(timeTickReceiver);
            } catch (Throwable ignored) {
            }
            receiverRegistered = false;
        }
        super.onDreamingStopped();
    }

    private View makeDivider() {
        View v = new View(this);
        v.setBackgroundColor(0xFFCCCCCC);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(1));
        lp.bottomMargin = dp(12);
        v.setLayoutParams(lp);
        return v;
    }

    private TextView makeSectionHeader(String title) {
        TextView tv = new TextView(this);
        tv.setText(title);
        tv.setTextColor(0xFF444444);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        return tv;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void updateDisplay() {
        Date now = new Date();
        timeView.setText(timeFormat.format(now));
        dateBatteryView.setText(dateFormat.format(now) + "   |   " + readBatteryText());

        String weather = readWeatherText();
        if (TextUtils.isEmpty(weather)) {
            weatherView.setVisibility(View.GONE);
        } else {
            weatherView.setVisibility(View.VISIBLE);
            weatherView.setText(weather);
        }

        calendarView.setText(readUpcomingCalendar());
        notifView.setText(readRecentNotifications());
    }

    private String readBatteryText() {
        try {
            BatteryManager bm = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                int level = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                boolean charging = bm.isCharging();
                return (charging ? "充電中 " : "電池 ") + level + "%";
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    private String readWeatherText() {
        try {
            SharedPreferences sp = getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String raw = sp.getString("weather_json", null);
            if (raw == null || raw.isEmpty()) return "";
            JSONObject o = new JSONObject(raw);
            double cur = o.optDouble("cur", Double.NaN);
            String label = o.optString("label", "");
            if (!Double.isNaN(cur)) {
                String temp = String.format(Locale.US, "%.1f°C", cur);
                return label.isEmpty() ? temp : (temp + "  " + label);
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    private String readUpcomingCalendar() {
        if (checkSelfPermission(Manifest.permission.READ_CALENDAR) != PackageManager.PERMISSION_GRANTED) {
            return "カレンダー権限なし";
        }
        try {
            long nowMs = System.currentTimeMillis();
            long endMs = nowMs + 24L * 60L * 60L * 1000L;
            Uri.Builder builder = CalendarContract.Instances.CONTENT_URI.buildUpon();
            ContentUris.appendId(builder, nowMs);
            ContentUris.appendId(builder, endMs);

            String[] proj = new String[]{
                    CalendarContract.Instances.TITLE,
                    CalendarContract.Instances.BEGIN,
                    CalendarContract.Instances.ALL_DAY
            };
            List<String> lines = new ArrayList<>();
            try (Cursor c = getContentResolver().query(
                    builder.build(), proj, null, null, CalendarContract.Instances.BEGIN + " ASC")) {
                if (c != null) {
                    while (c.moveToNext() && lines.size() < 3) {
                        String title = c.getString(0);
                        long begin = c.getLong(1);
                        boolean allDay = c.getInt(2) != 0;
                        if (title == null || title.trim().isEmpty()) continue;
                        String prefix = allDay ? "終日" : eventTimeFormat.format(new Date(begin));
                        lines.add("• " + prefix + "  " + title.trim());
                    }
                }
            }
            if (lines.isEmpty()) {
                return "24時間以内の予定なし";
            }
            return TextUtils.join("\n", lines);
        } catch (Throwable t) {
            return "予定を取得できません";
        }
    }

    private String readRecentNotifications() {
        try {
            SharedPreferences sp = getSharedPreferences("notiflog", Context.MODE_PRIVATE);
            String raw = sp.getString("items", "");
            if (raw == null || raw.isEmpty()) {
                return "新しい通知なし";
            }
            JSONArray arr = new JSONArray(raw);
            if (arr.length() == 0) {
                return "新しい通知なし";
            }
            PackageManager pm = getPackageManager();
            List<String> lines = new ArrayList<>();
            for (int i = arr.length() - 1; i >= 0 && lines.size() < 4; i--) {
                JSONObject o = arr.optJSONObject(i);
                if (o == null) continue;
                String pkg = o.optString("p", "");
                String title = o.optString("h", "");
                String text = o.optString("x", "");
                String appName = resolveAppName(pm, pkg);
                String body = !title.isEmpty() ? title : text;
                if (!title.isEmpty() && !text.isEmpty() && !text.equals(title)) {
                    body = title + ": " + text;
                }
                if (body.length() > 42) {
                    body = body.substring(0, 42) + "…";
                }
                lines.add("• [" + appName + "] " + body);
            }
            if (lines.isEmpty()) {
                return "新しい通知なし";
            }
            return TextUtils.join("\n", lines);
        } catch (Throwable t) {
            return "通知を取得できません";
        }
    }

    private String resolveAppName(PackageManager pm, String pkg) {
        if (pkg == null || pkg.isEmpty()) return "App";
        try {
            ApplicationInfo ai = pm.getApplicationInfo(pkg, 0);
            CharSequence label = pm.getApplicationLabel(ai);
            if (label != null && label.length() > 0) {
                return label.toString();
            }
        } catch (Throwable ignored) {
        }
        int idx = pkg.lastIndexOf('.');
        return idx >= 0 ? pkg.substring(idx + 1) : pkg;
    }
}
