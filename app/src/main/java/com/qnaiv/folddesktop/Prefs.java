package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u000bJ&\u0010\u000f\u001a\u00020\u00102\u001e\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0006\u0010\u0015\u001a\u00020\fJ\u001c\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aJ\u0016\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001aJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001fJ\u001c\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\"\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006#"}, d2 = {"Lcom/qnaiv/folddesktop/Prefs;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "loadPositions", "", "", "Lkotlin/Pair;", "", "savePositions", "", "map", "", "loadStringList", "", "key", "saveStringList", "list", "", "getBool", "", "def", "putBool", "value", "getLong", "", "putLong", "getString", "putString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Prefs {
    public static final int $stable = 8;
    private final SharedPreferences sp;

    public Prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sp = context.getSharedPreferences("launcher", 0);
    }

    public final Map<String, Pair<Float, Float>> loadPositions() {
        Map out = new LinkedHashMap();
        String raw = this.sp.getString("positions", null);
        if (raw == null) {
            return out;
        }
        try {
            JSONArray arr = new JSONArray(raw);
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.getJSONObject(i);
                out.put(o.getString("pkg"), TuplesKt.to(Float.valueOf((float) o.getDouble("x")), Float.valueOf((float) o.getDouble("y"))));
            }
        } catch (Throwable th) {
        }
        return out;
    }

    public final void savePositions(Map<String, Pair<Float, Float>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONArray arr = new JSONArray();
        for (Map.Entry<String, Pair<Float, Float>> entry : map.entrySet()) {
            String pkg = entry.getKey();
            Pair<Float, Float> value = entry.getValue();
            arr.put(new JSONObject().put("pkg", pkg).put("x", value.getFirst().floatValue()).put("y", value.getSecond().floatValue()));
        }
        this.sp.edit().putString("positions", arr.toString()).apply();
    }

    public final List<String> loadStringList(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String raw = this.sp.getString(key, null);
        if (raw == null) {
            return new ArrayList();
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.toMutableList(destination$iv$iv);
    }

    public final void saveStringList(String key, List<String> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(list, "list");
        this.sp.edit().putString(key, CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)).apply();
    }

    public static /* synthetic */ boolean getBool$default(Prefs prefs, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return prefs.getBool(str, z);
    }

    public final boolean getBool(String key, boolean def) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sp.getBoolean(key, def);
    }

    public final void putBool(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sp.edit().putBoolean(key, value).apply();
    }

    public static /* synthetic */ long getLong$default(Prefs prefs, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return prefs.getLong(str, j);
    }

    public final long getLong(String key, long def) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sp.getLong(key, def);
    }

    public final void putLong(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sp.edit().putLong(key, value).apply();
    }

    public static /* synthetic */ String getString$default(Prefs prefs, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return prefs.getString(str, str2);
    }

    public final String getString(String key, String def) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sp.getString(key, def);
    }

    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.sp.edit().putString(key, value).apply();
    }
}
