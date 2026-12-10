package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b¬\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR+\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR+\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\f\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR+\u0010!\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\f\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR+\u0010%\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\f\u001a\u0004\b&\u0010\b\"\u0004\b'\u0010\nR+\u0010)\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\f\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\nR+\u0010-\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\f\u001a\u0004\b.\u0010\b\"\u0004\b/\u0010\nR+\u00101\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\f\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\nR+\u00105\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\f\u001a\u0004\b6\u0010\b\"\u0004\b7\u0010\nR+\u00109\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\f\u001a\u0004\b:\u0010\b\"\u0004\b;\u0010\nR+\u0010=\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\f\u001a\u0004\b>\u0010\b\"\u0004\b?\u0010\nR+\u0010A\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010\f\u001a\u0004\bB\u0010\b\"\u0004\bC\u0010\nR+\u0010E\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010\f\u001a\u0004\bF\u0010\b\"\u0004\bG\u0010\nR+\u0010I\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010\f\u001a\u0004\bJ\u0010\b\"\u0004\bK\u0010\nR+\u0010M\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010\f\u001a\u0004\bN\u0010\b\"\u0004\bO\u0010\nR+\u0010Q\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010\f\u001a\u0004\bR\u0010\b\"\u0004\bS\u0010\nR+\u0010U\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010\f\u001a\u0004\bV\u0010\b\"\u0004\bW\u0010\nR+\u0010Y\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u0010\f\u001a\u0004\bZ\u0010\b\"\u0004\b[\u0010\nR+\u0010]\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010\f\u001a\u0004\b^\u0010\b\"\u0004\b_\u0010\nR+\u0010a\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010\f\u001a\u0004\bb\u0010\b\"\u0004\bc\u0010\nR+\u0010e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010\f\u001a\u0004\bf\u0010\b\"\u0004\bg\u0010\nR+\u0010i\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bl\u0010\f\u001a\u0004\bj\u0010\b\"\u0004\bk\u0010\nR+\u0010m\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010\f\u001a\u0004\bn\u0010\b\"\u0004\bo\u0010\nR+\u0010q\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010\f\u001a\u0004\br\u0010\b\"\u0004\bs\u0010\nR+\u0010u\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010\f\u001a\u0004\bv\u0010\b\"\u0004\bw\u0010\nR+\u0010y\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010\f\u001a\u0004\bz\u0010\b\"\u0004\b{\u0010\nR,\u0010}\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010\f\u001a\u0004\b~\u0010\b\"\u0004\b\u007f\u0010\nR/\u0010\u0081\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\f\u001a\u0005\b\u0082\u0001\u0010\b\"\u0005\b\u0083\u0001\u0010\nR/\u0010\u0085\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010\f\u001a\u0005\b\u0086\u0001\u0010\b\"\u0005\b\u0087\u0001\u0010\nR/\u0010\u0089\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010\f\u001a\u0005\b\u008a\u0001\u0010\b\"\u0005\b\u008b\u0001\u0010\nR/\u0010\u008d\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010\f\u001a\u0005\b\u008e\u0001\u0010\b\"\u0005\b\u008f\u0001\u0010\nR/\u0010\u0091\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010\f\u001a\u0005\b\u0092\u0001\u0010\b\"\u0005\b\u0093\u0001\u0010\nR/\u0010\u0095\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010\f\u001a\u0005\b\u0096\u0001\u0010\b\"\u0005\b\u0097\u0001\u0010\nR/\u0010\u0099\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010\f\u001a\u0005\b\u009a\u0001\u0010\b\"\u0005\b\u009b\u0001\u0010\nR/\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b \u0001\u0010\f\u001a\u0005\b\u009e\u0001\u0010\b\"\u0005\b\u009f\u0001\u0010\nR/\u0010¡\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¤\u0001\u0010\f\u001a\u0005\b¢\u0001\u0010\b\"\u0005\b£\u0001\u0010\nR/\u0010¥\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¨\u0001\u0010\f\u001a\u0005\b¦\u0001\u0010\b\"\u0005\b§\u0001\u0010\nR/\u0010©\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¬\u0001\u0010\f\u001a\u0005\bª\u0001\u0010\b\"\u0005\b«\u0001\u0010\nR/\u0010\u00ad\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b°\u0001\u0010\f\u001a\u0005\b®\u0001\u0010\b\"\u0005\b¯\u0001\u0010\n¨\u0006±\u0001"}, d2 = {"Lcom/qnaiv/folddesktop/Ledger;", "", "<init>", "()V", "<set-?>", "Landroidx/compose/ui/graphics/Color;", "Paper", "getPaper-0d7_KjU", "()J", "setPaper-8_81llA", "(J)V", "Paper$delegate", "Landroidx/compose/runtime/MutableState;", "Ink", "getInk-0d7_KjU", "setInk-8_81llA", "Ink$delegate", "Sub", "getSub-0d7_KjU", "setSub-8_81llA", "Sub$delegate", "Muted", "getMuted-0d7_KjU", "setMuted-8_81llA", "Muted$delegate", "Hair", "getHair-0d7_KjU", "setHair-8_81llA", "Hair$delegate", "Accent", "getAccent-0d7_KjU", "setAccent-8_81llA", "Accent$delegate", "Past", "getPast-0d7_KjU", "setPast-8_81llA", "Past$delegate", "Tick", "getTick-0d7_KjU", "setTick-8_81llA", "Tick$delegate", "BarFill", "getBarFill-0d7_KjU", "setBarFill-8_81llA", "BarFill$delegate", "BarTrack", "getBarTrack-0d7_KjU", "setBarTrack-8_81llA", "BarTrack$delegate", "Rail", "getRail-0d7_KjU", "setRail-8_81llA", "Rail$delegate", "SubBar", "getSubBar-0d7_KjU", "setSubBar-8_81llA", "SubBar$delegate", "ChipNotifBg", "getChipNotifBg-0d7_KjU", "setChipNotifBg-8_81llA", "ChipNotifBg$delegate", "ChipNotifLine", "getChipNotifLine-0d7_KjU", "setChipNotifLine-8_81llA", "ChipNotifLine$delegate", "ChipPhotoBg", "getChipPhotoBg-0d7_KjU", "setChipPhotoBg-8_81llA", "ChipPhotoBg$delegate", "ChipPhotoLine", "getChipPhotoLine-0d7_KjU", "setChipPhotoLine-8_81llA", "ChipPhotoLine$delegate", "ChipEventBg", "getChipEventBg-0d7_KjU", "setChipEventBg-8_81llA", "ChipEventBg$delegate", "ChipEventLine", "getChipEventLine-0d7_KjU", "setChipEventLine-8_81llA", "ChipEventLine$delegate", "ChipUseBg", "getChipUseBg-0d7_KjU", "setChipUseBg-8_81llA", "ChipUseBg$delegate", "ChipUseLine", "getChipUseLine-0d7_KjU", "setChipUseLine-8_81llA", "ChipUseLine$delegate", "ChipMoveBg", "getChipMoveBg-0d7_KjU", "setChipMoveBg-8_81llA", "ChipMoveBg$delegate", "ChipMoveLine", "getChipMoveLine-0d7_KjU", "setChipMoveLine-8_81llA", "ChipMoveLine$delegate", "ChipNightBg", "getChipNightBg-0d7_KjU", "setChipNightBg-8_81llA", "ChipNightBg$delegate", "ChipNightLine", "getChipNightLine-0d7_KjU", "setChipNightLine-8_81llA", "ChipNightLine$delegate", "SetChipDisplayBg", "getSetChipDisplayBg-0d7_KjU", "setSetChipDisplayBg-8_81llA", "SetChipDisplayBg$delegate", "SetChipFocusBg", "getSetChipFocusBg-0d7_KjU", "setSetChipFocusBg-8_81llA", "SetChipFocusBg$delegate", "SetChipPermBg", "getSetChipPermBg-0d7_KjU", "setSetChipPermBg-8_81llA", "SetChipPermBg$delegate", "SetChipUpdateBg", "getSetChipUpdateBg-0d7_KjU", "setSetChipUpdateBg-8_81llA", "SetChipUpdateBg$delegate", "AreaSurface", "getAreaSurface-0d7_KjU", "setAreaSurface-8_81llA", "AreaSurface$delegate", "HairOnSurface", "getHairOnSurface-0d7_KjU", "setHairOnSurface-8_81llA", "HairOnSurface$delegate", "SandDeep", "getSandDeep-0d7_KjU", "setSandDeep-8_81llA", "SandDeep$delegate", "FolderFrame", "getFolderFrame-0d7_KjU", "setFolderFrame-8_81llA", "FolderFrame$delegate", "IconFrame", "getIconFrame-0d7_KjU", "setIconFrame-8_81llA", "IconFrame$delegate", "TimeText", "getTimeText-0d7_KjU", "setTimeText-8_81llA", "TimeText$delegate", "BodyText", "getBodyText-0d7_KjU", "setBodyText-8_81llA", "BodyText$delegate", "Dark", "getDark-0d7_KjU", "setDark-8_81llA", "Dark$delegate", "PanelTint", "getPanelTint-0d7_KjU", "setPanelTint-8_81llA", "PanelTint$delegate", "NightSpanBg", "getNightSpanBg-0d7_KjU", "setNightSpanBg-8_81llA", "NightSpanBg$delegate", "ZoneSurface", "getZoneSurface-0d7_KjU", "setZoneSurface-8_81llA", "ZoneSurface$delegate", "PanelSurface", "getPanelSurface-0d7_KjU", "setPanelSurface-8_81llA", "PanelSurface$delegate", "CardBg", "getCardBg-0d7_KjU", "setCardBg-8_81llA", "CardBg$delegate", "FocusBand", "getFocusBand-0d7_KjU", "setFocusBand-8_81llA", "FocusBand$delegate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Ledger {
    public static final int $stable = 0;
    public static final Ledger INSTANCE = new Ledger();

    /* JADX INFO: renamed from: Paper$delegate, reason: from kotlin metadata */
    private static final MutableState Paper = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294703862L)), null, 2, null);

    /* JADX INFO: renamed from: Ink$delegate, reason: from kotlin metadata */
    private static final MutableState Ink = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4280098079L)), null, 2, null);

    /* JADX INFO: renamed from: Sub$delegate, reason: from kotlin metadata */
    private static final MutableState Sub = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4283782492L)), null, 2, null);

    /* JADX INFO: renamed from: Muted$delegate, reason: from kotlin metadata */
    private static final MutableState Muted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4288322208L)), null, 2, null);

    /* JADX INFO: renamed from: Hair$delegate, reason: from kotlin metadata */
    private static final MutableState Hair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292664544L)), null, 2, null);

    /* JADX INFO: renamed from: Accent$delegate, reason: from kotlin metadata */
    private static final MutableState Accent = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4290922527L)), null, 2, null);

    /* JADX INFO: renamed from: Past$delegate, reason: from kotlin metadata */
    private static final MutableState Past = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4287269522L)), null, 2, null);

    /* JADX INFO: renamed from: Tick$delegate, reason: from kotlin metadata */
    private static final MutableState Tick = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4291857000L)), null, 2, null);

    /* JADX INFO: renamed from: BarFill$delegate, reason: from kotlin metadata */
    private static final MutableState BarFill = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4288319871L)), null, 2, null);

    /* JADX INFO: renamed from: BarTrack$delegate, reason: from kotlin metadata */
    private static final MutableState BarTrack = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293518031L)), null, 2, null);

    /* JADX INFO: renamed from: Rail$delegate, reason: from kotlin metadata */
    private static final MutableState Rail = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293122750L)), null, 2, null);

    /* JADX INFO: renamed from: SubBar$delegate, reason: from kotlin metadata */
    private static final MutableState SubBar = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292649347L)), null, 2, null);

    /* JADX INFO: renamed from: ChipNotifBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipNotifBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294237904L)), null, 2, null);

    /* JADX INFO: renamed from: ChipNotifLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipNotifLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4288690713L)), null, 2, null);

    /* JADX INFO: renamed from: ChipPhotoBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipPhotoBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293322960L)), null, 2, null);

    /* JADX INFO: renamed from: ChipPhotoLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipPhotoLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4285494336L)), null, 2, null);

    /* JADX INFO: renamed from: ChipEventBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipEventBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292863468L)), null, 2, null);

    /* JADX INFO: renamed from: ChipEventLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipEventLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4283721854L)), null, 2, null);

    /* JADX INFO: renamed from: ChipUseBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipUseBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293518550L)), null, 2, null);

    /* JADX INFO: renamed from: ChipUseLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipUseLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4284110412L)), null, 2, null);

    /* JADX INFO: renamed from: ChipMoveBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipMoveBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293912270L)), null, 2, null);

    /* JADX INFO: renamed from: ChipMoveLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipMoveLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4287263818L)), null, 2, null);

    /* JADX INFO: renamed from: ChipNightBg$delegate, reason: from kotlin metadata */
    private static final MutableState ChipNightBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292863468L)), null, 2, null);

    /* JADX INFO: renamed from: ChipNightLine$delegate, reason: from kotlin metadata */
    private static final MutableState ChipNightLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4283721854L)), null, 2, null);

    /* JADX INFO: renamed from: SetChipDisplayBg$delegate, reason: from kotlin metadata */
    private static final MutableState SetChipDisplayBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293912536L)), null, 2, null);

    /* JADX INFO: renamed from: SetChipFocusBg$delegate, reason: from kotlin metadata */
    private static final MutableState SetChipFocusBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294173395L)), null, 2, null);

    /* JADX INFO: renamed from: SetChipPermBg$delegate, reason: from kotlin metadata */
    private static final MutableState SetChipPermBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292995311L)), null, 2, null);

    /* JADX INFO: renamed from: SetChipUpdateBg$delegate, reason: from kotlin metadata */
    private static final MutableState SetChipUpdateBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293454813L)), null, 2, null);

    /* JADX INFO: renamed from: AreaSurface$delegate, reason: from kotlin metadata */
    private static final MutableState AreaSurface = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294243052L)), null, 2, null);

    /* JADX INFO: renamed from: HairOnSurface$delegate, reason: from kotlin metadata */
    private static final MutableState HairOnSurface = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4292664020L)), null, 2, null);

    /* JADX INFO: renamed from: SandDeep$delegate, reason: from kotlin metadata */
    private static final MutableState SandDeep = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293583826L)), null, 2, null);

    /* JADX INFO: renamed from: FolderFrame$delegate, reason: from kotlin metadata */
    private static final MutableState FolderFrame = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4290359968L)), null, 2, null);

    /* JADX INFO: renamed from: IconFrame$delegate, reason: from kotlin metadata */
    private static final MutableState IconFrame = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4291412656L)), null, 2, null);

    /* JADX INFO: renamed from: TimeText$delegate, reason: from kotlin metadata */
    private static final MutableState TimeText = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4285426273L)), null, 2, null);

    /* JADX INFO: renamed from: BodyText$delegate, reason: from kotlin metadata */
    private static final MutableState BodyText = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4286346859L)), null, 2, null);

    /* JADX INFO: renamed from: Dark$delegate, reason: from kotlin metadata */
    private static final MutableState Dark = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4288690713L)), null, 2, null);

    /* JADX INFO: renamed from: PanelTint$delegate, reason: from kotlin metadata */
    private static final MutableState PanelTint = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294242016L)), null, 2, null);

    /* JADX INFO: renamed from: NightSpanBg$delegate, reason: from kotlin metadata */
    private static final MutableState NightSpanBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294373089L)), null, 2, null);

    /* JADX INFO: renamed from: ZoneSurface$delegate, reason: from kotlin metadata */
    private static final MutableState ZoneSurface = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294111462L)), null, 2, null);

    /* JADX INFO: renamed from: PanelSurface$delegate, reason: from kotlin metadata */
    private static final MutableState PanelSurface = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4293716446L)), null, 2, null);

    /* JADX INFO: renamed from: CardBg$delegate, reason: from kotlin metadata */
    private static final MutableState CardBg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4294967295L)), null, 2, null);

    /* JADX INFO: renamed from: FocusBand$delegate, reason: from kotlin metadata */
    private static final MutableState FocusBand = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3830boximpl(ColorKt.Color(4284385870L)), null, 2, null);

    private Ledger() {
    }

    /* JADX INFO: renamed from: getPaper-0d7_KjU, reason: not valid java name */
    public final long m7128getPaper0d7_KjU() {
        State $this$getValue$iv = Paper;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setPaper-8_81llA, reason: not valid java name */
    public final void m7170setPaper8_81llA(long j) {
        MutableState $this$setValue$iv = Paper;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m7123getInk0d7_KjU() {
        State $this$getValue$iv = Ink;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setInk-8_81llA, reason: not valid java name */
    public final void m7165setInk8_81llA(long j) {
        MutableState $this$setValue$iv = Ink;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSub-0d7_KjU, reason: not valid java name */
    public final long m7136getSub0d7_KjU() {
        State $this$getValue$iv = Sub;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSub-8_81llA, reason: not valid java name */
    public final void m7178setSub8_81llA(long j) {
        MutableState $this$setValue$iv = Sub;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getMuted-0d7_KjU, reason: not valid java name */
    public final long m7124getMuted0d7_KjU() {
        State $this$getValue$iv = Muted;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setMuted-8_81llA, reason: not valid java name */
    public final void m7166setMuted8_81llA(long j) {
        MutableState $this$setValue$iv = Muted;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getHair-0d7_KjU, reason: not valid java name */
    public final long m7120getHair0d7_KjU() {
        State $this$getValue$iv = Hair;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setHair-8_81llA, reason: not valid java name */
    public final void m7162setHair8_81llA(long j) {
        MutableState $this$setValue$iv = Hair;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m7099getAccent0d7_KjU() {
        State $this$getValue$iv = Accent;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setAccent-8_81llA, reason: not valid java name */
    public final void m7141setAccent8_81llA(long j) {
        MutableState $this$setValue$iv = Accent;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getPast-0d7_KjU, reason: not valid java name */
    public final long m7129getPast0d7_KjU() {
        State $this$getValue$iv = Past;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setPast-8_81llA, reason: not valid java name */
    public final void m7171setPast8_81llA(long j) {
        MutableState $this$setValue$iv = Past;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getTick-0d7_KjU, reason: not valid java name */
    public final long m7138getTick0d7_KjU() {
        State $this$getValue$iv = Tick;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setTick-8_81llA, reason: not valid java name */
    public final void m7180setTick8_81llA(long j) {
        MutableState $this$setValue$iv = Tick;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getBarFill-0d7_KjU, reason: not valid java name */
    public final long m7101getBarFill0d7_KjU() {
        State $this$getValue$iv = BarFill;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setBarFill-8_81llA, reason: not valid java name */
    public final void m7143setBarFill8_81llA(long j) {
        MutableState $this$setValue$iv = BarFill;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getBarTrack-0d7_KjU, reason: not valid java name */
    public final long m7102getBarTrack0d7_KjU() {
        State $this$getValue$iv = BarTrack;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setBarTrack-8_81llA, reason: not valid java name */
    public final void m7144setBarTrack8_81llA(long j) {
        MutableState $this$setValue$iv = BarTrack;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getRail-0d7_KjU, reason: not valid java name */
    public final long m7130getRail0d7_KjU() {
        State $this$getValue$iv = Rail;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setRail-8_81llA, reason: not valid java name */
    public final void m7172setRail8_81llA(long j) {
        MutableState $this$setValue$iv = Rail;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSubBar-0d7_KjU, reason: not valid java name */
    public final long m7137getSubBar0d7_KjU() {
        State $this$getValue$iv = SubBar;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSubBar-8_81llA, reason: not valid java name */
    public final void m7179setSubBar8_81llA(long j) {
        MutableState $this$setValue$iv = SubBar;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipNotifBg-0d7_KjU, reason: not valid java name */
    public final long m7111getChipNotifBg0d7_KjU() {
        State $this$getValue$iv = ChipNotifBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipNotifBg-8_81llA, reason: not valid java name */
    public final void m7153setChipNotifBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipNotifBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipNotifLine-0d7_KjU, reason: not valid java name */
    public final long m7112getChipNotifLine0d7_KjU() {
        State $this$getValue$iv = ChipNotifLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipNotifLine-8_81llA, reason: not valid java name */
    public final void m7154setChipNotifLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipNotifLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipPhotoBg-0d7_KjU, reason: not valid java name */
    public final long m7113getChipPhotoBg0d7_KjU() {
        State $this$getValue$iv = ChipPhotoBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipPhotoBg-8_81llA, reason: not valid java name */
    public final void m7155setChipPhotoBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipPhotoBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipPhotoLine-0d7_KjU, reason: not valid java name */
    public final long m7114getChipPhotoLine0d7_KjU() {
        State $this$getValue$iv = ChipPhotoLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipPhotoLine-8_81llA, reason: not valid java name */
    public final void m7156setChipPhotoLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipPhotoLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipEventBg-0d7_KjU, reason: not valid java name */
    public final long m7105getChipEventBg0d7_KjU() {
        State $this$getValue$iv = ChipEventBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipEventBg-8_81llA, reason: not valid java name */
    public final void m7147setChipEventBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipEventBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipEventLine-0d7_KjU, reason: not valid java name */
    public final long m7106getChipEventLine0d7_KjU() {
        State $this$getValue$iv = ChipEventLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipEventLine-8_81llA, reason: not valid java name */
    public final void m7148setChipEventLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipEventLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipUseBg-0d7_KjU, reason: not valid java name */
    public final long m7115getChipUseBg0d7_KjU() {
        State $this$getValue$iv = ChipUseBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipUseBg-8_81llA, reason: not valid java name */
    public final void m7157setChipUseBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipUseBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipUseLine-0d7_KjU, reason: not valid java name */
    public final long m7116getChipUseLine0d7_KjU() {
        State $this$getValue$iv = ChipUseLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipUseLine-8_81llA, reason: not valid java name */
    public final void m7158setChipUseLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipUseLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipMoveBg-0d7_KjU, reason: not valid java name */
    public final long m7107getChipMoveBg0d7_KjU() {
        State $this$getValue$iv = ChipMoveBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipMoveBg-8_81llA, reason: not valid java name */
    public final void m7149setChipMoveBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipMoveBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipMoveLine-0d7_KjU, reason: not valid java name */
    public final long m7108getChipMoveLine0d7_KjU() {
        State $this$getValue$iv = ChipMoveLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipMoveLine-8_81llA, reason: not valid java name */
    public final void m7150setChipMoveLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipMoveLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipNightBg-0d7_KjU, reason: not valid java name */
    public final long m7109getChipNightBg0d7_KjU() {
        State $this$getValue$iv = ChipNightBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipNightBg-8_81llA, reason: not valid java name */
    public final void m7151setChipNightBg8_81llA(long j) {
        MutableState $this$setValue$iv = ChipNightBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getChipNightLine-0d7_KjU, reason: not valid java name */
    public final long m7110getChipNightLine0d7_KjU() {
        State $this$getValue$iv = ChipNightLine;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setChipNightLine-8_81llA, reason: not valid java name */
    public final void m7152setChipNightLine8_81llA(long j) {
        MutableState $this$setValue$iv = ChipNightLine;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSetChipDisplayBg-0d7_KjU, reason: not valid java name */
    public final long m7132getSetChipDisplayBg0d7_KjU() {
        State $this$getValue$iv = SetChipDisplayBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSetChipDisplayBg-8_81llA, reason: not valid java name */
    public final void m7174setSetChipDisplayBg8_81llA(long j) {
        MutableState $this$setValue$iv = SetChipDisplayBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSetChipFocusBg-0d7_KjU, reason: not valid java name */
    public final long m7133getSetChipFocusBg0d7_KjU() {
        State $this$getValue$iv = SetChipFocusBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSetChipFocusBg-8_81llA, reason: not valid java name */
    public final void m7175setSetChipFocusBg8_81llA(long j) {
        MutableState $this$setValue$iv = SetChipFocusBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSetChipPermBg-0d7_KjU, reason: not valid java name */
    public final long m7134getSetChipPermBg0d7_KjU() {
        State $this$getValue$iv = SetChipPermBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSetChipPermBg-8_81llA, reason: not valid java name */
    public final void m7176setSetChipPermBg8_81llA(long j) {
        MutableState $this$setValue$iv = SetChipPermBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSetChipUpdateBg-0d7_KjU, reason: not valid java name */
    public final long m7135getSetChipUpdateBg0d7_KjU() {
        State $this$getValue$iv = SetChipUpdateBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSetChipUpdateBg-8_81llA, reason: not valid java name */
    public final void m7177setSetChipUpdateBg8_81llA(long j) {
        MutableState $this$setValue$iv = SetChipUpdateBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getAreaSurface-0d7_KjU, reason: not valid java name */
    public final long m7100getAreaSurface0d7_KjU() {
        State $this$getValue$iv = AreaSurface;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setAreaSurface-8_81llA, reason: not valid java name */
    public final void m7142setAreaSurface8_81llA(long j) {
        MutableState $this$setValue$iv = AreaSurface;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getHairOnSurface-0d7_KjU, reason: not valid java name */
    public final long m7121getHairOnSurface0d7_KjU() {
        State $this$getValue$iv = HairOnSurface;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setHairOnSurface-8_81llA, reason: not valid java name */
    public final void m7163setHairOnSurface8_81llA(long j) {
        MutableState $this$setValue$iv = HairOnSurface;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getSandDeep-0d7_KjU, reason: not valid java name */
    public final long m7131getSandDeep0d7_KjU() {
        State $this$getValue$iv = SandDeep;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setSandDeep-8_81llA, reason: not valid java name */
    public final void m7173setSandDeep8_81llA(long j) {
        MutableState $this$setValue$iv = SandDeep;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getFolderFrame-0d7_KjU, reason: not valid java name */
    public final long m7119getFolderFrame0d7_KjU() {
        State $this$getValue$iv = FolderFrame;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setFolderFrame-8_81llA, reason: not valid java name */
    public final void m7161setFolderFrame8_81llA(long j) {
        MutableState $this$setValue$iv = FolderFrame;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getIconFrame-0d7_KjU, reason: not valid java name */
    public final long m7122getIconFrame0d7_KjU() {
        State $this$getValue$iv = IconFrame;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setIconFrame-8_81llA, reason: not valid java name */
    public final void m7164setIconFrame8_81llA(long j) {
        MutableState $this$setValue$iv = IconFrame;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getTimeText-0d7_KjU, reason: not valid java name */
    public final long m7139getTimeText0d7_KjU() {
        State $this$getValue$iv = TimeText;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setTimeText-8_81llA, reason: not valid java name */
    public final void m7181setTimeText8_81llA(long j) {
        MutableState $this$setValue$iv = TimeText;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getBodyText-0d7_KjU, reason: not valid java name */
    public final long m7103getBodyText0d7_KjU() {
        State $this$getValue$iv = BodyText;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setBodyText-8_81llA, reason: not valid java name */
    public final void m7145setBodyText8_81llA(long j) {
        MutableState $this$setValue$iv = BodyText;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getDark-0d7_KjU, reason: not valid java name */
    public final long m7117getDark0d7_KjU() {
        State $this$getValue$iv = Dark;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setDark-8_81llA, reason: not valid java name */
    public final void m7159setDark8_81llA(long j) {
        MutableState $this$setValue$iv = Dark;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getPanelTint-0d7_KjU, reason: not valid java name */
    public final long m7127getPanelTint0d7_KjU() {
        State $this$getValue$iv = PanelTint;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setPanelTint-8_81llA, reason: not valid java name */
    public final void m7169setPanelTint8_81llA(long j) {
        MutableState $this$setValue$iv = PanelTint;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getNightSpanBg-0d7_KjU, reason: not valid java name */
    public final long m7125getNightSpanBg0d7_KjU() {
        State $this$getValue$iv = NightSpanBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setNightSpanBg-8_81llA, reason: not valid java name */
    public final void m7167setNightSpanBg8_81llA(long j) {
        MutableState $this$setValue$iv = NightSpanBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getZoneSurface-0d7_KjU, reason: not valid java name */
    public final long m7140getZoneSurface0d7_KjU() {
        State $this$getValue$iv = ZoneSurface;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setZoneSurface-8_81llA, reason: not valid java name */
    public final void m7182setZoneSurface8_81llA(long j) {
        MutableState $this$setValue$iv = ZoneSurface;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getPanelSurface-0d7_KjU, reason: not valid java name */
    public final long m7126getPanelSurface0d7_KjU() {
        State $this$getValue$iv = PanelSurface;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setPanelSurface-8_81llA, reason: not valid java name */
    public final void m7168setPanelSurface8_81llA(long j) {
        MutableState $this$setValue$iv = PanelSurface;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getCardBg-0d7_KjU, reason: not valid java name */
    public final long m7104getCardBg0d7_KjU() {
        State $this$getValue$iv = CardBg;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setCardBg-8_81llA, reason: not valid java name */
    public final void m7146setCardBg8_81llA(long j) {
        MutableState $this$setValue$iv = CardBg;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }

    /* JADX INFO: renamed from: getFocusBand-0d7_KjU, reason: not valid java name */
    public final long m7118getFocusBand0d7_KjU() {
        State $this$getValue$iv = FocusBand;
        return ((Color) $this$getValue$iv.getValue()).m3850unboximpl();
    }

    /* JADX INFO: renamed from: setFocusBand-8_81llA, reason: not valid java name */
    public final void m7160setFocusBand8_81llA(long j) {
        MutableState $this$setValue$iv = FocusBand;
        $this$setValue$iv.setValue(Color.m3830boximpl(j));
    }
}
