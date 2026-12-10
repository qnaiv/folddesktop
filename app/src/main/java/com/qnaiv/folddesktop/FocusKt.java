package com.qnaiv.folddesktop;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.telecom.TelecomManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0006\u0010\u0004\u001a\u00020\u0001\u001a(\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u001a\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u001a\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001\u001a4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r0\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\u0006\u001a\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0007\u001a\u00020\b\u001a\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0007\u001a\u00020\b\u001a\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¨\u0006\u0019"}, d2 = {"focusDateStr", "", "ms", "", "focusTodayStr", "focusTodayUsageMap", "", "context", "Landroid/content/Context;", "pkgs", "", "unionLengthMs", "intervals", "", "", "focusTodayUsageMs", "pkg", "categoryMemberPkgs", "", "overrides", "focusSettingsPkgs", "", "focusClockPkgs", "nightAllowsApp", "", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FocusKt {
    public static final String focusDateStr(long ms) {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String focusTodayStr() {
        return focusDateStr(System.currentTimeMillis());
    }

    public static final Map<String, Long> focusTodayUsageMap(Context context, Collection<String> pkgs) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgs, "pkgs");
        if (pkgs.isEmpty() || !MainActivityKt.hasUsageAccess(context)) {
            return MapsKt.emptyMap();
        }
        try {
            Object systemService = context.getSystemService("usagestats");
            UsageStatsManager usm = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
            if (usm == null) {
                return MapsKt.emptyMap();
            }
            Set<String> want = CollectionsKt.toSet(pkgs);
            long now = System.currentTimeMillis();
            boolean z = false;
            UsageEvents events = usm.queryEvents(NowHomeKt.dayStartMs$default(0, 1, null), now);
            UsageEvents.Event ev = new UsageEvents.Event();
            HashMap openSince = new HashMap();
            HashMap fg = new HashMap();
            while (events.hasNextEvent()) {
                events.getNextEvent(ev);
                String p = ev.getPackageName();
                if (p != null && want.contains(p)) {
                    switch (ev.getEventType()) {
                        case 1:
                            if (!openSince.containsKey(p)) {
                                openSince.put(p, Long.valueOf(ev.getTimeStamp()));
                            }
                            continue;
                        case 2:
                            Long start = (Long) openSince.remove(p);
                            if (start != null && ev.getTimeStamp() > start.longValue()) {
                                HashMap $this$getOrPut$iv = fg;
                                Object value$iv = $this$getOrPut$iv.get(p);
                                if (value$iv == null) {
                                    ArrayList arrayList = new ArrayList();
                                    $this$getOrPut$iv.put(p, arrayList);
                                    obj2 = arrayList;
                                } else {
                                    obj2 = value$iv;
                                }
                                ((Collection) obj2).add(new long[]{start.longValue(), ev.getTimeStamp()});
                            }
                            break;
                    }
                }
            }
            for (Map.Entry entry : openSince.entrySet()) {
                String p2 = (String) entry.getKey();
                long start2 = ((Number) entry.getValue()).longValue();
                if (now > start2) {
                    HashMap $this$getOrPut$iv2 = fg;
                    Object value$iv2 = $this$getOrPut$iv2.get(p2);
                    if (value$iv2 == null) {
                        ArrayList arrayList2 = new ArrayList();
                        $this$getOrPut$iv2.put(p2, arrayList2);
                        obj = arrayList2;
                    } else {
                        obj = value$iv2;
                    }
                    ((Collection) obj).add(new long[]{start2, now});
                    z = false;
                }
            }
            HashMap totals = new HashMap();
            for (String p3 : want) {
                List listEmptyList = (List) fg.get(p3);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                long total = unionLengthMs(CollectionsKt.plus((Collection) listEmptyList, (Iterable) MediaPlayLog.INSTANCE.intervalsFor(context, p3)));
                if (total > 0) {
                    totals.put(p3, Long.valueOf(total));
                    usm = usm;
                }
            }
            return totals;
        } catch (Throwable th) {
            return MapsKt.emptyMap();
        }
    }

    private static final long unionLengthMs(List<long[]> list) {
        List<long[]> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            long[] it2 = (long[]) element$iv$iv;
            if (it2[1] > it2[0]) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List<long[]> sorted = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FocusKt$unionLengthMs$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                long[] it3 = (long[]) t;
                long[] it4 = (long[]) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it3[0]), Long.valueOf(it4[0]));
            }
        });
        long total = 0;
        long curS = -1;
        long curE = -1;
        for (long[] iv : sorted) {
            if (curS < 0) {
                curS = iv[0];
                curE = iv[1];
            } else if (iv[0] > curE) {
                total += curE - curS;
                curS = iv[0];
                curE = iv[1];
            } else if (iv[1] > curE) {
                curE = iv[1];
            }
        }
        return curS >= 0 ? total + (curE - curS) : total;
    }

    public static final long focusTodayUsageMs(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Long l = focusTodayUsageMap(context, CollectionsKt.listOf(pkg)).get(pkg);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final Map<Integer, List<String>> categoryMemberPkgs(Context context, Map<String, Integer> overrides) {
        int declared;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        PackageManager pm = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(intent, "addCategory(...)");
        try {
            List<ResolveInfo> listQueryIntentActivities = pm.queryIntentActivities(intent, 131072);
            Intrinsics.checkNotNull(listQueryIntentActivities);
            Map out = new HashMap();
            HashSet seen = new HashSet();
            for (ResolveInfo ri : listQueryIntentActivities) {
                String pkg = ri.activityInfo.packageName;
                if (pkg != null && seen.add(pkg)) {
                    try {
                        declared = ri.activityInfo.applicationInfo.category;
                    } catch (Throwable th) {
                        declared = -1;
                    }
                    int cat = CategoryResolver.INSTANCE.resolve(context, pkg, declared, overrides);
                    switch (cat) {
                        case -3:
                        case -1:
                            break;
                        case -2:
                        default:
                            Map $this$getOrPut$iv = out;
                            Integer numValueOf = Integer.valueOf(cat);
                            Object value$iv = $this$getOrPut$iv.get(numValueOf);
                            if (value$iv == null) {
                                answer$iv = new ArrayList();
                                $this$getOrPut$iv.put(numValueOf, answer$iv);
                            } else {
                                answer$iv = value$iv;
                            }
                            ((Collection) answer$iv).add(pkg);
                            break;
                    }
                }
            }
            return out;
        } catch (Throwable th2) {
            return MapsKt.emptyMap();
        }
    }

    public static final Set<String> focusSettingsPkgs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Set<String> setMutableSetOf = SetsKt.mutableSetOf("com.android.settings");
        try {
            Intent intent = new Intent("android.settings.SETTINGS");
            Iterable iterableQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$forEach$iv = iterableQueryIntentActivities;
            for (Object element$iv : $this$forEach$iv) {
                ResolveInfo it = (ResolveInfo) element$iv;
                setMutableSetOf.add(it.activityInfo.packageName);
            }
        } catch (Throwable th) {
        }
        return setMutableSetOf;
    }

    public static final Set<String> focusClockPkgs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Set<String> setMutableSetOf = SetsKt.mutableSetOf("com.google.android.deskclock", "com.android.deskclock");
        try {
            PackageManager pm = context.getPackageManager();
            for (String action : CollectionsKt.listOf((Object[]) new String[]{"android.intent.action.SHOW_ALARMS", "android.intent.action.SET_ALARM"})) {
                Iterable iterableQueryIntentActivities = pm.queryIntentActivities(new Intent(action), 0);
                Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
                Iterable $this$forEach$iv = iterableQueryIntentActivities;
                for (Object element$iv : $this$forEach$iv) {
                    ResolveInfo it = (ResolveInfo) element$iv;
                    setMutableSetOf.add(it.activityInfo.packageName);
                }
            }
        } catch (Throwable th) {
        }
        return setMutableSetOf;
    }

    public static final boolean nightAllowsApp(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (Intrinsics.areEqual(pkg, context.getPackageName()) || focusSettingsPkgs(context).contains(pkg) || FocusStore.INSTANCE.allowedPkgs(context).contains(pkg) || Intrinsics.areEqual(pkg, "com.android.incallui") || Intrinsics.areEqual(pkg, "com.android.server.telecom")) {
            return true;
        }
        String dialer = null;
        try {
            Object systemService = context.getSystemService("telecom");
            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
            if (telecomManager != null) {
                dialer = telecomManager.getDefaultDialerPackage();
            }
        } catch (Throwable th) {
        }
        return (dialer != null && Intrinsics.areEqual(pkg, dialer)) || focusClockPkgs(context).contains(pkg);
    }
}
