package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverlayService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR/\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\u001c\u001a\u0004\u0018\u00010\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR/\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0004\u001a\u0004\u0018\u00010 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/qnaiv/folddesktop/OverlayBus;", "", "<init>", "()V", "<set-?>", "", "drawerRequested", "getDrawerRequested", "()Z", "setDrawerRequested", "(Z)V", "drawerRequested$delegate", "Landroidx/compose/runtime/MutableState;", "topMaximized", "getTopMaximized", "setTopMaximized", "topMaximized$delegate", "manualSummon", "getManualSummon", "setManualSummon", "manualSummon$delegate", "", "dockMenuPkg", "getDockMenuPkg", "()Ljava/lang/String;", "setDockMenuPkg", "(Ljava/lang/String;)V", "dockMenuPkg$delegate", "dockFolderId", "getDockFolderId", "setDockFolderId", "dockFolderId$delegate", "", "dockSetIndex", "getDockSetIndex", "()Ljava/lang/Integer;", "setDockSetIndex", "(Ljava/lang/Integer;)V", "dockSetIndex$delegate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverlayBus {
    public static final int $stable = 0;
    public static final OverlayBus INSTANCE = new OverlayBus();

    /* JADX INFO: renamed from: drawerRequested$delegate, reason: from kotlin metadata */
    private static final MutableState drawerRequested = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: topMaximized$delegate, reason: from kotlin metadata */
    private static final MutableState topMaximized = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: manualSummon$delegate, reason: from kotlin metadata */
    private static final MutableState manualSummon = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: dockMenuPkg$delegate, reason: from kotlin metadata */
    private static final MutableState dockMenuPkg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: dockFolderId$delegate, reason: from kotlin metadata */
    private static final MutableState dockFolderId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: dockSetIndex$delegate, reason: from kotlin metadata */
    private static final MutableState dockSetIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    private OverlayBus() {
    }

    public final boolean getDrawerRequested() {
        State $this$getValue$iv = drawerRequested;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setDrawerRequested(boolean z) {
        MutableState $this$setValue$iv = drawerRequested;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getTopMaximized() {
        State $this$getValue$iv = topMaximized;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setTopMaximized(boolean z) {
        MutableState $this$setValue$iv = topMaximized;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getManualSummon() {
        State $this$getValue$iv = manualSummon;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setManualSummon(boolean z) {
        MutableState $this$setValue$iv = manualSummon;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final String getDockMenuPkg() {
        State $this$getValue$iv = dockMenuPkg;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setDockMenuPkg(String str) {
        MutableState $this$setValue$iv = dockMenuPkg;
        $this$setValue$iv.setValue(str);
    }

    public final String getDockFolderId() {
        State $this$getValue$iv = dockFolderId;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setDockFolderId(String str) {
        MutableState $this$setValue$iv = dockFolderId;
        $this$setValue$iv.setValue(str);
    }

    public final Integer getDockSetIndex() {
        State $this$getValue$iv = dockSetIndex;
        return (Integer) $this$getValue$iv.getValue();
    }

    public final void setDockSetIndex(Integer num) {
        MutableState $this$setValue$iv = dockSetIndex;
        $this$setValue$iv.setValue(num);
    }
}
