package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.telecom.TelecomManager;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Generalised "restriction with a release condition" mechanism
 * (前提行動の制限), deliberately separate from the habit system: nothing here
 * is recorded as a habit achievement and nothing reaches the grass graph.
 *
 * A rule says: during its daily time window, its target apps cannot be used
 * until the user performs the rule's self-reported check action (for example
 * the preset rule "風呂": from 1:30, game/video apps stay blocked until the
 * user checks "風呂に入った").
 *
 * Rules live in SharedPreferences "gate_rules" (JSON), release state in
 * "gate_state". Enforcement is driven by FocusGuardService through
 * {@link #blocksNow} (patched in via the repack overlay).
 */
public final class GateRules {

    private static final String PREFS = "gate_rules";
    private static final String STATE_PREFS = "gate_state";
    private static final long DAY_MS = 24L * 3600_000L;
    private static final long LAUNCH_THROTTLE_MS = 3000L;

    private static volatile long lastLaunchMs = 0;
    private static volatile long lastLaunchRuleId = -1;

    private GateRules() {}

    public static final class Rule {
        public long id;
        public String title = "";
        public String actionLabel = "";
        public int startMin = 90;      // minutes of day, window start
        public int endMin = 300;       // minutes of day, window end (may wrap past midnight)
        public boolean enabled = true;
        public boolean autoAdvance = false;
        public int baseStartMin = 90;  // startMin at creation, for auto-advance
        public long anchorMs = 0;      // creation time, for auto-advance
        public List<String> pkgs = new ArrayList<>();
        public List<Integer> cats = new ArrayList<>();
    }

    // ------------------------------------------------------------------ prefs

    private static SharedPreferences sp(Context ctx) {
        return ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static List<Rule> load(Context ctx) {
        List<Rule> out = new ArrayList<>();
        try {
            String raw = sp(ctx).getString("rules", "");
            if (raw == null || raw.isEmpty()) return out;
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                Rule r = new Rule();
                r.id = o.getLong("id");
                r.title = o.optString("title", "");
                r.actionLabel = o.optString("action", "");
                r.startMin = o.optInt("start", 90);
                r.endMin = o.optInt("end", 300);
                r.enabled = o.optBoolean("enabled", true);
                r.autoAdvance = o.optBoolean("autoAdvance", false);
                r.baseStartMin = o.optInt("baseStart", r.startMin);
                r.anchorMs = o.optLong("anchor", 0);
                JSONArray pk = o.optJSONArray("pkgs");
                if (pk != null) for (int j = 0; j < pk.length(); j++) r.pkgs.add(pk.getString(j));
                JSONArray ct = o.optJSONArray("cats");
                if (ct != null) for (int j = 0; j < ct.length(); j++) r.cats.add(ct.getInt(j));
                out.add(r);
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void save(Context ctx, List<Rule> rules) {
        try {
            JSONArray arr = new JSONArray();
            for (Rule r : rules) {
                JSONObject o = new JSONObject();
                o.put("id", r.id);
                o.put("title", r.title);
                o.put("action", r.actionLabel);
                o.put("start", r.startMin);
                o.put("end", r.endMin);
                o.put("enabled", r.enabled);
                o.put("autoAdvance", r.autoAdvance);
                o.put("baseStart", r.baseStartMin);
                o.put("anchor", r.anchorMs);
                JSONArray pk = new JSONArray();
                for (String s : r.pkgs) pk.put(s);
                o.put("pkgs", pk);
                JSONArray ct = new JSONArray();
                for (Integer c : r.cats) ct.put(c.intValue());
                o.put("cats", ct);
                arr.put(o);
            }
            sp(ctx).edit().putString("rules", arr.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static Rule findById(Context ctx, long id) {
        for (Rule r : load(ctx)) if (r.id == id) return r;
        return null;
    }

    /** True when at least one rule is enabled (keeps FocusGuardService alive). */
    public static boolean anyEnabled(Context ctx) {
        try {
            ensurePreset(ctx);
            for (Rule r : load(ctx)) if (r.enabled) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** Create the "風呂" preset once (games + video categories, from 1:30). */
    public static void ensurePreset(Context ctx) {
        try {
            SharedPreferences s = sp(ctx);
            if (s.getBoolean("preset_created", false)) return;
            List<Rule> rules = load(ctx);
            Rule r = new Rule();
            r.id = System.currentTimeMillis();
            r.title = "風呂";
            r.actionLabel = "風呂に入った";
            r.startMin = 90;
            r.baseStartMin = 90;
            r.endMin = 300;
            r.anchorMs = System.currentTimeMillis();
            r.enabled = true;
            r.autoAdvance = false;
            r.cats.add(0); // ゲーム
            r.cats.add(2); // 動画
            rules.add(r);
            save(ctx, rules);
            s.edit().putBoolean("preset_created", true).apply();
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------- categories

    /** Category names matching the base app's CategoryResolver ids. */
    public static String categoryName(int cat) {
        switch (cat) {
            case 0: return "ゲーム";
            case 1: return "音楽";
            case 2: return "動画";
            case 3: return "画像";
            case 4: return "SNS";
            case 5: return "ニュース";
            case 6: return "地図";
            case 7: return "仕事";
            default: return "未分類";
        }
    }

    /** Category of an app: user override in "focus" prefs wins, else the declared category. */
    public static int categoryOf(Context ctx, String pkg) {
        try {
            String raw = ctx.getSharedPreferences("focus", Context.MODE_PRIVATE)
                    .getString("catOverride", "");
            if (raw != null && !raw.isEmpty()) {
                JSONObject o = new JSONObject(raw);
                if (o.has(pkg)) return o.getInt(pkg);
            }
        } catch (Throwable ignored) {
        }
        try {
            ApplicationInfo ai = ctx.getPackageManager().getApplicationInfo(pkg, 0);
            return ai.category;
        } catch (Throwable ignored) {
            return -1;
        }
    }

    private static boolean neverBlock(Context ctx, String pkg) {
        if (pkg == null) return true;
        if (pkg.equals(ctx.getPackageName())) return true;
        if (pkg.equals("com.android.systemui")) return true;
        if (pkg.equals("com.android.incallui")) return true;
        if (pkg.equals("com.android.server.telecom")) return true;
        try {
            TelecomManager tm = (TelecomManager) ctx.getSystemService(Context.TELECOM_SERVICE);
            if (tm != null && pkg.equals(tm.getDefaultDialerPackage())) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static boolean matches(Rule r, Context ctx, String pkg) {
        if (r.pkgs.contains(pkg)) return true;
        if (!r.cats.isEmpty()) {
            int cat = categoryOf(ctx, pkg);
            if (r.cats.contains(cat)) return true;
        }
        return false;
    }

    // ---------------------------------------------------------------- windows

    /** Effective start minute after weekly auto-advance (-15 min/week, floor 0:00). */
    public static int effectiveStartMin(Rule r, long now) {
        if (!r.autoAdvance || r.anchorMs <= 0) return r.startMin;
        long weeks = (now - r.anchorMs) / (7L * DAY_MS);
        if (weeks <= 0) return r.startMin;
        long v = (long) r.baseStartMin - 15L * weeks;
        if (v < 0) v = 0;
        return (int) v;
    }

    /**
     * Start epoch-ms of the rule window that contains {@code now}, or -1 when
     * {@code now} is outside every window instance. Windows may wrap midnight.
     */
    public static long activeWindowStart(Rule r, long now) {
        int startMin = effectiveStartMin(r, now);
        int endMin = r.endMin;
        if (startMin == endMin) return -1;
        long today = UsageData.dayStartMs(now);
        for (int off = 0; off >= -1; off--) {
            long ws = today + off * DAY_MS + (long) startMin * 60_000L;
            long we = today + off * DAY_MS + (long) endMin * 60_000L;
            if (we <= ws) we += DAY_MS;
            if (now >= ws && now < we) return ws;
        }
        return -1;
    }

    // ---------------------------------------------------------------- release

    private static String stateKey(long ruleId) {
        return "rel_" + ruleId;
    }

    public static boolean isReleased(Context ctx, long ruleId, long windowStartMs) {
        try {
            return ctx.getSharedPreferences(STATE_PREFS, Context.MODE_PRIVATE)
                    .getLong(stateKey(ruleId), -1) == windowStartMs;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static void markReleased(Context ctx, long ruleId, long windowStartMs) {
        try {
            ctx.getSharedPreferences(STATE_PREFS, Context.MODE_PRIVATE)
                    .edit().putLong(stateKey(ruleId), windowStartMs).apply();
        } catch (Throwable ignored) {
        }
    }

    // -------------------------------------------------------------- enforcing

    /**
     * Called from FocusGuardService.tick() (repack overlay patch) for every
     * foreground package that is not the launcher itself. Returns true when
     * the package is currently blocked by an unreleased gate rule; as a side
     * effect the gate screen is launched (throttled like the base blocks).
     */
    public static boolean blocksNow(Context ctx, String pkg, long now) {
        if (ctx == null || neverBlock(ctx, pkg)) return false;
        try {
            ensurePreset(ctx);
            for (Rule r : load(ctx)) {
                if (!r.enabled) continue;
                long ws = activeWindowStart(r, now);
                if (ws < 0) continue;
                if (isReleased(ctx, r.id, ws)) continue;
                if (!matches(r, ctx, pkg)) continue;
                if (now - lastLaunchMs > LAUNCH_THROTTLE_MS || lastLaunchRuleId != r.id) {
                    lastLaunchMs = now;
                    lastLaunchRuleId = r.id;
                    try {
                        Intent i = new Intent(ctx, GateBlockActivity.class);
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                        i.putExtra("ruleId", r.id);
                        i.putExtra("pkg", pkg);
                        i.putExtra("windowStart", ws);
                        ctx.startActivity(i);
                    } catch (Throwable ignored) {
                    }
                }
                return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static String formatMin(int minOfDay) {
        int m = ((minOfDay % 1440) + 1440) % 1440;
        return String.format(Locale.JAPAN, "%d:%02d", m / 60, m % 60);
    }

    public static String formatDateTime(long ms) {
        return new SimpleDateFormat("M/d(E) HH:mm", Locale.JAPAN).format(new Date(ms));
    }
}
