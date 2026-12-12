package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Retro-OS E-Ink News ("ニュース") desktop screen styled with E2Desktop wallpaper,
 * E2MenuBar, E2Window ("ニュース"), E2Button, E2Chip, E2DottedLine, and E2HintBar.
 */
public class NewsActivity extends Activity {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";

    private FrameLayout menuBarSlot;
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

        LinearLayout root = Eink2NavHelper.createDesktopRoot(this);

        // Top E2MenuBar
        menuBarSlot = new FrameLayout(this);
        menuBarSlot.addView(Eink2NavHelper.buildMenuBar(this, "ニュース"));
        root.addView(menuBarSlot, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // Desktop workspace padding (14dp x 11dp) letting the dotted wallpaper frame the window
        FrameLayout desktopArea = new FrameLayout(this);
        desktopArea.setClipToPadding(false);
        desktopArea.setPadding(dp(14), dp(11), dp(14), dp(11));

        // Window interior: top action bar + 2dp Ink rule + scrollable headline list
        LinearLayout winBody = new LinearLayout(this);
        winBody.setOrientation(LinearLayout.VERTICAL);

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);
        toolbar.setPadding(dp(12), dp(7), dp(12), dp(7));

        toolbar.addView(Eink2NavHelper.createE2Chip(this, "Yahoo! トピックス", false));
        toolbar.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));

        statusView = new TextView(this);
        Eink2NavHelper.applyE2Text(statusView, this, 12.5f, Eink2NavHelper.COLOR_INK, 0.5f);
        statusView.setSingleLine(true);
        statusView.setEllipsize(TextUtils.TruncateAt.END);
        toolbar.addView(statusView, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        toolbar.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));
        toolbar.addView(Eink2NavHelper.createE2Button(this, "更新", false, this::loadNews));

        winBody.addView(toolbar);
        winBody.addView(Eink2NavHelper.createSolidRule(this, 2));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setOnScrollChangeListener((v, scrollX, scrollY, oldScrollX, oldScrollY) ->
                MinimalEinkHelper.pulseFastThenRestore(NewsActivity.this, 600L));
        listContainer = new LinearLayout(this);
        listContainer.setOrientation(LinearLayout.VERTICAL);
        listContainer.setPadding(dp(12), dp(4), dp(12), dp(10));
        scroll.addView(listContainer, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));

        winBody.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        View newsWindow = Eink2NavHelper.wrapInE2Window(
                this,
                "ニュース",
                true,
                () -> Eink2NavHelper.navigateTo(this, "ホーム"),
                winBody,
                true);

        desktopArea.addView(newsWindow, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        root.addView(desktopArea, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // Bottom E2HintBar
        root.addView(Eink2NavHelper.buildHintBar(
                this,
                new String[][]{{"タップ", "記事を開く"}, {"戻る", "デスクトップ"}},
                "eink テーマ2"));

        setContentView(root);
        showCachedTitles();
        loadNews();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (menuBarSlot != null) {
            menuBarSlot.removeAllViews();
            menuBarSlot.addView(Eink2NavHelper.buildMenuBar(this, "ニュース"));
        }
    }

    @Override
    protected void onPause() {
        MinimalEinkHelper.setSlowModeNow(this);
        super.onPause();
    }

    @Override
    public void onBackPressed() {
        Eink2NavHelper.navigateTo(this, "ホーム");
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }

    private int dp(int value) {
        return Eink2NavHelper.dp(this, value);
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
                long at = sp.getLong(KEY_NEWS_AT, 0L);
                if (at > 0L) {
                    statusView.setText(list.size() + "件 · "
                            + new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date(at)));
                }
                renderArticles(list);
            }
        } catch (Throwable ignored) {
        }
    }

    private void loadNews() {
        statusView.setText("取得中...");
        executor.execute(() -> {
            try {
                List<Article> items = fetchArticles();
                final long nowMs = System.currentTimeMillis();
                if (!items.isEmpty()) {
                    JSONArray arr = new JSONArray();
                    for (Article a : items) {
                        arr.put(a.title);
                    }
                    getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE)
                            .edit()
                            .putString(KEY_NEWS_JSON, arr.toString())
                            .putLong(KEY_NEWS_AT, nowMs)
                            .apply();
                }
                mainHandler.post(() -> {
                    if (items.isEmpty()) {
                        statusView.setText("取得できませんでした");
                    } else {
                        String hm = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date(nowMs));
                        statusView.setText(items.size() + "件 · " + hm + "更新");
                        renderArticles(items);
                    }
                });
            } catch (Throwable t) {
                mainHandler.post(() -> statusView.setText("オフライン（キャッシュ表示）"));
            }
        });
    }

    private void renderArticles(List<Article> items) {
        listContainer.removeAllViews();
        for (int i = 0; i < items.size(); i++) {
            final Article a = items.get(i);
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);
            row.setPadding(dp(4), dp(9), dp(4), dp(9));

            TextView numView = new TextView(this);
            numView.setText(String.format(Locale.US, "%02d", i + 1));
            Eink2NavHelper.applyE2Text(numView, this, 12f, Eink2NavHelper.COLOR_PAPER, 0f);
            numView.setBackgroundColor(Eink2NavHelper.COLOR_INK);
            numView.setPadding(dp(5), dp(1), dp(5), dp(1));
            LinearLayout.LayoutParams numLp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            numLp.topMargin = dp(2);
            numLp.rightMargin = dp(9);
            row.addView(numView, numLp);

            TextView titleView = new TextView(this);
            titleView.setText(a.title);
            Eink2NavHelper.applyE2Text(titleView, this, 15f, Eink2NavHelper.COLOR_INK, 0.3f);
            titleView.setLineSpacing(dp(3), 1f);
            titleView.setMaxLines(2);
            titleView.setEllipsize(TextUtils.TruncateAt.END);
            row.addView(titleView, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            if (!TextUtils.isEmpty(a.link)) {
                row.setOnClickListener(v -> openArticleLink(a.link));
            }
            listContainer.addView(row);
            if (i < items.size() - 1) {
                listContainer.addView(Eink2NavHelper.createDottedLine(this));
            }
        }
    }

    private void openArticleLink(String url) {
        try {
            Intent einkBro = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            einkBro.setPackage("info.plateaukao.einkbro");
            if (einkBro.resolveActivity(getPackageManager()) != null) {
                startActivity(einkBro);
                return;
            }
        } catch (Throwable ignored) {
        }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Throwable ignored) {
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
