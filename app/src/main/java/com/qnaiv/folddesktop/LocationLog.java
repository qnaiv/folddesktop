package com.qnaiv.folddesktop;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.HandlerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u0017J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u001a\u0010)\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J*\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u000bH\u0002J*\u00101\u001a\u0004\u0018\u00010+2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u000bH\u0002J\u0012\u00102\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020.H\u0002J\"\u00103\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u000bH\u0002J \u00104\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00192\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H\u0002J\u0010\u0010=\u001a\u00020\u00052\u0006\u00109\u001a\u00020:H\u0002J\u000e\u0010>\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J \u0010C\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+2\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0010\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000bH\u0002J(\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u0002062\u0006\u0010I\u001a\u0002062\u0006\u0010J\u001a\u0002062\u0006\u0010K\u001a\u000206H\u0002J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010<\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/qnaiv/folddesktop/LocationLog;", "", "<init>", "()V", "PREFS", "", "KEY", "KEY_LAST_SAMPLE", "MAX", "", "KEEP_MS", "", "SAMPLE_GAP_MS", "STALE_MS", "MOVE_M", "", "KEY_ALARM_NEXT", "ALARM_REQ", "KEY_LABEL_TOWN", "sampling", "Ljava/util/concurrent/atomic/AtomicBoolean;", "relabeling", "hasPermission", "", "context", "Landroid/content/Context;", "hasBackgroundPermission", "entries", "", "Lcom/qnaiv/folddesktop/LocEntry;", "maybeSample", "", "ensureAlarmScheduled", "force", "scheduleNext", "ctx", "alarmPendingIntent", "Landroid/app/PendingIntent;", "onAlarm", "sampleOnce", "sampleActive", "finishWith", "loc", "Landroid/location/Location;", "activeFix", "lm", "Landroid/location/LocationManager;", "provider", "timeoutSec", "currentLocation", "lastKnown", "singleUpdate", "geocodeLabel", "lat", "", "lng", "labelFromAddress", "a", "Landroid/location/Address;", "townHead", "raw", "townFromAddressLine", "relabelOnce", "saveAll", "sp", "Landroid/content/SharedPreferences;", "list", "record", "label", "dayStartMsOf", "ms", "distanceM", "lat1", "lng1", "lat2", "lng2", "parse", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocationLog {
    private static final int ALARM_REQ = 7331;
    private static final long KEEP_MS = 1209600000;
    private static final String KEY = "items";
    private static final String KEY_ALARM_NEXT = "alarm_next";
    private static final String KEY_LABEL_TOWN = "label_town_v3";
    private static final String KEY_LAST_SAMPLE = "last_sample";
    private static final int MAX = 200;
    private static final float MOVE_M = 400.0f;
    private static final String PREFS = "loclog";
    private static final long SAMPLE_GAP_MS = 900000;
    private static final long STALE_MS = 1800000;
    public static final LocationLog INSTANCE = new LocationLog();
    private static final AtomicBoolean sampling = new AtomicBoolean(false);
    private static final AtomicBoolean relabeling = new AtomicBoolean(false);
    public static final int $stable = 8;

    private LocationLog() {
    }

    public final boolean hasPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean hasBackgroundPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
    }

    public final List<LocEntry> entries(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sp = context.getSharedPreferences(PREFS, 0);
        long now = System.currentTimeMillis();
        String string = sp.getString(KEY, "");
        Iterable $this$filter$iv = parse(string != null ? string : "");
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            LocEntry it = (LocEntry) element$iv$iv;
            if (now - it.getTs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.LocationLog$entries$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                LocEntry it2 = (LocEntry) t;
                LocEntry it3 = (LocEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getTs()), Long.valueOf(it3.getTs()));
            }
        });
    }

    public final void maybeSample(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            final Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            if (hasPermission(ctx)) {
                SharedPreferences sp = ctx.getSharedPreferences(PREFS, 0);
                long now = System.currentTimeMillis();
                if (now - sp.getLong(KEY_LAST_SAMPLE, 0L) >= SAMPLE_GAP_MS && sampling.compareAndSet(false, true)) {
                    sp.edit().putLong(KEY_LAST_SAMPLE, now).apply();
                    new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.LocationLog$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            LocationLog.maybeSample$lambda$2(ctx);
                        }
                    }).start();
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeSample$lambda$2(Context $ctx) {
        try {
            LocationLog locationLog = INSTANCE;
            Intrinsics.checkNotNull($ctx);
            locationLog.sampleOnce($ctx);
        } catch (Throwable th) {
        }
        sampling.set(false);
    }

    public static /* synthetic */ void ensureAlarmScheduled$default(LocationLog locationLog, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        locationLog.ensureAlarmScheduled(context, z);
    }

    public final void ensureAlarmScheduled(Context context, boolean force) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Context ctx = context.getApplicationContext();
            Intrinsics.checkNotNull(ctx);
            if (hasPermission(ctx)) {
                if (!force) {
                    SharedPreferences sp = ctx.getSharedPreferences(PREFS, 0);
                    if (sp.getLong(KEY_ALARM_NEXT, 0L) > System.currentTimeMillis()) {
                        return;
                    }
                }
                scheduleNext(ctx);
            }
        } catch (Throwable th) {
        }
    }

    private final void scheduleNext(Context ctx) {
        Object systemService = ctx.getSystemService(NotificationCompat.CATEGORY_ALARM);
        AlarmManager am = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (am == null) {
            return;
        }
        long trigger = System.currentTimeMillis() + SAMPLE_GAP_MS;
        am.setAndAllowWhileIdle(0, trigger, alarmPendingIntent(ctx));
        ctx.getSharedPreferences(PREFS, 0).edit().putLong(KEY_ALARM_NEXT, trigger).apply();
    }

    private final PendingIntent alarmPendingIntent(Context ctx) {
        Intent intent = new Intent(ctx, (Class<?>) LocAlarmReceiver.class);
        PendingIntent broadcast = PendingIntent.getBroadcast(ctx, ALARM_REQ, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void onAlarm(Context context) {
        AtomicBoolean atomicBoolean;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Context ctx = context.getApplicationContext();
            SharedPreferences sp = ctx.getSharedPreferences(PREFS, 0);
            Intrinsics.checkNotNull(ctx);
            if (!hasPermission(ctx)) {
                sp.edit().putLong(KEY_ALARM_NEXT, 0L).apply();
                return;
            }
            scheduleNext(ctx);
            long now = System.currentTimeMillis();
            if (now - sp.getLong(KEY_LAST_SAMPLE, 0L) >= SAMPLE_GAP_MS && sampling.compareAndSet(false, true)) {
                sp.edit().putLong(KEY_LAST_SAMPLE, now).apply();
                try {
                    sampleActive(ctx);
                    atomicBoolean = sampling;
                } catch (Throwable th) {
                    atomicBoolean = sampling;
                }
                atomicBoolean.set(false);
            }
        } catch (Throwable th2) {
        }
    }

    private final void sampleOnce(Context ctx) {
        Location fresh;
        Object systemService = ctx.getSystemService("location");
        LocationManager lm = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (lm == null) {
            return;
        }
        Location loc = lastKnown(lm);
        long now = System.currentTimeMillis();
        if ((loc == null || now - loc.getTime() > STALE_MS) && (fresh = singleUpdate(lm, "network", 12L)) != null) {
            loc = fresh;
        }
        finishWith(ctx, loc);
    }

    private final void sampleActive(Context ctx) {
        Object systemService = ctx.getSystemService("location");
        LocationManager lm = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (lm == null) {
            return;
        }
        Location loc = activeFix(ctx, lm, "network", 12L);
        if (loc == null) {
            loc = activeFix(ctx, lm, "gps", 8L);
        }
        if (loc == null) {
            loc = lastKnown(lm);
        }
        finishWith(ctx, loc);
    }

    private final void finishWith(Context ctx, Location loc) {
        if (loc != null && System.currentTimeMillis() - loc.getTime() <= STALE_MS) {
            String label = geocodeLabel(ctx, loc.getLatitude(), loc.getLongitude());
            record(ctx, loc, label);
        }
    }

    private final Location activeFix(Context ctx, LocationManager lm, String provider, long timeoutSec) {
        Location locationSingleUpdate = null;
        try {
            if (!lm.isProviderEnabled(provider)) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                locationSingleUpdate = currentLocation(ctx, lm, provider, timeoutSec);
            } else {
                locationSingleUpdate = singleUpdate(lm, provider, timeoutSec);
            }
        } catch (Throwable th) {
        }
        return locationSingleUpdate;
    }

    private final Location currentLocation(Context ctx, LocationManager lm, String provider, long timeoutSec) {
        try {
            final CountDownLatch latch = new CountDownLatch(1);
            final AtomicReference ref = new AtomicReference(null);
            CancellationSignal signal = new CancellationSignal();
            lm.getCurrentLocation(provider, signal, ContextCompat.getMainExecutor(ctx), new Consumer() { // from class: com.qnaiv.folddesktop.LocationLog$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    LocationLog.currentLocation$lambda$3(ref, latch, (Location) obj);
                }
            });
            if (!latch.await(timeoutSec, TimeUnit.SECONDS)) {
                try {
                    signal.cancel();
                } catch (Throwable th) {
                }
            }
            return (Location) ref.get();
        } catch (Throwable th2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void currentLocation$lambda$3(AtomicReference $ref, CountDownLatch $latch, Location l) {
        if (l != null) {
            $ref.set(l);
        }
        $latch.countDown();
    }

    private final Location lastKnown(LocationManager lm) {
        Location best = null;
        for (String p : CollectionsKt.listOf((Object[]) new String[]{"network", "gps"})) {
            try {
                Location l = lm.getLastKnownLocation(p);
                if (l != null && (best == null || l.getTime() > best.getTime())) {
                    best = l;
                }
            } catch (Throwable th) {
            }
        }
        return best;
    }

    private final Location singleUpdate(LocationManager lm, String provider, long timeoutSec) {
        try {
            if (!lm.isProviderEnabled(provider)) {
                return null;
            }
            final CountDownLatch latch = new CountDownLatch(1);
            final AtomicReference ref = new AtomicReference(null);
            LocationListener locationListener = new LocationListener() { // from class: com.qnaiv.folddesktop.LocationLog$singleUpdate$listener$1
                @Override // android.location.LocationListener
                public void onLocationChanged(Location l) {
                    Intrinsics.checkNotNullParameter(l, "l");
                    ref.set(l);
                    latch.countDown();
                }

                @Override // android.location.LocationListener
                public void onProviderEnabled(String p) {
                    Intrinsics.checkNotNullParameter(p, "p");
                }

                @Override // android.location.LocationListener
                public void onProviderDisabled(String p) {
                    Intrinsics.checkNotNullParameter(p, "p");
                    latch.countDown();
                }

                @Override // android.location.LocationListener
                @Deprecated(message = "Deprecated in the framework")
                public void onStatusChanged(String p, int s, Bundle e) {
                }
            };
            HandlerThread ht = new HandlerThread("loclog-single");
            ht.start();
            try {
                lm.requestSingleUpdate(provider, locationListener, ht.getLooper());
                latch.await(timeoutSec, TimeUnit.SECONDS);
                return (Location) ref.get();
            } finally {
                try {
                    lm.removeUpdates(locationListener);
                } catch (Throwable th) {
                }
                ht.quitSafely();
            }
        } catch (Throwable th2) {
            return null;
        }
    }

    private final String geocodeLabel(Context ctx, double lat, double lng) {
        Address a;
        try {
            List<Address> fromLocation = new Geocoder(ctx, Locale.JAPAN).getFromLocation(lat, lng, 1);
            if (fromLocation != null && (a = (Address) CollectionsKt.firstOrNull((List) fromLocation)) != null) {
                return labelFromAddress(a);
            }
            return "不明な場所";
        } catch (Throwable th) {
            return "不明な場所";
        }
    }

    private final String labelFromAddress(Address a) {
        String city;
        String subLocality = a.getSubLocality();
        boolean z = true;
        if (subLocality == null || StringsKt.isBlank(subLocality)) {
            String locality = a.getLocality();
            if (locality == null || StringsKt.isBlank(locality)) {
                String adminArea = a.getAdminArea();
                if (adminArea != null && !StringsKt.isBlank(adminArea)) {
                    z = false;
                }
                if (z) {
                    return "不明な場所";
                }
                String adminArea2 = a.getAdminArea();
                Intrinsics.checkNotNull(adminArea2);
                city = StringsKt.trim((CharSequence) adminArea2).toString();
            } else {
                String locality2 = a.getLocality();
                Intrinsics.checkNotNull(locality2);
                city = StringsKt.trim((CharSequence) locality2).toString();
            }
        } else {
            String subLocality2 = a.getSubLocality();
            Intrinsics.checkNotNull(subLocality2);
            city = StringsKt.trim((CharSequence) subLocality2).toString();
        }
        String thoroughfare = a.getThoroughfare();
        String string = thoroughfare != null ? StringsKt.trim((CharSequence) thoroughfare).toString() : null;
        if (string == null) {
            string = "";
        }
        String town = townHead(string);
        if (StringsKt.isBlank(town)) {
            town = townHead(townFromAddressLine(a));
        }
        if (StringsKt.startsWith$default(town, city, false, 2, (Object) null)) {
            town = StringsKt.trim((CharSequence) StringsKt.removePrefix(town, (CharSequence) city)).toString();
        }
        if (StringsKt.isBlank(town) || Intrinsics.areEqual(town, city) || StringsKt.contains$default((CharSequence) city, (CharSequence) town, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) town, (CharSequence) city, false, 2, (Object) null)) {
            return city;
        }
        return city + town;
    }

    private final String townHead(String raw) {
        String s = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.isBlank(s)) {
            return "";
        }
        String $this$indexOfFirst$iv = s;
        int index$iv = 0;
        int length = $this$indexOfFirst$iv.length();
        while (true) {
            if (index$iv < length) {
                char it = $this$indexOfFirst$iv.charAt(index$iv);
                boolean z = true;
                if (!('0' <= it && it < ':')) {
                    if (!(65296 <= it && it < 65306)) {
                        z = false;
                    }
                }
                if (z) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int digitAt = index$iv;
        if (digitAt >= 0) {
            String strSubstring = s.substring(0, digitAt);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            s = strSubstring;
        }
        MatchResult kanjiChome = Regex.find$default(new Regex("[一二三四五六七八九十]+丁目"), s, 0, 2, null);
        if (kanjiChome != null) {
            String strSubstring2 = s.substring(0, kanjiChome.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            s = strSubstring2;
        }
        int chomeAt = StringsKt.indexOf$default((CharSequence) s, "丁目", 0, false, 6, (Object) null);
        if (chomeAt >= 0) {
            String strSubstring3 = s.substring(0, chomeAt);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            s = strSubstring3;
        }
        return StringsKt.trimEnd(s, ' ', 12288, 12289, '-', 65293);
    }

    private final String townFromAddressLine(Address a) {
        String addressLine;
        String rest;
        try {
            addressLine = a.getAddressLine(0);
        } catch (Throwable th) {
            addressLine = null;
        }
        if (addressLine != null) {
            rest = StringsKt.trim((CharSequence) addressLine).toString();
        } else {
            rest = null;
        }
        if (rest == null) {
            rest = "";
        }
        if (StringsKt.isBlank(rest)) {
            return "";
        }
        if (StringsKt.startsWith$default(rest, "日本", false, 2, (Object) null)) {
            rest = StringsKt.trimStart(StringsKt.removePrefix(rest, (CharSequence) "日本"), 12289, ' ', 12288, 12306);
        }
        String rest2 = new Regex("^[0-9０-９]{3}[-－][0-9０-９]{4}\\s*").replace(rest, "");
        String adminArea = a.getAdminArea();
        String pref = adminArea != null ? StringsKt.trim((CharSequence) adminArea).toString() : null;
        if (pref == null) {
            pref = "";
        }
        if ((!StringsKt.isBlank(pref)) && StringsKt.startsWith$default(rest2, pref, false, 2, (Object) null)) {
            rest2 = StringsKt.removePrefix(rest2, (CharSequence) pref);
        }
        String locality = a.getLocality();
        String loc = locality != null ? StringsKt.trim((CharSequence) locality).toString() : null;
        if (loc == null) {
            loc = "";
        }
        if ((!StringsKt.isBlank(loc)) && StringsKt.startsWith$default(rest2, loc, false, 2, (Object) null)) {
            rest2 = StringsKt.removePrefix(rest2, (CharSequence) loc);
        }
        String subLocality = a.getSubLocality();
        String string = subLocality != null ? StringsKt.trim((CharSequence) subLocality).toString() : null;
        String sub = string != null ? string : "";
        if ((!StringsKt.isBlank(sub)) && StringsKt.startsWith$default(rest2, sub, false, 2, (Object) null)) {
            rest2 = StringsKt.removePrefix(rest2, (CharSequence) sub);
        }
        return StringsKt.trimStart(rest2, ' ', 12288, 12289);
    }

    public final void relabelOnce(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            final Context ctx = context.getApplicationContext();
            final SharedPreferences sp = ctx.getSharedPreferences(PREFS, 0);
            if (!sp.getBoolean(KEY_LABEL_TOWN, false) && relabeling.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.LocationLog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocationLog.relabelOnce$lambda$9(sp, ctx);
                    }
                }).start();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void relabelOnce$lambda$9(SharedPreferences $sp, Context $ctx) {
        LocEntry locEntryCopy;
        String str = "";
        try {
            HashMap finer = new HashMap();
            LocationLog locationLog = INSTANCE;
            String string = $sp.getString(KEY, "");
            if (string == null) {
                string = "";
            }
            for (LocEntry e : locationLog.parse(string)) {
                LocationLog locationLog2 = INSTANCE;
                Intrinsics.checkNotNull($ctx);
                String nl = locationLog2.geocodeLabel($ctx, e.getLat(), e.getLng());
                if (!Intrinsics.areEqual(nl, "不明な場所") && !Intrinsics.areEqual(nl, e.getLabel())) {
                    finer.put(Long.valueOf(e.getTs()), nl);
                }
            }
            if (!finer.isEmpty()) {
                long now = System.currentTimeMillis();
                LocationLog locationLog3 = INSTANCE;
                String string2 = $sp.getString(KEY, "");
                if (string2 != null) {
                    str = string2;
                }
                Iterable $this$filter$iv = locationLog3.parse(str);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    if (now - ((LocEntry) element$iv$iv).getTs() < KEEP_MS) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    LocEntry e2 = (LocEntry) item$iv$iv;
                    String it = (String) finer.get(Long.valueOf(e2.getTs()));
                    if (it == null || (locEntryCopy = e2.copy((7 & 1) != 0 ? e2.ts : 0L, (7 & 2) != 0 ? e2.lat : 0.0d, (7 & 4) != 0 ? e2.lng : 0.0d, (7 & 8) != 0 ? e2.label : it)) == null) {
                        locEntryCopy = e2;
                    }
                    destination$iv$iv2.add(locEntryCopy);
                }
                Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
                List merged = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.LocationLog$relabelOnce$lambda$9$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        LocEntry it2 = (LocEntry) t;
                        LocEntry it3 = (LocEntry) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(it2.getTs()), Long.valueOf(it3.getTs()));
                    }
                });
                LocationLog locationLog4 = INSTANCE;
                Intrinsics.checkNotNull($sp);
                locationLog4.saveAll($sp, CollectionsKt.takeLast(merged, 200));
            }
            $sp.edit().putBoolean(KEY_LABEL_TOWN, true).apply();
        } catch (Throwable th) {
        }
        relabeling.set(false);
    }

    private final void saveAll(SharedPreferences sp, List<LocEntry> list) {
        JSONArray arr = new JSONArray();
        List<LocEntry> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            LocEntry it = (LocEntry) element$iv;
            arr.put(new JSONObject().put("t", it.getTs()).put("a", it.getLat()).put("o", it.getLng()).put("l", it.getLabel()));
        }
        sp.edit().putString(KEY, arr.toString()).apply();
    }

    private final void record(Context ctx, Location loc, String label) {
        long ts;
        boolean z = false;
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, 0);
        long now = System.currentTimeMillis();
        String string = sp.getString(KEY, "");
        Iterable $this$filter$iv = parse(string != null ? string : "");
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            LocEntry it2 = (LocEntry) element$iv$iv;
            if (now - it2.getTs() < KEEP_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List list = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.LocationLog$record$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                LocEntry it3 = (LocEntry) t;
                LocEntry it4 = (LocEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it3.getTs()), Long.valueOf(it4.getTs()));
            }
        }));
        long j = ((long) 60000) + now;
        long time = loc.getTime();
        long ts2 = (1L > time ? 1 : (1L == time ? 0 : -1)) <= 0 && (time > j ? 1 : (time == j ? 0 : -1)) < 0 ? loc.getTime() : now;
        LocEntry anchor = (LocEntry) CollectionsKt.lastOrNull(list);
        boolean firstOfDay = anchor == null || dayStartMsOf(anchor.getTs()) < dayStartMsOf(ts2);
        if (anchor != null) {
            ts = ts2;
            if (distanceM(anchor.getLat(), anchor.getLng(), loc.getLatitude(), loc.getLongitude()) >= 400.0f) {
                z = true;
            }
        } else {
            ts = ts2;
        }
        boolean moved = z;
        if (firstOfDay || moved) {
            list.add(new LocEntry(ts, loc.getLatitude(), loc.getLongitude(), label));
            Intrinsics.checkNotNull(sp);
            List $this$sortedBy$iv2 = list;
            saveAll(sp, CollectionsKt.takeLast(CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.qnaiv.folddesktop.LocationLog$record$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    LocEntry it3 = (LocEntry) t;
                    LocEntry it4 = (LocEntry) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it3.getTs()), Long.valueOf(it4.getTs()));
                }
            }), 200));
        }
    }

    private final long dayStartMsOf(long ms) {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(ms);
        c.set(11, 0);
        c.set(12, 0);
        c.set(13, 0);
        c.set(14, 0);
        return c.getTimeInMillis();
    }

    private final float distanceM(double lat1, double lng1, double lat2, double lng2) {
        float[] out = new float[1];
        Location.distanceBetween(lat1, lng1, lat2, lng2, out);
        return out[0];
    }

    private final List<LocEntry> parse(String raw) {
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
                double d = o.getDouble("a");
                double d2 = o.getDouble("o");
                JSONArray arr2 = arr;
                String strOptString = o.optString("l", "不明な場所");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                destination$iv$iv.add(new LocEntry(j, d, d2, strOptString));
                arr = arr2;
            }
            return (List) destination$iv$iv;
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }
}
