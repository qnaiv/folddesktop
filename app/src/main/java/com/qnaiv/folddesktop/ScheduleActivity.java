package com.qnaiv.folddesktop;

import android.Manifest;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Retro-OS E-Ink Schedule ("予定") desktop screen styled with E2Desktop wallpaper,
 * E2MenuBar, E2Window ("今日の予定" & "今後の予定"), E2Button, E2Chip, E2DottedLine, and E2HintBar.
 */
public class ScheduleActivity extends Activity {

    private static final int REQ_CALENDAR = 101;

    private FrameLayout menuBarSlot;
    private LinearLayout desktopColumn;
    private final SimpleDateFormat dayKeyFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private final SimpleDateFormat dayHeaderFmt = new SimpleDateFormat("M月d日(E)", Locale.JAPANESE);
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
        final long eventId;
        final String title;
        final String location;
        final long begin;
        final long end;
        final boolean allDay;

        EventRow(long eventId, String title, String location, long begin, long end, boolean allDay) {
            this.eventId = eventId;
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

        LinearLayout root = Eink2NavHelper.createDesktopRoot(this);

        menuBarSlot = new FrameLayout(this);
        menuBarSlot.addView(Eink2NavHelper.buildMenuBar(this, "予定"));
        root.addView(menuBarSlot, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);
        scroll.setClipToPadding(false);
        scroll.setOnScrollChangeListener((v, scrollX, scrollY, oldScrollX, oldScrollY) ->
                MinimalEinkHelper.pulseFastThenRestore(ScheduleActivity.this, 600L));

        desktopColumn = new LinearLayout(this);
        desktopColumn.setOrientation(LinearLayout.VERTICAL);
        desktopColumn.setClipToPadding(false);
        desktopColumn.setPadding(dp(14), dp(11), dp(14), dp(14));
        scroll.addView(desktopColumn, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));

        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        root.addView(Eink2NavHelper.buildHintBar(
                this,
                new String[][]{{"タップ", "予定を開く"}, {"戻る", "デスクトップ"}},
                "eink テーマ2"));

        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (menuBarSlot != null) {
            menuBarSlot.removeAllViews();
            menuBarSlot.addView(Eink2NavHelper.buildMenuBar(this, "予定"));
        }
        renderWindows();
    }

    @Override
    protected void onPause() {
        MinimalEinkHelper.setSlowModeNow(this);
        super.onPause();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_CALENDAR) {
            renderWindows();
        }
    }

    @Override
    public void onBackPressed() {
        Eink2NavHelper.navigateTo(this, "ホーム");
    }

    private void renderWindows() {
        desktopColumn.removeAllViews();

        Runnable goHome = () -> Eink2NavHelper.navigateTo(this, "ホーム");

        if (checkSelfPermission(Manifest.permission.READ_CALENDAR) != PackageManager.PERMISSION_GRANTED) {
            LinearLayout permBody = new LinearLayout(this);
            permBody.setOrientation(LinearLayout.VERTICAL);
            permBody.setPadding(dp(12), dp(12), dp(12), dp(14));

            TextView msg = new TextView(this);
            msg.setText("カレンダーの読み取り権限を許可すると予定が表示されます。");
            Eink2NavHelper.applyE2Text(msg, this, 14f, Eink2NavHelper.COLOR_INK, 0.5f);
            msg.setLineSpacing(dp(3), 1f);
            permBody.addView(msg);

            permBody.addView(new View(this), new LinearLayout.LayoutParams(1, dp(12)));

            LinearLayout btnRow = new LinearLayout(this);
            btnRow.setOrientation(LinearLayout.HORIZONTAL);
            btnRow.addView(Eink2NavHelper.createE2Button(this, "権限を許可", true, () ->
                    requestPermissions(new String[]{Manifest.permission.READ_CALENDAR}, REQ_CALENDAR)));
            btnRow.addView(new View(this), new LinearLayout.LayoutParams(dp(10), 1));
            btnRow.addView(Eink2NavHelper.createE2Button(this, "カレンダーを開く", false, this::openCalendarApp));
            permBody.addView(btnRow);

            desktopColumn.addView(Eink2NavHelper.wrapInE2Window(
                    this, "予定", true, goHome, permBody, false));
            return;
        }

        Date now = new Date();
        String todayKey = dayKeyFmt.format(now);
        Calendar tomCal = Calendar.getInstance();
        tomCal.add(Calendar.DAY_OF_YEAR, 1);
        String tomorrowKey = dayKeyFmt.format(tomCal.getTime());

        Map<String, List<EventRow>> grouped = queryUpcomingEvents(14);
        List<EventRow> todayEvents = grouped.containsKey(todayKey)
                ? grouped.get(todayKey)
                : Collections.<EventRow>emptyList();

        // --- Window 1: 今日の予定 ---
        LinearLayout todayBody = new LinearLayout(this);
        todayBody.setOrientation(LinearLayout.VERTICAL);

        LinearLayout todayTopRow = new LinearLayout(this);
        todayTopRow.setOrientation(LinearLayout.HORIZONTAL);
        todayTopRow.setGravity(Gravity.CENTER_VERTICAL);
        todayTopRow.setPadding(dp(12), dp(8), dp(12), dp(8));

        TextView todayDateTv = new TextView(this);
        todayDateTv.setText(dayHeaderFmt.format(now));
        Eink2NavHelper.applyE2Text(todayDateTv, this, 15f, Eink2NavHelper.COLOR_INK, 1f);
        todayTopRow.addView(todayDateTv);

        todayTopRow.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));
        todayTopRow.addView(Eink2NavHelper.createE2Chip(
                this, todayEvents.size() + "件", !todayEvents.isEmpty()));

        todayTopRow.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        todayTopRow.addView(Eink2NavHelper.createE2Button(
                this, "カレンダーを開く", true, this::openCalendarApp));

        todayBody.addView(todayTopRow);
        todayBody.addView(Eink2NavHelper.createSolidRule(this, 2));

        LinearLayout todayList = new LinearLayout(this);
        todayList.setOrientation(LinearLayout.VERTICAL);
        todayList.setPadding(dp(12), dp(6), dp(12), dp(8));

        if (todayEvents.isEmpty()) {
            TextView emptyToday = new TextView(this);
            emptyToday.setText("今日の予定はありません");
            Eink2NavHelper.applyE2Text(emptyToday, this, 14f, Eink2NavHelper.COLOR_INK, 0.5f);
            emptyToday.setPadding(dp(4), dp(6), dp(4), dp(6));
            todayList.addView(emptyToday);
        } else {
            for (int i = 0; i < todayEvents.size(); i++) {
                todayList.addView(buildEventRowView(todayEvents.get(i)));
                if (i < todayEvents.size() - 1) {
                    todayList.addView(Eink2NavHelper.createDottedLine(this));
                }
            }
        }
        todayBody.addView(todayList);

        desktopColumn.addView(Eink2NavHelper.wrapInE2Window(
                this, "今日の予定", true, goHome, todayBody, false));

        // 10dp desktop wallpaper gap between windows (matching Eink2PomodoroContent)
        desktopColumn.addView(new View(this), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(10)));

        // --- Window 2: 今後の予定 (明日〜14日間) ---
        LinearLayout upcomingBody = new LinearLayout(this);
        upcomingBody.setOrientation(LinearLayout.VERTICAL);

        int upcomingDayCount = 0;
        for (Map.Entry<String, List<EventRow>> entry : grouped.entrySet()) {
            String key = entry.getKey();
            if (key.equals(todayKey)) continue;
            List<EventRow> events = entry.getValue();
            if (events == null || events.isEmpty()) continue;

            if (upcomingDayCount > 0) {
                upcomingBody.addView(Eink2NavHelper.createSolidRule(this, 2));
            }
            upcomingDayCount++;

            LinearLayout daySection = new LinearLayout(this);
            daySection.setOrientation(LinearLayout.VERTICAL);
            daySection.setPadding(dp(12), dp(8), dp(12), dp(8));

            // Day header row
            LinearLayout dayHeader = new LinearLayout(this);
            dayHeader.setOrientation(LinearLayout.HORIZONTAL);
            dayHeader.setGravity(Gravity.CENTER_VERTICAL);
            dayHeader.setPadding(0, 0, 0, dp(4));

            Date sampleDate = new Date(events.get(0).begin);
            TextView dateTv = new TextView(this);
            dateTv.setText(dayHeaderFmt.format(sampleDate));
            Eink2NavHelper.applyE2Text(dateTv, this, 14f, Eink2NavHelper.COLOR_INK, 1f);
            dayHeader.addView(dateTv);

            if (key.equals(tomorrowKey)) {
                dayHeader.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));
                dayHeader.addView(Eink2NavHelper.createE2Chip(this, "明日", false));
            }

            dayHeader.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));

            TextView cntTv = new TextView(this);
            cntTv.setText(events.size() + "件");
            Eink2NavHelper.applyE2Text(cntTv, this, 12f, Eink2NavHelper.COLOR_INK, 0f);
            dayHeader.addView(cntTv);

            daySection.addView(dayHeader);
            daySection.addView(Eink2NavHelper.createDottedLine(this));

            for (int i = 0; i < events.size(); i++) {
                daySection.addView(buildEventRowView(events.get(i)));
                if (i < events.size() - 1) {
                    daySection.addView(Eink2NavHelper.createDottedLine(this));
                }
            }

            upcomingBody.addView(daySection);
        }

        if (upcomingDayCount == 0) {
            TextView emptyUpcoming = new TextView(this);
            emptyUpcoming.setText("明日以降の予定はありません（14日間）");
            Eink2NavHelper.applyE2Text(emptyUpcoming, this, 14f, Eink2NavHelper.COLOR_INK, 0.5f);
            emptyUpcoming.setPadding(dp(16), dp(14), dp(16), dp(14));
            upcomingBody.addView(emptyUpcoming);
        }

        desktopColumn.addView(Eink2NavHelper.wrapInE2Window(
                this, "今後の予定", false, null, upcomingBody, false));
    }

    private View buildEventRowView(final EventRow ev) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.TOP);
        row.setPadding(dp(4), dp(7), dp(4), dp(7));
        row.setOnClickListener(v -> openEventOrCalendar(ev));

        TextView timeTv = new TextView(this);
        String timeText = ev.allDay
                ? "終日"
                : (timeFmt.format(new Date(ev.begin)) + "-" + timeFmt.format(new Date(ev.end)));
        timeTv.setText(timeText);
        Eink2NavHelper.applyE2Text(timeTv, this, 13f, Eink2NavHelper.COLOR_INK, 0f);
        row.addView(timeTv, new LinearLayout.LayoutParams(
                dp(92), LinearLayout.LayoutParams.WRAP_CONTENT));

        row.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));

        LinearLayout detailCol = new LinearLayout(this);
        detailCol.setOrientation(LinearLayout.VERTICAL);

        TextView titleTv = new TextView(this);
        titleTv.setText(ev.title);
        Eink2NavHelper.applyE2Text(titleTv, this, 14.5f, Eink2NavHelper.COLOR_INK, 0f);
        detailCol.addView(titleTv);

        if (!TextUtils.isEmpty(ev.location)) {
            TextView locTv = new TextView(this);
            locTv.setText("@ " + ev.location);
            Eink2NavHelper.applyE2Text(locTv, this, 12f, Eink2NavHelper.COLOR_INK, 0f);
            locTv.setSingleLine(true);
            locTv.setEllipsize(TextUtils.TruncateAt.END);
            locTv.setPadding(0, dp(2), 0, 0);
            detailCol.addView(locTv);
        }

        row.addView(detailCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        return row;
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
                    CalendarContract.Instances.EVENT_ID,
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
                        long eventId = c.getLong(0);
                        String title = c.getString(1);
                        if (title == null || title.trim().isEmpty()) continue;
                        String loc = c.getString(2);
                        long begin = c.getLong(3);
                        long end = c.getLong(4);
                        boolean allDay = c.getInt(5) != 0;
                        String dayKey = dayKeyFmt.format(new Date(begin));
                        List<EventRow> list = map.get(dayKey);
                        if (list == null) {
                            list = new ArrayList<>();
                            map.put(dayKey, list);
                        }
                        list.add(new EventRow(
                                eventId,
                                title.trim(),
                                loc != null ? loc.trim() : "",
                                begin,
                                end,
                                allDay));
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return map;
    }

    private void openEventOrCalendar(EventRow ev) {
        try {
            if (ev.eventId > 0) {
                Uri uri = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, ev.eventId);
                Intent intent = new Intent(Intent.ACTION_VIEW).setData(uri);
                intent.putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, ev.begin);
                intent.putExtra(CalendarContract.EXTRA_EVENT_END_TIME, ev.end);
                startActivity(intent);
                return;
            }
        } catch (Throwable ignored) {
        }
        openCalendarApp();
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

    private int dp(int value) {
        return Eink2NavHelper.dp(this, value);
    }
}
