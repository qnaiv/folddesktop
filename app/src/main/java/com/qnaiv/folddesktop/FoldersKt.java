package com.qnaiv.folddesktop;

import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Folders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001c\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0006\u0010\n\u001a\u00020\u0001\u001aF\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\f\u001a*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0016\u001aR\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"FOLDER_PREFIX", "", "loadFolders", "", "Lcom/qnaiv/folddesktop/QuickFolder;", "prefs", "Lcom/qnaiv/folddesktop/Prefs;", "saveFolders", "", "folders", "newFolderId", "buildQuickEntries", "Lcom/qnaiv/folddesktop/QuickEntry;", "pinned", HomeBlocks.APPS, "Lcom/qnaiv/folddesktop/AppEntry;", "shortcuts", "Lcom/qnaiv/folddesktop/WebShortcut;", "SET_PREFIX", "orderKey", "loadQuickOrder", "setCount", "", "buildQuickEntriesFromOrder", "order", "sets", "Lcom/qnaiv/folddesktop/SplitSet;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FoldersKt {
    public static final String FOLDER_PREFIX = "folder:";
    public static final String SET_PREFIX = "set:";

    public static final List<QuickFolder> loadFolders(Prefs prefs) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        String string = prefs.getString("quick_folders", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray arr = new JSONArray(raw);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(item$iv$iv);
                JSONArray pkgs = o.optJSONArray("pkgs");
                String string2 = o.getString("id");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                JSONArray arr2 = arr;
                String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME, "フォルダ");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (pkgs == null) {
                    try {
                        listEmptyList = CollectionsKt.emptyList();
                    } catch (Throwable th) {
                        return CollectionsKt.emptyList();
                    }
                } else {
                    Iterable $this$map$iv2 = RangesKt.until(0, pkgs.length());
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    Iterable $this$mapTo$iv$iv = $this$map$iv2;
                    Iterator<Integer> it2 = $this$mapTo$iv$iv.iterator();
                    while (it2.hasNext()) {
                        int item$iv$iv2 = ((IntIterator) it2).nextInt();
                        destination$iv$iv2.add(pkgs.getString(item$iv$iv2));
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                    }
                    listEmptyList = (List) destination$iv$iv2;
                }
                try {
                    destination$iv$iv.add(new QuickFolder(string2, strOptString, listEmptyList));
                    $this$map$iv = $this$map$iv;
                    arr = arr2;
                    raw = raw;
                } catch (Throwable th2) {
                    return CollectionsKt.emptyList();
                }
            }
            return (List) destination$iv$iv;
        } catch (Throwable th3) {
        }
    }

    public static final void saveFolders(Prefs prefs, List<QuickFolder> folders) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(folders, "folders");
        JSONArray arr = new JSONArray();
        List<QuickFolder> $this$forEach$iv = folders;
        for (Object element$iv : $this$forEach$iv) {
            QuickFolder f = (QuickFolder) element$iv;
            JSONArray pkgs = new JSONArray();
            Iterable $this$forEach$iv2 = f.getPkgs();
            for (Object element$iv2 : $this$forEach$iv2) {
                String it = (String) element$iv2;
                pkgs.put(it);
            }
            arr.put(new JSONObject().put("id", f.getId()).put(HintConstants.AUTOFILL_HINT_NAME, f.getName()).put("pkgs", pkgs));
        }
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        prefs.putString("quick_folders", string);
    }

    public static final String newFolderId() {
        String string = Long.toString(System.currentTimeMillis(), CharsKt.checkRadix(36));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "f" + string;
    }

    public static /* synthetic */ List buildQuickEntries$default(List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 8) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        return buildQuickEntries(list, list2, list3, list4);
    }

    public static final List<QuickEntry> buildQuickEntries(List<String> pinned, List<AppEntry> apps, List<QuickFolder> list, List<WebShortcut> list2) {
        Object element$iv;
        Object obj;
        Object element$iv2;
        Object element$iv3;
        Object element$iv4;
        Iterable folders = list;
        Iterable shortcuts = list2;
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(shortcuts, "shortcuts");
        List<String> $this$mapNotNull$iv = pinned;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            String p = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            if (StringsKt.startsWith$default(p, ShortcutsKt.SC_PREFIX, false, 2, (Object) null)) {
                Iterator it = shortcuts.iterator();
                do {
                    if (!it.hasNext()) {
                        element$iv4 = null;
                        break;
                    }
                    element$iv4 = it.next();
                } while (!Intrinsics.areEqual(((WebShortcut) element$iv4).getKey(), p));
                WebShortcut it2 = (WebShortcut) element$iv4;
                obj = (QuickEntry) (it2 != null ? new QuickEntry.ScE(it2) : null);
            } else if (StringsKt.startsWith$default(p, FOLDER_PREFIX, false, 2, (Object) null)) {
                Iterator it3 = folders.iterator();
                do {
                    if (!it3.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it3.next();
                } while (!Intrinsics.areEqual(((QuickFolder) element$iv2).getId(), StringsKt.removePrefix(p, (CharSequence) FOLDER_PREFIX)));
                QuickFolder f = (QuickFolder) element$iv2;
                if (f == null) {
                    obj = null;
                } else {
                    Iterable $this$mapNotNull$iv3 = f.getPkgs();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                        Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
                        String fp = (String) element$iv$iv$iv2;
                        Iterator it4 = apps.iterator();
                        do {
                            if (!it4.hasNext()) {
                                element$iv3 = null;
                                break;
                            }
                            element$iv3 = it4.next();
                        } while (!Intrinsics.areEqual(((AppEntry) element$iv3).getPkg(), fp));
                        AppEntry appEntry = (AppEntry) element$iv3;
                        if (appEntry != null) {
                            destination$iv$iv2.add(appEntry);
                        }
                        $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
                    }
                    obj = (QuickEntry) new QuickEntry.FolderE(f, (List) destination$iv$iv2);
                }
            } else {
                List<AppEntry> $this$firstOrNull$iv = apps;
                Iterator it5 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it5.next();
                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    if (Intrinsics.areEqual(((AppEntry) element$iv).getPkg(), p)) {
                        break;
                    }
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                }
                AppEntry it6 = (AppEntry) element$iv;
                obj = (QuickEntry) (it6 != null ? new QuickEntry.AppE(it6) : null);
            }
            if (obj != null) {
                Object it$iv$iv = obj;
                destination$iv$iv.add(it$iv$iv);
            }
            folders = list;
            shortcuts = list2;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    public static final String orderKey(QuickEntry $this$orderKey) {
        Intrinsics.checkNotNullParameter($this$orderKey, "<this>");
        if ($this$orderKey instanceof QuickEntry.AppE) {
            return ((QuickEntry.AppE) $this$orderKey).getApp().getPkg();
        }
        if ($this$orderKey instanceof QuickEntry.FolderE) {
            return FOLDER_PREFIX + ((QuickEntry.FolderE) $this$orderKey).getFolder().getId();
        }
        if ($this$orderKey instanceof QuickEntry.ScE) {
            return ((QuickEntry.ScE) $this$orderKey).getSc().getKey();
        }
        if (!($this$orderKey instanceof QuickEntry.SetE)) {
            throw new NoWhenBranchMatchedException();
        }
        return SET_PREFIX + ((QuickEntry.SetE) $this$orderKey).getIndex();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    public static final List<String> loadQuickOrder(Prefs prefs, List<String> pinned, int setCount) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Iterable $this$filter$iv = prefs.loadStringList("quick_order");
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String k = (String) element$iv$iv;
            if (StringsKt.startsWith$default(k, SET_PREFIX, false, 2, (Object) null)) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(k, (CharSequence) SET_PREFIX));
                if (intOrNull == null) {
                    zContains = false;
                } else {
                    int it = intOrNull.intValue();
                    int it2 = (it < 0 || it >= setCount) ? 0 : 1;
                    if (it2 == 1) {
                        zContains = true;
                    } else {
                        zContains = false;
                    }
                }
            } else {
                zContains = pinned.contains(k);
            }
            if (zContains) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List valid = CollectionsKt.distinct((List) destination$iv$iv);
        List<String> $this$filter$iv2 = pinned;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it3 = (String) element$iv$iv2;
            if (!valid.contains(it3)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Collection collection = (List) destination$iv$iv2;
        Iterable $this$map$iv = RangesKt.until(0, setCount);
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it4 = $this$map$iv.iterator();
        while (it4.hasNext()) {
            int item$iv$iv = ((IntIterator) it4).nextInt();
            destination$iv$iv3.add(SET_PREFIX + item$iv$iv);
        }
        Iterable $this$filter$iv3 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            String it5 = (String) element$iv$iv3;
            if (!valid.contains(it5)) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        List missing = CollectionsKt.plus(collection, destination$iv$iv4);
        return CollectionsKt.plus((Collection) valid, (Iterable) missing);
    }

    public static final List<QuickEntry> buildQuickEntriesFromOrder(List<String> order, List<AppEntry> apps, List<QuickFolder> list, List<WebShortcut> list2, List<SplitSet> list3) {
        Object element$iv;
        Object obj;
        Object obj2;
        Object folderE;
        int i;
        Object element$iv2;
        Object obj3;
        Object setE;
        Integer i2;
        Object element$iv3;
        Iterable folders = list;
        Iterable shortcuts = list2;
        List<SplitSet> sets = list3;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(shortcuts, "shortcuts");
        Intrinsics.checkNotNullParameter(sets, "sets");
        List<String> $this$mapNotNull$iv = order;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            String k = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            if (StringsKt.startsWith$default(k, SET_PREFIX, false, 2, (Object) null)) {
                Integer i3 = StringsKt.toIntOrNull(StringsKt.removePrefix(k, (CharSequence) SET_PREFIX));
                SplitSet set = i3 != null ? (SplitSet) CollectionsKt.getOrNull(sets, i3.intValue()) : null;
                if (i3 == null || set == null) {
                    setE = null;
                } else {
                    int iIntValue = i3.intValue();
                    Iterable $this$mapNotNull$iv3 = set.getEntries();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                        SetEntry e = (SetEntry) element$iv$iv$iv2;
                        List<AppEntry> $this$firstOrNull$iv = apps;
                        Iterator it = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = i3;
                                element$iv3 = null;
                                break;
                            }
                            element$iv3 = it.next();
                            i2 = i3;
                            if (Intrinsics.areEqual(((AppEntry) element$iv3).getPkg(), e.getPkg())) {
                                break;
                            }
                            i3 = i2;
                        }
                        AppEntry appEntry = (AppEntry) element$iv3;
                        if (appEntry != null) {
                            destination$iv$iv2.add(appEntry);
                        }
                        i3 = i2;
                    }
                    setE = new QuickEntry.SetE(set, iIntValue, (List) destination$iv$iv2);
                }
                obj = (QuickEntry) setE;
            } else if (StringsKt.startsWith$default(k, ShortcutsKt.SC_PREFIX, false, 2, (Object) null)) {
                Iterable $this$firstOrNull$iv2 = shortcuts;
                Iterator it2 = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    Object element$iv4 = it2.next();
                    if (Intrinsics.areEqual(((WebShortcut) element$iv4).getKey(), k)) {
                        obj3 = element$iv4;
                        break;
                    }
                }
                WebShortcut it3 = (WebShortcut) obj3;
                obj = (QuickEntry) (it3 != null ? new QuickEntry.ScE(it3) : null);
            } else if (StringsKt.startsWith$default(k, FOLDER_PREFIX, false, 2, (Object) null)) {
                Iterable $this$firstOrNull$iv3 = folders;
                Iterator it4 = $this$firstOrNull$iv3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    Object element$iv5 = it4.next();
                    if (Intrinsics.areEqual(((QuickFolder) element$iv5).getId(), StringsKt.removePrefix(k, (CharSequence) FOLDER_PREFIX))) {
                        obj2 = element$iv5;
                        break;
                    }
                }
                QuickFolder f = (QuickFolder) obj2;
                if (f != null) {
                    int i4 = 0;
                    Iterable $this$mapNotNull$iv4 = f.getPkgs();
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv$iv3 : $this$mapNotNull$iv4) {
                        QuickFolder f2 = f;
                        String fp = (String) element$iv$iv$iv3;
                        List<AppEntry> $this$firstOrNull$iv4 = apps;
                        Iterator it5 = $this$firstOrNull$iv4.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                i = i4;
                                element$iv2 = null;
                                break;
                            }
                            element$iv2 = it5.next();
                            AppEntry a = (AppEntry) element$iv2;
                            i = i4;
                            if (Intrinsics.areEqual(a.getPkg(), fp)) {
                                break;
                            }
                            i4 = i;
                        }
                        AppEntry appEntry2 = (AppEntry) element$iv2;
                        if (appEntry2 != null) {
                            destination$iv$iv3.add(appEntry2);
                        }
                        f = f2;
                        i4 = i;
                    }
                    folderE = new QuickEntry.FolderE(f, (List) destination$iv$iv3);
                } else {
                    folderE = null;
                }
                obj = (QuickEntry) folderE;
            } else {
                List<AppEntry> $this$firstOrNull$iv5 = apps;
                Iterator it6 = $this$firstOrNull$iv5.iterator();
                do {
                    if (!it6.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it6.next();
                } while (!Intrinsics.areEqual(((AppEntry) element$iv).getPkg(), k));
                AppEntry it7 = (AppEntry) element$iv;
                obj = (QuickEntry) (it7 != null ? new QuickEntry.AppE(it7) : null);
            }
            if (obj != null) {
                Object it$iv$iv = obj;
                destination$iv$iv.add(it$iv$iv);
            }
            folders = list;
            shortcuts = list2;
            sets = list3;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
        }
        return (List) destination$iv$iv;
    }
}
