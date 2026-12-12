package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.BatteryManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Shared Eink2 retro-OS desktop chrome (E2Desktop wallpaper, E2MenuBar, E2Window with stripes
 * and hard drop-shadow, E2Button, E2Chip, E2DottedLine, E2HintBar, and DotGothic16 font)
 * matching Eink2Kt 1:1 for ScheduleActivity ("予定") and NewsActivity ("ニュース").
 */
public final class Eink2NavHelper {

    public static final int COLOR_PAPER = 0xFFF6F1EA;
    public static final int COLOR_WIN_BG = 0xFFFDFBF5;
    public static final int COLOR_INK = 0xFF111111;

    private static Typeface cachedDotFont;
    private static boolean fontLoaded;

    private Eink2NavHelper() {}

    public static Typeface getEink2Font(Context ctx) {
        if (!fontLoaded) {
            fontLoaded = true;
            try {
                cachedDotFont = Typeface.createFromAsset(ctx.getAssets(), "fonts/DotGothic16-Regular.ttf");
            } catch (Throwable ignored) {
                cachedDotFont = Typeface.MONOSPACE;
            }
        }
        return cachedDotFont != null ? cachedDotFont : Typeface.DEFAULT;
    }

    public static void applyE2Text(TextView tv, Context ctx, float sp, int color, float letterSpacingSp) {
        tv.setTypeface(getEink2Font(ctx));
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        tv.setTextColor(color);
        tv.setIncludeFontPadding(false);
        if (letterSpacingSp > 0f && sp > 0f) {
            tv.setLetterSpacing(letterSpacingSp / sp);
        }
    }

    /**
     * Desktop root LinearLayout (VERTICAL) that draws Eink2Palette.Paper + user's selected
     * Eink2Wallpaper pattern ("dot", "checker", or "none" from SharedPreferences("launcher")).
     */
    public static LinearLayout createDesktopRoot(final Context ctx) {
        final int pattern = readWallpaperPattern(ctx);
        LinearLayout root = new LinearLayout(ctx) {
            private final Paint dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            private final Paint checkerPaint = new Paint();

            {
                dotPaint.setStyle(Paint.Style.FILL);
                dotPaint.setColor((COLOR_INK & 0x00FFFFFF) | 0x80000000); // 50% alpha Ink
                checkerPaint.setStyle(Paint.Style.FILL);
                checkerPaint.setColor((COLOR_INK & 0x00FFFFFF) | 0x1A000000); // 10% alpha Ink
            }

            @Override
            protected void onDraw(Canvas canvas) {
                canvas.drawColor(COLOR_PAPER);
                int w = getWidth();
                int h = getHeight();
                if (w <= 0 || h <= 0 || pattern == 2) {
                    return;
                }
                float density = ctx.getResources().getDisplayMetrics().density;
                if (pattern == 1) {
                    // Checkerboard: 4dp squares
                    float s = 4f * density;
                    int row = 0;
                    for (float y = 0f; y < h; y += s, row++) {
                        float startX = (row % 2 == 0) ? 0f : s;
                        for (float x = startX; x < w; x += 2f * s) {
                            canvas.drawRect(x, y, x + s, y + s, checkerPaint);
                        }
                    }
                } else {
                    // Default "dot": step = 6dp, r = 0.8dp
                    float step = 6f * density;
                    float r = 0.8f * density;
                    for (float y = step / 2f; y < h + r; y += step) {
                        for (float x = step / 2f; x < w + r; x += step) {
                            canvas.drawCircle(x, y, r, dotPaint);
                        }
                    }
                }
            }
        };
        root.setOrientation(LinearLayout.VERTICAL);
        root.setWillNotDraw(false);
        return root;
    }

    private static int readWallpaperPattern(Context ctx) {
        try {
            SharedPreferences sp = ctx.getSharedPreferences("launcher", Context.MODE_PRIVATE);
            String val = sp.getString("eink2_wallpaper", "dot");
            if ("checker".equals(val)) return 1;
            if ("none".equals(val)) return 2;
        } catch (Throwable ignored) {
        }
        return 0;
    }

    /**
     * Top menu bar matching Eink2Kt.E2MenuBar (WinBg fill, FD 19dp badge, DotGothic16 tabs,
     * HH:mm clock + drawn 24x12dp E2BatteryIcon, and 2dp Ink bottom border).
     */
    public static View buildMenuBar(final Activity activity, final String activeTab) {
        LinearLayout wrapper = new LinearLayout(activity);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        wrapper.setBackgroundColor(COLOR_WIN_BG);

        LinearLayout bar = new LinearLayout(activity);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(activity, 12), dp(activity, 5), dp(activity, 12), dp(activity, 5));

        // "FD" 19dp x 19dp Ink square badge
        TextView fd = new TextView(activity);
        fd.setText("FD");
        applyE2Text(fd, activity, 10f, COLOR_PAPER, 0f);
        fd.setBackgroundColor(COLOR_INK);
        fd.setGravity(Gravity.CENTER);
        fd.setOnClickListener(v -> navigateTo(activity, "ホーム"));
        LinearLayout.LayoutParams fdLp = new LinearLayout.LayoutParams(dp(activity, 19), dp(activity, 19));
        fdLp.rightMargin = dp(activity, 15);
        bar.addView(fd, fdLp);

        List<String> labels = MinimalOptionsActivity.getEink2MenuLabels();
        for (final String label : labels) {
            boolean isActive = label.equals(activeTab);
            TextView tab = new TextView(activity);
            tab.setText(label);
            applyE2Text(tab, activity, 14f, isActive ? COLOR_PAPER : COLOR_INK, 1f);
            tab.setPadding(dp(activity, 5), dp(activity, 1), dp(activity, 5), dp(activity, 1));
            if (isActive) {
                tab.setBackgroundColor(COLOR_INK);
            } else {
                tab.setOnClickListener(v -> navigateTo(activity, label));
            }
            LinearLayout.LayoutParams tabLp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tabLp.rightMargin = dp(activity, 10);
            bar.addView(tab, tabLp);
        }

        View spacer = new View(activity);
        bar.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1f));

        // Clock + 4dp gap + E2BatteryIcon
        TextView clock = new TextView(activity);
        clock.setText(new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date()));
        applyE2Text(clock, activity, 14f, COLOR_INK, 1f);
        bar.addView(clock);

        View batGap = new View(activity);
        bar.addView(batGap, new LinearLayout.LayoutParams(dp(activity, 4), 1));

        View batteryIcon = createBatteryIcon(activity, readBatteryPct(activity));
        bar.addView(batteryIcon, new LinearLayout.LayoutParams(dp(activity, 24), dp(activity, 12)));

        wrapper.addView(bar);
        wrapper.addView(createSolidRule(activity, 2));

        return wrapper;
    }

    /**
     * Classic retro-OS E2Window:
     * - 5dp hard offset solid Ink drop-shadow
     * - 2dp solid Ink outer border on WinBg fill
     * - Title bar with 11dp square button, horizontal pinstripes (E2Stripes), centered title, pinstripes
     * - 2dp solid Ink divider under title bar
     * - Body container holding contentView
     */
    public static View wrapInE2Window(
            final Context ctx,
            final String title,
            final boolean filledSquare,
            final Runnable onSquareClick,
            final View contentView,
            final boolean fillHeight) {

        final int shadowPx = dp(ctx, 5);
        FrameLayout outer = new FrameLayout(ctx) {
            private final Paint shadowPaint = new Paint();
            {
                shadowPaint.setStyle(Paint.Style.FILL);
                shadowPaint.setColor(COLOR_INK);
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

        LinearLayout win = new LinearLayout(ctx);
        win.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable winBg = new GradientDrawable();
        winBg.setColor(COLOR_WIN_BG);
        winBg.setStroke(dp(ctx, 2), COLOR_INK);
        win.setBackground(winBg);

        // Title bar: [11dp sq] 8dp [E2Stripes] 8dp [Title] 8dp [E2Stripes]
        LinearLayout titleBar = new LinearLayout(ctx);
        titleBar.setOrientation(LinearLayout.HORIZONTAL);
        titleBar.setGravity(Gravity.CENTER_VERTICAL);
        titleBar.setPadding(dp(ctx, 9), dp(ctx, 4), dp(ctx, 9), dp(ctx, 4));

        View sq = new View(ctx);
        if (filledSquare) {
            sq.setBackgroundColor(COLOR_INK);
        } else {
            GradientDrawable sqBg = new GradientDrawable();
            sqBg.setColor(COLOR_WIN_BG);
            sqBg.setStroke(dp(ctx, 2), COLOR_INK);
            sq.setBackground(sqBg);
        }
        if (onSquareClick != null) {
            sq.setOnClickListener(v -> onSquareClick.run());
        }
        titleBar.addView(sq, new LinearLayout.LayoutParams(dp(ctx, 11), dp(ctx, 11)));

        titleBar.addView(new View(ctx), new LinearLayout.LayoutParams(dp(ctx, 8), 1));
        titleBar.addView(createStripesView(ctx), new LinearLayout.LayoutParams(0, dp(ctx, 8), 1f));
        titleBar.addView(new View(ctx), new LinearLayout.LayoutParams(dp(ctx, 8), 1));

        TextView titleTv = new TextView(ctx);
        titleTv.setText(title);
        applyE2Text(titleTv, ctx, 15f, COLOR_INK, 2f);
        titleTv.setSingleLine(true);
        titleBar.addView(titleTv, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        titleBar.addView(new View(ctx), new LinearLayout.LayoutParams(dp(ctx, 8), 1));
        titleBar.addView(createStripesView(ctx), new LinearLayout.LayoutParams(0, dp(ctx, 8), 1f));

        win.addView(titleBar, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        win.addView(createSolidRule(ctx, 2));

        if (fillHeight) {
            win.addView(contentView, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
            outer.addView(win, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        } else {
            win.addView(contentView, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            outer.addView(win, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));
        }
        return outer;
    }

    /**
     * Horizontal window title-bar pinstripes matching Eink2Kt.E2Stripes (1.6dp bar every 3.6dp).
     */
    public static View createStripesView(final Context ctx) {
        return new View(ctx) {
            private final Paint paint = new Paint();
            {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(COLOR_INK);
            }

            @Override
            protected void onDraw(Canvas canvas) {
                float density = ctx.getResources().getDisplayMetrics().density;
                float lh = 1.6f * density;
                float step = 3.6f * density;
                int w = getWidth();
                int h = getHeight();
                for (float y = 0f; y < h; y += step) {
                    canvas.drawRect(0f, y, w, Math.min(h, y + lh), paint);
                }
            }
        };
    }

    /**
     * Retro-OS E2Button with 3dp hard offset Ink drop-shadow and 2dp Ink border.
     */
    public static View createE2Button(final Context ctx, String label, boolean inverted, Runnable onClick) {
        final int shadowPx = dp(ctx, 3);
        FrameLayout outer = new FrameLayout(ctx) {
            private final Paint shadowPaint = new Paint();
            {
                shadowPaint.setStyle(Paint.Style.FILL);
                shadowPaint.setColor(COLOR_INK);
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

        TextView tv = new TextView(ctx);
        tv.setText(label);
        applyE2Text(tv, ctx, 14f, inverted ? COLOR_PAPER : COLOR_INK, 1f);
        tv.setPadding(dp(ctx, 13), dp(ctx, 5), dp(ctx, 13), dp(ctx, 5));

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(inverted ? COLOR_INK : COLOR_WIN_BG);
        bg.setStroke(dp(ctx, 2), COLOR_INK);
        tv.setBackground(bg);

        if (onClick != null) {
            outer.setClickable(true);
            outer.setOnClickListener(v -> onClick.run());
        }

        outer.addView(tv, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT));
        return outer;
    }

    /**
     * Retro-OS E2Chip (7dp x 1dp padding, 2dp Ink border or solid Ink fill when inverted).
     */
    public static TextView createE2Chip(Context ctx, String text, boolean inverted) {
        TextView tv = new TextView(ctx);
        tv.setText(text);
        applyE2Text(tv, ctx, 12f, inverted ? COLOR_PAPER : COLOR_INK, 0.5f);
        tv.setPadding(dp(ctx, 7), dp(ctx, 1), dp(ctx, 7), dp(ctx, 1));
        if (inverted) {
            tv.setBackgroundColor(COLOR_INK);
        } else {
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(COLOR_WIN_BG);
            bg.setStroke(dp(ctx, 2), COLOR_INK);
            tv.setBackground(bg);
        }
        return tv;
    }

    /**
     * Dotted horizontal separator matching Eink2Kt.E2DottedLine (2dp height, r=0.7dp circle every 4dp).
     */
    public static View createDottedLine(final Context ctx) {
        View v = new View(ctx) {
            private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
            {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(COLOR_INK);
            }

            @Override
            protected void onDraw(Canvas canvas) {
                float density = ctx.getResources().getDisplayMetrics().density;
                float step = 4f * density;
                float r = 0.7f * density;
                float cy = getHeight() / 2f;
                int w = getWidth();
                for (float x = step / 2f; x < w; x += step) {
                    canvas.drawCircle(x, cy, r, paint);
                }
            }
        };
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(ctx, 2)));
        return v;
    }

    public static View createSolidRule(Context ctx, int heightDp) {
        View v = new View(ctx);
        v.setBackgroundColor(COLOR_INK);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(ctx, heightDp)));
        return v;
    }

    /**
     * Bottom hint bar matching Eink2Kt.E2HintBar:
     * 2dp Ink top border, WinBg fill, [KEY] label pairs on left, "eink テーマ2" on right.
     */
    public static View buildHintBar(Context ctx, String[][] items, String rightText) {
        LinearLayout wrapper = new LinearLayout(ctx);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        wrapper.setBackgroundColor(COLOR_WIN_BG);
        wrapper.addView(createSolidRule(ctx, 2));

        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(ctx, 12), dp(ctx, 6), dp(ctx, 12), dp(ctx, 6));

        if (items != null) {
            for (String[] pair : items) {
                if (pair == null || pair.length < 2) continue;
                TextView keyTv = new TextView(ctx);
                keyTv.setText(pair[0]);
                applyE2Text(keyTv, ctx, 12f, COLOR_PAPER, 0f);
                keyTv.setBackgroundColor(COLOR_INK);
                keyTv.setPadding(dp(ctx, 6), dp(ctx, 1), dp(ctx, 6), dp(ctx, 1));
                row.addView(keyTv);

                row.addView(new View(ctx), new LinearLayout.LayoutParams(dp(ctx, 5), 1));

                TextView labelTv = new TextView(ctx);
                labelTv.setText(pair[1]);
                applyE2Text(labelTv, ctx, 12.5f, COLOR_INK, 1f);
                row.addView(labelTv);

                row.addView(new View(ctx), new LinearLayout.LayoutParams(dp(ctx, 16), 1));
            }
        }

        row.addView(new View(ctx), new LinearLayout.LayoutParams(0, 1, 1f));

        if (rightText != null && !rightText.isEmpty()) {
            TextView rightTv = new TextView(ctx);
            rightTv.setText(rightText);
            applyE2Text(rightTv, ctx, 12.5f, COLOR_INK, 1f);
            row.addView(rightTv);
        }

        wrapper.addView(row);
        return wrapper;
    }

    private static View createBatteryIcon(final Context ctx, final int batteryPct) {
        return new View(ctx) {
            private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            {
                strokePaint.setStyle(Paint.Style.STROKE);
                strokePaint.setColor(COLOR_INK);
                fillPaint.setStyle(Paint.Style.FILL);
                fillPaint.setColor(COLOR_INK);
            }

            @Override
            protected void onDraw(Canvas canvas) {
                float density = ctx.getResources().getDisplayMetrics().density;
                float w = getWidth();
                float h = getHeight();
                float strokeW = 1.5f * density;
                strokePaint.setStrokeWidth(strokeW);

                float nubW = 3f * density;
                float bodyW = w - nubW - (1f * density);
                float half = strokeW / 2f;
                canvas.drawRect(half, half, bodyW - half, h - half, strokePaint);

                if (batteryPct >= 0) {
                    int clamped = Math.max(0, Math.min(100, batteryPct));
                    float inner = 2f * density;
                    float fillW = (bodyW - 2f * inner) * (clamped / 100f);
                    if (fillW > 0f) {
                        canvas.drawRect(inner, inner, inner + fillW, h - inner, fillPaint);
                    }
                }
                float nubH = 4f * density;
                canvas.drawRect(bodyW, (h - nubH) / 2f, bodyW + nubW, (h + nubH) / 2f, fillPaint);
            }
        };
    }

    private static int readBatteryPct(Context ctx) {
        try {
            BatteryManager bm = (BatteryManager) ctx.getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                return bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
            }
        } catch (Throwable ignored) {
        }
        return -1;
    }

    public static void navigateToActivity(Context ctx, Class<?> activityCls) {
        try {
            Intent i = new Intent(ctx, activityCls);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            ctx.startActivity(i);
        } catch (Throwable ignored) {
        }
    }

    public static void navigateTo(Activity current, String targetTab) {
        try {
            if ("予定".equals(targetTab)) {
                if (!(current instanceof ScheduleActivity)) {
                    Intent i = new Intent(current, ScheduleActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    current.startActivity(i);
                    current.overridePendingTransition(0, 0);
                    if (!(current.getClass().getName().endsWith("MainActivity"))) {
                        current.finish();
                        current.overridePendingTransition(0, 0);
                    }
                }
                return;
            }
            if ("ニュース".equals(targetTab)) {
                if (!(current instanceof NewsActivity)) {
                    Intent i = new Intent(current, NewsActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    current.startActivity(i);
                    current.overridePendingTransition(0, 0);
                    if (!(current.getClass().getName().endsWith("MainActivity"))) {
                        current.finish();
                        current.overridePendingTransition(0, 0);
                    }
                }
                return;
            }

            if ("ホーム".equals(targetTab) || "設定".equals(targetTab)) {
                try {
                    Class<?> fnCls = Class.forName("com.qnaiv.folddesktop.FocusNav");
                    Object fnInst = fnCls.getField("INSTANCE").get(null);
                    fnCls.getMethod("setPomoOpen", boolean.class).invoke(fnInst, false);
                } catch (Throwable ignored) {
                }
            }

            Class<?> mainCls = Class.forName("com.qnaiv.folddesktop.MainActivity");
            Intent intent = new Intent(current, mainCls);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if ("集中".equals(targetTab)) {
                intent.putExtra("open_pomo", true);
            } else if ("設定".equals(targetTab)) {
                intent.putExtra("open_settings", true);
            }
            current.startActivity(intent);
            current.overridePendingTransition(0, 0);
            if (!current.getClass().equals(mainCls)) {
                current.finish();
                current.overridePendingTransition(0, 0);
            }
        } catch (Throwable ignored) {
        }
    }

    public static int dp(Context ctx, int value) {
        return Math.round(value * ctx.getResources().getDisplayMetrics().density);
    }
}
