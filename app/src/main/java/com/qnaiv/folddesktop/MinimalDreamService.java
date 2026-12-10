package com.qnaiv.folddesktop;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.BatteryManager;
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
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Swiss Industrial Light-Theme E-Ink DreamService for Minimal Phone.
 * Shows date, battery gauge, light-weight tabular clock, weather/temp,
 * numbered Yahoo News headlines (60m cache), and pill-badged notifications.
 */
public class MinimalDreamService extends DreamService {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";
    private static final long NEWS_CACHE_MS = 60L * 60L * 1000L;

    private TextView topDateView;
    private BatteryGaugeView batteryGaugeView;
    private TextView topBatteryText;
    private TextView clockView;
    private TextView weatherMainView;
    private TextView weatherSubView;
    private LinearLayout newsContainer;
    private LinearLayout inboxContainer;

    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.US);
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MM.dd", Locale.US);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private boolean receiverRegistered = false;
    private volatile boolean fetchingNews = false;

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

        int padH = dp(20);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        root.setPadding(padH, dp(22), padH, dp(20));

        // Top bar: FRI 12.11 | [===] 78%
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(0, 0, 0, dp(10));

        topDateView = new TextView(this);
        topDateView.setTextColor(Color.BLACK);
        topDateView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        topDateView.setTypeface(Typeface.DEFAULT_BOLD);
        topDateView.setLetterSpacing(0.10f);
        topBar.addView(topDateView, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout batGroup = new LinearLayout(this);
        batGroup.setOrientation(LinearLayout.HORIZONTAL);
        batGroup.setGravity(Gravity.CENTER_VERTICAL);

        batteryGaugeView = new BatteryGaugeView(this);
        LinearLayout.LayoutParams gaugeLp = new LinearLayout.LayoutParams(dp(20), dp(10));
        gaugeLp.rightMargin = dp(6);
        batGroup.addView(batteryGaugeView, gaugeLp);

        topBatteryText = new TextView(this);
        topBatteryText.setTextColor(Color.BLACK);
        topBatteryText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        topBatteryText.setTypeface(Typeface.DEFAULT_BOLD);
        topBatteryText.setLetterSpacing(0.08f);
        topBatteryText.setFontFeatureSettings("tnum");
        batGroup.addView(topBatteryText);

        topBar.addView(batGroup);
        root.addView(topBar);
        root.addView(makeRule(dp(1), Color.BLACK, 0));

        // Hero row: Light-weight Clock (left) + Weather (right)
        LinearLayout heroRow = new LinearLayout(this);
        heroRow.setOrientation(LinearLayout.HORIZONTAL);
        heroRow.setGravity(Gravity.BOTTOM);
        heroRow.setPadding(0, dp(16), 0, dp(14));

        clockView = new TextView(this);
        clockView.setTextColor(Color.BLACK);
        clockView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 58f);
        clockView.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        clockView.setLetterSpacing(-0.04f);
        clockView.setFontFeatureSettings("tnum");
        clockView.setIncludeFontPadding(false);
        heroRow.addView(clockView, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout weatherCol = new LinearLayout(this);
        weatherCol.setOrientation(LinearLayout.VERTICAL);
        weatherCol.setGravity(Gravity.END);

        weatherMainView = new TextView(this);
        weatherMainView.setTextColor(Color.BLACK);
        weatherMainView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f);
        weatherMainView.setTypeface(Typeface.DEFAULT_BOLD);
        weatherMainView.setLetterSpacing(-0.02f);
        weatherMainView.setGravity(Gravity.END);
        weatherCol.addView(weatherMainView);

        weatherSubView = new TextView(this);
        weatherSubView.setTextColor(0xFF444444);
        weatherSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        weatherSubView.setGravity(Gravity.END);
        weatherSubView.setPadding(0, dp(2), 0, 0);
        weatherCol.addView(weatherSubView);

        heroRow.addView(weatherCol);
        root.addView(heroRow);
        root.addView(makeRule(dp(1), Color.BLACK, dp(10)));

        // NEWS section
        root.addView(makeSectionLabel("NEWS"));
        newsContainer = new LinearLayout(this);
        newsContainer.setOrientation(LinearLayout.VERTICAL);
        root.addView(newsContainer);

        // Flexible spacer pushes INBOX cleanly to the bottom
        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // INBOX section
        root.addView(makeSectionLabel("INBOX"));
        inboxContainer = new LinearLayout(this);
        inboxContainer.setOrientation(LinearLayout.VERTICAL);
        root.addView(inboxContainer);

        setContentView(root);
        updateDisplay();
        refreshNewsIfNeeded();
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        if (!receiverRegistered) {
            registerReceiver(timeTickReceiver, new IntentFilter(Intent.ACTION_TIME_TICK));
            receiverRegistered = true;
        }
        updateDisplay();
        refreshNewsIfNeeded();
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
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setLetterSpacing(0.14f);
        tv.setPadding(0, 0, 0, dp(6));
        return tv;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void updateDisplay() {
        Date now = new Date();
        topDateView.setText(dateFormat.format(now).toUpperCase(Locale.US));
        updateBatteryViews();
        clockView.setText(timeFormat.format(now));
        updateWeatherViews();
        updateNewsViews();
        updateInboxViews();
    }

    private void updateBatteryViews() {
        try {
            BatteryManager bm = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                int level = Math.max(0, Math.min(100,
                        bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)));
                boolean charging = bm.isCharging();
                batteryGaugeView.setLevel(level);
                topBatteryText.setText((charging ? "CHG " : "") + level + "%");
                return;
            }
        } catch (Throwable ignored) {
        }
        topBatteryText.setText("--%");
    }

    private void updateWeatherViews() {
        try {
            SharedPreferences sp = getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String raw = sp.getString("weather_json", null);
            if (raw == null || raw.isEmpty()) {
                weatherMainView.setText("--°");
                weatherSubView.setText("NO DATA");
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
                    sb.append(pop).append("%");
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
        int count = Math.min(items.size(), 3);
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
                newsContainer.addView(makeRule(1, 0xFFE0E0E0, 0));
            }
        }
    }

    private void updateInboxViews() {
        inboxContainer.removeAllViews();
        try {
            SharedPreferences sp = getSharedPreferences("notiflog", Context.MODE_PRIVATE);
            String raw = sp.getString("items", "");
            if (raw == null || raw.isEmpty()) {
                addEmptyInbox();
                return;
            }
            JSONArray arr = new JSONArray(raw);
            if (arr.length() == 0) {
                addEmptyInbox();
                return;
            }
            PackageManager pm = getPackageManager();
            int added = 0;
            for (int i = arr.length() - 1; i >= 0 && added < 3; i--) {
                JSONObject o = arr.optJSONObject(i);
                if (o == null) continue;
                String pkg = o.optString("p", "");
                String title = o.optString("h", "");
                String text = o.optString("x", "");
                String appName = resolveAppName(pm, pkg).toUpperCase(Locale.US);
                String body = !title.isEmpty() ? title : text;
                if (!title.isEmpty() && !text.isEmpty() && !text.equals(title)) {
                    body = title + ": " + text;
                }

                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(0, dp(3), 0, dp(3));

                TextView pill = new TextView(this);
                pill.setText(appName);
                pill.setTextColor(Color.WHITE);
                pill.setTextSize(TypedValue.COMPLEX_UNIT_SP, 9f);
                pill.setTypeface(Typeface.DEFAULT_BOLD);
                pill.setLetterSpacing(0.04f);
                pill.setSingleLine(true);
                pill.setPadding(dp(7), dp(2), dp(7), dp(2));
                GradientDrawable bg = new GradientDrawable();
                bg.setColor(Color.BLACK);
                bg.setCornerRadius(dp(99));
                pill.setBackground(bg);

                LinearLayout.LayoutParams pillLp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                pillLp.rightMargin = dp(8);
                row.addView(pill, pillLp);

                TextView msg = new TextView(this);
                msg.setText(body);
                msg.setTextColor(Color.BLACK);
                msg.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
                msg.setSingleLine(true);
                msg.setEllipsize(TextUtils.TruncateAt.END);
                row.addView(msg, new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                inboxContainer.addView(row);
                added++;
            }
            if (added == 0) {
                addEmptyInbox();
            }
        } catch (Throwable t) {
            addEmptyInbox();
        }
    }

    private void addEmptyInbox() {
        TextView empty = new TextView(this);
        empty.setText("NO NEW NOTIFICATIONS");
        empty.setTextColor(0xFF666666);
        empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        empty.setLetterSpacing(0.06f);
        inboxContainer.addView(empty);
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

    private String resolveAppName(PackageManager pm, String pkg) {
        if (pkg == null || pkg.isEmpty()) return "APP";
        try {
            ApplicationInfo ai = pm.getApplicationInfo(pkg, 0);
            CharSequence label = pm.getApplicationLabel(ai);
            if (label != null && label.length() > 0) {
                String s = label.toString();
                return s.length() > 10 ? s.substring(0, 10) : s;
            }
        } catch (Throwable ignored) {
        }
        int idx = pkg.lastIndexOf('.');
        String fallback = idx >= 0 ? pkg.substring(idx + 1) : pkg;
        return fallback.length() > 10 ? fallback.substring(0, 10) : fallback;
    }

    /** Crisp geometric battery icon for E-Ink header. */
    private static final class BatteryGaugeView extends View {
        private int level = 0;
        private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF rect = new RectF();

        BatteryGaugeView(Context context) {
            super(context);
            strokePaint.setStyle(Paint.Style.STROKE);
            strokePaint.setColor(Color.BLACK);
            strokePaint.setStrokeWidth(context.getResources().getDisplayMetrics().density * 1.4f);
            fillPaint.setStyle(Paint.Style.FILL);
            fillPaint.setColor(Color.BLACK);
        }

        void setLevel(int level) {
            this.level = level;
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float d = getResources().getDisplayMetrics().density;
            float w = getWidth();
            float h = getHeight();
            float tipW = 2f * d;
            float bodyW = w - tipW - 1f * d;
            float pad = 1.8f * d;

            rect.set(0.7f * d, 0.7f * d, bodyW, h - 0.7f * d);
            canvas.drawRect(rect, strokePaint);

            // Terminal tip
            canvas.drawRect(bodyW + 0.5f * d, h * 0.28f, w, h * 0.72f, fillPaint);

            // Inner charge fill
            float innerW = Math.max(0f, (bodyW - pad * 2f) * (level / 100f));
            if (innerW > 0f) {
                canvas.drawRect(pad, pad, pad + innerW, h - pad, fillPaint);
            }
        }
    }
}
