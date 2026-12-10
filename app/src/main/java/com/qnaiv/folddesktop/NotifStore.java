package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Notif.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/qnaiv/folddesktop/NotifStore;", "", "<init>", "()V", "PREFS", "", "KEY", "MAX", "", "KEEP_MS", "", "append", "", "context", "Landroid/content/Context;", "e", "Lcom/qnaiv/folddesktop/NotifEntry;", "load", "", "parse", "raw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotifStore {
    public static final int $stable = 0;
    public static final NotifStore INSTANCE = new NotifStore();
    private static final long KEEP_MS = 259200000;
    private static final String KEY = "items";
    private static final int MAX = 300;
    private static final String PREFS = "notiflog";

    private NotifStore() {
    }

    public final void append(Context context, final NotifEntry e) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e, "e");
        SharedPreferences sp = context.getSharedPreferences(PREFS, 0);
        String string = sp.getString(KEY, "");
        Iterable $this$filter$iv = parse(string != null ? string : "");
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            if (e.getTimeMs() - ((NotifEntry) element$iv$iv).getTimeMs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List list = CollectionsKt.toMutableList(destination$iv$iv);
        if (!StringsKt.isBlank(e.getKey())) {
            CollectionsKt.removeAll(list, new Function1() { // from class: com.qnaiv.folddesktop.NotifStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(NotifStore.append$lambda$1(e, (NotifEntry) obj));
                }
            });
        }
        list.add(e);
        List $this$sortedBy$iv = list;
        Iterable trimmed = CollectionsKt.takeLast(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.NotifStore$append$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                NotifEntry it2 = (NotifEntry) t;
                NotifEntry it3 = (NotifEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getTimeMs()), Long.valueOf(it3.getTimeMs()));
            }
        }), 300);
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = trimmed;
        for (Object element$iv : $this$forEach$iv) {
            NotifEntry it2 = (NotifEntry) element$iv;
            arr.put(new JSONObject().put("t", it2.getTimeMs()).put("p", it2.getPkg()).put("h", it2.getTitle()).put("x", it2.getText()).put("k", it2.getKey()));
        }
        sp.edit().putString(KEY, arr.toString()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean append$lambda$1(NotifEntry $e, NotifEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getKey(), $e.getKey());
    }

    public final List<NotifEntry> load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sp = context.getSharedPreferences(PREFS, 0);
        long now = System.currentTimeMillis();
        String string = sp.getString(KEY, "");
        Iterable $this$filter$iv = parse(string != null ? string : "");
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            NotifEntry it = (NotifEntry) element$iv$iv;
            if (now - it.getTimeMs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List fresh = (List) destination$iv$iv;
        return NotifKt.dedupeSameContent(fresh, new PropertyReference1Impl() { // from class: com.qnaiv.folddesktop.NotifStore.load.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return ((NotifEntry) receiver0).getPkg();
            }
        }, new PropertyReference1Impl() { // from class: com.qnaiv.folddesktop.NotifStore.load.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return ((NotifEntry) receiver0).getTitle();
            }
        }, new PropertyReference1Impl() { // from class: com.qnaiv.folddesktop.NotifStore.load.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return ((NotifEntry) receiver0).getText();
            }
        }, new PropertyReference1Impl() { // from class: com.qnaiv.folddesktop.NotifStore.load.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return Long.valueOf(((NotifEntry) receiver0).getTimeMs());
            }
        });
    }

    private final List<NotifEntry> parse(String raw) {
        String str = "optString(...)";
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
                long j = o.getLong("t");
                String string = o.getString("p");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strOptString = o.optString("h", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, str);
                JSONArray arr2 = arr;
                String strOptString2 = o.optString("x", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, str);
                Iterable $this$map$iv2 = $this$map$iv;
                String strOptString3 = o.optString("k", "");
                Intrinsics.checkNotNullExpressionValue(strOptString3, str);
                destination$iv$iv.add(new NotifEntry(j, string, strOptString, strOptString2, strOptString3));
                arr = arr2;
                $this$map$iv = $this$map$iv2;
                str = str;
            }
            return (List) destination$iv$iv;
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }
}
