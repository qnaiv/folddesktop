package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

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
}
