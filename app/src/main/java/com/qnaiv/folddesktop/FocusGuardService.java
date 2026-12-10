package com.qnaiv.folddesktop;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.PowerManager;
import android.telecom.TelecomManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.ServiceCompat;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\r*\u0001&\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\"\u0010\u001f\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020\u001eH\u0016J\b\u0010$\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J \u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002J0\u0010.\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002J'\u00101\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0002J*\u00109\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\r06052\u0006\u0010*\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000bH\u0002J2\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b052\u0006\u0010*\u001a\u00020+2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\r062\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0018\u0010B\u001a\u00020\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010C\u001a\u00020\rH\u0002J \u0010D\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+2\u0006\u0010C\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010F\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\"\u00104\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\r06\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00107\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 \u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b05X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\r0<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010@\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/qnaiv/folddesktop/FocusGuardService;", "Landroid/app/Service;", "<init>", "()V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "running", "", "lastEventTs", "", "fgPkg", "", "fgSince", "lastBlockAt", "", "usageCachePkg", "usageCacheMs", "usageCacheAt", "curNightDate", "prevFgPkg", "breathSessionPkg", "poolFg", "poolAt", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "", "onStartCommand", "", "flags", "startId", "onDestroy", "startForegroundNow", "poll", "com/qnaiv/folddesktop/FocusGuardService$poll$1", "Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;", "tick", "habitGateBlocks", "ctx", "Landroid/content/Context;", "fg", "now", "maybeBreath", "justArrived", "hasCap", "categoryCapExceeded", "(Landroid/content/Context;Ljava/lang/String;J)Ljava/lang/Integer;", "isScreenInteractive", "catGroupsCache", "", "", "catGroupsOverrides", "catGroupsAt", "categoryGroupsCached", "catUsageCache", "catUsageKey", "", "catUsageAt", "categoryUsageCached", "members", "settingsPkgsCache", "clockPkgsCache", "isAllowedAtNight", "pkg", "todayUsageCached", "pollForeground", "openBlock", "kind", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FocusGuardService extends Service {
    private static final String CHANNEL_ID = "focus_guard";
    private static final int NOTIF_ID = 4401;
    private String breathSessionPkg;
    private long catGroupsAt;
    private Map<Integer, ? extends List<String>> catGroupsCache;
    private Map<String, Integer> catGroupsOverrides;
    private long catUsageAt;
    private Set<String> clockPkgsCache;
    private String curNightDate;
    private String fgPkg;
    private long fgSince;
    private Handler handler;
    private long lastEventTs;
    private long poolAt;
    private String poolFg;
    private String prevFgPkg;
    private volatile boolean running;
    private Set<String> settingsPkgsCache;
    private HandlerThread thread;
    private long usageCacheAt;
    private long usageCacheMs;
    private String usageCachePkg;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final Map<String, Long> lastBlockAt = new LinkedHashMap();
    private final FocusGuardService$poll$1 poll = new Runnable() { // from class: com.qnaiv.folddesktop.FocusGuardService$poll$1
        @Override // java.lang.Runnable
        public void run() {
            if (this.this$0.running) {
                try {
                    this.this$0.tick();
                } catch (Throwable th) {
                }
                Handler handler = this.this$0.handler;
                if (handler != null) {
                    handler.postDelayed(this, 1000L);
                }
            }
        }
    };
    private Map<String, Long> catUsageCache = MapsKt.emptyMap();
    private Set<String> catUsageKey = SetsKt.emptySet();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        startForegroundNow();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (!FocusStore.INSTANCE.guardNeeded(this)) {
            stopSelf();
            return 2;
        }
        if (!this.running) {
            this.running = true;
            this.lastEventTs = System.currentTimeMillis() - ((long) 15000);
            HandlerThread it = new HandlerThread("focus-guard");
            it.start();
            this.thread = it;
            HandlerThread handlerThread = this.thread;
            Intrinsics.checkNotNull(handlerThread);
            this.handler = new Handler(handlerThread.getLooper());
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(this.poll);
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.running = false;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.poll);
        }
        HandlerThread handlerThread = this.thread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        super.onDestroy();
    }

    private final void startForegroundNow() {
        String body;
        try {
            NotificationManager nm = (NotificationManager) getSystemService(NotificationManager.class);
            if (nm != null) {
                nm.createNotificationChannel(new NotificationChannel(CHANNEL_ID, "集中ガード", 1));
            }
            if (FocusStore.INSTANCE.pomoRunning(this) && !FocusStore.INSTANCE.restrictionNeeded(this)) {
                body = "ポモドーロの終了を見守っています";
            } else {
                body = "夜の制限と1日の上限を見守っています";
            }
            Notification notif = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("集中ガード").setContentText(body).setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setOngoing(true).setPriority(-2).build();
            Intrinsics.checkNotNullExpressionValue(notif, "build(...)");
            if (Build.VERSION.SDK_INT >= 34) {
                ServiceCompat.startForeground(this, NOTIF_ID, notif, 1073741824);
            } else {
                startForeground(NOTIF_ID, notif);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tick() {
        Pair<Long, Long> pairWindowContaining;
        String str;
        int i;
        FocusStore.INSTANCE.settlePomodoro(this);
        if (!FocusStore.INSTANCE.guardNeeded(this)) {
            stopSelf();
            return;
        }
        if (MainActivityKt.hasUsageAccess(this)) {
            MediaPlayLog.INSTANCE.sample(this);
            pollForeground(this);
            String fg = this.fgPkg;
            if (fg == null) {
                return;
            }
            long now = System.currentTimeMillis();
            boolean justArrived = !Intrinsics.areEqual(fg, this.prevFgPkg);
            this.prevFgPkg = fg;
            if (this.breathSessionPkg != null && !Intrinsics.areEqual(fg, this.breathSessionPkg) && !Intrinsics.areEqual(fg, "com.android.systemui") && (!Intrinsics.areEqual(fg, getPackageName()) || FocusNav.INSTANCE.getBlockKind() == null)) {
                this.breathSessionPkg = null;
            }
            if (Intrinsics.areEqual(fg, getPackageName()) || Intrinsics.areEqual(fg, "com.android.systemui")) {
                this.poolFg = null;
                this.poolAt = 0L;
                return;
            }
            if (FocusStore.INSTANCE.nightOn(this)) {
                pairWindowContaining = FocusStore.INSTANCE.windowContaining(this, now);
            } else {
                pairWindowContaining = null;
            }
            Pair<Long, Long> pair = pairWindowContaining;
            if (pair != null) {
                this.poolFg = null;
                this.poolAt = 0L;
                NightRecord rec = FocusStore.INSTANCE.ensureNight(this, pair.getFirst().longValue(), pair.getSecond().longValue());
                if (!Intrinsics.areEqual(rec.getDate(), this.curNightDate)) {
                    this.curNightDate = rec.getDate();
                }
                if (isAllowedAtNight(this, fg)) {
                    habitGateBlocks(this, fg, now);
                    return;
                }
                if (this.fgSince > 0) {
                    i = (int) ((now - this.fgSince) / ((long) 1000));
                } else {
                    i = 0;
                }
                int elapsed = i;
                if (elapsed > 0) {
                    FocusStore.INSTANCE.addViolationSec(this, rec.getDate(), elapsed);
                    this.fgSince = now;
                }
                openBlock("night", fg);
                return;
            }
            this.curNightDate = null;
            if (habitGateBlocks(this, fg, now)) {
                return;
            }
            Integer cap = FocusStore.INSTANCE.caps(this).get(fg);
            boolean overCap = cap != null && todayUsageCached(this, fg, now) >= ((long) cap.intValue()) * 60000;
            Integer overCat = overCap ? null : categoryCapExceeded(this, fg, now);
            if (overCap) {
                str = "limit:" + fg;
            } else {
                str = overCat != null ? "catlimit:" + overCat + ":" + fg : null;
            }
            String overKind = str;
            if (overKind == null) {
                this.poolFg = null;
                this.poolAt = 0L;
                maybeBreath(this, fg, now, justArrived, cap != null);
                return;
            }
            if (!FocusStore.INSTANCE.earnedEnabled(this)) {
                overKind = overKind;
            } else {
                if (Intrinsics.areEqual(this.poolFg, fg) && this.poolAt > 0 && isScreenInteractive(this)) {
                    long deltaSec = RangesKt.coerceIn((now - this.poolAt) / ((long) 1000), 0L, 5L);
                    FocusStore.INSTANCE.addPoolUsedSec(this, deltaSec);
                }
                this.poolFg = fg;
                this.poolAt = now;
                if (FocusStore.INSTANCE.poolRemainingSec(this) > 0) {
                    return;
                }
            }
            this.poolFg = null;
            this.poolAt = 0L;
            openBlock(overKind, fg);
        }
    }

    private final boolean habitGateBlocks(Context ctx, String fg, long now) {
        if (!HabitStore.INSTANCE.gateEnabled(ctx) || !HabitStore.INSTANCE.shouldGate(ctx, fg, now)) {
            return false;
        }
        this.poolFg = null;
        this.poolAt = 0L;
        openBlock("habit:" + fg, fg);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    private final void maybeBreath(Context ctx, String fg, long now, boolean justArrived, boolean hasCap) {
        boolean targeted;
        Object element$iv;
        boolean zContainsKey;
        Map.Entry it;
        if (justArrived && FocusStore.INSTANCE.breathEnabled(ctx) && !Intrinsics.areEqual(this.breathSessionPkg, fg)) {
            Pair<String, Long> pairBreathDone = FocusStore.INSTANCE.breathDone(ctx);
            String donePkg = pairBreathDone.component1();
            long doneAt = pairBreathDone.component2().longValue();
            if (!Intrinsics.areEqual(donePkg, fg) || now - doneAt >= 60000) {
                if (!hasCap) {
                    FocusGuardService $this$maybeBreath_u24lambda_u242 = this;
                    Iterable $this$firstOrNull$iv = $this$maybeBreath_u24lambda_u242.categoryGroupsCached(ctx, now).entrySet();
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            element$iv = null;
                            break;
                        } else {
                            element$iv = it2.next();
                            it = (Map.Entry) element$iv;
                        }
                    } while (!((List) it.getValue()).contains(fg));
                    Map.Entry entry = (Map.Entry) element$iv;
                    if (entry != null) {
                        int cat = ((Number) entry.getKey()).intValue();
                        zContainsKey = FocusStore.INSTANCE.catCaps(ctx).containsKey(Integer.valueOf(cat));
                    } else {
                        zContainsKey = false;
                    }
                    targeted = zContainsKey;
                }
                if (targeted) {
                    this.breathSessionPkg = fg;
                    openBlock("breath:" + fg, fg);
                }
            }
        }
    }

    private final Integer categoryCapExceeded(Context ctx, String fg, long now) {
        Object element$iv;
        Map.Entry it;
        Map<Integer, Integer> mapCatCaps = FocusStore.INSTANCE.catCaps(ctx);
        if (mapCatCaps.isEmpty()) {
            return null;
        }
        Map<Integer, List<String>> mapCategoryGroupsCached = categoryGroupsCached(ctx, now);
        Iterable $this$firstOrNull$iv = mapCategoryGroupsCached.entrySet();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Map.Entry) element$iv;
        } while (!((List) it.getValue()).contains(fg));
        Map.Entry entry = (Map.Entry) element$iv;
        if (entry == null) {
            return null;
        }
        int cat = ((Number) entry.getKey()).intValue();
        Integer num = mapCatCaps.get(Integer.valueOf(cat));
        if (num == null) {
            return null;
        }
        int cap = num.intValue();
        List<String> list = mapCategoryGroupsCached.get(Integer.valueOf(cat));
        if (list == null) {
            return null;
        }
        Map<String, Long> mapCategoryUsageCached = categoryUsageCached(ctx, list, now);
        long jLongValue = 0;
        for (String it3 : list) {
            Long l = mapCategoryUsageCached.get(it3);
            jLongValue += l != null ? l.longValue() : 0L;
        }
        long total = jLongValue;
        if (total >= ((long) cap) * 60000) {
            return Integer.valueOf(cat);
        }
        return null;
    }

    private final boolean isScreenInteractive(Context ctx) {
        try {
            Object systemService = ctx.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager == null) {
                return true;
            }
            return powerManager.isInteractive();
        } catch (Throwable th) {
            return true;
        }
    }

    private final Map<Integer, List<String>> categoryGroupsCached(Context ctx, long now) {
        Map<String, Integer> mapCatOverrides = FocusStore.INSTANCE.catOverrides(ctx);
        Map cached = this.catGroupsCache;
        if (cached != null && Intrinsics.areEqual(this.catGroupsOverrides, mapCatOverrides) && now - this.catGroupsAt < 300000) {
            return cached;
        }
        Map<Integer, List<String>> mapCategoryMemberPkgs = FocusKt.categoryMemberPkgs(ctx, mapCatOverrides);
        this.catGroupsCache = mapCategoryMemberPkgs;
        this.catGroupsOverrides = mapCatOverrides;
        this.catGroupsAt = now;
        return mapCategoryMemberPkgs;
    }

    private final Map<String, Long> categoryUsageCached(Context ctx, List<String> members, long now) {
        Set<String> set = CollectionsKt.toSet(members);
        if (Intrinsics.areEqual(this.catUsageKey, set) && now - this.catUsageAt < 5000) {
            return this.catUsageCache;
        }
        Map<String, Long> mapFocusTodayUsageMap = FocusKt.focusTodayUsageMap(ctx, set);
        this.catUsageCache = mapFocusTodayUsageMap;
        this.catUsageKey = set;
        this.catUsageAt = now;
        return mapFocusTodayUsageMap;
    }

    private final boolean isAllowedAtNight(Context ctx, String pkg) {
        if (Intrinsics.areEqual(pkg, ctx.getPackageName())) {
            return true;
        }
        Set<String> setFocusSettingsPkgs = this.settingsPkgsCache;
        if (setFocusSettingsPkgs == null) {
            setFocusSettingsPkgs = FocusKt.focusSettingsPkgs(ctx);
            this.settingsPkgsCache = setFocusSettingsPkgs;
        }
        if (setFocusSettingsPkgs.contains(pkg)) {
            return true;
        }
        Set<String> setFocusClockPkgs = this.clockPkgsCache;
        if (setFocusClockPkgs == null) {
            setFocusClockPkgs = FocusKt.focusClockPkgs(ctx);
            this.clockPkgsCache = setFocusClockPkgs;
        }
        if (setFocusClockPkgs.contains(pkg) || FocusStore.INSTANCE.allowedPkgs(ctx).contains(pkg) || Intrinsics.areEqual(pkg, "com.android.incallui") || Intrinsics.areEqual(pkg, "com.android.server.telecom")) {
            return true;
        }
        String dialer = null;
        try {
            Object systemService = ctx.getSystemService("telecom");
            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
            if (telecomManager != null) {
                dialer = telecomManager.getDefaultDialerPackage();
            }
        } catch (Throwable th) {
        }
        return dialer != null && Intrinsics.areEqual(pkg, dialer);
    }

    private final long todayUsageCached(Context ctx, String pkg, long now) {
        if (Intrinsics.areEqual(this.usageCachePkg, pkg) && now - this.usageCacheAt < 5000) {
            return this.usageCacheMs;
        }
        long v = FocusKt.focusTodayUsageMs(ctx, pkg);
        this.usageCachePkg = pkg;
        this.usageCacheMs = v;
        this.usageCacheAt = now;
        return v;
    }

    private final void pollForeground(Context ctx) {
        Object systemService = ctx.getSystemService("usagestats");
        UsageStatsManager usm = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
        if (usm == null) {
            return;
        }
        long now = System.currentTimeMillis();
        UsageEvents events = usm.queryEvents(this.lastEventTs, now);
        UsageEvents.Event ev = new UsageEvents.Event();
        long maxTs = this.lastEventTs;
        while (events.hasNextEvent()) {
            events.getNextEvent(ev);
            if (ev.getTimeStamp() > maxTs) {
                maxTs = ev.getTimeStamp();
            }
            if (ev.getEventType() == 1 && !Intrinsics.areEqual(ev.getPackageName(), this.fgPkg)) {
                this.fgPkg = ev.getPackageName();
                this.fgSince = ev.getTimeStamp();
            }
        }
        if (maxTs > 0) {
            this.lastEventTs = maxTs;
        }
    }

    private final void openBlock(String kind, String pkg) {
        long now = System.currentTimeMillis();
        Long l = this.lastBlockAt.get(pkg);
        long last = l != null ? l.longValue() : 0L;
        if (now - last < 3000) {
            return;
        }
        this.lastBlockAt.put(pkg, Long.valueOf(now));
        try {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("focus_block", kind);
            Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
            startActivity(intent);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: compiled from: Focus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/qnaiv/folddesktop/FocusGuardService$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIF_ID", "", "sync", "", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void sync(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (FocusStore.INSTANCE.guardNeeded(context)) {
                    ContextCompat.startForegroundService(context, new Intent(context, (Class<?>) FocusGuardService.class));
                } else {
                    context.stopService(new Intent(context, (Class<?>) FocusGuardService.class));
                }
            } catch (Throwable th) {
            }
        }
    }
}
