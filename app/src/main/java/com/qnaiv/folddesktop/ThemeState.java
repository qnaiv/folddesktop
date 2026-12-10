package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/ThemeState;", "", "<init>", "()V", "<set-?>", "", "currentId", "getCurrentId", "()Ljava/lang/String;", "setCurrentId", "(Ljava/lang/String;)V", "currentId$delegate", "Landroidx/compose/runtime/MutableState;", "", "epaper", "getEpaper", "()Z", "setEpaper", "(Z)V", "epaper$delegate", "eink2", "getEink2", "setEink2", "eink2$delegate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ThemeState {
    public static final int $stable = 0;
    public static final ThemeState INSTANCE = new ThemeState();

    /* JADX INFO: renamed from: currentId$delegate, reason: from kotlin metadata */
    private static final MutableState currentId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("kinari", null, 2, null);

    /* JADX INFO: renamed from: epaper$delegate, reason: from kotlin metadata */
    private static final MutableState epaper = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: eink2$delegate, reason: from kotlin metadata */
    private static final MutableState eink2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private ThemeState() {
    }

    public final String getCurrentId() {
        State $this$getValue$iv = currentId;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setCurrentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = currentId;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getEpaper() {
        State $this$getValue$iv = epaper;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setEpaper(boolean z) {
        MutableState $this$setValue$iv = epaper;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getEink2() {
        State $this$getValue$iv = eink2;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setEink2(boolean z) {
        MutableState $this$setValue$iv = eink2;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }
}
