package com.qnaiv.folddesktop;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FootprintMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aO\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0002\u0010\u0012\u001a\u001e\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u0017H\u0002\u001a/\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0007¢\u0006\u0002\u0010\u001f\u001a-\u0010 \u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010!\u001aE\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060(H\u0003¢\u0006\u0002\u0010)\u001aC\u0010*\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010+\u001a\u00020&2\b\b\u0002\u0010,\u001a\u00020&2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010.\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006/²\u0006\n\u00100\u001a\u000201X\u008a\u008e\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000205X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u008e\u0002"}, d2 = {"FP_ROUTE", "", "FP_HEAT", "FP_SINGLE", "FP_CENTER", "FootprintBitmapLayer", "", "points", "", "Lcom/qnaiv/folddesktop/LocEntry;", "mode", "chip", "", "modifier", "Landroidx/compose/ui/Modifier;", "corner", "", "labelPoints", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/Modifier;FLjava/util/List;Landroidx/compose/runtime/Composer;II)V", "footprintHomeModel", "Lcom/qnaiv/folddesktop/FpHomeModel;", "entries", "todayStart", "", "stayLabelPoints", "windowEndMs", "FootprintMapView", "d", "Lcom/qnaiv/folddesktop/HomeData;", "onClick", "Lkotlin/Function0;", "(Lcom/qnaiv/folddesktop/HomeData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FootprintDayBand", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ZonePagerDots", "count", "current", "onPill", "", "onSelect", "Lkotlin/Function1;", "(IILandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FocusZonePager", "wide", "pomoPlanList", "onOpenTimeline", "(Lcom/qnaiv/folddesktop/HomeData;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "sizePx", "Landroidx/compose/ui/unit/IntSize;", "bitmap", "Landroid/graphics/Bitmap;", "zoneHeight", "Landroidx/compose/ui/unit/Dp;", "ownRect", "Landroidx/compose/ui/unit/IntRect;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FootprintMapKt {
    private static final int FP_CENTER = 3;
    private static final int FP_HEAT = 1;
    private static final int FP_ROUTE = 0;
    private static final int FP_SINGLE = 2;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FocusZonePager$lambda$32(HomeData homeData, boolean z, boolean z2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws Throwable {
        FocusZonePager(homeData, z, z2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FocusZonePager$lambda$33(HomeData homeData, boolean z, boolean z2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws Throwable {
        FocusZonePager(homeData, z, z2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FocusZonePager$lambda$34(HomeData homeData, boolean z, boolean z2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws Throwable {
        FocusZonePager(homeData, z, z2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FocusZonePager$lambda$52(HomeData homeData, boolean z, boolean z2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws Throwable {
        FocusZonePager(homeData, z, z2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintBitmapLayer$lambda$11(List list, int i, String str, Modifier modifier, float f, List list2, int i2, int i3, Composer composer, int i4) {
        FootprintBitmapLayer(list, i, str, modifier, f, list2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintDayBand$lambda$26(List list, String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FootprintDayBand(list, str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintDayBand$lambda$28(List list, String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FootprintDayBand(list, str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintMapView$lambda$25(HomeData homeData, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        FootprintMapView(homeData, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZonePagerDots$lambda$29(int i, int i2, Modifier modifier, boolean z, Function1 function1, int i3, int i4, Composer composer, int i5) {
        ZonePagerDots(i, i2, modifier, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    private static final void FootprintBitmapLayer(final List<LocEntry> list, final int mode, final String chip, Modifier modifier, float corner, List<LocEntry> list2, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        List<LocEntry> list3;
        float corner2;
        List<LocEntry> listEmptyList;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Function0<ComposeUiNode> function0;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(1648844742);
        ComposerKt.sourceInformation($composer2, "C(FootprintBitmapLayer)P(5,3!1,4)729@26799L7,730@26838L7,731@26864L41,732@26924L42,735@27063L507,750@27595L562,750@27575L582,771@28303L15,767@28162L460:FootprintMap.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(mode) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(chip) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            f = corner;
        } else if (($changed & 24576) == 0) {
            f = corner;
            $dirty |= $composer2.changed(f) ? 16384 : 8192;
        } else {
            f = corner;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            list3 = list2;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            list3 = list2;
            $dirty |= $composer2.changedInstance(list3) ? 131072 : 65536;
        } else {
            list3 = list2;
        }
        if (($dirty & 74899) != 74898 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i3 == 0) {
                corner2 = f;
            } else {
                corner2 = 8.0f;
            }
            if (i4 == 0) {
                listEmptyList = list3;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1648844742, $dirty, -1, "com.qnaiv.folddesktop.FootprintBitmapLayer (FootprintMap.kt:728)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume2;
            $composer2.startReplaceGroup(1725825929);
            String str = "CC(remember):FootprintMap.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m6461boximpl(IntSize.INSTANCE.m6474getZeroYbymL2g()), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState sizePx$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1725827850);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState bitmap$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            int accentArgb = ColorKt.m3894toArgb8_81llA(Ledger.INSTANCE.m7099getAccent0d7_KjU());
            int inkArgb = ColorKt.m3894toArgb8_81llA(Ledger.INSTANCE.m7123getInk0d7_KjU());
            long jFootprintBitmapLayer$lambda$1 = FootprintBitmapLayer$lambda$1(sizePx$delegate);
            $composer2.startReplaceGroup(1725832763);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            MutableState bitmap$delegate2 = bitmap$delegate;
            boolean invalid$iv = $composer2.changed(list) | (($dirty & 112) == 32) | (($dirty & 896) == 256) | $composer2.changed(jFootprintBitmapLayer$lambda$1) | $composer2.changed(accentArgb) | $composer2.changed(inkArgb) | $composer2.changed(listEmptyList);
            Composer $this$cache$iv = $composer2;
            Object value$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.INSTANCE.getEmpty()) {
                if (IntSize.m6469getWidthimpl(FootprintBitmapLayer$lambda$1(sizePx$delegate)) < 16 || IntSize.m6468getHeightimpl(FootprintBitmapLayer$lambda$1(sizePx$delegate)) < 16) {
                    value$iv5 = null;
                } else {
                    bitmap$delegate2 = bitmap$delegate2;
                    $this$cache$iv = $this$cache$iv;
                    modifier2 = modifier2;
                    str = "CC(remember):FootprintMap.kt#9igjgp";
                    sizePx$delegate = sizePx$delegate;
                    context = context;
                    listEmptyList = listEmptyList;
                    value$iv5 = new FpRequest(mode, list, chip, IntSize.m6469getWidthimpl(FootprintBitmapLayer$lambda$1(sizePx$delegate)), IntSize.m6468getHeightimpl(FootprintBitmapLayer$lambda$1(sizePx$delegate)), density.getDensity(), density.getDensity() * density.getFontScale(), accentArgb, inkArgb, listEmptyList);
                }
                $this$cache$iv.updateRememberedValue(value$iv5);
            } else {
                bitmap$delegate2 = bitmap$delegate2;
                sizePx$delegate = sizePx$delegate;
                modifier2 = modifier2;
                str = "CC(remember):FootprintMap.kt#9igjgp";
                context = context;
                listEmptyList = listEmptyList;
            }
            FpRequest req = (FpRequest) value$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1725849842);
            ComposerKt.sourceInformation($composer2, str);
            boolean invalid$iv2 = $composer2.changedInstance(req) | $composer2.changedInstance(context);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new FootprintMapKt$FootprintBitmapLayer$1$1(req, bitmap$delegate2, context, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(req, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer2, 0);
            float $this$dp$iv = corner2;
            Modifier modifier4 = modifier2;
            Modifier modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(ClipKt.clip(modifier4, RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl($this$dp$iv))), ColorKt.Color(4293979880L), null, 2, null);
            $composer2.startReplaceGroup(1725871951);
            ComposerKt.sourceInformation($composer2, str);
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                final MutableState sizePx$delegate2 = sizePx$delegate;
                value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FootprintMapKt.FootprintBitmapLayer$lambda$9$lambda$8(sizePx$delegate2, (IntSize) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = OnRemeasuredModifierKt.onSizeChanged(modifierM236backgroundbw27NRU$default, (Function1) value$iv4);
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1667048277, "C:FootprintMap.kt#xib241");
            Bitmap bmp = FootprintBitmapLayer$lambda$4(bitmap$delegate2);
            $composer2.startReplaceGroup(-1162153633);
            ComposerKt.sourceInformation($composer2, "775@28391L215");
            if (bmp != null) {
                ImageKt.m292Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFillBounds(), 0.0f, null, 0, $composer2, 25008, 232);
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
            modifier3 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
            listEmptyList = list3;
            corner2 = f;
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f2 = corner2;
            final List<LocEntry> list4 = listEmptyList;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FootprintMapKt.FootprintBitmapLayer$lambda$11(list, mode, chip, modifier5, f2, list4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long FootprintBitmapLayer$lambda$1(MutableState<IntSize> mutableState) {
        MutableState<IntSize> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().getPackedValue();
    }

    private static final void FootprintBitmapLayer$lambda$2(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m6461boximpl(j));
    }

    private static final Bitmap FootprintBitmapLayer$lambda$4(MutableState<Bitmap> mutableState) {
        MutableState<Bitmap> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintBitmapLayer$lambda$9$lambda$8(MutableState $sizePx$delegate, IntSize it) {
        FootprintBitmapLayer$lambda$2($sizePx$delegate, it.getPackedValue());
        return Unit.INSTANCE;
    }

    private static final FpHomeModel footprintHomeModel(List<LocEntry> list, long todayStart) {
        if (list.isEmpty()) {
            return FpHomeModel.None.INSTANCE;
        }
        List<LocEntry> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            LocEntry it2 = (LocEntry) element$iv$iv;
            if (it2.getTs() >= todayStart) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List todayPts = (List) destination$iv$iv;
        if (todayPts.size() >= 2) {
            return new FpHomeModel.Show(todayPts, 0, "今日の足あと");
        }
        List<LocEntry> $this$filter$iv2 = list;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            LocEntry it3 = (LocEntry) element$iv$iv2;
            if (it3.getTs() >= todayStart - 518400000) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List weekPts = (List) destination$iv$iv2;
        if (!weekPts.isEmpty()) {
            return new FpHomeModel.Show(weekPts, 1, "今週の行動範囲");
        }
        return new FpHomeModel.Show(CollectionsKt.listOf(CollectionsKt.last((List) list)), 3, "足あと");
    }

    private static final List<LocEntry> stayLabelPoints(List<LocEntry> list, long windowEndMs) {
        List<Stay> listExtractStays = LocationLogKt.extractStays(list, windowEndMs);
        if (listExtractStays.size() <= 5) {
            List<Stay> $this$map$iv = listExtractStays;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Stay it = (Stay) item$iv$iv;
                destination$iv$iv.add(it.getRep());
            }
            return (List) destination$iv$iv;
        }
        List<Stay> $this$sortedByDescending$iv = listExtractStays;
        Set top = CollectionsKt.toSet(CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.qnaiv.folddesktop.FootprintMapKt$stayLabelPoints$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Stay it2 = (Stay) t2;
                Stay it3 = (Stay) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getSpanMs()), Long.valueOf(it3.getSpanMs()));
            }
        }), 5));
        List<Stay> $this$filter$iv = listExtractStays;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Stay it2 = (Stay) element$iv$iv;
            if (top.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Stay it3 = (Stay) item$iv$iv2;
            destination$iv$iv3.add(it3.getRep());
        }
        return (List) destination$iv$iv3;
    }

    public static final void FootprintMapView(final HomeData d, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Modifier.Companion modifier3;
        final Function0<Unit> function2;
        Object value$iv;
        Object value$iv2;
        Function0<Unit> function3;
        Function0<ComposeUiNode> function4;
        List listEmptyList;
        Object value$iv3;
        Object value$iv4;
        Intrinsics.checkNotNullParameter(d, "d");
        Composer $composer2 = $composer.startRestartGroup(700165848);
        ComposerKt.sourceInformation($composer2, "C(FootprintMapView)845@30598L2,848@30650L85,855@30874L13,851@30740L982:FootprintMap.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(d) ? 4 : 2;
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
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function3 = function1;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                $composer2.startReplaceGroup(1683979809);
                ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv;
                }
                function2 = (Function0) value$iv4;
                $composer2.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700165848, $dirty2, -1, "com.qnaiv.folddesktop.FootprintMapView (FootprintMap.kt:846)");
            }
            long today = NowHomeKt.dayStartMs$default(0, 1, null);
            List<LocEntry> locEntries = d.getLocEntries();
            $composer2.startReplaceGroup(1683981556);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(locEntries) | $composer2.changed(today);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = footprintHomeModel(d.getLocEntries(), today);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            FpHomeModel model = (FpHomeModel) value$iv;
            $composer2.endReplaceGroup();
            Modifier modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(14))), Ledger.INSTANCE.m7140getZoneSurface0d7_KjU(), null, 2, null);
            $composer2.startReplaceGroup(1683988652);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 896) == 256;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FootprintMapKt.FootprintMapView$lambda$22$lambda$21(function2);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m269clickableXHw0xAI$default(modifierM236backgroundbw27NRU$default, false, null, null, (Function0) value$iv2, 7, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            function3 = function2;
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
                function4 = constructor;
                $composer2.createNode(function4);
            } else {
                function4 = constructor;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i5 = ((0 >> 6) & 112) | 6;
            BoxScope $this$FootprintMapView_u24lambda_u2424 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1880985145, "C:FootprintMap.kt#xib241");
            if (model instanceof FpHomeModel.None) {
                $composer2.startReplaceGroup(1881014687);
                ComposerKt.sourceInformation($composer2, "858@30954L165");
                TextKt.m2373Text4IGK_g("まだ記録がありません", $this$FootprintMapView_u24lambda_u2424.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131056);
                $composer2.endReplaceGroup();
            } else {
                if (!(model instanceof FpHomeModel.Show)) {
                    $composer2.startReplaceGroup(2138886922);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer2.startReplaceGroup(2138894693);
                ComposerKt.sourceInformation($composer2, "863@31155L551");
                List<LocEntry> points = ((FpHomeModel.Show) model).getPoints();
                int mode = ((FpHomeModel.Show) model).getMode();
                String chip = ((FpHomeModel.Show) model).getChip();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(2138902181);
                ComposerKt.sourceInformation($composer2, "870@31447L210");
                if (((FpHomeModel.Show) model).getMode() == 0) {
                    List<LocEntry> points2 = ((FpHomeModel.Show) model).getPoints();
                    $composer2.startReplaceGroup(2138903696);
                    ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
                    boolean invalid$iv3 = $composer2.changed(points2);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = stayLabelPoints(((FpHomeModel.Show) model).getPoints(), System.currentTimeMillis());
                        $composer2.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv4;
                    }
                    $composer2.endReplaceGroup();
                    listEmptyList = (List) value$iv3;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                $composer2.endReplaceGroup();
                FootprintBitmapLayer(points, mode, chip, modifierFillMaxSize$default, 14.0f, listEmptyList, $composer2, 27648, 0);
                $composer2.endReplaceGroup();
            }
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
            final Modifier modifier4 = modifier3;
            final Function0<Unit> function5 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FootprintMapKt.FootprintMapView$lambda$25(d, modifier4, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FootprintMapView$lambda$22$lambda$21(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    public static final void FootprintDayBand(final List<LocEntry> entries, final String chip, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        List<LocEntry> listStayLabelPoints;
        Object value$iv;
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(chip, "chip");
        Composer $composer2 = $composer.startRestartGroup(-932429098);
        ComposerKt.sourceInformation($composer2, "C(FootprintDayBand)P(1)898@32374L355,909@32734L209:FootprintMap.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(entries) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(chip) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-932429098, $dirty2, -1, "com.qnaiv.folddesktop.FootprintDayBand (FootprintMap.kt:892)");
            }
            if (entries.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FootprintMapKt.FootprintDayBand$lambda$26(entries, chip, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int mode = entries.size() >= 2 ? 0 : 2;
            $composer2.startReplaceGroup(-410864814);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(entries);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                if (entries.size() < 2) {
                    listStayLabelPoints = entries;
                } else {
                    long dayStart = FocusUiKt.dayStartOf(((LocEntry) CollectionsKt.first((List) entries)).getTs());
                    long windowEnd = dayStart == NowHomeKt.dayStartMs$default(0, 1, null) ? System.currentTimeMillis() : dayStart + CalendarModelKt.MillisecondsIn24Hours;
                    listStayLabelPoints = stayLabelPoints(entries, windowEnd);
                }
                value$iv = listStayLabelPoints;
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            List labelPoints = (List) value$iv;
            $composer2.endReplaceGroup();
            FootprintBitmapLayer(entries, mode, chip, SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6299constructorimpl(ComposerKt.invocationKey)), 8.0f, labelPoints, $composer2, ($dirty2 & 14) | 24576 | (($dirty2 << 3) & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FootprintMapKt.FootprintDayBand$lambda$28(entries, chip, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ZonePagerDots(final int count, final int current, Modifier modifier, boolean onPill, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        Modifier modifier3;
        boolean onPill2;
        Composer $composer2 = $composer.startRestartGroup(-1935963623);
        ComposerKt.sourceInformation($composer2, "C(ZonePagerDots)933@33421L151:FootprintMap.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(count) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(current) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            z = onPill;
        } else if (($changed & 3072) == 0) {
            z = onPill;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = onPill;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            onPill2 = z;
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            boolean onPill3 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1935963623, $dirty, -1, "com.qnaiv.folddesktop.ZonePagerDots (FootprintMap.kt:932)");
            }
            RedesignKt.PagerDotsRow(count, current, function1, modifier4, onPill3, $composer2, ($dirty & 14) | ($dirty & 112) | (($dirty >> 6) & 896) | (($dirty << 3) & 7168) | (57344 & ($dirty << 3)), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            onPill2 = onPill3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = onPill2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FootprintMapKt.ZonePagerDots$lambda$29(count, current, modifier5, z2, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void FocusZonePager(final HomeData d, boolean wide, boolean pomoPlanList, Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) throws Throwable {
        boolean z;
        boolean z2;
        Function0<Unit> function1;
        Modifier modifier2;
        boolean wide2;
        boolean pomoPlanList2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        FootprintMapKt$FocusZonePager$6$1 value$iv5;
        Function0<ComposeUiNode> function2;
        Object value$iv6;
        Object value$iv7;
        Intrinsics.checkNotNullParameter(d, "d");
        Composer $composer2 = $composer.startRestartGroup(-1183360987);
        ComposerKt.sourceInformation($composer2, "C(FocusZonePager)P(!1,4,3,2)962@34423L2,983@34951L33,984@35007L33,985@35072L7,986@35099L41,989@35195L17,990@35247L276,998@35556L2349,987@35145L5648:FootprintMap.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(d) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            z = wide;
        } else if (($changed & 48) == 0) {
            z = wide;
            $dirty |= $composer2.changed(z) ? 32 : 16;
        } else {
            z = wide;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            z2 = pomoPlanList;
        } else if (($changed & 384) == 0) {
            z2 = pomoPlanList;
            $dirty |= $composer2.changed(z2) ? 256 : 128;
        } else {
            z2 = pomoPlanList;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            wide2 = z;
            pomoPlanList2 = z2;
        } else {
            wide2 = i2 != 0 ? false : z;
            pomoPlanList2 = i3 != 0 ? false : z2;
            if (i4 != 0) {
                $composer2.startReplaceGroup(-149507170);
                ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = new Function0() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = it$iv;
                }
                $composer2.endReplaceGroup();
                function1 = (Function0) value$iv7;
            }
            if (i5 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1183360987, $dirty2, -1, "com.qnaiv.folddesktop.FocusZonePager (FootprintMap.kt:964)");
            }
            boolean showFocus = HomeDisplay.INSTANCE.getShowFocus();
            boolean showMap = HomeDisplay.INSTANCE.getShowMap();
            if (!showFocus && !showMap) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final boolean z3 = wide2;
                    final boolean z4 = pomoPlanList2;
                    final Function0<Unit> function3 = function1;
                    final Modifier modifier3 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FootprintMapKt.FocusZonePager$lambda$32(d, z3, z4, function3, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-149501733);
            ComposerKt.sourceInformation($composer2, "969@34612L114");
            if (!showMap) {
                FocusUiKt.FocusHabitZone(d, modifier2, wide2, pomoPlanList2, null, $composer2, ($dirty2 & 14) | (($dirty2 >> 9) & 112) | (($dirty2 << 3) & 896) | (($dirty2 << 3) & 7168), 16);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final boolean z5 = wide2;
                    final boolean z6 = pomoPlanList2;
                    final Function0<Unit> function4 = function1;
                    final Modifier modifier4 = modifier2;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FootprintMapKt.FocusZonePager$lambda$33(d, z5, z6, function4, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-149496466);
            ComposerKt.sourceInformation($composer2, "976@34778L131");
            if (!showFocus) {
                FootprintMapView(d, SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m6299constructorimpl(164)), function1, $composer2, ($dirty2 & 14) | (($dirty2 >> 3) & 896), 0);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup3 != null) {
                    final boolean z7 = wide2;
                    final boolean z8 = pomoPlanList2;
                    final Function0<Unit> function5 = function1;
                    final Modifier modifier5 = modifier2;
                    scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FootprintMapKt.FocusZonePager$lambda$34(d, z7, z8, function5, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-149490243);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            MutableIntState pageState = (MutableIntState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-149488451);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m6297boximpl(Dp.m6299constructorimpl(0)), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            MutableState zoneHeight$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            $composer2.startReplaceGroup(-149485499);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntRect.INSTANCE.getZero(), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv4;
            }
            final MutableState ownRect$delegate = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            Modifier modifierHorizScrollZone = RedesignKt.horizScrollZone(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), $composer2, 0);
            $composer2.startReplaceGroup(-149480528);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FootprintMapKt.FocusZonePager$lambda$43$lambda$42(ownRect$delegate, (LayoutCoordinates) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv5;
            }
            $composer2.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierHorizScrollZone, (Function1) value$iv4);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-149468567);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new FootprintMapKt$FocusZonePager$6$1(ownRect$delegate, pageState, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv6;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierOnGloballyPositioned, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5);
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
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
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
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 420153687, "C1055@38014L1172,1082@39235L1552,1053@37922L2865:FootprintMap.kt#xib241");
            Integer numValueOf = Integer.valueOf(pageState.getIntValue());
            $composer2.startReplaceGroup(-679182065);
            ComposerKt.sourceInformation($composer2, "CC(remember):FootprintMap.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FootprintMapKt.FocusZonePager$lambda$51$lambda$50$lambda$49((AnimatedContentTransitionScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv7;
            }
            $composer2.endReplaceGroup();
            AnimatedContentKt.AnimatedContent(numValueOf, null, (Function1) value$iv6, null, "focusZonePager", null, ComposableLambdaKt.rememberComposableLambda(256808917, true, new FootprintMapKt$FocusZonePager$7$2(density, zoneHeight$delegate, d, wide2, pomoPlanList2, pageState, function1), $composer2, 54), $composer2, 1597824, 42);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup4 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup4 != null) {
            final boolean z9 = wide2;
            final boolean z10 = pomoPlanList2;
            final Function0<Unit> function6 = function1;
            final Modifier modifier6 = modifier2;
            scopeUpdateScopeEndRestartGroup4.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FootprintMapKt.FocusZonePager$lambda$52(d, z9, z10, function6, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FocusZonePager$lambda$37(MutableState<Dp> mutableState) {
        MutableState<Dp> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().m6313unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FocusZonePager$lambda$38(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m6297boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRect FocusZonePager$lambda$40(MutableState<IntRect> mutableState) {
        MutableState<IntRect> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FocusZonePager$lambda$43$lambda$42(MutableState $ownRect$delegate, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long pos = c.mo5186localToRootMKHz9U(Offset.INSTANCE.m3615getZeroF1C5BW0());
        $ownRect$delegate.setValue(new IntRect((int) Offset.m3599getXimpl(pos), (int) Offset.m3600getYimpl(pos), ((int) Offset.m3599getXimpl(pos)) + IntSize.m6469getWidthimpl(c.mo5183getSizeYbymL2g()), ((int) Offset.m3600getYimpl(pos)) + IntSize.m6468getHeightimpl(c.mo5183getSizeYbymL2g())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ContentTransform FocusZonePager$lambda$51$lambda$50$lambda$49(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        if (((Number) AnimatedContent.getTargetState()).intValue() > ((Number) AnimatedContent.getInitialState()).intValue()) {
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(UiSpec.Motion.INSTANCE.menuEnter(), new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(FootprintMapKt.FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$45(((Integer) obj).intValue()));
                }
            }).plus(EnterExitTransitionKt.fadeIn$default(UiSpec.Motion.INSTANCE.menuEnter(), 0.0f, 2, null)), EnterExitTransitionKt.slideOutHorizontally(UiSpec.Motion.INSTANCE.exitFast(), new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(FootprintMapKt.FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$46(((Integer) obj).intValue()));
                }
            }).plus(EnterExitTransitionKt.fadeOut$default(UiSpec.Motion.INSTANCE.exitFast(), 0.0f, 2, null)));
        }
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(UiSpec.Motion.INSTANCE.menuEnter(), new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(FootprintMapKt.FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$47(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(UiSpec.Motion.INSTANCE.menuEnter(), 0.0f, 2, null)), EnterExitTransitionKt.slideOutHorizontally(UiSpec.Motion.INSTANCE.exitFast(), new Function1() { // from class: com.qnaiv.folddesktop.FootprintMapKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(FootprintMapKt.FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$48(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(UiSpec.Motion.INSTANCE.exitFast(), 0.0f, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$45(int w) {
        return w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$46(int w) {
        return -w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$47(int w) {
        return -w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FocusZonePager$lambda$51$lambda$50$lambda$49$lambda$48(int w) {
        return w;
    }
}
