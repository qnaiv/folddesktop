package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Direct read/write access to the base app's "habit" SharedPreferences,
 * byte-compatible with HabitStore:
 *  - "gateOn"     : boolean — habit gate master switch
 *  - "exercises"  : JSON [{id, name}] (legacy {id, name, type, target}
 *                   entries are read with HabitStore.legacyText semantics)
 *  - "rules"      : JSON [{id, ex, s, e}] — exercise x time-band combos
 *  - "targetCats" : comma-joined category ids the gate applies to
 *  - "appOverride": JSON {package: "in"|"out"} — per-app gate exceptions
 * The base HabitStore reads the same keys, so edits take effect as-is.
 */
public final class HabitPrefs {

    private HabitPrefs() {}

    private static SharedPreferences sp(Context ctx) {
        return ctx.getSharedPreferences("habit", Context.MODE_PRIVATE);
    }

    public static boolean gateOn(Context ctx) {
        try { return sp(ctx).getBoolean("gateOn", false); } catch (Throwable ignored) { return false; }
    }

    public static void setGateOn(Context ctx, boolean on) {
        try { sp(ctx).edit().putBoolean("gateOn", on).apply(); } catch (Throwable ignored) { }
    }

    // ------------------------------------------------------------- exercises

    public static final class ExerciseItem {
        public String id;
        public String name;
        ExerciseItem(String id, String name) { this.id = id; this.name = name; }
    }

    public static List<ExerciseItem> exercises(Context ctx) {
        List<ExerciseItem> out = new ArrayList<>();
        try {
            String raw = sp(ctx).getString("exercises", "");
            if (raw == null || raw.trim().isEmpty()) return out;
            JSONArray arr = new JSONArray(raw);
            boolean legacy = false;
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                if (o.has("type")) legacy = true;
                out.add(new ExerciseItem(o.getString("id"), legacyText(o)));
            }
            if (legacy) saveExercises(ctx, out);
        } catch (Throwable ignored) {
        }
        return out;
    }

    /** HabitStore.legacyText: folds a legacy {type, target} into the name. */
    private static String legacyText(JSONObject o) {
        try {
            String name = o.getString("name");
            if (!o.has("type")) return name;
            int target = o.optInt("target", 0);
            if (target <= 0) return name;
            String type = o.optString("type", "");
            if ("walk".equals(type)) return name + " " + target + "km";
            if ("count".equals(type)) return name + " " + target + "回";
            return name + " " + target + "分";
        } catch (Throwable ignored) {
            return "";
        }
    }

    public static void saveExercises(Context ctx, List<ExerciseItem> list) {
        try {
            JSONArray arr = new JSONArray();
            for (ExerciseItem e : list) {
                arr.put(new JSONObject().put("id", e.id).put("name", e.name));
            }
            sp(ctx).edit().putString("exercises", arr.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static String exerciseName(Context ctx, String id) {
        for (ExerciseItem e : exercises(ctx)) {
            if (e.id.equals(id)) return e.name;
        }
        return "(削除済み)";
    }

    /** Mirrors HabitStore.deleteExercise: also drops rules using it. */
    public static void deleteExercise(Context ctx, String id) {
        List<ExerciseItem> kept = new ArrayList<>();
        for (ExerciseItem e : exercises(ctx)) if (!e.id.equals(id)) kept.add(e);
        saveExercises(ctx, kept);
        List<RuleItem> keptRules = new ArrayList<>();
        for (RuleItem r : rules(ctx)) if (!r.exerciseId.equals(id)) keptRules.add(r);
        saveRules(ctx, keptRules);
    }

    // ----------------------------------------------------------------- rules

    public static final class RuleItem {
        public String id;
        public String exerciseId;
        public int startMin;
        public int endMin;
        RuleItem(String id, String exerciseId, int s, int e) {
            this.id = id; this.exerciseId = exerciseId; this.startMin = s; this.endMin = e;
        }
    }

    public static List<RuleItem> rules(Context ctx) {
        List<RuleItem> out = new ArrayList<>();
        try {
            String raw = sp(ctx).getString("rules", "");
            if (raw == null || raw.trim().isEmpty()) return out;
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                out.add(new RuleItem(o.getString("id"), o.getString("ex"),
                        o.getInt("s"), o.getInt("e")));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void saveRules(Context ctx, List<RuleItem> list) {
        try {
            JSONArray arr = new JSONArray();
            for (RuleItem r : list) {
                arr.put(new JSONObject().put("id", r.id).put("ex", r.exerciseId)
                        .put("s", r.startMin).put("e", r.endMin));
            }
            sp(ctx).edit().putString("rules", arr.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static void deleteRule(Context ctx, String id) {
        List<RuleItem> kept = new ArrayList<>();
        for (RuleItem r : rules(ctx)) if (!r.id.equals(id)) kept.add(r);
        saveRules(ctx, kept);
    }

    // ------------------------------------------------------------ targetCats

    public static Set<Integer> targetCats(Context ctx) {
        Set<Integer> out = new LinkedHashSet<>();
        try {
            String raw = sp(ctx).getString("targetCats", null);
            if (raw != null && !raw.trim().isEmpty()) {
                for (String p : raw.split(",")) {
                    String t = p.trim();
                    if (!t.isEmpty()) {
                        try { out.add(Integer.parseInt(t)); } catch (NumberFormatException ignored) { }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void setTargetCats(Context ctx, Set<Integer> cats) {
        try {
            StringBuilder sb = new StringBuilder();
            boolean first = true;
            for (Integer c : cats) {
                if (!first) sb.append(",");
                sb.append(c.intValue());
                first = false;
            }
            sp(ctx).edit().putString("targetCats", sb.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------ appOverride

    /** {package: TRUE="in" (always gated), FALSE="out" (never gated)}. */
    public static Map<String, Boolean> appOverrides(Context ctx) {
        Map<String, Boolean> out = new LinkedHashMap<>();
        try {
            String raw = sp(ctx).getString("appOverride", "");
            if (raw == null || raw.trim().isEmpty()) return out;
            JSONObject o = new JSONObject(raw);
            java.util.Iterator<String> it = o.keys();
            while (it.hasNext()) {
                String k = it.next();
                out.put(k, "in".equals(o.getString(k)));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    /** v: TRUE → "in", FALSE → "out", null → remove (back to automatic). */
    public static void setAppOverride(Context ctx, String pkg, Boolean v) {
        try {
            Map<String, Boolean> m = appOverrides(ctx);
            if (v == null) m.remove(pkg);
            else m.put(pkg, v);
            JSONObject o = new JSONObject();
            for (Map.Entry<String, Boolean> e : m.entrySet()) {
                o.put(e.getKey(), e.getValue() ? "in" : "out");
            }
            sp(ctx).edit().putString("appOverride", o.toString()).apply();
        } catch (Throwable ignored) {
        }
    }
}
