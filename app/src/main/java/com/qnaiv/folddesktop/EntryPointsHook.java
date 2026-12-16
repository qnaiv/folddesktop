package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * Entry points into the standalone activities added by the repack
 * (UsageAnalysisActivity / RestrictionSettingsActivity), wired into the
 * Kotlin/Compose UI through small overlay smali patches:
 *
 *  - DrawerRailKt$AppDrawerRail$5$4 (color-theme drawer header) shows a
 *    "使用状況分析" text button next to the settings button; its click
 *    handler is {@link #usageAnalysisClick()}.
 *  - SettingsKt.SettingsScreen gains two SettingsRows ("使用状況分析" and
 *    "制限設定") whose click handlers come from
 *    {@link #usageAnalysisAction(Context)} /
 *    {@link #restrictionSettingsAction(Context)}.
 *
 * Both activities live in this app, so plain explicit intents are used.
 * RestrictionSettingsActivity is not exported, but an explicit intent from
 * inside the same app still reaches it.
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

    public static Function0<Unit> restrictionSettingsAction(final Context ctx) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                open(ctx, RestrictionSettingsActivity.class);
                return Unit.INSTANCE;
            }
        };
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
