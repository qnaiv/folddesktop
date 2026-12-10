package com.qnaiv.folddesktop;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b-\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fJ \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u0014J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016J\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\"\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\fJ%\u0010&\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010)J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\fJ%\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010-J\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\fJ%\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010)J\u000e\u00100\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u00101\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u00102\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u00103\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0016J\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00152\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u00106\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0005J\u000e\u00107\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u00108\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u00109\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u0016J\u000e\u0010<\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010>\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010?\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010@\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0007J\u000e\u0010A\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010B\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010D\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005J\u000e\u0010G\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010H\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010I\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010J\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ.\u0010K\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u0016J\u000e\u0010P\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010Q\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0007J\u0016\u0010S\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0007J\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010V\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010W\u001a\u00020UJ\u001c\u0010X\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020U0\u0014J\u001c\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010%2\u0006\u0010\u000b\u001a\u00020\fJ$\u0010_\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0014\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\u0016\u0010a\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010b\u001a\u00020UJ\u0016\u0010c\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0016J\u0016\u0010d\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u0007J\u0016\u0010f\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u0007J\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020h0\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010i\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020h0\u0014H\u0002J\u001e\u0010j\u001a\u00020h2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u0007J\u001e\u0010m\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0016J\u000e\u0010n\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010o\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010p\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010q\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010s\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010u\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010v\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010x\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010y\u001a\u00020\u0016J\u0016\u0010z\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010y\u001a\u00020\u0016J\u001e\u0010{\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0002J\u0016\u0010|\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010}\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010~\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u007f\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u000f\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u0011\u0010\u0081\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000f\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000f\u0010\u0083\u0001\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJU\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00162\u0007\u0010\u0087\u0001\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00162\u0007\u0010\u0089\u0001\u001a\u00020\u00052\u0007\u0010\u008a\u0001\u001a\u00020\u0007J#\u0010\u008b\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0007H\u0002J3\u0010\u008e\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u008f\u0001\u001a\u00020\u000f2\u0007\u0010\u0090\u0001\u001a\u00020\u000f2\u0007\u0010\u0091\u0001\u001a\u00020\u00162\u0007\u0010\u0092\u0001\u001a\u00020\u0016J\u000f\u0010\u0094\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050[¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0095\u0001"}, d2 = {"Lcom/qnaiv/folddesktop/FocusStore;", "", "<init>", "()V", "PREFS", "", "KEEP_MS", "", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "nightOn", "", "setNightOn", "", DebugKt.DEBUG_PROPERTY_VALUE_ON, "nightWindows", "", "Lkotlin/Pair;", "", "setNightWindows", "windows", "nightStartMin", "nightEndMin", "setNightWindow", "startMin", "endMin", "nextNightStart", "now", "(Landroid/content/Context;J)Ljava/lang/Long;", "allowedPkgs", "setAllowedPkgs", "pkgs", "caps", "", "setCap", "pkg", "minutes", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V", "catCaps", "setCatCap", "cat", "(Landroid/content/Context;ILjava/lang/Integer;)V", "catOverrides", "setCatOverride", "breathEnabled", "setBreathEnabled", "breathSeconds", "setBreathSeconds", "sec", "breathDone", "markBreathDone", "earnedEnabled", "setEarnedEnabled", "earnRateMin", "setEarnRateMin", "min", "earnedTodayMin", "addEarned", "lastEarnedMin", "poolUsedSecToday", "addPoolUsedSec", "poolRemainingSec", "poolRemainingMin", "mediaLog", "saveMediaLog", "date", "json", "pomoFocusMin", "pomoBreakMin", "pomoRoundSets", "goalSets", "setPomo", "focus", "brk", "round", "goal", "restrictionNeeded", "guardNeeded", "windowContaining", "nightActive", "loadSessions", "Lcom/qnaiv/folddesktop/FocusSession;", "addSession", "s", "replaceSessions", "list", "SYNC_SETTING_KEYS", "", "getSYNC_SETTING_KEYS", "()Ljava/util/Set;", "syncSettingValues", "applySyncSettings", "values", "removeSession", "target", "subtractEarned", "setsOnDay", "dayStart", "minutesOnDay", "loadNights", "Lcom/qnaiv/folddesktop/NightRecord;", "saveNights", "ensureNight", "winStart", "winEnd", "addViolationSec", "materializeNights", "pomoPhase", "pomoPhaseEnd", "pomoPhaseMin", "pomoPausedMs", "pomoRunning", "pomoRoundIdx", "pomoStartMs", "pomoSetsToday", "pomoPlans", "addPomoPlan", "minuteOfDay", "removePomoPlan", "savePomoPlans", "pomoStartFocus", "pomoStartBreak", "pomoPause", "pomoResume", "pomoStop", "pomoSetReady", "pomoOrigin", "pomoUpdatedAt", "applyRemotePomo", "phase", "end", "paused", "start", "origin", "updatedAt", "mirrorAdvancePomodoro", "POMO_CHANNEL_ID", "POMO_NOTIF_ID", "signalPhaseEnd", "finishedFocus", "breakAlreadyOver", "focusMin", "breakMin", "SETTLE_LOCK", "settlePomodoro", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FocusStore {
    private static final long KEEP_MS = 15552000000L;
    private static final String POMO_CHANNEL_ID = "pomo_phase_end";
    private static final int POMO_NOTIF_ID = 4403;
    private static final String PREFS = "focus";
    public static final FocusStore INSTANCE = new FocusStore();
    private static final Set<String> SYNC_SETTING_KEYS = SetsKt.setOf((Object[]) new String[]{"nightOn", "nightSince", "nightStart", "nightEnd", "nightWindows", "allowed", "caps", "catCaps", "catOverride", "breathOn", "breathSec", "earnOn", "earnRate", "pomoFocus", "pomoBreak", "pomoRound", "goalSets"});
    private static final Object SETTLE_LOCK = new Object();
    public static final int $stable = 8;

    private FocusStore() {
    }

    private final SharedPreferences sp(Context context) {
        return context.getSharedPreferences("focus", 0);
    }

    public final boolean nightOn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("nightOn", false);
    }

    public final void setNightOn(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor e = sp(context).edit().putBoolean("nightOn", on);
        if (on && sp(context).getLong("nightSince", 0L) == 0) {
            e.putLong("nightSince", System.currentTimeMillis());
        }
        if (!on) {
            e.putLong("nightSince", 0L);
        }
        e.apply();
    }

    public final List<Pair<Integer, Integer>> nightWindows(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String raw = sp(context).getString("nightWindows", null);
        if (raw != null) {
            try {
                JSONArray arr = new JSONArray(raw);
                Iterable $this$map$iv = RangesKt.until(0, arr.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    JSONObject o = arr.getJSONObject(item$iv$iv);
                    destination$iv$iv.add(TuplesKt.to(Integer.valueOf(o.getInt("s")), Integer.valueOf(o.getInt("e"))));
                }
                return (List) destination$iv$iv;
            } catch (Throwable th) {
                return CollectionsKt.emptyList();
            }
        }
        int sMin = sp(context).getInt("nightStart", 1410);
        int eMin = sp(context).getInt("nightEnd", 390);
        return CollectionsKt.listOf(TuplesKt.to(Integer.valueOf(sMin), Integer.valueOf(eMin)));
    }

    public final void setNightWindows(Context context, List<Pair<Integer, Integer>> windows) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windows, "windows");
        JSONArray arr = new JSONArray();
        List<Pair<Integer, Integer>> $this$forEach$iv = windows;
        for (Object element$iv : $this$forEach$iv) {
            Pair it = (Pair) element$iv;
            arr.put(new JSONObject().put("s", ((Number) it.getFirst()).intValue()).put("e", ((Number) it.getSecond()).intValue()));
        }
        SharedPreferences.Editor e = sp(context).edit().putString("nightWindows", arr.toString());
        Pair first = (Pair) CollectionsKt.firstOrNull((List) windows);
        if (first != null) {
            e.putInt("nightStart", ((Number) first.getFirst()).intValue()).putInt("nightEnd", ((Number) first.getSecond()).intValue());
        }
        e.apply();
    }

    public final int nightStartMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pair = (Pair) CollectionsKt.firstOrNull((List) nightWindows(context));
        return pair != null ? ((Number) pair.getFirst()).intValue() : sp(context).getInt("nightStart", 1410);
    }

    public final int nightEndMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pair = (Pair) CollectionsKt.firstOrNull((List) nightWindows(context));
        return pair != null ? ((Number) pair.getSecond()).intValue() : sp(context).getInt("nightEnd", 390);
    }

    public final void setNightWindow(Context context, int startMin, int endMin) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<Pair<Integer, Integer>> mutableList = CollectionsKt.toMutableList((Collection) nightWindows(context));
        if (mutableList.isEmpty()) {
            mutableList.add(TuplesKt.to(Integer.valueOf(startMin), Integer.valueOf(endMin)));
        } else {
            mutableList.set(0, TuplesKt.to(Integer.valueOf(startMin), Integer.valueOf(endMin)));
        }
        setNightWindows(context, mutableList);
    }

    public final Long nextNightStart(Context context, long now) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long best = null;
        for (Pair<Integer, Integer> pair : nightWindows(context)) {
            int sMin = pair.component1().intValue();
            int eMin = pair.component2().intValue();
            if (sMin != eMin) {
                Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{0, 1}).iterator();
                while (it.hasNext()) {
                    int dayOff = ((Number) it.next()).intValue();
                    long start = NowHomeKt.dayStartMs(dayOff) + (((long) sMin) * 60000);
                    if (start >= now && (best == null || start < best.longValue())) {
                        best = Long.valueOf(start);
                    }
                }
            }
        }
        return best;
    }

    public final List<String> allowedPkgs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("allowed", "");
        String raw = string != null ? string : "";
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final void setAllowedPkgs(Context context, List<String> pkgs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgs, "pkgs");
        sp(context).edit().putString("allowed", CollectionsKt.joinToString$default(pkgs, ",", null, null, 0, null, null, 62, null)).apply();
    }

    public final Map<String, Integer> caps(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("caps", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return MapsKt.emptyMap();
        }
        try {
            JSONObject o = new JSONObject(raw);
            Map out = new LinkedHashMap();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                out.put(k, Integer.valueOf(o.getInt(k)));
            }
            return out;
        } catch (Throwable th) {
            return MapsKt.emptyMap();
        }
    }

    public final void setCap(Context context, String pkg, Integer minutes) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Map m = MapsKt.toMutableMap(caps(context));
        if (minutes == null) {
            m.remove(pkg);
        } else {
            m.put(pkg, minutes);
        }
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : m.entrySet()) {
            String k = (String) element$iv.getKey();
            int v = ((Number) element$iv.getValue()).intValue();
            o.put(k, v);
        }
        sp(context).edit().putString("caps", o.toString()).apply();
    }

    public final Map<Integer, Integer> catCaps(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("catCaps", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return MapsKt.emptyMap();
        }
        try {
            JSONObject o = new JSONObject(raw);
            Map out = new LinkedHashMap();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                Intrinsics.checkNotNull(k);
                Integer intOrNull = StringsKt.toIntOrNull(k);
                if (intOrNull != null) {
                    int it = intOrNull.intValue();
                    out.put(Integer.valueOf(it), Integer.valueOf(o.getInt(k)));
                }
            }
            return out;
        } catch (Throwable th) {
            return MapsKt.emptyMap();
        }
    }

    public final void setCatCap(Context context, int cat, Integer minutes) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Map m = MapsKt.toMutableMap(catCaps(context));
        Integer numValueOf = Integer.valueOf(cat);
        if (minutes == null) {
            m.remove(numValueOf);
        } else {
            m.put(numValueOf, minutes);
        }
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : m.entrySet()) {
            int k = ((Number) element$iv.getKey()).intValue();
            int v = ((Number) element$iv.getValue()).intValue();
            o.put(String.valueOf(k), v);
        }
        sp(context).edit().putString("catCaps", o.toString()).apply();
    }

    public final Map<String, Integer> catOverrides(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("catOverride", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return MapsKt.emptyMap();
        }
        try {
            JSONObject o = new JSONObject(raw);
            Map out = new LinkedHashMap();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                out.put(k, Integer.valueOf(o.getInt(k)));
            }
            return out;
        } catch (Throwable th) {
            return MapsKt.emptyMap();
        }
    }

    public final void setCatOverride(Context context, String pkg, Integer cat) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Map m = MapsKt.toMutableMap(catOverrides(context));
        if (cat == null) {
            m.remove(pkg);
        } else {
            m.put(pkg, cat);
        }
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : m.entrySet()) {
            String k = (String) element$iv.getKey();
            int v = ((Number) element$iv.getValue()).intValue();
            o.put(k, v);
        }
        sp(context).edit().putString("catOverride", o.toString()).apply();
    }

    public final boolean breathEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("breathOn", true);
    }

    public final void setBreathEnabled(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean("breathOn", on).apply();
    }

    public final int breathSeconds(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("breathSec", 6);
    }

    public final void setBreathSeconds(Context context, int sec) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt("breathSec", sec).apply();
    }

    public final Pair<String, Long> breathDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        String string = s.getString("breathDonePkg", "");
        return TuplesKt.to(string != null ? string : "", Long.valueOf(s.getLong("breathDoneAt", 0L)));
    }

    public final void markBreathDone(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        sp(context).edit().putString("breathDonePkg", pkg).putLong("breathDoneAt", System.currentTimeMillis()).apply();
    }

    public final boolean earnedEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("earnOn", true);
    }

    public final void setEarnedEnabled(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean("earnOn", on).apply();
    }

    public final int earnRateMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getInt("earnRate", 10), 5, 25);
    }

    public final void setEarnRateMin(Context context, int min) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt("earnRate", RangesKt.coerceIn(min, 5, 25)).apply();
    }

    public final int earnedTodayMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        if (Intrinsics.areEqual(s.getString("earnDate", ""), FocusKt.focusTodayStr())) {
            return s.getInt("earnTotal", 0);
        }
        return 0;
    }

    public final void addEarned(Context context, int minutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (minutes <= 0) {
            return;
        }
        String today = FocusKt.focusTodayStr();
        SharedPreferences s = sp(context);
        int prev = Intrinsics.areEqual(s.getString("earnDate", ""), today) ? s.getInt("earnTotal", 0) : 0;
        s.edit().putString("earnDate", today).putInt("earnTotal", prev + minutes).putInt("earnLastMin", minutes).putString("earnLastDate", today).apply();
    }

    public final int lastEarnedMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        if (Intrinsics.areEqual(s.getString("earnLastDate", ""), FocusKt.focusTodayStr())) {
            return s.getInt("earnLastMin", 0);
        }
        return 0;
    }

    public final long poolUsedSecToday(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        if (Intrinsics.areEqual(s.getString("poolDate", ""), FocusKt.focusTodayStr())) {
            return s.getLong("poolUsedSec", 0L);
        }
        return 0L;
    }

    public final void addPoolUsedSec(Context context, long sec) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (sec <= 0) {
            return;
        }
        String today = FocusKt.focusTodayStr();
        long prev = poolUsedSecToday(context);
        sp(context).edit().putString("poolDate", today).putLong("poolUsedSec", prev + sec).apply();
    }

    public final long poolRemainingSec(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceAtLeast((((long) earnedTodayMin(context)) * 60) - poolUsedSecToday(context), 0L);
    }

    public final int poolRemainingMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) (poolRemainingSec(context) / ((long) 60));
    }

    public final Pair<String, String> mediaLog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        String string = s.getString("mediaDate", "");
        if (string == null) {
            string = "";
        }
        String string2 = s.getString("mediaLog", "");
        return TuplesKt.to(string, string2 != null ? string2 : "");
    }

    public final void saveMediaLog(Context context, String date, String json) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(json, "json");
        sp(context).edit().putString("mediaDate", date).putString("mediaLog", json).apply();
    }

    public final int pomoFocusMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("pomoFocus", 25);
    }

    public final int pomoBreakMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("pomoBreak", 5);
    }

    public final int pomoRoundSets(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("pomoRound", 4);
    }

    public final int goalSets(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("goalSets", 8);
    }

    public final void setPomo(Context context, int focus, int brk, int round, int goal) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt("pomoFocus", focus).putInt("pomoBreak", brk).putInt("pomoRound", round).putInt("goalSets", goal).apply();
    }

    public final boolean restrictionNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (nightOn(context) || (!caps(context).isEmpty()) || (!catCaps(context).isEmpty())) {
            return true;
        }
        return HabitStore.INSTANCE.gateEnabled(context) && (HabitStore.INSTANCE.rules(context).isEmpty() ^ true);
    }

    public final boolean guardNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return restrictionNeeded(context) || pomoRunning(context);
    }

    public final Pair<Long, Long> windowContaining(Context context, long now) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<Long, Long> pair = null;
        for (Pair<Integer, Integer> pair2 : nightWindows(context)) {
            int sMin = pair2.component1().intValue();
            int eMin = pair2.component2().intValue();
            if (sMin != eMin) {
                Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{0, -1}).iterator();
                while (it.hasNext()) {
                    int dayOff = ((Number) it.next()).intValue();
                    long start = NowHomeKt.dayStartMs(dayOff) + (((long) sMin) * 60000);
                    long end = NowHomeKt.dayStartMs(dayOff) + (((long) eMin) * 60000);
                    if (end <= start) {
                        end += CalendarModelKt.MillisecondsIn24Hours;
                    }
                    if ((start <= now && now < end) && (pair == null || start < pair.getFirst().longValue())) {
                        pair = TuplesKt.to(Long.valueOf(start), Long.valueOf(end));
                    }
                }
            }
        }
        return pair;
    }

    public final boolean nightActive(Context context, long now) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nightOn(context) && windowContaining(context, now) != null;
    }

    public final List<FocusSession> loadSessions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("sessions", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray arr = new JSONArray(raw);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(item$iv$iv);
                destination$iv$iv.add(new FocusSession(o.getLong("t"), o.getInt("m"), o.getInt("s")));
                arr = arr;
            }
            Iterable $this$sortedBy$iv = (List) destination$iv$iv;
            return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FocusStore$loadSessions$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    FocusSession it2 = (FocusSession) t;
                    FocusSession it3 = (FocusSession) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it2.getStartMs()), Long.valueOf(it3.getStartMs()));
                }
            });
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    public final void addSession(Context context, FocusSession s) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        long now = System.currentTimeMillis();
        Iterable $this$filter$iv = loadSessions(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (now - ((FocusSession) element$iv$iv).getStartMs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable list = CollectionsKt.plus((Collection<? extends FocusSession>) destination$iv$iv, s);
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            FocusSession it = (FocusSession) element$iv;
            arr.put(new JSONObject().put("t", it.getStartMs()).put("m", it.getMinutes()).put("s", it.getSets()));
            now = now;
        }
        sp(context).edit().putString("sessions", arr.toString()).apply();
    }

    public final void replaceSessions(Context context, List<FocusSession> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        long now = System.currentTimeMillis();
        List<FocusSession> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (now - ((FocusSession) element$iv$iv).getStartMs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        Iterable $this$sortedBy$iv2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FocusStore$replaceSessions$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FocusSession it = (FocusSession) t;
                FocusSession it2 = (FocusSession) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
            }
        });
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = $this$sortedBy$iv2;
        for (Object element$iv : $this$forEach$iv) {
            FocusSession it = (FocusSession) element$iv;
            arr.put(new JSONObject().put("t", it.getStartMs()).put("m", it.getMinutes()).put("s", it.getSets()));
        }
        sp(context).edit().putString("sessions", arr.toString()).apply();
    }

    public final Set<String> getSYNC_SETTING_KEYS() {
        return SYNC_SETTING_KEYS;
    }

    public final Map<String, Object> syncSettingValues(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        Map<String, ?> all = s.getAll();
        Map out = new LinkedHashMap();
        for (String k : SYNC_SETTING_KEYS) {
            if (s.contains(k)) {
                out.put(k, all.get(k));
            }
        }
        return out;
    }

    public final void applySyncSettings(Context context, Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(values, "values");
        SharedPreferences.Editor e = sp(context).edit();
        for (String k : SYNC_SETTING_KEYS) {
            Object v = values.get(k);
            if (v == null) {
                e.remove(k);
            } else if (v instanceof String) {
                e.putString(k, (String) v);
            } else if (v instanceof Boolean) {
                e.putBoolean(k, ((Boolean) v).booleanValue());
            } else if (v instanceof Integer) {
                e.putInt(k, ((Number) v).intValue());
            } else if (v instanceof Long) {
                e.putLong(k, ((Number) v).longValue());
            } else if (v instanceof Float) {
                e.putFloat(k, ((Number) v).floatValue());
            }
        }
        e.apply();
    }

    public final void removeSession(Context context, FocusSession target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(target, "target");
        List list = CollectionsKt.toMutableList((Collection) loadSessions(context));
        int index$iv = 0;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                FocusSession it2 = (FocusSession) item$iv;
                if (it2.getStartMs() == target.getStartMs() && it2.getMinutes() == target.getMinutes() && it2.getSets() == target.getSets()) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        if (idx < 0) {
            return;
        }
        list.remove(idx);
        JSONArray arr = new JSONArray();
        List $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            FocusSession it3 = (FocusSession) element$iv;
            arr.put(new JSONObject().put("t", it3.getStartMs()).put("m", it3.getMinutes()).put("s", it3.getSets()));
        }
        sp(context).edit().putString("sessions", arr.toString()).apply();
        if (Intrinsics.areEqual(FocusKt.focusDateStr(target.getStartMs()), FocusKt.focusTodayStr())) {
            if (earnedEnabled(context)) {
                subtractEarned(context, earnRateMin(context) * target.getSets());
            }
            SharedPreferences s = sp(context);
            if (Intrinsics.areEqual(s.getString("pmSetsDate", ""), FocusKt.focusTodayStr())) {
                int prev = s.getInt("pmSets", 0);
                s.edit().putInt("pmSets", RangesKt.coerceAtLeast(prev - target.getSets(), 0)).apply();
            }
        }
    }

    public final void subtractEarned(Context context, int minutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (minutes <= 0) {
            return;
        }
        SharedPreferences s = sp(context);
        if (Intrinsics.areEqual(s.getString("earnDate", ""), FocusKt.focusTodayStr())) {
            int prev = s.getInt("earnTotal", 0);
            s.edit().putInt("earnTotal", RangesKt.coerceAtLeast(prev - minutes, 0)).apply();
        }
    }

    public final int setsOnDay(Context context, long dayStart) {
        int sets;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$filter$iv = loadSessions(context);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            sets = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            FocusSession it2 = (FocusSession) element$iv$iv;
            long j = dayStart + CalendarModelKt.MillisecondsIn24Hours;
            long startMs = it2.getStartMs();
            if (dayStart <= startMs && startMs < j) {
                sets = 1;
            }
            if (sets != 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        for (FocusSession it3 : (List) destination$iv$iv) {
            sets += it3.getSets();
        }
        return sets;
    }

    public final int minutesOnDay(Context context, long dayStart) {
        int minutes;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$filter$iv = loadSessions(context);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            minutes = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            FocusSession it2 = (FocusSession) element$iv$iv;
            long j = dayStart + CalendarModelKt.MillisecondsIn24Hours;
            long startMs = it2.getStartMs();
            if (dayStart <= startMs && startMs < j) {
                minutes = 1;
            }
            if (minutes != 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        for (FocusSession it3 : (List) destination$iv$iv) {
            minutes += it3.getMinutes();
        }
        return minutes;
    }

    public final List<NightRecord> loadNights(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("nights", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray arr = new JSONArray(raw);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(item$iv$iv);
                String string2 = o.getString("d");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                destination$iv$iv.add(new NightRecord(string2, o.getLong("s"), o.getLong("e"), o.getInt("v")));
                arr = arr;
            }
            Iterable $this$sortedBy$iv = (List) destination$iv$iv;
            return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FocusStore$loadNights$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    NightRecord it2 = (NightRecord) t;
                    NightRecord it3 = (NightRecord) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it2.getStartMs()), Long.valueOf(it3.getStartMs()));
                }
            });
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    private final void saveNights(Context context, List<NightRecord> list) {
        long now = System.currentTimeMillis();
        List<NightRecord> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (now - ((NightRecord) element$iv$iv).getStartMs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable kept = (List) destination$iv$iv;
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = kept;
        for (Object element$iv : $this$forEach$iv) {
            NightRecord it = (NightRecord) element$iv;
            arr.put(new JSONObject().put("d", it.getDate()).put("s", it.getStartMs()).put("e", it.getEndMs()).put("v", it.getViolationSec()));
        }
        sp(context).edit().putString("nights", arr.toString()).apply();
    }

    public final NightRecord ensureNight(Context context, long winStart, long winEnd) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        String date = FocusKt.focusDateStr(winStart);
        Iterable iterableLoadNights = loadNights(context);
        Iterable $this$firstOrNull$iv = iterableLoadNights;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(((NightRecord) element$iv).getDate(), date));
        NightRecord it2 = (NightRecord) element$iv;
        if (it2 != null) {
            return it2;
        }
        NightRecord rec = new NightRecord(date, winStart, winEnd, 0);
        saveNights(context, CollectionsKt.plus((Collection<? extends NightRecord>) iterableLoadNights, rec));
        return rec;
    }

    public final void addViolationSec(Context context, String date, int sec) {
        Object element$iv;
        NightRecord nightRecordCopy$default;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Iterable iterableLoadNights = loadNights(context);
        Iterable $this$firstOrNull$iv = iterableLoadNights;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(((NightRecord) element$iv).getDate(), date));
        if (((NightRecord) element$iv) == null) {
            return;
        }
        Iterable $this$map$iv = iterableLoadNights;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NightRecord it2 = (NightRecord) item$iv$iv;
            if (Intrinsics.areEqual(it2.getDate(), date)) {
                nightRecordCopy$default = NightRecord.copy$default(it2, null, 0L, 0L, it2.getViolationSec() + sec, 7, null);
            } else {
                nightRecordCopy$default = it2;
            }
            destination$iv$iv.add(nightRecordCopy$default);
        }
        saveNights(context, (List) destination$iv$iv);
    }

    public final void materializeNights(Context context) {
        Set existing;
        int dayOff;
        Iterator<Pair<Integer, Integer>> it;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (nightOn(context)) {
                long since = sp(context).getLong("nightSince", 0L);
                if (since == 0) {
                    return;
                }
                long now = System.currentTimeMillis();
                Iterable $this$map$iv = loadNights(context);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    NightRecord it2 = (NightRecord) item$iv$iv;
                    destination$iv$iv.add(it2.getDate());
                }
                Set existing2 = CollectionsKt.toSet((List) destination$iv$iv);
                List<NightRecord> listLoadNights = loadNights(context);
                boolean changed = false;
                Set covered = CollectionsKt.toMutableSet(existing2);
                int dayOff2 = -14;
                while (dayOff2 < 1) {
                    try {
                        Iterator<Pair<Integer, Integer>> it3 = nightWindows(context).iterator();
                        while (it3.hasNext()) {
                            Pair<Integer, Integer> next = it3.next();
                            int sMin = next.component1().intValue();
                            int eMin = next.component2().intValue();
                            if (sMin == eMin) {
                                existing = existing2;
                                dayOff = dayOff2;
                                it = it3;
                            } else {
                                existing = existing2;
                                long start = NowHomeKt.dayStartMs(dayOff2) + (((long) sMin) * 60000);
                                dayOff = dayOff2;
                                it = it3;
                                long end = NowHomeKt.dayStartMs(dayOff2) + (((long) eMin) * 60000);
                                if (end <= start) {
                                    end += CalendarModelKt.MillisecondsIn24Hours;
                                }
                                if (start >= since && end <= now) {
                                    String date = FocusKt.focusDateStr(start);
                                    if (!covered.contains(date)) {
                                        covered.add(date);
                                        long now2 = now;
                                        listLoadNights = CollectionsKt.plus((Collection<? extends NightRecord>) listLoadNights, new NightRecord(date, start, end, 0));
                                        changed = true;
                                        existing2 = existing;
                                        now = now2;
                                        dayOff2 = dayOff;
                                        it3 = it;
                                    }
                                }
                            }
                            existing2 = existing;
                            now = now;
                            dayOff2 = dayOff;
                            it3 = it;
                        }
                        dayOff2++;
                    } catch (Throwable th) {
                        return;
                    }
                }
                if (changed) {
                    try {
                        saveNights(context, listLoadNights);
                    } catch (Throwable th2) {
                    }
                }
            }
        } catch (Throwable th3) {
        }
    }

    public final String pomoPhase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("pmPhase", "idle");
        return string == null ? "idle" : string;
    }

    public final long pomoPhaseEnd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("pmEnd", 0L);
    }

    public final int pomoPhaseMin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("pmMin", 25);
    }

    public final long pomoPausedMs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("pmPaused", 0L);
    }

    public final boolean pomoRunning(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String phase = pomoPhase(context);
        return (Intrinsics.areEqual(phase, "focus") || Intrinsics.areEqual(phase, "break")) && pomoPausedMs(context) <= 0 && pomoPhaseEnd(context) > 0;
    }

    public final int pomoRoundIdx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt("pmRound", 0);
    }

    public final long pomoStartMs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("pmStart", 0L);
    }

    public final int pomoSetsToday(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("pmSetsDate", "");
        String d = string != null ? string : "";
        if (Intrinsics.areEqual(d, FocusKt.focusTodayStr())) {
            return sp(context).getInt("pmSets", 0);
        }
        return 0;
    }

    public final List<Integer> pomoPlans(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String date = sp(context).getString("pmPlanDate", "");
        if (date == null) {
            date = "";
        }
        if (!Intrinsics.areEqual(date, FocusKt.focusTodayStr())) {
            return CollectionsKt.emptyList();
        }
        String string = sp(context).getString("pmPlans", "");
        String raw = string != null ? string : "";
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) element$iv$iv$iv).toString());
            if (intOrNull != null) {
                destination$iv$iv.add(intOrNull);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int it = ((Number) element$iv$iv).intValue();
            if (((it < 0 || it >= 1440) ? 0 : 1) != 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.sorted(CollectionsKt.distinct((List) destination$iv$iv2));
    }

    public final void addPomoPlan(Context context, int minuteOfDay) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        if (minuteOfDay >= 0 && minuteOfDay < 1440) {
            z = true;
        }
        if (z) {
            savePomoPlans(context, CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends Integer>) pomoPlans(context), Integer.valueOf(minuteOfDay)))));
        }
    }

    public final void removePomoPlan(Context context, int minuteOfDay) {
        Intrinsics.checkNotNullParameter(context, "context");
        savePomoPlans(context, CollectionsKt.minus(pomoPlans(context), Integer.valueOf(minuteOfDay)));
    }

    private final void savePomoPlans(Context context, List<Integer> list) {
        sp(context).edit().putString("pmPlanDate", FocusKt.focusTodayStr()).putString("pmPlans", CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)).apply();
    }

    public final void pomoStartFocus(Context context, int minutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        long now = System.currentTimeMillis();
        sp(context).edit().putString("pmPhase", "focus").putLong("pmEnd", (((long) minutes) * 60000) + now).putInt("pmMin", minutes).putLong("pmPaused", 0L).putLong("pmStart", now).putString("pmOrigin", SyncStore.INSTANCE.deviceId(context)).putLong("pmUpdatedAt", now).apply();
        FocusGuardService.INSTANCE.sync(context);
    }

    public final void pomoStartBreak(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long now = System.currentTimeMillis();
        int min = pomoBreakMin(context);
        sp(context).edit().putString("pmPhase", "break").putLong("pmEnd", (((long) min) * 60000) + now).putInt("pmMin", min).putLong("pmPaused", 0L).putLong("pmStart", now).putLong("pmUpdatedAt", now).apply();
    }

    public final void pomoPause(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long end = pomoPhaseEnd(context);
        if (end == 0) {
            return;
        }
        long remain = RangesKt.coerceAtLeast(end - System.currentTimeMillis(), 0L);
        sp(context).edit().putLong("pmPaused", remain).putLong("pmEnd", 0L).putLong("pmUpdatedAt", System.currentTimeMillis()).apply();
        FocusGuardService.INSTANCE.sync(context);
    }

    public final void pomoResume(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long remain = pomoPausedMs(context);
        if (remain <= 0) {
            return;
        }
        sp(context).edit().putLong("pmEnd", System.currentTimeMillis() + remain).putLong("pmPaused", 0L).putLong("pmUpdatedAt", System.currentTimeMillis()).apply();
        FocusGuardService.INSTANCE.sync(context);
    }

    public final void pomoStop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putString("pmPhase", "idle").putLong("pmEnd", 0L).putLong("pmPaused", 0L).putInt("pmRound", 0).putLong("pmUpdatedAt", System.currentTimeMillis()).apply();
        FocusGuardService.INSTANCE.sync(context);
    }

    private final void pomoSetReady(Context context) {
        sp(context).edit().putString("pmPhase", "ready").putLong("pmEnd", 0L).putLong("pmPaused", 0L).putLong("pmUpdatedAt", System.currentTimeMillis()).apply();
    }

    public final String pomoOrigin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("pmOrigin", "");
        return string == null ? "" : string;
    }

    public final long pomoUpdatedAt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("pmUpdatedAt", 0L);
    }

    public final void applyRemotePomo(Context context, String phase, long end, int min, long paused, long start, int round, String origin, long updatedAt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(origin, "origin");
        sp(context).edit().putString("pmPhase", phase).putLong("pmEnd", end).putInt("pmMin", min).putLong("pmPaused", paused).putLong("pmStart", start).putInt("pmRound", round).putString("pmOrigin", origin).putLong("pmUpdatedAt", updatedAt).apply();
        FocusGuardService.INSTANCE.sync(context);
    }

    private final void mirrorAdvancePomodoro(Context context, String phase, long end) {
        SharedPreferences.Editor e = sp(context).edit();
        if (Intrinsics.areEqual(phase, "focus")) {
            int min = pomoBreakMin(context);
            e.putString("pmPhase", "break").putLong("pmEnd", (((long) min) * 60000) + end).putInt("pmMin", min).putLong("pmPaused", 0L);
        } else {
            e.putString("pmPhase", "ready").putLong("pmEnd", 0L).putLong("pmPaused", 0L);
        }
        e.apply();
    }

    public final void signalPhaseEnd(Context context, boolean finishedFocus, boolean breakAlreadyOver, int focusMin, int breakMin) {
        String title;
        String text;
        Vibrator defaultVibrator;
        long[] timings;
        int[] amplitudes;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                VibratorManager vm = systemService instanceof VibratorManager ? (VibratorManager) systemService : null;
                defaultVibrator = vm != null ? vm.getDefaultVibrator() : null;
            } else {
                Object systemService2 = context.getSystemService("vibrator");
                defaultVibrator = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
            }
            Vibrator vibrator = defaultVibrator;
            if (finishedFocus) {
                timings = new long[]{0, 400, 200, 400, 200, 600};
                amplitudes = new int[]{0, 255, 0, 255, 0, 255};
            } else {
                timings = new long[]{0, 300, 150, 300};
                amplitudes = new int[]{0, 255, 0, 255};
            }
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1));
            }
        } catch (Throwable th) {
        }
        try {
            NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (nm == null) {
                return;
            }
            NotificationChannel $this$signalPhaseEnd_u24lambda_u2431 = new NotificationChannel(POMO_CHANNEL_ID, "ポモドーロ終了", 4);
            $this$signalPhaseEnd_u24lambda_u2431.setSound(null, null);
            $this$signalPhaseEnd_u24lambda_u2431.enableVibration(false);
            nm.createNotificationChannel($this$signalPhaseEnd_u24lambda_u2431);
            if (finishedFocus && breakAlreadyOver) {
                title = "セット終了";
                text = "休憩も終わっています。次のセットを始められます";
            } else if (finishedFocus) {
                title = "セット終了";
                text = focusMin + "分の集中が終わりました。" + breakMin + "分の休憩をどうぞ";
            } else {
                title = "休憩おわり";
                text = "次のセットを始められます";
            }
            Intent intent = new Intent(context, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("open_pomo", true);
            Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
            PendingIntent pending = PendingIntent.getActivity(context, POMO_NOTIF_ID, intent, 201326592);
            Notification notif = new NotificationCompat.Builder(context, POMO_CHANNEL_ID).setContentTitle(title).setContentText(text).setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setPriority(1).setCategory(NotificationCompat.CATEGORY_ALARM).setSound(null).setVibrate(null).setAutoCancel(true).setContentIntent(pending).build();
            Intrinsics.checkNotNullExpressionValue(notif, "build(...)");
            NotificationManagerCompat.from(context).notify(POMO_NOTIF_ID, notif);
        } catch (Throwable th2) {
        }
    }

    public final void settlePomodoro(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (SETTLE_LOCK) {
            try {
                String phase = INSTANCE.pomoPhase(context);
                if (Intrinsics.areEqual(phase, "focus") || Intrinsics.areEqual(phase, "break")) {
                    if (INSTANCE.pomoPausedMs(context) > 0) {
                        return;
                    }
                    long end = INSTANCE.pomoPhaseEnd(context);
                    if (end == 0 || System.currentTimeMillis() < end) {
                        return;
                    }
                    String origin = INSTANCE.pomoOrigin(context);
                    if ((origin.length() > 0) && !Intrinsics.areEqual(origin, SyncStore.INSTANCE.deviceId(context))) {
                        INSTANCE.mirrorAdvancePomodoro(context, phase, end);
                        return;
                    }
                    if (Intrinsics.areEqual(phase, "focus")) {
                        int min = INSTANCE.pomoPhaseMin(context);
                        long start = INSTANCE.sp(context).getLong("pmStart", end - (((long) min) * 60000));
                        int sets = RangesKt.coerceAtLeast((int) Math.round(((double) min) / 25.0d), 1);
                        INSTANCE.addSession(context, new FocusSession(start, min, sets));
                        String today = FocusKt.focusTodayStr();
                        String string = INSTANCE.sp(context).getString("pmSetsDate", "");
                        if (string == null) {
                            string = "";
                        }
                        String prevDate = string;
                        if (Intrinsics.areEqual(prevDate, today)) {
                            i = INSTANCE.sp(context).getInt("pmSets", 0);
                        } else {
                            i = 0;
                        }
                        int prev = i;
                        INSTANCE.sp(context).edit().putString("pmSetsDate", today).putInt("pmSets", prev + sets).putInt("pmRound", (INSTANCE.pomoRoundIdx(context) + 1) % RangesKt.coerceAtLeast(INSTANCE.pomoRoundSets(context), 1)).apply();
                        if (INSTANCE.earnedEnabled(context)) {
                            INSTANCE.addEarned(context, INSTANCE.earnRateMin(context) * sets);
                        }
                        INSTANCE.pomoStartBreak(context);
                        boolean breakOver = System.currentTimeMillis() >= INSTANCE.pomoPhaseEnd(context);
                        if (breakOver) {
                            INSTANCE.pomoSetReady(context);
                        }
                        INSTANCE.signalPhaseEnd(context, true, breakOver, min, INSTANCE.pomoBreakMin(context));
                    } else {
                        INSTANCE.pomoSetReady(context);
                        INSTANCE.signalPhaseEnd(context, false, false, 0, INSTANCE.pomoPhaseMin(context));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
            }
        }
    }
}
