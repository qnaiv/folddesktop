package com.qnaiv.folddesktop;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DrawerRail.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001aµ\u0001\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00012\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u00132\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0001H\u0007¢\u0006\u0002\u0010\u001b\u001a9\u0010\u001c\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0002\u0010 \u001a\u0015\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010#\u001a\u001f\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0004\b'\u0010(\u001aM\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0002\u00100\u001am\u00101\u001a\u00020\n2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f0\u00012\u0006\u00103\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u0003042\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0002\u00106\u001ay\u00107\u001a\u00020\n2\u0018\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u0006\u00109\u001a\u00020:2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u0003042\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0002\u0010;\u001a9\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u001a2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0\u00012\u0006\u0010?\u001a\u00020\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0003¢\u0006\u0002\u0010A\u001a=\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u00162\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0002\u0010D\u001a\u001d\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\bH\u0003¢\u0006\u0002\u0010H¨\u0006I²\u0006\n\u0010J\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010K\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020MX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"loadDrawerRecentsFallback", "", "Lkotlin/Pair;", "", "", "context", "Landroid/content/Context;", "limit", "", "AppDrawerRail", "", HomeBlocks.APPS, "Lcom/qnaiv/folddesktop/AppEntry;", "expanded", "", "onOpenSettings", "Lkotlin/Function0;", "onClose", "onLaunch", "Lkotlin/Function1;", "onLongClick", "shortcuts", "Lcom/qnaiv/folddesktop/WebShortcut;", "onShortcutLaunch", "onShortcutMenu", "folders", "Lcom/qnaiv/folddesktop/QuickFolder;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "RailColumn", "keys", "activeKey", "onScrub", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RailSectionText", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "RailSectionLabel", "top", "Landroidx/compose/ui/unit/Dp;", "RailSectionLabel-ziNgDLE", "(Ljava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "RailTileCell", "app", "modifier", "Landroidx/compose/ui/Modifier;", "blocked", "onClick", "sub", "(Lcom/qnaiv/folddesktop/AppEntry;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "RailGridRow", "row", "columns", "", "onBlockedTap", "(Ljava/util/List;ILjava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RailRecentsBand", "recents", "timeFmt", "Ljava/text/SimpleDateFormat;", "(Ljava/util/List;Ljava/text/SimpleDateFormat;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RailFolderRow", "folder", "members", "open", "onToggle", "(Lcom/qnaiv/folddesktop/QuickFolder;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RailWebRow", "sc", "(Lcom/qnaiv/folddesktop/WebShortcut;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RailGojuunHeading", "key", "count", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "app_debug", "query", "expandedFolder", "railRootY", "", "railHeightPx", "lastIdx"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DrawerRailKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppDrawerRail$lambda$47(List list, boolean z, Function0 function0, Function0 function1, Function1 function2, Function1 function3, List list2, Function1 function4, Function1 function5, List list3, int i, int i2, Composer composer, int i3) {
        AppDrawerRail(list, z, function0, function1, function2, function3, list2, function4, function5, list3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailColumn$lambda$70(List list, String str, Function1 function1, int i, Composer composer, int i2) {
        RailColumn(list, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailFolderRow$lambda$98(QuickFolder quickFolder, List list, boolean z, Function0 function0, int i, Composer composer, int i2) {
        RailFolderRow(quickFolder, list, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailGojuunHeading$lambda$107(String str, int i, int i2, Composer composer, int i3) {
        RailGojuunHeading(str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailGridRow$lambda$83(List list, int i, Set set, Function1 function1, Function1 function2, Function1 function3, int i2, Composer composer, int i3) {
        RailGridRow(list, i, set, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailRecentsBand$lambda$91(List list, SimpleDateFormat simpleDateFormat, Set set, Function1 function1, Function1 function2, Function1 function3, int i, Composer composer, int i2) {
        RailRecentsBand(list, simpleDateFormat, set, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailSectionLabel_ziNgDLE$lambda$73(String str, float f, int i, Composer composer, int i2) {
        m6883RailSectionLabelziNgDLE(str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailSectionText$lambda$71(String str, int i, Composer composer, int i2) {
        RailSectionText(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailTileCell$lambda$75(AppEntry appEntry, Modifier modifier, boolean z, Function0 function0, Function0 function1, String str, int i, int i2, Composer composer, int i3) {
        RailTileCell(appEntry, modifier, z, function0, function1, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailWebRow$lambda$105(WebShortcut webShortcut, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        RailWebRow(webShortcut, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private static final List<Pair<String, Long>> loadDrawerRecentsFallback(Context context, int limit) {
        if (!MainActivityKt.hasUsageAccess(context)) {
            return CollectionsKt.emptyList();
        }
        try {
            Object systemService = context.getSystemService("usagestats");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            UsageStatsManager usm = (UsageStatsManager) systemService;
            long end = System.currentTimeMillis();
            Iterable iterableQueryUsageStats = usm.queryUsageStats(0, end - CalendarModelKt.MillisecondsIn24Hours, end);
            Intrinsics.checkNotNull(iterableQueryUsageStats);
            Iterable $this$filter$iv = iterableQueryUsageStats;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UsageStats it = (UsageStats) element$iv$iv;
                if (it.getLastTimeUsed() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
            Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.qnaiv.folddesktop.DrawerRailKt$loadDrawerRecentsFallback$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    UsageStats it2 = (UsageStats) t2;
                    UsageStats it3 = (UsageStats) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it2.getLastTimeUsed()), Long.valueOf(it3.getLastTimeUsed()));
                }
            });
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UsageStats it2 = (UsageStats) item$iv$iv;
                destination$iv$iv2.add(TuplesKt.to(it2.getPackageName(), Long.valueOf(it2.getLastTimeUsed())));
            }
            Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
            HashSet set$iv = new HashSet();
            ArrayList list$iv = new ArrayList();
            for (Object e$iv : $this$distinctBy$iv) {
                Pair it3 = (Pair) e$iv;
                if (set$iv.add((String) it3.getFirst())) {
                    list$iv.add(e$iv);
                }
            }
            ArrayList $this$filter$iv2 = list$iv;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                Pair it4 = (Pair) element$iv$iv2;
                if (!Intrinsics.areEqual(it4.getFirst(), context.getPackageName())) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            try {
                return CollectionsKt.take((List) destination$iv$iv3, limit);
            } catch (Throwable th) {
                return CollectionsKt.emptyList();
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppDrawerRail$lambda$8$lambda$7(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppDrawerRail$lambda$10$lambda$9(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:322:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:324:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:325:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:327:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:330:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:331:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:334:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:335:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:338:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:339:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:342:0x0c71  */
    public static final void AppDrawerRail(final List<AppEntry> apps, final boolean expanded, Function0<Unit> function0, final Function0<Unit> onClose, final Function1<? super AppEntry, Unit> onLaunch, final Function1<? super AppEntry, Unit> onLongClick, List<WebShortcut> list, Function1<? super WebShortcut, Unit> function1, Function1<? super WebShortcut, Unit> function2, List<QuickFolder> list2, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function3;
        List<WebShortcut> listEmptyList;
        Function1<? super WebShortcut, Unit> function4;
        Function1<? super WebShortcut, Unit> function5;
        List<QuickFolder> listEmptyList2;
        Object value$iv;
        Object value$iv2;
        Object answer$iv$iv$iv;
        Object value$iv3;
        int $i$f$mapTo;
        Object element$iv;
        Collection destination$iv$iv;
        Object value$iv4;
        Object value$iv5;
        Collection collectionEmptyList;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        DrawerRailKt$AppDrawerRail$4$1 value$iv9;
        Object value$iv10;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        Object value$iv11;
        Function0<ComposeUiNode> function6;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        BoxScope $this$AppDrawerRail_u24lambda_u2446;
        Composer $composer2;
        BoxScope $this$AppDrawerRail_u24lambda_u2447;
        Composer $composer$iv;
        Composer $composer3;
        Modifier modifierFillMaxHeight$default;
        Composer $this$cache$iv;
        Object it$iv;
        Object value$iv12;
        Composer $this$cache$iv2;
        Object it$iv2;
        Object value$iv13;
        Function0<Unit> function7;
        Object it$iv3;
        Object value$iv14;
        Object value$iv15;
        Object value$iv16;
        Object value$iv17;
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onLaunch, "onLaunch");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        Composer $composer4 = $composer.startRestartGroup(1691812360);
        ComposerKt.sourceInformation($composer4, "C(AppDrawerRail)P(!2,6,3,4,5,9,7,8)112@4974L2,117@5168L2,118@5216L2,125@5470L69,128@5559L238,135@5822L173,142@6013L31,143@6071L42,145@6171L191,152@6383L23,153@6423L24,158@6700L7,159@6731L313,171@7090L151,183@7580L38,183@7559L59,184@7637L394,194@8110L64,198@8180L14593:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(apps) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(expanded) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(onClose) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer4.changedInstance(onLaunch) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer4.changedInstance(onLongClick) ? 131072 : 65536;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(list) ? 1048576 : 524288;
        }
        int i4 = i & 128;
        if (i4 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 8388608 : 4194304;
        }
        int i5 = i & 256;
        if (i5 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i6 = i & 512;
        if (i6 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer4.changedInstance(list2) ? 536870912 : 268435456;
        }
        if (($dirty & 306783379) == 306783378 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            function7 = function0;
            listEmptyList = list;
            function4 = function1;
            function5 = function2;
            listEmptyList2 = list2;
            $composer4 = $composer4;
        } else {
            if (i2 != 0) {
                $composer4.startReplaceGroup(-432253111);
                ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
                Object it$iv4 = $composer4.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv17 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer4.updateRememberedValue(value$iv17);
                } else {
                    value$iv17 = it$iv4;
                }
                $composer4.endReplaceGroup();
                function3 = (Function0) value$iv17;
            } else {
                function3 = function0;
            }
            listEmptyList = i3 != 0 ? CollectionsKt.emptyList() : list;
            if (i4 != 0) {
                $composer4.startReplaceGroup(-432246903);
                ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
                Object it$iv5 = $composer4.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv16 = new Function1() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DrawerRailKt.AppDrawerRail$lambda$8$lambda$7((WebShortcut) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv16);
                } else {
                    value$iv16 = it$iv5;
                }
                $composer4.endReplaceGroup();
                function4 = (Function1) value$iv16;
            } else {
                function4 = function1;
            }
            if (i5 != 0) {
                $composer4.startReplaceGroup(-432245367);
                ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
                Object it$iv6 = $composer4.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv15 = new Function1() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DrawerRailKt.AppDrawerRail$lambda$10$lambda$9((WebShortcut) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv15);
                } else {
                    value$iv15 = it$iv6;
                }
                $composer4.endReplaceGroup();
                function5 = (Function1) value$iv15;
            } else {
                function5 = function2;
            }
            listEmptyList2 = i6 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1691812360, $dirty, -1, "com.qnaiv.folddesktop.AppDrawerRail (DrawerRail.kt:120)");
            }
            $composer4.startReplaceGroup(-432237172);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            Object it$iv7 = $composer4.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv = Collator.getInstance(Locale.JAPAN);
                $composer4.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv7;
            }
            final Collator collator = (Collator) value$iv;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-432234155);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv = $composer4.changed(apps);
            Object it$iv8 = $composer4.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.INSTANCE.getEmpty()) {
                final Function2 function8 = new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DrawerRailKt.AppDrawerRail$lambda$16$lambda$12(collator, (AppEntry) obj, (AppEntry) obj2));
                    }
                };
                Object element$iv$iv = CollectionsKt.sortedWith(apps, new Comparator() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda20
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return DrawerRailKt.AppDrawerRail$lambda$16$lambda$13(function8, obj, obj2);
                    }
                });
                Iterable $this$groupBy$iv = (Iterable) element$iv$iv;
                int $i$f$groupBy = 0;
                Map destination$iv$iv4 = new LinkedHashMap();
                for (Object element$iv$iv2 : $this$groupBy$iv) {
                    Object sorted = element$iv$iv;
                    AppEntry it = (AppEntry) element$iv$iv2;
                    String strSectionKey = MainActivityKt.sectionKey(it.getLabel());
                    Iterable $this$groupBy$iv2 = $this$groupBy$iv;
                    int $i$f$groupBy2 = $i$f$groupBy;
                    Object value$iv$iv$iv = destination$iv$iv4.get(strSectionKey);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv4.put(strSectionKey, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv = (List) answer$iv$iv$iv;
                    list$iv$iv.add(element$iv$iv2);
                    element$iv$iv = sorted;
                    $i$f$groupBy = $i$f$groupBy2;
                    $this$groupBy$iv = $this$groupBy$iv2;
                    it$iv8 = it$iv8;
                }
                Iterable $this$sortedBy$iv = MapsKt.toList(destination$iv$iv4);
                value$iv2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.DrawerRailKt$AppDrawerRail$lambda$16$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String key = (String) ((Pair) t).component1();
                        Integer numValueOf = Integer.valueOf(MainActivityKt.sectionRank(key));
                        String key2 = (String) ((Pair) t2).component1();
                        return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(MainActivityKt.sectionRank(key2)));
                    }
                });
                $composer4.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv8;
            }
            List sections = (List) value$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-432225804);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv2 = $composer4.changed(listEmptyList2) | $composer4.changed(apps);
            Object it$iv9 = $composer4.rememberedValue();
            if (invalid$iv2 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Iterable $this$map$iv = listEmptyList2;
                Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                int $i$f$mapTo2 = 0;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    Iterable $this$map$iv2 = $this$map$iv;
                    QuickFolder f = (QuickFolder) item$iv$iv;
                    Iterable $this$mapNotNull$iv = f.getPkgs();
                    Collection destination$iv$iv6 = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                        String p = (String) element$iv$iv$iv;
                        List<AppEntry> $this$firstOrNull$iv = apps;
                        Iterator it2 = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $i$f$mapTo = $i$f$mapTo2;
                                element$iv = null;
                                break;
                            }
                            element$iv = it2.next();
                            AppEntry it3 = (AppEntry) element$iv;
                            $i$f$mapTo = $i$f$mapTo2;
                            if (Intrinsics.areEqual(it3.getPkg(), p)) {
                                break;
                            } else {
                                $i$f$mapTo2 = $i$f$mapTo;
                            }
                        }
                        AppEntry appEntry = (AppEntry) element$iv;
                        if (appEntry != null) {
                            destination$iv$iv = destination$iv$iv6;
                            destination$iv$iv.add(appEntry);
                        } else {
                            destination$iv$iv = destination$iv$iv6;
                        }
                        destination$iv$iv6 = destination$iv$iv;
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                        $i$f$mapTo2 = $i$f$mapTo;
                    }
                    destination$iv$iv5.add(TuplesKt.to(f, (List) destination$iv$iv6));
                    $this$map$iv = $this$map$iv2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                    $i$f$mapTo2 = $i$f$mapTo2;
                }
                value$iv3 = (List) destination$iv$iv5;
                $composer4.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv9;
            }
            List folderEntries = (List) value$iv3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-432219834);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            Object it$iv10 = $composer4.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv10;
            }
            MutableState query$delegate = (MutableState) value$iv4;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-432217967);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            Object it$iv11 = $composer4.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv11;
            }
            MutableState expandedFolder$delegate = (MutableState) value$iv5;
            $composer4.endReplaceGroup();
            boolean searching = !StringsKt.isBlank(AppDrawerRail$lambda$22(query$delegate));
            String strAppDrawerRail$lambda$22 = AppDrawerRail$lambda$22(query$delegate);
            $composer4.startReplaceGroup(-432214618);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv3 = $composer4.changed(strAppDrawerRail$lambda$22) | $composer4.changed(apps);
            int $i$f$cache = 0;
            Object it$iv12 = $composer4.rememberedValue();
            int i7 = 0;
            if (invalid$iv3 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                int i8 = 0;
                if (searching) {
                    String q = StringsKt.trim((CharSequence) AppDrawerRail$lambda$22(query$delegate)).toString();
                    Collection destination$iv$iv7 = new ArrayList();
                    for (Object element$iv$iv3 : apps) {
                        int $i$f$cache2 = $i$f$cache;
                        AppEntry it4 = (AppEntry) element$iv$iv3;
                        Object it$iv13 = it$iv12;
                        int i9 = i7;
                        int i10 = i8;
                        if (StringsKt.contains((CharSequence) it4.getLabel(), (CharSequence) q, true)) {
                            destination$iv$iv7.add(element$iv$iv3);
                        }
                        $i$f$cache = $i$f$cache2;
                        i7 = i9;
                        it$iv12 = it$iv13;
                        i8 = i10;
                    }
                    collectionEmptyList = (List) destination$iv$iv7;
                } else {
                    collectionEmptyList = CollectionsKt.emptyList();
                }
                value$iv6 = collectionEmptyList;
                $composer4.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv12;
            }
            List results = (List) value$iv6;
            $composer4.endReplaceGroup();
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer4, 0, 3);
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, -954363344, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer4.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4));
                $composer4.updateRememberedValue(value$iv$iv);
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Context drawerContext = (Context) objConsume;
            $composer4.startReplaceGroup(-432196576);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv4 = $composer4.changed(apps);
            Object it$iv14 = $composer4.rememberedValue();
            if (invalid$iv4 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                if (FocusStore.INSTANCE.nightActive(drawerContext, System.currentTimeMillis())) {
                    List<AppEntry> $this$map$iv3 = apps;
                    Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    for (Object item$iv$iv2 : $this$map$iv3) {
                        AppEntry it5 = (AppEntry) item$iv$iv2;
                        destination$iv$iv8.add(it5.getPkg());
                        $this$map$iv3 = $this$map$iv3;
                    }
                    Iterable $this$filter$iv = (List) destination$iv$iv8;
                    int $i$f$filter = 0;
                    Collection destination$iv$iv9 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        int $i$f$filter2 = $i$f$filter;
                        String it6 = (String) element$iv$iv4;
                        if (!FocusKt.nightAllowsApp(drawerContext, it6)) {
                            destination$iv$iv9.add(element$iv$iv4);
                        }
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                    }
                    value$iv7 = CollectionsKt.toSet((List) destination$iv$iv9);
                } else {
                    value$iv7 = SetsKt.emptySet();
                }
                $composer4.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv14;
            }
            Set nightBlocked = (Set) value$iv7;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-432185250);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv5 = $composer4.changedInstance(drawerContext);
            Object it$iv15 = $composer4.rememberedValue();
            if (invalid$iv5 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new Function1() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DrawerRailKt.AppDrawerRail$lambda$33$lambda$32(drawerContext, (AppEntry) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv15;
            }
            Function1 onNightBlocked = (Function1) value$iv8;
            $composer4.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer4.startReplaceGroup(-432169683);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv6 = $composer4.changedInstance(drawerContext);
            Object it$iv16 = $composer4.rememberedValue();
            if (invalid$iv6 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new DrawerRailKt$AppDrawerRail$4$1(drawerContext, null);
                $composer4.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv16;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer4, 6);
            $composer4.startReplaceGroup(-432167503);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv7 = $composer4.changed(apps);
            Object it$iv17 = $composer4.rememberedValue();
            if (invalid$iv7 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                List<AppEntry> $this$associateBy$iv = apps;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv10 = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv5 : $this$associateBy$iv) {
                    Iterable $this$associateBy$iv2 = $this$associateBy$iv;
                    AppEntry it7 = (AppEntry) element$iv$iv5;
                    destination$iv$iv10.put(it7.getPkg(), element$iv$iv5);
                    $this$associateBy$iv = $this$associateBy$iv2;
                    capacity$iv = capacity$iv;
                }
                Map byPkg = destination$iv$iv10;
                Iterable $this$mapNotNull$iv2 = WindowState.INSTANCE.recentLaunches(drawerContext);
                int $i$f$mapNotNull = 0;
                Collection destination$iv$iv11 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                    Pair pair = (Pair) element$iv$iv$iv2;
                    Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
                    String pkg = (String) pair.component1();
                    long t = ((Number) pair.component2()).longValue();
                    AppEntry it8 = (AppEntry) byPkg.get(pkg);
                    Pair pair2 = it8 != null ? TuplesKt.to(it8, Long.valueOf(t)) : null;
                    if (pair2 != null) {
                        destination$iv$iv3 = destination$iv$iv11;
                        destination$iv$iv3.add(pair2);
                    } else {
                        destination$iv$iv3 = destination$iv$iv11;
                    }
                    destination$iv$iv11 = destination$iv$iv3;
                    $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                }
                Collection destination$iv$iv12 = (List) destination$iv$iv11;
                if (!destination$iv$iv12.isEmpty()) {
                    value$iv10 = destination$iv$iv12;
                } else {
                    Iterable $this$mapNotNull$iv4 = loadDrawerRecentsFallback(drawerContext, 8);
                    Collection destination$iv$iv13 = new ArrayList();
                    for (Object element$iv$iv$iv3 : $this$mapNotNull$iv4) {
                        Pair pair3 = (Pair) element$iv$iv$iv3;
                        Collection fromRecords = destination$iv$iv12;
                        String pkg2 = (String) pair3.component1();
                        long t2 = ((Number) pair3.component2()).longValue();
                        AppEntry it9 = (AppEntry) byPkg.get(pkg2);
                        Pair pair4 = it9 != null ? TuplesKt.to(it9, Long.valueOf(t2)) : null;
                        if (pair4 != null) {
                            destination$iv$iv2 = destination$iv$iv13;
                            destination$iv$iv2.add(pair4);
                        } else {
                            destination$iv$iv2 = destination$iv$iv13;
                        }
                        destination$iv$iv13 = destination$iv$iv2;
                        destination$iv$iv12 = fromRecords;
                        byPkg = byPkg;
                    }
                    value$iv10 = (List) destination$iv$iv13;
                }
                $composer4.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv17;
            }
            List recents = (List) value$iv10;
            $composer4.endReplaceGroup();
            List recentsShown = CollectionsKt.take(recents, expanded ? 6 : 5);
            $composer4.startReplaceGroup(-432152697);
            ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
            Object it$iv18 = $composer4.rememberedValue();
            if (it$iv18 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new SimpleDateFormat("HH:mm", Locale.JAPAN);
                $composer4.updateRememberedValue(value$iv11);
            } else {
                value$iv11 = it$iv18;
            }
            SimpleDateFormat timeFmt = (SimpleDateFormat) value$iv11;
            $composer4.endReplaceGroup();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function6 = constructor;
                $composer4.createNode(function6);
            } else {
                function6 = constructor;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i12 = ((6 >> 6) & 112) | 6;
                $this$AppDrawerRail_u24lambda_u2446 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 245386824, "C232@9572L152,236@9775L2,238@9806L12961,216@8905L13862:DrawerRail.kt#xib241");
                $composer4.startReplaceGroup(-961929492);
                ComposerKt.sourceInformation($composer4, "208@8624L164,204@8453L433");
                if (expanded) {
                    Modifier modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.Color(1493172224), null, 2, null);
                    $composer4.startReplaceGroup(-961917014);
                    ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
                    it$iv3 = $composer4.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv14 = InteractionSourceKt.MutableInteractionSource();
                        $composer4.updateRememberedValue(value$iv14);
                    } else {
                        value$iv14 = it$iv3;
                    }
                    $composer4.endReplaceGroup();
                    $this$AppDrawerRail_u24lambda_u2447 = $this$AppDrawerRail_u24lambda_u2446;
                    $composer$iv = $composer4;
                    $composer2 = $composer4;
                    $composer3 = null;
                    BoxKt.Box(ClickableKt.m266clickableO2vRcR0(modifierM236backgroundbw27NRU$default, (MutableInteractionSource) value$iv14, null, (28 & 4) != 0, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null, onClose), $composer2, 0);
                } else {
                    $composer2 = $composer4;
                    $this$AppDrawerRail_u24lambda_u2447 = $this$AppDrawerRail_u24lambda_u2446;
                    $composer$iv = $composer4;
                    $composer3 = null;
                }
                $composer2.endReplaceGroup();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default($this$AppDrawerRail_u24lambda_u2447.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null);
                if (expanded) {
                    modifierFillMaxHeight$default = SizeKt.fillMaxHeight(PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(LocationRequestCompat.QUALITY_LOW_POWER), 7, null), 0.74f);
                } else {
                    modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                }
                Modifier modifierM236backgroundbw27NRU$default2 = BackgroundKt.m236backgroundbw27NRU$default(modifierFillMaxWidth$default.then(modifierFillMaxHeight$default), Ledger.INSTANCE.m7128getPaper0d7_KjU(), null, 2, null);
                $composer2.startReplaceGroup(-961886690);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue(value$iv12);
                } else {
                    value$iv12 = it$iv;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) value$iv12;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-961880344);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                $this$cache$iv2 = $composer2;
                it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv13 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv13);
                } else {
                    value$iv13 = it$iv2;
                }
                $composer2.endReplaceGroup();
                BoxWithConstraintsKt.BoxWithConstraints(ClickableKt.m266clickableO2vRcR0(modifierM236backgroundbw27NRU$default2, mutableInteractionSource, null, (28 & 4) != 0, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null, (Function0) value$iv13), null, false, ComposableLambdaKt.rememberComposableLambda(-1143363156, true, new DrawerRailKt$AppDrawerRail$5$4(recentsShown, sections, folderEntries, searching, scope, listState, expandedFolder$delegate, listEmptyList, results, nightBlocked, onNightBlocked, onLaunch, onLongClick, timeFmt, function4, function5, function3, query$delegate), $composer2, 54), $composer2, 3072, 6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function7 = function3;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i14 = ((6 >> 6) & 112) | 6;
            $this$AppDrawerRail_u24lambda_u2446 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 245386824, "C232@9572L152,236@9775L2,238@9806L12961,216@8905L13862:DrawerRail.kt#xib241");
            $composer4.startReplaceGroup(-961929492);
            ComposerKt.sourceInformation($composer4, "208@8624L164,204@8453L433");
            if (expanded) {
                Modifier modifierM236backgroundbw27NRU$default3 = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.Color(1493172224), null, 2, null);
                $composer4.startReplaceGroup(-961917014);
                ComposerKt.sourceInformation($composer4, "CC(remember):DrawerRail.kt#9igjgp");
                it$iv3 = $composer4.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv14 = InteractionSourceKt.MutableInteractionSource();
                    $composer4.updateRememberedValue(value$iv14);
                } else {
                    value$iv14 = it$iv3;
                }
                $composer4.endReplaceGroup();
                $this$AppDrawerRail_u24lambda_u2447 = $this$AppDrawerRail_u24lambda_u2446;
                $composer$iv = $composer4;
                $composer2 = $composer4;
                $composer3 = null;
                BoxKt.Box(ClickableKt.m266clickableO2vRcR0(modifierM236backgroundbw27NRU$default3, (MutableInteractionSource) value$iv14, null, (28 & 4) != 0, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null, onClose), $composer2, 0);
            } else {
                $composer2 = $composer4;
                $this$AppDrawerRail_u24lambda_u2447 = $this$AppDrawerRail_u24lambda_u2446;
                $composer$iv = $composer4;
                $composer3 = null;
            }
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default($this$AppDrawerRail_u24lambda_u2447.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null);
            if (expanded) {
                modifierFillMaxHeight$default = SizeKt.fillMaxHeight(PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(LocationRequestCompat.QUALITY_LOW_POWER), 7, null), 0.74f);
            } else {
                modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
            }
            Modifier modifierM236backgroundbw27NRU$default4 = BackgroundKt.m236backgroundbw27NRU$default(modifierFillMaxWidth$default2.then(modifierFillMaxHeight$default), Ledger.INSTANCE.m7128getPaper0d7_KjU(), null, 2, null);
            $composer2.startReplaceGroup(-961886690);
            ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
            $this$cache$iv = $composer2;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv12 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue(value$iv12);
            } else {
                value$iv12 = it$iv;
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) value$iv12;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-961880344);
            ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
            $this$cache$iv2 = $composer2;
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv13 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $this$cache$iv2.updateRememberedValue(value$iv13);
            } else {
                value$iv13 = it$iv2;
            }
            $composer2.endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(ClickableKt.m266clickableO2vRcR0(modifierM236backgroundbw27NRU$default4, mutableInteractionSource2, null, (28 & 4) != 0, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null, (Function0) value$iv13), null, false, ComposableLambdaKt.rememberComposableLambda(-1143363156, true, new DrawerRailKt$AppDrawerRail$5$4(recentsShown, sections, folderEntries, searching, scope, listState, expandedFolder$delegate, listEmptyList, results, nightBlocked, onNightBlocked, onLaunch, onLongClick, timeFmt, function4, function5, function3, query$delegate), $composer2, 54), $composer2, 3072, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function9 = function7;
            final List<WebShortcut> list3 = listEmptyList;
            final Function1<? super WebShortcut, Unit> function10 = function4;
            final Function1<? super WebShortcut, Unit> function11 = function5;
            final List<QuickFolder> list4 = listEmptyList2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.AppDrawerRail$lambda$47(apps, expanded, function9, onClose, onLaunch, onLongClick, list3, function10, function11, list4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppDrawerRail$lambda$16$lambda$13(Function2 $tmp0, Object p0, Object p1) {
        return ((Number) $tmp0.invoke(p0, p1)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppDrawerRail$lambda$16$lambda$12(Collator $collator, AppEntry a, AppEntry b) {
        return $collator.compare(a.getLabel(), b.getLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppDrawerRail$lambda$22(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppDrawerRail$lambda$25(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppDrawerRail$lambda$33$lambda$32(Context $drawerContext, AppEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Toast.makeText($drawerContext, "夜の制限中は使えません", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailColumn(final List<String> list, String str, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Object obj;
        Object objMutableStateOf$default3;
        Object obj2;
        Function0<ComposeUiNode> function0;
        long sp;
        final String str2;
        Object obj3;
        Function0<ComposeUiNode> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(520818014);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RailColumn)P(1)547@23897L38,548@23960L30,549@24009L66,552@24095L31,575@24822L111,579@24966L408,590@25407L350,571@24655L2725:DrawerRail.kt#xib241");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(520818014, i3, -1, "com.qnaiv.folddesktop.RailColumn (DrawerRail.kt:541)");
            }
            composerStartRestartGroup.startReplaceGroup(-1754707893);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(Float.NaN), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1754705885);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue2;
            }
            final MutableState mutableState2 = (MutableState) objMutableStateOf$default2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1754704281);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(list);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                int size = list.size();
                float[] fArr = new float[size];
                for (int i4 = 0; i4 < size; i4++) {
                    fArr[i4] = Float.NaN;
                }
                composerStartRestartGroup.updateRememberedValue(fArr);
                obj = fArr;
            } else {
                obj = objRememberedValue3;
            }
            final float[] fArr2 = (float[]) obj;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1754701564);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default3);
            } else {
                objMutableStateOf$default3 = objRememberedValue4;
            }
            MutableState mutableState3 = (MutableState) objMutableStateOf$default3;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM685paddingqDBjuR0$default = PaddingKt.m685paddingqDBjuR0$default(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(36)), 0.0f, 1, null), Ledger.INSTANCE.m7126getPanelSurface0d7_KjU(), null, 2, null), 0.0f, Dp.m6299constructorimpl(88), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceGroup(-1754678220);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return DrawerRailKt.RailColumn$lambda$61$lambda$60(mutableState, mutableState2, (LayoutCoordinates) obj4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue5;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierM685paddingqDBjuR0$default, (Function1) obj2);
            composerStartRestartGroup.startReplaceGroup(-1754673315);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(fArr2) | ((i3 & 896) == 256);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new DrawerRailKt$RailColumn$2$1(mutableState3, mutableState, list, fArr2, function1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierOnGloballyPositioned, list, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6);
            composerStartRestartGroup.startReplaceGroup(-1754659261);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(fArr2) | ((i3 & 896) == 256);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new DrawerRailKt$RailColumn$3$1(mutableState, list, fArr2, function1, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, list, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            String str3 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
            String str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            Composer composerM3333constructorimpl = androidx.compose.runtime.Updater.m3333constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3333constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3333constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3333constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3333constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int i7 = ((384 >> 6) & 112) | 6;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -829630909, "C:DrawerRail.kt#xib241");
            float fRailColumn$lambda$52 = (!(list.isEmpty() ^ true) || RailColumn$lambda$52(mutableState2) <= 0) ? 0.0f : RailColumn$lambda$52(mutableState2) / list.size();
            composerStartRestartGroup.startReplaceGroup(-580948139);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*615@26538L7");
            if (fRailColumn$lambda$52 > 0.0f) {
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density = (Density) objConsume;
                sp = density.mo376toSpkPz2Gy4(Math.min(density.mo373toPx0680j_4(Dp.m6299constructorimpl(12)), 0.55f * fRailColumn$lambda$52));
            } else {
                sp = TextUnitKt.getSp(12);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-580941510);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*624@26817L132,622@26719L645");
            List<String> list2 = list;
            int i8 = 0;
            final int i9 = 0;
            for (Object obj4 : list2) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float f = fRailColumn$lambda$52;
                String str5 = (String) obj4;
                List<String> list3 = list2;
                int i11 = i8;
                int i12 = i7;
                MutableState mutableState4 = mutableState;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-737037273);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DrawerRail.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(fArr2) | composerStartRestartGroup.changed(i9);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function1() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return DrawerRailKt.RailColumn$lambda$69$lambda$68$lambda$66$lambda$65(fArr2, i9, (LayoutCoordinates) obj5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue8;
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierFillMaxWidth$default, (Function1) obj3);
                Alignment center = Alignment.INSTANCE.getCenter();
                float[] fArr3 = fArr2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str3);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                String str6 = str3;
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnGloballyPositioned2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str4);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function2 = constructor2;
                    composerStartRestartGroup.createNode(function2);
                } else {
                    function2 = constructor2;
                    composerStartRestartGroup.useNode();
                }
                String str7 = str4;
                Composer composerM3333constructorimpl2 = androidx.compose.runtime.Updater.m3333constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3333constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3333constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3333constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3333constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i15 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 149278214, "C630@27035L315:DrawerRail.kt#xib241");
                TextKt.m2373Text4IGK_g(str5, (Modifier) null, Intrinsics.areEqual(str5, str) ? Ledger.INSTANCE.m7099getAccent0d7_KjU() : Ledger.INSTANCE.m7124getMuted0d7_KjU(), sp, (FontStyle) null, Intrinsics.areEqual(str5, str) ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fArr2 = fArr3;
                i7 = i12;
                mutableState = mutableState4;
                i8 = i11;
                i9 = i10;
                fRailColumn$lambda$52 = f;
                list2 = list3;
                str3 = str6;
                str4 = str7;
            }
            str2 = str;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            str2 = str;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return DrawerRailKt.RailColumn$lambda$70(list, str2, function1, i, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final float RailColumn$lambda$49(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    private static final void RailColumn$lambda$50(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final int RailColumn$lambda$52(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    private static final void RailColumn$lambda$53(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final int RailColumn$lambda$56(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailColumn$lambda$57(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final void RailColumn$select(List<String> list, float[] centers, Function1<? super String, Unit> function1, MutableState<Integer> mutableState, float rootY) {
        boolean z;
        if (list.isEmpty()) {
            return;
        }
        int length = centers.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            float element$iv = centers[i2];
            if (Float.isNaN(element$iv)) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return;
        }
        int best = 0;
        float bestD = Float.MAX_VALUE;
        int index$iv = 0;
        int length2 = centers.length;
        while (i < length2) {
            float item$iv = centers[i];
            int index$iv2 = index$iv + 1;
            float d = Math.abs(item$iv - rootY);
            if (d < bestD) {
                bestD = d;
                best = index$iv;
            }
            i++;
            index$iv = index$iv2;
        }
        if (best != RailColumn$lambda$56(mutableState)) {
            RailColumn$lambda$57(mutableState, best);
            function1.invoke(list.get(best));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailColumn$selectLocal(MutableState<Float> mutableState, List<String> list, float[] centers, Function1<? super String, Unit> function1, MutableState<Integer> mutableState2, float y) {
        if (!Float.isNaN(RailColumn$lambda$49(mutableState))) {
            RailColumn$select(list, centers, function1, mutableState2, RailColumn$lambda$49(mutableState) + y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailColumn$lambda$61$lambda$60(MutableState $railRootY$delegate, MutableState $railHeightPx$delegate, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RailColumn$lambda$50($railRootY$delegate, Offset.m3600getYimpl(LayoutCoordinatesKt.positionInRoot(it)));
        RailColumn$lambda$53($railHeightPx$delegate, IntSize.m6468getHeightimpl(it.mo5183getSizeYbymL2g()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailColumn$lambda$69$lambda$68$lambda$66$lambda$65(float[] $centers, int $i, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $centers[$i] = Offset.m3600getYimpl(LayoutCoordinatesKt.positionInRoot(it)) + (IntSize.m6468getHeightimpl(it.mo5183getSizeYbymL2g()) / 2.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailSectionText(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-880016853);
        ComposerKt.sourceInformation($composer3, "C(RailSectionText)649@27620L137:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-880016853, $dirty2, -1, "com.qnaiv.folddesktop.RailSectionText (DrawerRail.kt:648)");
            }
            $composer2 = $composer3;
            TextKt.m2373Text4IGK_g(text, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getExtraBold(), (FontFamily) null, TextUnitKt.getSp(1.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 12782592, 0, 130898);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailSectionText$lambda$71(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: RailSectionLabel-ziNgDLE, reason: not valid java name */
    public static final void m6883RailSectionLabelziNgDLE(final String text, final float top, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1966558414);
        ComposerKt.sourceInformation($composer2, "C(RailSectionLabel)P(!,1:c#ui.unit.Dp)661@27866L114:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(top) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1966558414, $dirty2, -1, "com.qnaiv.folddesktop.RailSectionLabel (DrawerRail.kt:660)");
            }
            Modifier modifier$iv = PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6299constructorimpl(16), top, 0.0f, Dp.m6299constructorimpl(4), 4, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1620812847, "C664@27953L21:DrawerRail.kt#xib241");
            RailSectionText(text, $composer2, $dirty2 & 14);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailSectionLabel_ziNgDLE$lambda$73(text, top, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void RailTileCell(final AppEntry app, final Modifier modifier, final boolean blocked, final Function0<Unit> function0, final Function0<Unit> function1, String sub, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        String sub2;
        Composer $composer3 = $composer.startRestartGroup(-1356728365);
        ComposerKt.sourceInformation($composer3, "C(RailTileCell)P(!1,2)682@28428L982:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(app) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(modifier) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(blocked) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str = sub;
        } else if ((196608 & $changed) == 0) {
            str = sub;
            $dirty |= $composer3.changed(str) ? 131072 : 65536;
        } else {
            str = sub;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            sub2 = str;
        } else {
            String sub3 = i2 != 0 ? null : str;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1356728365, $dirty2, -1, "com.qnaiv.folddesktop.RailTileCell (DrawerRail.kt:681)");
            }
            Modifier modifier$iv = AlphaKt.alpha(PaddingKt.m682paddingVpY3zN4(ClickableKt.m272combinedClickablecJG_KMw(ThemeKt.pressScale$default(modifier, false, 1, null), (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function1, (47 & 32) != 0 ? null : null, function0), Dp.m6299constructorimpl(2), Dp.m6299constructorimpl(6)), blocked ? 0.45f : 1.0f);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 789216551, "C692@28766L144,696@28919L29,697@28957L288:DrawerRail.kt#xib241");
            ImageKt.m292Image5hnEew(app.getImage(), app.getLabel(), NowHomeKt.m7320appIconFrame3ABfNKs(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Dp.m6299constructorimpl(44)), null, null, 0.0f, null, 0, $composer3, 0, 248);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(4)), $composer3, 6);
            String label = app.getLabel();
            Ledger ledger = Ledger.INSTANCE;
            TextKt.m2373Text4IGK_g(label, (Modifier) null, blocked ? ledger.m7124getMuted0d7_KjU() : ledger.m7123getInk0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, sub3 != null ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3120, 120786);
            $composer3.startReplaceGroup(1826589044);
            ComposerKt.sourceInformation($composer3, "706@29285L109");
            if (sub3 != null) {
                $composer2 = $composer3;
                TextKt.m2373Text4IGK_g(sub3, (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 15) & 14) | 3072, 3072, 122866);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            sub2 = sub3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = sub2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailTileCell$lambda$75(app, modifier, blocked, function0, function1, str2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailGridRow(final List<AppEntry> list, final int columns, final Set<String> set, final Function1<? super AppEntry, Unit> function1, final Function1<? super AppEntry, Unit> function2, final Function1<? super AppEntry, Unit> function3, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Object value$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1732172138);
        ComposerKt.sourceInformation($composer2, "C(RailGridRow)P(5,1)726@29785L534:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(columns) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(set) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732172138, $dirty2, -1, "com.qnaiv.folddesktop.RailGridRow (DrawerRail.kt:725)");
            }
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i3 = ((6 >> 6) & 112) | 6;
            RowScope $this$RailGridRow_u24lambda_u2482 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -338417536, "C:DrawerRail.kt#xib241");
            $composer2.startReplaceGroup(1928745992);
            ComposerKt.sourceInformation($composer2, "*733@30039L111,737@30182L20,731@29946L270");
            List<AppEntry> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final AppEntry app = (AppEntry) element$iv;
                int $i$f$forEach2 = $i$f$forEach;
                final boolean isBlocked = set.contains(app.getPkg());
                Modifier modifierWeight$default = RowScope.weight$default($this$RailGridRow_u24lambda_u2482, Modifier.INSTANCE, 1.0f, false, 2, null);
                int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                $composer2.startReplaceGroup(1540846642);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                Modifier materialized$iv$iv2 = materialized$iv$iv;
                int i4 = i2;
                boolean invalid$iv = $composer2.changed(isBlocked) | (($dirty2 & 7168) == 2048) | $composer2.changedInstance(app) | (($dirty2 & 57344) == 16384);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrawerRailKt.RailGridRow$lambda$82$lambda$80$lambda$77$lambda$76(isBlocked, function1, app, function2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function4 = (Function0) value$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1540851127);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                boolean invalid$iv2 = ((458752 & $dirty2) == 131072) | $composer2.changedInstance(app);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrawerRailKt.RailGridRow$lambda$82$lambda$80$lambda$79$lambda$78(function3, app);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer2.endReplaceGroup();
                RailTileCell(app, modifierWeight$default, isBlocked, function4, (Function0) value$iv2, null, $composer2, 0, 32);
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
                materialized$iv$iv = materialized$iv$iv2;
                i2 = i4;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1928757394);
            ComposerKt.sourceInformation($composer2, "*741@30276L27");
            int size = columns - list.size();
            for (int i5 = 0; i5 < size; i5++) {
                SpacerKt.Spacer(RowScope.weight$default($this$RailGridRow_u24lambda_u2482, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailGridRow$lambda$83(list, columns, set, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailGridRow$lambda$82$lambda$80$lambda$77$lambda$76(boolean $isBlocked, Function1 $onBlockedTap, AppEntry $app, Function1 $onLaunch) {
        if ($isBlocked) {
            $onBlockedTap.invoke($app);
        } else {
            $onLaunch.invoke($app);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailGridRow$lambda$82$lambda$80$lambda$79$lambda$78(Function1 $onLongClick, AppEntry $app) {
        $onLongClick.invoke($app);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailRecentsBand(final List<Pair<AppEntry, Long>> list, final SimpleDateFormat timeFmt, final Set<String> set, final Function1<? super AppEntry, Unit> function1, final Function1<? super AppEntry, Unit> function2, final Function1<? super AppEntry, Unit> function3, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function4;
        Object value$iv;
        Object value$iv2;
        Set<String> set2 = set;
        Composer $composer2 = $composer.startRestartGroup(-2032672693);
        ComposerKt.sourceInformation($composer2, "C(RailRecentsBand)P(4,5)759@30744L881:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(timeFmt) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(set2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2032672693, $dirty2, -1, "com.qnaiv.folddesktop.RailRecentsBand (DrawerRail.kt:758)");
            }
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(PaddingKt.m685paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(16), Dp.m6299constructorimpl(14), Dp.m6299constructorimpl(16), 0.0f, 8, null), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12))), Dp.m6299constructorimpl(10), Dp.m6299constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -819651983, "C767@31022L27,768@31058L29,769@31096L523:DrawerRail.kt#xib241");
            RailSectionText("最近使ったアプリ", $composer2, 6);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int $changed$iv = 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor2;
                $composer2.createNode(function4);
            } else {
                function4 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            int i4 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int $changed2 = ((6 >> 6) & 112) | 6;
            RowScope $this$RailRecentsBand_u24lambda_u2490_u24lambda_u2489 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1689129425, "C:DrawerRail.kt#xib241");
            $composer2.startReplaceGroup(193035626);
            ComposerKt.sourceInformation($composer2, "*774@31337L123,778@31496L20,772@31236L359");
            List<Pair<AppEntry, Long>> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final AppEntry app = (AppEntry) pair.component1();
                int i5 = i4;
                long t = ((Number) pair.component2()).longValue();
                int $i$f$forEach2 = $i$f$forEach;
                final boolean isBlocked = set2.contains(app.getPkg());
                Modifier modifierWeight$default = RowScope.weight$default($this$RailRecentsBand_u24lambda_u2490_u24lambda_u2489, Modifier.INSTANCE, 1.0f, false, 2, null);
                int $changed$iv2 = $changed$iv;
                $composer2.startReplaceGroup(-1863885866);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                Modifier materialized$iv$iv3 = materialized$iv$iv2;
                int $changed3 = $changed2;
                boolean invalid$iv = $composer2.changed(isBlocked) | (($dirty2 & 7168) == 2048) | $composer2.changedInstance(app) | (($dirty2 & 57344) == 16384);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrawerRailKt.RailRecentsBand$lambda$90$lambda$89$lambda$88$lambda$85$lambda$84(isBlocked, function1, app, function2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function5 = (Function0) value$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1863880881);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                boolean invalid$iv2 = ((458752 & $dirty2) == 131072) | $composer2.changedInstance(app);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrawerRailKt.RailRecentsBand$lambda$90$lambda$89$lambda$88$lambda$87$lambda$86(function3, app);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer2.endReplaceGroup();
                RailTileCell(app, modifierWeight$default, isBlocked, function5, (Function0) value$iv2, timeFmt.format(new Date(t)), $composer2, 0, 0);
                set2 = set;
                $changed2 = $changed3;
                $this$forEach$iv = $this$forEach$iv2;
                i4 = i5;
                $i$f$forEach = $i$f$forEach2;
                $changed$iv = $changed$iv2;
                materialized$iv$iv2 = materialized$iv$iv3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailRecentsBand$lambda$91(list, timeFmt, set, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailRecentsBand$lambda$90$lambda$89$lambda$88$lambda$85$lambda$84(boolean $isBlocked, Function1 $onBlockedTap, AppEntry $app, Function1 $onLaunch) {
        if ($isBlocked) {
            $onBlockedTap.invoke($app);
        } else {
            $onLaunch.invoke($app);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailRecentsBand$lambda$90$lambda$89$lambda$88$lambda$87$lambda$86(Function1 $onLongClick, AppEntry $app) {
        $onLongClick.invoke($app);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0554  */
    /* JADX WARN: Code duplicated, block: B:103:0x0560  */
    /* JADX WARN: Code duplicated, block: B:104:0x0566  */
    /* JADX WARN: Code duplicated, block: B:107:0x0597  */
    /* JADX WARN: Code duplicated, block: B:111:0x05ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:116:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:119:0x071e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x027a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0286  */
    /* JADX WARN: Code duplicated, block: B:74:0x028c  */
    /* JADX WARN: Code duplicated, block: B:77:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:89:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:92:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0405  */
    /* JADX WARN: Code duplicated, block: B:96:0x0408  */
    public static final void RailFolderRow(final QuickFolder folder, final List<AppEntry> list, final boolean open, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        Arrangement.Vertical verticalArrangement$iv;
        boolean invalid$iv;
        Object value$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv4;
        int $dirty;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str;
        Composer $composer2 = $composer.startRestartGroup(-745547721);
        ComposerKt.sourceInformation($composer2, "C(RailFolderRow)P(!2,3)797@31974L1316:DrawerRail.kt#xib241");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(folder) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(open) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745547721, $dirty2, -1, "com.qnaiv.folddesktop.RailFolderRow (DrawerRail.kt:796)");
            }
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6299constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor4;
                $composer2.createNode(function1);
            } else {
                function1 = constructor4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 966811488, "C800@32097L14,798@32029L1236,834@33274L10:DrawerRail.kt#xib241");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(-245906262);
                ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
                if (($dirty2 & 7168) == 2048) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrawerRailKt.RailFolderRow$lambda$97$lambda$93$lambda$92(function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(9), 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$RailFolderRow_u24lambda_u2497_u24lambda_u2496 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -281803697, "C804@32238L401,816@32652L29,817@32694L436,829@33143L112:DrawerRail.kt#xib241");
                    Modifier modifier$iv3 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(10)));
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor2;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv4 = measurePolicy$iv3;
                    } else {
                        measurePolicy$iv4 = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                        $dirty = $dirty2;
                        MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                        Modifier modifier$iv4 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2496, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function4 = constructor3;
                            $composer2.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                        TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                        TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (open) {
                            str = "∨";
                        } else {
                            str = "›";
                        }
                        TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                    $dirty = $dirty2;
                    MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                    Modifier modifier$iv5 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2496, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv5 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function4 = constructor3;
                        $composer2.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                    TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                    TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (open) {
                        str = "∨";
                    } else {
                        str = "›";
                    }
                    TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i14 = ((384 >> 6) & 112) | 6;
                RowScope $this$RailFolderRow_u24lambda_u2497_u24lambda_u2497 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -281803697, "C804@32238L401,816@32652L29,817@32694L436,829@33143L112:DrawerRail.kt#xib241");
                Modifier modifier$iv6 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(10)));
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor2;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i16 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                    $dirty = $dirty2;
                    MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                    Modifier modifier$iv7 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2497, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv4, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv7 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function4 = constructor3;
                        $composer2.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i18 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                    TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                    TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (open) {
                        str = "∨";
                    } else {
                        str = "›";
                    }
                    TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                $dirty = $dirty2;
                MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv8 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2497, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor3;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (open) {
                    str = "∨";
                } else {
                    str = "›";
                }
                TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i21 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 966811488, "C800@32097L14,798@32029L1236,834@33274L10:DrawerRail.kt#xib241");
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-245906262);
            ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
            if (($dirty2 & 7168) == 2048) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DrawerRailKt.RailFolderRow$lambda$97$lambda$93$lambda$92(function0);
                }
            };
            $composer2.updateRememberedValue(value$iv);
            $composer2.endReplaceGroup();
            Modifier modifier$iv9 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(9), 1, null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv9 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i113 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i114 = ((384 >> 6) & 112) | 6;
                RowScope $this$RailFolderRow_u24lambda_u2497_u24lambda_u2498 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -281803697, "C804@32238L401,816@32652L29,817@32694L436,829@33143L112:DrawerRail.kt#xib241");
                Modifier modifier$iv10 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(10)));
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv10 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor2;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i116 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                    $dirty = $dirty2;
                    MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                    Modifier modifier$iv11 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2498, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv6, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function4 = constructor3;
                        $composer2.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    int i118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                    TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                    TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (open) {
                        str = "∨";
                    } else {
                        str = "›";
                    }
                    TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i119 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i1110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                $dirty = $dirty2;
                MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv12 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2498, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv7, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv12 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor3;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111 = ($changed$iv$iv$iv12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                int i1112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (open) {
                    str = "∨";
                } else {
                    str = "›";
                }
                TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i1113 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i1114 = ((384 >> 6) & 112) | 6;
            RowScope $this$RailFolderRow_u24lambda_u2497_u24lambda_u2499 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -281803697, "C804@32238L401,816@32652L29,817@32694L436,829@33143L112:DrawerRail.kt#xib241");
            Modifier modifier$iv13 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(10)));
            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv13 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor2;
                $composer2.createNode(function3);
            } else {
                function3 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv4 = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i1115 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i1116 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
                $dirty = $dirty2;
                MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv14 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2499, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv8, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv14 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor3;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i1117 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i1118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
                TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
                TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (open) {
                    str = "∨";
                } else {
                    str = "›";
                }
                TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv4 = measurePolicy$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash13);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i1119 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            int i11110 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1228551291, "C810@32461L164:DrawerRail.kt#xib241");
            $dirty = $dirty2;
            MainActivityKt.m7209DockFolderIconUuyPYSY(list, function0, Dp.m6299constructorimpl(44), Dp.m6299constructorimpl(15), $composer2, (($dirty2 >> 3) & 14) | 3456 | (($dirty2 >> 6) & 112), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
            Modifier modifier$iv15 = RowScope.weight$default($this$RailFolderRow_u24lambda_u2497_u24lambda_u2499, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv9, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv15 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor3;
                $composer2.createNode(function4);
            } else {
                function4 = constructor3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111 = ($changed$iv$iv$iv15 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
            int i11112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1228267951, "C818@32740L233,824@32990L126:DrawerRail.kt#xib241");
            TextKt.m2373Text4IGK_g(folder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120786);
            TextKt.m2373Text4IGK_g(list.size() + "つのアプリ", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (open) {
                str = "∨";
            } else {
                str = "›";
            }
            TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailFolderRow$lambda$98(folder, list, open, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailFolderRow$lambda$97$lambda$93$lambda$92(Function0 $onToggle) {
        $onToggle.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RailWebRow(final WebShortcut sc, final Function1<? super WebShortcut, Unit> function1, final Function1<? super WebShortcut, Unit> function2, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Object value$iv2;
        Function0<ComposeUiNode> function3;
        Composer $composer2 = $composer.startRestartGroup(1865949494);
        ComposerKt.sourceInformation($composer2, "C(RailWebRow)P(2)849@33684L1434:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sc) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1865949494, $dirty, -1, "com.qnaiv.folddesktop.RailWebRow (DrawerRail.kt:848)");
            }
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6299constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1702389074, "C855@33928L19,854@33876L16,850@33739L1354,887@35102L10:DrawerRail.kt#xib241");
            Modifier modifierPressScale$default = ThemeKt.pressScale$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 1, null);
            $composer2.startReplaceGroup(609109799);
            ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRailKt.RailWebRow$lambda$104$lambda$100$lambda$99(function2, sc);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Function0 function4 = (Function0) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(609108132);
            ComposerKt.sourceInformation($composer2, "CC(remember):DrawerRail.kt#9igjgp");
            boolean invalid$iv2 = (($dirty & 112) == 32) | (($dirty & 14) == 4);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRailKt.RailWebRow$lambda$104$lambda$102$lambda$101(function1, sc);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv2 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m272combinedClickablecJG_KMw(modifierPressScale$default, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function4, (47 & 32) != 0 ? null : null, (Function0) value$iv2), 0.0f, Dp.m6299constructorimpl(9), 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor2;
                $composer2.createNode(function3);
            } else {
                function3 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$RailWebRow_u24lambda_u24104_u24lambda_u24103 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 315706065, "C860@34103L24,870@34450L29,871@34492L256,877@34761L27,878@34814L26:DrawerRail.kt#xib241");
            ImageBitmap icon = ShortcutsKt.rememberShortcutIcon(sc, $composer2, $dirty & 14);
            if (icon != null) {
                $composer2.startReplaceGroup(315747604);
                ComposerKt.sourceInformation($composer2, "862@34176L187");
                ImageKt.m292Image5hnEew(icon, sc.getLabel(), NowHomeKt.m7320appIconFrame3ABfNKs(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(40)), Dp.m6299constructorimpl(40)), null, null, 0.0f, null, 0, $composer2, 0, 248);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(315965689);
                ComposerKt.sourceInformation($composer2, "868@34401L22");
                NowHomeKt.m7309AppChiprAjV9yQ(sc.getPkg(), Dp.m6299constructorimpl(40), $composer2, 48, 0);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer2, 6);
            TextKt.m2373Text4IGK_g(sc.getLabel(), $this$RailWebRow_u24lambda_u24104_u24lambda_u24103.weight(Modifier.INSTANCE, 1.0f, false), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120784);
            SpacerKt.Spacer(RowScope.weight$default($this$RailWebRow_u24lambda_u24104_u24lambda_u24103, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            String domain = ShortcutsKt.rememberShortcutDomain(sc, $composer2, $dirty & 14);
            $composer2.startReplaceGroup(-543981671);
            ComposerKt.sourceInformation($composer2, "880@34891L178");
            if (domain != null) {
                TextKt.m2373Text4IGK_g(domain, (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120818);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer2, 0, 1);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailWebRow$lambda$105(sc, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailWebRow$lambda$104$lambda$102$lambda$101(Function1 $onLaunch, WebShortcut $sc) {
        $onLaunch.invoke($sc);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RailWebRow$lambda$104$lambda$100$lambda$99(Function1 $onLongClick, WebShortcut $sc) {
        $onLongClick.invoke($sc);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    public static final void RailGojuunHeading(final String key, final int count, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        String str;
        Composer $composer2 = $composer.startRestartGroup(-1485791766);
        ComposerKt.sourceInformation($composer2, "C(RailGojuunHeading)P(1)896@35318L717:DrawerRail.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(key) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1485791766, $dirty, -1, "com.qnaiv.folddesktop.RailGojuunHeading (DrawerRail.kt:895)");
            }
            Modifier modifier$iv = PaddingKt.m684paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(16), Dp.m6299constructorimpl(15), Dp.m6299constructorimpl(16), Dp.m6299constructorimpl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$RailGojuunHeading_u24lambda_u24106 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1085953214, "C904@35550L209,911@35768L29,912@35806L100,916@35915L29,917@35953L76:DrawerRail.kt#xib241");
            if (key.length() != 1) {
                str = key;
            } else {
                char cCharAt = key.charAt(0);
                if (12353 <= cCharAt && cCharAt < 12436) {
                    str = key + "行";
                } else {
                    str = key;
                }
            }
            TextKt.m2373Text4IGK_g(str, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(RowScope.weight$default($this$RailGojuunHeading_u24lambda_u24106, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6299constructorimpl(1)), Ledger.INSTANCE.m7120getHair0d7_KjU(), null, 2, null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            TextKt.m2373Text4IGK_g(String.valueOf(count), (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.DrawerRailKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRailKt.RailGojuunHeading$lambda$107(key, count, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
