package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OverlayService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u008a\u008e\u0002²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u008a\u008e\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u008a\u008e\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u008a\u008e\u0002²\u0006\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\tX\u008a\u008e\u0002²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u008a\u008e\u0002²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002"}, d2 = {"OverlayDockBar", "", "narrow", "", "(ZLandroidx/compose/runtime/Composer;II)V", "OverlayDrawerHost", "expanded", "app_debug", HomeBlocks.APPS, "", "Lcom/qnaiv/folddesktop/AppEntry;", "dockPinned", "", "folders", "Lcom/qnaiv/folddesktop/QuickFolder;", "shortcuts", "Lcom/qnaiv/folddesktop/WebShortcut;", "recentPkgs", "usageAccess", "openPkgs", "sets", "Lcom/qnaiv/folddesktop/SplitSet;", "menuApp", "menuSc"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OverlayServiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$71(boolean z, int i, int i2, Composer composer, int i3) {
        OverlayDockBar(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$126(boolean z, int i, int i2, Composer composer, int i3) {
        OverlayDrawerHost(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void OverlayDockBar(boolean narrow, Composer $composer, final int $changed, final int i) {
        final boolean narrow2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        MutableState recentPkgs$delegate;
        String frontPkg;
        OverlayServiceKt$OverlayDockBar$2$1 value$iv10;
        Function0<ComposeUiNode> function0;
        Object element$iv;
        Context context;
        String str;
        MutableState recentPkgs$delegate2;
        SplitSet sSet;
        final Context context2;
        MutableState recentPkgs$delegate3;
        String str2;
        String str3;
        String str4;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Object value$iv11;
        BoxScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2468;
        int i2;
        int $changed$iv$iv$iv;
        int compositeKeyHash$iv$iv;
        int $changed$iv;
        MutableState recentPkgs$delegate4;
        int $changed2;
        Function0<ComposeUiNode> function4;
        Object value$iv12;
        Object value$iv13;
        final MutableState dockPinned$delegate;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        Object value$iv14;
        int $changed$iv$iv$iv2;
        final MutableState recentPkgs$delegate5;
        boolean invalid$iv;
        Object value$iv15;
        MutableState apps$delegate;
        Iterable $this$mapNotNull$iv;
        Object element$iv2;
        Function0<ComposeUiNode> function7;
        Function0<ComposeUiNode> function8;
        Object value$iv16;
        int $changed$iv2;
        final MutableState recentPkgs$delegate6;
        boolean invalid$iv2;
        Object value$iv17;
        int $i$f$mapNotNull;
        Object element$iv3;
        int $i$f$mapNotNull2;
        Object element$iv4;
        Composer $composer2 = $composer.startRestartGroup(-2132880960);
        ComposerKt.sourceInformation($composer2, "C(OverlayDockBar)494@21240L7,495@21264L27,496@21308L56,500@21563L54,501@21637L59,502@21718L71,505@21812L54,506@21890L34,507@21945L54,508@22016L56,510@22099L1255,510@22078L1276,578@25255L1904,576@25166L15702:OverlayService.kt#xib241");
        int $dirty = $changed;
        int i3 = i & 1;
        if (i3 != 0) {
            $dirty |= 6;
            narrow2 = narrow;
        } else if (($changed & 6) == 0) {
            narrow2 = narrow;
            $dirty |= $composer2.changed(narrow2) ? 4 : 2;
        } else {
            narrow2 = narrow;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $composer2 = $composer2;
        } else {
            boolean narrow3 = i3 != 0 ? false : narrow2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2132880960, $dirty, -1, "com.qnaiv.folddesktop.OverlayDockBar (OverlayService.kt:493)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context3 = (Context) objConsume;
            $composer2.startReplaceGroup(1901360008);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Prefs(context3);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final Prefs prefs = (Prefs) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901361445);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState apps$delegate2 = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901369603);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState dockPinned$delegate2 = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901371976);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState folders$delegate = (MutableState) value$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901374580);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            MutableState shortcuts$delegate = (MutableState) value$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901377571);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            MutableState recentPkgs$delegate7 = (MutableState) value$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901380047);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            MutableState usageAccess$delegate = (MutableState) value$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901381827);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv8;
            }
            MutableState openPkgs$delegate = (MutableState) value$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1901384101);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv9;
            }
            MutableState sets$delegate = (MutableState) value$iv9;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1901387956);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(context3) | $composer2.changedInstance(prefs);
            Object value$iv18 = $composer2.rememberedValue();
            if (invalid$iv3 || value$iv18 == Composer.INSTANCE.getEmpty()) {
                recentPkgs$delegate = recentPkgs$delegate7;
                value$iv18 = new OverlayServiceKt$OverlayDockBar$1$1(context3, prefs, apps$delegate2, dockPinned$delegate2, usageAccess$delegate, folders$delegate, sets$delegate, shortcuts$delegate, openPkgs$delegate, recentPkgs$delegate, null);
                $composer2.updateRememberedValue(value$iv18);
            } else {
                recentPkgs$delegate = recentPkgs$delegate7;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv18, $composer2, 6);
            List<QuickEntry> listBuildQuickEntries = FoldersKt.buildQuickEntries(OverlayDockBar$lambda$5(dockPinned$delegate2), OverlayDockBar$lambda$2(apps$delegate2), OverlayDockBar$lambda$8(folders$delegate), OverlayDockBar$lambda$11(shortcuts$delegate));
            Iterable $this$filter$iv = OverlayDockBar$lambda$20(openPkgs$delegate).isEmpty() ^ true ? OverlayDockBar$lambda$20(openPkgs$delegate) : OverlayDockBar$lambda$14(recentPkgs$delegate);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                MutableState shortcuts$delegate2 = shortcuts$delegate;
                if (!WindowState.INSTANCE.isDismissed(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                shortcuts$delegate = shortcuts$delegate2;
            }
            List openSource = (List) destination$iv$iv;
            Set openSet = CollectionsKt.toSet(openSource);
            List $this$mapNotNull$iv2 = openSource;
            int $i$f$mapNotNull3 = 0;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
                String p = (String) element$iv$iv$iv;
                Iterator it2 = OverlayDockBar$lambda$2(apps$delegate2).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        $i$f$mapNotNull2 = $i$f$mapNotNull3;
                        element$iv4 = null;
                        break;
                    }
                    element$iv4 = it2.next();
                    AppEntry it3 = (AppEntry) element$iv4;
                    $i$f$mapNotNull2 = $i$f$mapNotNull3;
                    if (Intrinsics.areEqual(it3.getPkg(), p)) {
                        break;
                    } else {
                        $i$f$mapNotNull3 = $i$f$mapNotNull2;
                    }
                }
                AppEntry appEntry = (AppEntry) element$iv4;
                if (appEntry != null) {
                    destination$iv$iv2.add(appEntry);
                }
                $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
                $i$f$mapNotNull3 = $i$f$mapNotNull2;
            }
            Iterable $this$filter$iv2 = (List) destination$iv$iv2;
            int $i$f$filter = 0;
            Collection destination$iv$iv3 = new ArrayList();
            Iterable $this$filterTo$iv$iv = $this$filter$iv2;
            for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                Iterable $this$filter$iv3 = $this$filter$iv2;
                AppEntry it4 = (AppEntry) element$iv$iv2;
                int $i$f$filter2 = $i$f$filter;
                Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                if (!OverlayDockBar$lambda$5(dockPinned$delegate2).contains(it4.getPkg())) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$filter$iv2 = $this$filter$iv3;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
            }
            List openApps = (List) destination$iv$iv3;
            if (WindowState.INSTANCE.getHomeInFront() || (frontPkg = WindowState.INSTANCE.getForegroundPkg()) == null || !(!Intrinsics.areEqual(frontPkg, context3.getPackageName()))) {
                frontPkg = null;
            }
            Modifier modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Ledger.INSTANCE.m7126getPanelSurface0d7_KjU(), null, 2, null);
            Unit unit2 = Unit.INSTANCE;
            $composer2.startReplaceGroup(1901489597);
            ComposerKt.sourceInformation($composer2, "CC(remember):OverlayService.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new OverlayServiceKt$OverlayDockBar$2$1(null);
                $composer2.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv10;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierM236backgroundbw27NRU$default, unit2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv10);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $i$f$Column);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv << 6) & 896) | 6;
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
            boolean narrow4 = narrow3;
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1246970159, "C789@34832L6030:OverlayService.kt#xib241");
            Iterable $this$firstOrNull$iv = OverlayDockBar$lambda$8(folders$delegate);
            int $i$f$firstOrNull = 0;
            Iterator it5 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it5.next();
                QuickFolder it6 = (QuickFolder) element$iv;
                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                int $i$f$firstOrNull2 = $i$f$firstOrNull;
                if (Intrinsics.areEqual(it6.getId(), OverlayBus.INSTANCE.getDockFolderId())) {
                    break;
                }
                $this$firstOrNull$iv = $this$firstOrNull$iv2;
                $i$f$firstOrNull = $i$f$firstOrNull2;
            }
            QuickFolder fFolder = (QuickFolder) element$iv;
            $composer2.startReplaceGroup(2037976023);
            ComposerKt.sourceInformation($composer2, "627@27530L1758");
            if (fFolder != null) {
                Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(20), Dp.m6299constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv2 << 6) & 896) | 6;
                Context context4 = context3;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function7 = constructor2;
                    $composer2.createNode(function7);
                } else {
                    function7 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                String str5 = "CC(remember):OverlayService.kt#9igjgp";
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i7 = ((390 >> 6) & 112) | 6;
                RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -809834078, "C631@27716L176,635@27909L28,637@28016L21,636@27954L1157,660@29149L34,660@29128L146:OverlayService.kt#xib241");
                TextKt.m2373Text4IGK_g(fFolder.getName(), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
                Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(RowScope.weight$default($this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(22));
                int $changed$iv3 = 432;
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifierHorizontalScroll$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function8 = constructor3;
                    $composer2.createNode(function8);
                } else {
                    function8 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i9 = ((432 >> 6) & 112) | 6;
                RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2440 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 722794600, "C:OverlayService.kt#xib241");
                $composer2.startReplaceGroup(300414029);
                ComposerKt.sourceInformation($composer2, "*649@28640L234,654@28918L36,646@28459L612");
                Iterable $this$mapNotNull$iv4 = fFolder.getPkgs();
                int $i$f$mapNotNull4 = 0;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv4) {
                    Iterable $this$mapNotNull$iv5 = $this$mapNotNull$iv4;
                    String p2 = (String) element$iv$iv$iv2;
                    Iterator it7 = OverlayDockBar$lambda$2(apps$delegate2).iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            $i$f$mapNotNull = $i$f$mapNotNull4;
                            element$iv3 = null;
                            break;
                        }
                        element$iv3 = it7.next();
                        AppEntry it8 = (AppEntry) element$iv3;
                        $i$f$mapNotNull = $i$f$mapNotNull4;
                        if (Intrinsics.areEqual(it8.getPkg(), p2)) {
                            break;
                        } else {
                            $i$f$mapNotNull4 = $i$f$mapNotNull;
                        }
                    }
                    AppEntry appEntry2 = (AppEntry) element$iv3;
                    if (appEntry2 != null) {
                        destination$iv$iv4.add(appEntry2);
                    }
                    $this$mapNotNull$iv4 = $this$mapNotNull$iv5;
                    $i$f$mapNotNull4 = $i$f$mapNotNull;
                }
                Iterable $this$forEach$iv = (List) destination$iv$iv4;
                int $i$f$forEach = 0;
                Iterator it9 = $this$forEach$iv.iterator();
                while (it9.hasNext()) {
                    Object element$iv5 = it9.next();
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final AppEntry app = (AppEntry) element$iv5;
                    int $i$f$forEach2 = $i$f$forEach;
                    boolean zContains = openSet.contains(app.getPkg());
                    boolean zAreEqual = Intrinsics.areEqual(app.getPkg(), frontPkg);
                    Iterator it10 = it9;
                    float fM6299constructorimpl = Dp.m6299constructorimpl(44);
                    float fM6299constructorimpl2 = Dp.m6299constructorimpl(44);
                    $composer2.startReplaceGroup(-159350445);
                    String str6 = str5;
                    ComposerKt.sourceInformation($composer2, str6);
                    final Context context5 = context4;
                    boolean invalid$iv4 = $composer2.changedInstance(context5) | $composer2.changedInstance(app);
                    RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2441 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2440;
                    Object value$iv19 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        $changed$iv2 = $changed$iv3;
                    } else {
                        $changed$iv2 = $changed$iv3;
                        if (value$iv19 != Composer.INSTANCE.getEmpty()) {
                            recentPkgs$delegate6 = recentPkgs$delegate;
                        }
                        Function0 function9 = (Function0) value$iv19;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-159341747);
                        ComposerKt.sourceInformation($composer2, str6);
                        invalid$iv2 = $composer2.changedInstance(app);
                        MutableState recentPkgs$delegate8 = recentPkgs$delegate6;
                        Object it$iv11 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv17 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$43$lambda$40$lambda$39$lambda$38$lambda$37(app);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv17);
                        } else {
                            value$iv17 = it$iv11;
                        }
                        $composer2.endReplaceGroup();
                        MainActivityKt.m7208DockAppIconnbWgWpA(app, zContains, function9, (Function0) value$iv17, zAreEqual, fM6299constructorimpl, fM6299constructorimpl2, $composer2, 1769472, 0);
                        context4 = context5;
                        $changed$iv$iv$iv5 = $changed$iv$iv$iv5;
                        recentPkgs$delegate = recentPkgs$delegate8;
                        $this$forEach$iv = $this$forEach$iv2;
                        it9 = it10;
                        $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2440 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2441;
                        $changed$iv3 = $changed$iv2;
                        str5 = str6;
                        $i$f$forEach = $i$f$forEach2;
                    }
                    recentPkgs$delegate6 = recentPkgs$delegate;
                    value$iv19 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$43$lambda$40$lambda$39$lambda$36$lambda$35(context5, app, recentPkgs$delegate6);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    Function0 function10 = (Function0) value$iv19;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-159341747);
                    ComposerKt.sourceInformation($composer2, str6);
                    invalid$iv2 = $composer2.changedInstance(app);
                    MutableState recentPkgs$delegate9 = recentPkgs$delegate6;
                    Object it$iv12 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                    }
                    value$iv17 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$43$lambda$40$lambda$39$lambda$38$lambda$37(app);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv17);
                    $composer2.endReplaceGroup();
                    MainActivityKt.m7208DockAppIconnbWgWpA(app, zContains, function10, (Function0) value$iv17, zAreEqual, fM6299constructorimpl, fM6299constructorimpl2, $composer2, 1769472, 0);
                    context4 = context5;
                    $changed$iv$iv$iv5 = $changed$iv$iv$iv5;
                    recentPkgs$delegate = recentPkgs$delegate9;
                    $this$forEach$iv = $this$forEach$iv2;
                    it9 = it10;
                    $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2440 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2443_u24lambda_u2441;
                    $changed$iv3 = $changed$iv2;
                    str5 = str6;
                    $i$f$forEach = $i$f$forEach2;
                }
                context = context4;
                str = str5;
                recentPkgs$delegate2 = recentPkgs$delegate;
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(1082299309);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                    value$iv16 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$43$lambda$42$lambda$41();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                } else {
                    value$iv16 = it$iv13;
                }
                $composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv16, null, false, null, null, null, null, null, null, ComposableSingletons$OverlayServiceKt.INSTANCE.m6825getLambda3$app_debug(), $composer2, 805306374, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                context = context3;
                str = "CC(remember):OverlayService.kt#9igjgp";
                recentPkgs$delegate2 = recentPkgs$delegate;
            }
            $composer2.endReplaceGroup();
            Integer dockSetIndex = OverlayBus.INSTANCE.getDockSetIndex();
            if (dockSetIndex != null) {
                int it11 = dockSetIndex.intValue();
                sSet = (SplitSet) CollectionsKt.getOrNull(OverlayDockBar$lambda$23(sets$delegate), it11);
            } else {
                sSet = null;
            }
            $composer2.startReplaceGroup(2038042223);
            ComposerKt.sourceInformation($composer2, "673@29708L1951");
            if (sSet != null) {
                Iterable $this$mapNotNull$iv6 = sSet.getEntries();
                Collection destination$iv$iv5 = new ArrayList();
                for (Object element$iv$iv$iv3 : $this$mapNotNull$iv6) {
                    SetEntry e = (SetEntry) element$iv$iv$iv3;
                    Iterator it12 = OverlayDockBar$lambda$2(apps$delegate2).iterator();
                    while (true) {
                        if (!it12.hasNext()) {
                            apps$delegate = apps$delegate2;
                            $this$mapNotNull$iv = $this$mapNotNull$iv6;
                            element$iv2 = null;
                            break;
                        }
                        element$iv2 = it12.next();
                        AppEntry it13 = (AppEntry) element$iv2;
                        apps$delegate = apps$delegate2;
                        $this$mapNotNull$iv = $this$mapNotNull$iv6;
                        if (Intrinsics.areEqual(it13.getPkg(), e.getPkg())) {
                            break;
                        }
                        apps$delegate2 = apps$delegate;
                        $this$mapNotNull$iv6 = $this$mapNotNull$iv;
                    }
                    AppEntry appEntry3 = (AppEntry) element$iv2;
                    if (appEntry3 != null) {
                        destination$iv$iv5.add(appEntry3);
                    }
                    apps$delegate2 = apps$delegate;
                    $this$mapNotNull$iv6 = $this$mapNotNull$iv;
                }
                List sApps = (List) destination$iv$iv5;
                Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(20), Dp.m6299constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv4 = (390 << 3) & 112;
                str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
                Context context6 = context;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor4;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor4;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                String str7 = str;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash4);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i11 = ((390 >> 6) & 112) | 6;
                RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -807647338, "C678@29915L233,684@30165L28,687@30297L21,685@30210L1236,713@31484L70,713@31463L182:OverlayService.kt#xib241");
                TextKt.m2373Text4IGK_g(NowHomeKt.setGridLabel(sSet, sApps), (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
                Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(RowScope.weight$default($this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_5 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(22));
                int $changed$iv4 = 432;
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_5, centerVertically2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv5 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifierHorizontalScroll$default2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function6 = constructor5;
                    $composer2.createNode(function6);
                } else {
                    function6 = constructor5;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash5);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i13 = ((432 >> 6) & 112) | 6;
                RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455_u24lambda_u2452 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 725059026, "C:OverlayService.kt#xib241");
                $composer2.startReplaceGroup(300483851);
                ComposerKt.sourceInformation($composer2, "*698@30845L304,705@31193L96,694@30636L770");
                List $this$forEach$iv3 = sApps;
                int $i$f$forEach3 = 0;
                for (Object element$iv6 : $this$forEach$iv3) {
                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                    final AppEntry app2 = (AppEntry) element$iv6;
                    int $i$f$forEach4 = $i$f$forEach3;
                    boolean zContains2 = openSet.contains(app2.getPkg());
                    boolean zAreEqual2 = Intrinsics.areEqual(app2.getPkg(), frontPkg);
                    List sApps2 = sApps;
                    float fM6299constructorimpl3 = Dp.m6299constructorimpl(44);
                    float fM6299constructorimpl4 = Dp.m6299constructorimpl(44);
                    $composer2.startReplaceGroup(-159279815);
                    String str8 = str7;
                    ComposerKt.sourceInformation($composer2, str8);
                    final Context context7 = context6;
                    boolean invalid$iv5 = $composer2.changedInstance(context7) | $composer2.changedInstance(app2);
                    int $changed$iv5 = $changed$iv4;
                    Object value$iv20 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        $changed$iv$iv$iv2 = $changed$iv$iv$iv7;
                    } else {
                        $changed$iv$iv$iv2 = $changed$iv$iv$iv7;
                        if (value$iv20 != Composer.INSTANCE.getEmpty()) {
                            recentPkgs$delegate5 = recentPkgs$delegate2;
                        }
                        Function0 function11 = (Function0) value$iv20;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-159268887);
                        ComposerKt.sourceInformation($composer2, str8);
                        invalid$iv = $composer2.changedInstance(app2);
                        MutableState recentPkgs$delegate10 = recentPkgs$delegate5;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv14 == Composer.INSTANCE.getEmpty()) {
                            value$iv15 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$55$lambda$52$lambda$51$lambda$50$lambda$49(app2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv15);
                        } else {
                            value$iv15 = it$iv14;
                        }
                        $composer2.endReplaceGroup();
                        MainActivityKt.m7208DockAppIconnbWgWpA(app2, zContains2, function11, (Function0) value$iv15, zAreEqual2, fM6299constructorimpl3, fM6299constructorimpl4, $composer2, 1769472, 0);
                        context6 = context7;
                        $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455_u24lambda_u2452 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455_u24lambda_u2452;
                        recentPkgs$delegate2 = recentPkgs$delegate10;
                        $this$forEach$iv3 = $this$forEach$iv4;
                        sApps = sApps2;
                        $changed$iv4 = $changed$iv5;
                        $changed$iv$iv$iv7 = $changed$iv$iv$iv2;
                        str7 = str8;
                        $i$f$forEach3 = $i$f$forEach4;
                    }
                    recentPkgs$delegate5 = recentPkgs$delegate2;
                    value$iv20 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$55$lambda$52$lambda$51$lambda$48$lambda$47(context7, app2, recentPkgs$delegate5);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv20);
                    Function0 function12 = (Function0) value$iv20;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-159268887);
                    ComposerKt.sourceInformation($composer2, str8);
                    invalid$iv = $composer2.changedInstance(app2);
                    MutableState recentPkgs$delegate11 = recentPkgs$delegate5;
                    Object it$iv15 = $composer2.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv15 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$55$lambda$52$lambda$51$lambda$50$lambda$49(app2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    $composer2.endReplaceGroup();
                    MainActivityKt.m7208DockAppIconnbWgWpA(app2, zContains2, function12, (Function0) value$iv15, zAreEqual2, fM6299constructorimpl3, fM6299constructorimpl4, $composer2, 1769472, 0);
                    context6 = context7;
                    $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455_u24lambda_u2452 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2455_u24lambda_u2452;
                    recentPkgs$delegate2 = recentPkgs$delegate11;
                    $this$forEach$iv3 = $this$forEach$iv4;
                    sApps = sApps2;
                    $changed$iv4 = $changed$iv5;
                    $changed$iv$iv$iv7 = $changed$iv$iv$iv2;
                    str7 = str8;
                    $i$f$forEach3 = $i$f$forEach4;
                }
                context2 = context6;
                str = str7;
                recentPkgs$delegate3 = recentPkgs$delegate2;
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(1082374065);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv16 = $composer2.rememberedValue();
                if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                    value$iv14 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$55$lambda$54$lambda$53();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                } else {
                    value$iv14 = it$iv16;
                }
                $composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv14, null, false, null, null, null, null, null, null, ComposableSingletons$OverlayServiceKt.INSTANCE.m6826getLambda4$app_debug(), $composer2, 805306374, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                context2 = context;
                recentPkgs$delegate3 = recentPkgs$delegate2;
                str2 = r15;
                str3 = r8;
            }
            $composer2.endReplaceGroup();
            final String menuPkg = OverlayBus.INSTANCE.getDockMenuPkg();
            $composer2.startReplaceGroup(2038113897);
            ComposerKt.sourceInformation($composer2, "727@32024L2210");
            if (menuPkg != null) {
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(2038122584);
                ComposerKt.sourceInformation($composer2, "734@32366L21");
                Modifier.Companion companionHorizontalScroll$default = narrow4 ? ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null) : Modifier.INSTANCE;
                $composer2.endReplaceGroup();
                Modifier modifier$iv4 = PaddingKt.m682paddingVpY3zN4(modifierFillMaxWidth$default.then(companionHorizontalScroll$default), Dp.m6299constructorimpl(20), Dp.m6299constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv6 << 6) & 896) | 6;
                str4 = str3;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor6;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor6;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash6);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i15 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -804920919, "C742@32690L179,742@32669L294,749@33001L347,757@33350L211,749@32980L581:OverlayService.kt#xib241");
                $composer2.startReplaceGroup(1082412766);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv6 = $composer2.changedInstance(context2) | $composer2.changed(menuPkg);
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$62$lambda$57$lambda$56(context2, menuPkg);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                } else {
                    value$iv12 = it$iv17;
                }
                $composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv12, null, false, null, null, null, null, null, null, ComposableSingletons$OverlayServiceKt.INSTANCE.m6827getLambda5$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(1082422886);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv7 = $composer2.changed(menuPkg) | $composer2.changedInstance(prefs);
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                    dockPinned$delegate = dockPinned$delegate2;
                    value$iv13 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$62$lambda$59$lambda$58(menuPkg, prefs, dockPinned$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                } else {
                    value$iv13 = it$iv18;
                    dockPinned$delegate = dockPinned$delegate2;
                }
                $composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv13, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1905238911, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$OverlayDockBar$3$3$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer $composer3, int $changed3) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        ComposerKt.sourceInformation($composer3, "C758@33372L171:OverlayService.kt#xib241");
                        if (($changed3 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1905238911, $changed3, -1, "com.qnaiv.folddesktop.OverlayDockBar.<anonymous>.<anonymous>.<anonymous> (OverlayService.kt:758)");
                            }
                            TextKt.m2373Text4IGK_g(OverlayServiceKt.OverlayDockBar$lambda$5(dockPinned$delegate).contains(menuPkg) ? "ドックから外す" : "ドックに登録", (Modifier) null, Ledger.INSTANCE.m7136getSub0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(1082441645);
                ComposerKt.sourceInformation($composer2, "769@33959L144,769@33938L264");
                if (openSource.contains(menuPkg)) {
                    $composer2.startReplaceGroup(1082453339);
                    ComposerKt.sourceInformation($composer2, str);
                    boolean invalid$iv8 = $composer2.changedInstance(context2) | $composer2.changed(menuPkg);
                    Object value$iv21 = $composer2.rememberedValue();
                    if (invalid$iv8 || value$iv21 == Composer.INSTANCE.getEmpty()) {
                        value$iv21 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$62$lambda$61$lambda$60(context2, menuPkg);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv21);
                    }
                    $composer2.endReplaceGroup();
                    ButtonKt.TextButton((Function0) value$iv21, null, false, null, null, null, null, null, null, ComposableSingletons$OverlayServiceKt.INSTANCE.m6828getLambda6$app_debug(), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                str4 = str3;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv5 = PaddingKt.m685paddingqDBjuR0$default(PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(20), 0.0f, 2, null), 0.0f, Dp.m6299constructorimpl(13), 0.0f, Dp.m6299constructorimpl(11), 5, null);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv7 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
            int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str4);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor7;
                $composer2.createNode(function1);
            } else {
                function1 = constructor7;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash7);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i17 = ((390 >> 6) & 112) | 6;
            RowScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -802421420, "C795@35073L21,796@35107L5745:OverlayService.kt#xib241");
            ScrollState stripState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            Modifier modifier$iv6 = RowScope.weight$default($this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv8 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str4);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor8;
                $composer2.createNode(function2);
            } else {
                function2 = constructor8;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash8);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int $changed3 = ((0 >> 6) & 112) | 6;
            BoxScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2469 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 729733857, "C797@35150L5646,910@40813L25:OverlayService.kt#xib241");
            Modifier modifierHorizontalScroll$default3 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), stripState, false, null, false, 14, null);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_6 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(22));
            int $changed$iv6 = 432;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_6, centerVertically3, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv9 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
            int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifierHorizontalScroll$default3);
            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Layout = $changed$iv$iv9 << 6;
            int $changed$iv$iv$iv11 = ($i$f$Layout & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str4);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor9;
                $composer2.createNode(function3);
            } else {
                function3 = constructor9;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv9 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash9);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv11 >> 6) & 14;
            int i20 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int $changed4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -637913870, "C:OverlayService.kt#xib241");
            $composer2.startReplaceGroup(-159126387);
            ComposerKt.sourceInformation($composer2, "");
            List<QuickEntry> $this$forEach$iv5 = listBuildQuickEntries;
            int $i$f$forEach5 = 0;
            for (Object element$iv7 : $this$forEach$iv5) {
                Iterable $this$forEach$iv6 = $this$forEach$iv5;
                QuickEntry e2 = (QuickEntry) element$iv7;
                int $i$f$forEach6 = $i$f$forEach5;
                if (e2 instanceof QuickEntry.AppE) {
                    $composer2.startReplaceGroup(-1534796998);
                    ComposerKt.sourceInformation($composer2, "810@35803L811,807@35636L978");
                    i2 = i20;
                    $changed$iv$iv$iv = $changed$iv$iv$iv11;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv10;
                    recentPkgs$delegate4 = recentPkgs$delegate3;
                    $changed2 = $changed4;
                    $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2468 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2469;
                    $changed$iv = $changed$iv6;
                    RedesignKt.HomeDockCell(Intrinsics.areEqual(((QuickEntry.AppE) e2).getApp().getPkg(), frontPkg), openSet.contains(((QuickEntry.AppE) e2).getApp().getPkg()), ComposableLambdaKt.rememberComposableLambda(-1518929101, true, new OverlayServiceKt$OverlayDockBar$3$4$1$1$1$1(e2, context2, recentPkgs$delegate4), $composer2, 54), $composer2, 384);
                    $composer2.endReplaceGroup();
                } else {
                    $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2468 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2469;
                    i2 = i20;
                    $changed$iv$iv$iv = $changed$iv$iv$iv11;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv10;
                    $changed$iv = $changed$iv6;
                    recentPkgs$delegate4 = recentPkgs$delegate3;
                    $changed2 = $changed4;
                    if (e2 instanceof QuickEntry.FolderE) {
                        $composer2.startReplaceGroup(-1534764199);
                        ComposerKt.sourceInformation($composer2, "828@36772L649,826@36668L753");
                        RedesignKt.HomeDockCell(false, false, ComposableLambdaKt.rememberComposableLambda(556485596, true, new OverlayServiceKt$OverlayDockBar$3$4$1$1$1$2(e2), $composer2, 54), $composer2, 438);
                        $composer2.endReplaceGroup();
                    } else if (e2 instanceof QuickEntry.ScE) {
                        $composer2.startReplaceGroup(-1534738531);
                        ComposerKt.sourceInformation($composer2, "843@37575L621,841@37471L725");
                        RedesignKt.HomeDockCell(false, false, ComposableLambdaKt.rememberComposableLambda(1788616891, true, new OverlayServiceKt$OverlayDockBar$3$4$1$1$1$3(e2, context2), $composer2, 54), $composer2, 438);
                        $composer2.endReplaceGroup();
                    } else {
                        if (!(e2 instanceof QuickEntry.SetE)) {
                            $composer2.startReplaceGroup(-1534796369);
                            $composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer2.startReplaceGroup(-1534713563);
                        ComposerKt.sourceInformation($composer2, "858@38351L757,856@38247L861");
                        RedesignKt.HomeDockCell(false, false, ComposableLambdaKt.rememberComposableLambda(-1274219110, true, new OverlayServiceKt$OverlayDockBar$3$4$1$1$1$4(e2), $composer2, 54), $composer2, 438);
                        $composer2.endReplaceGroup();
                    }
                }
                $changed4 = $changed2;
                $this$forEach$iv5 = $this$forEach$iv6;
                $i$f$forEach5 = $i$f$forEach6;
                i20 = i2;
                $changed$iv$iv$iv11 = $changed$iv$iv$iv;
                $changed$iv6 = $changed$iv;
                $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2469 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2468;
                recentPkgs$delegate3 = recentPkgs$delegate4;
                compositeKeyHash$iv$iv10 = compositeKeyHash$iv$iv;
            }
            BoxScope $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u24610 = $this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u2469;
            MutableState recentPkgs$delegate12 = recentPkgs$delegate3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-159012294);
            ComposerKt.sourceInformation($composer2, "*879@39364L713,876@39227L850");
            List $this$forEach$iv7 = openApps;
            int $i$f$forEach7 = 0;
            for (Iterator it14 = $this$forEach$iv7.iterator(); it14.hasNext(); it14 = it14) {
                Object element$iv8 = it14.next();
                AppEntry app3 = (AppEntry) element$iv8;
                RedesignKt.HomeDockCell(Intrinsics.areEqual(app3.getPkg(), frontPkg), true, ComposableLambdaKt.rememberComposableLambda(-826601640, true, new OverlayServiceKt$OverlayDockBar$3$4$1$1$2$1(app3, context2, recentPkgs$delegate12), $composer2, 54), $composer2, 432);
                $this$forEach$iv7 = $this$forEach$iv7;
                $i$f$forEach7 = $i$f$forEach7;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-158982661);
            ComposerKt.sourceInformation($composer2, "898@40279L368,898@40258L498");
            if (listBuildQuickEntries.isEmpty() && openApps.isEmpty() && !OverlayDockBar$lambda$17(usageAccess$delegate)) {
                $composer2.startReplaceGroup(-158977863);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv9 = $composer2.changedInstance(context2);
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv9 || it$iv19 == Composer.INSTANCE.getEmpty()) {
                    value$iv11 = new Function0() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OverlayServiceKt.OverlayDockBar$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65(context2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                } else {
                    value$iv11 = it$iv19;
                }
                $composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv11, null, false, null, null, null, null, null, null, ComposableSingletons$OverlayServiceKt.INSTANCE.m6829getLambda7$app_debug(), $composer2, 805306368, 510);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MainActivityKt.StripEdgeCues($this$OverlayDockBar_u24lambda_u2470_u24lambda_u2469_u24lambda_u24610, stripState, $composer2, $changed3 & 14);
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
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            narrow2 = narrow4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.OverlayServiceKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OverlayServiceKt.OverlayDockBar$lambda$71(narrow2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AppEntry> OverlayDockBar$lambda$2(MutableState<List<AppEntry>> mutableState) {
        MutableState<List<AppEntry>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> OverlayDockBar$lambda$5(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<QuickFolder> OverlayDockBar$lambda$8(MutableState<List<QuickFolder>> mutableState) {
        MutableState<List<QuickFolder>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<WebShortcut> OverlayDockBar$lambda$11(MutableState<List<WebShortcut>> mutableState) {
        MutableState<List<WebShortcut>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> OverlayDockBar$lambda$14(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean OverlayDockBar$lambda$17(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OverlayDockBar$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<String> OverlayDockBar$lambda$20(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<SplitSet> OverlayDockBar$lambda$23(MutableState<List<SplitSet>> mutableState) {
        MutableState<List<SplitSet>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$43$lambda$40$lambda$39$lambda$36$lambda$35(Context $context, AppEntry $app, MutableState $recentPkgs$delegate) {
        NowHomeKt.onBarAppTap($context, $app, true, OverlayDockBar$lambda$14($recentPkgs$delegate));
        OverlayBus.INSTANCE.setDockFolderId(null);
        OverlayBus.INSTANCE.setManualSummon(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$43$lambda$40$lambda$39$lambda$38$lambda$37(AppEntry $app) {
        OverlayBus.INSTANCE.setDockMenuPkg($app.getPkg());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$43$lambda$42$lambda$41() {
        OverlayBus.INSTANCE.setDockFolderId(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$55$lambda$52$lambda$51$lambda$48$lambda$47(Context $context, AppEntry $app, MutableState $recentPkgs$delegate) {
        NowHomeKt.onBarAppTap($context, $app, true, OverlayDockBar$lambda$14($recentPkgs$delegate));
        OverlayBus.INSTANCE.setDockSetIndex(null);
        OverlayBus.INSTANCE.setManualSummon(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$55$lambda$52$lambda$51$lambda$50$lambda$49(AppEntry $app) {
        OverlayBus.INSTANCE.setDockMenuPkg($app.getPkg());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$55$lambda$54$lambda$53() {
        OverlayBus.INSTANCE.setDockSetIndex(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$62$lambda$57$lambda$56(Context $context, String $menuPkg) {
        LaunchHelper.launch$default(LaunchHelper.INSTANCE, $context, $menuPkg, null, 4, null);
        OverlayBus.INSTANCE.setDockMenuPkg(null);
        OverlayBus.INSTANCE.setManualSummon(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$62$lambda$59$lambda$58(String $menuPkg, Prefs $prefs, MutableState $dockPinned$delegate) {
        List listPlus;
        if (OverlayDockBar$lambda$5($dockPinned$delegate).contains($menuPkg)) {
            listPlus = CollectionsKt.minus(OverlayDockBar$lambda$5($dockPinned$delegate), $menuPkg);
        } else {
            listPlus = CollectionsKt.plus((Collection<? extends String>) OverlayDockBar$lambda$5($dockPinned$delegate), $menuPkg);
        }
        $dockPinned$delegate.setValue(listPlus);
        $prefs.saveStringList("dock_pinned", OverlayDockBar$lambda$5($dockPinned$delegate));
        OverlayBus.INSTANCE.setDockMenuPkg(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$62$lambda$61$lambda$60(Context $context, String $menuPkg) {
        WindowState.INSTANCE.forgetRecord($context, $menuPkg);
        OverlayBus.INSTANCE.setDockMenuPkg(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDockBar$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65(Context $context) {
        try {
            $context.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS").addFlags(268435456));
        } catch (Throwable th) {
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 39081. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void OverlayDrawerHost(boolean r119, androidx.compose.runtime.Composer r120, int r121, int r122) {
        /*
            Method dump skipped, instruction units count: 3908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qnaiv.folddesktop.OverlayServiceKt.OverlayDrawerHost(boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final List<AppEntry> OverlayDrawerHost$lambda$74(MutableState<List<AppEntry>> mutableState) {
        MutableState<List<AppEntry>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final AppEntry OverlayDrawerHost$lambda$77(MutableState<AppEntry> mutableState) {
        MutableState<AppEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<WebShortcut> OverlayDrawerHost$lambda$80(MutableState<List<WebShortcut>> mutableState) {
        MutableState<List<WebShortcut>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final List<QuickFolder> OverlayDrawerHost$lambda$83(MutableState<List<QuickFolder>> mutableState) {
        MutableState<List<QuickFolder>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final WebShortcut OverlayDrawerHost$lambda$86(MutableState<WebShortcut> mutableState) {
        MutableState<WebShortcut> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$90$lambda$89(Context $context) {
        OverlayBus.INSTANCE.setDrawerRequested(false);
        try {
            $context.startActivity(new Intent($context, (Class<?>) MainActivity.class).putExtra("open_settings", true).addFlags(268435456));
        } catch (Throwable th) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$92$lambda$91() {
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$94$lambda$93(Context $context, AppEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LaunchHelper.launch$default(LaunchHelper.INSTANCE, $context, it.getPkg(), null, 4, null);
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$96$lambda$95(MutableState $menuApp$delegate, AppEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $menuApp$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$98$lambda$97(Context $context, WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ShortcutsKt.launchShortcut($context, it);
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$100$lambda$99(MutableState $menuSc$delegate, WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $menuSc$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$111$lambda$102$lambda$101(MutableState $menuSc$delegate) {
        $menuSc$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$111$lambda$110$lambda$109$lambda$104$lambda$103(Context $context, WebShortcut $sc, MutableState $menuSc$delegate) {
        ShortcutsKt.launchShortcut($context, $sc);
        $menuSc$delegate.setValue(null);
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$111$lambda$110$lambda$109$lambda$106$lambda$105(List $pinnedNow, WebShortcut $sc, Prefs $prefs, MutableState $menuSc$delegate) {
        List<String> listPlus;
        if ($pinnedNow.contains($sc.getKey())) {
            listPlus = CollectionsKt.minus($pinnedNow, $sc.getKey());
        } else {
            listPlus = CollectionsKt.plus((Collection<? extends String>) $pinnedNow, $sc.getKey());
        }
        $prefs.saveStringList("pinned", listPlus);
        $menuSc$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$111$lambda$110$lambda$109$lambda$108$lambda$107(MutableState $menuSc$delegate) {
        $menuSc$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$124$lambda$113$lambda$112(MutableState $menuApp$delegate) {
        $menuApp$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$124$lambda$123$lambda$122$lambda$115$lambda$114(Context $context, AppEntry $app, MutableState $menuApp$delegate) {
        LaunchHelper.launch$default(LaunchHelper.INSTANCE, $context, $app.getPkg(), null, 4, null);
        $menuApp$delegate.setValue(null);
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$124$lambda$123$lambda$122$lambda$117$lambda$116(Prefs $prefs, AppEntry $app, MutableState $menuApp$delegate) {
        List<String> listLoadStringList = $prefs.loadStringList("pinned");
        if (listLoadStringList.contains($app.getPkg())) {
            listLoadStringList.remove($app.getPkg());
        } else {
            listLoadStringList.add($app.getPkg());
        }
        $prefs.saveStringList("pinned", listLoadStringList);
        $menuApp$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$124$lambda$123$lambda$122$lambda$119$lambda$118(Prefs $prefs, AppEntry $app, MutableState $menuApp$delegate) {
        List<String> listLoadStringList = $prefs.loadStringList("dock_pinned");
        if (listLoadStringList.contains($app.getPkg())) {
            listLoadStringList.remove($app.getPkg());
        } else {
            listLoadStringList.add($app.getPkg());
        }
        $prefs.saveStringList("dock_pinned", listLoadStringList);
        $menuApp$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayDrawerHost$lambda$125$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120(MutableState $menuApp$delegate) {
        $menuApp$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
