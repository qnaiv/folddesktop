package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.unit.IntRect;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010V\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR/\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R/\u0010#\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0012\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R/\u0010'\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0012\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010\u0018R\u001d\u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR/\u0010.\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u0012\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R/\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0012\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018R7\u00107\u001a\b\u0012\u0004\u0012\u00020,062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020,068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u0012\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u000e\"\u0004\bB\u0010\u0010R+\u0010C\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010\u0012\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR+\u0010G\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\u0012\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR+\u0010N\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010\u0012\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010\tR+\u0010R\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010\u0012\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\t¨\u0006W"}, d2 = {"Lcom/qnaiv/folddesktop/HomeUiState;", "", "<init>", "()V", "foldedPage", "", "getFoldedPage", "()I", "setFoldedPage", "(I)V", "<set-?>", "", "timelineSheetOpen", "getTimelineSheetOpen", "()Z", "setTimelineSheetOpen", "(Z)V", "timelineSheetOpen$delegate", "Landroidx/compose/runtime/MutableState;", "appsGridBounds", "Landroidx/compose/ui/unit/IntRect;", "getAppsGridBounds", "()Landroidx/compose/ui/unit/IntRect;", "setAppsGridBounds", "(Landroidx/compose/ui/unit/IntRect;)V", "vertScrollZones", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "getVertScrollZones", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "horizScrollZones", "getHorizScrollZones", "areaAppsBounds", "getAreaAppsBounds", "setAreaAppsBounds", "areaAppsBounds$delegate", "areaWeekNewsBounds", "getAreaWeekNewsBounds", "setAreaWeekNewsBounds", "areaWeekNewsBounds$delegate", "areaFocusBounds", "getAreaFocusBounds", "setAreaFocusBounds", "areaFocusBounds$delegate", "blockBounds", "", "getBlockBounds", "pairLeftBounds", "getPairLeftBounds", "setPairLeftBounds", "pairLeftBounds$delegate", "pairRightBounds", "getPairRightBounds", "setPairRightBounds", "pairRightBounds$delegate", "", "visibleTokens", "getVisibleTokens", "()Ljava/util/Set;", "setVisibleTokens", "(Ljava/util/Set;)V", "visibleTokens$delegate", "homeColumnHeightPx", "getHomeColumnHeightPx", "setHomeColumnHeightPx", "epaperDragActive", "getEpaperDragActive", "setEpaperDragActive", "epaperPageTurnSeq", "getEpaperPageTurnSeq", "setEpaperPageTurnSeq", "epaperPageTurnSeq$delegate", "epaperPageTurnDir", "getEpaperPageTurnDir", "setEpaperPageTurnDir", "epaperPageTurnDir$delegate", "requestEpaperPageTurn", "", "dir", "editPageTurnSeq", "getEditPageTurnSeq", "setEditPageTurnSeq", "editPageTurnSeq$delegate", "editPageTurnDir", "getEditPageTurnDir", "setEditPageTurnDir", "editPageTurnDir$delegate", "requestEditPageTurn", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeUiState {
    private static volatile IntRect appsGridBounds;
    private static volatile boolean epaperDragActive;
    private static volatile int homeColumnHeightPx;
    public static final HomeUiState INSTANCE = new HomeUiState();
    private static volatile int foldedPage = 1;

    /* JADX INFO: renamed from: timelineSheetOpen$delegate, reason: from kotlin metadata */
    private static final MutableState timelineSheetOpen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private static final SnapshotStateMap<Object, IntRect> vertScrollZones = SnapshotStateKt.mutableStateMapOf();
    private static final SnapshotStateMap<Object, IntRect> horizScrollZones = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: renamed from: areaAppsBounds$delegate, reason: from kotlin metadata */
    private static final MutableState areaAppsBounds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: areaWeekNewsBounds$delegate, reason: from kotlin metadata */
    private static final MutableState areaWeekNewsBounds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: areaFocusBounds$delegate, reason: from kotlin metadata */
    private static final MutableState areaFocusBounds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private static final SnapshotStateMap<String, IntRect> blockBounds = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: renamed from: pairLeftBounds$delegate, reason: from kotlin metadata */
    private static final MutableState pairLeftBounds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: pairRightBounds$delegate, reason: from kotlin metadata */
    private static final MutableState pairRightBounds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: visibleTokens$delegate, reason: from kotlin metadata */
    private static final MutableState visibleTokens = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);

    /* JADX INFO: renamed from: epaperPageTurnSeq$delegate, reason: from kotlin metadata */
    private static final MutableState epaperPageTurnSeq = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: epaperPageTurnDir$delegate, reason: from kotlin metadata */
    private static final MutableState epaperPageTurnDir = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: editPageTurnSeq$delegate, reason: from kotlin metadata */
    private static final MutableState editPageTurnSeq = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: editPageTurnDir$delegate, reason: from kotlin metadata */
    private static final MutableState editPageTurnDir = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
    public static final int $stable = 8;

    private HomeUiState() {
    }

    public final int getFoldedPage() {
        return foldedPage;
    }

    public final void setFoldedPage(int i) {
        foldedPage = i;
    }

    public final boolean getTimelineSheetOpen() {
        State $this$getValue$iv = timelineSheetOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setTimelineSheetOpen(boolean z) {
        MutableState $this$setValue$iv = timelineSheetOpen;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final IntRect getAppsGridBounds() {
        return appsGridBounds;
    }

    public final void setAppsGridBounds(IntRect intRect) {
        appsGridBounds = intRect;
    }

    public final SnapshotStateMap<Object, IntRect> getVertScrollZones() {
        return vertScrollZones;
    }

    public final SnapshotStateMap<Object, IntRect> getHorizScrollZones() {
        return horizScrollZones;
    }

    public final IntRect getAreaAppsBounds() {
        State $this$getValue$iv = areaAppsBounds;
        return (IntRect) $this$getValue$iv.getValue();
    }

    public final void setAreaAppsBounds(IntRect intRect) {
        MutableState $this$setValue$iv = areaAppsBounds;
        $this$setValue$iv.setValue(intRect);
    }

    public final IntRect getAreaWeekNewsBounds() {
        State $this$getValue$iv = areaWeekNewsBounds;
        return (IntRect) $this$getValue$iv.getValue();
    }

    public final void setAreaWeekNewsBounds(IntRect intRect) {
        MutableState $this$setValue$iv = areaWeekNewsBounds;
        $this$setValue$iv.setValue(intRect);
    }

    public final IntRect getAreaFocusBounds() {
        State $this$getValue$iv = areaFocusBounds;
        return (IntRect) $this$getValue$iv.getValue();
    }

    public final void setAreaFocusBounds(IntRect intRect) {
        MutableState $this$setValue$iv = areaFocusBounds;
        $this$setValue$iv.setValue(intRect);
    }

    public final SnapshotStateMap<String, IntRect> getBlockBounds() {
        return blockBounds;
    }

    public final IntRect getPairLeftBounds() {
        State $this$getValue$iv = pairLeftBounds;
        return (IntRect) $this$getValue$iv.getValue();
    }

    public final void setPairLeftBounds(IntRect intRect) {
        MutableState $this$setValue$iv = pairLeftBounds;
        $this$setValue$iv.setValue(intRect);
    }

    public final IntRect getPairRightBounds() {
        State $this$getValue$iv = pairRightBounds;
        return (IntRect) $this$getValue$iv.getValue();
    }

    public final void setPairRightBounds(IntRect intRect) {
        MutableState $this$setValue$iv = pairRightBounds;
        $this$setValue$iv.setValue(intRect);
    }

    public final Set<String> getVisibleTokens() {
        State $this$getValue$iv = visibleTokens;
        return (Set) $this$getValue$iv.getValue();
    }

    public final void setVisibleTokens(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        MutableState $this$setValue$iv = visibleTokens;
        $this$setValue$iv.setValue(set);
    }

    public final int getHomeColumnHeightPx() {
        return homeColumnHeightPx;
    }

    public final void setHomeColumnHeightPx(int i) {
        homeColumnHeightPx = i;
    }

    public final boolean getEpaperDragActive() {
        return epaperDragActive;
    }

    public final void setEpaperDragActive(boolean z) {
        epaperDragActive = z;
    }

    public final int getEpaperPageTurnSeq() {
        State $this$getValue$iv = epaperPageTurnSeq;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setEpaperPageTurnSeq(int i) {
        MutableState $this$setValue$iv = epaperPageTurnSeq;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final int getEpaperPageTurnDir() {
        State $this$getValue$iv = epaperPageTurnDir;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setEpaperPageTurnDir(int i) {
        MutableState $this$setValue$iv = epaperPageTurnDir;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final void requestEpaperPageTurn(int dir) {
        setEpaperPageTurnDir(dir);
        setEpaperPageTurnSeq(getEpaperPageTurnSeq() + 1);
    }

    public final int getEditPageTurnSeq() {
        State $this$getValue$iv = editPageTurnSeq;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setEditPageTurnSeq(int i) {
        MutableState $this$setValue$iv = editPageTurnSeq;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final int getEditPageTurnDir() {
        State $this$getValue$iv = editPageTurnDir;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setEditPageTurnDir(int i) {
        MutableState $this$setValue$iv = editPageTurnDir;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final void requestEditPageTurn(int dir) {
        setEditPageTurnDir(dir);
        setEditPageTurnSeq(getEditPageTurnSeq() + 1);
    }
}
