package com.qnaiv.folddesktop;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WindowState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005J \u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u001b0\f2\u0006\u0010%\u001a\u00020&J\u0010\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020&H\u0002J\u0010\u0010-\u001a\u00020$2\u0006\u0010,\u001a\u00020&H\u0002J\u000e\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\b\u0010/\u001a\u00020\tH\u0002J\u0018\u00100\u001a\u00020$2\u0006\u0010,\u001a\u00020&2\u0006\u00101\u001a\u00020\u000fH\u0002J\u0018\u00102\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0010\u00104\u001a\u00020$2\u0006\u0010,\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u001b0\u00190\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/qnaiv/folddesktop/WindowState;", "", "<init>", "()V", "KEY_RECORDS", "", "MAX_RECORDS", "", "OPEN_RECENT_MS", "", "EVENT_ACTIVITY_DESTROYED", "records", "", "Lcom/qnaiv/folddesktop/WindowState$LaunchRec;", "recordsLoaded", "", "fgInitStarted", "fgInited", "lastQueryMs", "lastRefreshMs", "value", "foregroundPkg", "getForegroundPkg", "()Ljava/lang/String;", "lastFgMs", "", "classState", "Lkotlin/Pair;", "lastDestroyedMs", "dismissedAt", "homeInFront", "getHomeInFront", "()Z", "openPkgsCache", "openPkgs", "forgetRecord", "", "context", "Landroid/content/Context;", "pkg", "isDismissed", "recordLaunch", "recentLaunches", "ensureRecordsLoaded", "ctx", "saveRecords", "refresh", "bootMs", "pollEvents", "initial", "isInstalled", "isEnded", "derive", "LaunchRec", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WindowState {
    private static final int EVENT_ACTIVITY_DESTROYED = 24;
    private static final String KEY_RECORDS = "launchRecords";
    private static final int MAX_RECORDS = 40;
    private static final long OPEN_RECENT_MS = 1800000;
    private static volatile boolean fgInitStarted;
    private static volatile boolean fgInited;
    private static volatile String foregroundPkg;
    private static volatile boolean homeInFront;
    private static volatile long lastQueryMs;
    private static volatile long lastRefreshMs;
    private static volatile boolean recordsLoaded;
    public static final WindowState INSTANCE = new WindowState();
    private static volatile List<LaunchRec> records = CollectionsKt.emptyList();
    private static volatile Map<String, Long> lastFgMs = MapsKt.emptyMap();
    private static volatile Map<String, ? extends Map<String, Pair<Integer, Long>>> classState = MapsKt.emptyMap();
    private static volatile Map<String, Long> lastDestroyedMs = MapsKt.emptyMap();
    private static volatile Map<String, Long> dismissedAt = MapsKt.emptyMap();
    private static volatile List<String> openPkgsCache = CollectionsKt.emptyList();
    public static final int $stable = 8;

    private WindowState() {
    }

    /* JADX INFO: compiled from: WindowState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0012\u001a\u00020\u0013H×\u0001J\t\u0010\u0014\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/qnaiv/folddesktop/WindowState$LaunchRec;", "", "pkg", "", "timeMs", "", "<init>", "(Ljava/lang/String;J)V", "getPkg", "()Ljava/lang/String;", "getTimeMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LaunchRec {
        public static final int $stable = 0;
        private final String pkg;
        private final long timeMs;

        public static /* synthetic */ LaunchRec copy$default(LaunchRec launchRec, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = launchRec.pkg;
            }
            if ((i & 2) != 0) {
                j = launchRec.timeMs;
            }
            return launchRec.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimeMs() {
            return this.timeMs;
        }

        public final LaunchRec copy(String pkg, long timeMs) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            return new LaunchRec(pkg, timeMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LaunchRec)) {
                return false;
            }
            LaunchRec launchRec = (LaunchRec) other;
            return Intrinsics.areEqual(this.pkg, launchRec.pkg) && this.timeMs == launchRec.timeMs;
        }

        public int hashCode() {
            return (this.pkg.hashCode() * 31) + Long.hashCode(this.timeMs);
        }

        public String toString() {
            return "LaunchRec(pkg=" + this.pkg + ", timeMs=" + this.timeMs + ")";
        }

        public LaunchRec(String pkg, long timeMs) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            this.pkg = pkg;
            this.timeMs = timeMs;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final long getTimeMs() {
            return this.timeMs;
        }
    }

    public final String getForegroundPkg() {
        return foregroundPkg;
    }

    public final boolean getHomeInFront() {
        return homeInFront;
    }

    public final List<String> openPkgs() {
        return openPkgsCache;
    }

    public final void forgetRecord(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            ensureRecordsLoaded(ctx);
            Iterable $this$filter$iv = records;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                LaunchRec it = (LaunchRec) element$iv$iv;
                if (!Intrinsics.areEqual(it.getPkg(), pkg)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            records = (List) destination$iv$iv;
            saveRecords(ctx);
            dismissedAt = MapsKt.plus(dismissedAt, TuplesKt.to(pkg, Long.valueOf(System.currentTimeMillis())));
            Iterable $this$filter$iv2 = openPkgsCache;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                String it2 = (String) element$iv$iv2;
                if (!Intrinsics.areEqual(it2, pkg)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            openPkgsCache = (List) destination$iv$iv2;
            derive(ctx);
        } catch (Throwable th) {
        }
    }

    public final boolean isDismissed(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return dismissedAt.containsKey(pkg);
    }

    public final void recordLaunch(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            if (Intrinsics.areEqual(pkg, context.getPackageName())) {
                return;
            }
            Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            ensureRecordsLoaded(ctx);
            long now = System.currentTimeMillis();
            dismissedAt = MapsKt.minus(dismissedAt, pkg);
            List listListOf = CollectionsKt.listOf(new LaunchRec(pkg, now));
            Iterable $this$filter$iv = records;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                LaunchRec it = (LaunchRec) element$iv$iv;
                if (!Intrinsics.areEqual(it.getPkg(), pkg)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            records = CollectionsKt.take(CollectionsKt.plus((Collection) listListOf, destination$iv$iv), 40);
            saveRecords(ctx);
            List listListOf2 = CollectionsKt.listOf(pkg);
            Iterable $this$filter$iv2 = openPkgsCache;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                String it2 = (String) element$iv$iv2;
                if (!Intrinsics.areEqual(it2, pkg)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            openPkgsCache = CollectionsKt.plus((Collection) listListOf2, destination$iv$iv2);
        } catch (Throwable th) {
        }
    }

    public final List<Pair<String, Long>> recentLaunches(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            ensureRecordsLoaded(ctx);
            long boot = bootMs();
            Iterable $this$filter$iv = records;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                LaunchRec it = (LaunchRec) element$iv$iv;
                if (it.getTimeMs() >= boot) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                LaunchRec rec = (LaunchRec) item$iv$iv;
                String pkg = rec.getPkg();
                Context ctx2 = ctx;
                long timeMs = rec.getTimeMs();
                long boot2 = boot;
                Long l = lastFgMs.get(rec.getPkg());
                destination$iv$iv2.add(TuplesKt.to(pkg, Long.valueOf(Math.max(timeMs, l != null ? l.longValue() : 0L))));
                ctx = ctx2;
                boot = boot2;
            }
            Iterable $this$sortedByDescending$iv = (List) destination$iv$iv2;
            return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.qnaiv.folddesktop.WindowState$recentLaunches$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Pair it2 = (Pair) t2;
                    Long l2 = (Long) it2.getSecond();
                    Pair it3 = (Pair) t;
                    return ComparisonsKt.compareValues(l2, (Long) it3.getSecond());
                }
            });
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    private final void ensureRecordsLoaded(Context ctx) {
        if (recordsLoaded) {
            return;
        }
        recordsLoaded = true;
        try {
            String raw = Prefs.getString$default(new Prefs(ctx), KEY_RECORDS, null, 2, null);
            if (raw == null) {
                return;
            }
            JSONArray arr = new JSONArray(raw);
            List out = new ArrayList();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.getJSONObject(i);
                String string = o.getString("p");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                out.add(new LaunchRec(string, o.getLong("t")));
            }
            records = out;
        } catch (Throwable th) {
        }
    }

    private final void saveRecords(Context ctx) {
        try {
            JSONArray arr = new JSONArray();
            for (LaunchRec rec : records) {
                arr.put(new JSONObject().put("p", rec.getPkg()).put("t", rec.getTimeMs()));
            }
            Prefs prefs = new Prefs(ctx);
            String string = arr.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            prefs.putString(KEY_RECORDS, string);
        } catch (Throwable th) {
        }
    }

    public final void refresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            final Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            ensureRecordsLoaded(ctx);
            if (!fgInited) {
                if (!fgInitStarted) {
                    fgInitStarted = true;
                    new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.WindowState$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WindowState.refresh$lambda$7(ctx);
                        }
                    }).start();
                }
                derive(ctx);
                return;
            }
            long now = System.currentTimeMillis();
            if (now - lastRefreshMs < 400) {
                return;
            }
            lastRefreshMs = now;
            pollEvents(ctx, false);
            derive(ctx);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$7(Context $ctx) {
        try {
            WindowState windowState = INSTANCE;
            Intrinsics.checkNotNull($ctx);
            windowState.pollEvents($ctx, true);
        } catch (Throwable th) {
        }
        fgInited = true;
        try {
            WindowState windowState2 = INSTANCE;
            Intrinsics.checkNotNull($ctx);
            windowState2.derive($ctx);
        } catch (Throwable th2) {
        }
    }

    private final long bootMs() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    private final void pollEvents(Context ctx, boolean initial) {
        long begin;
        String pkg;
        Long prev;
        Object answer$iv;
        if (MainActivityKt.hasUsageAccess(ctx)) {
            Object systemService = ctx.getSystemService("usagestats");
            Long lValueOf = null;
            UsageStatsManager usm = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
            if (usm == null) {
                return;
            }
            long now = System.currentTimeMillis();
            if (!initial && lastQueryMs > 0) {
                begin = lastQueryMs;
            } else if (records.isEmpty()) {
                begin = now - 3600000;
            } else {
                long jBootMs = bootMs();
                Iterator<T> it = records.iterator();
                if (it.hasNext()) {
                    LaunchRec it2 = (LaunchRec) it.next();
                    lValueOf = Long.valueOf(it2.getTimeMs());
                    while (it.hasNext()) {
                        LaunchRec it3 = (LaunchRec) it.next();
                        Long lValueOf2 = Long.valueOf(it3.getTimeMs());
                        if (lValueOf.compareTo(lValueOf2) > 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                }
                Long l = lValueOf;
                begin = Math.max(jBootMs, (l != null ? l.longValue() : now) - ((long) 10000));
            }
            UsageEvents events = usm.queryEvents(begin, now);
            UsageEvents.Event ev = new UsageEvents.Event();
            String fg = foregroundPkg;
            Map<String, Long> mutableMap = MapsKt.toMutableMap(lastFgMs);
            Map<String, ? extends Map<String, Pair<Integer, Long>>> mutableMap2 = MapsKt.toMutableMap(classState);
            Map clsTouched = new HashMap();
            Map<String, Long> mutableMap3 = MapsKt.toMutableMap(lastDestroyedMs);
            Map<String, Long> mutableMap4 = MapsKt.toMutableMap(dismissedAt);
            long maxTs = lastQueryMs;
            while (events.hasNextEvent()) {
                events.getNextEvent(ev);
                if (ev.getTimeStamp() > maxTs) {
                    maxTs = ev.getTimeStamp();
                }
                String pkg2 = ev.getPackageName();
                if (pkg2 != null) {
                    int type = ev.getEventType();
                    if (type == 1) {
                        pkg = pkg2;
                        mutableMap.put(pkg, Long.valueOf(ev.getTimeStamp()));
                        Long dis = mutableMap4.get(pkg);
                        if (dis != null && ev.getTimeStamp() > dis.longValue()) {
                            mutableMap4.remove(pkg);
                        }
                        fg = pkg2;
                    } else {
                        pkg = pkg2;
                    }
                    switch (type) {
                        case 1:
                        case 2:
                        case 23:
                        case 24:
                            String className = ev.getClassName();
                            if (className == null) {
                                begin = begin;
                            } else {
                                Map $this$getOrPut$iv = clsTouched;
                                Object value$iv = $this$getOrPut$iv.get(pkg);
                                if (value$iv == null) {
                                    Map<String, Pair<Integer, Long>> mapEmptyMap = mutableMap2.get(pkg);
                                    if (mapEmptyMap == null) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                    answer$iv = MapsKt.toMutableMap(mapEmptyMap);
                                    $this$getOrPut$iv.put(pkg, answer$iv);
                                } else {
                                    answer$iv = value$iv;
                                }
                                Map inner = (Map) answer$iv;
                                inner.put(className, TuplesKt.to(Integer.valueOf(type), Long.valueOf(ev.getTimeStamp())));
                            }
                            if (type == 24 && ((prev = mutableMap3.get(pkg)) == null || ev.getTimeStamp() > prev.longValue())) {
                                mutableMap3.put(pkg, Long.valueOf(ev.getTimeStamp()));
                            }
                            break;
                        default:
                            begin = begin;
                            break;
                    }
                    usm = usm;
                    begin = begin;
                }
            }
            for (Map.Entry entry : clsTouched.entrySet()) {
                String pkg3 = (String) entry.getKey();
                Map inner2 = (Map) entry.getValue();
                mutableMap2.put(pkg3, inner2);
            }
            foregroundPkg = fg;
            lastFgMs = mutableMap;
            classState = mutableMap2;
            lastDestroyedMs = mutableMap3;
            dismissedAt = mutableMap4;
            if (maxTs > 0) {
                lastQueryMs = maxTs;
            }
        }
    }

    private final boolean isInstalled(Context ctx, String pkg) {
        try {
            ctx.getPackageManager().getPackageInfo(pkg, 0);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    private final boolean isEnded(String pkg) {
        Long l = lastDestroyedMs.get(pkg);
        if (l == null) {
            return false;
        }
        long destroyed = l.longValue();
        Long l2 = lastFgMs.get(pkg);
        long resumed = l2 != null ? l2.longValue() : 0L;
        if (destroyed <= resumed) {
            return false;
        }
        Map<String, Pair<Integer, Long>> map = classState.get(pkg);
        if (map == null) {
            return true;
        }
        Iterable $this$none$iv = map.values();
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            Pair it = (Pair) element$iv;
            if (((Number) it.getFirst()).intValue() == 1) {
                return false;
            }
        }
        return true;
    }

    private final void derive(Context ctx) {
        boolean z;
        boolean z2;
        Object element$iv;
        LaunchRec it;
        Set lifeKeep;
        Iterable $this$filter$iv;
        boolean z3;
        long now = System.currentTimeMillis();
        long boot = bootMs();
        Iterable $this$filter$iv2 = records;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            LaunchRec it2 = (LaunchRec) element$iv$iv;
            if (it2.getTimeMs() >= boot && INSTANCE.isInstalled(ctx, it2.getPkg())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List pruned = (List) destination$iv$iv;
        if (pruned.size() != records.size()) {
            records = pruned;
            saveRecords(ctx);
        }
        boolean usage = MainActivityKt.hasUsageAccess(ctx);
        String fg = foregroundPkg;
        List $this$map$iv = pruned;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            LaunchRec it3 = (LaunchRec) item$iv$iv;
            destination$iv$iv2.add(it3.getPkg());
        }
        Set lifeKeep2 = SetsKt.plus(CollectionsKt.toSet((List) destination$iv$iv2), (Iterable) CollectionsKt.listOfNotNull(fg));
        Iterable $this$any$iv = classState.keySet();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it4 = $this$any$iv.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv2 = it4.next();
                String it5 = (String) element$iv2;
                if (!lifeKeep2.contains(it5)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            Map<String, ? extends Map<String, Pair<Integer, Long>>> map = classState;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry<String, ? extends Map<String, Pair<Integer, Long>>> entry : map.entrySet()) {
                String it6 = entry.getKey();
                if (lifeKeep2.contains(it6)) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap $this$filterKeys$iv = result$iv;
            classState = $this$filterKeys$iv;
        }
        Iterable $this$any$iv2 = lastDestroyedMs.keySet();
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it7 = $this$any$iv2.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv3 = it7.next();
                String it8 = (String) element$iv3;
                if (!lifeKeep2.contains(it8)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            Map<String, Long> map2 = lastDestroyedMs;
            LinkedHashMap result$iv2 = new LinkedHashMap();
            for (Map.Entry<String, Long> entry2 : map2.entrySet()) {
                String it9 = entry2.getKey();
                if (lifeKeep2.contains(it9)) {
                    result$iv2.put(entry2.getKey(), entry2.getValue());
                }
            }
            LinkedHashMap $this$filterKeys$iv2 = result$iv2;
            lastDestroyedMs = $this$filterKeys$iv2;
        }
        List $this$filter$iv3 = pruned;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv3) {
            LaunchRec rec = (LaunchRec) element$iv$iv2;
            long boot2 = boot;
            Long fgAt = lastFgMs.get(rec.getPkg());
            if (Intrinsics.areEqual(rec.getPkg(), fg)) {
                lifeKeep = lifeKeep2;
                $this$filter$iv = $this$filter$iv3;
                z3 = true;
            } else {
                lifeKeep = lifeKeep2;
                if (INSTANCE.isEnded(rec.getPkg())) {
                    $this$filter$iv = $this$filter$iv3;
                    z3 = false;
                } else if (now - rec.getTimeMs() < 60000) {
                    $this$filter$iv = $this$filter$iv3;
                    z3 = true;
                } else if (usage) {
                    if (fgAt != null) {
                        $this$filter$iv = $this$filter$iv3;
                        if (fgAt.longValue() >= rec.getTimeMs() - ((long) 10000) && now - fgAt.longValue() < OPEN_RECENT_MS) {
                            z3 = true;
                        }
                    } else {
                        $this$filter$iv = $this$filter$iv3;
                    }
                    z3 = false;
                } else {
                    $this$filter$iv = $this$filter$iv3;
                    z3 = now - rec.getTimeMs() < OPEN_RECENT_MS;
                }
            }
            if (z3) {
                destination$iv$iv3.add(element$iv$iv2);
            }
            boot = boot2;
            lifeKeep2 = lifeKeep;
            $this$filter$iv3 = $this$filter$iv;
        }
        List open = (List) destination$iv$iv3;
        final Comparator comparator = new Comparator() { // from class: com.qnaiv.folddesktop.WindowState$derive$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WindowState.LaunchRec it10 = (WindowState.LaunchRec) t2;
                Long lValueOf = (Long) WindowState.lastFgMs.get(it10.getPkg());
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(it10.getTimeMs());
                }
                Long l = lValueOf;
                WindowState.LaunchRec it11 = (WindowState.LaunchRec) t;
                Long lValueOf2 = (Long) WindowState.lastFgMs.get(it11.getPkg());
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(it11.getTimeMs());
                }
                return ComparisonsKt.compareValues(l, lValueOf2);
            }
        };
        Iterable ordered = CollectionsKt.sortedWith(open, new Comparator() { // from class: com.qnaiv.folddesktop.WindowState$derive$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                WindowState.LaunchRec it10 = (WindowState.LaunchRec) t2;
                Long lValueOf = Long.valueOf(it10.getTimeMs());
                WindowState.LaunchRec it11 = (WindowState.LaunchRec) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it11.getTimeMs()));
            }
        });
        homeInFront = fg != null && Intrinsics.areEqual(fg, ctx.getPackageName());
        Iterable $this$map$iv2 = ordered;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            LaunchRec it10 = (LaunchRec) item$iv$iv2;
            destination$iv$iv4.add(it10.getPkg());
        }
        List<String> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.distinct((List) destination$iv$iv4));
        if (fg != null && !Intrinsics.areEqual(fg, ctx.getPackageName()) && !Intrinsics.areEqual(fg, "com.android.systemui") && !mutableList.contains(fg) && !dismissedAt.containsKey(fg) && isInstalled(ctx, fg)) {
            mutableList.add(0, fg);
        }
        openPkgsCache = mutableList;
        List $this$firstOrNull$iv = pruned;
        Iterator it11 = $this$firstOrNull$iv.iterator();
        do {
            if (!it11.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it11.next();
                it = (LaunchRec) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getPkg(), fg));
        LaunchRec fgRec = (LaunchRec) element$iv;
        OverlayBus overlayBus = OverlayBus.INSTANCE;
        boolean z4 = (fg == null || Intrinsics.areEqual(fg, ctx.getPackageName()) || Intrinsics.areEqual(fg, "com.android.systemui") || fgRec == null) ? false : true;
        overlayBus.setTopMaximized(z4);
    }
}
