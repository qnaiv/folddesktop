package com.qnaiv.folddesktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010}\u001a\u00020-2\u0006\u0010~\u001a\u00020#J'\u0010\u007f\u001a\u00020|2\u001f\u0010\u0080\u0001\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-0\\\u0012\u0004\u0012\u00020|0{J\u0018\u0010\u0081\u0001\u001a\u00020|2\u0006\u0010~\u001a\u00020#2\u0007\u0010\u0082\u0001\u001a\u00020-J#\u0010\u008b\u0001\u001a\u00020|2\u001a\u0010\u0080\u0001\u001a\u0015\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020#0\u0083\u0001\u0012\u0004\u0012\u00020|0{J\u0019\u0010\u0087\u0001\u001a\u00020|2\u0007\u0010\u008c\u0001\u001a\u00020#2\u0007\u0010\u008d\u0001\u001a\u00020-J\"\u0010§\u0001\u001a\u00020|2\u0019\u0010\u0080\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0011\u0012\u0004\u0012\u00020|0{J\u0016\u0010¨\u0001\u001a\u00020|2\r\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020(0\u0011R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00190\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R7\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020#0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\f\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R7\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020(0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\f\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R+\u0010.\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00104\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\f\u001a\u0004\b5\u00100\"\u0004\b6\u00102R+\u00108\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\f\u001a\u0004\b9\u00100\"\u0004\b:\u00102R+\u0010=\u001a\u00020<2\u0006\u0010\u0004\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR7\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020C0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010\f\u001a\u0004\bE\u0010\u0015\"\u0004\bF\u0010\u0017R7\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020H0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010\f\u001a\u0004\bJ\u0010\u0015\"\u0004\bK\u0010\u0017R7\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020M0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010\f\u001a\u0004\bO\u0010\u0015\"\u0004\bP\u0010\u0017R7\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020R0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010\f\u001a\u0004\bT\u0010\u0015\"\u0004\bU\u0010\u0017R7\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020W0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010\f\u001a\u0004\bY\u0010\u0015\"\u0004\bZ\u0010\u0017RC\u0010]\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020<0\\2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020<0\\8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aRC\u0010c\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<0\\2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<0\\8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010\f\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR+\u0010g\u001a\u00020<2\u0006\u0010\u0004\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010\f\u001a\u0004\bh\u0010?\"\u0004\bi\u0010AR7\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020k0\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010\f\u001a\u0004\bm\u0010\u0015\"\u0004\bn\u0010\u0017R/\u0010p\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bu\u0010\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tRC\u0010v\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-0\\2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-0\\8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\by\u0010\f\u001a\u0004\bw\u0010_\"\u0004\bx\u0010aR&\u0010z\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-0\\\u0012\u0004\u0012\u00020|0{X\u0082\u000e¢\u0006\u0002\n\u0000R?\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0083\u00012\r\u0010\u0004\u001a\t\u0012\u0004\u0012\u00020#0\u0083\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0089\u0001\u0010\f\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\"\u0010\u008a\u0001\u001a\u0015\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020#0\u0083\u0001\u0012\u0004\u0012\u00020|0{X\u0082\u000e¢\u0006\u0002\n\u0000R5\u0010\u008e\u0001\u001a\u0004\u0018\u00010#2\b\u0010\u0004\u001a\u0004\u0018\u00010#8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0093\u0001\u0010\f\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R/\u0010\u0094\u0001\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010\f\u001a\u0005\b\u0095\u0001\u00100\"\u0005\b\u0096\u0001\u00102R+\u0010\u0098\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0{X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R&\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020|0\u009e\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R&\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020|0\u009e\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¤\u0001\u0010 \u0001\"\u0006\b¥\u0001\u0010¢\u0001R!\u0010¦\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0011\u0012\u0004\u0012\u00020|0{X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ª\u0001"}, d2 = {"Lcom/qnaiv/folddesktop/HomeData;", "", "<init>", "()V", "<set-?>", "", "nowMs", "getNowMs", "()J", "setNowMs", "(J)V", "nowMs$delegate", "Landroidx/compose/runtime/MutableState;", "nowMinute", "getNowMinute", "setNowMinute", "nowMinute$delegate", "", "Lcom/qnaiv/folddesktop/UsageSession;", "sessions", "getSessions", "()Ljava/util/List;", "setSessions", "(Ljava/util/List;)V", "sessions$delegate", "Lcom/qnaiv/folddesktop/CalEvent;", "events", "getEvents", "setEvents", "events$delegate", "Lcom/qnaiv/folddesktop/HourWeather;", "weather", "getWeather", "setWeather", "weather$delegate", "", "recentPkgs", "getRecentPkgs", "setRecentPkgs", "recentPkgs$delegate", "Lcom/qnaiv/folddesktop/SplitSet;", "sets", "getSets", "setSets", "sets$delegate", "", "calGranted", "getCalGranted", "()Z", "setCalGranted", "(Z)V", "calGranted$delegate", "photoGranted", "getPhotoGranted", "setPhotoGranted", "photoGranted$delegate", "notifAccess", "getNotifAccess", "setNotifAccess", "notifAccess$delegate", "", "battery", "getBattery", "()I", "setBattery", "(I)V", "battery$delegate", "Lcom/qnaiv/folddesktop/NotifEntry;", "notifEntries", "getNotifEntries", "setNotifEntries", "notifEntries$delegate", "Lcom/qnaiv/folddesktop/PhotoBurst;", "photoBursts", "getPhotoBursts", "setPhotoBursts", "photoBursts$delegate", "Lcom/qnaiv/folddesktop/LocEntry;", "locEntries", "getLocEntries", "setLocEntries", "locEntries$delegate", "Lcom/qnaiv/folddesktop/FocusSession;", "focusSessions", "getFocusSessions", "setFocusSessions", "focusSessions$delegate", "Lcom/qnaiv/folddesktop/NightRecord;", "nightRecords", "getNightRecords", "setNightRecords", "nightRecords$delegate", "", "focusCaps", "getFocusCaps", "()Ljava/util/Map;", "setFocusCaps", "(Ljava/util/Map;)V", "focusCaps$delegate", "focusCatCaps", "getFocusCatCaps", "setFocusCatCaps", "focusCatCaps$delegate", "focusGoal", "getFocusGoal", "setFocusGoal", "focusGoal$delegate", "Lcom/qnaiv/folddesktop/NewsItem;", "news", "getNews", "setNews", "news$delegate", "nextAlarmMs", "getNextAlarmMs", "()Ljava/lang/Long;", "setNextAlarmMs", "(Ljava/lang/Long;)V", "nextAlarmMs$delegate", "tlKinds", "getTlKinds", "setTlKinds", "tlKinds$delegate", "saveKindsFn", "Lkotlin/Function1;", "", "kindOn", "key", "bindKindsSaver", "fn", "setKind", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", "notifHidden", "getNotifHidden", "()Ljava/util/Set;", "setNotifHidden", "(Ljava/util/Set;)V", "notifHidden$delegate", "saveHiddenFn", "bindHiddenSaver", "pkg", "hidden", "hideNotifPkg", "getHideNotifPkg", "()Ljava/lang/String;", "setHideNotifPkg", "(Ljava/lang/String;)V", "hideNotifPkg$delegate", "showWeather", "getShowWeather", "setShowWeather", "showWeather$delegate", "labelOf", "getLabelOf", "()Lkotlin/jvm/functions/Function1;", "setLabelOf", "(Lkotlin/jvm/functions/Function1;)V", "requestCalendar", "Lkotlin/Function0;", "getRequestCalendar", "()Lkotlin/jvm/functions/Function0;", "setRequestCalendar", "(Lkotlin/jvm/functions/Function0;)V", "requestPhoto", "getRequestPhoto", "setRequestPhoto", "saveSetsFn", "bindSetsSaver", "updateSets", "new", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeData {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: nowMs$delegate, reason: from kotlin metadata */
    private final MutableState nowMs = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), null, 2, null);

    /* JADX INFO: renamed from: nowMinute$delegate, reason: from kotlin metadata */
    private final MutableState nowMinute = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis() / ((long) 60000)), null, 2, null);

    /* JADX INFO: renamed from: sessions$delegate, reason: from kotlin metadata */
    private final MutableState sessions = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: events$delegate, reason: from kotlin metadata */
    private final MutableState events = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: weather$delegate, reason: from kotlin metadata */
    private final MutableState weather = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: recentPkgs$delegate, reason: from kotlin metadata */
    private final MutableState recentPkgs = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: sets$delegate, reason: from kotlin metadata */
    private final MutableState sets = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: calGranted$delegate, reason: from kotlin metadata */
    private final MutableState calGranted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: photoGranted$delegate, reason: from kotlin metadata */
    private final MutableState photoGranted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: notifAccess$delegate, reason: from kotlin metadata */
    private final MutableState notifAccess = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: battery$delegate, reason: from kotlin metadata */
    private final MutableState battery = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);

    /* JADX INFO: renamed from: notifEntries$delegate, reason: from kotlin metadata */
    private final MutableState notifEntries = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: photoBursts$delegate, reason: from kotlin metadata */
    private final MutableState photoBursts = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: locEntries$delegate, reason: from kotlin metadata */
    private final MutableState locEntries = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: focusSessions$delegate, reason: from kotlin metadata */
    private final MutableState focusSessions = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: nightRecords$delegate, reason: from kotlin metadata */
    private final MutableState nightRecords = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: focusCaps$delegate, reason: from kotlin metadata */
    private final MutableState focusCaps = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);

    /* JADX INFO: renamed from: focusCatCaps$delegate, reason: from kotlin metadata */
    private final MutableState focusCatCaps = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);

    /* JADX INFO: renamed from: focusGoal$delegate, reason: from kotlin metadata */
    private final MutableState focusGoal = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(8, null, 2, null);

    /* JADX INFO: renamed from: news$delegate, reason: from kotlin metadata */
    private final MutableState news = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: renamed from: nextAlarmMs$delegate, reason: from kotlin metadata */
    private final MutableState nextAlarmMs = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: tlKinds$delegate, reason: from kotlin metadata */
    private final MutableState tlKinds = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
    private Function1<? super Map<String, Boolean>, Unit> saveKindsFn = new Function1() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HomeData.saveKindsFn$lambda$0((Map) obj);
        }
    };

    /* JADX INFO: renamed from: notifHidden$delegate, reason: from kotlin metadata */
    private final MutableState notifHidden = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
    private Function1<? super Set<String>, Unit> saveHiddenFn = new Function1() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HomeData.saveHiddenFn$lambda$1((Set) obj);
        }
    };

    /* JADX INFO: renamed from: hideNotifPkg$delegate, reason: from kotlin metadata */
    private final MutableState hideNotifPkg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: showWeather$delegate, reason: from kotlin metadata */
    private final MutableState showWeather = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private Function1<? super String, String> labelOf = new Function1() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HomeData.labelOf$lambda$2((String) obj);
        }
    };
    private Function0<Unit> requestCalendar = new Function0() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    };
    private Function0<Unit> requestPhoto = new Function0() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    };
    private Function1<? super List<SplitSet>, Unit> saveSetsFn = new Function1() { // from class: com.qnaiv.folddesktop.HomeData$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HomeData.saveSetsFn$lambda$5((List) obj);
        }
    };

    public final long getNowMs() {
        State $this$getValue$iv = this.nowMs;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    public final void setNowMs(long j) {
        MutableState $this$setValue$iv = this.nowMs;
        $this$setValue$iv.setValue(Long.valueOf(j));
    }

    public final long getNowMinute() {
        State $this$getValue$iv = this.nowMinute;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    public final void setNowMinute(long j) {
        MutableState $this$setValue$iv = this.nowMinute;
        $this$setValue$iv.setValue(Long.valueOf(j));
    }

    public final List<UsageSession> getSessions() {
        State $this$getValue$iv = this.sessions;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setSessions(List<UsageSession> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.sessions;
        $this$setValue$iv.setValue(list);
    }

    public final List<CalEvent> getEvents() {
        State $this$getValue$iv = this.events;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setEvents(List<CalEvent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.events;
        $this$setValue$iv.setValue(list);
    }

    public final List<HourWeather> getWeather() {
        State $this$getValue$iv = this.weather;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setWeather(List<HourWeather> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.weather;
        $this$setValue$iv.setValue(list);
    }

    public final List<String> getRecentPkgs() {
        State $this$getValue$iv = this.recentPkgs;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setRecentPkgs(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.recentPkgs;
        $this$setValue$iv.setValue(list);
    }

    public final List<SplitSet> getSets() {
        State $this$getValue$iv = this.sets;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setSets(List<SplitSet> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.sets;
        $this$setValue$iv.setValue(list);
    }

    public final boolean getCalGranted() {
        State $this$getValue$iv = this.calGranted;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCalGranted(boolean z) {
        MutableState $this$setValue$iv = this.calGranted;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getPhotoGranted() {
        State $this$getValue$iv = this.photoGranted;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setPhotoGranted(boolean z) {
        MutableState $this$setValue$iv = this.photoGranted;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getNotifAccess() {
        State $this$getValue$iv = this.notifAccess;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setNotifAccess(boolean z) {
        MutableState $this$setValue$iv = this.notifAccess;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final int getBattery() {
        State $this$getValue$iv = this.battery;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setBattery(int i) {
        MutableState $this$setValue$iv = this.battery;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final List<NotifEntry> getNotifEntries() {
        State $this$getValue$iv = this.notifEntries;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setNotifEntries(List<NotifEntry> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.notifEntries;
        $this$setValue$iv.setValue(list);
    }

    public final List<PhotoBurst> getPhotoBursts() {
        State $this$getValue$iv = this.photoBursts;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setPhotoBursts(List<PhotoBurst> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.photoBursts;
        $this$setValue$iv.setValue(list);
    }

    public final List<LocEntry> getLocEntries() {
        State $this$getValue$iv = this.locEntries;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setLocEntries(List<LocEntry> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.locEntries;
        $this$setValue$iv.setValue(list);
    }

    public final List<FocusSession> getFocusSessions() {
        State $this$getValue$iv = this.focusSessions;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setFocusSessions(List<FocusSession> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.focusSessions;
        $this$setValue$iv.setValue(list);
    }

    public final List<NightRecord> getNightRecords() {
        State $this$getValue$iv = this.nightRecords;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setNightRecords(List<NightRecord> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.nightRecords;
        $this$setValue$iv.setValue(list);
    }

    public final Map<String, Integer> getFocusCaps() {
        State $this$getValue$iv = this.focusCaps;
        return (Map) $this$getValue$iv.getValue();
    }

    public final void setFocusCaps(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        MutableState $this$setValue$iv = this.focusCaps;
        $this$setValue$iv.setValue(map);
    }

    public final Map<Integer, Integer> getFocusCatCaps() {
        State $this$getValue$iv = this.focusCatCaps;
        return (Map) $this$getValue$iv.getValue();
    }

    public final void setFocusCatCaps(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        MutableState $this$setValue$iv = this.focusCatCaps;
        $this$setValue$iv.setValue(map);
    }

    public final int getFocusGoal() {
        State $this$getValue$iv = this.focusGoal;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setFocusGoal(int i) {
        MutableState $this$setValue$iv = this.focusGoal;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    public final List<NewsItem> getNews() {
        State $this$getValue$iv = this.news;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setNews(List<NewsItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.news;
        $this$setValue$iv.setValue(list);
    }

    public final Long getNextAlarmMs() {
        State $this$getValue$iv = this.nextAlarmMs;
        return (Long) $this$getValue$iv.getValue();
    }

    public final void setNextAlarmMs(Long l) {
        MutableState $this$setValue$iv = this.nextAlarmMs;
        $this$setValue$iv.setValue(l);
    }

    public final Map<String, Boolean> getTlKinds() {
        State $this$getValue$iv = this.tlKinds;
        return (Map) $this$getValue$iv.getValue();
    }

    public final void setTlKinds(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        MutableState $this$setValue$iv = this.tlKinds;
        $this$setValue$iv.setValue(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveKindsFn$lambda$0(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final boolean kindOn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = getTlKinds().get(key);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void bindKindsSaver(Function1<? super Map<String, Boolean>, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        this.saveKindsFn = fn;
    }

    public final void setKind(String key, boolean on) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Boolean> mapPlus = MapsKt.plus(getTlKinds(), TuplesKt.to(key, Boolean.valueOf(on)));
        setTlKinds(mapPlus);
        this.saveKindsFn.invoke(mapPlus);
    }

    public final Set<String> getNotifHidden() {
        State $this$getValue$iv = this.notifHidden;
        return (Set) $this$getValue$iv.getValue();
    }

    public final void setNotifHidden(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        MutableState $this$setValue$iv = this.notifHidden;
        $this$setValue$iv.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveHiddenFn$lambda$1(Set it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void bindHiddenSaver(Function1<? super Set<String>, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        this.saveHiddenFn = fn;
    }

    public final void setNotifHidden(String pkg, boolean hidden) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Set<String> notifHidden = getNotifHidden();
        Set<String> setPlus = hidden ? SetsKt.plus(notifHidden, pkg) : SetsKt.minus(notifHidden, pkg);
        setNotifHidden(setPlus);
        this.saveHiddenFn.invoke(setPlus);
    }

    public final String getHideNotifPkg() {
        State $this$getValue$iv = this.hideNotifPkg;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setHideNotifPkg(String str) {
        MutableState $this$setValue$iv = this.hideNotifPkg;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getShowWeather() {
        State $this$getValue$iv = this.showWeather;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowWeather(boolean z) {
        MutableState $this$setValue$iv = this.showWeather;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String labelOf$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringAfterLast$default(it, '.', (String) null, 2, (Object) null);
    }

    public final Function1<String, String> getLabelOf() {
        return this.labelOf;
    }

    public final void setLabelOf(Function1<? super String, String> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.labelOf = function1;
    }

    public final Function0<Unit> getRequestCalendar() {
        return this.requestCalendar;
    }

    public final void setRequestCalendar(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.requestCalendar = function0;
    }

    public final Function0<Unit> getRequestPhoto() {
        return this.requestPhoto;
    }

    public final void setRequestPhoto(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.requestPhoto = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveSetsFn$lambda$5(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void bindSetsSaver(Function1<? super List<SplitSet>, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        this.saveSetsFn = fn;
    }

    public final void updateSets(List<SplitSet> list) {
        Intrinsics.checkNotNullParameter(list, "new");
        setSets(list);
        this.saveSetsFn.invoke(list);
    }
}
