package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J!\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\u0010J'\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/qnaiv/folddesktop/LaunchHelper;", "", "<init>", "()V", "edgeAnimPair", "Lkotlin/Pair;", "", "fromLeftEdge", "", "edgeOptions", "Landroid/app/ActivityOptions;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Boolean;)Landroid/app/ActivityOptions;", "applyEdgeTransition", "", "(Landroid/content/Context;Ljava/lang/Boolean;)V", "launch", "pkg", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LaunchHelper {
    public static final int $stable = 0;
    public static final LaunchHelper INSTANCE = new LaunchHelper();

    private LaunchHelper() {
    }

    private final Pair<Integer, Integer> edgeAnimPair(boolean fromLeftEdge) {
        if (fromLeftEdge) {
            return TuplesKt.to(Integer.valueOf(R.anim.edge_enter_from_left), Integer.valueOf(R.anim.edge_exit_home_from_left));
        }
        return TuplesKt.to(Integer.valueOf(R.anim.edge_enter_from_right), Integer.valueOf(R.anim.edge_exit_home_from_right));
    }

    private final ActivityOptions edgeOptions(Context context, Boolean fromLeftEdge) {
        if (fromLeftEdge == null) {
            return null;
        }
        Pair<Integer, Integer> pairEdgeAnimPair = edgeAnimPair(fromLeftEdge.booleanValue());
        int enter = pairEdgeAnimPair.component1().intValue();
        int exit = pairEdgeAnimPair.component2().intValue();
        return ActivityOptions.makeCustomAnimation(context, enter, exit);
    }

    private final void applyEdgeTransition(Context context, Boolean fromLeftEdge) {
        if (fromLeftEdge == null) {
            return;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        Pair<Integer, Integer> pairEdgeAnimPair = edgeAnimPair(fromLeftEdge.booleanValue());
        int enter = pairEdgeAnimPair.component1().intValue();
        int exit = pairEdgeAnimPair.component2().intValue();
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                activity.overrideActivityTransition(0, enter, exit);
            } else {
                activity.overridePendingTransition(enter, exit);
            }
        } catch (Throwable th) {
        }
    }

    public static /* synthetic */ void launch$default(LaunchHelper launchHelper, Context context, String str, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        launchHelper.launch(context, str, bool);
    }

    public final void launch(Context context, String pkg, Boolean fromLeftEdge) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        PackageManager pm = context.getPackageManager();
        Intent intent = pm.getLaunchIntentForPackage(pkg);
        if (intent == null) {
            return;
        }
        intent.addFlags(268435456);
        ActivityOptions edgeOpts = edgeOptions(context, fromLeftEdge);
        try {
            if (edgeOpts != null) {
                context.startActivity(intent, edgeOpts.toBundle());
            } else {
                context.startActivity(intent);
            }
        } catch (Throwable th) {
            context.startActivity(intent);
        }
        applyEdgeTransition(context, fromLeftEdge);
        WindowState.INSTANCE.recordLaunch(context, pkg);
    }
}
