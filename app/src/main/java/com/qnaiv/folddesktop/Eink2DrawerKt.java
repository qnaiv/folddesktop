package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Eink2Drawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001aµ\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a£\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0003¢\u0006\u0002\u0010\u0015\u001a+\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\u001b\u001aA\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010!\u001a\u001f\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'\u001a\u0017\u0010(\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010)¨\u0006*²\u0006\n\u0010+\u001a\u00020,X\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"Eink2Drawer", "", HomeBlocks.APPS, "", "Lcom/qnaiv/folddesktop/AppEntry;", "expanded", "", "onOpenSettings", "Lkotlin/Function0;", "onClose", "onLaunch", "Lkotlin/Function1;", "onLongClick", "shortcuts", "Lcom/qnaiv/folddesktop/WebShortcut;", "onShortcutLaunch", "onShortcutMenu", "folders", "Lcom/qnaiv/folddesktop/QuickFolder;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "Eink2DrawerContent", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "E2DiskTitleBar", "title", "", "inFolder", "onSqClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "E2DiskCell", "iconId", "label", "dimmed", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "E2DiskScrollbar", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "E2TrashGlyph", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "clockMs", "", "openFolder", "pressed"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Eink2DrawerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskCell$lambda$39(String str, String str2, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        E2DiskCell(str, str2, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskScrollbar$lambda$40(LazyGridState lazyGridState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2DiskScrollbar(lazyGridState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskScrollbar$lambda$41(LazyGridState lazyGridState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2DiskScrollbar(lazyGridState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskScrollbar$lambda$45(LazyGridState lazyGridState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2DiskScrollbar(lazyGridState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskTitleBar$lambda$34(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        E2DiskTitleBar(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2TrashGlyph$lambda$49(Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2TrashGlyph(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2Drawer$lambda$6(List list, boolean z, Function0 function0, Function0 function1, Function1 function2, Function1 function3, List list2, Function1 function4, Function1 function5, List list3, int i, int i2, Composer composer, int i3) {
        Eink2Drawer(list, z, function0, function1, function2, function3, list2, function4, function5, list3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2DrawerContent$lambda$32(List list, Function0 function0, Function0 function1, Function1 function2, Function1 function3, List list2, Function1 function4, Function1 function5, List list3, int i, Composer composer, int i2) {
        Eink2DrawerContent(list, function0, function1, function2, function3, list2, function4, function5, list3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2Drawer$lambda$3$lambda$2(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2Drawer$lambda$5$lambda$4(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void Eink2Drawer(final List<AppEntry> apps, final boolean expanded, Function0<Unit> function0, final Function0<Unit> onClose, final Function1<? super AppEntry, Unit> onLaunch, final Function1<? super AppEntry, Unit> onLongClick, List<WebShortcut> list, Function1<? super WebShortcut, Unit> function1, Function1<? super WebShortcut, Unit> function2, List<QuickFolder> list2, Composer $composer, final int $changed, final int i) {
        Function1<? super WebShortcut, Unit> function3;
        Function0<Unit> function4;
        List<WebShortcut> listEmptyList;
        Function1<? super WebShortcut, Unit> function5;
        Function1<? super WebShortcut, Unit> function6;
        List<QuickFolder> listEmptyList2;
        Composer $composer2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onLaunch, "onLaunch");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        Composer $composer3 = $composer.startRestartGroup(-1353558209);
        ComposerKt.sourceInformation($composer3, "C(Eink2Drawer)P(!2,6,3,4,5,9,7,8)76@3280L2,81@3474L2,82@3522L2,85@3590L19,86@3669L377,86@3614L432:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(apps) ? 4 : 2;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onClose) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(onLaunch) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changedInstance(onLongClick) ? 131072 : 65536;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 1048576 : 524288;
        }
        int i4 = i & 128;
        if (i4 != 0) {
            $dirty |= 12582912;
            function3 = function1;
        } else if ((12582912 & $changed) == 0) {
            function3 = function1;
            $dirty |= $composer3.changedInstance(function3) ? 8388608 : 4194304;
        } else {
            function3 = function1;
        }
        int i5 = i & 256;
        if (i5 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i6 = i & 512;
        if (i6 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 536870912 : 268435456;
        }
        if (($dirty & 306783363) == 306783362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function0;
            listEmptyList = list;
            function6 = function2;
            listEmptyList2 = list2;
            function5 = function3;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(970755815);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv;
                }
                $composer3.endReplaceGroup();
                function4 = (Function0) value$iv3;
            } else {
                function4 = function0;
            }
            listEmptyList = i3 != 0 ? CollectionsKt.emptyList() : list;
            if (i4 != 0) {
                $composer3.startReplaceGroup(970762023);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2DrawerKt.Eink2Drawer$lambda$3$lambda$2((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer3.endReplaceGroup();
                function5 = (Function1) value$iv2;
            } else {
                function5 = function1;
            }
            if (i5 != 0) {
                $composer3.startReplaceGroup(970763559);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
                Object it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2DrawerKt.Eink2Drawer$lambda$5$lambda$4((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv3;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) value$iv;
            } else {
                function6 = function2;
            }
            listEmptyList2 = i6 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1353558209, $dirty, -1, "com.qnaiv.folddesktop.Eink2Drawer (Eink2Drawer.kt:84)");
            }
            FontFamily font = Eink2Kt.rememberEink2Font($composer3, 0);
            ProvidedValue<FontFamily> providedValueProvides = Eink2Kt.getLocalEink2Font().provides(font);
            final Function0<Unit> function7 = function4;
            final List<WebShortcut> list3 = listEmptyList;
            final Function1<? super WebShortcut, Unit> function8 = function5;
            final Function1<? super WebShortcut, Unit> function9 = function6;
            $composer2 = $composer3;
            final List<QuickFolder> list4 = listEmptyList2;
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1178119167, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt.Eink2Drawer.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C87@3679L361:Eink2Drawer.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1178119167, $changed2, -1, "com.qnaiv.folddesktop.Eink2Drawer.<anonymous> (Eink2Drawer.kt:87)");
                        }
                        Eink2DrawerKt.Eink2DrawerContent(apps, function7, onClose, onLaunch, onLongClick, list3, function8, function9, list4, $composer4, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function10 = function4;
            final List<WebShortcut> list5 = listEmptyList;
            final Function1<? super WebShortcut, Unit> function11 = function5;
            final Function1<? super WebShortcut, Unit> function12 = function6;
            final List<QuickFolder> list6 = listEmptyList2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.Eink2Drawer$lambda$6(apps, expanded, function10, onClose, onLaunch, onLongClick, list5, function11, function12, list6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:219:0x077f  */
    public static final void Eink2DrawerContent(final List<AppEntry> list, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super AppEntry, Unit> function2, final Function1<? super AppEntry, Unit> function3, final List<WebShortcut> list2, final Function1<? super WebShortcut, Unit> function4, final Function1<? super WebShortcut, Unit> function5, final List<QuickFolder> list3, Composer $composer, final int $changed) {
        Eink2DrawerKt$Eink2DrawerContent$1$1 value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        int $i$f$mapTo;
        Object element$iv;
        Collection destination$iv$iv;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Iterable pkgs;
        Object it$iv;
        Object element$iv2;
        Eink2DrawerKt$Eink2DrawerContent$2$1 value$iv9;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(715873932);
        ComposerKt.sourceInformation($composer3, "C(Eink2DrawerContent)P(!1,5,2,3,4,8,6,7)114@4477L7,115@4505L57,118@4582L67,121@4675L115,121@4654L136,127@4811L108,131@4939L69,134@5030L113,139@5168L173,148@5440L301,160@5764L59,163@5849L148,168@6018L23,169@6073L41,169@6046L68,173@6120L9324:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function5) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(list3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int $dirty2 = $dirty;
        if ((38347923 & $dirty2) == 38347922 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(715873932, $dirty2, -1, "com.qnaiv.folddesktop.Eink2DrawerContent (Eink2Drawer.kt:113)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-951583507);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = FocusStore.INSTANCE.catOverrides(context);
                $composer3.updateRememberedValue(value$iv10);
            }
            Map overrides = (Map) value$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951581033);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object value$iv11 = $composer3.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), null, 2, null);
                $composer3.updateRememberedValue(value$iv11);
            }
            MutableState clockMs$delegate = (MutableState) value$iv11;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-951578009);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Eink2DrawerKt$Eink2DrawerContent$1$1(clockMs$delegate, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
            long jEink2DrawerContent$lambda$9 = Eink2DrawerContent$lambda$9(clockMs$delegate);
            $composer3.startReplaceGroup(-951573664);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(jEink2DrawerContent$lambda$9);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date(Eink2DrawerContent$lambda$9(clockMs$delegate)));
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            String clockText = (String) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951569607);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = Collator.getInstance(Locale.JAPAN);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv4;
            }
            final Collator collator = (Collator) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951566651);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(list);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                final Function2 function6 = new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(Eink2DrawerKt.Eink2DrawerContent$lambda$16$lambda$14(collator, (AppEntry) obj, (AppEntry) obj2));
                    }
                };
                value$iv4 = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda10
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return Eink2DrawerKt.Eink2DrawerContent$lambda$16$lambda$15(function6, obj, obj2);
                    }
                });
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv5;
            }
            List sortedApps = (List) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951562175);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(list3) | $composer3.changed(list);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                List<QuickFolder> $this$map$iv = list3;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                int $i$f$mapTo2 = 0;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    Iterable $this$map$iv2 = $this$map$iv;
                    QuickFolder f = (QuickFolder) item$iv$iv;
                    Iterable $this$mapNotNull$iv = f.getPkgs();
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                        String p = (String) element$iv$iv$iv;
                        List<AppEntry> $this$firstOrNull$iv = list;
                        Iterator it = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                $i$f$mapTo = $i$f$mapTo2;
                                element$iv = null;
                                break;
                            }
                            element$iv = it.next();
                            AppEntry it2 = (AppEntry) element$iv;
                            $i$f$mapTo = $i$f$mapTo2;
                            if (Intrinsics.areEqual(it2.getPkg(), p)) {
                                break;
                            } else {
                                $i$f$mapTo2 = $i$f$mapTo;
                            }
                        }
                        AppEntry appEntry = (AppEntry) element$iv;
                        if (appEntry != null) {
                            destination$iv$iv = destination$iv$iv3;
                            destination$iv$iv.add(appEntry);
                        } else {
                            destination$iv$iv = destination$iv$iv3;
                        }
                        destination$iv$iv3 = destination$iv$iv;
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                        $i$f$mapTo2 = $i$f$mapTo;
                    }
                    destination$iv$iv2.add(TuplesKt.to(f, (List) destination$iv$iv3));
                    $this$map$iv = $this$map$iv2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                    $i$f$mapTo2 = $i$f$mapTo2;
                }
                value$iv5 = (List) destination$iv$iv2;
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv6;
            }
            List folderEntries = (List) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951553343);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(list);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                if (FocusStore.INSTANCE.nightActive(context, System.currentTimeMillis())) {
                    List<AppEntry> $this$map$iv3 = list;
                    int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
                    Collection destination$iv$iv4 = new ArrayList($i$f$map);
                    for (Object item$iv$iv2 : $this$map$iv3) {
                        AppEntry it3 = (AppEntry) item$iv$iv2;
                        destination$iv$iv4.add(it3.getPkg());
                        $this$map$iv3 = $this$map$iv3;
                    }
                    Iterable $this$filter$iv = (List) destination$iv$iv4;
                    int $i$f$filter = 0;
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        int $i$f$filter2 = $i$f$filter;
                        String it4 = (String) element$iv$iv;
                        if (!FocusKt.nightAllowsApp(context, it4)) {
                            destination$iv$iv5.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                    }
                    value$iv6 = CollectionsKt.toSet((List) destination$iv$iv5);
                } else {
                    value$iv6 = SetsKt.emptySet();
                }
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv7;
            }
            Set nightBlocked = (Set) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-951543217);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv8;
            }
            MutableState openFolder$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            QuickFolder quickFolderEink2DrawerContent$lambda$25 = Eink2DrawerContent$lambda$25(openFolder$delegate);
            $composer3.startReplaceGroup(-951540408);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(quickFolderEink2DrawerContent$lambda$25) | $composer3.changed(list);
            int $i$f$cache = 0;
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                QuickFolder quickFolderEink2DrawerContent$lambda$26 = Eink2DrawerContent$lambda$25(openFolder$delegate);
                if (quickFolderEink2DrawerContent$lambda$26 == null || (pkgs = quickFolderEink2DrawerContent$lambda$26.getPkgs()) == null) {
                    value$iv8 = CollectionsKt.emptyList();
                } else {
                    Iterable $this$mapNotNull$iv2 = pkgs;
                    Collection destination$iv$iv6 = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                        int $i$f$cache2 = $i$f$cache;
                        String p2 = (String) element$iv$iv$iv2;
                        List<AppEntry> $this$firstOrNull$iv2 = list;
                        Iterator it5 = $this$firstOrNull$iv2.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                it$iv = it$iv9;
                                element$iv2 = null;
                                break;
                            }
                            element$iv2 = it5.next();
                            AppEntry it6 = (AppEntry) element$iv2;
                            it$iv = it$iv9;
                            if (Intrinsics.areEqual(it6.getPkg(), p2)) {
                                break;
                            } else {
                                it$iv9 = it$iv;
                            }
                        }
                        AppEntry appEntry2 = (AppEntry) element$iv2;
                        if (appEntry2 != null) {
                            destination$iv$iv6.add(appEntry2);
                        }
                        $i$f$cache = $i$f$cache2;
                        it$iv9 = it$iv;
                    }
                    value$iv8 = (List) destination$iv$iv6;
                }
                $composer3.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv9;
            }
            List openFolderApps = (List) value$iv8;
            $composer3.endReplaceGroup();
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer3, 0, 3);
            QuickFolder quickFolderEink2DrawerContent$lambda$27 = Eink2DrawerContent$lambda$25(openFolder$delegate);
            $composer3.startReplaceGroup(-951533347);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(gridState);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new Eink2DrawerKt$Eink2DrawerContent$2$1(gridState, null);
                $composer3.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(quickFolderEink2DrawerContent$lambda$27, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 0);
            Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 186506, "C177@6250L9188,177@6216L9222:Eink2Drawer.kt#xib241");
                $composer2 = $composer3;
                Eink2Kt.E2Desktop(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(79011395, true, new Eink2DrawerKt$Eink2DrawerContent$3$1(clockText, context, function0, function1, openFolder$delegate, openFolderApps, list, list3, list2, gridState, folderEntries, sortedApps, overrides, nightBlocked, function2, function3, function4, function5), $composer3, 54), $composer3, 54, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 186506, "C177@6250L9188,177@6216L9222:Eink2Drawer.kt#xib241");
            $composer2 = $composer3;
            Eink2Kt.E2Desktop(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(79011395, true, new Eink2DrawerKt$Eink2DrawerContent$3$1(clockText, context, function0, function1, openFolder$delegate, openFolderApps, list, list3, list2, gridState, folderEntries, sortedApps, overrides, nightBlocked, function2, function3, function4, function5), $composer3, 54), $composer3, 54, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.Eink2DrawerContent$lambda$32(list, function0, function1, function2, function3, list2, function4, function5, list3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eink2DrawerContent$lambda$10(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    private static final long Eink2DrawerContent$lambda$9(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Eink2DrawerContent$lambda$16$lambda$15(Function2 $tmp0, Object p0, Object p1) {
        return ((Number) $tmp0.invoke(p0, p1)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Eink2DrawerContent$lambda$16$lambda$14(Collator $collator, AppEntry a, AppEntry b) {
        return $collator.compare(a.getLabel(), b.getLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuickFolder Eink2DrawerContent$lambda$25(MutableState<QuickFolder> mutableState) {
        MutableState<QuickFolder> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2DiskTitleBar(final String title, final boolean inFolder, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Modifier modifierM248borderxT4_qwU$default;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1845221623);
        ComposerKt.sourceInformation($composer3, "C(E2DiskTitleBar)P(2)383@15705L823:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(inFolder) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1845221623, $dirty2, -1, "com.qnaiv.folddesktop.E2DiskTitleBar (Eink2Drawer.kt:382)");
            }
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(9), Dp.m6299constructorimpl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
                $composer3.createNode(constructor);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$E2DiskTitleBar_u24lambda_u2433 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1802864119, "C388@15871L411,401@16291L28,402@16328L30,403@16367L28,404@16404L42,405@16455L28,406@16492L30:Eink2Drawer.kt#xib241");
            Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
            if (inFolder) {
                modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
            } else {
                modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            }
            BoxKt.Box(ClickableKt.m272combinedClickablecJG_KMw(modifierM726size3ABfNKs.then(modifierM248borderxT4_qwU$default), (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : null, (47 & 32) != 0 ? null : null, function0), $composer3, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer3, 6);
            Eink2Kt.E2Stripes(RowScope.weight$default($this$E2DiskTitleBar_u24lambda_u2433, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer3, 6);
            $composer2 = $composer3;
            Eink2Kt.m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer3, ($dirty2 & 14) | 1572912, 188);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer3, 6);
            Eink2Kt.E2Stripes(RowScope.weight$default($this$E2DiskTitleBar_u24lambda_u2433, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.E2DiskTitleBar$lambda$34(title, inFolder, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2DiskCell(final String iconId, final String label, final boolean dimmed, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function2;
        long jM6943getInk0d7_KjU;
        Composer $composer2 = $composer.startRestartGroup(-212810477);
        ComposerKt.sourceInformation($composer2, "C(E2DiskCell)P(1,2)423@16920L39,424@16991L25,425@17021L1246:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(iconId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(dimmed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-212810477, $dirty, -1, "com.qnaiv.folddesktop.E2DiskCell (Eink2Drawer.kt:422)");
            }
            $composer2.startReplaceGroup(834656720);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableInteractionSource interaction = (MutableInteractionSource) value$iv;
            $composer2.endReplaceGroup();
            State<Boolean> stateCollectIsPressedAsState = PressInteractionKt.collectIsPressedAsState(interaction, $composer2, 6);
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m270combinedClickableXVZzFYc(Modifier.INSTANCE, interaction, null, (188 & 4) != 0, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? null : null, (188 & 32) != 0 ? null : null, (188 & 64) != 0 ? null : function1, (188 & 128) != 0 ? null : null, function0), 0.0f, Dp.m6299constructorimpl(2), 1, null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                $composer2.createNode(constructor);
            } else {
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
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -142876017, "C434@17321L421,448@17751L29,449@17789L472:Eink2Drawer.kt#xib241");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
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
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -898667816, "C443@17642L90:Eink2Drawer.kt#xib241");
            $composer2.startReplaceGroup(-583178716);
            ComposerKt.sourceInformation($composer2, "438@17523L92");
            if (E2DiskCell$lambda$36(stateCollectIsPressedAsState) && !dimmed) {
                Eink2Kt.E2Pattern(2, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(56)), $composer2, 54, 0);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv3 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(48));
            Eink2Kt.E2CategoryIcon(iconId, modifier$iv3, null, false, $composer2, ($dirty & 14) | 48, 12);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(3)), $composer2, 6);
            long sp = TextUnitKt.getSp(12.5d);
            if (dimmed) {
                long jM6943getInk0d7_KjU2 = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
                jM6943getInk0d7_KjU = Color.m3838copywmQWz5c(jM6943getInk0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM6943getInk0d7_KjU2) : 0.45f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM6943getInk0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM6943getInk0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM6943getInk0d7_KjU2) : 0.0f);
            } else {
                jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
            }
            Eink2Kt.m6923E2TextZKdV_dI(label, sp, PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE.then((!E2DiskCell$lambda$36(stateCollectIsPressedAsState) || dimmed) ? Modifier.INSTANCE : BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null)), Dp.m6299constructorimpl(4), 0.0f, 2, null), jM6943getInk0d7_KjU, 0, 0, 0L, TextAlign.m6181boximpl(TextAlign.INSTANCE.m6188getCentere0LSkKk()), $composer2, (($dirty >> 3) & 14) | 48, 112);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.E2DiskCell$lambda$39(iconId, label, dimmed, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean E2DiskCell$lambda$36(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2DiskScrollbar(final LazyGridState gridState, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-44408257);
        ComposerKt.sourceInformation($composer2, "C(E2DiskScrollbar)490@18998L528:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(gridState) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-44408257, $dirty, -1, "com.qnaiv.folddesktop.E2DiskScrollbar (Eink2Drawer.kt:473)");
            }
            LazyGridLayoutInfo info = gridState.getLayoutInfo();
            int total = info.getTotalItemsCount();
            $composer2.startReplaceGroup(-2047356485);
            ComposerKt.sourceInformation($composer2, "477@18636L13");
            if (total <= 0) {
                BoxKt.Box(modifier3, $composer2, ($dirty >> 3) & 14);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2DrawerKt.E2DiskScrollbar$lambda$40(gridState, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            int visible = info.getVisibleItemsInfo().size();
            $composer2.startReplaceGroup(-2047352959);
            ComposerKt.sourceInformation($composer2, "482@18752L13");
            if (visible >= total) {
                BoxKt.Box(modifier3, $composer2, ($dirty >> 3) & 14);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2DrawerKt.E2DiskScrollbar$lambda$41(gridState, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            int first = gridState.getFirstVisibleItemIndex();
            final float thumbFrac = RangesKt.coerceIn(visible / total, 0.08f, 1.0f);
            final float offsetFrac = first / RangesKt.coerceAtLeast(total - visible, 1);
            int $changed$iv = ($dirty >> 3) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier3);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = modifier3;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -49484909, "C491@19022L36,492@19098L316,492@19067L347,502@19423L97:Eink2Drawer.kt#xib241");
            Eink2Kt.E2Pattern(2, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer2, 54, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-555783366);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2Drawer.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(thumbFrac) | $composer2.changed(offsetFrac);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2DrawerKt.E2DiskScrollbar$lambda$44$lambda$43$lambda$42(thumbFrac, offsetFrac, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) value$iv, $composer2, 6);
            BoxKt.Box(BorderKt.m248borderxT4_qwU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null), $composer2, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.E2DiskScrollbar$lambda$45(gridState, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DiskScrollbar$lambda$44$lambda$43$lambda$42(float $thumbFrac, float $offsetFrac, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float h = Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) * $thumbFrac;
        float y = (Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) - h) * RangesKt.coerceIn($offsetFrac, 0.0f, 1.0f);
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), OffsetKt.Offset(Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(1)), y), androidx.compose.ui.geometry.SizeKt.Size(Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) - Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(2)), h), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2TrashGlyph(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-581403819);
        ComposerKt.sourceInformation($composer2, "C(E2TrashGlyph)514@19745L1471:Eink2Drawer.kt#xib241");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-581403819, $dirty, -1, "com.qnaiv.folddesktop.E2TrashGlyph (Eink2Drawer.kt:513)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            int $changed$iv = ($dirty & 14) | 384;
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier3);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier4 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1257952270, "C518@19899L1282,518@19846L1335,555@21190L20:Eink2Drawer.kt#xib241");
            Modifier modifierM728sizeVpY3zN4 = SizeKt.m728sizeVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(34), Dp.m6299constructorimpl(38));
            $composer2.startReplaceGroup(-1564598145);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2Drawer.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2DrawerKt.E2TrashGlyph$lambda$48$lambda$47$lambda$46((DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM728sizeVpY3zN4, (Function1) value$iv, $composer2, 54);
            Eink2Kt.m6923E2TextZKdV_dI("ゴミ箱", TextUnitKt.getSp(11), null, 0L, 0, 0, 0L, null, $composer2, 54, 252);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2DrawerKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2DrawerKt.E2TrashGlyph$lambda$49(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2TrashGlyph$lambda$48$lambda$47$lambda$46(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long ink = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
        float w = Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc());
        float h = Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc());
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, OffsetKt.Offset(0.08f * w, 0.14f * h), androidx.compose.ui.geometry.SizeKt.Size(0.84f * w, h * 0.07f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, OffsetKt.Offset(0.36f * w, 0.02f * h), androidx.compose.ui.geometry.SizeKt.Size(0.28f * w, h * 0.07f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        int i = 0;
        for (int steps = 6; i < steps; steps = steps) {
            float t0 = i / steps;
            float t1 = (i + 1) / steps;
            float inset = (1.0f - t0) * w * 0.1f;
            DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, OffsetKt.Offset(inset, (0.24f * h) + (h * 0.72f * t0)), androidx.compose.ui.geometry.SizeKt.Size(w - (2 * inset), (((h * 0.72f) * t1) - ((0.72f * h) * t0)) + 1.0f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            i++;
        }
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), OffsetKt.Offset(0.42f * w, 0.45f * h), androidx.compose.ui.geometry.SizeKt.Size(0.16f * w, 0.22f * h), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        return Unit.INSTANCE;
    }
}
