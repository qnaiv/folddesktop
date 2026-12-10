package com.qnaiv.folddesktop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Eink2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\bJ(\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/Eink2Icons;", "", "<init>", "()V", "TARGET_PX", "", "table", "", "", "Lcom/qnaiv/folddesktop/Eink2Icons$Entry;", "bitmapCache", "Ljava/util/HashMap;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "load", "context", "Landroid/content/Context;", "favoriteFilled", "", "id", "bitmap", "filled", "inverted", "Entry", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Eink2Icons {
    private static final int TARGET_PX = 128;
    private static volatile Map<String, Entry> table;
    public static final Eink2Icons INSTANCE = new Eink2Icons();
    private static final HashMap<String, Bitmap> bitmapCache = new HashMap<>();
    public static final int $stable = 8;

    private Eink2Icons() {
    }

    /* JADX INFO: compiled from: Eink2.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/qnaiv/folddesktop/Eink2Icons$Entry;", "", "outline", "", "", "filled", "favoriteFilled", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getOutline", "()Ljava/util/List;", "getFilled", "getFavoriteFilled", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Entry {
        private final boolean favoriteFilled;
        private final List<String> filled;
        private final List<String> outline;

        public Entry(List<String> outline, List<String> filled, boolean favoriteFilled) {
            Intrinsics.checkNotNullParameter(outline, "outline");
            Intrinsics.checkNotNullParameter(filled, "filled");
            this.outline = outline;
            this.filled = filled;
            this.favoriteFilled = favoriteFilled;
        }

        public final List<String> getOutline() {
            return this.outline;
        }

        public final List<String> getFilled() {
            return this.filled;
        }

        public final boolean getFavoriteFilled() {
            return this.favoriteFilled;
        }
    }

    private final Map<String, Entry> load(Context context) {
        HashMap map;
        Map<String, Entry> map2 = table;
        if (map2 != null) {
            return map2;
        }
        synchronized (this) {
            map = table;
            if (map == null) {
                HashMap out = new HashMap();
                try {
                    InputStream inputStreamOpen = context.getAssets().open("eink2_icons.json");
                    Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                    String raw = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                    JSONObject root = new JSONObject(raw);
                    JSONArray arr = root.getJSONArray("icons");
                    int length = arr.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        String id = obj.optString("id");
                        Intrinsics.checkNotNull(id);
                        if (!(id.length() == 0)) {
                            Intrinsics.checkNotNull(obj);
                            out.put(id, new Entry(load$lambda$3$rows(obj, "outline"), load$lambda$3$rows(obj, "filled"), Intrinsics.areEqual(obj.optString("favorite", "outline"), "filled")));
                        }
                    }
                } catch (Throwable th) {
                }
                table = out;
                map = out;
            }
        }
        return map;
    }

    private static final List<String> load$lambda$3$rows(JSONObject obj, String name) {
        JSONArray a = obj.optJSONArray(name);
        if (a == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(a.optString(item$iv$iv, ""));
        }
        return (List) destination$iv$iv;
    }

    public final boolean favoriteFilled(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, Entry> mapLoad = load(context);
        Entry entry = mapLoad.get(id);
        if (entry == null && (entry = mapLoad.get("memo")) == null) {
            return false;
        }
        return entry.getFavoriteFilled();
    }

    public final Bitmap bitmap(Context context, String id, boolean filled, boolean inverted) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        String str = id + "|" + (filled ? 1 : 0) + "|" + (inverted ? "1" : "0");
        synchronized (bitmapCache) {
            Bitmap bitmap = bitmapCache.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            Map<String, Entry> mapLoad = load(context);
            Entry entry = mapLoad.get(id);
            if (entry == null && (entry = mapLoad.get("memo")) == null) {
                return null;
            }
            Entry entry2 = entry;
            List<String> filled2 = filled ? entry2.getFilled() : entry2.getOutline();
            if (filled2.isEmpty()) {
                return null;
            }
            int size = filled2.size();
            Iterator<T> it = filled2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int length = ((String) it.next()).length();
            while (it.hasNext()) {
                int length2 = ((String) it.next()).length();
                if (length < length2) {
                    length = length2;
                }
            }
            int iMax = Math.max(size, length);
            if (iMax == 0) {
                return null;
            }
            int iMax2 = Math.max(1, 128 / iMax);
            int i = iMax * iMax2;
            int[] iArr = new int[i * i];
            int iRgb = inverted ? Color.rgb(246, 243, 234) : Color.rgb(17, 17, 17);
            int size2 = filled2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = filled2.get(i2);
                int i3 = 0;
                int length3 = str2.length();
                while (i3 < length3) {
                    if (str2.charAt(i3) == '#') {
                        for (int i4 = 0; i4 < iMax2; i4++) {
                            int i5 = 0;
                            while (i5 < iMax2) {
                                int i6 = (i3 * iMax2) + i5;
                                Map<String, Entry> map = mapLoad;
                                int i7 = (i2 * iMax2) + i4;
                                if (i6 < i && i7 < i) {
                                    iArr[(i7 * i) + i6] = iRgb;
                                }
                                i5++;
                                mapLoad = map;
                            }
                        }
                    }
                    i3++;
                    mapLoad = mapLoad;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.setPixels(iArr, 0, i, 0, 0, i, i);
            synchronized (bitmapCache) {
                bitmapCache.put(str, bitmapCreateBitmap);
                Unit unit = Unit.INSTANCE;
            }
            return bitmapCreateBitmap;
        }
    }
}
