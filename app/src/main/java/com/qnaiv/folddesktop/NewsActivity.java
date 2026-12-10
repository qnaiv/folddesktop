package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * E-Ink News reader Activity launched from the Eink2 "ニュース" tab.
 */
public class NewsActivity extends Activity {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";

    private LinearLayout listContainer;
    private TextView statusView;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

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
                    Intent intent = new Intent(ctx, NewsActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    ctx.startActivity(intent);
                }
            } catch (Throwable ignored) {
            }
            return Unit.INSTANCE;
        }
    }

    private static final class Article {
        final String title;
        final String link;
        final String pubDate;
        Article(String title, String link, String pubDate) {
            this.title = title;
            this.link = link;
            this.pubDate = pubDate;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        int padH = dp(16);
        root.setPadding(padH, dp(16), padH, dp(12));

        // Top bar matching E2MenuBar style
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(0, 0, 0, dp(10));

        TextView fdBadge = new TextView(this);
        fdBadge.setText("FD");
        fdBadge.setTextColor(Color.WHITE);
        fdBadge.setBackgroundColor(Color.BLACK);
        fdBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        fdBadge.setTypeface(Typeface.DEFAULT_BOLD);
        fdBadge.setPadding(dp(6), dp(3), dp(6), dp(3));
        topBar.addView(fdBadge);

        TextView titleTv = new TextView(this);
        titleTv.setText("ニュース");
        titleTv.setTextColor(Color.BLACK);
        titleTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
        titleTv.setTypeface(Typeface.DEFAULT_BOLD);
        titleTv.setPadding(dp(12), 0, 0, 0);
        topBar.addView(titleTv, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView refreshBtn = makeTopButton("更新");
        refreshBtn.setOnClickListener(v -> loadNews());
        LinearLayout.LayoutParams refLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        refLp.rightMargin = dp(8);
        topBar.addView(refreshBtn, refLp);

        TextView backBtn = makeTopButton("戻る");
        backBtn.setOnClickListener(v -> finish());
        topBar.addView(backBtn);

        root.addView(topBar);
        root.addView(makeRule(dp(1) + 1, Color.BLACK));

        statusView = new TextView(this);
        statusView.setTextColor(0xFF555555);
        statusView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        statusView.setPadding(0, dp(8), 0, dp(6));
        root.addView(statusView);

        ScrollView scroll = new ScrollView(this);
        listContainer = new LinearLayout(this);
        listContainer.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(listContainer);
        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
        showCachedTitles();
        loadNews();
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }

    private TextView makeTopButton(String label) {
        TextView tv = new TextView(this);
        tv.setText(label);
        tv.setTextColor(Color.BLACK);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setPadding(dp(10), dp(5), dp(10), dp(5));
        android.graphics.drawable.GradientDrawable bg = new android.graphics.drawable.GradientDrawable();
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

    private void showCachedTitles() {
        try {
            SharedPreferences sp = getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
            String raw = sp.getString(KEY_NEWS_JSON, "");
            if (raw == null || raw.isEmpty()) return;
            JSONArray arr = new JSONArray(raw);
            List<Article> list = new ArrayList<>();
            for (int i = 0; i < arr.length(); i++) {
                String t = arr.optString(i, "").trim();
                if (!t.isEmpty()) list.add(new Article(t, "", ""));
            }
            if (!list.isEmpty()) {
                renderArticles(list);
            }
        } catch (Throwable ignored) {
        }
    }

    private void loadNews() {
        statusView.setText("Yahoo!ニュースを取得中…");
        executor.execute(() -> {
            try {
                List<Article> items = fetchArticles();
                if (!items.isEmpty()) {
                    JSONArray arr = new JSONArray();
                    for (Article a : items) {
                        arr.put(a.title);
                    }
                    getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE)
                            .edit()
                            .putString(KEY_NEWS_JSON, arr.toString())
                            .putLong(KEY_NEWS_AT, System.currentTimeMillis())
                            .apply();
                }
                mainHandler.post(() -> {
                    if (items.isEmpty()) {
                        statusView.setText("記事を取得できませんでした");
                    } else {
                        statusView.setText("タップでブラウザを開く (" + items.size() + "件)");
                        renderArticles(items);
                    }
                });
            } catch (Throwable t) {
                mainHandler.post(() -> statusView.setText("読み込みエラー（オフライン）"));
            }
        });
    }

    private void renderArticles(List<Article> items) {
        listContainer.removeAllViews();
        Typeface mediumTf = Typeface.create("sans-serif-medium", Typeface.NORMAL);
        for (int i = 0; i < items.size(); i++) {
            final Article a = items.get(i);
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);
            row.setPadding(0, dp(10), 0, dp(10));

            TextView numView = new TextView(this);
            numView.setText(String.format(Locale.US, "%02d", i + 1));
            numView.setTextColor(0xFF555555);
            numView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            numView.setTypeface(Typeface.DEFAULT_BOLD);
            numView.setFontFeatureSettings("tnum");
            numView.setPadding(0, dp(2), 0, 0);
            row.addView(numView, new LinearLayout.LayoutParams(
                    dp(28), LinearLayout.LayoutParams.WRAP_CONTENT));

            TextView titleView = new TextView(this);
            titleView.setText(a.title);
            titleView.setTextColor(Color.BLACK);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
            titleView.setTypeface(mediumTf);
            titleView.setLineSpacing(dp(2), 1.05f);
            titleView.setMaxLines(2);
            titleView.setEllipsize(TextUtils.TruncateAt.END);
            row.addView(titleView, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            if (!TextUtils.isEmpty(a.link)) {
                row.setOnClickListener(v -> {
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(a.link)));
                    } catch (Throwable ignored) {
                    }
                });
            }
            listContainer.addView(row);
            if (i < items.size() - 1) {
                listContainer.addView(makeRule(1, 0xFFE0E0E0));
            }
        }
    }

    private List<Article> fetchArticles() throws Exception {
        List<Article> out = new ArrayList<>();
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
                String curTitle = "";
                String curLink = "";
                String curPub = "";
                while (eventType != XmlPullParser.END_DOCUMENT && out.size() < 20) {
                    if (eventType == XmlPullParser.START_TAG) {
                        String tag = xpp.getName();
                        if ("item".equalsIgnoreCase(tag)) {
                            inItem = true;
                            curTitle = "";
                            curLink = "";
                            curPub = "";
                        } else if (inItem && "title".equalsIgnoreCase(tag)) {
                            curTitle = safeTrim(xpp.nextText());
                        } else if (inItem && "link".equalsIgnoreCase(tag)) {
                            curLink = safeTrim(xpp.nextText());
                        } else if (inItem && "pubDate".equalsIgnoreCase(tag)) {
                            curPub = safeTrim(xpp.nextText());
                        }
                    } else if (eventType == XmlPullParser.END_TAG && "item".equalsIgnoreCase(xpp.getName())) {
                        if (!curTitle.isEmpty()) {
                            out.add(new Article(curTitle, curLink, curPub));
                        }
                        inItem = false;
                    }
                    eventType = xpp.next();
                }
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        return out;
    }

    private static String safeTrim(String s) {
        return s == null ? "" : s.trim();
    }
}
