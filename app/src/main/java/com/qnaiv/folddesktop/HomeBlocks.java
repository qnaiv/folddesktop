package com.qnaiv.folddesktop;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020%J\u0015\u00105\u001a\u0004\u0018\u00010%2\u0006\u00106\u001a\u00020\u0005¢\u0006\u0002\u00107J\u0015\u00108\u001a\u0004\u0018\u00010%2\u0006\u00109\u001a\u00020\u0005¢\u0006\u0002\u00107J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020%0\nJ\u000e\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u0005J\u000e\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@J\u000e\u0010A\u001a\u00020%2\u0006\u00106\u001a\u00020\u0005J\u0010\u0010B\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\u001e\u0010C\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u00106\u001a\u00020\u00052\u0006\u0010D\u001a\u00020%J\u0010\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\u001e\u0010G\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u00106\u001a\u00020\u00052\u0006\u0010H\u001a\u00020%J/\u0010I\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u00104\u001a\u00020%2\u0006\u0010J\u001a\u00020%2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010%¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u00106\u001a\u00020\u0005J\u0016\u0010 \u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010M\u001a\u00020\u001cJ(\u0010N\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010O\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u00052\b\b\u0002\u0010P\u001a\u00020\u001cJ\u0016\u0010Q\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010O\u001a\u00020\u001cJ\u001e\u0010R\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u00104\u001a\u00020%2\u0006\u0010S\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0018\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0011\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050$¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0$¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R+\u0010*\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0011\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010!R+\u0010.\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u0011\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!R\u000e\u00102\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/qnaiv/folddesktop/HomeBlocks;", "", "<init>", "()V", "APPS", "", "PAIR", "FOCUS", "WIDGET_PREFIX", "<set-?>", "", "blocks", "getBlocks", "()Ljava/util/List;", "setBlocks", "(Ljava/util/List;)V", "blocks$delegate", "Landroidx/compose/runtime/MutableState;", "pairLeft", "getPairLeft", "()Ljava/lang/String;", "setPairLeft", "(Ljava/lang/String;)V", "pairLeft$delegate", "pairRight", "getPairRight", "setPairRight", "pairRight$delegate", "", "pairStacked", "getPairStacked", "()Z", "setPairStacked", "(Z)V", "pairStacked$delegate", "widgetHeights", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "", "getWidgetHeights", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "blockPages", "getBlockPages", "pagesSaved", "getPagesSaved", "setPagesSaved", "pagesSaved$delegate", "addBlocked", "getAddBlocked", "setAddBlocked", "addBlocked$delegate", "loaded", "widgetToken", "id", "tokenWidgetId", "token", "(Ljava/lang/String;)Ljava/lang/Integer;", "cellWidgetId", "cell", "placedWidgetIds", "builtinPlaced", HintConstants.AUTOFILL_HINT_NAME, "load", "", "context", "Landroid/content/Context;", "pageOf", "savePages", "setPage", "page", "save", "syncLegacyIds", "move", "dir", "insertWidget", "afterIndex", "(Landroid/content/Context;IILjava/lang/Integer;)V", "removeWidgetBlock", "value", "setCell", "left", "saveNow", "removeCellWidget", "setWidgetHeight", "preset", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeBlocks {
    private static final String WIDGET_PREFIX = "widget:";
    private static boolean loaded;
    public static final HomeBlocks INSTANCE = new HomeBlocks();
    public static final String APPS = "apps";
    public static final String PAIR = "pair";
    public static final String FOCUS = "focus";

    /* JADX INFO: renamed from: blocks$delegate, reason: from kotlin metadata */
    private static final MutableState blocks = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.listOf((Object[]) new String[]{APPS, PAIR, FOCUS}), null, 2, null);

    /* JADX INFO: renamed from: pairLeft$delegate, reason: from kotlin metadata */
    private static final MutableState pairLeft = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("week", null, 2, null);

    /* JADX INFO: renamed from: pairRight$delegate, reason: from kotlin metadata */
    private static final MutableState pairRight = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("news", null, 2, null);

    /* JADX INFO: renamed from: pairStacked$delegate, reason: from kotlin metadata */
    private static final MutableState pairStacked = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private static final SnapshotStateMap<Integer, String> widgetHeights = SnapshotStateKt.mutableStateMapOf();
    private static final SnapshotStateMap<String, Integer> blockPages = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: renamed from: pagesSaved$delegate, reason: from kotlin metadata */
    private static final MutableState pagesSaved = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: addBlocked$delegate, reason: from kotlin metadata */
    private static final MutableState addBlocked = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    public static final int $stable = 8;

    private HomeBlocks() {
    }

    private final void setBlocks(List<String> list) {
        MutableState $this$setValue$iv = blocks;
        $this$setValue$iv.setValue(list);
    }

    public final List<String> getBlocks() {
        State $this$getValue$iv = blocks;
        return (List) $this$getValue$iv.getValue();
    }

    private final void setPairLeft(String str) {
        MutableState $this$setValue$iv = pairLeft;
        $this$setValue$iv.setValue(str);
    }

    public final String getPairLeft() {
        State $this$getValue$iv = pairLeft;
        return (String) $this$getValue$iv.getValue();
    }

    private final void setPairRight(String str) {
        MutableState $this$setValue$iv = pairRight;
        $this$setValue$iv.setValue(str);
    }

    public final String getPairRight() {
        State $this$getValue$iv = pairRight;
        return (String) $this$getValue$iv.getValue();
    }

    private final void setPairStacked(boolean z) {
        MutableState $this$setValue$iv = pairStacked;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getPairStacked() {
        State $this$getValue$iv = pairStacked;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final SnapshotStateMap<Integer, String> getWidgetHeights() {
        return widgetHeights;
    }

    public final SnapshotStateMap<String, Integer> getBlockPages() {
        return blockPages;
    }

    private final void setPagesSaved(boolean z) {
        MutableState $this$setValue$iv = pagesSaved;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getPagesSaved() {
        State $this$getValue$iv = pagesSaved;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final boolean getAddBlocked() {
        State $this$getValue$iv = addBlocked;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setAddBlocked(boolean z) {
        MutableState $this$setValue$iv = addBlocked;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final String widgetToken(int id) {
        return WIDGET_PREFIX + id;
    }

    public final Integer tokenWidgetId(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (StringsKt.startsWith$default(token, WIDGET_PREFIX, false, 2, (Object) null)) {
            return StringsKt.toIntOrNull(StringsKt.removePrefix(token, (CharSequence) WIDGET_PREFIX));
        }
        return null;
    }

    public final Integer cellWidgetId(String cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        return tokenWidgetId(cell);
    }

    public final List<Integer> placedWidgetIds() {
        List out = new ArrayList();
        for (String t : getBlocks()) {
            Integer num = tokenWidgetId(t);
            if (num != null) {
                int it = num.intValue();
                out.add(Integer.valueOf(it));
            }
        }
        Integer numCellWidgetId = cellWidgetId(getPairLeft());
        if (numCellWidgetId != null) {
            int it2 = numCellWidgetId.intValue();
            out.add(Integer.valueOf(it2));
        }
        Integer numCellWidgetId2 = cellWidgetId(getPairRight());
        if (numCellWidgetId2 != null) {
            int it3 = numCellWidgetId2.intValue();
            out.add(Integer.valueOf(it3));
        }
        return out;
    }

    public final boolean builtinPlaced(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(getPairLeft(), name) || Intrinsics.areEqual(getPairRight(), name);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    public final void load(Context context) throws Throwable {
        Iterator it;
        Object element$iv;
        int i;
        char c;
        char c2;
        char c3;
        List stored;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        loaded = true;
        Prefs p = new Prefs(context);
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        List stored2 = p.loadStringList("home_blocks");
        if (!stored2.isEmpty()) {
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : stored2) {
                String t = (String) element$iv$iv;
                if (Intrinsics.areEqual(t, APPS) || Intrinsics.areEqual(t, PAIR) || Intrinsics.areEqual(t, FOCUS)) {
                    stored = stored2;
                } else {
                    Integer num = INSTANCE.tokenWidgetId(t);
                    if (num != null) {
                        int it2 = num.intValue();
                        stored = stored2;
                        z2 = load$alive(manager, it2);
                        if (z2) {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        stored2 = stored;
                    } else {
                        stored = stored2;
                    }
                    if (z2) {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    stored2 = stored;
                }
                z = true;
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                stored2 = stored;
            }
            setBlocks((List) destination$iv$iv);
            if (getBlocks().isEmpty()) {
                i = 3;
                c = 0;
                c2 = 1;
                c3 = 2;
                setBlocks(CollectionsKt.listOf((Object[]) new String[]{APPS, PAIR, FOCUS}));
            } else {
                i = 3;
                c = 0;
                c2 = 1;
                c3 = 2;
            }
            String[] strArr = new String[i];
            strArr[c] = APPS;
            strArr[c2] = PAIR;
            strArr[c3] = FOCUS;
            for (String b : CollectionsKt.listOf((Object[]) strArr)) {
                if (!getBlocks().contains(b)) {
                    setBlocks(CollectionsKt.plus((Collection<? extends String>) getBlocks(), b));
                }
            }
            String string = p.getString("home_pair_left", "week");
            if (string == null) {
                string = "week";
            }
            setPairLeft(string);
            String string2 = p.getString("home_pair_right", "news");
            if (string2 == null) {
                string2 = "news";
            }
            setPairRight(string2);
        } else {
            Iterable $this$filter$iv = WidgetsKt.loadWidgetIds(context);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                int it3 = ((Number) element$iv$iv2).intValue();
                if (load$alive(manager, it3)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            List migrated = (List) destination$iv$iv2;
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{APPS, PAIR, FOCUS});
            List $this$map$iv = migrated;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int it4 = ((Number) item$iv$iv).intValue();
                destination$iv$iv3.add(INSTANCE.widgetToken(it4));
                migrated = migrated;
            }
            setBlocks(CollectionsKt.plus((Collection) listListOf, destination$iv$iv3));
            setPairLeft("week");
            setPairRight("news");
        }
        setPairStacked(p.getBool("home_pair_stacked", false));
        Iterator it5 = CollectionsKt.listOf((Object[]) new Boolean[]{true, false}).iterator();
        while (it5.hasNext()) {
            boolean left = ((Boolean) it5.next()).booleanValue();
            String cell = left ? getPairLeft() : getPairRight();
            Integer wid = cellWidgetId(cell);
            if (wid != null && !load$alive(manager, wid.intValue())) {
                Iterable $this$firstOrNull$iv = CollectionsKt.listOf((Object[]) new String[]{"week", "news"});
                Iterator it6 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        element$iv = it6.next();
                        String it7 = (String) element$iv;
                        it = it5;
                        if (!INSTANCE.builtinPlaced(it7)) {
                            break;
                        } else {
                            it5 = it;
                        }
                    } else {
                        it = it5;
                        element$iv = null;
                        break;
                    }
                }
                String back = (String) element$iv;
                setCell(context, left, back == null ? "week" : back, false);
                it5 = it;
            }
        }
        Iterator<Integer> it8 = placedWidgetIds().iterator();
        while (it8.hasNext()) {
            int id = it8.next().intValue();
            SnapshotStateMap<Integer, String> snapshotStateMap = widgetHeights;
            Integer numValueOf = Integer.valueOf(id);
            String str = "m";
            String string3 = p.getString("widget_h_" + id, "m");
            if (string3 != null) {
                str = string3;
            }
            snapshotStateMap.put(numValueOf, str);
        }
        blockPages.clear();
        List<String> listLoadStringList = p.loadStringList("home_block_pages");
        setPagesSaved(!listLoadStringList.isEmpty());
        for (String entry : listLoadStringList) {
            String token = StringsKt.substringBeforeLast(entry, '=', "");
            Integer page = StringsKt.toIntOrNull(StringsKt.substringAfterLast(entry, '=', ""));
            if ((token.length() > 0) && page != null) {
                blockPages.put(token, Integer.valueOf(RangesKt.coerceIn(page.intValue(), 1, 2)));
            }
        }
        save(context);
        syncLegacyIds(context);
    }

    private static final boolean load$alive(AppWidgetManager manager, int id) {
        try {
            return manager.getAppWidgetInfo(id) != null;
        } catch (Throwable th) {
            return false;
        }
    }

    public final int pageOf(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Integer num = blockPages.get(token);
        if (num == null) {
            return (!getPagesSaved() && ThemeState.INSTANCE.getEpaper() && Intrinsics.areEqual(token, PAIR)) ? 2 : 1;
        }
        int it = num.intValue();
        return it;
    }

    private final void savePages(Context context) {
        Prefs prefs = new Prefs(context);
        Iterable $this$map$iv = blockPages.entrySet();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(it.getKey() + "=" + it.getValue());
        }
        prefs.saveStringList("home_block_pages", (List) destination$iv$iv);
    }

    public final void setPage(Context context, String token, int page) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        if (!getPagesSaved()) {
            Map m = new LinkedHashMap();
            for (String t : getBlocks()) {
                m.put(t, Integer.valueOf(pageOf(t)));
            }
            blockPages.clear();
            blockPages.putAll(m);
            setPagesSaved(true);
        }
        blockPages.put(token, Integer.valueOf(RangesKt.coerceIn(page, 1, 2)));
        savePages(context);
    }

    private final void save(Context context) {
        Prefs p = new Prefs(context);
        p.saveStringList("home_blocks", getBlocks());
        p.putString("home_pair_left", getPairLeft());
        p.putString("home_pair_right", getPairRight());
    }

    private final void syncLegacyIds(Context context) {
        WidgetsKt.saveWidgetIds(context, placedWidgetIds());
    }

    public final void move(Context context, String token, int dir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        int i = getBlocks().indexOf(token);
        if (i < 0) {
            return;
        }
        int j = i + dir;
        boolean z = false;
        if (j >= 0 && j < getBlocks().size()) {
            z = true;
        }
        if (z) {
            List<String> mutableList = CollectionsKt.toMutableList((Collection) getBlocks());
            mutableList.set(i, getBlocks().get(j));
            mutableList.set(j, getBlocks().get(i));
            setBlocks(mutableList);
            save(context);
        }
    }

    public static /* synthetic */ void insertWidget$default(HomeBlocks homeBlocks, Context context, int i, int i2, Integer num, int i3, Object obj) throws Throwable {
        if ((i3 & 8) != 0) {
            num = null;
        }
        homeBlocks.insertWidget(context, i, i2, num);
    }

    public final void insertWidget(Context context, int id, int afterIndex, Integer page) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        String token = widgetToken(id);
        if (getBlocks().contains(token)) {
            return;
        }
        boolean z = false;
        if (afterIndex >= 0 && afterIndex < getBlocks().size()) {
            z = true;
        }
        int at = z ? afterIndex + 1 : getBlocks().size();
        List<String> mutableList = CollectionsKt.toMutableList((Collection) getBlocks());
        mutableList.add(at, token);
        setBlocks(mutableList);
        if (!widgetHeights.containsKey(Integer.valueOf(id))) {
            SnapshotStateMap<Integer, String> snapshotStateMap = widgetHeights;
            Integer numValueOf = Integer.valueOf(id);
            String string = new Prefs(context).getString("widget_h_" + id, "m");
            snapshotStateMap.put(numValueOf, string != null ? string : "m");
        }
        save(context);
        syncLegacyIds(context);
        if (page != null) {
            setPage(context, token, page.intValue());
        }
    }

    public final void removeWidgetBlock(Context context, String token) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Integer num = tokenWidgetId(token);
        if (num == null) {
            return;
        }
        int id = num.intValue();
        setBlocks(CollectionsKt.minus(getBlocks(), token));
        widgetHeights.remove(Integer.valueOf(id));
        if (blockPages.remove(token) != null) {
            savePages(context);
        }
        save(context);
        WidgetsKt.deleteWidget(context, id);
    }

    public final void setPairStacked(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        setPairStacked(value);
        new Prefs(context).putBool("home_pair_stacked", value);
    }

    public static /* synthetic */ void setCell$default(HomeBlocks homeBlocks, Context context, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        homeBlocks.setCell(context, z, str, z2);
    }

    public final void setCell(Context context, boolean left, String value, boolean saveNow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        if (left) {
            setPairLeft(value);
        } else {
            setPairRight(value);
        }
        Integer numCellWidgetId = cellWidgetId(value);
        if (numCellWidgetId != null) {
            int id = numCellWidgetId.intValue();
            if (!widgetHeights.containsKey(Integer.valueOf(id))) {
                SnapshotStateMap<Integer, String> snapshotStateMap = widgetHeights;
                Integer numValueOf = Integer.valueOf(id);
                String string = new Prefs(context).getString("widget_h_" + id, "m");
                snapshotStateMap.put(numValueOf, string != null ? string : "m");
            }
        }
        if (saveNow) {
            save(context);
            syncLegacyIds(context);
        }
    }

    public final void removeCellWidget(Context context, boolean left) throws Throwable {
        Object element$iv;
        String it;
        Intrinsics.checkNotNullParameter(context, "context");
        String cell = left ? getPairLeft() : getPairRight();
        Integer numCellWidgetId = cellWidgetId(cell);
        if (numCellWidgetId == null) {
            return;
        }
        int id = numCellWidgetId.intValue();
        Iterable $this$firstOrNull$iv = CollectionsKt.listOf((Object[]) new String[]{"week", "news"});
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (String) element$iv;
            }
        } while (!(!INSTANCE.builtinPlaced(it)));
        String back = (String) element$iv;
        if (back != null) {
            setCell$default(this, context, left, back, false, 8, null);
            HomeDisplay.INSTANCE.set(context, Intrinsics.areEqual(back, "week") ? "home_show_week" : "home_show_news", true);
        }
        widgetHeights.remove(Integer.valueOf(id));
        WidgetsKt.deleteWidget(context, id);
    }

    public final void setWidgetHeight(Context context, int id, String preset) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preset, "preset");
        widgetHeights.put(Integer.valueOf(id), preset);
        new Prefs(context).putString("widget_h_" + id, preset);
    }
}
