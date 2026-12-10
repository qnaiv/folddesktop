package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.service.dreams.DreamService;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Zero-Realtime Static E-Ink DreamService (Daily Edition + Pomodoro + Habits).
 * Omits clock/notifications so the static E-Ink snapshot never looks stale.
 */
public class MinimalDreamService extends DreamService {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";
    private static final long NEWS_CACHE_MS = 60L * 60L * 1000L;

    private TextView dayOfWeekView;
    private TextView dateView;
    private TextView weatherMainView;
    private TextView weatherSubView;
    private TextView sunTimesView;
    private LinearLayout newsContainer;

    private TextView pomoValueView;
    private TextView pomoSubView;
    private SegmentBarView pomoBarView;

    private TextView habitValueView;
    private TextView habitSubView;
    private SegmentBarView habitBarView;

    private final SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.US);
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MM.dd", Locale.US);
    private final SimpleDateFormat ymdFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean fetchingNews = false;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(false);
        setFullscreen(true);
        setScreenBright(false);

        int padH = dp(20);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        root.setPadding(padH, dp(22), padH, dp(18));

        // Header: FRIDAY / 12.11 (left) + Weather & Sunrise/Sunset (right)
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.BOTTOM);
        header.setPadding(0, 0, 0, dp(12));

        LinearLayout dateCol = new LinearLayout(this);
        dateCol.setOrientation(LinearLayout.VERTICAL);

        dayOfWeekView = new TextView(this);
        dayOfWeekView.setTextColor(0xFF555555);
        dayOfWeekView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        dayOfWeekView.setTypeface(Typeface.DEFAULT_BOLD);
        dayOfWeekView.setLetterSpacing(0.14f);
        dateCol.addView(dayOfWeekView);

        dateView = new TextView(this);
        dateView.setTextColor(Color.BLACK);
        dateView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 42f);
        dateView.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        dateView.setLetterSpacing(-0.04f);
        dateView.setFontFeatureSettings("tnum");
        dateView.setIncludeFontPadding(false);
        dateCol.addView(dateView);

        header.addView(dateCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout weatherCol = new LinearLayout(this);
        weatherCol.setOrientation(LinearLayout.VERTICAL);
        weatherCol.setGravity(Gravity.END);

        weatherMainView = new TextView(this);
        weatherMainView.setTextColor(Color.BLACK);
        weatherMainView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19f);
        weatherMainView.setTypeface(Typeface.DEFAULT_BOLD);
        weatherMainView.setGravity(Gravity.END);
        weatherCol.addView(weatherMainView);

        weatherSubView = new TextView(this);
        weatherSubView.setTextColor(0xFF444444);
        weatherSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        weatherSubView.setGravity(Gravity.END);
        weatherSubView.setPadding(0, dp(2), 0, 0);
        weatherCol.addView(weatherSubView);

        sunTimesView = new TextView(this);
        sunTimesView.setTextColor(0xFF555555);
        sunTimesView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        sunTimesView.setFontFeatureSettings("tnum");
        sunTimesView.setGravity(Gravity.END);
        sunTimesView.setPadding(0, dp(2), 0, 0);
        weatherCol.addView(sunTimesView);

        header.addView(weatherCol);
        root.addView(header);
        root.addView(makeRule(dp(1), Color.BLACK, dp(10)));

        // TOP NEWS section
        root.addView(makeSectionLabel("TOP NEWS"));
        newsContainer = new LinearLayout(this);
        newsContainer.setOrientation(LinearLayout.VERTICAL);
        root.addView(newsContainer);

        // Flexible spacer
        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // POMODORO + HABITS 2-column grid
        root.addView(makeRule(dp(1), Color.BLACK, dp(10)));
        LinearLayout statsGrid = new LinearLayout(this);
        statsGrid.setOrientation(LinearLayout.HORIZONTAL);
        statsGrid.setPadding(0, 0, 0, dp(12));

        // Left: Pomodoro
        LinearLayout pomoCol = new LinearLayout(this);
        pomoCol.setOrientation(LinearLayout.VERTICAL);
        pomoCol.setPadding(0, 0, dp(12), 0);
        pomoCol.addView(makeSectionLabel("POMODORO"));

        pomoValueView = new TextView(this);
        pomoValueView.setTextColor(Color.BLACK);
        pomoValueView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        pomoValueView.setTypeface(Typeface.DEFAULT_BOLD);
        pomoValueView.setFontFeatureSettings("tnum");
        pomoCol.addView(pomoValueView);

        pomoBarView = new SegmentBarView(this);
        LinearLayout.LayoutParams pBarLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(8));
        pBarLp.topMargin = dp(5);
        pBarLp.bottomMargin = dp(4);
        pomoCol.addView(pomoBarView, pBarLp);

        pomoSubView = new TextView(this);
        pomoSubView.setTextColor(0xFF555555);
        pomoSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        pomoSubView.setFontFeatureSettings("tnum");
        pomoCol.addView(pomoSubView);

        statsGrid.addView(pomoCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        // Vertical divider
        View vDiv = new View(this);
        vDiv.setBackgroundColor(0xFFCCCCCC);
        statsGrid.addView(vDiv, new LinearLayout.LayoutParams(
                1, LinearLayout.LayoutParams.MATCH_PARENT));

        // Right: Habits
        LinearLayout habitCol = new LinearLayout(this);
        habitCol.setOrientation(LinearLayout.VERTICAL);
        habitCol.setPadding(dp(12), 0, 0, 0);
        habitCol.addView(makeSectionLabel("HABITS"));

        habitValueView = new TextView(this);
        habitValueView.setTextColor(Color.BLACK);
        habitValueView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        habitValueView.setTypeface(Typeface.DEFAULT_BOLD);
        habitValueView.setFontFeatureSettings("tnum");
        habitCol.addView(habitValueView);

        habitBarView = new SegmentBarView(this);
        LinearLayout.LayoutParams hBarLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(8));
        hBarLp.topMargin = dp(5);
        hBarLp.bottomMargin = dp(4);
        habitCol.addView(habitBarView, hBarLp);

        habitSubView = new TextView(this);
        habitSubView.setTextColor(0xFF555555);
        habitSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        habitSubView.setFontFeatureSettings("tnum");
        habitCol.addView(habitSubView);

        statsGrid.addView(habitCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        root.addView(statsGrid);

        // Footer
        root.addView(makeRule(dp(1), Color.BLACK, dp(7)));
        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        TextView fLeft = makeFooterText("DAILY EDITION");
        TextView fRight = makeFooterText("0mW STANDBY");
        fRight.setGravity(Gravity.END);
        footer.addView(fLeft, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        footer.addView(fRight);
        root.addView(footer);

        setContentView(root);
        updateDisplay();
        refreshNewsIfNeeded();
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        updateDisplay();
        refreshNewsIfNeeded();
    }

    @Override
    public void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }

    private View makeRule(int heightPx, int color, int bottomMarginPx) {
        View v = new View(this);
        v.setBackgroundColor(color);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, heightPx);
        lp.bottomMargin = bottomMarginPx;
        v.setLayoutParams(lp);
        return v;
    }

    private TextView makeSectionLabel(String title) {
        TextView tv = new TextView(this);
        tv.setText(title);
        tv.setTextColor(0xFF555555);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 9.5f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setLetterSpacing(0.14f);
        tv.setPadding(0, 0, 0, dp(5));
        return tv;
    }

    private TextView makeFooterText(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(0xFF666666);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 9f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setLetterSpacing(0.12f);
        return tv;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void updateDisplay() {
        Date now = new Date();
        dayOfWeekView.setText(dayFormat.format(now).toUpperCase(Locale.US));
        dateView.setText(dateFormat.format(now));
        updateWeatherViews();
        sunTimesView.setText(computeSunTimesText());
        updateNewsViews();
        updatePomodoroViews(now);
        updateHabitViews(now);
    }

    private void updateWeatherViews() {
        try {
            SharedPreferences sp = getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String raw = sp.getString("weather_json", null);
            if (raw == null || raw.isEmpty()) {
                weatherMainView.setText("--°");
                weatherSubView.setText("NO WEATHER DATA");
                return;
            }
            JSONObject o = new JSONObject(raw);
            double cur = o.optDouble("cur", Double.NaN);
            String label = o.optString("label", "");
            if (!Double.isNaN(cur)) {
                String temp = String.format(Locale.US, "%.0f°", cur);
                weatherMainView.setText(label.isEmpty() ? temp : (temp + " " + label));
            } else {
                weatherMainView.setText(label.isEmpty() ? "--°" : label);
            }

            JSONArray days = o.optJSONArray("days");
            if (days != null && days.length() > 0) {
                JSONObject today = days.getJSONObject(0);
                double max = today.optDouble("max", Double.NaN);
                double min = today.optDouble("min", Double.NaN);
                int pop = today.optInt("p", -1);
                StringBuilder sb = new StringBuilder();
                if (!Double.isNaN(max) && !Double.isNaN(min)) {
                    sb.append(String.format(Locale.US, "↑%.0f° ↓%.0f°", max, min));
                }
                if (pop >= 0) {
                    if (sb.length() > 0) sb.append(" · ");
                    sb.append("降水").append(pop).append("%");
                }
                weatherSubView.setText(sb.toString());
                weatherSubView.setVisibility(sb.length() > 0 ? View.VISIBLE : View.GONE);
            } else {
                weatherSubView.setVisibility(View.GONE);
            }
        } catch (Throwable ignored) {
            weatherMainView.setText("--°");
            weatherSubView.setVisibility(View.GONE);
        }
    }

    /** Offline sunrise/sunset approximation (Tokyo default: 35.68N, 139.77E). */
    private String computeSunTimesText() {
        try {
            Calendar cal = Calendar.getInstance();
            int dayOfYear = cal.get(Calendar.DAY_OF_YEAR);
            double lat = 35.68;
            double lng = 139.77;
            double tzOffsetHours = cal.getTimeZone().getOffset(cal.getTimeInMillis()) / 3600000.0;

            String rise = calcSunEvent(dayOfYear, lat, lng, tzOffsetHours, true);
            String set = calcSunEvent(dayOfYear, lat, lng, tzOffsetHours, false);
            return "☀ " + rise + " — " + set;
        } catch (Throwable ignored) {
            return "";
        }
    }

    private String calcSunEvent(int n, double lat, double lng, double tz, boolean sunrise) {
        double lngHour = lng / 15.0;
        double t = n + (((sunrise ? 6.0 : 18.0) - lngHour) / 24.0);
        double m = (0.9856 * t) - 3.289;
        double l = m + (1.916 * Math.sin(Math.toRadians(m)))
                + (0.020 * Math.sin(Math.toRadians(2 * m))) + 282.634;
        l = ((l % 360.0) + 360.0) % 360.0;
        double ra = Math.toDegrees(Math.atan(0.91764 * Math.tan(Math.toRadians(l))));
        ra = ((ra % 360.0) + 360.0) % 360.0;
        double lQuad = Math.floor(l / 90.0) * 90.0;
        double rQuad = Math.floor(ra / 90.0) * 90.0;
        ra = (ra + (lQuad - rQuad)) / 15.0;

        double sinDec = 0.39782 * Math.sin(Math.toRadians(l));
        double cosDec = Math.cos(Math.asin(sinDec));
        double cosH = (Math.cos(Math.toRadians(90.833)) - (sinDec * Math.sin(Math.toRadians(lat))))
                / (cosDec * Math.cos(Math.toRadians(lat)));
        cosH = Math.max(-1.0, Math.min(1.0, cosH));
        double h = sunrise ? (360.0 - Math.toDegrees(Math.acos(cosH))) : Math.toDegrees(Math.acos(cosH));
        h /= 15.0;
        double localT = h + ra - (0.06571 * t) - 6.622;
        double ut = ((localT - lngHour) % 24.0 + 24.0) % 24.0;
        double local = ((ut + tz) % 24.0 + 24.0) % 24.0;
        int totalMin = (int) Math.round(local * 60.0) % (24 * 60);
        return String.format(Locale.US, "%02d:%02d", totalMin / 60, totalMin % 60);
    }

    private void updateNewsViews() {
        newsContainer.removeAllViews();
        List<String> items = readCachedNewsList();
        if (items.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("ニュースを読み込み中…");
            empty.setTextColor(0xFF555555);
            empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            newsContainer.addView(empty);
            return;
        }
        int count = Math.min(items.size(), 4);
        for (int i = 0; i < count; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);
            row.setPadding(0, dp(6), 0, dp(6));

            TextView numView = new TextView(this);
            numView.setText(String.format(Locale.US, "%02d", i + 1));
            numView.setTextColor(0xFF666666);
            numView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
            numView.setTypeface(Typeface.DEFAULT_BOLD);
            numView.setFontFeatureSettings("tnum");
            numView.setPadding(0, dp(2), 0, 0);
            row.addView(numView, new LinearLayout.LayoutParams(
                    dp(24), LinearLayout.LayoutParams.WRAP_CONTENT));

            TextView titleView = new TextView(this);
            titleView.setText(items.get(i));
            titleView.setTextColor(Color.BLACK);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            titleView.setLineSpacing(dp(2), 1.0f);
            titleView.setMaxLines(2);
            titleView.setEllipsize(TextUtils.TruncateAt.END);
            row.addView(titleView, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            newsContainer.addView(row);
            if (i < count - 1) {
                newsContainer.addView(makeRule(1, 0xFFE2E2E2, 0));
            }
        }
    }

    private void updatePomodoroViews(Date now) {
        try {
            SharedPreferences sp = getSharedPreferences("focus", Context.MODE_PRIVATE);
            String today = ymdFormat.format(now);
            String setsDate = sp.getString("pmSetsDate", "");
            int sets = today.equals(setsDate) ? sp.getInt("pmSets", 0) : 0;
            int goal = Math.max(1, sp.getInt("goalSets", 8));
            int focusMin = sp.getInt("pomoFocus", 25);

            pomoValueView.setText(sets + " / " + goal + " SETS");
            pomoBarView.setProgress(sets, Math.min(goal, 10));
            pomoSubView.setText((sets * focusMin) + " MIN TODAY");
        } catch (Throwable ignored) {
            pomoValueView.setText("0 SETS");
            pomoBarView.setProgress(0, 8);
            pomoSubView.setText("");
        }
    }

    private void updateHabitViews(Date now) {
        try {
            SharedPreferences sp = getSharedPreferences("habit", Context.MODE_PRIVATE);
            String exRaw = sp.getString("exercises", "");
            int total = 0;
            if (exRaw != null && !exRaw.isEmpty()) {
                total = new JSONArray(exRaw).length();
            }

            String doneRaw = sp.getString("done", "");
            int doneToday = 0;
            int streak = 0;
            if (doneRaw != null && !doneRaw.isEmpty()) {
                JSONObject doneObj = new JSONObject(doneRaw);
                String todayStr = ymdFormat.format(now);
                JSONArray todayArr = doneObj.optJSONArray(todayStr);
                if (todayArr != null) {
                    Set<String> uniqueIds = new HashSet<>();
                    for (int i = 0; i < todayArr.length(); i++) {
                        JSONObject item = todayArr.optJSONObject(i);
                        if (item != null) {
                            String id = item.optString("e", "");
                            if (!id.isEmpty()) uniqueIds.add(id);
                        }
                    }
                    doneToday = uniqueIds.size();
                }

                // Count consecutive days with >=1 completed habit
                Calendar cal = Calendar.getInstance();
                cal.setTime(now);
                for (int d = 0; d < 90; d++) {
                    String ds = ymdFormat.format(cal.getTime());
                    JSONArray arr = doneObj.optJSONArray(ds);
                    if (arr != null && arr.length() > 0) {
                        streak++;
                    } else if (d > 0) {
                        break;
                    }
                    cal.add(Calendar.DAY_OF_YEAR, -1);
                }
            }

            if (total > 0) {
                habitValueView.setText(doneToday + " / " + total + " DONE");
                habitBarView.setProgress(doneToday, Math.min(total, 10));
            } else {
                habitValueView.setText(doneToday + " DONE");
                habitBarView.setProgress(doneToday > 0 ? 1 : 0, 1);
            }
            habitSubView.setText(streak > 0 ? ("STREAK " + streak + "D") : "TODAY");
        } catch (Throwable ignored) {
            habitValueView.setText("0 DONE");
            habitBarView.setProgress(0, 1);
            habitSubView.setText("");
        }
    }

    private List<String> readCachedNewsList() {
        List<String> out = new ArrayList<>();
        try {
            SharedPreferences sp = getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
            String raw = sp.getString(KEY_NEWS_JSON, "");
            if (raw == null || raw.isEmpty()) return out;
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                String t = arr.optString(i, "").trim();
                if (!t.isEmpty()) out.add(t);
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    private void refreshNewsIfNeeded() {
        if (fetchingNews) return;
        SharedPreferences sp = getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
        long lastAt = sp.getLong(KEY_NEWS_AT, 0L);
        String cached = sp.getString(KEY_NEWS_JSON, "");
        if (System.currentTimeMillis() - lastAt < NEWS_CACHE_MS && cached != null && !cached.isEmpty()) {
            return;
        }
        fetchingNews = true;
        executor.execute(() -> {
            try {
                List<String> titles = fetchYahooNewsTitles();
                if (!titles.isEmpty()) {
                    JSONArray arr = new JSONArray();
                    for (String t : titles) {
                        arr.put(t);
                    }
                    sp.edit()
                            .putString(KEY_NEWS_JSON, arr.toString())
                            .putLong(KEY_NEWS_AT, System.currentTimeMillis())
                            .apply();
                    mainHandler.post(this::updateDisplay);
                }
            } catch (Throwable ignored) {
            } finally {
                fetchingNews = false;
            }
        });
    }

    private List<String> fetchYahooNewsTitles() throws Exception {
        List<String> titles = new ArrayList<>();
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(NEWS_RSS_URL).openConnection();
            conn.setConnectTimeout(6000);
            conn.setReadTimeout(6000);
            conn.setRequestProperty("User-Agent", "FoldDesktop");
            try (InputStream is = conn.getInputStream();
                 InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
                XmlPullParser xpp = factory.newPullParser();
                xpp.setInput(reader);
                int eventType = xpp.getEventType();
                boolean inItem = false;
                while (eventType != XmlPullParser.END_DOCUMENT && titles.size() < 5) {
                    if (eventType == XmlPullParser.START_TAG) {
                        String tag = xpp.getName();
                        if ("item".equalsIgnoreCase(tag)) {
                            inItem = true;
                        } else if (inItem && "title".equalsIgnoreCase(tag)) {
                            String text = xpp.nextText();
                            if (text != null) {
                                String cleaned = text.trim();
                                if (!cleaned.isEmpty()) {
                                    titles.add(cleaned);
                                }
                            }
                        }
                    } else if (eventType == XmlPullParser.END_TAG && "item".equalsIgnoreCase(xpp.getName())) {
                        inItem = false;
                    }
                    eventType = xpp.next();
                }
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        return titles;
    }

    /** Segmented progress bar for E-Ink (crisp solid vs outlined blocks). */
    private static final class SegmentBarView extends View {
        private int filled = 0;
        private int total = 8;
        private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        SegmentBarView(Context context) {
            super(context);
            fillPaint.setStyle(Paint.Style.FILL);
            fillPaint.setColor(Color.BLACK);
            strokePaint.setStyle(Paint.Style.STROKE);
            strokePaint.setColor(Color.BLACK);
            strokePaint.setStrokeWidth(context.getResources().getDisplayMetrics().density * 1.1f);
        }

        void setProgress(int filled, int total) {
            this.total = Math.max(1, total);
            this.filled = Math.max(0, Math.min(this.total, filled));
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float d = getResources().getDisplayMetrics().density;
            float w = getWidth();
            float h = getHeight();
            float gap = 3f * d;
            float segW = (w - gap * (total - 1)) / total;
            if (segW <= 1f) return;
            for (int i = 0; i < total; i++) {
                float left = i * (segW + gap);
                float right = left + segW;
                if (i < filled) {
                    canvas.drawRect(left, 0f, right, h, fillPaint);
                } else {
                    canvas.drawRect(left + 0.6f * d, 0.6f * d, right - 0.6f * d, h - 0.6f * d, strokePaint);
                }
            }
        }
    }
}
