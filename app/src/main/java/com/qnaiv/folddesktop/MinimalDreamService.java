package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.dreams.DreamService;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Proposal D: Daily Edition + Bottom 2-Column (Left: 28-Day 7x4 Grass Graph, Right: Pomodoro & Habits Summary).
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
    private LinearLayout stickyMemoBox;
    private TextView stickyMemoTextView;
    private LinearLayout newsContainer;
    private GrassGraphView grassGraphView;
    private TextView pomoScoreView;
    private TextView pomoSubView;
    private TextView habitScoreView;
    private TextView habitSubView;

    private final SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.US);
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MM.dd", Locale.US);
    private final SimpleDateFormat ymdFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean fetchingNews = false;
    private boolean isPreviewMode = false;

    private final Runnable einkRefreshRunnable = this::triggerEinkFullRefresh;
    private final Runnable deepSleepRunnable = this::enterDeepSleepAfterDraw;
    private final Runnable watchdogFinishRunnable = this::finishSafely;
    private final Runnable lockFailedFinishRunnable = this::finishAfterLockFailed;

    /** Last outcome of a sleep, shown on the Minimal options screen. */
    public static final String KEY_LAST_RESULT = "sleep_last_result";
    private static final String OPTS_PREFS = "minimal_opts";
    private static final int LOCK_RETRIES = 4;
    private static final long LOCK_RETRY_MS = 500L;
    private static final long DEFAULT_SCREEN_OFF_MS = 60_000L;
    private static final long MAX_LOCK_FAILED_WAIT_MS = 10L * 60L * 1000L;

    /**
     * True from the start of the sleep sequence until the screen has been turned off (or the
     * turn-off has given up). A non-interactive dream wakes the phone on ANY input event, and the
     * release of the button that put the phone to sleep, a stray touch or a re-delivered key can
     * reach this window in the first moment. While settling, all input is swallowed.
     */
    private boolean settling = false;
    private long sequenceStartedAt = 0L;
    private int lockAttempts = 0;
    private final Set<Integer> keysDownInDream = new HashSet<>();

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!MinimalOptionsActivity.isSleepEnabled(this)) {
            finish();
            return;
        }
        setInteractive(false);
        setFullscreen(true);
        setScreenBright(false);

        int padH = dp(18);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        root.setPadding(padH, dp(18), padH, dp(16));

        // Header: FRIDAY / 12.11 (left) + Weather & Sunrise/Sunset (right)
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.BOTTOM);
        header.setPadding(0, 0, 0, dp(10));

        LinearLayout dateCol = new LinearLayout(this);
        dateCol.setOrientation(LinearLayout.VERTICAL);

        dayOfWeekView = new TextView(this);
        dayOfWeekView.setTextColor(Color.BLACK);
        dayOfWeekView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        dayOfWeekView.setTypeface(Typeface.DEFAULT_BOLD);
        dayOfWeekView.setLetterSpacing(0.16f);
        dateCol.addView(dayOfWeekView);

        dateView = new TextView(this);
        dateView.setTextColor(Color.BLACK);
        dateView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 48f);
        dateView.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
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
        weatherMainView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 23f);
        weatherMainView.setTypeface(Typeface.DEFAULT_BOLD);
        weatherMainView.setGravity(Gravity.END);
        weatherCol.addView(weatherMainView);

        weatherSubView = new TextView(this);
        weatherSubView.setTextColor(0xFF222222);
        weatherSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
        weatherSubView.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        weatherSubView.setGravity(Gravity.END);
        weatherSubView.setPadding(0, dp(2), 0, 0);
        weatherCol.addView(weatherSubView);

        sunTimesView = new TextView(this);
        sunTimesView.setTextColor(0xFF444444);
        sunTimesView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        sunTimesView.setFontFeatureSettings("tnum");
        sunTimesView.setGravity(Gravity.END);
        sunTimesView.setPadding(0, dp(2), 0, 0);
        weatherCol.addView(sunTimesView);

        header.addView(weatherCol);
        root.addView(header);
        root.addView(makeRule(dp(1) + 1, Color.BLACK, dp(10)));

        // Optional Pinned Sticky Note Banner (Obsidian / Quick Launcher "!memo")
        stickyMemoBox = new LinearLayout(this);
        stickyMemoBox.setOrientation(LinearLayout.HORIZONTAL);
        stickyMemoBox.setGravity(Gravity.CENTER_VERTICAL);
        stickyMemoBox.setPadding(dp(10), dp(7), dp(10), dp(7));
        android.graphics.drawable.GradientDrawable memoBg = new android.graphics.drawable.GradientDrawable();
        memoBg.setColor(Color.WHITE);
        memoBg.setStroke(dp(1) + 1, Color.BLACK);
        stickyMemoBox.setBackground(memoBg);

        TextView noteBadge = new TextView(this);
        noteBadge.setText("NOTE");
        noteBadge.setTextColor(Color.WHITE);
        noteBadge.setBackgroundColor(Color.BLACK);
        noteBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        noteBadge.setTypeface(Typeface.DEFAULT_BOLD);
        noteBadge.setPadding(dp(6), dp(2), dp(6), dp(2));
        LinearLayout.LayoutParams badgeLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        badgeLp.rightMargin = dp(8);
        stickyMemoBox.addView(noteBadge, badgeLp);

        stickyMemoTextView = new TextView(this);
        stickyMemoTextView.setTextColor(Color.BLACK);
        stickyMemoTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
        stickyMemoTextView.setTypeface(Typeface.DEFAULT_BOLD);
        stickyMemoTextView.setMaxLines(2);
        stickyMemoTextView.setEllipsize(TextUtils.TruncateAt.END);
        stickyMemoBox.addView(stickyMemoTextView, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout.LayoutParams memoBoxLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        memoBoxLp.bottomMargin = dp(10);
        root.addView(stickyMemoBox, memoBoxLp);

        // TOP NEWS section
        root.addView(makeSectionLabel("TOP NEWS"));
        newsContainer = new LinearLayout(this);
        newsContainer.setOrientation(LinearLayout.VERTICAL);
        root.addView(newsContainer, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // Bottom 2-Column Section (Left: 28-Day 7x4 Grass, Right: Today's Pomodoro & Habits)
        root.addView(makeRule(dp(1) + 1, Color.BLACK, dp(10)));

        LinearLayout bottomCols = new LinearLayout(this);
        bottomCols.setOrientation(LinearLayout.HORIZONTAL);
        bottomCols.setGravity(Gravity.BOTTOM);

        // Left column: 28 DAYS Grass
        LinearLayout leftCol = new LinearLayout(this);
        leftCol.setOrientation(LinearLayout.VERTICAL);
        leftCol.setPadding(0, 0, dp(12), 0);
        leftCol.addView(makeSectionLabel("28 DAYS"));

        grassGraphView = new GrassGraphView(this);
        LinearLayout.LayoutParams grassLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        grassLp.bottomMargin = dp(5);
        leftCol.addView(grassGraphView, grassLp);

        TextView legendView = new TextView(this);
        legendView.setText("◤集中  ◢習慣  太枠=今日");
        legendView.setTextColor(0xFF555555);
        legendView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
        leftCol.addView(legendView);

        bottomCols.addView(leftCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.28f));

        // Vertical divider
        View vDiv = new View(this);
        vDiv.setBackgroundColor(Color.BLACK);
        bottomCols.addView(vDiv, new LinearLayout.LayoutParams(
                dp(1), LinearLayout.LayoutParams.MATCH_PARENT));

        // Right column: Pomodoro + Habits big scores
        LinearLayout rightCol = new LinearLayout(this);
        rightCol.setOrientation(LinearLayout.VERTICAL);
        rightCol.setPadding(dp(12), 0, 0, 0);

        rightCol.addView(makeSectionLabel("POMODORO"));
        pomoScoreView = new TextView(this);
        pomoScoreView.setTextColor(Color.BLACK);
        pomoScoreView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26f);
        pomoScoreView.setTypeface(Typeface.DEFAULT_BOLD);
        pomoScoreView.setFontFeatureSettings("tnum");
        pomoScoreView.setIncludeFontPadding(false);
        rightCol.addView(pomoScoreView);

        pomoSubView = new TextView(this);
        pomoSubView.setTextColor(0xFF444444);
        pomoSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        pomoSubView.setFontFeatureSettings("tnum");
        pomoSubView.setPadding(0, dp(2), 0, dp(14));
        rightCol.addView(pomoSubView);

        rightCol.addView(makeSectionLabel("HABITS"));
        habitScoreView = new TextView(this);
        habitScoreView.setTextColor(Color.BLACK);
        habitScoreView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26f);
        habitScoreView.setTypeface(Typeface.DEFAULT_BOLD);
        habitScoreView.setFontFeatureSettings("tnum");
        habitScoreView.setIncludeFontPadding(false);
        rightCol.addView(habitScoreView);

        habitSubView = new TextView(this);
        habitSubView.setTextColor(0xFF444444);
        habitSubView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        habitSubView.setFontFeatureSettings("tnum");
        habitSubView.setPadding(0, dp(2), 0, 0);
        rightCol.addView(habitSubView);

        bottomCols.addView(rightCol, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.72f));

        root.addView(bottomCols);

        setContentView(root);
        updateDisplay();
        refreshNewsIfNeeded();
        scheduleSleepSequence();
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        if (!MinimalOptionsActivity.isSleepEnabled(this)) {
            finish();
            return;
        }
        updateDisplay();
        refreshNewsIfNeeded();
        scheduleSleepSequence();
    }

    @Override
    public void onDreamingStopped() {
        cancelSleepSequence();
        super.onDreamingStopped();
    }

    @Override
    public void onDetachedFromWindow() {
        cancelSleepSequence();
        super.onDetachedFromWindow();
    }

    @Override
    public void onDestroy() {
        cancelSleepSequence();
        executor.shutdownNow();
        super.onDestroy();
    }

    /**
     * Mirrors Minimal Phone's stock MyDreamService:
     * 1) 500ms: full GC16 E-Ink refresh (DisplayManager.setRefreshMode(5)) to clear ghosting.
     * 2) 1500ms: transition from Dreaming (Display State=ON) to Asleep (Display State=OFF, 0 mW)
     *    via MinimalSleepService.lockScreenNow() -> PowerManager.goToSleep(), retried a few times.
     * 3) If the screen still cannot be turned off, the dream ends only after the screen timeout,
     *    because ending it earlier makes Android wake the phone up again (DREAM_FINISHED). This
     *    still means the device can never stay stuck in Dreaming overnight.
     * Until the screen is off, input is swallowed so a stray key release or touch cannot wake it.
     */
    private void scheduleSleepSequence() {
        cancelSleepSequence();
        settling = true;
        sequenceStartedAt = android.os.SystemClock.uptimeMillis();
        lockAttempts = 0;
        keysDownInDream.clear();
        mainHandler.postDelayed(einkRefreshRunnable, 500L);
        mainHandler.postDelayed(deepSleepRunnable, 1500L);
    }

    private void cancelSleepSequence() {
        settling = false;
        mainHandler.removeCallbacks(einkRefreshRunnable);
        mainHandler.removeCallbacks(deepSleepRunnable);
        mainHandler.removeCallbacks(watchdogFinishRunnable);
        mainHandler.removeCallbacks(lockFailedFinishRunnable);
    }

    private void triggerEinkFullRefresh() {
        try {
            DisplayManager dm = (DisplayManager) getSystemService(Context.DISPLAY_SERVICE);
            if (dm != null) {
                Method m = DisplayManager.class.getMethod("setRefreshMode", Integer.TYPE);
                m.setAccessible(true);
                m.invoke(dm, 5);
            }
        } catch (Throwable ignored) {
        }
    }

    private void enterDeepSleepAfterDraw() {
        try {
            if (Settings.Secure.getInt(getContentResolver(), "isDream", 0) == 1) {
                isPreviewMode = true;
                settling = false;
                try {
                    Settings.Secure.putInt(getContentResolver(), "isDream", 0);
                } catch (Throwable ignored) {
                }
                return;
            }
        } catch (Throwable ignored) {
        }
        lockAttempts++;
        if (MinimalSleepService.lockScreenNow()) {
            // The screen is going off. The dream is stopped by the system; finishing it later is
            // harmless because the phone is already asleep.
            settling = false;
            saveLastResult("消灯できました");
            mainHandler.postDelayed(watchdogFinishRunnable, 1000L);
            return;
        }
        if (lockAttempts < LOCK_RETRIES) {
            // The accessibility helper may still be connecting (e.g. right after an update).
            mainHandler.postDelayed(deepSleepRunnable, LOCK_RETRY_MS);
            return;
        }
        // Could not turn the screen off. Do NOT finish() now: ending a dream before the screen
        // timeout has run out makes Android wake the phone up again (DREAM_FINISHED), which is
        // exactly the "wakes up right away" bug. Keep the sleep frame and end the dream only
        // once the screen timeout has passed, so the phone then goes to sleep instead.
        settling = false;
        saveLastResult(MinimalSleepService.isEnabled(this)
                ? "消灯に失敗（ユーザー補助が応答しません）"
                : "消灯に失敗（ユーザー補助「Fold Desktop Sleep PowerOff」がOFF）");
        long elapsed = android.os.SystemClock.uptimeMillis() - sequenceStartedAt;
        long wait = Math.max(2000L, screenOffTimeoutMs() - elapsed + 2000L);
        mainHandler.postDelayed(lockFailedFinishRunnable, wait);
    }

    private long screenOffTimeoutMs() {
        long t = DEFAULT_SCREEN_OFF_MS;
        try {
            t = Settings.System.getLong(getContentResolver(), Settings.System.SCREEN_OFF_TIMEOUT,
                    DEFAULT_SCREEN_OFF_MS);
        } catch (Throwable ignored) {
        }
        if (t <= 0) t = DEFAULT_SCREEN_OFF_MS;
        return Math.min(t, MAX_LOCK_FAILED_WAIT_MS);
    }

    private void finishAfterLockFailed() {
        finishSafely();
    }

    private void finishSafely() {
        if (isPreviewMode) {
            return;
        }
        try {
            finish();
        } catch (Throwable ignored) {
        }
    }

    private void saveLastResult(String text) {
        try {
            String when = new SimpleDateFormat("M/d HH:mm", Locale.JAPAN).format(new Date());
            getSharedPreferences(OPTS_PREFS, Context.MODE_PRIVATE).edit()
                    .putString(KEY_LAST_RESULT, when + " " + text).apply();
        } catch (Throwable ignored) {
        }
    }

    // ---- input guard ------------------------------------------------------------------------

    /**
     * Returns true when the key event must not wake the dream: everything while settling, and the
     * release (or auto-repeat) of a key whose press happened before the dream started, such as
     * the sleep button itself.
     */
    private boolean swallowKey(KeyEvent event) {
        if (event == null) return true;
        int code = event.getKeyCode();
        int action = event.getAction();
        if (action == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
            keysDownInDream.add(code);
            if (settling) {
                return true;
            }
            return false;
        }
        if (!keysDownInDream.contains(code)) {
            return true;
        }
        if (action == KeyEvent.ACTION_UP) {
            keysDownInDream.remove(code);
        }
        return settling;
    }

    private void noteWokenBy(String what) {
        saveLastResult("「" + what + "」で解除");
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (swallowKey(event)) return true;
        noteWokenBy("キー " + KeyEvent.keyCodeToString(event.getKeyCode()));
        return super.dispatchKeyEvent(event);
    }

    @Override
    public boolean dispatchKeyShortcutEvent(KeyEvent event) {
        if (swallowKey(event)) return true;
        return super.dispatchKeyShortcutEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (settling) return true;
        if (event != null && event.getActionMasked() == MotionEvent.ACTION_DOWN) {
            noteWokenBy("タッチ");
        }
        return super.dispatchTouchEvent(event);
    }

    @Override
    public boolean dispatchTrackballEvent(MotionEvent event) {
        if (settling) return true;
        return super.dispatchTrackballEvent(event);
    }

    @Override
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        if (settling) return true;
        return super.dispatchGenericMotionEvent(event);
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
        tv.setTextColor(0xFF333333);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setLetterSpacing(0.14f);
        tv.setPadding(0, 0, 0, dp(4));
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
        updateStickyMemoView();
        updateNewsViews();
        updateBottomStats(now);
    }

    private void updateStickyMemoView() {
        boolean show = MinimalOptionsActivity.isStickyMemoOnSleepEnabled(this);
        String memo = show ? MinimalOptionsActivity.getPinnedMemo(this) : "";
        if (memo == null || memo.trim().isEmpty()) {
            stickyMemoBox.setVisibility(View.GONE);
        } else {
            stickyMemoTextView.setText(memo.trim());
            stickyMemoBox.setVisibility(View.VISIBLE);
        }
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
            int code = o.optInt("code", -1);
            String cond = decodeWmoCode(code);
            if (!Double.isNaN(cur)) {
                String temp = String.format(Locale.US, "%.0f°", cur);
                weatherMainView.setText(cond.isEmpty() ? temp : (temp + " " + cond));
            } else {
                weatherMainView.setText(cond.isEmpty() ? "--°" : cond);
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

    private String decodeWmoCode(int code) {
        if (code == 0) return "快晴";
        if (code == 1) return "晴";
        if (code == 2) return "晴時々曇";
        if (code == 3) return "曇";
        if (code == 45 || code == 48) return "霧";
        if (code >= 51 && code <= 57) return "霧雨";
        if (code >= 61 && code <= 67) return "雨";
        if (code >= 71 && code <= 77) return "雪";
        if (code >= 80 && code <= 82) return "にわか雨";
        if (code >= 85 && code <= 86) return "雪";
        if (code >= 95) return "雷雨";
        return "";
    }

    private String computeSunTimesText() {
        try {
            Calendar cal = Calendar.getInstance();
            int dayOfYear = cal.get(Calendar.DAY_OF_YEAR);
            double tzOffsetHours = cal.getTimeZone().getOffset(cal.getTimeInMillis()) / 3600000.0;
            String rise = calcSunEvent(dayOfYear, 35.68, 139.77, tzOffsetHours, true);
            String set = calcSunEvent(dayOfYear, 35.68, 139.77, tzOffsetHours, false);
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
        ra = (ra + (Math.floor(l / 90.0) * 90.0 - Math.floor(ra / 90.0) * 90.0)) / 15.0;

        double sinDec = 0.39782 * Math.sin(Math.toRadians(l));
        double cosDec = Math.cos(Math.asin(sinDec));
        double cosH = (Math.cos(Math.toRadians(90.833)) - (sinDec * Math.sin(Math.toRadians(lat))))
                / (cosDec * Math.cos(Math.toRadians(lat)));
        cosH = Math.max(-1.0, Math.min(1.0, cosH));
        double h = (sunrise ? (360.0 - Math.toDegrees(Math.acos(cosH))) : Math.toDegrees(Math.acos(cosH))) / 15.0;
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
            empty.setTextColor(0xFF444444);
            empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
            newsContainer.addView(empty);
            return;
        }
        int count = Math.min(items.size(), 8);
        Typeface mediumTf = Typeface.create("sans-serif-medium", Typeface.NORMAL);
        for (int i = 0; i < count; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(0, dp(4), 0, dp(4));

            TextView numView = new TextView(this);
            numView.setText(String.format(Locale.US, "%02d", i + 1));
            numView.setTextColor(0xFF555555);
            numView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            numView.setTypeface(Typeface.DEFAULT_BOLD);
            numView.setFontFeatureSettings("tnum");
            row.addView(numView, new LinearLayout.LayoutParams(
                    dp(26), LinearLayout.LayoutParams.WRAP_CONTENT));

            TextView titleView = new TextView(this);
            titleView.setText(items.get(i));
            titleView.setTextColor(Color.BLACK);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
            titleView.setTypeface(mediumTf);
            titleView.setSingleLine(true);
            titleView.setEllipsize(TextUtils.TruncateAt.END);
            row.addView(titleView, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            newsContainer.addView(row, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            if (i < count - 1) {
                newsContainer.addView(makeRule(1, 0xFFE2E2E2, 0));
            }
        }
    }

    private void updateBottomStats(Date now) {
        Map<String, Integer> focusLevels = new HashMap<>();
        Map<String, Integer> habitStages = new HashMap<>();
        String todayStr = ymdFormat.format(now);
        int todayPomoSets = 0;
        int goalSets = 8;
        int focusMin = 25;
        int todayHabitDone = 0;
        int totalHabits = 0;
        int streak = 0;

        try {
            SharedPreferences focusSp = getSharedPreferences("focus", Context.MODE_PRIVATE);
            goalSets = Math.max(1, focusSp.getInt("goalSets", 8));
            focusMin = focusSp.getInt("pomoFocus", 25);
            String setsDate = focusSp.getString("pmSetsDate", "");
            if (todayStr.equals(setsDate)) {
                todayPomoSets = focusSp.getInt("pmSets", 0);
            }

            Map<String, Integer> setsByDay = new HashMap<>();
            String sessionsRaw = focusSp.getString("sessions", "");
            if (sessionsRaw != null && !sessionsRaw.isEmpty()) {
                JSONArray arr = new JSONArray(sessionsRaw);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.optJSONObject(i);
                    if (o == null) continue;
                    long t = o.optLong("t", 0L);
                    int s = o.optInt("s", 0);
                    if (t > 0 && s > 0) {
                        String ds = ymdFormat.format(new Date(t));
                        setsByDay.put(ds, setsByDay.getOrDefault(ds, 0) + s);
                    }
                }
            }
            if (todayPomoSets > setsByDay.getOrDefault(todayStr, 0)) {
                setsByDay.put(todayStr, todayPomoSets);
            }
            for (Map.Entry<String, Integer> e : setsByDay.entrySet()) {
                int s = e.getValue();
                int lvl = (s <= 0) ? 0 : (s == 1 ? 1 : (s <= 3 ? 2 : (s <= 5 ? 3 : 4)));
                focusLevels.put(e.getKey(), lvl);
            }
        } catch (Throwable ignored) {
        }

        try {
            SharedPreferences habitSp = getSharedPreferences("habit", Context.MODE_PRIVATE);
            String exRaw = habitSp.getString("exercises", "");
            if (exRaw != null && !exRaw.isEmpty()) {
                totalHabits = new JSONArray(exRaw).length();
            }
            String doneRaw = habitSp.getString("done", "");
            if (doneRaw != null && !doneRaw.isEmpty()) {
                JSONObject doneObj = new JSONObject(doneRaw);
                Iterator<String> keys = doneObj.keys();
                while (keys.hasNext()) {
                    String ds = keys.next();
                    JSONArray arr = doneObj.optJSONArray(ds);
                    if (arr == null) continue;
                    Set<String> unique = new HashSet<>();
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject d = arr.optJSONObject(i);
                        if (d != null) {
                            String id = d.optString("e", "");
                            if (!id.isEmpty()) unique.add(id);
                        }
                    }
                    int doneCount = unique.size();
                    if (ds.equals(todayStr)) {
                        todayHabitDone = doneCount;
                    }
                    if (totalHabits > 0) {
                        int stage = (doneCount <= 0) ? 0 : (doneCount >= totalHabits ? 2 : 1);
                        habitStages.put(ds, stage);
                    }
                }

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
        } catch (Throwable ignored) {
        }

        pomoScoreView.setText(todayPomoSets + " / " + goalSets);
        pomoSubView.setText((todayPomoSets * focusMin) + " MIN TODAY");
        habitScoreView.setText(totalHabits > 0 ? (todayHabitDone + " / " + totalHabits) : (todayHabitDone + " DONE"));
        habitSubView.setText(streak > 0 ? ("STREAK " + streak + "D") : "TODAY");
        grassGraphView.setData(todayStr, focusLevels, habitStages);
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
        if (System.currentTimeMillis() - lastAt < NEWS_CACHE_MS && readCachedNewsList().size() >= 8) {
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
            conn.setConnectTimeout(1000);
            conn.setReadTimeout(1000);
            conn.setRequestProperty("User-Agent", "FoldDesktop");
            try (InputStream is = conn.getInputStream();
                 InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
                XmlPullParser xpp = factory.newPullParser();
                xpp.setInput(reader);
                int eventType = xpp.getEventType();
                boolean inItem = false;
                while (eventType != XmlPullParser.END_DOCUMENT && titles.size() < 12) {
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

    /** 28-day (7 cols x 4 rows) E-Ink Grass Graph ending at bottom-right = Today. */
    private static final class GrassGraphView extends View {
        private static final int COLS = 7;
        private static final int ROWS = 4;

        private String todayStr = "";
        private Map<String, Integer> focusLevels = new HashMap<>();
        private Map<String, Integer> habitStages = new HashMap<>();

        private final Paint inkFill = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint borderNormal = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint borderToday = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint hatchPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path triFocus = new Path();
        private final Path triHabit = new Path();
        private final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

        GrassGraphView(Context context) {
            super(context);
            float d = context.getResources().getDisplayMetrics().density;
            inkFill.setStyle(Paint.Style.FILL);
            inkFill.setColor(Color.BLACK);

            borderNormal.setStyle(Paint.Style.STROKE);
            borderNormal.setColor(Color.BLACK);
            borderNormal.setStrokeWidth(1.4f * d);

            borderToday.setStyle(Paint.Style.STROKE);
            borderToday.setColor(Color.BLACK);
            borderToday.setStrokeWidth(2.6f * d);

            hatchPaint.setStyle(Paint.Style.STROKE);
            hatchPaint.setColor(Color.BLACK);
            hatchPaint.setStrokeWidth(1.8f * d);
        }

        void setData(String todayStr,
                     Map<String, Integer> focusLevels, Map<String, Integer> habitStages) {
            this.todayStr = todayStr;
            this.focusLevels = focusLevels;
            this.habitStages = habitStages;
            requestLayout();
            invalidate();
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int w = MeasureSpec.getSize(widthMeasureSpec);
            float d = getResources().getDisplayMetrics().density;
            float gap = 3f * d;
            float cell = Math.max(4f, (w - gap * (COLS - 1)) / COLS);
            int h = Math.round(cell * ROWS + gap * (ROWS - 1));
            setMeasuredDimension(w, h);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float d = getResources().getDisplayMetrics().density;
            float gap = 3f * d;
            float totalW = getWidth();
            float cell = (totalW - gap * (COLS - 1)) / COLS;
            if (cell <= 2f) return;

            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_YEAR, -(COLS * ROWS - 1));

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    String ds = fmt.format(cal.getTime());
                    int focus = focusLevels.getOrDefault(ds, 0);
                    int habit = habitStages.getOrDefault(ds, 0);
                    boolean isToday = ds.equals(todayStr);

                    float x = c * (cell + gap);
                    float y = r * (cell + gap);
                    drawCell(canvas, x, y, cell, focus, habit, isToday, d);

                    cal.add(Calendar.DAY_OF_YEAR, 1);
                }
            }
        }

        private void drawCell(Canvas canvas, float x, float y, float size,
                              int focusLevel, int habitStage, boolean isToday, float d) {
            triFocus.reset();
            triFocus.moveTo(x, y);
            triFocus.lineTo(x + size, y);
            triFocus.lineTo(x, y + size);
            triFocus.close();

            triHabit.reset();
            triHabit.moveTo(x + size, y);
            triHabit.lineTo(x + size, y + size);
            triHabit.lineTo(x, y + size);
            triHabit.close();

            if (focusLevel >= 4) {
                canvas.drawPath(triFocus, inkFill);
            } else if (focusLevel > 0) {
                canvas.save();
                canvas.clipPath(triFocus);
                float barH = size * 0.17f;
                float barGap = size * 0.10f;
                for (int i = 0; i < focusLevel; i++) {
                    float top = y + i * (barH + barGap);
                    canvas.drawRect(x, top, x + size, top + barH, inkFill);
                }
                canvas.restore();
            }

            if (habitStage >= 2) {
                canvas.drawPath(triHabit, inkFill);
            } else if (habitStage == 1) {
                canvas.save();
                canvas.clipPath(triHabit);
                float step = 5.5f * d;
                for (float offset = -size; offset < size * 2f; offset += step) {
                    canvas.drawLine(x + offset, y + size, x + offset + size, y, hatchPaint);
                }
                canvas.restore();
            }

            Paint bp = isToday ? borderToday : borderNormal;
            float inset = bp.getStrokeWidth() / 2f;
            canvas.drawRect(x + inset, y + inset, x + size - inset, y + size - inset, bp);
        }
    }
}
