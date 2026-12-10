package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u001e\u0010>\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0005J\u0016\u0010B\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010C\u001a\u000201R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR+\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR+\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\f\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR+\u0010!\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\f\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR+\u0010%\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\f\u001a\u0004\b&\u0010\b\"\u0004\b'\u0010\nR+\u0010)\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\f\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\nR+\u0010-\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\f\u001a\u0004\b.\u0010\b\"\u0004\b/\u0010\nR+\u00102\u001a\u0002012\u0006\u0010\u0004\u001a\u0002018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00108\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/qnaiv/folddesktop/HomeDisplay;", "", "<init>", "()V", "<set-?>", "", "showApps", "getShowApps", "()Z", "setShowApps", "(Z)V", "showApps$delegate", "Landroidx/compose/runtime/MutableState;", "showWeek", "getShowWeek", "setShowWeek", "showWeek$delegate", "showNews", "getShowNews", "setShowNews", "showNews$delegate", "showFocus", "getShowFocus", "setShowFocus", "showFocus$delegate", "showMap", "getShowMap", "setShowMap", "showMap$delegate", "showWidgets", "getShowWidgets", "setShowWidgets", "showWidgets$delegate", "showLabels", "getShowLabels", "setShowLabels", "showLabels$delegate", "compactApps", "getCompactApps", "setCompactApps", "compactApps$delegate", "compactWeekNews", "getCompactWeekNews", "setCompactWeekNews", "compactWeekNews$delegate", "compactFocus", "getCompactFocus", "setCompactFocus", "compactFocus$delegate", "", "splitRatio", "getSplitRatio", "()F", "setSplitRatio", "(F)V", "splitRatio$delegate", "loaded", "load", "", "context", "Landroid/content/Context;", "reload", "set", "key", "", "value", "setSplit", "ratio", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeDisplay {
    private static boolean loaded;
    public static final HomeDisplay INSTANCE = new HomeDisplay();

    /* JADX INFO: renamed from: showApps$delegate, reason: from kotlin metadata */
    private static final MutableState showApps = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showWeek$delegate, reason: from kotlin metadata */
    private static final MutableState showWeek = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showNews$delegate, reason: from kotlin metadata */
    private static final MutableState showNews = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showFocus$delegate, reason: from kotlin metadata */
    private static final MutableState showFocus = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showMap$delegate, reason: from kotlin metadata */
    private static final MutableState showMap = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showWidgets$delegate, reason: from kotlin metadata */
    private static final MutableState showWidgets = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: showLabels$delegate, reason: from kotlin metadata */
    private static final MutableState showLabels = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: compactApps$delegate, reason: from kotlin metadata */
    private static final MutableState compactApps = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: compactWeekNews$delegate, reason: from kotlin metadata */
    private static final MutableState compactWeekNews = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: compactFocus$delegate, reason: from kotlin metadata */
    private static final MutableState compactFocus = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: splitRatio$delegate, reason: from kotlin metadata */
    private static final MutableState splitRatio = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(-1.0f), null, 2, null);
    public static final int $stable = 8;

    private HomeDisplay() {
    }

    public final boolean getShowApps() {
        State $this$getValue$iv = showApps;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowApps(boolean z) {
        MutableState $this$setValue$iv = showApps;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowWeek() {
        State $this$getValue$iv = showWeek;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowWeek(boolean z) {
        MutableState $this$setValue$iv = showWeek;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowNews() {
        State $this$getValue$iv = showNews;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowNews(boolean z) {
        MutableState $this$setValue$iv = showNews;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowFocus() {
        State $this$getValue$iv = showFocus;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowFocus(boolean z) {
        MutableState $this$setValue$iv = showFocus;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowMap() {
        State $this$getValue$iv = showMap;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowMap(boolean z) {
        MutableState $this$setValue$iv = showMap;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowWidgets() {
        State $this$getValue$iv = showWidgets;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowWidgets(boolean z) {
        MutableState $this$setValue$iv = showWidgets;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowLabels() {
        State $this$getValue$iv = showLabels;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowLabels(boolean z) {
        MutableState $this$setValue$iv = showLabels;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getCompactApps() {
        State $this$getValue$iv = compactApps;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCompactApps(boolean z) {
        MutableState $this$setValue$iv = compactApps;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getCompactWeekNews() {
        State $this$getValue$iv = compactWeekNews;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCompactWeekNews(boolean z) {
        MutableState $this$setValue$iv = compactWeekNews;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getCompactFocus() {
        State $this$getValue$iv = compactFocus;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCompactFocus(boolean z) {
        MutableState $this$setValue$iv = compactFocus;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final float getSplitRatio() {
        State $this$getValue$iv = splitRatio;
        return ((Number) $this$getValue$iv.getValue()).floatValue();
    }

    public final void setSplitRatio(float f) {
        MutableState $this$setValue$iv = splitRatio;
        $this$setValue$iv.setValue(Float.valueOf(f));
    }

    public final void load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        loaded = true;
        Prefs p = new Prefs(context);
        setShowApps(p.getBool("home_show_apps", true));
        setShowWeek(p.getBool("home_show_week", true));
        setShowNews(p.getBool("home_show_news", true));
        setShowFocus(p.getBool("home_show_focus", true));
        setShowMap(p.getBool("home_show_map", true));
        setShowWidgets(p.getBool("home_show_widgets", true));
        setShowLabels(p.getBool("quick_show_labels", false));
        setCompactApps(p.getBool("home_compact_apps", false));
        setCompactWeekNews(p.getBool("home_compact_weeknews", false));
        setCompactFocus(p.getBool("home_compact_focus", false));
        long milli = p.getLong("home_split_milli", -1L);
        setSplitRatio(milli < 0 ? -1.0f : milli / 1000.0f);
    }

    public final void reload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        loaded = false;
        load(context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void set(Context context, String key, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        new Prefs(context).putBool(key, value);
        switch (key.hashCode()) {
            case -2059164625:
                if (key.equals("quick_show_labels")) {
                    setShowLabels(value);
                    break;
                }
                break;
            case -1972596618:
                if (key.equals("home_show_focus")) {
                    setShowFocus(value);
                    break;
                }
                break;
            case -221040518:
                if (key.equals("home_show_map")) {
                    setShowMap(value);
                    break;
                }
                break;
            case -144957092:
                if (key.equals("home_compact_focus")) {
                    setCompactFocus(value);
                    break;
                }
                break;
            case 446610125:
                if (key.equals("home_show_widgets")) {
                    setShowWidgets(value);
                    break;
                }
                break;
            case 1646249411:
                if (key.equals("home_compact_weeknews")) {
                    setCompactWeekNews(value);
                    break;
                }
                break;
            case 1737335572:
                if (key.equals("home_show_apps")) {
                    setShowApps(value);
                    break;
                }
                break;
            case 1737712501:
                if (key.equals("home_show_news")) {
                    setShowNews(value);
                    break;
                }
                break;
            case 1737980054:
                if (key.equals("home_show_week")) {
                    setShowWeek(value);
                    break;
                }
                break;
            case 2073386350:
                if (key.equals("home_compact_apps")) {
                    setCompactApps(value);
                    break;
                }
                break;
        }
    }

    public final void setSplit(Context context, float ratio) {
        Intrinsics.checkNotNullParameter(context, "context");
        float r = RangesKt.coerceIn(ratio, 0.15f, 0.75f);
        setSplitRatio(r);
        new Prefs(context).putLong("home_split_milli", (long) (1000.0f * r));
    }
}
