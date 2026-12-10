package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/HomeEditState;", "", "<init>", "()V", "<set-?>", "", "menuOpen", "getMenuOpen", "()Z", "setMenuOpen", "(Z)V", "menuOpen$delegate", "Landroidx/compose/runtime/MutableState;", "editing", "getEditing", "setEditing", "editing$delegate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeEditState {
    public static final int $stable = 0;
    public static final HomeEditState INSTANCE = new HomeEditState();

    /* JADX INFO: renamed from: menuOpen$delegate, reason: from kotlin metadata */
    private static final MutableState menuOpen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: editing$delegate, reason: from kotlin metadata */
    private static final MutableState editing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private HomeEditState() {
    }

    public final boolean getMenuOpen() {
        State $this$getValue$iv = menuOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setMenuOpen(boolean z) {
        MutableState $this$setValue$iv = menuOpen;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getEditing() {
        State $this$getValue$iv = editing;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setEditing(boolean z) {
        MutableState $this$setValue$iv = editing;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }
}
