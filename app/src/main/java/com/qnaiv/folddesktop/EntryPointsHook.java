package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * Entry points into the standalone activities added by the repack
 * (UsageAnalysisActivity / FocusHabitActivity), wired into the
 * Kotlin/Compose UI through small overlay smali patches:
 *
 *  - DrawerRailKt$AppDrawerRail$5$4 (color-theme drawer header) shows a
 *    "使用状況分析" text button next to the settings button; its click
 *    handler is {@link #usageAnalysisClick()}.
 *  - SettingsKt.SettingsScreen gains two SettingsRows ("使用状況分析" and
 *    "制限設定") whose click handlers come from
 *    {@link #usageAnalysisAction(Context)} /
 *    {@link #restrictionSettingsAction(Context)}.
 *  - MainActivity.openFocusSettings() and the FocusNav.settingsRequested
 *    effect are patched to call {@link #openFocusHabit(Context)}, so the
 *    settings menu's 「集中と習慣」 row and the restriction block screens
 *    land on the restructured hub instead of the old flat screen.
 *
 * Both activities live in this app, so plain explicit intents are used.
 * FocusHabitActivity is not exported, but an explicit intent from inside
 * the same app still reaches it.
 */
public final class EntryPointsHook {

    private EntryPointsHook() {}

    /** Stateless click action for the drawer header (context resolved at click time). */
    private static final Function0<Unit> USAGE_ANALYSIS_CLICK = new Function0<Unit>() {
        @Override
        public Unit invoke() {
            open(null, UsageAnalysisActivity.class);
            return Unit.INSTANCE;
        }
    };

    public static Function0<Unit> usageAnalysisClick() {
        return USAGE_ANALYSIS_CLICK;
    }

    public static Function0<Unit> usageAnalysisAction(final Context ctx) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                open(ctx, UsageAnalysisActivity.class);
                return Unit.INSTANCE;
            }
        };
    }

    /** 「制限設定」 row: straight to the hub's 制限 sub-page. */
    public static Function0<Unit> restrictionSettingsAction(final Context ctx) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                openFocusHabit(ctx, FocusHabitActivity.PAGE_RESTRICT);
                return Unit.INSTANCE;
            }
        };
    }

    /** Opens the 「集中と習慣」 hub. Called from the patched
     *  MainActivity.openFocusSettings() and the settingsRequested effect. */
    public static void openFocusHabit(Context ctx) {
        openFocusHabit(ctx, null);
    }

    public static void openFocusHabit(Context ctx, String page) {
        try {
            Context c = ctx != null ? ctx : SleepData.appContext();
            if (c == null) return;
            Intent i = new Intent(c, FocusHabitActivity.class);
            if (page != null) i.putExtra(FocusHabitActivity.EXTRA_PAGE, page);
            if (!(c instanceof Activity)) {
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
            c.startActivity(i);
        } catch (Throwable ignored) {
        }
    }

    private static void open(Context ctx, Class<?> cls) {
        try {
            Context c = ctx != null ? ctx : SleepData.appContext();
            if (c == null) return;
            Intent i = new Intent(c, cls);
            if (!(c instanceof Activity)) {
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
            c.startActivity(i);
        } catch (Throwable ignored) {
        }
    }
}
