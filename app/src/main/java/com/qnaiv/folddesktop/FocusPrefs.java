package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Direct read/write access to the base app's "focus" SharedPreferences, used
 * by the analysis screen's direct links into restriction settings:
 *  - "caps"    : JSON {package: dailyMinutes} — per-app caps
 *  - "allowed" : comma-joined packages — night-restriction allowlist
 * Removing a package from "allowed" makes it a night-restriction target;
 * the base guard reads the same keys, so changes take effect as-is.
 */
public final class FocusPrefs {

    private FocusPrefs() {}

    private static SharedPreferences sp(Context ctx) {
        return ctx.getSharedPreferences("focus", Context.MODE_PRIVATE);
    }

    public static void setCap(Context ctx, String pkg, Integer minutesOrNull) {
        try {
            SharedPreferences s = sp(ctx);
            String raw = s.getString("caps", "");
            JSONObject o = (raw == null || raw.isEmpty()) ? new JSONObject() : new JSONObject(raw);
            if (minutesOrNull == null) o.remove(pkg);
            else o.put(pkg, minutesOrNull.intValue());
            s.edit().putString("caps", o.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static Integer getCap(Context ctx, String pkg) {
        try {
            String raw = sp(ctx).getString("caps", "");
            if (raw == null || raw.isEmpty()) return null;
            JSONObject o = new JSONObject(raw);
            if (o.has(pkg)) return o.getInt(pkg);
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static List<String> allowedList(Context ctx) {
        List<String> out = new ArrayList<>();
        try {
            String raw = sp(ctx).getString("allowed", "");
            if (raw != null && !raw.isEmpty()) {
                for (String p : raw.split(",")) {
                    String t = p.trim();
                    if (!t.isEmpty()) out.add(t);
                }
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static boolean isAllowedAtNight(Context ctx, String pkg) {
        return allowedList(ctx).contains(pkg);
    }

    public static void setAllowedAtNight(Context ctx, String pkg, boolean allowed) {
        try {
            List<String> list = allowedList(ctx);
            if (allowed) {
                if (!list.contains(pkg)) list.add(pkg);
            } else {
                list.remove(pkg);
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(list.get(i));
            }
            sp(ctx).edit().putString("allowed", sb.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static void setAllowedList(Context ctx, List<String> pkgs) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < pkgs.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(pkgs.get(i));
            }
            sp(ctx).edit().putString("allowed", sb.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------ night band

    public static boolean nightOn(Context ctx) {
        try {
            return sp(ctx).getBoolean("nightOn", false);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** Mirrors FocusStore.setNightOn: turning on stamps nightSince (once),
     *  turning off clears it. */
    public static void setNightOn(Context ctx, boolean on) {
        try {
            SharedPreferences s = sp(ctx);
            SharedPreferences.Editor e = s.edit().putBoolean("nightOn", on);
            if (on && s.getLong("nightSince", 0L) == 0L) {
                e.putLong("nightSince", System.currentTimeMillis());
            }
            if (!on) e.putLong("nightSince", 0L);
            e.apply();
        } catch (Throwable ignored) {
        }
    }

    /** Windows as [startMin, endMin] pairs. Falls back to the legacy
     *  nightStart/nightEnd ints (23:30 / 6:30) when no JSON list exists,
     *  exactly like FocusStore.nightWindows. */
    public static List<int[]> nightWindows(Context ctx) {
        List<int[]> out = new ArrayList<>();
        try {
            SharedPreferences s = sp(ctx);
            String raw = s.getString("nightWindows", null);
            if (raw != null) {
                JSONArray arr = new JSONArray(raw);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.getJSONObject(i);
                    out.add(new int[]{o.getInt("s"), o.getInt("e")});
                }
            } else {
                out.add(new int[]{s.getInt("nightStart", 1410), s.getInt("nightEnd", 390)});
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    /** Mirrors FocusStore.setNightWindows: also mirrors the first window
     *  into the legacy nightStart/nightEnd ints. */
    public static void setNightWindows(Context ctx, List<int[]> windows) {
        try {
            JSONArray arr = new JSONArray();
            for (int[] w : windows) {
                arr.put(new JSONObject().put("s", w[0]).put("e", w[1]));
            }
            SharedPreferences.Editor e = sp(ctx).edit().putString("nightWindows", arr.toString());
            if (!windows.isEmpty()) {
                e.putInt("nightStart", windows.get(0)[0]).putInt("nightEnd", windows.get(0)[1]);
            }
            e.apply();
        } catch (Throwable ignored) {
        }
    }

    public static boolean inWindow(int nowMin, int s, int e) {
        if (s == e) return false;
        if (s < e) return nowMin >= s && nowMin < e;
        return nowMin >= s || nowMin < e;
    }

    /** The window containing nowMin, or null. */
    public static int[] containingWindow(Context ctx, int nowMin) {
        for (int[] w : nightWindows(ctx)) {
            if (inWindow(nowMin, w[0], w[1])) return w;
        }
        return null;
    }

    public static boolean nightActiveNow(Context ctx, int nowMin) {
        return nightOn(ctx) && containingWindow(ctx, nowMin) != null;
    }

    // ------------------------------------------------------------------ caps

    /** Category caps as {categoryId: minutes} from "catCaps". */
    public static Map<Integer, Integer> catCaps(Context ctx) {
        Map<Integer, Integer> out = new LinkedHashMap<>();
        try {
            String raw = sp(ctx).getString("catCaps", "");
            if (raw == null || raw.isEmpty()) return out;
            JSONObject o = new JSONObject(raw);
            Iterator<String> it = o.keys();
            while (it.hasNext()) {
                String k = it.next();
                try {
                    out.put(Integer.parseInt(k), o.getInt(k));
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void setCatCap(Context ctx, int cat, Integer minutesOrNull) {
        try {
            Map<Integer, Integer> m = catCaps(ctx);
            if (minutesOrNull == null) m.remove(cat);
            else m.put(cat, minutesOrNull);
            JSONObject o = new JSONObject();
            for (Map.Entry<Integer, Integer> e : m.entrySet()) {
                o.put(String.valueOf(e.getKey()), e.getValue().intValue());
            }
            sp(ctx).edit().putString("catCaps", o.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    /** Per-app category overrides as {package: categoryId} from "catOverride". */
    public static Map<String, Integer> catOverrides(Context ctx) {
        Map<String, Integer> out = new LinkedHashMap<>();
        try {
            String raw = sp(ctx).getString("catOverride", "");
            if (raw == null || raw.isEmpty()) return out;
            JSONObject o = new JSONObject(raw);
            Iterator<String> it = o.keys();
            while (it.hasNext()) {
                String k = it.next();
                out.put(k, o.getInt(k));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void setCatOverride(Context ctx, String pkg, Integer catOrNull) {
        try {
            Map<String, Integer> m = catOverrides(ctx);
            if (catOrNull == null) m.remove(pkg);
            else m.put(pkg, catOrNull);
            JSONObject o = new JSONObject();
            for (Map.Entry<String, Integer> e : m.entrySet()) {
                o.put(e.getKey(), e.getValue().intValue());
            }
            sp(ctx).edit().putString("catOverride", o.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    /** All per-app caps as {package: minutes} from "caps". */
    public static Map<String, Integer> caps(Context ctx) {
        Map<String, Integer> out = new LinkedHashMap<>();
        try {
            String raw = sp(ctx).getString("caps", "");
            if (raw == null || raw.isEmpty()) return out;
            JSONObject o = new JSONObject(raw);
            Iterator<String> it = o.keys();
            while (it.hasNext()) {
                String k = it.next();
                out.put(k, o.getInt(k));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    // ------------------------------------------------------------ pomodoro

    public static int pomoFocus(Context ctx) {
        try { return sp(ctx).getInt("pomoFocus", 25); } catch (Throwable ignored) { return 25; }
    }

    public static int pomoBreak(Context ctx) {
        try { return sp(ctx).getInt("pomoBreak", 5); } catch (Throwable ignored) { return 5; }
    }

    public static int pomoRound(Context ctx) {
        try { return sp(ctx).getInt("pomoRound", 4); } catch (Throwable ignored) { return 4; }
    }

    public static int goalSets(Context ctx) {
        try { return sp(ctx).getInt("goalSets", 8); } catch (Throwable ignored) { return 8; }
    }

    public static void setPomo(Context ctx, int focus, int brk, int round, int goal) {
        try {
            sp(ctx).edit().putInt("pomoFocus", focus).putInt("pomoBreak", brk)
                    .putInt("pomoRound", round).putInt("goalSets", goal).apply();
        } catch (Throwable ignored) {
        }
    }

    // ----------------------------------------------------------------- earn

    public static boolean earnOn(Context ctx) {
        try { return sp(ctx).getBoolean("earnOn", true); } catch (Throwable ignored) { return true; }
    }

    public static void setEarnOn(Context ctx, boolean on) {
        try { sp(ctx).edit().putBoolean("earnOn", on).apply(); } catch (Throwable ignored) { }
    }

    public static int earnRate(Context ctx) {
        try {
            int v = sp(ctx).getInt("earnRate", 10);
            return Math.max(5, Math.min(25, v));
        } catch (Throwable ignored) {
            return 10;
        }
    }

    public static void setEarnRate(Context ctx, int min) {
        try {
            sp(ctx).edit().putInt("earnRate", Math.max(5, Math.min(25, min))).apply();
        } catch (Throwable ignored) {
        }
    }

    private static String todayStr() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    /** Minutes earned today (FocusStore.earnedTodayMin). */
    public static int earnedTodayMin(Context ctx) {
        try {
            SharedPreferences s = sp(ctx);
            if (todayStr().equals(s.getString("earnDate", ""))) return s.getInt("earnTotal", 0);
        } catch (Throwable ignored) {
        }
        return 0;
    }

    /** Minutes of the earned pool already used today. */
    public static int poolUsedMinToday(Context ctx) {
        try {
            SharedPreferences s = sp(ctx);
            if (todayStr().equals(s.getString("poolDate", ""))) {
                return (int) (s.getLong("poolUsedSec", 0L) / 60L);
            }
        } catch (Throwable ignored) {
        }
        return 0;
    }

    public static int poolRemainingMin(Context ctx) {
        long sec = ((long) earnedTodayMin(ctx)) * 60L;
        try {
            SharedPreferences s = sp(ctx);
            if (todayStr().equals(s.getString("poolDate", ""))) sec -= s.getLong("poolUsedSec", 0L);
        } catch (Throwable ignored) {
        }
        return (int) (Math.max(0L, sec) / 60L);
    }

    // --------------------------------------------------------------- breath

    public static boolean breathOn(Context ctx) {
        try { return sp(ctx).getBoolean("breathOn", true); } catch (Throwable ignored) { return true; }
    }

    public static void setBreathOn(Context ctx, boolean on) {
        try { sp(ctx).edit().putBoolean("breathOn", on).apply(); } catch (Throwable ignored) { }
    }

    public static int breathSec(Context ctx) {
        try { return sp(ctx).getInt("breathSec", 6); } catch (Throwable ignored) { return 6; }
    }

    public static void setBreathSec(Context ctx, int sec) {
        try { sp(ctx).edit().putInt("breathSec", sec).apply(); } catch (Throwable ignored) { }
    }

    // -------------------------------------------------------------- sessions

    /** [totalFocusMinutes, totalSets] recorded today in "sessions". */
    public static int[] todayFocusTotals(Context ctx) {
        int min = 0, sets = 0;
        try {
            String raw = sp(ctx).getString("sessions", "");
            if (raw != null && !raw.isEmpty()) {
                JSONArray arr = new JSONArray(raw);
                java.util.Calendar dayStart = java.util.Calendar.getInstance();
                dayStart.set(java.util.Calendar.HOUR_OF_DAY, 0);
                dayStart.set(java.util.Calendar.MINUTE, 0);
                dayStart.set(java.util.Calendar.SECOND, 0);
                dayStart.set(java.util.Calendar.MILLISECOND, 0);
                long from = dayStart.getTimeInMillis();
                long to = from + 24L * 60L * 60L * 1000L;
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.getJSONObject(i);
                    long t = o.getLong("t");
                    if (t >= from && t < to) {
                        min += o.optInt("m", 0);
                        sets += o.optInt("s", 0);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return new int[]{min, sets};
    }
}
