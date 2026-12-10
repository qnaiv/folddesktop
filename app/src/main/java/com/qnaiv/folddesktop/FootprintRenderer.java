package com.qnaiv.folddesktop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import androidx.core.view.ViewCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.NoSuchAlgorithmException;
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
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FootprintMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J*\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0002J2\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.0-H\u0002J2\u00100\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.0-H\u0002J@\u00101\u001a\u0002022\u0006\u0010*\u001a\u00020+2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020/2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020:H\u0002J0\u0010;\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010<\u001a\u0002022\u0006\u00106\u001a\u0002072\u0006\u00103\u001a\u00020\b2\u0006\u00108\u001a\u00020/H\u0002J\u0018\u0010=\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/qnaiv/folddesktop/FootprintRenderer;", "", "<init>", "()V", "MAX_TILES", "", "memCache", "Ljava/util/LinkedHashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/LinkedHashMap;", "tilesSaved", "bitmap", "context", "Landroid/content/Context;", "req", "Lcom/qnaiv/folddesktop/FpRequest;", "putMem", "", "key", "bmp", "compDir", "Ljava/io/File;", "tileDir", "pruneComposites", "dir", "worldX", "", "lng", "z", "worldY", "lat", "unitX", "unitY", "pickZoom", "fetchTile", "x", "y", "pruneTiles", "render", "grade", "drawOverlays", "canvas", "Landroid/graphics/Canvas;", "pts", "", "Lkotlin/Pair;", "", "drawLabels", "drawPill", "Landroid/graphics/RectF;", "text", "left", "top", "textPaint", "Landroid/graphics/Paint;", "d", "centered", "", "drawPillRect", "rect", "drawAttribution", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class FootprintRenderer {
    private static final int MAX_TILES = 24;
    private static int tilesSaved;
    public static final FootprintRenderer INSTANCE = new FootprintRenderer();
    private static final LinkedHashMap<String, Bitmap> memCache = new LinkedHashMap<>(8, 0.75f, true);

    private FootprintRenderer() {
    }

    public final Bitmap bitmap(Context context, FpRequest req) throws NoSuchAlgorithmException {
        Bitmap bmp;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(req, "req");
        String key = req.key();
        synchronized (memCache) {
            Bitmap bitmap = memCache.get(key);
            if (bitmap != null) {
                return bitmap;
            }
            try {
                File f = new File(compDir(context), key + ".png");
                if (f.isFile() && f.length() > 0 && (bmp = BitmapFactory.decodeFile(f.getAbsolutePath())) != null) {
                    synchronized (memCache) {
                        INSTANCE.putMem(key, bmp);
                        Unit unit = Unit.INSTANCE;
                    }
                    return bmp;
                }
            } catch (Throwable th) {
            }
            Bitmap bmp2 = render(context, req);
            if (bmp2 == null) {
                return null;
            }
            synchronized (memCache) {
                INSTANCE.putMem(key, bmp2);
                Unit unit2 = Unit.INSTANCE;
            }
            try {
                File dir = compDir(context);
                FileOutputStream fileOutputStream = new FileOutputStream(new File(dir, key + ".png"));
                try {
                    FileOutputStream out = fileOutputStream;
                    bmp2.compress(Bitmap.CompressFormat.PNG, 100, out);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    pruneComposites(dir);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
            }
            return bmp2;
        }
    }

    private final void putMem(String key, Bitmap bmp) {
        memCache.put(key, bmp);
        while (memCache.size() > 6) {
            Set<Map.Entry<String, Bitmap>> setEntrySet = memCache.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Map.Entry eldest = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
            if (eldest != null) {
                memCache.remove(eldest.getKey());
            } else {
                return;
            }
        }
    }

    private final File compDir(Context context) {
        File dir = new File(context.getCacheDir(), "footprint");
        if (!dir.isDirectory()) {
            dir.mkdirs();
        }
        return dir;
    }

    private final File tileDir(Context context) {
        File dir = new File(context.getCacheDir(), "osm_tiles");
        if (!dir.isDirectory()) {
            dir.mkdirs();
        }
        return dir;
    }

    private final void pruneComposites(File dir) {
        try {
            File[] files = dir.listFiles();
            if (files != null && files.length > 24) {
                Iterable $this$forEach$iv = CollectionsKt.take(ArraysKt.sortedWith(files, new Comparator() { // from class: com.qnaiv.folddesktop.FootprintRenderer$pruneComposites$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        File it = (File) t;
                        File it2 = (File) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
                    }
                }), files.length - 24);
                for (Object element$iv : $this$forEach$iv) {
                    File it = (File) element$iv;
                    it.delete();
                }
            }
        } catch (Throwable th) {
        }
    }

    private final double worldX(double lng, int z) {
        return ((180.0d + lng) / 360.0d) * ((double) ((1 << z) * 256));
    }

    private final double worldY(double lat, int z) {
        double n = (1 << z) * 256;
        double latr = Math.toRadians(lat);
        double d = 1;
        return ((d - (Math.log(Math.tan(latr) + (d / Math.cos(latr))) / 3.141592653589793d)) / ((double) 2)) * n;
    }

    private final double unitX(double lng) {
        return (180.0d + lng) / 360.0d;
    }

    private final double unitY(double lat) {
        double latr = Math.toRadians(lat);
        double d = 1;
        return (d - (Math.log(Math.tan(latr) + (d / Math.cos(latr))) / 3.141592653589793d)) / ((double) 2);
    }

    private final int pickZoom(FpRequest req) {
        switch (req.getMode()) {
            case 2:
                return 13;
            case 3:
                return 12;
            default:
                Iterable $this$map$iv = req.getPoints();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    LocEntry it = (LocEntry) item$iv$iv;
                    destination$iv$iv.add(Double.valueOf(INSTANCE.unitX(it.getLng())));
                }
                List xs = (List) destination$iv$iv;
                Iterable $this$map$iv2 = req.getPoints();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    LocEntry it2 = (LocEntry) item$iv$iv2;
                    destination$iv$iv2.add(Double.valueOf(INSTANCE.unitY(it2.getLat())));
                }
                List ys = (List) destination$iv$iv2;
                double sx = CollectionsKt.maxOrThrow((Iterable<Double>) xs) - CollectionsKt.minOrThrow((Iterable<Double>) xs);
                double sy = CollectionsKt.maxOrThrow((Iterable<Double>) ys) - CollectionsKt.minOrThrow((Iterable<Double>) ys);
                if (sx <= 0.0d && sy <= 0.0d) {
                    return 13;
                }
                double z = sx > 0.0d ? Math.min(Double.POSITIVE_INFINITY, MathKt.log2(((double) req.getWidthPx()) / ((((double) 256) * sx) * 1.25d))) : Double.POSITIVE_INFINITY;
                if (sy > 0.0d) {
                    z = Math.min(z, MathKt.log2(((double) req.getHeightPx()) / ((((double) 256) * sy) * 1.25d)));
                }
                return RangesKt.coerceIn((int) Math.floor(z), 6, 16);
        }
    }

    private final Bitmap fetchTile(Context context, int z, int x, int y) {
        Bitmap bmp;
        int maxT = (1 << z) - 1;
        if (y < 0 || y > maxT) {
            return null;
        }
        int xw = (((x % (maxT + 1)) + maxT) + 1) % (maxT + 1);
        File dir = new File(tileDir(context), z + "/" + xw);
        File file = new File(dir, y + ".png");
        if (file.isFile() && file.length() > 0) {
            try {
                Bitmap it = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (it != null) {
                    return it;
                }
            } catch (Throwable th) {
            }
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://tile.openstreetmap.org/" + z + "/" + xw + "/" + y + ".png").openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
            conn.setConnectTimeout(8000);
            conn.setReadTimeout(8000);
            conn.setRequestProperty("User-Agent", "FoldDesktop/0.3.20 (Android launcher; footprint map)");
            conn.setInstanceFollowRedirects(true);
            InputStream inputStream = conn.getInputStream();
            try {
                InputStream it2 = inputStream;
                Intrinsics.checkNotNull(it2);
                byte[] bytes = ByteStreamsKt.readBytes(it2);
                CloseableKt.closeFinally(inputStream, null);
                conn.disconnect();
                if ((bytes.length == 0) || (bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length)) == null) {
                    return null;
                }
                try {
                    if (!dir.isDirectory()) {
                        dir.mkdirs();
                    }
                    FileOutputStream it3 = new FileOutputStream(file);
                    try {
                        it3.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(it3, null);
                        tilesSaved++;
                        if (tilesSaved % 50 == 0) {
                            pruneTiles(context);
                        }
                        return bmp;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(it3, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(inputStream, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            return null;
        }
    }

    private final void pruneTiles(Context context) {
        try {
            File root = tileDir(context);
            List files = SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(root), new Function1() { // from class: com.qnaiv.folddesktop.FootprintRenderer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(FootprintRenderer.pruneTiles$lambda$12((File) obj));
                }
            }));
            if (files.size() <= 300) {
                return;
            }
            List $this$sortedBy$iv = files;
            Iterable $this$forEach$iv = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FootprintRenderer$pruneTiles$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it = (File) t;
                    File it2 = (File) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
                }
            }), files.size() - 300);
            for (Object element$iv : $this$forEach$iv) {
                File it = (File) element$iv;
                it.delete();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pruneTiles$lambda$12(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final Bitmap render(Context context, FpRequest req) {
        int w = req.getWidthPx();
        int h = req.getHeightPx();
        if (w < 16 || h < 16) {
            return null;
        }
        if (req.getPoints().isEmpty()) {
            return null;
        }
        int z = pickZoom(req);
        Iterable $this$map$iv = req.getPoints();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable<LocEntry> $this$mapTo$iv$iv = $this$map$iv;
        for (LocEntry it : $this$mapTo$iv$iv) {
            destination$iv$iv.add(Double.valueOf(INSTANCE.worldX(it.getLng(), z)));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
        }
        List xs = (List) destination$iv$iv;
        Iterable<LocEntry> $this$map$iv2 = req.getPoints();
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (LocEntry it2 : $this$map$iv2) {
            destination$iv$iv2.add(Double.valueOf(INSTANCE.worldY(it2.getLat(), z)));
            $this$map$iv2 = $this$map$iv2;
            $i$f$map = $i$f$map;
        }
        List ys = (List) destination$iv$iv2;
        double d = 2;
        double cx = (CollectionsKt.minOrThrow((Iterable<Double>) xs) + CollectionsKt.maxOrThrow((Iterable<Double>) xs)) / d;
        double cy = (CollectionsKt.minOrThrow((Iterable<Double>) ys) + CollectionsKt.maxOrThrow((Iterable<Double>) ys)) / d;
        double ox = cx - (((double) w) / 2.0d);
        double oy = cy - (((double) h) / 2.0d);
        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas canvas = new Canvas(bmp);
        canvas.drawColor(-987416);
        int maxT = (1 << z) - 1;
        Canvas canvas2 = canvas;
        double d2 = 256;
        List xs2 = xs;
        int z2 = z;
        int tx0 = (int) Math.floor(ox / d2);
        List xs3 = ys;
        double d3 = 1;
        int tx1 = (int) Math.floor(((ox + ((double) w)) - d3) / d2);
        int ty0 = (int) Math.floor(oy / d2);
        int ty1 = (int) Math.floor(((((double) h) + oy) - d3) / d2);
        int fetched = 0;
        Paint tilePaint = new Paint(2);
        List tiles = new ArrayList();
        int tx = tx0;
        if (tx <= tx1) {
            while (true) {
                int h2 = h;
                int ty = ty0;
                if (ty <= ty1) {
                    while (true) {
                        if (ty >= 0 && ty <= maxT) {
                            tiles.add(TuplesKt.to(Integer.valueOf(tx), Integer.valueOf(ty)));
                        }
                        if (ty == ty1) {
                            break;
                        }
                        ty++;
                        maxT = maxT;
                        tx0 = tx0;
                        ty0 = ty0;
                    }
                } else {
                    maxT = maxT;
                    tx0 = tx0;
                    ty0 = ty0;
                }
                if (tx == tx1) {
                    break;
                }
                tx++;
                maxT = maxT;
                h = h2;
                tx0 = tx0;
                ty0 = ty0;
            }
        } else {
            maxT = maxT;
        }
        final double ctx = cx / d2;
        final double cty = cy / d2;
        if (tiles.size() > 1) {
            CollectionsKt.sortWith(tiles, new Comparator() { // from class: com.qnaiv.folddesktop.FootprintRenderer$render$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Pair pair = (Pair) t;
                    int tx2 = ((Number) pair.component1()).intValue();
                    int ty2 = ((Number) pair.component2()).intValue();
                    double dx = (((double) tx2) + 0.5d) - ctx;
                    double dy = (((double) ty2) + 0.5d) - cty;
                    Double dValueOf = Double.valueOf((dx * dx) + (dy * dy));
                    Pair pair2 = (Pair) t2;
                    int tx3 = ((Number) pair2.component1()).intValue();
                    int ty3 = ((Number) pair2.component2()).intValue();
                    double dx2 = (((double) tx3) + 0.5d) - ctx;
                    double dy2 = (((double) ty3) + 0.5d) - cty;
                    return ComparisonsKt.compareValues(dValueOf, Double.valueOf((dx2 * dx2) + (dy2 * dy2)));
                }
            });
        }
        Iterator it3 = tiles.iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) it3.next();
            int tx2 = ((Number) pair.component1()).intValue();
            int ty2 = ((Number) pair.component2()).intValue();
            if (fetched >= 24) {
                break;
            }
            it3 = it3;
            z2 = z2;
            Bitmap tile = fetchTile(context, z2, tx2, ty2);
            if (tile != null) {
                fetched++;
                Canvas canvas3 = canvas2;
                canvas3.drawBitmap(tile, (float) (((double) (tx2 * 256)) - ox), (float) (((double) (ty2 * 256)) - oy), tilePaint);
                canvas2 = canvas3;
                ctx = ctx;
            }
        }
        if (fetched == 0) {
            return null;
        }
        grade(bmp);
        Iterable $this$map$iv3 = CollectionsKt.getIndices(req.getPoints());
        int $i$f$map2 = 0;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        Iterator<Integer> it4 = $this$map$iv3.iterator();
        while (it4.hasNext()) {
            int item$iv$iv = ((IntIterator) it4).nextInt();
            Iterable $this$map$iv4 = $this$map$iv3;
            List xs4 = xs2;
            int i = $i$f$map2;
            int fetched2 = fetched;
            List ys2 = xs3;
            destination$iv$iv3.add(TuplesKt.to(Float.valueOf((float) (((Number) xs4.get(item$iv$iv)).doubleValue() - ox)), Float.valueOf((float) (((Number) ys2.get(item$iv$iv)).doubleValue() - oy))));
            $i$f$map2 = i;
            ty1 = ty1;
            $this$map$iv3 = $this$map$iv4;
            xs2 = xs4;
            xs3 = ys2;
            fetched = fetched2;
        }
        List pts = (List) destination$iv$iv3;
        drawOverlays(canvas2, req, pts);
        return bmp;
    }

    private final void grade(Bitmap bmp) {
        int w = bmp.getWidth();
        int h = bmp.getHeight();
        int[] px = new int[w * h];
        bmp.getPixels(px, 0, w, 0, 0, w, h);
        int i = 0;
        int length = px.length;
        double sum = 0.0d;
        while (i < length) {
            int c = px[i];
            int r = (c >> 16) & 255;
            int g = (c >> 8) & 255;
            int b = c & 255;
            double lum = (((double) r) * 0.299d) + (((double) g) * 0.587d) + (((double) b) * 0.114d);
            int r2 = grade$clamp(((((double) r) - lum) * 0.32d) + lum);
            int g2 = grade$clamp(((((double) g) - lum) * 0.32d) + lum);
            int b2 = grade$clamp(((((double) b) - lum) * 0.32d) + lum);
            int r3 = grade$clamp(((double) r2) * 1.06d);
            int g3 = grade$clamp(((double) g2) * 1.06d);
            int b3 = grade$clamp(((double) b2) * 1.06d);
            int r4 = grade$clamp((((double) r3) * 0.82d) + 43.739999999999995d);
            int g4 = grade$clamp((((double) g3) * 0.82d) + 42.839999999999996d);
            int b4 = grade$clamp((((double) b3) * 0.82d) + 40.68d);
            px[i] = (-16777216) | (r4 << 16) | (g4 << 8) | b4;
            sum += (((double) r4) * 0.299d) + (((double) g4) * 0.587d) + (((double) b4) * 0.114d);
            i++;
            w = w;
        }
        int w2 = w;
        double mean = sum / ((double) px.length);
        int length2 = px.length;
        for (int i2 = 0; i2 < length2; i2++) {
            int c2 = px[i2];
            int r5 = (c2 >> 16) & 255;
            int g5 = (c2 >> 8) & 255;
            int b5 = c2 & 255;
            int r6 = grade$clamp(((((double) r5) - mean) * 0.94d) + mean);
            int g6 = grade$clamp(((((double) g5) - mean) * 0.94d) + mean);
            int b6 = grade$clamp(((((double) b5) - mean) * 0.94d) + mean);
            px[i2] = (grade$clamp((((double) r6) * 0.84d) + 39.2d) << 16) | ViewCompat.MEASURED_STATE_MASK | (grade$clamp((((double) g6) * 0.84d) + 38.56d) << 8) | grade$clamp((((double) b6) * 0.84d) + 36.800000000000004d);
        }
        bmp.setPixels(px, 0, w2, 0, 0, w2, h);
    }

    private static final int grade$clamp(double v) {
        return RangesKt.coerceIn((int) v, 0, 255);
    }

    private final void drawOverlays(Canvas canvas, FpRequest req, List<Pair<Float, Float>> pts) {
        char c;
        float d = req.getDpPx();
        int accent = req.getAccentArgb();
        Paint paint = new Paint(1);
        int i = -197641;
        if (req.getMode() == 1) {
            float radius = Math.max(req.getWidthPx() * 0.11f, 26.0f * d);
            for (Pair<Float, Float> pair : pts) {
                float x = pair.component1().floatValue();
                float y = pair.component2().floatValue();
                RadialGradient grad = new RadialGradient(x, y, radius, (accent & ViewCompat.MEASURED_SIZE_MASK) | 1761607680, accent & ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP);
                paint.setShader(grad);
                canvas.drawCircle(x, y, radius, paint);
            }
            paint.setShader(null);
            for (Pair<Float, Float> pair2 : pts) {
                float x2 = pair2.component1().floatValue();
                float y2 = pair2.component2().floatValue();
                paint.setColor(-197641);
                canvas.drawCircle(x2, y2, 4.4f * d, paint);
                paint.setColor(accent);
                canvas.drawCircle(x2, y2, 2.9f * d, paint);
            }
        }
        if (req.getMode() == 0 && pts.size() >= 2) {
            Path path = new Path();
            path.moveTo(pts.get(0).getFirst().floatValue(), pts.get(0).getSecond().floatValue());
            int size = pts.size();
            for (int i2 = 1; i2 < size; i2++) {
                path.lineTo(pts.get(i2).getFirst().floatValue(), pts.get(i2).getSecond().floatValue());
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(d * 3.0f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor((16777215 & accent) | (-352321536));
            canvas.drawPath(path, paint);
            paint.setStyle(Paint.Style.FILL);
        }
        float f = 4.0f;
        if (req.getMode() == 0 || req.getMode() == 2) {
            List<Pair<Float, Float>> $this$forEachIndexed$iv = pts;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair3 = (Pair) item$iv;
                float x3 = ((Number) pair3.component1()).floatValue();
                float y3 = ((Number) pair3.component2()).floatValue();
                boolean last = index$iv == CollectionsKt.getLastIndex(pts);
                if (last) {
                    paint.setColor(i);
                    canvas.drawCircle(x3, y3, d * 5.5f, paint);
                    paint.setColor(accent);
                    canvas.drawCircle(x3, y3, d * f, paint);
                    c = CharCompanionObject.MIN_VALUE;
                } else {
                    paint.setColor(accent);
                    canvas.drawCircle(x3, y3, 4.5f * d, paint);
                    paint.setColor(-197641);
                    c = CharCompanionObject.MIN_VALUE;
                    canvas.drawCircle(x3, y3, d * 3.0f, paint);
                }
                index$iv = index$iv2;
                f = 4.0f;
                i = -197641;
            }
        }
        if (req.getMode() == 3) {
            Pair pair4 = (Pair) CollectionsKt.last((List) pts);
            float x4 = ((Number) pair4.component1()).floatValue();
            float y4 = ((Number) pair4.component2()).floatValue();
            paint.setColor(-197641);
            canvas.drawCircle(x4, y4, 5.5f * d, paint);
            paint.setColor(accent);
            canvas.drawCircle(x4, y4, 4.0f * d, paint);
        }
        drawLabels(canvas, req, pts);
        Paint chipPaint = new Paint(1);
        chipPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        chipPaint.setTextSize(req.getSpPx() * 11.5f);
        chipPaint.setColor(req.getInkArgb());
        drawPill(canvas, req.getChip(), d * 10.0f, d * 10.0f, chipPaint, d, false);
        drawAttribution(canvas, req);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    private final void drawLabels(Canvas canvas, FpRequest req, List<Pair<Float, Float>> pts) {
        List<LocEntry> list;
        RectF chosen;
        RectF fallback;
        RectF rect;
        float left;
        RectF fallback2;
        boolean clash;
        boolean z;
        int i = 2;
        if (req.getMode() == 0 || req.getMode() == 2) {
            boolean z2 = true;
            List<LocEntry> labelPoints = !req.getLabelPoints().isEmpty() ? req.getLabelPoints() : (req.getMode() == 2 && (req.getPoints().isEmpty() ^ true)) ? CollectionsKt.listOf(CollectionsKt.last((List) req.getPoints())) : CollectionsKt.emptyList();
            if (labelPoints.isEmpty()) {
                return;
            }
            float d = req.getDpPx();
            Paint $this$drawLabels_u24lambda_u2421 = new Paint(1);
            $this$drawLabels_u24lambda_u2421.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
            $this$drawLabels_u24lambda_u2421.setTextSize(req.getSpPx() * 11.0f);
            $this$drawLabels_u24lambda_u2421.setColor(req.getInkArgb());
            Iterable placed = (List) new ArrayList();
            float chipW = $this$drawLabels_u24lambda_u2421.measureText(req.getChip()) + (30.0f * d);
            ((Collection) placed).add(new RectF(d * 6.0f, d * 6.0f, (6.0f * d) + chipW, 40.0f * d));
            for (LocEntry target : labelPoints) {
                String label = target.getLabel();
                if (!StringsKt.isBlank(label)) {
                    int index$iv = 0;
                    Iterator<LocEntry> it = req.getPoints().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            index$iv = -1;
                            break;
                        }
                        Object item$iv = it.next();
                        LocEntry it2 = (LocEntry) item$iv;
                        if (it2.getTs() != target.getTs()) {
                            z = false;
                        } else if (!(it2.getLat() == target.getLat() ? z2 : false)) {
                            z = false;
                        } else if (it2.getLng() == target.getLng() ? z2 : false) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        } else {
                            index$iv++;
                        }
                    }
                    int i2 = index$iv;
                    if (i2 >= 0) {
                        Pair<Float, Float> pair = pts.get(i2);
                        float x = pair.component1().floatValue();
                        float y = pair.component2().floatValue();
                        float tw = $this$drawLabels_u24lambda_u2421.measureText(label);
                        float pw = tw + (14.0f * d);
                        float ph = $this$drawLabels_u24lambda_u2421.getTextSize() + (7.0f * d);
                        float f = i;
                        float left2 = RangesKt.coerceIn(x - (pw / f), d * 4.0f, Math.max(d * 4.0f, (req.getWidthPx() - pw) - (d * 4.0f)));
                        float step = ph + (d * 4.0f);
                        List tops = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((y - (d * 11.5f)) - ph), Float.valueOf(y + (d * 11.5f)), Float.valueOf(((y - (d * 11.5f)) - ph) - step), Float.valueOf(y + (d * 11.5f) + step), Float.valueOf(((y - (d * 11.5f)) - ph) - (f * step)), Float.valueOf(y + (11.5f * d) + (f * step))});
                        RectF chosen2 = null;
                        RectF fallback3 = null;
                        Iterator it3 = tops.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                list = labelPoints;
                                chosen = chosen2;
                                fallback = fallback3;
                                break;
                            }
                            float rawTop = ((Number) it3.next()).floatValue();
                            list = labelPoints;
                            float step2 = step;
                            RectF chosen3 = chosen2;
                            float top = RangesKt.coerceIn(rawTop, d * 4.0f, Math.max(d * 4.0f, (req.getHeightPx() - ph) - (d * 4.0f)));
                            RectF rect2 = new RectF(left2, top, left2 + pw, top + ph);
                            RectF fallback4 = rect2;
                            Iterable $this$any$iv = placed;
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                left = left2;
                                fallback2 = fallback4;
                                clash = false;
                            } else {
                                Iterator it4 = $this$any$iv.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        left = left2;
                                        fallback2 = fallback4;
                                        clash = false;
                                        break;
                                    }
                                    Object element$iv = it4.next();
                                    Iterator it5 = it4;
                                    left = left2;
                                    Iterable $this$any$iv2 = $this$any$iv;
                                    fallback2 = fallback4;
                                    float rawTop2 = rawTop;
                                    if (RectF.intersects(new RectF(rect2.left - (d * 3.0f), rect2.top - (d * 3.0f), rect2.right + (d * 3.0f), rect2.bottom + (3.0f * d)), (RectF) element$iv)) {
                                        clash = true;
                                        break;
                                    }
                                    it4 = it5;
                                    left2 = left;
                                    $this$any$iv = $this$any$iv2;
                                    fallback4 = fallback2;
                                    rawTop = rawTop2;
                                }
                            }
                            if (!clash) {
                                chosen = rect2;
                                fallback = fallback2;
                                break;
                            } else {
                                labelPoints = list;
                                step = step2;
                                chosen2 = chosen3;
                                left2 = left;
                                fallback3 = fallback2;
                            }
                        }
                        if (chosen != null) {
                            rect = chosen;
                        } else if (fallback == null) {
                            i = 2;
                            z2 = true;
                            labelPoints = list;
                        } else {
                            rect = fallback;
                        }
                        ((Collection) placed).add(rect);
                        drawPillRect(canvas, rect, $this$drawLabels_u24lambda_u2421, label, d);
                        i = 2;
                        z2 = true;
                        labelPoints = list;
                    } else {
                        i = i;
                    }
                }
            }
        }
    }

    private final RectF drawPill(Canvas canvas, String text, float left, float top, Paint textPaint, float d, boolean centered) {
        RectF rectF;
        float tw = textPaint.measureText(text);
        float pw = tw + (14.0f * d);
        float ph = textPaint.getTextSize() + (7.0f * d);
        if (!centered) {
            rectF = new RectF(left, top, left + pw, top + ph);
        } else {
            float f = 2;
            rectF = new RectF(left - (pw / f), top, (pw / f) + left, top + ph);
        }
        RectF rect = rectF;
        drawPillRect(canvas, rect, textPaint, text, d);
        return rect;
    }

    private final void drawPillRect(Canvas canvas, RectF rect, Paint textPaint, String text, float d) {
        Paint bg = new Paint(1);
        bg.setColor(-197641);
        bg.setAlpha(242);
        float f = 2;
        canvas.drawRoundRect(rect, rect.height() / f, rect.height() / f, bg);
        Paint.FontMetrics fm = textPaint.getFontMetrics();
        float baseline = rect.centerY() - ((fm.ascent + fm.descent) / f);
        canvas.drawText(text, rect.left + (7.0f * d), baseline, textPaint);
    }

    private final void drawAttribution(Canvas canvas, FpRequest req) {
        float d = req.getDpPx();
        Paint paint = new Paint(1);
        paint.setTypeface(Typeface.SANS_SERIF);
        paint.setTextSize(req.getSpPx() * 8.5f);
        paint.setColor(req.getInkArgb());
        paint.setAlpha(205);
        float tw = paint.measureText("© OpenStreetMap contributors");
        float padX = d * 5.0f;
        float padY = 2.5f * d;
        float f = 2;
        RectF rect = new RectF(((req.getWidthPx() - tw) - (padX * f)) - (d * 5.0f), ((req.getHeightPx() - paint.getTextSize()) - (padY * f)) - (d * 5.0f), req.getWidthPx() - (d * 5.0f), req.getHeightPx() - (5.0f * d));
        Paint $this$drawAttribution_u24lambda_u2426 = new Paint(1);
        $this$drawAttribution_u24lambda_u2426.setColor(-197641);
        $this$drawAttribution_u24lambda_u2426.setAlpha(150);
        canvas.drawRoundRect(rect, d * 3.0f, 3.0f * d, $this$drawAttribution_u24lambda_u2426);
        Paint.FontMetrics fm = paint.getFontMetrics();
        float baseline = rect.centerY() - ((fm.ascent + fm.descent) / f);
        canvas.drawText("© OpenStreetMap contributors", rect.left + padX, baseline, paint);
    }
}
