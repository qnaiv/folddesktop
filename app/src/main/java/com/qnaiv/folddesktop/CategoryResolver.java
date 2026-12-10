package com.qnaiv.folddesktop;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J2\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0016J*\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0016JB\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00070\u00162\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/qnaiv/folddesktop/CategoryResolver;", "", "<init>", "()V", "EXCLUDED", "", "DISPLAY_ORDER", "", "getDISPLAY_ORDER", "()Ljava/util/List;", "nameOf", "", "cat", "settingsCache", "", "settingsPkgs", "context", "Landroid/content/Context;", "resolve", "pkg", "declared", "overrides", "", "app", "Lcom/qnaiv/folddesktop/AppEntry;", "groups", HomeBlocks.APPS, "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CategoryResolver {
    public static final int EXCLUDED = -3;
    private static volatile Set<String> settingsCache;
    public static final CategoryResolver INSTANCE = new CategoryResolver();
    private static final List<Integer> DISPLAY_ORDER = CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 0, 3, 4, 5, 6, 7});
    public static final int $stable = 8;

    private CategoryResolver() {
    }

    public final List<Integer> getDISPLAY_ORDER() {
        return DISPLAY_ORDER;
    }

    public final String nameOf(int cat) {
        switch (cat) {
            case 0:
                return "ゲーム";
            case 1:
                return "音楽";
            case 2:
                return "動画";
            case 3:
                return "画像";
            case 4:
                return "SNS";
            case 5:
                return "ニュース";
            case 6:
                return "地図";
            case 7:
                return "仕事";
            default:
                return "未分類";
        }
    }

    private final Set<String> settingsPkgs(Context context) {
        Set<String> set = settingsCache;
        if (set != null) {
            return set;
        }
        Set<String> setFocusSettingsPkgs = FocusKt.focusSettingsPkgs(context);
        settingsCache = setFocusSettingsPkgs;
        return setFocusSettingsPkgs;
    }

    public final int resolve(Context context, String pkg, int declared, Map<String, Integer> overrides) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        if (Intrinsics.areEqual(pkg, context.getPackageName()) || settingsPkgs(context).contains(pkg)) {
            return -3;
        }
        Integer ov = overrides.get(pkg);
        if (ov != null) {
            if (ov.intValue() == 8) {
                return -3;
            }
            if (DISPLAY_ORDER.contains(ov)) {
                return ov.intValue();
            }
            return -1;
        }
        if (declared == 8) {
            return -3;
        }
        if (DISPLAY_ORDER.contains(Integer.valueOf(declared))) {
            return declared;
        }
        return -1;
    }

    public final int resolve(Context context, AppEntry app, Map<String, Integer> overrides) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        return resolve(context, app.getPkg(), app.getCategory(), overrides);
    }

    public final Map<Integer, List<AppEntry>> groups(Context context, List<AppEntry> apps, Map<String, Integer> overrides) {
        Object answer$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        Map out = new HashMap();
        for (AppEntry app : apps) {
            int cat = resolve(context, app, overrides);
            if (cat != -3) {
                Map $this$getOrPut$iv = out;
                Integer numValueOf = Integer.valueOf(cat);
                Object value$iv = $this$getOrPut$iv.get(numValueOf);
                if (value$iv == null) {
                    answer$iv = new ArrayList();
                    $this$getOrPut$iv.put(numValueOf, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                ((Collection) answer$iv).add(app);
            }
        }
        return out;
    }
}
