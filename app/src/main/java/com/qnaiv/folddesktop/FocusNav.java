package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusUi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014J\u0006\u0010*\u001a\u00020(R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R+\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R+\u0010#\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012¨\u0006+"}, d2 = {"Lcom/qnaiv/folddesktop/FocusNav;", "", "<init>", "()V", "<set-?>", "", "blockKind", "getBlockKind", "()Ljava/lang/String;", "setBlockKind", "(Ljava/lang/String;)V", "blockKind$delegate", "Landroidx/compose/runtime/MutableState;", "", "pomoOpen", "getPomoOpen", "()Z", "setPomoOpen", "(Z)V", "pomoOpen$delegate", "", "pomoStartRequest", "getPomoStartRequest", "()I", "setPomoStartRequest", "(I)V", "pomoStartRequest$delegate", "settingsRequested", "getSettingsRequested", "setSettingsRequested", "settingsRequested$delegate", "pomoFromBlock", "getPomoFromBlock", "setPomoFromBlock", "pomoFromBlock$delegate", "settingsFromBlock", "getSettingsFromBlock", "setSettingsFromBlock", "settingsFromBlock$delegate", "openPomo", "", "minutes", "openSettings", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FocusNav {
    public static final int $stable = 0;
    public static final FocusNav INSTANCE = new FocusNav();

    /* JADX INFO: renamed from: blockKind$delegate, reason: from kotlin metadata */
    private static final MutableState blockKind = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: pomoOpen$delegate, reason: from kotlin metadata */
    private static final MutableState pomoOpen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: pomoStartRequest$delegate, reason: from kotlin metadata */
    private static final MutableState pomoStartRequest = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: settingsRequested$delegate, reason: from kotlin metadata */
    private static final MutableState settingsRequested = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: pomoFromBlock$delegate, reason: from kotlin metadata */
    private static final MutableState pomoFromBlock = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: settingsFromBlock$delegate, reason: from kotlin metadata */
    private static final MutableState settingsFromBlock = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private FocusNav() {
    }

    public final String getBlockKind() {
        State $this$getValue$iv = blockKind;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setBlockKind(String str) {
        MutableState $this$setValue$iv = blockKind;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getPomoOpen() {
        State $this$getValue$iv = pomoOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setPomoOpen(boolean z) {
        MutableState $this$setValue$iv = pomoOpen;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final int getPomoStartRequest() {
        State $this$getValue$iv = pomoStartRequest;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setPomoStartRequest(int i) {
        MutableState $this$setValue$iv = pomoStartRequest;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final boolean getSettingsRequested() {
        State $this$getValue$iv = settingsRequested;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSettingsRequested(boolean z) {
        MutableState $this$setValue$iv = settingsRequested;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getPomoFromBlock() {
        State $this$getValue$iv = pomoFromBlock;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setPomoFromBlock(boolean z) {
        MutableState $this$setValue$iv = pomoFromBlock;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getSettingsFromBlock() {
        State $this$getValue$iv = settingsFromBlock;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSettingsFromBlock(boolean z) {
        MutableState $this$setValue$iv = settingsFromBlock;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final void openPomo(int minutes) {
        setPomoStartRequest(minutes);
        setPomoOpen(true);
    }

    public final void openSettings() {
        setSettingsRequested(true);
    }
}
