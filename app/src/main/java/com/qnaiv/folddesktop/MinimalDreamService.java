package com.qnaiv.folddesktop;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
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
 * Light-theme E-Ink DreamService for Minimal Phone.
 * Shows time, date, battery, weather/temperature, Yahoo News topics (cached 60m),
 * and recent notifications. Calendar events are intentionally omitted for privacy.
 */
public class MinimalDreamService extends DreamService {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";
    private static final long NEWS_CACHE_MS = 60L * 60L * 1000L;

    private TextView topDateView;
    private TextView topBatteryView;
    private TextView timeView;
    private TextView weatherMainView;
    private TextView weatherSubView;
    private TextView newsView;
    private TextView notifView;

    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("M/d (E)", Locale.JAPANESE);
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
        root.setPadding(padH, dp(22), padH, dp(18));

        // Top status bar: Date | Battery
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setPadding(0, 0, 0, dp(8));

        topDateView = new TextView(this);
        topDateView.setTextColor(Color.BLACK);
        topDateView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
        topDateView.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams dateLp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        topBar.addView(topDateView, dateLp);

        topBatteryView = new TextView(this);
        topBatteryView.setTextColor(Color.BLACK);
        topBatteryView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
        topBatteryView.setTypeface(Typeface.DEFAULT_BOLD);
        topBatteryView.setGravity(Gravity.END);
        topBar.addView(topBatteryView);
        root.addView(topBar);

        root.addView(makeDivider(dp(2), Color.BLACK, dp(10)));

        // Hero row: Large Clock (left) + Weather (right)
        LinearLayout heroRow = new LinearLayout(this);
        heroRow.setOrientation(LinearLayout.HORIZONTAL);
        heroRow.setGravity(Gravity.BOTTOM);
        heroRow.setPadding(0, dp(2), 0, dp(14));

        timeView = new TextView(this);
        timeView.setTextColor(Color.BLACK);
        timeView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 56f);
        timeView.setTypeface(Typeface.DEFAULT_BOLD);
        timeView.setIncludeFontPadding(false);
        LinearLayout.LayoutParams clockLp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        heroRow.addView(timeView, clockLp);

        LinearLayout weatherCol = new LinearLayout(this);
        weatherCol.setOrientation(LinearLayout.VERTICAL);
        weatherCol.setGravity(Gravity.END);

        weatherMainView = new TextView(this);
        weatherMainView.setTextColor(Color.BLACK);
        weatherMainView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        weatherMainView.setTypeface(Typeface.DEFAULT_BOLD);
        weatherMainView.setGravity(Gravity.END);
        weatherCol.addView(weatherMainView);

        weatherSubView = new TextView(this);
        weatherSubView.setTextColor(0xFF444444);
        weatherSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        weatherSubView.setGravity(Gravity.END);
        weatherCol.addView(weatherSubView);

        heroRow.addView(weatherCol);
        root.addView(heroRow);

        root.addView(makeDivider(dp(1), Color.BLACK, dp(10)));

        // News section
        root.addView(makeSectionHeader("ニュース"));
        newsView = new TextView(this);
        newsView.setTextColor(Color.BLACK);
        newsView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
        newsView.setLineSpacing(dp(4), 1.05f);
        newsView.setPadding(0, dp(4), 0, dp(12));
        root.addView(newsView);

        root.addView(makeDivider(dp(1), Color.BLACK, dp(10)));

        // Notifications section
        root.addView(makeSectionHeader("通知"));
        notifView = new TextView(this);
        notifView.setTextColor(Color.BLACK);
        notifView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
        notifView.setLineSpacing(dp(4), 1.05f);
        notifView.setPadding(0, dp(4), 0, 0);
        root.addView(notifView);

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

    private View makeDivider(int heightPx, int color, int bottomMarginPx) {
        View v = new View(this);
        v.setBackgroundColor(color);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, heightPx);
        lp.bottomMargin = bottomMarginPx;
        v.setLayoutParams(lp);
        return v;
    }

    private TextView makeSectionHeader(String title) {
        TextView tv = new TextView(this);
        tv.setText(title);
        tv.setTextColor(0xFF444444);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        return tv;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void updateDisplay() {
        Date now = new Date();
        topDateView.setText(dateFormat.format(now));
        topBatteryView.setText(readBatteryText());
        timeView.setText(timeFormat.format(now));
        updateWeatherViews();
        newsView.setText(readCachedNewsText());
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

    private void updateWeatherViews() {
        try {
            SharedPreferences sp = getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String raw = sp.getString("weather_json", null);
            if (raw == null || raw.isEmpty()) {
                weatherMainView.setText("--°C");
                weatherSubView.setText("天気未取得");
                return;
            }
            JSONObject o = new JSONObject(raw);
            double cur = o.optDouble("cur", Double.NaN);
            String label = o.optString("label", "");
            if (!Double.isNaN(cur)) {
                String temp = String.format(Locale.US, "%.0f°C", cur);
                weatherMainView.setText(label.isEmpty() ? temp : (temp + " " + label));
            } else {
                weatherMainView.setText(label.isEmpty() ? "--°C" : label);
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
                    if (sb.length() > 0) sb.append("  ");
                    sb.append("降水").append(pop).append("%");
                }
                weatherSubView.setText(sb.toString());
                weatherSubView.setVisibility(sb.length() > 0 ? View.VISIBLE : View.GONE);
            } else {
                weatherSubView.setVisibility(View.GONE);
            }
        } catch (Throwable ignored) {
            weatherMainView.setText("--°C");
            weatherSubView.setVisibility(View.GONE);
        }
    }

    private String readCachedNewsText() {
        try {
            SharedPreferences sp = getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
            String raw = sp.getString(KEY_NEWS_JSON, "");
            if (raw == null || raw.isEmpty()) {
                return "ニュースを読み込み中…";
            }
            JSONArray arr = new JSONArray(raw);
            if (arr.length() == 0) {
                return "ニュースなし";
            }
            List<String> lines = new ArrayList<>();
            for (int i = 0; i < arr.length() && lines.size() < 4; i++) {
                String t = arr.optString(i, "").trim();
                if (t.isEmpty()) continue;
                if (t.length() > 34) {
                    t = t.substring(0, 34) + "…";
                }
                lines.add("• " + t);
            }
            return lines.isEmpty() ? "ニュースなし" : TextUtils.join("\n", lines);
        } catch (Throwable t) {
            return "ニュースを取得できません";
        }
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
            for (int i = arr.length() - 1; i >= 0 && lines.size() < 3; i--) {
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
                if (body.length() > 32) {
                    body = body.substring(0, 32) + "…";
                }
                lines.add("[" + appName + "] " + body);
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
