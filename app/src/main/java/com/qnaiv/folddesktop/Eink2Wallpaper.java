package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Eink2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/qnaiv/folddesktop/Eink2Wallpaper;", "", "<init>", "()V", "<set-?>", "", "pattern", "getPattern", "()I", "setPattern", "(I)V", "pattern$delegate", "Landroidx/compose/runtime/MutableState;", "loaded", "", "load", "", "context", "Landroid/content/Context;", "set", "value", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Eink2Wallpaper {
    private static boolean loaded;
    public static final Eink2Wallpaper INSTANCE = new Eink2Wallpaper();

    /* JADX INFO: renamed from: pattern$delegate, reason: from kotlin metadata */
    private static final MutableState pattern = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
    public static final int $stable = 8;

    private Eink2Wallpaper() {
    }

    public final int getPattern() {
        State $this$getValue$iv = pattern;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setPattern(int i) {
        MutableState $this$setValue$iv = pattern;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final void load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        int i = 1;
        loaded = true;
        String string = new Prefs(context).getString("eink2_wallpaper", "dot");
        if (!Intrinsics.areEqual(string, "checker")) {
            i = Intrinsics.areEqual(string, "none") ? 2 : 0;
        }
        setPattern(i);
    }

    public final void set(Context context, int value) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        setPattern(value);
        Prefs prefs = new Prefs(context);
        switch (value) {
            case 1:
                str = "checker";
                break;
            case 2:
                str = "none";
                break;
            default:
                str = "dot";
                break;
        }
        prefs.putString("eink2_wallpaper", str);
    }
}
