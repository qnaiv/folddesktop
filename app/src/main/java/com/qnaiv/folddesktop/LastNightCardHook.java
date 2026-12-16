package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.jvm.functions.Function1;

/**
 * The "last night" summary card inside the home info pages.
 *
 * Wired in through the repack overlay:
 *  - RedesignKt.buildInfoPages() result is passed through
 *    {@link #augmentPages(Object)}, which appends one extra page holding a
 *    marker InfoCardSpec (kind=WEB, url="fd://last-night") — display only,
 *    never persisted and never shown in the card editor;
 *  - RedesignKt.InfoPageCard() calls {@link #tryRender(Object, Object)}
 *    first; for the marker spec it renders this native card instead.
 *
 * The card exists only when Health Connect sleep permission is granted AND
 * at least one night is cached. No permission / no data -> no card at all
 * (no placeholder, no error UI on the home screen).
 */
public final class LastNightCardHook {

    public static final String MARKER_URL = "fd://last-night";
    private static final int GROUP_KEY = 0x4C4E4947; // "LNIG"

    private LastNightCardHook() {}

    // ------------------------------------------------------------- page hook

    @SuppressWarnings("unchecked")
    public static Object augmentPages(Object pagesObj) {
        try {
            if (!(pagesObj instanceof List)) return pagesObj;
            Context ctx = SleepData.appContext();
            if (ctx == null) return pagesObj;
            SleepData.refreshIfStale(ctx);
            if (!SleepData.hasPermission(ctx)) return pagesObj;
            if (!SleepData.hasData(ctx)) return pagesObj;
            Object marker = newMarkerSpec();
            if (marker == null) return pagesObj;
            List<Object> pages = new ArrayList<>((List<Object>) pagesObj);
            List<Object> row = new ArrayList<>();
            row.add(marker);
            pages.add(row);
            return pages;
        } catch (Throwable ignored) {
            return pagesObj;
        }
    }

    private static Object newMarkerSpec() {
        try {
            Class<?> kindCls = Class.forName("com.qnaiv.folddesktop.InfoCardKind");
            Object web = Enum.valueOf((Class<Enum>) kindCls, "WEB");
            Class<?> specCls = Class.forName("com.qnaiv.folddesktop.InfoCardSpec");
            Constructor<?> ctor = specCls.getConstructor(
                    kindCls, String.class, String.class, boolean.class, boolean.class);
            return ctor.newInstance(web, MARKER_URL, "昨夜", true, false);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static boolean isMarker(Object spec) {
        if (spec == null) return false;
        try {
            Object url = spec.getClass().getMethod("getUrl").invoke(spec);
            return MARKER_URL.equals(url);
        } catch (Throwable ignored) {
            return false;
        }
    }

    // --------------------------------------------------------------- render

    public static boolean tryRender(Object spec, Object composerObj) {
        if (!isMarker(spec)) return false;
        if (!(composerObj instanceof Composer)) return false;
        Composer composer = (Composer) composerObj;
        composer.startReplaceGroup(GROUP_KEY);
        AndroidView_androidKt.AndroidView(
                new Function1<Context, View>() {
                    @Override
                    public View invoke(Context ctx) {
                        FrameLayout frame = new FrameLayout(ctx);
                        frame.addView(buildCard(ctx));
                        return frame;
                    }
                },
                Modifier.Companion,
                new Function1<View, kotlin.Unit>() {
                    @Override
                    public kotlin.Unit invoke(View view) {
                        try {
                            if (view instanceof FrameLayout) {
                                FrameLayout f = (FrameLayout) view;
                                f.removeAllViews();
                                f.addView(buildCard(view.getContext()));
                            }
                        } catch (Throwable ignored) {
                        }
                        return kotlin.Unit.INSTANCE;
                    }
                },
                composer, 0, 0);
        composer.endReplaceGroup();
        return true;
    }

    // ----------------------------------------------------------------- view

    private static int[] themeColors(Context ctx) {
        long argb = 4294703862L; // base default paper
        try {
            SharedPreferences sp = ctx.getSharedPreferences("launcher", Context.MODE_PRIVATE);
            argb = sp.getLong("paper_argb", argb);
        } catch (Throwable ignored) {
        }
        int r = (int) ((argb >> 16) & 0xFF);
        int g = (int) ((argb >> 8) & 0xFF);
        int b = (int) (argb & 0xFF);
        double lum = (0.299 * r + 0.587 * g + 0.114 * b) / 255.0;
        if (lum > 0.55) {
            return new int[]{0xFF1C1A17, 0xFF6E675C}; // ink, muted on light paper
        }
        return new int[]{0xFFF5EFE2, 0xFFB9AF9C};     // paper-ish text on dark paper
    }

    private static View buildCard(final Context ctx) {
        int[] colors = themeColors(ctx);
        int ink = colors[0];
        int muted = colors[1];

        LinearLayout root = new LinearLayout(ctx);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(ctx, 16);
        root.setPadding(pad, SleepUi.dp(ctx, 12), pad, SleepUi.dp(ctx, 12));
        root.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent i = new Intent(ctx, UsageAnalysisActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    ctx.startActivity(i);
                } catch (Throwable ignored) {
                }
            }
        });

        SleepData.Night last = SleepData.lastNight(ctx);
        if (last == null) return root;

        TextView label = new TextView(ctx);
        label.setText("昨夜");
        label.setTextSize(12);
        label.setTextColor(muted);
        root.addView(label);

        String phrase = SleepData.dayOverDayPhrase(ctx);
        if (phrase != null) {
            TextView big = new TextView(ctx);
            big.setText(phrase);
            big.setTextSize(21);
            big.setTextColor(ink);
            big.setTypeface(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD);
            big.setPadding(0, SleepUi.dp(ctx, 4), 0, 0);
            root.addView(big);
        }

        TextView times = new TextView(ctx);
        times.setText("就寝 " + SleepUi.formatTimeOfDay(last.startMs)
                + " → 起床 " + SleepUi.formatTimeOfDay(last.endMs)
                + " ・ 睡眠 " + SleepUi.formatDuration(last.durationMs()));
        times.setTextSize(15);
        times.setTextColor(ink);
        times.setPadding(0, SleepUi.dp(ctx, 6), 0, 0);
        root.addView(times);

        int goal = SleepData.goalStartMin(ctx);
        int goalAxis = goal - 12 * 60;
        if (goalAxis < 0) goalAxis += 24 * 60;
        int diff = SleepData.bedtimeAxisMin(last.startMs) - goalAxis;
        String goalLine;
        if (Math.abs(diff) < 5) {
            goalLine = "目標 " + GateRules.formatMin(goal) + " ・ ほぼ目標どおり";
        } else if (diff > 0) {
            goalLine = "目標 " + GateRules.formatMin(goal) + " ・ " + diff + "分遅い";
        } else {
            goalLine = "目標 " + GateRules.formatMin(goal) + " ・ " + (-diff) + "分早い";
        }
        TextView goalTv = new TextView(ctx);
        goalTv.setText(goalLine);
        goalTv.setTextSize(13);
        goalTv.setTextColor(muted);
        goalTv.setPadding(0, SleepUi.dp(ctx, 4), 0, 0);
        root.addView(goalTv);

        List<SleepData.Night> nights = SleepData.cachedNights(ctx);
        if (nights.size() >= 2) {
            if (nights.size() > 7) nights = nights.subList(nights.size() - 7, nights.size());
            TrendView trend = new TrendView(ctx, nights, goalAxis, ink, muted);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, SleepUi.dp(ctx, 46));
            lp.topMargin = SleepUi.dp(ctx, 8);
            root.addView(trend, lp);
            TextView cap = new TextView(ctx);
            cap.setText("直近" + nights.size() + "日の就寝時刻");
            cap.setTextSize(11);
            cap.setTextColor(muted);
            root.addView(cap);
        }

        return root;
    }

    /** Tiny 7-night bedtime trend: dots + line, dashed goal line when in range. */
    private static final class TrendView extends View {
        private final List<SleepData.Night> nights;
        private final int goalAxis;
        private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint goalPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        TrendView(Context ctx, List<SleepData.Night> nights, int goalAxis, int ink, int muted) {
            super(ctx);
            this.nights = nights;
            this.goalAxis = goalAxis;
            linePaint.setStyle(Paint.Style.STROKE);
            linePaint.setStrokeWidth(SleepUi.dp(ctx, 1.5f));
            linePaint.setColor(ink);
            dotPaint.setStyle(Paint.Style.FILL);
            dotPaint.setColor(ink);
            goalPaint.setStyle(Paint.Style.STROKE);
            goalPaint.setStrokeWidth(SleepUi.dp(ctx, 1f));
            goalPaint.setColor(muted);
            goalPaint.setPathEffect(new android.graphics.DashPathEffect(
                    new float[]{SleepUi.dp(ctx, 4), SleepUi.dp(ctx, 3)}, 0));
        }

        @Override
        protected void onDraw(Canvas canvas) {
            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0 || nights.isEmpty()) return;
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (SleepData.Night n : nights) {
                int v = SleepData.bedtimeAxisMin(n.startMs);
                if (v < min) min = v;
                if (v > max) max = v;
            }
            if (goalAxis >= min - 60 && goalAxis <= max + 60) {
                if (goalAxis < min) min = goalAxis;
                if (goalAxis > max) max = goalAxis;
            }
            min -= 30;
            max += 30;
            if (max - min < 60) { max += 30; min -= 30; }
            float padX = SleepUi.dp(getContext(), 6);
            float top = SleepUi.dp(getContext(), 5);
            float bottom = h - top;
            float[] xs = new float[nights.size()];
            float[] ys = new float[nights.size()];
            for (int i = 0; i < nights.size(); i++) {
                int v = SleepData.bedtimeAxisMin(nights.get(i).startMs);
                xs[i] = nights.size() == 1 ? w / 2f
                        : padX + (w - 2 * padX) * i / (nights.size() - 1);
                ys[i] = top + (bottom - top) * (1f - (float) (v - min) / (max - min));
            }
            if (goalAxis >= min && goalAxis <= max) {
                float gy = top + (bottom - top) * (1f - (float) (goalAxis - min) / (max - min));
                canvas.drawLine(0, gy, w, gy, goalPaint);
            }
            android.graphics.Path path = new android.graphics.Path();
            for (int i = 0; i < nights.size(); i++) {
                if (i == 0) path.moveTo(xs[i], ys[i]);
                else path.lineTo(xs[i], ys[i]);
            }
            canvas.drawPath(path, linePaint);
            float r = SleepUi.dp(getContext(), 2.5f);
            for (int i = 0; i < nights.size(); i++) {
                canvas.drawCircle(xs[i], ys[i], r, dotPaint);
            }
        }
    }
}
