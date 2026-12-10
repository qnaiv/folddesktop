package com.qnaiv.folddesktop;

import android.Manifest;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Clean full-screen E-Ink Schedule ("予定") tab without hatched modal scrim or covered tabs.
 * Accessible from any Eink2 tab (including 集中).
 */
public class ScheduleActivity extends Activity {

    private LinearLayout contentContainer;
    private final SimpleDateFormat dayKeyFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private final SimpleDateFormat dayHeaderFmt = new SimpleDateFormat("M月d日 (E)", Locale.JAPANESE);
    private final SimpleDateFormat timeFmt = new SimpleDateFormat("HH:mm", Locale.US);

    public static final class OpenAction implements Function0<Unit> {
        public static final OpenAction INSTANCE = new OpenAction();
        private OpenAction() {}

        @Override
        public Unit invoke() {
            try {
                Context ctx = (Context) Class.forName("android.app.ActivityThread")
                        .getMethod("currentApplication")
                        .invoke(null);
                if (ctx != null) {
                    Intent intent = new Intent(ctx, ScheduleActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    ctx.startActivity(intent);
                }
            } catch (Throwable ignored) {
            }
            return Unit.INSTANCE;
        }
    }

    private static final class EventRow {
        final String title;
        final String location;
        final long begin;
        final long end;
        final boolean allDay;

        EventRow(String title, String location, long begin, long end, boolean allDay) {
            this.title = title;
            this.location = location;
            this.begin = begin;
            this.end = end;
            this.allDay = allDay;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);

        // Unified E2MenuBar at the top (never overlapped, no hatched scrim!)
        root.addView(Eink2NavHelper.buildMenuBar(this, "予定"));

        // Sub-toolbar: Title + Open Calendar App button
        LinearLayout subBar = new LinearLayout(this);
        subBar.setOrientation(LinearLayout.HORIZONTAL);
        subBar.setGravity(Gravity.CENTER_VERTICAL);
        int padH = dp(16);
        subBar.setPadding(padH, dp(10), padH, dp(10));

        TextView subTitle = new TextView(this);
        subTitle.setText("今後14日間の予定");
        subTitle.setTextColor(Color.BLACK);
        subTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
        subTitle.setTypeface(Typeface.DEFAULT_BOLD);
        subBar.addView(subTitle, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView openCalBtn = makeOutlinedButton("カレンダーを開く");
        openCalBtn.setOnClickListener(v -> openCalendarApp());
        subBar.addView(openCalBtn);

        root.addView(subBar);
        root.addView(makeRule(1, 0xFFCCCCCC));

        ScrollView scroll = new ScrollView(this);
        contentContainer = new LinearLayout(this);
        contentContainer.setOrientation(LinearLayout.VERTICAL);
        contentContainer.setPadding(padH, dp(8), padH, dp(20));
        scroll.addView(contentContainer);

        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderSchedule();
    }

    private void renderSchedule() {
        contentContainer.removeAllViews();
        if (checkSelfPermission(Manifest.permission.READ_CALENDAR) != PackageManager.PERMISSION_GRANTED) {
            TextView msg = new TextView(this);
            msg.setText("カレンダーの読み取り権限がありません。「設定 → 権限」または端末設定から許可してください。");
            msg.setTextColor(Color.BLACK);
            msg.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            msg.setPadding(0, dp(16), 0, dp(16));
            contentContainer.addView(msg);
            return;
        }

        Map<String, List<EventRow>> grouped = queryUpcomingEvents(14);
        if (grouped.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("今後14日間の予定はありません。");
            empty.setTextColor(0xFF444444);
            empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
            empty.setPadding(0, dp(20), 0, dp(20));
            contentContainer.addView(empty);
            return;
        }

        String todayKey = dayKeyFmt.format(new Date());
        Calendar tomCal = Calendar.getInstance();
        tomCal.add(Calendar.DAY_OF_YEAR, 1);
        String tomorrowKey = dayKeyFmt.format(tomCal.getTime());

        Typeface mediumTf = Typeface.create("sans-serif-medium", Typeface.NORMAL);

        for (Map.Entry<String, List<EventRow>> entry : grouped.entrySet()) {
            String key = entry.getKey();
            List<EventRow> events = entry.getValue();
            if (events.isEmpty()) continue;

            String prefix = "";
            if (key.equals(todayKey)) prefix = "今日 · ";
            else if (key.equals(tomorrowKey)) prefix = "明日 · ";

            Date sampleDate = new Date(events.get(0).begin);
            TextView dayHeader = new TextView(this);
            dayHeader.setText(prefix + dayHeaderFmt.format(sampleDate));
            dayHeader.setTextColor(Color.BLACK);
            dayHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
            dayHeader.setTypeface(Typeface.DEFAULT_BOLD);
            dayHeader.setPadding(0, dp(12), 0, dp(4));
            contentContainer.addView(dayHeader);
            contentContainer.addView(makeRule(dp(1), Color.BLACK));

            for (int i = 0; i < events.size(); i++) {
                EventRow ev = events.get(i);
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.TOP);
                row.setPadding(0, dp(8), 0, dp(8));

                TextView timeTv = new TextView(this);
                String timeText = ev.allDay
                        ? "終日"
                        : (timeFmt.format(new Date(ev.begin)) + "–" + timeFmt.format(new Date(ev.end)));
                timeTv.setText(timeText);
                timeTv.setTextColor(0xFF333333);
                timeTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
                timeTv.setTypeface(Typeface.DEFAULT_BOLD);
                timeTv.setFontFeatureSettings("tnum");
                row.addView(timeTv, new LinearLayout.LayoutParams(
                        dp(94), LinearLayout.LayoutParams.WRAP_CONTENT));

                LinearLayout detailCol = new LinearLayout(this);
                detailCol.setOrientation(LinearLayout.VERTICAL);

                TextView titleTv = new TextView(this);
                titleTv.setText(ev.title);
                titleTv.setTextColor(Color.BLACK);
                titleTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
                titleTv.setTypeface(mediumTf);
                detailCol.addView(titleTv);

                if (!TextUtils.isEmpty(ev.location)) {
                    TextView locTv = new TextView(this);
                    locTv.setText(ev.location);
                    locTv.setTextColor(0xFF555555);
                    locTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
                    locTv.setSingleLine(true);
                    locTv.setEllipsize(TextUtils.TruncateAt.END);
                    detailCol.addView(locTv);
                }

                row.addView(detailCol, new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                contentContainer.addView(row);
                if (i < events.size() - 1) {
                    contentContainer.addView(makeRule(1, 0xFFE2E2E2));
                }
            }
        }
    }

    private Map<String, List<EventRow>> queryUpcomingEvents(int days) {
        Map<String, List<EventRow>> map = new LinkedHashMap<>();
        try {
            Calendar startCal = Calendar.getInstance();
            startCal.set(Calendar.HOUR_OF_DAY, 0);
            startCal.set(Calendar.MINUTE, 0);
            startCal.set(Calendar.SECOND, 0);
            startCal.set(Calendar.MILLISECOND, 0);
            long startMs = startCal.getTimeInMillis();
            long endMs = startMs + days * 24L * 60L * 60L * 1000L;

            Uri.Builder builder = CalendarContract.Instances.CONTENT_URI.buildUpon();
            ContentUris.appendId(builder, startMs);
            ContentUris.appendId(builder, endMs);

            String[] proj = new String[]{
                    CalendarContract.Instances.TITLE,
                    CalendarContract.Instances.EVENT_LOCATION,
                    CalendarContract.Instances.BEGIN,
                    CalendarContract.Instances.END,
                    CalendarContract.Instances.ALL_DAY
            };
            try (Cursor c = getContentResolver().query(
                    builder.build(), proj, null, null,
                    CalendarContract.Instances.BEGIN + " ASC")) {
                if (c != null) {
                    while (c.moveToNext()) {
                        String title = c.getString(0);
                        if (title == null || title.trim().isEmpty()) continue;
                        String loc = c.getString(1);
                        long begin = c.getLong(2);
                        long end = c.getLong(3);
                        boolean allDay = c.getInt(4) != 0;
                        String dayKey = dayKeyFmt.format(new Date(begin));
                        List<EventRow> list = map.get(dayKey);
                        if (list == null) {
                            list = new ArrayList<>();
                            map.put(dayKey, list);
                        }
                        list.add(new EventRow(title.trim(), loc != null ? loc.trim() : "", begin, end, allDay));
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return map;
    }

    private void openCalendarApp() {
        try {
            PackageManager pm = getPackageManager();
            Intent fossify = pm.getLaunchIntentForPackage("org.fossify.calendar");
            if (fossify != null) {
                startActivity(fossify);
                return;
            }
            Uri.Builder builder = CalendarContract.CONTENT_URI.buildUpon().appendPath("time");
            ContentUris.appendId(builder, System.currentTimeMillis());
            Intent calIntent = new Intent(Intent.ACTION_VIEW).setData(builder.build());
            startActivity(calIntent);
        } catch (Throwable ignored) {
        }
    }

    private TextView makeOutlinedButton(String label) {
        TextView tv = new TextView(this);
        tv.setText(label);
        tv.setTextColor(Color.BLACK);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setPadding(dp(10), dp(5), dp(10), dp(5));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setStroke(dp(1) + 1, Color.BLACK);
        tv.setBackground(bg);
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
