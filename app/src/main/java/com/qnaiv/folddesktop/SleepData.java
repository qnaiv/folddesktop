package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.health.connect.HealthConnectException;
import android.health.connect.HealthConnectManager;
import android.health.connect.ReadRecordsRequestUsingFilters;
import android.health.connect.ReadRecordsResponse;
import android.health.connect.TimeRangeFilter;
import android.health.connect.datatypes.Record;
import android.health.connect.datatypes.SleepSessionRecord;
import android.os.OutcomeReceiver;

import org.json.JSONArray;
import org.json.JSONObject;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Sleep data via the platform Health Connect APIs (android.health.connect).
 *
 * Reads SleepSessionRecords with the app's own READ_SLEEP permission, reduces
 * them to one "main" session per noon-to-noon night, and caches the result in
 * SharedPreferences ("sleep_cache") so synchronous callers (home card, usage
 * analysis) can render without touching the async Health Connect API.
 *
 * No permission / no data / no Health Connect on the device -> cache stays
 * empty and every accessor returns null; callers must hide their UI then.
 */
public final class SleepData {

    public static final String PERMISSION = "android.permission.health.READ_SLEEP";
    private static final String PREFS = "sleep_cache";
    private static final long STALE_MS = 30L * 60L * 1000L;
    private static final long MIN_MAIN_SLEEP_MS = 90L * 60L * 1000L;

    private static final ExecutorService EXEC = Executors.newSingleThreadExecutor();
    private static volatile boolean fetching = false;
    private static volatile Context appCtx = null;

    private SleepData() {}

    /** One night's main sleep session (epoch millis). */
    public static final class Night {
        public final long startMs;
        public final long endMs;
        Night(long s, long e) { startMs = s; endMs = e; }
        public long durationMs() { return Math.max(0, endMs - startMs); }
    }

    /** Application context without a hook: cached from any call, else ActivityThread. */
    public static Context appContext() {
        Context c = appCtx;
        if (c != null) return c;
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Object app = at.getMethod("currentApplication").invoke(null);
            if (app instanceof Context) {
                appCtx = ((Context) app).getApplicationContext();
                return appCtx;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static void rememberContext(Context ctx) {
        if (ctx != null) appCtx = ctx.getApplicationContext();
    }

    /** Ask the user for the READ_SLEEP permission from an Activity. */
    public static void requestPermission(android.app.Activity activity, int requestCode) {
        if (activity == null) return;
        try {
            activity.requestPermissions(new String[]{PERMISSION}, requestCode);
        } catch (Throwable ignored) {
        }
    }

    public static boolean hasPermission(Context ctx) {
        if (ctx == null) return false;
        try {
            return ctx.checkSelfPermission(PERMISSION)
                    == android.content.pm.PackageManager.PERMISSION_GRANTED;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static SharedPreferences sp(Context ctx) {
        return ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    /** Cached nights, oldest first. Empty when nothing usable is cached. */
    public static List<Night> cachedNights(Context ctx) {
        List<Night> out = new ArrayList<>();
        if (ctx == null) return out;
        try {
            String raw = sp(ctx).getString("nights", "");
            if (raw == null || raw.isEmpty()) return out;
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                out.add(new Night(o.getLong("s"), o.getLong("e")));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static boolean hasData(Context ctx) {
        return !cachedNights(ctx).isEmpty();
    }

    /** The most recent night (by end time). */
    public static Night lastNight(Context ctx) {
        List<Night> ns = cachedNights(ctx);
        return ns.isEmpty() ? null : ns.get(ns.size() - 1);
    }

    /** The night before the most recent one (for the day-over-day line). */
    public static Night prevNight(Context ctx) {
        List<Night> ns = cachedNights(ctx);
        return ns.size() < 2 ? null : ns.get(ns.size() - 2);
    }

    /**
     * The cached night whose session starts in the noon-to-noon window that
     * contains the evening of {@code anyMs} (i.e. the night that "belongs" to
     * that calendar date's evening). Null when not cached.
     */
    public static Night nightOfEvening(Context ctx, long anyMs) {
        ZoneId zone = ZoneId.systemDefault();
        LocalDate d = Instant.ofEpochMilli(anyMs).atZone(zone).toLocalDate();
        long from = d.atTime(12, 0).atZone(zone).toInstant().toEpochMilli();
        long to = d.plusDays(1).atTime(12, 0).atZone(zone).toInstant().toEpochMilli();
        for (Night n : cachedNights(ctx)) {
            if (n.startMs >= from && n.startMs < to) return n;
        }
        return null;
    }

    /** Minutes of day of the first night-restriction window start (the week's goal). */
    public static int goalStartMin(Context ctx) {
        try {
            SharedPreferences f = ctx.getSharedPreferences("focus", Context.MODE_PRIVATE);
            String raw = f.getString("nightWindows", null);
            if (raw != null) {
                JSONArray arr = new JSONArray(raw);
                if (arr.length() > 0) return arr.getJSONObject(0).getInt("s");
            }
            return f.getInt("nightStart", 1410);
        } catch (Throwable ignored) {
            return 1410;
        }
    }

    /** "Minutes since noon" on the bedtime axis (21:00 -> 540, 2:30 -> 870). */
    public static int bedtimeAxisMin(long startMs) {
        ZoneId zone = ZoneId.systemDefault();
        java.time.LocalDateTime t = java.time.LocalDateTime.ofInstant(Instant.ofEpochMilli(startMs), zone);
        int min = t.getHour() * 60 + t.getMinute();
        int v = min - 12 * 60;
        if (v < 0) v += 24 * 60;
        return v;
    }

    /** Neutral day-over-day phrase, e.g. "昨日より23分早く寝た". Null when not computable. */
    public static String dayOverDayPhrase(Context ctx) {
        Night last = lastNight(ctx);
        Night prev = prevNight(ctx);
        if (last == null || prev == null) return null;
        int diff = bedtimeAxisMin(prev.startMs) - bedtimeAxisMin(last.startMs);
        if (diff >= 5) return "昨日より" + diff + "分早く寝た";
        if (diff <= -5) return "昨日より" + (-diff) + "分遅く寝た";
        return "昨日とほぼ同じ時刻に寝た";
    }

    /** Kick off an async refresh when the cache is stale. Safe to call often. */
    public static void refreshIfStale(Context ctx) {
        if (ctx == null) return;
        rememberContext(ctx);
        if (!hasPermission(ctx)) return;
        long updated = 0;
        try {
            updated = sp(ctx).getLong("updatedAt", 0);
        } catch (Throwable ignored) {
        }
        if (System.currentTimeMillis() - updated < STALE_MS) return;
        refreshAsync(ctx);
    }

    public static void refreshAsync(final Context ctx) {
        if (ctx == null || fetching) return;
        if (!hasPermission(ctx)) return;
        final Context app = ctx.getApplicationContext();
        fetching = true;
        EXEC.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    fetchNow(app);
                } finally {
                    fetching = false;
                }
            }
        });
    }

    private static void fetchNow(final Context app) {
        final HealthConnectManager mgr;
        try {
            mgr = (HealthConnectManager) app.getSystemService(HealthConnectManager.class);
        } catch (Throwable ignored) {
            return;
        }
        if (mgr == null) return;
        Instant now = Instant.now();
        // TimeRangeFilter.between() exists on device but is stripped from the
        // SDK stub jar, so the filter is created reflectively.
        TimeRangeFilter filter;
        try {
            Object f = TimeRangeFilter.class
                    .getMethod("between", Instant.class, Instant.class)
                    .invoke(null, now.minusSeconds(9L * 24 * 3600), now);
            filter = (TimeRangeFilter) f;
        } catch (Throwable ignored) {
            return;
        }
        ReadRecordsRequestUsingFilters<SleepSessionRecord> req =
                new ReadRecordsRequestUsingFilters.Builder<>(SleepSessionRecord.class)
                        .setTimeRangeFilter(filter)
                        .build();
        final java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
        try {
            mgr.readRecords(req, EXEC, new OutcomeReceiver<ReadRecordsResponse<SleepSessionRecord>, HealthConnectException>() {
                @Override
                public void onResult(ReadRecordsResponse<SleepSessionRecord> result) {
                    try {
                        storeSessions(app, result);
                    } catch (Throwable ignored) {
                    }
                    latch.countDown();
                }

                @Override
                public void onError(HealthConnectException e) {
                    latch.countDown();
                }
            });
            latch.await(20, java.util.concurrent.TimeUnit.SECONDS);
        } catch (Throwable ignored) {
        }
    }

    /** Reduce raw sessions to one main session per noon-to-noon night and cache. */
    private static void storeSessions(Context app, ReadRecordsResponse<SleepSessionRecord> result) {
        if (result == null) return;
        List<Night> all = new ArrayList<>();
        for (Record r : result.getRecords()) {
            if (r instanceof SleepSessionRecord) {
                SleepSessionRecord s = (SleepSessionRecord) r;
                long st = s.getStartTime().toEpochMilli();
                long en = s.getEndTime().toEpochMilli();
                if (en > st) all.add(new Night(st, en));
            }
        }
        if (all.isEmpty()) return;
        // Group by noon-to-noon bucket, keep the longest session >= 90 min per bucket.
        ZoneId zone = ZoneId.systemDefault();
        Map<LocalDate, Night> byNight = new LinkedHashMap<>();
        for (Night n : all) {
            if (n.durationMs() < MIN_MAIN_SLEEP_MS) continue;
            LocalDate bucket = Instant.ofEpochMilli(n.startMs).atZone(zone).toLocalDate();
            if (Instant.ofEpochMilli(n.startMs).atZone(zone).getHour() < 12) {
                bucket = bucket.minusDays(1);
            }
            Night cur = byNight.get(bucket);
            if (cur == null || n.durationMs() > cur.durationMs()) byNight.put(bucket, n);
        }
        List<Night> nights = new ArrayList<>(byNight.values());
        Collections.sort(nights, new Comparator<Night>() {
            @Override
            public int compare(Night a, Night b) {
                return Long.compare(a.startMs, b.startMs);
            }
        });
        if (nights.size() > 10) nights = nights.subList(nights.size() - 10, nights.size());
        try {
            JSONArray arr = new JSONArray();
            for (Night n : nights) {
                JSONObject o = new JSONObject();
                o.put("s", n.startMs);
                o.put("e", n.endMs);
                arr.put(o);
            }
            sp(app).edit()
                    .putString("nights", arr.toString())
                    .putLong("updatedAt", System.currentTimeMillis())
                    .apply();
        } catch (Throwable ignored) {
        }
    }
}
