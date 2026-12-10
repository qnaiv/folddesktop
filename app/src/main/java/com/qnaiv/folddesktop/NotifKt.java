package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Notif.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001ap\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00010\u0007\u001a\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"DEDUPE_WINDOW_MS", "", "dedupeSameContent", "", "T", "items", "pkg", "Lkotlin/Function1;", "", "title", "text", "timeMs", "hasNotifAccess", "", "context", "Landroid/content/Context;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NotifKt {
    private static final long DEDUPE_WINDOW_MS = 600000;

    public static final <T> List<T> dedupeSameContent(List<? extends T> items, Function1<? super T, String> pkg, Function1<? super T, String> title, Function1<? super T, String> text, final Function1<? super T, Long> timeMs) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(timeMs, "timeMs");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : CollectionsKt.sortedWith(items, new Comparator() { // from class: com.qnaiv.folddesktop.NotifKt$dedupeSameContent$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Long) timeMs.invoke(t), (Long) timeMs.invoke(t2));
            }
        })) {
            Triple triple = new Triple(pkg.invoke(obj), title.invoke(obj), text.invoke(obj));
            Integer num = (Integer) linkedHashMap.get(triple);
            if (num != null && timeMs.invoke(obj).longValue() - timeMs.invoke((Object) arrayList.get(num.intValue())).longValue() < DEDUPE_WINDOW_MS) {
                arrayList.set(num.intValue(), obj);
            } else {
                linkedHashMap.put(triple, Integer.valueOf(arrayList.size()));
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean hasNotifAccess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NotificationManagerCompat.getEnabledListenerPackages(context).contains(context.getPackageName());
    }
}
