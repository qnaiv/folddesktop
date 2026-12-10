package com.qnaiv.folddesktop;

import android.location.Location;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002\u001a\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"STAY_RADIUS_M", "", "STAY_MIN_MS", "", "STAY_FALLBACK_MIN_MS", "stayDistanceM", "lat1", "lng1", "lat2", "lng2", "extractStays", "", "Lcom/qnaiv/folddesktop/Stay;", "dayEntries", "Lcom/qnaiv/folddesktop/LocEntry;", "windowEndMs", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LocationLogKt {
    private static final long STAY_FALLBACK_MIN_MS = 1800000;
    private static final long STAY_MIN_MS = 3600000;
    private static final double STAY_RADIUS_M = 1000.0d;

    private static final double stayDistanceM(double lat1, double lng1, double lat2, double lng2) {
        float[] out = new float[1];
        Location.distanceBetween(lat1, lng1, lat2, lng2, out);
        return out[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<Stay> extractStays(List<LocEntry> dayEntries, long windowEndMs) {
        Object maxElem$iv;
        LocEntry locEntry;
        LocEntry p;
        Intrinsics.checkNotNullParameter(dayEntries, "dayEntries");
        List<LocEntry> $this$sortedBy$iv = dayEntries;
        List<LocEntry> pts = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.LocationLogKt$extractStays$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                LocEntry it = (LocEntry) t;
                LocEntry it2 = (LocEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getTs()), Long.valueOf(it2.getTs()));
            }
        });
        if (pts.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List clusters = new ArrayList();
        ArrayList<LocEntry> arrayList = new ArrayList();
        double cLat = 0.0d;
        double cLng = 0.0d;
        for (LocEntry p2 : pts) {
            if (!arrayList.isEmpty()) {
                p = p2;
                if (stayDistanceM(cLat, cLng, p2.getLat(), p2.getLng()) > 1000.0d) {
                    clusters.add(arrayList);
                    List cur = new ArrayList();
                    arrayList = cur;
                }
            } else {
                p = p2;
            }
            arrayList.add(p);
            double lng = 0.0d;
            double lat = 0.0d;
            for (LocEntry it : arrayList) {
                lat += it.getLat();
            }
            cLat = lat / ((double) arrayList.size());
            for (LocEntry it2 : arrayList) {
                lng += it2.getLng();
            }
            cLng = lng / ((double) arrayList.size());
        }
        if (!arrayList.isEmpty()) {
            clusters.add(arrayList);
        }
        List $this$mapIndexed$iv = clusters;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        Iterator it3 = $this$mapIndexed$iv.iterator();
        while (true) {
            maxElem$iv = null;
            if (!it3.hasNext()) {
                break;
            }
            Object item$iv$iv = it3.next();
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List c = (List) item$iv$iv;
            Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
            List list = (List) CollectionsKt.getOrNull(clusters, index$iv$iv + 1);
            if (list != null && (locEntry = (LocEntry) CollectionsKt.first(list)) != null) {
                maxElem$iv = Long.valueOf(locEntry.getTs());
            }
            destination$iv$iv.add(extractStays$build(windowEndMs, pts, c, maxElem$iv));
            index$iv$iv = index$iv$iv2;
            $this$mapIndexed$iv = $this$mapIndexed$iv2;
            clusters = clusters;
            arrayList = arrayList;
        }
        Iterable built = (List) destination$iv$iv;
        Iterable $this$filter$iv = built;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Stay it4 = (Stay) element$iv$iv;
            if (it4.getSpanMs() >= STAY_MIN_MS) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List stays = (List) destination$iv$iv2;
        if (!stays.isEmpty()) {
            return stays;
        }
        Iterable $this$maxByOrNull$iv = built;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Stay it5 = (Stay) maxElem$iv;
                long maxValue$iv = it5.getSpanMs();
                do {
                    Object e$iv = iterator$iv.next();
                    Stay it6 = (Stay) e$iv;
                    long v$iv = it6.getSpanMs();
                    if (maxValue$iv < v$iv) {
                        maxValue$iv = v$iv;
                        maxElem$iv = e$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        }
        Stay longest = (Stay) maxElem$iv;
        return (longest == null || longest.getSpanMs() < STAY_FALLBACK_MIN_MS) ? CollectionsKt.emptyList() : CollectionsKt.listOf(longest);
    }

    private static final Stay extractStays$build(long $windowEndMs, List<LocEntry> list, List<LocEntry> list2, Long nextFirstTs) {
        long spanEnd;
        LocEntry first = (LocEntry) CollectionsKt.first((List) list2);
        LocEntry last = (LocEntry) CollectionsKt.last((List) list2);
        if (nextFirstTs != null) {
            spanEnd = nextFirstTs.longValue();
        } else {
            spanEnd = $windowEndMs > last.getTs() ? $windowEndMs : last.getTs();
        }
        LocEntry rep = first;
        long bestGap = Long.MIN_VALUE;
        for (LocEntry p : list2) {
            int idx = list.indexOf(p);
            LocEntry next = (LocEntry) CollectionsKt.getOrNull(list, idx + 1);
            long gap = (next != null ? next.getTs() : $windowEndMs) - p.getTs();
            if (gap > bestGap) {
                bestGap = gap;
                rep = p;
            }
        }
        return new Stay(first.getTs(), last.getTs(), spanEnd - first.getTs(), rep, nextFirstTs == null && $windowEndMs > last.getTs());
    }
}
