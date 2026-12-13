package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;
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
 * Proposal C ("Morning Briefing" Eink2 Home) for Minimal Phone:
 * - Top bar: Date + Weather + Sticky NOTE chip
 * - Center E2Window ("TODAY'S BRIEF"): Today's Events (up to 2) + Top News headlines (3)
 * - 1-Row Focus & Habit Status Bar: Today's Pomo/Habit counts + 7-day Grass Graph + [▶ 開始]
 * - Minimal Dock: apps registered as "よく使うアプリ" (long-press opens the same app menu as other themes)
 */
public final class Eink2BriefHomeHelper {

    private static final String NEWS_RSS_URL = "https://news.yahoo.co.jp/rss/topics/top-picks.xml";
    private static final String DREAM_PREFS = "dream_cache";
    private static final String KEY_NEWS_JSON = "news_titles_json";
    private static final String KEY_NEWS_AT = "news_fetched_at";
    private static final long NEWS_CACHE_MS = 60L * 60L * 1000L;

    private static final ExecutorService NEWS_EXEC = Executors.newSingleThreadExecutor();
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static volatile boolean fetchingNews = false;
    private static volatile Context sAppCtx = null;

    private Eink2BriefHomeHelper() {}

    public static kotlin.jvm.functions.Function0<kotlin.Unit> createOpenAlarmAction() {
        return new kotlin.jvm.functions.Function0<kotlin.Unit>() {
            @Override
            public kotlin.Unit invoke() {
                openAlarmApp(resolveAppContext());
                return kotlin.Unit.INSTANCE;
            }
        };
    }

    private static Context resolveAppContext() {
        if (sAppCtx != null) return sAppCtx;
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Object app = at.getMethod("currentApplication").invoke(null);
            if (app instanceof Context) {
                sAppCtx = (Context) app;
                return sAppCtx;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static void openAlarmApp(Context ctx) {
        if (ctx == null) return;
        try {
            Intent i = new Intent(android.provider.AlarmClock.ACTION_SHOW_ALARMS);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
            return;
        } catch (Throwable ignored) {
        }
        try {
            Intent i = new Intent(android.provider.AlarmClock.ACTION_SET_ALARM);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
            return;
        } catch (Throwable ignored) {
        }
        String[] pkgs = new String[]{"com.google.android.deskclock", "com.android.deskclock"};
        for (String pkg : pkgs) {
            try {
                Intent i = ctx.getPackageManager().getLaunchIntentForPackage(pkg);
                if (i != null) {
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    ctx.startActivity(i);
                    return;
                }
            } catch (Throwable ignored) {
            }
        }
    }

    public static void openCalendarApp(Context ctx) {
        if (ctx == null) return;
        try {
            android.net.Uri uri = android.provider.CalendarContract.CONTENT_URI
                    .buildUpon()
                    .appendPath("time")
                    .appendPath(String.valueOf(System.currentTimeMillis()))
                    .build();
            Intent i = new Intent(Intent.ACTION_VIEW, uri);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
            return;
        } catch (Throwable ignored) {
        }
        try {
            Intent i = Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_CALENDAR);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
            return;
        } catch (Throwable ignored) {
        }
        Eink2NavHelper.navigateToActivity(ctx, ScheduleActivity.class);
    }

    public static void startGroup(Object composerObj, int key) {
        ((androidx.compose.runtime.Composer) composerObj).startReplaceGroup(key);
    }

    public static void endGroup(Object composerObj) {
        ((androidx.compose.runtime.Composer) composerObj).endReplaceGroup();
    }

    public static void renderBriefHome(Object lambdaObj, Object columnScopeObj, Object composerObj) {
        androidx.compose.runtime.Composer composer = (androidx.compose.runtime.Composer) composerObj;
        composer.startReplaceGroup(0x3a91e123);
        androidx.compose.ui.Modifier mod = androidx.compose.foundation.layout.ColumnScope.weight$default(
                (androidx.compose.foundation.layout.ColumnScope) columnScopeObj,
                androidx.compose.ui.Modifier.Companion,
                1.0f,
                false,
                2,
                null);
        mod = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(mod, 0.0f, 1, null);
        BriefArgs args = extractArgs(lambdaObj);
        // factory は最初の1回しか走らないので、よく使うアプリの登録・解除やアプリ一覧の読み込み完了は
        // update（再コンポーズのたびに呼ばれる）でドックへ反映する。
        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(
                createFactory(args),
                mod,
                createUpdate(args),
                composer,
                0,
                0);
        composer.endReplaceGroup();
    }

    public static boolean isEnabled(Object lambdaObj) {
        try {
            if (lambdaObj != null) {
                java.lang.reflect.Field f = lambdaObj.getClass().getDeclaredField("$context");
                f.setAccessible(true);
                Object ctxObj = f.get(lambdaObj);
                if (ctxObj instanceof Context) {
                    sAppCtx = ((Context) ctxObj).getApplicationContext();
                    return MinimalOptionsActivity.isBriefHomeEnabled((Context) ctxObj);
                }
            }
        } catch (Throwable ignored) {
        }
        return MinimalOptionsActivity.isBriefHomeEnabled(null);
    }

    public static Function1<Context, View> createFactoryFromLambda(Object lambdaObj) {
        return createFactory(extractArgs(lambdaObj));
    }

    public static Function1<Context, View> createFactory(
            final Object homeData,
            final List<?> quickEntries,
            final List<String> recentPkgs) {
        BriefArgs args = new BriefArgs();
        args.homeData = homeData;
        args.quickEntries = quickEntries;
        args.recentPkgs = recentPkgs;
        return createFactory(args);
    }

    private static Function1<Context, View> createFactory(final BriefArgs args) {
        return new Function1<Context, View>() {
            @Override
            public View invoke(Context ctx) {
                return buildBriefHomeView(ctx, args);
            }
        };
    }

    private static Function1<View, kotlin.Unit> createUpdate(final BriefArgs args) {
        return new Function1<View, kotlin.Unit>() {
            @Override
            public kotlin.Unit invoke(View view) {
                try {
                    if (view != null && view.getTag() instanceof DockState) {
                        refreshDock(view.getContext(), (DockState) view.getTag(), args);
                    }
                } catch (Throwable ignored) {
                }
                return kotlin.Unit.INSTANCE;
            }
        };
    }

    /** Compose 側ラムダ（Eink2Kt$Eink2HomeContent$3$1$1）が持っている値。 */
    private static final class BriefArgs {
        Object homeData;
        List<?> quickEntries;
        List<String> recentPkgs;
        /** 通常テーマと同じアプリメニュー（長押しメニュー）を開く関数。引数は AppEntry。 */
        Function1<Object, Object> onAppMenu;
    }

    @SuppressWarnings("unchecked")
    private static BriefArgs extractArgs(Object lambdaObj) {
        BriefArgs a = new BriefArgs();
        if (lambdaObj == null) return a;
        a.homeData = readLambdaField(lambdaObj, "$d");
        Object q = readLambdaField(lambdaObj, "$quickEntries");
        if (q instanceof List<?>) a.quickEntries = (List<?>) q;
        Object r = readLambdaField(lambdaObj, "$recentPkgs");
        if (r instanceof List<?>) a.recentPkgs = (List<String>) r;
        Object m = readLambdaField(lambdaObj, "$onAppMenu");
        if (m instanceof Function1) a.onAppMenu = (Function1<Object, Object>) m;
        return a;
    }

    private static Object readLambdaField(Object obj, String name) {
        try {
            java.lang.reflect.Field f = obj.getClass().getDeclaredField(name);
            f.setAccessible(true);
            return f.get(obj);
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static View buildBriefHomeView(
            final Context ctx,
            final Object homeData,
            final List<?> quickEntries,
            final List<String> recentPkgs) {
        BriefArgs args = new BriefArgs();
        args.homeData = homeData;
        args.quickEntries = quickEntries;
        args.recentPkgs = recentPkgs;
        return buildBriefHomeView(ctx, args);
    }

    private static View buildBriefHomeView(final Context ctx, final BriefArgs args) {
        final Object homeData = args.homeData;

        LinearLayout root = new LinearLayout(ctx);
        root.setOrientation(LinearLayout.VERTICAL);
        int padH = dp(ctx, 13);
        int padV = dp(ctx, 9);
        root.setPadding(padH, padV, padH, padV);

        // 1. Date + Weather + Sticky NOTE chip bar
        root.addView(buildTopBriefBar(ctx), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        root.addView(spaceV(ctx, 8));

        // 2. TODAY'S BRIEF Window (Events + News, fills available middle space)
        LinearLayout briefBody = new LinearLayout(ctx);
        briefBody.setOrientation(LinearLayout.VERTICAL);
        briefBody.setPadding(dp(ctx, 11), dp(ctx, 8), dp(ctx, 11), dp(ctx, 8));

        // Events section
        LinearLayout evHeaderRow = new LinearLayout(ctx);
        evHeaderRow.setOrientation(LinearLayout.HORIZONTAL);
        evHeaderRow.setGravity(Gravity.CENTER_VERTICAL);
        evHeaderRow.addView(Eink2NavHelper.createE2Chip(ctx, "予定", true));
        evHeaderRow.addView(spaceH(ctx, 8));

        List<EventItem> todayEvents = extractTodayEvents(homeData);
        TextView evCountTv = new TextView(ctx);
        evCountTv.setText(todayEvents.isEmpty() ? "今日の予定なし" : (todayEvents.size() + "件"));
        Eink2NavHelper.applyE2Text(evCountTv, ctx, 12f, Eink2NavHelper.COLOR_INK, 0.5f);
        evHeaderRow.addView(evCountTv);
        evHeaderRow.setOnClickListener(v -> Eink2NavHelper.navigateToActivity(ctx, ScheduleActivity.class));
        briefBody.addView(evHeaderRow);

        if (!todayEvents.isEmpty()) {
            int maxEv = Math.min(2, todayEvents.size());
            for (int i = 0; i < maxEv; i++) {
                EventItem ev = todayEvents.get(i);
                LinearLayout evRow = new LinearLayout(ctx);
                evRow.setOrientation(LinearLayout.HORIZONTAL);
                evRow.setGravity(Gravity.CENTER_VERTICAL);
                evRow.setPadding(dp(ctx, 2), dp(ctx, 4), dp(ctx, 2), dp(ctx, 2));
                evRow.setOnClickListener(v -> Eink2NavHelper.navigateToActivity(ctx, ScheduleActivity.class));

                TextView timeTv = new TextView(ctx);
                timeTv.setText(ev.allDay ? "終日" : ev.timeStr);
                Eink2NavHelper.applyE2Text(timeTv, ctx, 12.5f, Eink2NavHelper.COLOR_INK, 0f);
                evRow.addView(timeTv, new LinearLayout.LayoutParams(
                        dp(ctx, 46), LinearLayout.LayoutParams.WRAP_CONTENT));

                TextView titleTv = new TextView(ctx);
                titleTv.setText(ev.title);
                Eink2NavHelper.applyE2Text(titleTv, ctx, 13.5f, Eink2NavHelper.COLOR_INK, 0f);
                titleTv.setSingleLine(true);
                titleTv.setEllipsize(TextUtils.TruncateAt.END);
                evRow.addView(titleTv, new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                briefBody.addView(evRow);
            }
        }

        briefBody.addView(spaceV(ctx, 5));
        briefBody.addView(Eink2NavHelper.createDottedLine(ctx));
        briefBody.addView(spaceV(ctx, 6));

        // News section (3 headlines)
        LinearLayout newsHeaderRow = new LinearLayout(ctx);
        newsHeaderRow.setOrientation(LinearLayout.HORIZONTAL);
        newsHeaderRow.setGravity(Gravity.CENTER_VERTICAL);
        newsHeaderRow.addView(Eink2NavHelper.createE2Chip(ctx, "NEWS", false));
        newsHeaderRow.addView(spaceH(ctx, 8));
        TextView newsHint = new TextView(ctx);
        newsHint.setText("タップで記事一覧へ");
        Eink2NavHelper.applyE2Text(newsHint, ctx, 11f, Eink2NavHelper.COLOR_INK, 0.5f);
        newsHeaderRow.addView(newsHint);
        newsHeaderRow.setOnClickListener(v -> Eink2NavHelper.navigateToActivity(ctx, NewsActivity.class));
        briefBody.addView(newsHeaderRow);

        final LinearLayout newsListBox = new LinearLayout(ctx);
        newsListBox.setOrientation(LinearLayout.VERTICAL);
        newsListBox.setPadding(0, dp(ctx, 4), 0, 0);
        newsListBox.setOnClickListener(v -> Eink2NavHelper.navigateToActivity(ctx, NewsActivity.class));
        briefBody.addView(newsListBox);

        renderNewsLines(ctx, newsListBox);
        refreshNewsAsyncIfNeeded(ctx, newsListBox);

        View briefWindow = Eink2NavHelper.wrapInE2Window(
                ctx, "TODAY'S BRIEF", true, null, briefBody, true);
        root.addView(briefWindow, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        root.addView(spaceV(ctx, 8));

        // 3. 1-Row Focus & Habit Status Bar with 7-Day Grass Graph
        root.addView(buildFocusHabitBar(ctx), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        root.addView(spaceV(ctx, 8));

        // 4. Minimal Dock: よく使うアプリに登録したアプリだけ（登録順）
        FrameLayout dockHolder = new FrameLayout(ctx);
        root.addView(dockHolder, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        DockState dockState = new DockState(dockHolder);
        root.setTag(dockState);
        refreshDock(ctx, dockState, args);

        return root;
    }

    private static View buildTopBriefBar(final Context ctx) {
        LinearLayout content = new LinearLayout(ctx);
        content.setOrientation(LinearLayout.HORIZONTAL);
        content.setGravity(Gravity.CENTER_VERTICAL);
        content.setPadding(dp(ctx, 10), dp(ctx, 6), dp(ctx, 10), dp(ctx, 6));

        String dateStr = new SimpleDateFormat("M/d(E)", Locale.JAPANESE).format(new Date());
        String weatherStr = readWeatherSummary(ctx);

        TextView dateTv = new TextView(ctx);
        dateTv.setText(dateStr);
        Eink2NavHelper.applyE2Text(dateTv, ctx, 13.5f, Eink2NavHelper.COLOR_INK, 0.5f);
        dateTv.setSingleLine(true);
        dateTv.setPadding(0, dp(ctx, 2), dp(ctx, 6), dp(ctx, 2));
        dateTv.setOnClickListener(v -> openCalendarApp(ctx));
        content.addView(dateTv);

        TextView weatherTv = new TextView(ctx);
        weatherTv.setText(weatherStr);
        Eink2NavHelper.applyE2Text(weatherTv, ctx, 13.5f, Eink2NavHelper.COLOR_INK, 0.5f);
        weatherTv.setSingleLine(true);
        weatherTv.setEllipsize(TextUtils.TruncateAt.END);
        content.addView(weatherTv, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        String memo = MinimalOptionsActivity.getPinnedMemo(ctx);
        if (memo != null && !memo.trim().isEmpty()) {
            content.addView(spaceH(ctx, 6));
            TextView memoChip = Eink2NavHelper.createE2Chip(ctx, "NOTE: " + memo.trim(), false);
            memoChip.setMaxWidth(dp(ctx, 150));
            memoChip.setSingleLine(true);
            memoChip.setEllipsize(TextUtils.TruncateAt.END);
            memoChip.setOnClickListener(v -> openQuickMemoInput(ctx));
            content.addView(memoChip);
        }

        return wrapInShadowBox(ctx, content);
    }

    private static View buildFocusHabitBar(final Context ctx) {
        StatsSummary stats = loadTodayStats(ctx);

        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(ctx, 9), dp(ctx, 6), dp(ctx, 9), dp(ctx, 6));

        TextView labelTv = new TextView(ctx);
        String habitStr = stats.totalHabits > 0
                ? (stats.todayHabitDone + "/" + stats.totalHabits)
                : String.valueOf(stats.todayHabitDone);
        labelTv.setText("集中" + stats.todayPomoSets + "/" + stats.goalSets + " 習慣" + habitStr);
        Eink2NavHelper.applyE2Text(labelTv, ctx, 12f, Eink2NavHelper.COLOR_INK, 0f);
        labelTv.setSingleLine(true);
        labelTv.setOnClickListener(v -> openPomodoroScreen(-1));
        row.addView(labelTv);

        row.addView(spaceH(ctx, 6));

        WeekGrassView grass = new WeekGrassView(ctx, stats.todayStr, stats.focusLevels, stats.habitStages);
        grass.setOnClickListener(v -> openPomodoroScreen(-1));
        LinearLayout.LayoutParams grassLp = new LinearLayout.LayoutParams(
                0, dp(ctx, 30), 1f);
        row.addView(grass, grassLp);

        row.addView(spaceH(ctx, 6));

        View startBtn = Eink2NavHelper.createE2Button(ctx, "▶ 開始", true, () -> openPomodoroScreen(-1));
        row.addView(startBtn);

        return wrapInShadowBox(ctx, row);
    }

    /** ドックの表示状態。タップ・長押し時は常に最新の recentPkgs / onAppMenu を使う。 */
    private static final class DockState {
        final FrameLayout holder;
        String signature;
        List<String> recentPkgs;
        Function1<Object, Object> onAppMenu;
        DockState(FrameLayout holder) {
            this.holder = holder;
        }
    }

    private static final int DOCK_MAX = 30;

    /** 登録内容が変わったときだけドックを作り直す。 */
    private static void refreshDock(Context ctx, DockState st, BriefArgs args) {
        if (ctx == null || st == null) return;
        st.recentPkgs = args.recentPkgs;
        st.onAppMenu = args.onAppMenu;
        String sig = dockSignature(ctx, args.quickEntries);
        if (sig.equals(st.signature)) return;
        st.signature = sig;
        List<DockApp> apps = extractDockApps(ctx, args.quickEntries, DOCK_MAX);
        st.holder.removeAllViews();
        st.holder.addView(buildMinimalDock(ctx, apps, st), new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));
    }

    private static View buildMinimalDock(
            final Context ctx,
            final List<DockApp> apps,
            final DockState st) {

        if (apps.isEmpty()) {
            TextView hint = new TextView(ctx);
            hint.setText("ドロワーでアプリを長押し →「よく使うアプリに登録」");
            Eink2NavHelper.applyE2Text(hint, ctx, 12f, Eink2NavHelper.COLOR_INK, 0.5f);
            hint.setSingleLine(true);
            hint.setEllipsize(TextUtils.TruncateAt.END);
            hint.setPadding(dp(ctx, 10), dp(ctx, 9), dp(ctx, 10), dp(ctx, 9));
            return wrapInShadowBox(ctx, hint);
        }

        android.widget.HorizontalScrollView hsv = new android.widget.HorizontalScrollView(ctx);
        hsv.setHorizontalScrollBarEnabled(false);
        hsv.setOverScrollMode(View.OVER_SCROLL_NEVER);

        LinearLayout dock = new LinearLayout(ctx);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setGravity(Gravity.CENTER_VERTICAL);
        dock.setPadding(dp(ctx, 6), dp(ctx, 7), dp(ctx, 6), dp(ctx, 7));

        ColorMatrix cm = new ColorMatrix();
        cm.setSaturation(0f);
        ColorMatrixColorFilter grayFilter = new ColorMatrixColorFilter(cm);

        for (int i = 0; i < apps.size(); i++) {
            final DockApp app = apps.get(i);
            LinearLayout item = new LinearLayout(ctx);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER_HORIZONTAL);
            item.setOnClickListener(v -> launchDockApp(ctx, app, st.recentPkgs));
            item.setOnLongClickListener(v -> openDockAppMenu(app, st));

            FrameLayout iconBox = new FrameLayout(ctx);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Color.WHITE);
            bg.setStroke(dp(ctx, 2), Eink2NavHelper.COLOR_INK);
            iconBox.setBackground(bg);

            if (app.icon != null) {
                ImageView iv = new ImageView(ctx);
                iv.setImageBitmap(app.icon);
                iv.setColorFilter(grayFilter);
                iv.setPadding(dp(ctx, 4), dp(ctx, 4), dp(ctx, 4), dp(ctx, 4));
                iconBox.addView(iv, new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
            } else {
                TextView ch = new TextView(ctx);
                String initial = app.label.isEmpty() ? "?" : app.label.substring(0, 1).toUpperCase(Locale.US);
                ch.setText(initial);
                ch.setGravity(Gravity.CENTER);
                Eink2NavHelper.applyE2Text(ch, ctx, 15f, Eink2NavHelper.COLOR_INK, 0f);
                iconBox.addView(ch, new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
            }

            item.addView(wrapInSmallShadow(ctx, iconBox, dp(ctx, 36), dp(ctx, 36)),
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT));

            TextView nameTv = new TextView(ctx);
            nameTv.setText(app.label);
            Eink2NavHelper.applyE2Text(nameTv, ctx, 10.5f, Eink2NavHelper.COLOR_INK, 0f);
            nameTv.setSingleLine(true);
            nameTv.setEllipsize(TextUtils.TruncateAt.END);
            nameTv.setGravity(Gravity.CENTER);
            nameTv.setPadding(dp(ctx, 2), dp(ctx, 3), dp(ctx, 2), 0);
            item.addView(nameTv, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

            dock.addView(item, new LinearLayout.LayoutParams(
                    dp(ctx, 64), LinearLayout.LayoutParams.WRAP_CONTENT));
        }

        hsv.addView(dock, new android.widget.FrameLayout.LayoutParams(
                android.widget.FrameLayout.LayoutParams.WRAP_CONTENT,
                android.widget.FrameLayout.LayoutParams.WRAP_CONTENT));

        return wrapInShadowBox(ctx, hsv);
    }

    /** 通常テーマのよく使うアプリ欄と同じアプリメニュー（外す・アンインストールなど）を開く。 */
    private static boolean openDockAppMenu(DockApp app, DockState st) {
        Function1<Object, Object> menu = st.onAppMenu;
        if (menu == null || app.appEntry == null) return false;
        try {
            menu.invoke(app.appEntry);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static View wrapInShadowBox(final Context ctx, View inner) {
        final int shadowPx = dp(ctx, 3);
        FrameLayout outer = new FrameLayout(ctx) {
            private final Paint shadowPaint = new Paint();
            {
                shadowPaint.setStyle(Paint.Style.FILL);
                shadowPaint.setColor(Eink2NavHelper.COLOR_INK);
            }

            @Override
            protected void dispatchDraw(Canvas canvas) {
                int w = getWidth();
                int h = getHeight();
                if (w > shadowPx && h > shadowPx) {
                    canvas.drawRect(shadowPx, shadowPx, w, h, shadowPaint);
                }
                super.dispatchDraw(canvas);
            }
        };
        outer.setWillNotDraw(false);
        outer.setPadding(0, 0, shadowPx, shadowPx);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Eink2NavHelper.COLOR_WIN_BG);
        bg.setStroke(dp(ctx, 2), Eink2NavHelper.COLOR_INK);
        inner.setBackground(bg);

        outer.addView(inner, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));
        return outer;
    }

    private static View wrapInSmallShadow(final Context ctx, View inner, int wDpPx, int hDpPx) {
        final int shadowPx = dp(ctx, 2);
        FrameLayout outer = new FrameLayout(ctx) {
            private final Paint shadowPaint = new Paint();
            {
                shadowPaint.setStyle(Paint.Style.FILL);
                shadowPaint.setColor(Eink2NavHelper.COLOR_INK);
            }

            @Override
            protected void dispatchDraw(Canvas canvas) {
                int w = getWidth();
                int h = getHeight();
                if (w > shadowPx && h > shadowPx) {
                    canvas.drawRect(shadowPx, shadowPx, w, h, shadowPaint);
                }
                super.dispatchDraw(canvas);
            }
        };
        outer.setWillNotDraw(false);
        outer.setPadding(0, 0, shadowPx, shadowPx);
        outer.addView(inner, new FrameLayout.LayoutParams(wDpPx, hDpPx));
        return outer;
    }

    private static void renderNewsLines(Context ctx, LinearLayout box) {
        box.removeAllViews();
        List<String> titles = readCachedNews(ctx);
        if (titles.isEmpty()) {
            TextView tv = new TextView(ctx);
            tv.setText("ニュースを取得中…");
            Eink2NavHelper.applyE2Text(tv, ctx, 13f, Eink2NavHelper.COLOR_INK, 0f);
            box.addView(tv);
            return;
        }
        int max = Math.min(3, titles.size());
        for (int i = 0; i < max; i++) {
            TextView tv = new TextView(ctx);
            tv.setText(String.format(Locale.US, "%02d. %s", i + 1, titles.get(i)));
            Eink2NavHelper.applyE2Text(tv, ctx, 13.5f, Eink2NavHelper.COLOR_INK, 0f);
            tv.setSingleLine(true);
            tv.setEllipsize(TextUtils.TruncateAt.END);
            tv.setPadding(0, dp(ctx, 2), 0, dp(ctx, 2));
            box.addView(tv);
        }
    }

    private static List<String> readCachedNews(Context ctx) {
        List<String> out = new ArrayList<>();
        try {
            SharedPreferences sp = ctx.getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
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

    private static void refreshNewsAsyncIfNeeded(final Context ctx, final LinearLayout newsListBox) {
        if (fetchingNews) return;
        SharedPreferences sp = ctx.getSharedPreferences(DREAM_PREFS, Context.MODE_PRIVATE);
        long at = sp.getLong(KEY_NEWS_AT, 0L);
        if (System.currentTimeMillis() - at < NEWS_CACHE_MS && !readCachedNews(ctx).isEmpty()) {
            return;
        }
        fetchingNews = true;
        NEWS_EXEC.execute(() -> {
            try {
                List<String> titles = fetchYahooTop3();
                if (!titles.isEmpty()) {
                    JSONArray arr = new JSONArray();
                    for (String t : titles) arr.put(t);
                    sp.edit()
                            .putString(KEY_NEWS_JSON, arr.toString())
                            .putLong(KEY_NEWS_AT, System.currentTimeMillis())
                            .apply();
                    MAIN_HANDLER.post(() -> renderNewsLines(ctx, newsListBox));
                }
            } catch (Throwable ignored) {
            } finally {
                fetchingNews = false;
            }
        });
    }

    private static List<String> fetchYahooTop3() throws Exception {
        List<String> titles = new ArrayList<>();
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(NEWS_RSS_URL).openConnection();
            conn.setConnectTimeout(4000);
            conn.setReadTimeout(4000);
            conn.setRequestProperty("User-Agent", "FoldDesktop");
            try (InputStream is = conn.getInputStream();
                 InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
                XmlPullParser xpp = factory.newPullParser();
                xpp.setInput(reader);
                int ev = xpp.getEventType();
                boolean inItem = false;
                while (ev != XmlPullParser.END_DOCUMENT && titles.size() < 10) {
                    if (ev == XmlPullParser.START_TAG) {
                        String tag = xpp.getName();
                        if ("item".equalsIgnoreCase(tag)) inItem = true;
                        else if (inItem && "title".equalsIgnoreCase(tag)) {
                            String txt = xpp.nextText();
                            if (txt != null && !txt.trim().isEmpty()) titles.add(txt.trim());
                        }
                    } else if (ev == XmlPullParser.END_TAG && "item".equalsIgnoreCase(xpp.getName())) {
                        inItem = false;
                    }
                    ev = xpp.next();
                }
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        return titles;
    }

    private static String readWeatherSummary(Context ctx) {
        try {
            SharedPreferences sp = ctx.getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String raw = sp.getString("weather_json", null);
            if (raw == null || raw.isEmpty()) return "";
            JSONObject o = new JSONObject(raw);
            double cur = o.optDouble("cur", Double.NaN);
            int code = o.optInt("code", -1);
            String cond = decodeWmoCode(code);
            if (!Double.isNaN(cur)) {
                String t = String.format(Locale.US, "%.0f°", cur);
                return cond.isEmpty() ? t : (cond + " " + t);
            }
            return cond;
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static String decodeWmoCode(int code) {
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

    private static final class EventItem {
        final String title;
        final String timeStr;
        final boolean allDay;
        EventItem(String title, String timeStr, boolean allDay) {
            this.title = title;
            this.timeStr = timeStr;
            this.allDay = allDay;
        }
    }

    private static List<EventItem> extractTodayEvents(Object homeData) {
        List<EventItem> out = new ArrayList<>();
        if (homeData == null) return out;
        try {
            Object rawList = homeData.getClass().getMethod("getEvents").invoke(homeData);
            if (!(rawList instanceof List<?>)) return out;
            SimpleDateFormat dayFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            SimpleDateFormat timeFmt = new SimpleDateFormat("HH:mm", Locale.US);
            String today = dayFmt.format(new Date());
            for (Object obj : (List<?>) rawList) {
                if (obj == null) continue;
                Class<?> c = obj.getClass();
                long startMs = ((Number) c.getMethod("getStartMs").invoke(obj)).longValue();
                if (!today.equals(dayFmt.format(new Date(startMs)))) continue;
                String title = String.valueOf(c.getMethod("getTitle").invoke(obj));
                boolean allDay = Boolean.TRUE.equals(c.getMethod("getAllDay").invoke(obj));
                out.add(new EventItem(title, timeFmt.format(new Date(startMs)), allDay));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static final class DockApp {
        final Object appEntry;
        final String pkg;
        final String label;
        final Bitmap icon;
        DockApp(Object appEntry, String pkg, String label, Bitmap icon) {
            this.appEntry = appEntry;
            this.pkg = pkg;
            this.label = label;
            this.icon = icon;
        }
    }

    /**
     * よく使うアプリ（QuickEntry$AppE）だけを登録順に並べる。
     * アプリ一覧の読み込み前などで quickEntries にアプリがまだ無いときだけ、
     * 同じ登録リスト（launcher の "pinned"）から組み立てる。
     * 最近使ったアプリやデスクトップのアプリは混ぜない。
     */
    private static List<DockApp> extractDockApps(Context ctx, List<?> quickEntries, int max) {
        List<DockApp> out = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (Object app : quickEntryApps(quickEntries)) {
            if (out.size() >= max) break;
            try {
                String pkg = String.valueOf(app.getClass().getMethod("getPkg").invoke(app));
                String label = String.valueOf(app.getClass().getMethod("getLabel").invoke(app));
                Object iconObj = app.getClass().getMethod("getIcon").invoke(app);
                Bitmap icon = iconObj instanceof Bitmap ? (Bitmap) iconObj : null;
                if (seen.add(pkg)) {
                    out.add(new DockApp(app, pkg, label, icon));
                }
            } catch (Throwable ignored) {
            }
        }
        if (out.isEmpty()) {
            android.content.pm.PackageManager pm = ctx.getPackageManager();
            for (String pkg : pinnedCsvPkgs(ctx)) {
                if (out.size() >= max) break;
                addPkgToDock(pm, pkg, out, seen);
            }
        }
        return out;
    }

    /** quickEntries のうちアプリ（AppE）の AppEntry だけを取り出す。フォルダ・Webショートカット等は除く。 */
    private static List<Object> quickEntryApps(List<?> quickEntries) {
        List<Object> apps = new ArrayList<>();
        if (quickEntries == null) return apps;
        for (Object entry : quickEntries) {
            if (entry == null) continue;
            if (!entry.getClass().getName().endsWith("QuickEntry$AppE")) continue;
            try {
                Object app = entry.getClass().getMethod("getApp").invoke(entry);
                if (app != null) apps.add(app);
            } catch (Throwable ignored) {
            }
        }
        return apps;
    }

    private static List<String> pinnedCsvPkgs(Context ctx) {
        List<String> out = new ArrayList<>();
        try {
            SharedPreferences sp = ctx.getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String csv = sp.getString("pinned", "");
            if (csv == null || csv.isEmpty()) return out;
            for (String raw : csv.split(",")) {
                if (raw == null) continue;
                String pkg = raw.trim();
                if (!pkg.isEmpty()) out.add(pkg);
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    /** 登録内容が変わったかを判定するための文字列。 */
    private static String dockSignature(Context ctx, List<?> quickEntries) {
        StringBuilder sb = new StringBuilder();
        List<Object> apps = quickEntryApps(quickEntries);
        if (!apps.isEmpty()) {
            sb.append("q:");
            for (Object app : apps) {
                String pkg;
                try {
                    pkg = String.valueOf(app.getClass().getMethod("getPkg").invoke(app));
                } catch (Throwable t) {
                    pkg = "?";
                }
                sb.append(pkg).append('@').append(System.identityHashCode(app)).append(',');
            }
        } else {
            sb.append("p:");
            for (String pkg : pinnedCsvPkgs(ctx)) {
                sb.append(pkg).append(',');
            }
        }
        return sb.toString();
    }

    private static void addPkgToDock(
            android.content.pm.PackageManager pm,
            String pkg,
            List<DockApp> out,
            Set<String> seen) {
        if (pkg == null || pkg.isEmpty() || !seen.add(pkg)) return;
        try {
            if (pm.getLaunchIntentForPackage(pkg) == null) return;
            android.content.pm.ApplicationInfo ai = pm.getApplicationInfo(pkg, 0);
            String label = String.valueOf(pm.getApplicationLabel(ai));
            android.graphics.drawable.Drawable dr = pm.getApplicationIcon(ai);
            Bitmap bmp = drawableToBitmap(dr);
            out.add(new DockApp(newAppEntry(pkg, label, bmp), pkg, label, bmp));
        } catch (Throwable ignored) {
        }
    }

    /** 長押しメニューに渡せるよう、登録リストから組み立てたアプリにも AppEntry を作っておく。 */
    private static Object newAppEntry(String pkg, String label, Bitmap icon) {
        try {
            Class<?> cls = Class.forName("com.qnaiv.folddesktop.AppEntry");
            return cls.getConstructor(String.class, String.class, Bitmap.class, int.class)
                    .newInstance(pkg, label, icon, 0);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Bitmap drawableToBitmap(android.graphics.drawable.Drawable dr) {
        if (dr == null) return null;
        if (dr instanceof android.graphics.drawable.BitmapDrawable) {
            Bitmap b = ((android.graphics.drawable.BitmapDrawable) dr).getBitmap();
            if (b != null) return b;
        }
        int w = Math.max(48, dr.getIntrinsicWidth());
        int h = Math.max(48, dr.getIntrinsicHeight());
        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        dr.setBounds(0, 0, w, h);
        dr.draw(c);
        return bmp;
    }

    private static void launchDockApp(Context ctx, DockApp app, List<String> recentPkgs) {
        try {
            if (app.appEntry != null) {
                Class<?> nhCls = Class.forName("com.qnaiv.folddesktop.NowHomeKt");
                Method m = nhCls.getMethod("onBarAppTap", Context.class, app.appEntry.getClass(), boolean.class, List.class);
                m.invoke(null, ctx, app.appEntry, false, recentPkgs);
                return;
            }
        } catch (Throwable ignored) {
        }
        try {
            Intent i = ctx.getPackageManager().getLaunchIntentForPackage(app.pkg);
            if (i != null) {
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ctx.startActivity(i);
            }
        } catch (Throwable ignored) {
        }
    }

    private static void openPomodoroScreen(int minutes) {
        try {
            Class<?> fnCls = Class.forName("com.qnaiv.folddesktop.FocusNav");
            Object fnInst = fnCls.getField("INSTANCE").get(null);
            fnCls.getMethod("openPomo", int.class).invoke(fnInst, minutes);
        } catch (Throwable ignored) {
        }
    }

    private static void openQuickMemoInput(Context ctx) {
        try {
            Intent i = new Intent(ctx, QuickLauncherActivity.class);
            i.putExtra("init_char", "!");
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            ctx.startActivity(i);
        } catch (Throwable ignored) {
        }
    }

    private static final class StatsSummary {
        final String todayStr;
        final int todayPomoSets;
        final int goalSets;
        final int todayHabitDone;
        final int totalHabits;
        final Map<String, Integer> focusLevels;
        final Map<String, Integer> habitStages;
        StatsSummary(String todayStr, int todayPomoSets, int goalSets, int todayHabitDone,
                     int totalHabits, Map<String, Integer> focusLevels, Map<String, Integer> habitStages) {
            this.todayStr = todayStr;
            this.todayPomoSets = todayPomoSets;
            this.goalSets = goalSets;
            this.todayHabitDone = todayHabitDone;
            this.totalHabits = totalHabits;
            this.focusLevels = focusLevels;
            this.habitStages = habitStages;
        }
    }

    private static StatsSummary loadTodayStats(Context ctx) {
        SimpleDateFormat ymdFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        String todayStr = ymdFmt.format(new Date());
        Map<String, Integer> focusLevels = new HashMap<>();
        Map<String, Integer> habitStages = new HashMap<>();
        int todayPomoSets = 0;
        int goalSets = 8;
        int todayHabitDone = 0;
        int totalHabits = 0;

        try {
            SharedPreferences focusSp = ctx.getSharedPreferences("focus", Context.MODE_PRIVATE);
            goalSets = Math.max(1, focusSp.getInt("goalSets", 8));
            if (todayStr.equals(focusSp.getString("pmSetsDate", ""))) {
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
                        String ds = ymdFmt.format(new Date(t));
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
            SharedPreferences habitSp = ctx.getSharedPreferences("habit", Context.MODE_PRIVATE);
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
                    if (ds.equals(todayStr)) todayHabitDone = doneCount;
                    if (totalHabits > 0) {
                        int stage = (doneCount <= 0) ? 0 : (doneCount >= totalHabits ? 2 : 1);
                        habitStages.put(ds, stage);
                    }
                }
            }
        } catch (Throwable ignored) {
        }

        return new StatsSummary(todayStr, todayPomoSets, goalSets, todayHabitDone, totalHabits, focusLevels, habitStages);
    }

    /** Single-row 7-day E-Ink Grass Graph (7 cols x 1 row, ending at Today on right). */
    private static final class WeekGrassView extends View {
        private static final int COLS = 7;

        private final String todayStr;
        private final Map<String, Integer> focusLevels;
        private final Map<String, Integer> habitStages;
        private final Paint inkFill = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint borderNormal = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint borderToday = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint hatchPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path triFocus = new Path();
        private final Path triHabit = new Path();
        private final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

        WeekGrassView(Context ctx, String todayStr,
                      Map<String, Integer> focusLevels, Map<String, Integer> habitStages) {
            super(ctx);
            this.todayStr = todayStr;
            this.focusLevels = focusLevels;
            this.habitStages = habitStages;
            float d = ctx.getResources().getDisplayMetrics().density;

            inkFill.setStyle(Paint.Style.FILL);
            inkFill.setColor(Eink2NavHelper.COLOR_INK);

            borderNormal.setStyle(Paint.Style.STROKE);
            borderNormal.setColor(Eink2NavHelper.COLOR_INK);
            borderNormal.setStrokeWidth(1.2f * d);

            borderToday.setStyle(Paint.Style.STROKE);
            borderToday.setColor(Eink2NavHelper.COLOR_INK);
            borderToday.setStrokeWidth(2.2f * d);

            hatchPaint.setStyle(Paint.Style.STROKE);
            hatchPaint.setColor(Eink2NavHelper.COLOR_INK);
            hatchPaint.setStrokeWidth(1.5f * d);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float d = getResources().getDisplayMetrics().density;
            float gap = 3.5f * d;
            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) return;

            float cell = Math.min(h, (w - gap * (COLS - 1)) / COLS);
            if (cell <= 2f) return;
            float startX = 0f;
            float startY = (h - cell) / 2f;

            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_YEAR, -(COLS - 1));

            for (int c = 0; c < COLS; c++) {
                String ds = fmt.format(cal.getTime());
                int focus = focusLevels.getOrDefault(ds, 0);
                int habit = habitStages.getOrDefault(ds, 0);
                boolean isToday = ds.equals(todayStr);

                float x = startX + c * (cell + gap);
                drawCell(canvas, x, startY, cell, focus, habit, isToday, d);
                cal.add(Calendar.DAY_OF_YEAR, 1);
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
                float step = 4.5f * d;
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

    private static View spaceV(Context ctx, int dpVal) {
        View v = new View(ctx);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(ctx, dpVal)));
        return v;
    }

    private static View spaceH(Context ctx, int dpVal) {
        View v = new View(ctx);
        v.setLayoutParams(new LinearLayout.LayoutParams(dp(ctx, dpVal), 1));
        return v;
    }

    private static int dp(Context ctx, int val) {
        return Eink2NavHelper.dp(ctx, val);
    }
}
