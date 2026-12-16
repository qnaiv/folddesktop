package com.qnaiv.folddesktop;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.Process;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Foreground-session reconstruction from UsageEvents, shared by every part of
 * the usage analysis screen (per-app totals, launch counts, "swamp" apps with
 * long single sessions, time-band aggregation).
 *
 * Session definition (fixed by design):
 *  - a session runs from MOVE_TO_FOREGROUND to the matching MOVE_TO_BACKGROUND
 *    of the same package;
 *  - if the same package comes back to the foreground within 30 seconds, the
 *    gap is treated as a brief leave and merged into the same session.
 */
public final class UsageData {

    private static final long MERGE_GAP_MS = 30_000L;
    private static final long MIN_SESSION_MS = 1_000L;

    private UsageData() {}

    public static final class Session {
        public final String pkg;
        public long startMs;
        public long endMs;
        Session(String p, long s, long e) { pkg = p; startMs = s; endMs = e; }
        public long durationMs() { return Math.max(0, endMs - startMs); }
    }

    public static final class AppAgg {
        public String pkg;
        public long totalMs;
        public int launches;
        public long longestMs;
        public long avgMs;
    }

    public static boolean hasAccess(Context ctx) {
        try {
            AppOpsManager ops = (AppOpsManager) ctx.getSystemService(Context.APP_OPS_SERVICE);
            if (ops == null) return false;
            int mode = ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS,
                    Process.myUid(), ctx.getPackageName());
            return mode == AppOpsManager.MODE_ALLOWED;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean excluded(Context ctx, String pkg) {
        return pkg == null
                || pkg.equals(ctx.getPackageName())
                || pkg.equals("com.android.systemui")
                || pkg.equals("android");
    }

    /**
     * All merged foreground sessions intersecting [fromMs, toMs], clipped to
     * that range, sorted by start. Empty when usage access is not granted.
     */
    public static List<Session> loadSessions(Context ctx, long fromMs, long toMs) {
        List<Session> out = new ArrayList<>();
        if (ctx == null || toMs <= fromMs || !hasAccess(ctx)) return out;
        UsageStatsManager usm = (UsageStatsManager) ctx.getSystemService(Context.USAGE_STATS_SERVICE);
        if (usm == null) return out;
        Map<String, Long> open = new HashMap<>();
        Map<String, List<Session>> raw = new HashMap<>();
        UsageEvents events;
        try {
            events = usm.queryEvents(fromMs, toMs);
        } catch (Throwable ignored) {
            return out;
        }
        if (events == null) return out;
        UsageEvents.Event ev = new UsageEvents.Event();
        while (events.hasNextEvent()) {
            events.getNextEvent(ev);
            String pkg = ev.getPackageName();
            if (excluded(ctx, pkg)) continue;
            int type = ev.getEventType();
            long ts = ev.getTimeStamp();
            if (type == UsageEvents.Event.MOVE_TO_FOREGROUND) {
                if (!open.containsKey(pkg)) open.put(pkg, ts);
            } else if (type == UsageEvents.Event.MOVE_TO_BACKGROUND) {
                Long st = open.remove(pkg);
                if (st != null && ts > st) {
                    List<Session> l = raw.get(pkg);
                    if (l == null) { l = new ArrayList<>(); raw.put(pkg, l); }
                    l.add(new Session(pkg, st, ts));
                }
            }
        }
        for (Map.Entry<String, Long> e : open.entrySet()) {
            List<Session> l = raw.get(e.getKey());
            if (l == null) { l = new ArrayList<>(); raw.put(e.getKey(), l); }
            l.add(new Session(e.getKey(), e.getValue(), toMs));
        }
        for (List<Session> l : raw.values()) {
            Collections.sort(l, new Comparator<Session>() {
                @Override
                public int compare(Session a, Session b) {
                    return Long.compare(a.startMs, b.startMs);
                }
            });
            Session cur = null;
            for (Session s : l) {
                if (cur != null && s.startMs - cur.endMs <= MERGE_GAP_MS) {
                    if (s.endMs > cur.endMs) cur.endMs = s.endMs;
                } else {
                    if (cur != null && cur.durationMs() >= MIN_SESSION_MS) out.add(clip(cur, fromMs, toMs));
                    cur = new Session(s.pkg, s.startMs, s.endMs);
                }
            }
            if (cur != null && cur.durationMs() >= MIN_SESSION_MS) out.add(clip(cur, fromMs, toMs));
        }
        Collections.sort(out, new Comparator<Session>() {
            @Override
            public int compare(Session a, Session b) {
                return Long.compare(a.startMs, b.startMs);
            }
        });
        return out;
    }

    private static Session clip(Session s, long fromMs, long toMs) {
        return new Session(s.pkg, Math.max(s.startMs, fromMs), Math.min(s.endMs, toMs));
    }

    /** Aggregate sessions (already clipped to the desired range) per package. */
    public static List<AppAgg> aggregate(List<Session> sessions) {
        Map<String, AppAgg> map = new HashMap<>();
        Map<String, Long> sumForAvg = new HashMap<>();
        Map<String, Integer> cntForAvg = new HashMap<>();
        for (Session s : sessions) {
            AppAgg a = map.get(s.pkg);
            if (a == null) {
                a = new AppAgg();
                a.pkg = s.pkg;
                map.put(s.pkg, a);
                sumForAvg.put(s.pkg, 0L);
                cntForAvg.put(s.pkg, 0);
            }
            long d = s.durationMs();
            a.totalMs += d;
            a.launches++;
            if (d > a.longestMs) a.longestMs = d;
            if (d >= 60_000L) {
                sumForAvg.put(s.pkg, sumForAvg.get(s.pkg) + d);
                cntForAvg.put(s.pkg, cntForAvg.get(s.pkg) + 1);
            }
        }
        List<AppAgg> out = new ArrayList<>(map.values());
        for (AppAgg a : out) {
            int c = cntForAvg.get(a.pkg);
            a.avgMs = c > 0 ? sumForAvg.get(a.pkg) / c : 0;
        }
        return out;
    }

    public static List<Session> inRange(List<Session> sessions, long fromMs, long toMs) {
        List<Session> out = new ArrayList<>();
        for (Session s : sessions) {
            if (s.endMs > fromMs && s.startMs < toMs) {
                out.add(new Session(s.pkg, Math.max(s.startMs, fromMs), Math.min(s.endMs, toMs)));
            }
        }
        return out;
    }

    public static long dayStartMs(long t) {
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.setTimeInMillis(t);
        c.set(java.util.Calendar.HOUR_OF_DAY, 0);
        c.set(java.util.Calendar.MINUTE, 0);
        c.set(java.util.Calendar.SECOND, 0);
        c.set(java.util.Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }

    /** First session of the day at/after 04:00 (the morning's first app). */
    public static Session firstOfMorning(List<Session> daySessions, long dayStart) {
        long from = dayStart + 4L * 3600_000L;
        long to = dayStart + 24L * 3600_000L;
        Session best = null;
        for (Session s : daySessions) {
            if (s.startMs >= from && s.startMs < to) {
                if (best == null || s.startMs < best.startMs) best = s;
            }
        }
        return best;
    }

    /** End time of the last session that ends within the given day (fallback bedtime anchor). */
    public static long lastSessionEndOfDay(List<Session> daySessions, long dayStart) {
        long to = dayStart + 24L * 3600_000L;
        long best = -1;
        for (Session s : daySessions) {
            if (s.endMs > dayStart && s.endMs <= to && s.endMs > best) best = s.endMs;
        }
        return best;
    }
}
