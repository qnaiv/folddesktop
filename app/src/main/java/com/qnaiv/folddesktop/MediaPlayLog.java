package com.qnaiv.folddesktop;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\f\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\rj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/qnaiv/folddesktop/MediaPlayLog;", "", "<init>", "()V", "GAP_MS", "", "PERSIST_MS", "SAMPLE_MIN_MS", "loaded", "", "date", "", "intervals", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "openIdx", "", "lastSampleAt", "lastPersistAt", "ensureLoaded", "", "context", "Landroid/content/Context;", "persist", "playingPackages", "", "sample", "intervalsFor", "", "pkg", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MediaPlayLog {
    private static final long GAP_MS = 45000;
    private static final long PERSIST_MS = 30000;
    private static final long SAMPLE_MIN_MS = 1500;
    private static long lastPersistAt;
    private static long lastSampleAt;
    private static boolean loaded;
    public static final MediaPlayLog INSTANCE = new MediaPlayLog();
    private static String date = "";
    private static final HashMap<String, List<long[]>> intervals = new HashMap<>();
    private static final HashMap<String, Integer> openIdx = new HashMap<>();
    public static final int $stable = 8;

    private MediaPlayLog() {
    }

    private final synchronized void ensureLoaded(Context context) {
        try {
            String today = FocusKt.focusTodayStr();
            if (loaded && Intrinsics.areEqual(date, today)) {
                return;
            }
            intervals.clear();
            openIdx.clear();
            lastSampleAt = 0L;
            date = today;
            int i = 1;
            loaded = true;
            Pair<String, String> pairMediaLog = FocusStore.INSTANCE.mediaLog(context);
            String d = pairMediaLog.component1();
            String json = pairMediaLog.component2();
            if (!Intrinsics.areEqual(d, today) || StringsKt.isBlank(json)) {
                return;
            }
            try {
                JSONObject o = new JSONObject(json);
                Iterator<String> itKeys = o.keys();
                while (itKeys.hasNext()) {
                    String pkg = itKeys.next();
                    JSONArray arr = o.getJSONArray(pkg);
                    List list = new ArrayList();
                    int i2 = 0;
                    int length = arr.length();
                    while (i2 < length) {
                        JSONArray iv = arr.getJSONArray(i2);
                        list.add(new long[]{iv.getLong(0), iv.getLong(i)});
                        i2++;
                        i = 1;
                    }
                    if (!list.isEmpty()) {
                        intervals.put(pkg, list);
                    }
                    i = 1;
                }
            } catch (Throwable th) {
                intervals.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final void persist(Context context) {
        try {
            JSONObject o = new JSONObject();
            for (Map.Entry<String, List<long[]>> entry : intervals.entrySet()) {
                String pkg = entry.getKey();
                Iterable iterable = (List) entry.getValue();
                JSONArray arr = new JSONArray();
                Iterable $this$forEach$iv = iterable;
                for (Object element$iv : $this$forEach$iv) {
                    long[] iv = (long[]) element$iv;
                    arr.put(new JSONArray().put(iv[0]).put(iv[1]));
                }
                o.put(pkg, arr);
            }
            FocusStore focusStore = FocusStore.INSTANCE;
            String str = date;
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            focusStore.saveMediaLog(context, str, string);
            lastPersistAt = System.currentTimeMillis();
        } catch (Throwable th) {
        }
    }

    private final Set<String> playingPackages(Context context) {
        try {
            Object systemService = context.getSystemService("media_session");
            MediaSessionManager msm = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
            if (msm == null) {
                return SetsKt.emptySet();
            }
            ComponentName cn = new ComponentName(context, (Class<?>) NotifListener.class);
            Iterable activeSessions = msm.getActiveSessions(cn);
            Intrinsics.checkNotNullExpressionValue(activeSessions, "getActiveSessions(...)");
            Iterable $this$filter$iv = activeSessions;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                MediaController it = (MediaController) element$iv$iv;
                PlaybackState playbackState = it.getPlaybackState();
                boolean z = false;
                if (playbackState != null && playbackState.getState() == 3) {
                    z = true;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                MediaController it2 = (MediaController) element$iv$iv$iv;
                String packageName = it2.getPackageName();
                if (packageName != null) {
                    destination$iv$iv2.add(packageName);
                }
            }
            return CollectionsKt.toSet((List) destination$iv$iv2);
        } catch (Throwable th) {
            return SetsKt.emptySet();
        }
    }

    public final synchronized void sample(Context context) {
        Set<String> setEmptySet;
        List<long[]> arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            long now = System.currentTimeMillis();
            if (now - lastSampleAt < 1500) {
                return;
            }
            ensureLoaded(context);
            if (lastSampleAt > 0 && now - lastSampleAt > GAP_MS) {
                openIdx.clear();
            }
            Object systemService = context.getSystemService("power");
            PowerManager pm = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            boolean interactive = pm != null ? pm.isInteractive() : true;
            if (interactive) {
                setEmptySet = playingPackages(context);
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            boolean closedAny = false;
            Set<String> setKeySet = openIdx.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String pkg : CollectionsKt.toList(setKeySet)) {
                if (!setEmptySet.contains(pkg)) {
                    openIdx.remove(pkg);
                    closedAny = true;
                }
            }
            for (String pkg2 : setEmptySet) {
                Map $this$getOrPut$iv = intervals;
                List<long[]> list = $this$getOrPut$iv.get(pkg2);
                if (list == null) {
                    arrayList = new ArrayList();
                    $this$getOrPut$iv.put(pkg2, arrayList);
                } else {
                    arrayList = list;
                }
                List<long[]> list2 = arrayList;
                Integer idx = openIdx.get(pkg2);
                if (idx == null || idx.intValue() >= list2.size()) {
                    list2.add(new long[]{now, now});
                    openIdx.put(pkg2, Integer.valueOf(list2.size() - 1));
                } else if (now > list2.get(idx.intValue())[1]) {
                    list2.get(idx.intValue())[1] = now;
                }
            }
            lastSampleAt = now;
            if (closedAny || now - lastPersistAt >= PERSIST_MS) {
                persist(context);
            }
        } catch (Throwable th) {
        }
    }

    public final synchronized List<long[]> intervalsFor(Context context, String pkg) {
        List<long[]> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        ensureLoaded(context);
        Iterable iterable = (List) intervals.get(pkg);
        if (iterable != null) {
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                long[] it = (long[]) item$iv$iv;
                destination$iv$iv.add(new long[]{it[0], it[1]});
            }
            listEmptyList = (List) destination$iv$iv;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList;
    }
}
