package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.compose.runtime.ComposerKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Sync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J&\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u0010\u001d\u001a\u00020\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0016\u0010!\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\u00182\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0#0\u0017H\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00100\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u00101\u001a\u00020*2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J \u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0010\u00104\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00105\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u00106\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0018H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010;\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00182\b\u0010<\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\tH\u0002J8\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u0018H\u0002J\u0010\u0010F\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/qnaiv/folddesktop/SyncManager;", "", "<init>", "()V", "PULL_INTERVAL_MS", "", "CHECK_INTERVAL_MS", "RESUME_THROTTLE_MS", "MAX_ATTEMPTS", "", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastCheckMs", "lastCycleMs", "tick", "", "context", "Landroid/content/Context;", "onHomeShown", "syncNow", "manual", "", "launcherValues", "", "", "applyLauncherValues", "values", "buildLocal", "Lcom/qnaiv/folddesktop/Sections;", "canonTyped", "map", "canonSettings", "s", "canonSessions", "list", "", "Lcom/qnaiv/folddesktop/FocusSession;", "canonPomo", "p", "Lcom/qnaiv/folddesktop/PomoState;", "canonHabitRules", "o", "Lorg/json/JSONObject;", "canonDone", "Lcom/qnaiv/folddesktop/HabitDone;", "canonAll", "md5", "text", "localDirty", "encodeTyped", "decodeTyped", "buildPayload", "parsePayload", "ghUrl", "ghOpen", "Ljava/net/HttpURLConnection;", "method", "ghGet", "Lcom/qnaiv/folddesktop/SyncManager$GhResult;", "ghPut", "sha", "errorText", "code", "remoteWins", "lUpd", "lBy", "rUpd", "rBy", "lCanon", "rCanon", "refreshBridges", "cycle", "GhResult", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SyncManager {
    private static final long CHECK_INTERVAL_MS = 10000;
    private static final int MAX_ATTEMPTS = 3;
    private static final long PULL_INTERVAL_MS = 180000;
    private static final long RESUME_THROTTLE_MS = 30000;
    private static volatile long lastCheckMs;
    private static volatile long lastCycleMs;
    public static final SyncManager INSTANCE = new SyncManager();
    private static final AtomicBoolean running = new AtomicBoolean(false);
    public static final int $stable = 8;

    private SyncManager() {
    }

    public final void tick(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context ctx = context.getApplicationContext();
        SyncStore syncStore = SyncStore.INSTANCE;
        Intrinsics.checkNotNull(ctx);
        if (syncStore.enabled(ctx) && !StringsKt.isBlank(SyncStore.INSTANCE.token(ctx))) {
            long now = System.currentTimeMillis();
            if (now - lastCheckMs < CHECK_INTERVAL_MS) {
                return;
            }
            lastCheckMs = now;
            boolean due = now - lastCycleMs >= PULL_INTERVAL_MS;
            if (due || localDirty(ctx)) {
                syncNow$default(this, ctx, false, 2, null);
            }
        }
    }

    public final void onHomeShown(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context ctx = context.getApplicationContext();
        SyncStore syncStore = SyncStore.INSTANCE;
        Intrinsics.checkNotNull(ctx);
        if (!syncStore.enabled(ctx) || StringsKt.isBlank(SyncStore.INSTANCE.token(ctx)) || System.currentTimeMillis() - lastCycleMs < RESUME_THROTTLE_MS) {
            return;
        }
        syncNow$default(this, ctx, false, 2, null);
    }

    public static /* synthetic */ void syncNow$default(SyncManager syncManager, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        syncManager.syncNow(context, z);
    }

    public final void syncNow(Context context, boolean manual) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Context ctx = context.getApplicationContext();
        SyncStore syncStore = SyncStore.INSTANCE;
        Intrinsics.checkNotNull(ctx);
        if (syncStore.enabled(ctx)) {
            if (StringsKt.isBlank(SyncStore.INSTANCE.token(ctx))) {
                if (manual) {
                    SyncStore.INSTANCE.prime(ctx);
                    SyncStore.INSTANCE.setStatus(ctx, null, "トークンが未設定です");
                    return;
                }
                return;
            }
            if (running.compareAndSet(false, true)) {
                SyncStore.INSTANCE.prime(ctx);
                SyncStore.INSTANCE.setSyncing(true);
                new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SyncManager.syncNow$lambda$0(ctx);
                    }
                }).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncNow$lambda$0(Context $ctx) {
        try {
            SyncManager syncManager = INSTANCE;
            Intrinsics.checkNotNull($ctx);
            syncManager.cycle($ctx);
        } catch (Throwable th) {
            try {
                SyncStore syncStore = SyncStore.INSTANCE;
                Intrinsics.checkNotNull($ctx);
                syncStore.setStatus($ctx, null, "同期エラー");
            } finally {
                lastCycleMs = System.currentTimeMillis();
                SyncStore.INSTANCE.setSyncing(false);
                running.set(false);
            }
        }
    }

    private final Map<String, Object> launcherValues(Context context) {
        SharedPreferences s = context.getSharedPreferences("launcher", 0);
        Map<String, ?> all = s.getAll();
        Map out = new LinkedHashMap();
        Intrinsics.checkNotNull(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            if (v != null) {
                if (!SyncKt.SYNC_LAUNCHER_KEYS.contains(k)) {
                    Intrinsics.checkNotNull(k);
                    if (StringsKt.startsWith$default(k, "tl_", false, 2, (Object) null)) {
                    }
                }
                out.put(k, v);
            }
        }
        return out;
    }

    private final void applyLauncherValues(Context context, Map<String, ? extends Object> values) {
        SharedPreferences s = context.getSharedPreferences("launcher", 0);
        SharedPreferences.Editor e = s.edit();
        Set set = SyncKt.SYNC_LAUNCHER_KEYS;
        Iterable $this$filter$iv = values.keySet();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (StringsKt.startsWith$default((String) element$iv$iv, "tl_", false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Set setPlus = SetsKt.plus(set, destination$iv$iv);
        Iterable $this$filter$iv2 = s.getAll().keySet();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it = (String) element$iv$iv2;
            Intrinsics.checkNotNull(it);
            if (StringsKt.startsWith$default(it, "tl_", false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Set<String> managed = SetsKt.plus(setPlus, destination$iv$iv2);
        for (String k : managed) {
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

    private final Sections buildLocal(Context context) {
        String origin;
        Sections out = new Sections();
        out.setSettingsLauncher(launcherValues(context));
        out.setSettingsFocus(FocusStore.INSTANCE.syncSettingValues(context));
        out.setSettingsUpd(SyncStore.INSTANCE.settingsUpdatedAt(context));
        out.setSettingsBy(SyncStore.INSTANCE.deviceId(context));
        out.setSessions(FocusStore.INSTANCE.loadSessions(context));
        String phase = FocusStore.INSTANCE.pomoPhase(context);
        String origin2 = FocusStore.INSTANCE.pomoOrigin(context);
        if ((origin2.length() == 0) && !Intrinsics.areEqual(phase, "idle")) {
            origin = SyncStore.INSTANCE.deviceId(context);
        } else {
            origin = origin2;
        }
        out.setPomo(new PomoState(phase, FocusStore.INSTANCE.pomoPhaseEnd(context), FocusStore.INSTANCE.pomoPhaseMin(context), FocusStore.INSTANCE.pomoPausedMs(context), FocusStore.INSTANCE.pomoStartMs(context), FocusStore.INSTANCE.pomoRoundIdx(context), origin, FocusStore.INSTANCE.pomoUpdatedAt(context)));
        out.setHabitRules(HabitStore.INSTANCE.exportRuleState(context));
        out.setHabitUpd(SyncStore.INSTANCE.habitUpdatedAt(context));
        out.setHabitBy(SyncStore.INSTANCE.deviceId(context));
        out.setHabitDone(HabitStore.INSTANCE.doneSnapshot(context));
        return out;
    }

    private final String canonTyped(Map<String, ? extends Object> map) {
        StringBuilder sb = new StringBuilder();
        for (String k : CollectionsKt.sorted(map.keySet())) {
            Object v = map.get(k);
            if (v != null) {
                sb.append(k).append('|');
                if (v instanceof String) {
                    sb.append("s|").append((String) v);
                } else if (v instanceof Boolean) {
                    sb.append("b|").append(((Boolean) v).booleanValue() ? "1" : "0");
                } else if (v instanceof Integer) {
                    sb.append("i|").append(((Number) v).intValue());
                } else if (v instanceof Long) {
                    sb.append("l|").append(((Number) v).longValue());
                } else if (v instanceof Float) {
                    sb.append("f|").append(((Number) v).floatValue());
                } else {
                    sb.append("?|").append(v.toString());
                }
                sb.append('\n');
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String canonSettings(Sections s) {
        return canonTyped(s.getSettingsLauncher()) + "§" + canonTyped(s.getSettingsFocus());
    }

    private final String canonSessions(List<FocusSession> list) {
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(list, ComparisonsKt.compareBy(new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.canonSessions$lambda$3((FocusSession) obj);
            }
        }, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.canonSessions$lambda$4((FocusSession) obj);
            }
        }, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.canonSessions$lambda$5((FocusSession) obj);
            }
        })), "\n", null, null, 0, null, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.canonSessions$lambda$6((FocusSession) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonSessions$lambda$3(FocusSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getStartMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonSessions$lambda$4(FocusSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getMinutes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonSessions$lambda$5(FocusSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getSets());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence canonSessions$lambda$6(FocusSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getStartMs() + "," + it.getMinutes() + "," + it.getSets();
    }

    private final String canonPomo(PomoState p) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(p.getPhase(), Long.valueOf(p.getEnd()), Integer.valueOf(p.getMin()), Long.valueOf(p.getPaused()), Long.valueOf(p.getStart()), Integer.valueOf(p.getRound()), p.getOrigin(), Long.valueOf(p.getUpd())), "|", null, null, 0, null, null, 62, null);
    }

    private final String canonHabitRules(JSONObject o) {
        StringBuilder sb = new StringBuilder();
        sb.append(o.optBoolean("gateOn", false) ? "1" : "0");
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"exercises", "rules", "targetCats", "appOverride"})) {
            sb.append('|');
            sb.append(o.isNull(k) ? "∅" : o.optString(k, ""));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String canonDone(Map<String, ? extends List<HabitDone>> map) {
        StringBuilder sb = new StringBuilder();
        for (String date : CollectionsKt.sorted(map.keySet())) {
            List<HabitDone> listEmptyList = map.get(date);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<HabitDone> entries = CollectionsKt.sortedWith(listEmptyList, ComparisonsKt.compareBy(new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SyncManager.canonDone$lambda$7((HabitDone) obj);
                }
            }, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SyncManager.canonDone$lambda$8((HabitDone) obj);
                }
            }, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SyncManager.canonDone$lambda$9((HabitDone) obj);
                }
            }));
            for (HabitDone d : entries) {
                sb.append(date).append('|').append(d.getExerciseId()).append('|').append(d.getAt()).append('|').append(d.getVia()).append('\n');
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonDone$lambda$7(HabitDone it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExerciseId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonDone$lambda$8(HabitDone it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable canonDone$lambda$9(HabitDone it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVia();
    }

    private final String canonAll(Sections s) {
        return canonSettings(s) + "§" + s.getSettingsUpd() + "§" + canonSessions(s.getSessions()) + "§" + canonPomo(s.getPomo()) + "§" + canonHabitRules(s.getHabitRules()) + "§" + s.getHabitUpd() + "§" + canonDone(s.getHabitDone());
    }

    private final String md5(String text) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qnaiv.folddesktop.SyncManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncManager.md5$lambda$10(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence md5$lambda$10(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final boolean localDirty(Context context) {
        Sections local = buildLocal(context);
        return (Intrinsics.areEqual(md5(canonSettings(local)), SyncStore.INSTANCE.syncedHash(context, "settings")) && Intrinsics.areEqual(md5(canonSessions(local.getSessions())), SyncStore.INSTANCE.syncedHash(context, "records")) && Intrinsics.areEqual(md5(canonPomo(local.getPomo())), SyncStore.INSTANCE.syncedHash(context, "pomo")) && Intrinsics.areEqual(md5(canonHabitRules(local.getHabitRules())), SyncStore.INSTANCE.syncedHash(context, "habitRules")) && Intrinsics.areEqual(md5(canonDone(local.getHabitDone())), SyncStore.INSTANCE.syncedHash(context, "habitDone"))) ? false : true;
    }

    private final JSONObject encodeTyped(Map<String, ? extends Object> map) throws JSONException {
        JSONObject o = new JSONObject();
        for (String k : CollectionsKt.sorted(map.keySet())) {
            Object v = map.get(k);
            if (v != null) {
                JSONObject w = new JSONObject();
                if (v instanceof String) {
                    w.put("t", "s");
                    w.put("v", v);
                } else if (v instanceof Boolean) {
                    w.put("t", "b");
                    w.put("v", ((Boolean) v).booleanValue());
                } else if (v instanceof Integer) {
                    w.put("t", "i");
                    w.put("v", ((Number) v).intValue());
                } else if (v instanceof Long) {
                    w.put("t", "l");
                    w.put("v", ((Number) v).longValue());
                } else if (v instanceof Float) {
                    w.put("t", "f");
                    w.put("v", ((Number) v).floatValue());
                }
                o.put(k, w);
            }
        }
        return o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    private final Map<String, Object> decodeTyped(JSONObject o) {
        Object objValueOf;
        if (o == null) {
            return MapsKt.emptyMap();
        }
        Map out = new LinkedHashMap();
        Iterator<String> itKeys = o.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            JSONObject w = o.optJSONObject(k);
            if (w != null) {
                String strOptString = w.optString("t", "");
                if (strOptString != null) {
                    switch (strOptString) {
                        case "b":
                            objValueOf = Boolean.valueOf(w.optBoolean("v", false));
                            break;
                        case "f":
                            objValueOf = Float.valueOf((float) w.optDouble("v", 0.0d));
                            break;
                        case "i":
                            objValueOf = Integer.valueOf(w.optInt("v", 0));
                            break;
                        case "l":
                            objValueOf = Long.valueOf(w.optLong("v", 0L));
                            break;
                        case "s":
                            objValueOf = w.optString("v", "");
                            break;
                        default:
                            objValueOf = null;
                            break;
                    }
                } else {
                    objValueOf = null;
                }
                out.put(k, objValueOf);
            }
        }
        return out;
    }

    private final String buildPayload(Sections s) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject st = new JSONObject();
        st.put("upd", s.getSettingsUpd());
        st.put("by", s.getSettingsBy());
        st.put("launcher", encodeTyped(s.getSettingsLauncher()));
        st.put(HomeBlocks.FOCUS, encodeTyped(s.getSettingsFocus()));
        jSONObject.put("settings", st);
        JSONArray rec = new JSONArray();
        Iterable $this$sortedBy$iv = s.getSessions();
        Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.SyncManager$buildPayload$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FocusSession it = (FocusSession) t;
                FocusSession it2 = (FocusSession) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
            }
        });
        for (Object element$iv : $this$forEach$iv) {
            FocusSession it = (FocusSession) element$iv;
            rec.put(new JSONObject().put("t", it.getStartMs()).put("m", it.getMinutes()).put("s", it.getSets()));
        }
        jSONObject.put("records", rec);
        JSONObject p = new JSONObject();
        p.put("phase", s.getPomo().getPhase());
        p.put("end", s.getPomo().getEnd());
        p.put("min", s.getPomo().getMin());
        p.put("paused", s.getPomo().getPaused());
        p.put("start", s.getPomo().getStart());
        p.put("round", s.getPomo().getRound());
        p.put("origin", s.getPomo().getOrigin());
        p.put("upd", s.getPomo().getUpd());
        jSONObject.put("pomo", p);
        JSONObject hr = new JSONObject();
        hr.put("upd", s.getHabitUpd());
        hr.put("by", s.getHabitBy());
        hr.put("state", s.getHabitRules());
        jSONObject.put("habitRules", hr);
        JSONObject hd = new JSONObject();
        Iterator it2 = CollectionsKt.sorted(s.getHabitDone().keySet()).iterator();
        while (it2.hasNext()) {
            String date = (String) it2.next();
            JSONArray arr = new JSONArray();
            Iterable iterableEmptyList = (List) s.getHabitDone().get(date);
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$sortedBy$iv2 = iterableEmptyList;
            Iterable $this$forEach$iv2 = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.qnaiv.folddesktop.SyncManager$buildPayload$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    HabitDone it3 = (HabitDone) t;
                    HabitDone it4 = (HabitDone) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it3.getAt()), Long.valueOf(it4.getAt()));
                }
            });
            for (Object element$iv2 : $this$forEach$iv2) {
                HabitDone it3 = (HabitDone) element$iv2;
                arr.put(new JSONObject().put("e", it3.getExerciseId()).put("at", it3.getAt()).put("via", it3.getVia()));
                p = p;
                st = st;
                rec = rec;
                it2 = it2;
            }
            hd.put(date, arr);
            rec = rec;
        }
        jSONObject.put("habitDone", hd);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final Sections parsePayload(String text) throws JSONException {
        Sections out = new Sections();
        JSONObject root = new JSONObject(text);
        JSONObject st = root.optJSONObject("settings");
        if (st != null) {
            out.setSettingsUpd(st.optLong("upd", 0L));
            out.setSettingsBy(st.optString("by", ""));
            out.setSettingsLauncher(INSTANCE.decodeTyped(st.optJSONObject("launcher")));
            out.setSettingsFocus(INSTANCE.decodeTyped(st.optJSONObject(HomeBlocks.FOCUS)));
        }
        JSONArray rec = root.optJSONArray("records");
        if (rec != null) {
            Iterable list = (List) new ArrayList();
            int i = 0;
            int length = rec.length();
            while (i < length) {
                JSONObject o = rec.getJSONObject(i);
                ((Collection) list).add(new FocusSession(o.getLong("t"), o.getInt("m"), o.getInt("s")));
                i++;
                rec = rec;
            }
            Iterable $this$sortedBy$iv = list;
            out.setSessions(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.SyncManager$parsePayload$lambda$17$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    FocusSession it = (FocusSession) t;
                    FocusSession it2 = (FocusSession) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
                }
            }));
        }
        JSONObject p = root.optJSONObject("pomo");
        int i2 = 0;
        if (p != null) {
            String strOptString = p.optString("phase", "idle");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            long jOptLong = p.optLong("end", 0L);
            int iOptInt = p.optInt("min", 0);
            long jOptLong2 = p.optLong("paused", 0L);
            long jOptLong3 = p.optLong("start", 0L);
            int iOptInt2 = p.optInt("round", 0);
            String strOptString2 = p.optString("origin", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            out.setPomo(new PomoState(strOptString, jOptLong, iOptInt, jOptLong2, jOptLong3, iOptInt2, strOptString2, p.optLong("upd", 0L)));
        }
        JSONObject hr = root.optJSONObject("habitRules");
        if (hr != null) {
            out.setHabitUpd(hr.optLong("upd", 0L));
            out.setHabitBy(hr.optString("by", ""));
            JSONObject jSONObjectOptJSONObject = hr.optJSONObject("state");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            out.setHabitRules(jSONObjectOptJSONObject);
        }
        JSONObject hd = root.optJSONObject("habitDone");
        if (hd != null) {
            int i3 = 0;
            Map map = new LinkedHashMap();
            Iterator<String> itKeys = hd.keys();
            while (itKeys.hasNext()) {
                String date = itKeys.next();
                JSONArray arr = hd.getJSONArray(date);
                Iterable $this$map$iv = RangesKt.until(i2, arr.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    JSONObject root2 = root;
                    JSONObject d = arr.getJSONObject(item$iv$iv);
                    String string = d.getString("e");
                    int i4 = i3;
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONArray arr2 = arr;
                    long j = d.getLong("at");
                    String strOptString3 = d.optString("via", "check");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    destination$iv$iv.add(new HabitDone(string, j, strOptString3));
                    root = root2;
                    hd = hd;
                    i3 = i4;
                    arr = arr2;
                    $this$map$iv = $this$map$iv;
                    itKeys = itKeys;
                }
                map.put(date, (List) destination$iv$iv);
                root = root;
                i2 = 0;
            }
            out.setHabitDone(map);
        }
        return out;
    }

    /* JADX INFO: compiled from: Sync.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/qnaiv/folddesktop/SyncManager$GhResult;", "", "code", "", "sha", "", "text", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getSha", "()Ljava/lang/String;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class GhResult {
        private final int code;
        private final String sha;
        private final String text;

        public static /* synthetic */ GhResult copy$default(GhResult ghResult, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = ghResult.code;
            }
            if ((i2 & 2) != 0) {
                str = ghResult.sha;
            }
            if ((i2 & 4) != 0) {
                str2 = ghResult.text;
            }
            return ghResult.copy(i, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSha() {
            return this.sha;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final GhResult copy(int code, String sha, String text) {
            return new GhResult(code, sha, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GhResult)) {
                return false;
            }
            GhResult ghResult = (GhResult) other;
            return this.code == ghResult.code && Intrinsics.areEqual(this.sha, ghResult.sha) && Intrinsics.areEqual(this.text, ghResult.text);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + (this.sha == null ? 0 : this.sha.hashCode())) * 31) + (this.text != null ? this.text.hashCode() : 0);
        }

        public String toString() {
            return "GhResult(code=" + this.code + ", sha=" + this.sha + ", text=" + this.text + ")";
        }

        public GhResult(int code, String sha, String text) {
            this.code = code;
            this.sha = sha;
            this.text = text;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getSha() {
            return this.sha;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final String ghUrl(Context context) {
        return "https://api.github.com/repos/" + SyncStore.INSTANCE.repo(context) + "/contents/sync.json";
    }

    private final HttpURLConnection ghOpen(Context context, String method) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(ghUrl(context)).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setRequestMethod(method);
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(30000);
        conn.setRequestProperty("Authorization", "Bearer " + SyncStore.INSTANCE.token(context));
        conn.setRequestProperty("Accept", "application/vnd.github+json");
        conn.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
        conn.setRequestProperty("User-Agent", "FoldDesktop-Sync");
        return conn;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final GhResult ghGet(Context context) {
        GhResult ghResult;
        HttpURLConnection conn = null;
        try {
            conn = ghOpen(context, "GET");
            int code = conn.getResponseCode();
            if (code != 200) {
                ghResult = new GhResult(code, null, null);
            } else {
                InputStream inputStream = conn.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String body = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JSONObject o = new JSONObject(body);
                    String string = o.getString("content");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String b64 = StringsKt.replace$default(StringsKt.replace$default(string, "\n", "", false, 4, (Object) null), " ", "", false, 4, (Object) null);
                    byte[] bArrDecode = Base64.decode(b64, 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    String text = new String(bArrDecode, Charsets.UTF_8);
                    ghResult = new GhResult(ComposerKt.invocationKey, o.getString("sha"), text);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (conn != null) {
                conn.disconnect();
                return ghResult;
            }
            return ghResult;
        } catch (Throwable th3) {
            try {
                return new GhResult(-1, null, null);
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }
    }

    private final int ghPut(Context context, String text, String sha) {
        HttpURLConnection conn = null;
        try {
            conn = ghOpen(context, "PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            JSONObject body = new JSONObject();
            body.put("message", "sync: " + SyncStore.INSTANCE.deviceName(context));
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            body.put("content", Base64.encodeToString(bytes, 2));
            if (sha != null) {
                body.put("sha", sha);
            }
            OutputStream outputStream = conn.getOutputStream();
            try {
                OutputStream it = outputStream;
                String string = body.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byte[] bytes2 = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                it.write(bytes2);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                int responseCode = conn.getResponseCode();
                if (conn != null) {
                    conn.disconnect();
                    return responseCode;
                }
                return responseCode;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (conn != null) {
                conn.disconnect();
            }
            return -1;
        }
    }

    private final String errorText(int code) {
        switch (code) {
            case -1:
                return "ネットワークエラー";
            case 401:
            case 403:
                return "認証エラー（" + code + "）トークンを確認してください";
            case 404:
                return "リポジトリが見つかりません（404）";
            default:
                return "同期エラー（HTTP " + code + "）";
        }
    }

    private final boolean remoteWins(long lUpd, String lBy, long rUpd, String rBy, String lCanon, String rCanon) {
        if (rUpd != lUpd) {
            return rUpd > lUpd;
        }
        return !Intrinsics.areEqual(lCanon, rCanon) && rBy.compareTo(lBy) > 0;
    }

    private final void refreshBridges(Context context) {
        try {
            ThemeKt.loadColorTheme(context);
        } catch (Throwable th) {
        }
        try {
            HomeDisplay.INSTANCE.reload(context);
        } catch (Throwable th2) {
        }
        try {
            IconStyle.INSTANCE.reload(context);
        } catch (Throwable th3) {
        }
        try {
            HabitStore.INSTANCE.reloadHomeFace(context);
        } catch (Throwable th4) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cycle(Context context) throws JSONException {
        Sections remote;
        String remoteCanon;
        boolean adoptedSettings;
        String remoteCanon2;
        Sections local;
        Object answer$iv;
        Object answer$iv2;
        Context context2 = context;
        int attempt = 0;
        while (true) {
            boolean z = true;
            int attempt2 = attempt + 1;
            GhResult got = ghGet(context);
            if (got.getCode() != 200 && got.getCode() != 404) {
                SyncStore.INSTANCE.setStatus(context2, null, errorText(got.getCode()));
                return;
            }
            if (got.getCode() != 404 && got.getText() != null) {
                try {
                    remote = parsePayload(got.getText());
                    remoteCanon = canonAll(remote);
                } catch (Throwable th) {
                    SyncStore.INSTANCE.setStatus(context2, null, "同期データを読めませんでした");
                    return;
                }
            } else {
                remote = new Sections();
                remoteCanon = canonAll(remote);
            }
            long now = System.currentTimeMillis();
            Sections local2 = buildLocal(context);
            boolean adoptedHabit = false;
            if (!Intrinsics.areEqual(md5(canonSettings(local2)), SyncStore.INSTANCE.syncedHash(context2, "settings"))) {
                local2.setSettingsUpd(Math.max(local2.getSettingsUpd(), now));
                SyncStore.INSTANCE.setSettingsUpdatedAt(context2, local2.getSettingsUpd());
            }
            if (!Intrinsics.areEqual(md5(canonHabitRules(local2.getHabitRules())), SyncStore.INSTANCE.syncedHash(context2, "habitRules"))) {
                local2.setHabitUpd(Math.max(local2.getHabitUpd(), now));
                SyncStore.INSTANCE.setHabitUpdatedAt(context2, local2.getHabitUpd());
            }
            if (remoteWins(local2.getSettingsUpd(), local2.getSettingsBy(), remote.getSettingsUpd(), remote.getSettingsBy(), canonSettings(local2), canonSettings(remote))) {
                applyLauncherValues(context2, remote.getSettingsLauncher());
                FocusStore.INSTANCE.applySyncSettings(context2, remote.getSettingsFocus());
                local2.setSettingsLauncher(remote.getSettingsLauncher());
                local2.setSettingsFocus(remote.getSettingsFocus());
                local2.setSettingsUpd(remote.getSettingsUpd());
                local2.setSettingsBy(remote.getSettingsBy());
                SyncStore.INSTANCE.setSettingsUpdatedAt(context2, remote.getSettingsUpd());
                adoptedSettings = true;
            } else {
                adoptedSettings = false;
            }
            Iterable $this$sortedBy$iv = CollectionsKt.distinct(CollectionsKt.plus((Collection) local2.getSessions(), (Iterable) remote.getSessions()));
            List<FocusSession> listSortedWith = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.SyncManager$cycle$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    FocusSession it = (FocusSession) t;
                    FocusSession it2 = (FocusSession) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
                }
            });
            if (!Intrinsics.areEqual(canonSessions(listSortedWith), canonSessions(local2.getSessions()))) {
                FocusStore.INSTANCE.replaceSessions(context2, listSortedWith);
                local2.setSessions(listSortedWith);
            } else {
                local2.setSessions(listSortedWith);
            }
            if (!remoteWins(local2.getPomo().getUpd(), local2.getPomo().getOrigin(), remote.getPomo().getUpd(), remote.getPomo().getOrigin(), canonPomo(local2.getPomo()), canonPomo(remote.getPomo()))) {
                remoteCanon2 = remoteCanon;
                local = local2;
            } else {
                PomoState rp = remote.getPomo();
                remoteCanon2 = remoteCanon;
                local = local2;
                FocusStore.INSTANCE.applyRemotePomo(context, rp.getPhase(), rp.getEnd(), rp.getMin(), rp.getPaused(), rp.getStart(), rp.getRound(), rp.getOrigin(), rp.getUpd());
                local.setPomo(rp);
            }
            long habitUpd = local.getHabitUpd();
            String habitBy = local.getHabitBy();
            long habitUpd2 = remote.getHabitUpd();
            String habitBy2 = remote.getHabitBy();
            String remoteCanon3 = canonHabitRules(local.getHabitRules());
            Context context3 = context2;
            Sections local3 = local;
            String remoteCanon4 = remoteCanon2;
            if (remoteWins(habitUpd, habitBy, habitUpd2, habitBy2, remoteCanon3, canonHabitRules(remote.getHabitRules()))) {
                HabitStore.INSTANCE.importRuleState(context3, remote.getHabitRules());
                local3.setHabitRules(remote.getHabitRules());
                local3.setHabitUpd(remote.getHabitUpd());
                local3.setHabitBy(remote.getHabitBy());
                SyncStore.INSTANCE.setHabitUpdatedAt(context3, remote.getHabitUpd());
                adoptedHabit = true;
            }
            Map mergedDone = new LinkedHashMap();
            for (Map.Entry<String, List<HabitDone>> entry : local3.getHabitDone().entrySet()) {
                String date = entry.getKey();
                Iterable iterable = (List) entry.getValue();
                Object value$iv = mergedDone.get(date);
                if (value$iv == null) {
                    answer$iv2 = new LinkedHashMap();
                    mergedDone.put(date, answer$iv2);
                } else {
                    answer$iv2 = value$iv;
                }
                Map m = (Map) answer$iv2;
                Iterable $this$forEach$iv = iterable;
                for (Object element$iv : $this$forEach$iv) {
                    HabitDone it = (HabitDone) element$iv;
                    m.put(it.getExerciseId(), it);
                }
            }
            for (Map.Entry<String, List<HabitDone>> entry2 : remote.getHabitDone().entrySet()) {
                String date2 = entry2.getKey();
                Iterable iterable2 = (List) entry2.getValue();
                Object value$iv2 = mergedDone.get(date2);
                if (value$iv2 == null) {
                    answer$iv = new LinkedHashMap();
                    mergedDone.put(date2, answer$iv);
                } else {
                    answer$iv = value$iv2;
                }
                Map m2 = (Map) answer$iv;
                Iterable $this$forEach$iv2 = iterable2;
                for (Object element$iv2 : $this$forEach$iv2) {
                    HabitDone d = (HabitDone) element$iv2;
                    Sections remote2 = remote;
                    HabitDone cur = (HabitDone) m2.get(d.getExerciseId());
                    if (cur == null || d.getAt() > cur.getAt()) {
                        m2.put(d.getExerciseId(), d);
                    }
                    remote = remote2;
                }
            }
            Map $this$mapValues$iv = mergedDone;
            Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                Map $this$mapValues$iv2 = $this$mapValues$iv;
                Iterable $this$sortedBy$iv2 = ((Map) ((Map.Entry) element$iv$iv$iv).getValue()).values();
                destination$iv$iv.put(key, CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.qnaiv.folddesktop.SyncManager$cycle$lambda$30$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        HabitDone it2 = (HabitDone) t;
                        HabitDone it3 = (HabitDone) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(it2.getAt()), Long.valueOf(it3.getAt()));
                    }
                }));
                $this$mapValues$iv = $this$mapValues$iv2;
                mergedDone = mergedDone;
            }
            if (!Intrinsics.areEqual(canonDone(destination$iv$iv), canonDone(local3.getHabitDone()))) {
                HabitStore.INSTANCE.saveDoneMap(context3, destination$iv$iv);
            }
            local3.setHabitDone(destination$iv$iv);
            if (adoptedSettings) {
                refreshBridges(context);
            }
            if (adoptedSettings || adoptedHabit) {
                FocusGuardService.INSTANCE.sync(context3);
            }
            if (!Intrinsics.areEqual(canonAll(local3), remoteCanon4)) {
                int code = ghPut(context3, buildPayload(local3), got.getSha());
                switch (code) {
                    case 409:
                    case 422:
                        if (attempt2 < 3) {
                            attempt = attempt2;
                            context2 = context3;
                        } else {
                            SyncStore.INSTANCE.setStatus(context3, null, "競合が続いています");
                            return;
                        }
                        break;
                    default:
                        if (200 > code || code >= 300) {
                            z = false;
                        }
                        if (!z) {
                            SyncStore.INSTANCE.setStatus(context3, null, errorText(code));
                            return;
                        }
                        break;
                }
            }
            SyncStore.INSTANCE.setSyncedHash(context3, "settings", md5(canonSettings(local3)));
            SyncStore.INSTANCE.setSyncedHash(context3, "records", md5(canonSessions(local3.getSessions())));
            SyncStore.INSTANCE.setSyncedHash(context3, "pomo", md5(canonPomo(local3.getPomo())));
            SyncStore.INSTANCE.setSyncedHash(context3, "habitRules", md5(canonHabitRules(local3.getHabitRules())));
            SyncStore.INSTANCE.setSyncedHash(context3, "habitDone", md5(canonDone(local3.getHabitDone())));
            SyncStore.INSTANCE.setStatus(context3, Long.valueOf(System.currentTimeMillis()), null);
            return;
        }
    }
}
