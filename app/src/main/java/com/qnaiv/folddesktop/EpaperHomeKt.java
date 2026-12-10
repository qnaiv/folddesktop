package com.qnaiv.folddesktop;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.ViewCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EpaperHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¥\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00062\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u0004\u0012\u00020\u00010\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010!\"\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006\"²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010&X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010&X\u008a\u008e\u0002²\u0006\u0012\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020.X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"EpaperAppsBlock", "", "entries", "", "Lcom/qnaiv/folddesktop/QuickEntry;", "onAppMenu", "Lkotlin/Function1;", "Lcom/qnaiv/folddesktop/AppEntry;", "onFolderMenu", "Lcom/qnaiv/folddesktop/QuickFolder;", "onScUnpin", "Lcom/qnaiv/folddesktop/WebShortcut;", "onDeleteSet", "", "onSwapKeys", "", "cappedPkgs", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "EpaperNewsRowHeight", "Landroidx/compose/ui/unit/Dp;", "F", "EpaperPairBlock", "d", "Lcom/qnaiv/folddesktop/HomeData;", "fill", "", "(Lcom/qnaiv/folddesktop/HomeData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "EpaperWeekBlock", "(Lcom/qnaiv/folddesktop/HomeData;Landroidx/compose/runtime/Composer;I)V", "EpaperNewsBlock", "(Lcom/qnaiv/folddesktop/HomeData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "openFolder", "Lcom/qnaiv/folddesktop/QuickEntry$FolderE;", "openSet", "Lcom/qnaiv/folddesktop/QuickEntry$SetE;", "unpinTarget", "deleteTarget", "dragList", "dragKey", "dragIndex", "dragStartIndex", "dragTopLeft", "Landroidx/compose/ui/geometry/Offset;", "listWidthPx", "weekHeightPx"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EpaperHomeKt {
    private static final float EpaperNewsRowHeight = Dp.m6299constructorimpl(42);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$68(List list, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Set set, Modifier modifier, int i, int i2, Composer composer, int i3) {
        EpaperAppsBlock(list, function1, function2, function3, function4, function5, set, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperNewsBlock$lambda$86(HomeData homeData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        EpaperNewsBlock(homeData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperNewsBlock$lambda$91(HomeData homeData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        EpaperNewsBlock(homeData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperPairBlock$lambda$71(HomeData homeData, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        EpaperPairBlock(homeData, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperPairBlock$lambda$75(HomeData homeData, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        EpaperPairBlock(homeData, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperWeekBlock$lambda$85(HomeData homeData, int i, Composer composer, int i2) {
        EpaperWeekBlock(homeData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$1$lambda$0(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$3$lambda$2(int it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$5$lambda$4(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:204:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:205:0x083e  */
    /* JADX WARN: Code duplicated, block: B:207:0x087c  */
    /* JADX WARN: Code duplicated, block: B:208:0x087e  */
    /* JADX WARN: Code duplicated, block: B:211:0x091e  */
    /* JADX WARN: Code duplicated, block: B:214:0x092a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0930  */
    /* JADX WARN: Code duplicated, block: B:226:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:227:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:230:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:233:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:234:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:240:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:241:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:245:0x0baf  */
    /* JADX WARN: Code duplicated, block: B:248:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:249:0x0bc1  */
    /* JADX WARN: Code duplicated, block: B:252:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:255:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:256:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:263:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:270:0x0dbf  */
    /* JADX WARN: Code duplicated, block: B:271:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:274:0x0df1  */
    /* JADX WARN: Code duplicated, block: B:278:0x0e07 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x0e78  */
    /* JADX WARN: Code duplicated, block: B:285:0x0e80  */
    /* JADX WARN: Code duplicated, block: B:290:0x0f34  */
    /* JADX WARN: Code duplicated, block: B:291:0x0f3e  */
    /* JADX WARN: Code duplicated, block: B:293:0x0f5b  */
    /* JADX WARN: Code duplicated, block: B:294:0x0f69  */
    /* JADX WARN: Code duplicated, block: B:297:0x0f82  */
    /* JADX WARN: Code duplicated, block: B:298:0x0f84  */
    /* JADX WARN: Code duplicated, block: B:305:0x0f9e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0fd2  */
    /* JADX WARN: Code duplicated, block: B:310:0x0fd6  */
    /* JADX WARN: Code duplicated, block: B:312:0x0ff1  */
    /* JADX WARN: Code duplicated, block: B:313:0x0fff  */
    /* JADX WARN: Code duplicated, block: B:316:0x1018  */
    /* JADX WARN: Code duplicated, block: B:317:0x101a  */
    /* JADX WARN: Code duplicated, block: B:324:0x1030  */
    /* JADX WARN: Code duplicated, block: B:328:0x106c  */
    /* JADX WARN: Code duplicated, block: B:337:0x0c81 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0e83 A[SYNTHETIC] */
    public static final void EpaperAppsBlock(final List<? extends QuickEntry> entries, final Function1<? super AppEntry, Unit> onAppMenu, final Function1<? super QuickFolder, Unit> onFolderMenu, Function1<? super WebShortcut, Unit> function1, Function1<? super Integer, Unit> function2, Function1<? super List<String>, Unit> function3, Set<String> set, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Function1<? super Integer, Unit> function4;
        Function1<? super List<String>, Unit> function5;
        Function1<? super WebShortcut, Unit> function6;
        Function1<? super Integer, Unit> function7;
        Function1<? super List<String>, Unit> function8;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        MutableState unpinTarget$delegate;
        boolean z;
        final MutableState deleteTarget$delegate;
        Object value$iv4;
        MutableState deleteTarget$delegate2;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Object value$iv10;
        Modifier modifier2;
        int $dirty;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        int half;
        boolean z2;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        MutableState openFolder$delegate;
        Function0<ComposeUiNode> function9;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Arrangement.Vertical verticalArrangement$iv;
        String str;
        Object value$iv11;
        final MutableState listWidthPx$delegate;
        Alignment.Horizontal horizontalAlignment$iv;
        Composer $composer2;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Alignment.Vertical verticalAlignment$iv;
        Function0<ComposeUiNode> function10;
        Function0<ComposeUiNode> function11;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MutableState listWidthPx$delegate2;
        MeasurePolicy measurePolicy$iv3;
        Composer $composer3;
        MeasurePolicy measurePolicy$iv4;
        int compositeKeyHash$iv$iv3;
        Modifier materialized$iv$iv;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function12;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str2;
        MeasurePolicy measurePolicy$iv5;
        int $changed$iv;
        Composer $composer4;
        Iterable $this$forEachIndexed$iv;
        int index$iv;
        Composer $composer5;
        MeasurePolicy measurePolicy$iv6;
        int compositeKeyHash$iv$iv4;
        Modifier materialized$iv$iv2;
        Function0<ComposeUiNode> constructor4;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Composer $composer$iv2;
        int index$iv2;
        QuickEntry.FolderE ef;
        Composer $composer6;
        String str3;
        Object it$iv;
        final MutableState openFolder$delegate2;
        Object value$iv12;
        boolean z3;
        boolean invalid$iv;
        Object value$iv13;
        final Function1<? super AppEntry, Unit> function13;
        QuickEntry.SetE se;
        Object it$iv2;
        final MutableState openSet$delegate;
        Object value$iv14;
        boolean z4;
        boolean invalid$iv2;
        Object value$iv15;
        Set<String> set2;
        Object value$iv16;
        Object value$iv17;
        Object value$iv18;
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(onAppMenu, "onAppMenu");
        Intrinsics.checkNotNullParameter(onFolderMenu, "onFolderMenu");
        Composer $composer7 = $composer.startRestartGroup(-785436947);
        ComposerKt.sourceInformation($composer7, "C(EpaperAppsBlock)P(1,3,5,6,4,7)113@5200L2,114@5237L2,115@5282L2,119@5397L7,120@5427L66,123@5513L63,126@5600L47,127@5672L51,178@7325L21,179@7367L64,182@7451L42,183@7515L31,184@7573L31,185@7628L40,186@7692L30,188@7780L27,189@7828L32,193@8034L62,193@8010L86,205@8586L7,460@19527L2275:EpaperHome.kt#xib241");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer7.changedInstance(entries) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer7.changedInstance(onAppMenu) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer7.changedInstance(onFolderMenu) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer7.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty2 |= 24576;
            function4 = function2;
        } else if (($changed & 24576) == 0) {
            function4 = function2;
            $dirty2 |= $composer7.changedInstance(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
        } else if ((196608 & $changed) == 0) {
            function5 = function3;
            $dirty2 |= $composer7.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function3;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer7.changedInstance(set) ? 1048576 : 524288;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer7.changed(modifier) ? 8388608 : 4194304;
        }
        if (($dirty2 & 4793491) == 4793490 && $composer7.getSkipping()) {
            $composer7.skipToGroupEnd();
            function6 = function1;
            set2 = set;
            modifier2 = modifier;
            $dirty = $dirty2;
            $composer7 = $composer7;
            function7 = function4;
        } else {
            if (i2 != 0) {
                $composer7.startReplaceGroup(1719009881);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                Object it$iv3 = $composer7.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv18 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$1$lambda$0((WebShortcut) obj);
                        }
                    };
                    $composer7.updateRememberedValue(value$iv18);
                } else {
                    value$iv18 = it$iv3;
                }
                function6 = (Function1) value$iv18;
                $composer7.endReplaceGroup();
            } else {
                function6 = function1;
            }
            if (i3 != 0) {
                $composer7.startReplaceGroup(1719011065);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                Object it$iv4 = $composer7.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv17 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$3$lambda$2(((Integer) obj).intValue());
                        }
                    };
                    $composer7.updateRememberedValue(value$iv17);
                } else {
                    value$iv17 = it$iv4;
                }
                function7 = (Function1) value$iv17;
                $composer7.endReplaceGroup();
            } else {
                function7 = function4;
            }
            if (i4 != 0) {
                $composer7.startReplaceGroup(1719012505);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                Object it$iv5 = $composer7.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv16 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$5$lambda$4((List) obj);
                        }
                    };
                    $composer7.updateRememberedValue(value$iv16);
                } else {
                    value$iv16 = it$iv5;
                }
                function8 = (Function1) value$iv16;
                $composer7.endReplaceGroup();
            } else {
                function8 = function5;
            }
            Set<String> setEmptySet = i5 != 0 ? SetsKt.emptySet() : set;
            Modifier.Companion modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-785436947, $dirty2, -1, "com.qnaiv.folddesktop.EpaperAppsBlock (EpaperHome.kt:118)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer7.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            Context context = (Context) objConsume;
            $composer7.startReplaceGroup(1719017209);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv6 = $composer7.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
            }
            MutableState openFolder$delegate3 = (MutableState) value$iv;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719019958);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv7 = $composer7.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv7;
            }
            MutableState mutableState = (MutableState) value$iv2;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719022726);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv8 = $composer7.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv8;
            }
            final MutableState unpinTarget$delegate2 = (MutableState) value$iv3;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719025034);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object value$iv19 = $composer7.rememberedValue();
            if (value$iv19 == Composer.INSTANCE.getEmpty()) {
                value$iv19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv19);
            }
            MutableState mutableState2 = (MutableState) value$iv19;
            $composer7.endReplaceGroup();
            final WebShortcut sc = EpaperAppsBlock$lambda$13(unpinTarget$delegate2);
            $composer7.startReplaceGroup(1719027864);
            ComposerKt.sourceInformation($composer7, "*131@5806L22,139@6067L142,144@6239L128,132@5850L36,130@5762L615");
            if (sc == null) {
                unpinTarget$delegate = unpinTarget$delegate2;
                z = false;
            } else {
                $composer7.startReplaceGroup(829605292);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                Object value$iv20 = $composer7.rememberedValue();
                if (value$iv20 == Composer.INSTANCE.getEmpty()) {
                    value$iv20 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$20$lambda$19$lambda$18(unpinTarget$delegate2);
                        }
                    };
                    $composer7.updateRememberedValue(value$iv20);
                }
                $composer7.endReplaceGroup();
                unpinTarget$delegate = unpinTarget$delegate2;
                z = false;
                AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv20, ComposableLambdaKt.rememberComposableLambda(-1048820422, true, new EpaperHomeKt$EpaperAppsBlock$4$2(function6, sc, unpinTarget$delegate2), $composer7, 54), null, ComposableLambdaKt.rememberComposableLambda(-2018710920, true, new EpaperHomeKt$EpaperAppsBlock$4$3(unpinTarget$delegate2), $composer7, 54), null, ComposableLambdaKt.rememberComposableLambda(1306365878, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$EpaperAppsBlock$4$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer8, int $changed2) {
                        ComposerKt.sourceInformation($composer8, "C132@5852L32:EpaperHome.kt#xib241");
                        if (($changed2 & 3) == 2 && $composer8.getSkipping()) {
                            $composer8.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1306365878, $changed2, -1, "com.qnaiv.folddesktop.EpaperAppsBlock.<anonymous>.<anonymous> (EpaperHome.kt:132)");
                        }
                        TextKt.m2373Text4IGK_g(sc.getLabel(), (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3072, 0, 131062);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer7, 54), ComposableSingletons$EpaperHomeKt.INSTANCE.m6710getLambda3$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer7, 1772598, 0, 16276);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer7.endReplaceGroup();
            final QuickEntry.SetE se2 = EpaperAppsBlock$lambda$16(mutableState2);
            $composer7.startReplaceGroup(1719048986);
            ComposerKt.sourceInformation($composer7, "*153@6466L23,160@6719L151,165@6900L129,154@6511L85,152@6422L617");
            if (se2 == null) {
                deleteTarget$delegate2 = mutableState2;
            } else {
                $composer7.startReplaceGroup(829626413);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                Object it$iv9 = $composer7.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    deleteTarget$delegate = mutableState2;
                    value$iv4 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$23$lambda$22$lambda$21(deleteTarget$delegate);
                        }
                    };
                    $composer7.updateRememberedValue(value$iv4);
                } else {
                    deleteTarget$delegate = mutableState2;
                    value$iv4 = it$iv9;
                }
                $composer7.endReplaceGroup();
                deleteTarget$delegate2 = deleteTarget$delegate;
                AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv4, ComposableLambdaKt.rememberComposableLambda(1689541312, true, new EpaperHomeKt$EpaperAppsBlock$5$2(function7, se2, deleteTarget$delegate), $composer7, 54), null, ComposableLambdaKt.rememberComposableLambda(375711426, true, new EpaperHomeKt$EpaperAppsBlock$5$3(deleteTarget$delegate), $composer7, 54), null, ComposableLambdaKt.rememberComposableLambda(-938118460, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$EpaperAppsBlock$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer8, int $changed2) {
                        ComposerKt.sourceInformation($composer8, "C155@6529L53:EpaperHome.kt#xib241");
                        if (($changed2 & 3) == 2 && $composer8.getSkipping()) {
                            $composer8.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-938118460, $changed2, -1, "com.qnaiv.folddesktop.EpaperAppsBlock.<anonymous>.<anonymous> (EpaperHome.kt:155)");
                        }
                        TextKt.m2373Text4IGK_g(NowHomeKt.setGridLabel(se2.getSet(), se2.getApps()), (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3072, 0, 131062);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer7, 54), ComposableSingletons$EpaperHomeKt.INSTANCE.m6713getLambda6$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer7, 1772598, 0, 16276);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer7.endReplaceGroup();
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer7, 0, 1);
            $composer7.startReplaceGroup(1719079287);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv10 = $composer7.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv10;
            }
            MutableState dragList$delegate = (MutableState) value$iv5;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719081953);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv11 = $composer7.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer7.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv11;
            }
            MutableState dragKey$delegate = (MutableState) value$iv6;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719083990);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv12 = $composer7.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                $composer7.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv12;
            }
            MutableState dragIndex$delegate = (MutableState) value$iv7;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719085846);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv13 = $composer7.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                $composer7.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv13;
            }
            MutableState dragStartIndex$delegate = (MutableState) value$iv8;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719087615);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv14 = $composer7.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3588boximpl(Offset.INSTANCE.m3615getZeroF1C5BW0()), null, 2, null);
                $composer7.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv14;
            }
            MutableState dragTopLeft$delegate = (MutableState) value$iv9;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(1719089653);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv15 = $composer7.rememberedValue();
            if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer7.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv15;
            }
            MutableState listWidthPx$delegate3 = (MutableState) value$iv10;
            $composer7.endReplaceGroup();
            List<? extends QuickEntry> listEpaperAppsBlock$lambda$25 = EpaperAppsBlock$lambda$25(dragList$delegate);
            if (listEpaperAppsBlock$lambda$25 == null) {
                listEpaperAppsBlock$lambda$25 = entries;
            }
            List<? extends QuickEntry> list = listEpaperAppsBlock$lambda$25;
            State shownState = SnapshotStateKt.rememberUpdatedState(list, $composer7, 0);
            State swapState = SnapshotStateKt.rememberUpdatedState(function8, $composer7, ($dirty2 >> 15) & 14);
            String strEpaperAppsBlock$lambda$28 = EpaperAppsBlock$lambda$28(dragKey$delegate);
            $composer7.startReplaceGroup(1719100629);
            ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
            Function1<? super List<String>, Unit> function14 = function8;
            EpaperHomeKt$EpaperAppsBlock$6$1 value$iv21 = $composer7.rememberedValue();
            if (value$iv21 == Composer.INSTANCE.getEmpty()) {
                value$iv21 = new EpaperHomeKt$EpaperAppsBlock$6$1(dragKey$delegate, null);
                $composer7.updateRememberedValue(value$iv21);
            }
            $composer7.endReplaceGroup();
            EffectsKt.LaunchedEffect(strEpaperAppsBlock$lambda$28, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv21, $composer7, 0);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer7.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            Density density = (Density) objConsume2;
            float rowHPx = density.mo373toPx0680j_4(Dp.m6299constructorimpl(32));
            float gapPx = density.mo373toPx0680j_4(Dp.m6299constructorimpl(18));
            modifier2 = modifier3;
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6299constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer7, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            $dirty = $dirty2;
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
            MutableState deleteTarget$delegate3 = deleteTarget$delegate2;
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                function0 = constructor5;
                $composer7.createNode(function0);
            } else {
                function0 = constructor5;
                $composer7.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer7);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                measurePolicy$iv = measurePolicy$iv7;
            } else {
                measurePolicy$iv = measurePolicy$iv7;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -38291562, "C:EpaperHome.kt#xib241");
                if (list.isEmpty()) {
                    $composer7.startReplaceGroup(-38331150);
                    ComposerKt.sourceInformation($composer7, "462@19632L226");
                    TextKt.m2373Text4IGK_g("ドロワーでアプリを長押し →「よく使うアプリに登録」", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(6), 1, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer7, 199734, 0, 131024);
                    $composer7.endReplaceGroup();
                    openFolder$delegate = openFolder$delegate3;
                    $composer$iv = $composer7;
                    $composer5 = $composer7;
                } else {
                    $composer7.startReplaceGroup(-38042850);
                    ComposerKt.sourceInformation($composer7, "476@20273L949");
                    half = (list.size() + 1) / 2;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    float arg0$iv = Dp.m6299constructorimpl(32);
                    Modifier modifierM714heightInVpY3zN4$default = SizeKt.m714heightInVpY3zN4$default(companion, 0.0f, Dp.m6299constructorimpl(7 * arg0$iv), 1, null);
                    if (EpaperAppsBlock$lambda$28(dragKey$delegate) == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    $composer$iv = $composer7;
                    Modifier modifier$iv2 = ScrollKt.verticalScroll$default(modifierM714heightInVpY3zN4$default, scrollState, z2, null, false, 12, null);
                    ComposerKt.sourceInformationMarkerStart($composer7, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer7, modifier$iv2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    openFolder$delegate = openFolder$delegate3;
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        function9 = constructor;
                        $composer7.createNode(function9);
                    } else {
                        function9 = constructor;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer7);
                    verticalArrangement$iv = verticalArrangement$iv2;
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                    str = "C87@4365L9:Column.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer7, -384862393, str);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, 302540924, "C484@20581L83,482@20486L722:EpaperHome.kt#xib241");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer7.startReplaceGroup(-1652806200);
                    ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                    value$iv11 = $composer7.rememberedValue();
                    if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                        listWidthPx$delegate = listWidthPx$delegate3;
                        value$iv11 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$56$lambda$50$lambda$49(listWidthPx$delegate, (LayoutCoordinates) obj);
                            }
                        };
                        $composer7.updateRememberedValue(value$iv11);
                    } else {
                        listWidthPx$delegate = listWidthPx$delegate3;
                    }
                    $composer7.endReplaceGroup();
                    Modifier modifier$iv3 = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierFillMaxWidth$default, (Function1) value$iv11);
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    $composer2 = $composer7;
                    measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer7, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv3 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer7, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    verticalAlignment$iv = verticalAlignment$iv2;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        function10 = constructor2;
                        $composer7.createNode(function10);
                    } else {
                        function10 = constructor2;
                        $composer7.useNode();
                    }
                    function11 = function10;
                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer7);
                    listWidthPx$delegate2 = listWidthPx$delegate;
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv3 = measurePolicy$iv2;
                    } else {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer7, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i12 = ((6 >> 6) & 112) | 6;
                        RowScope $this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
                        $composer3 = $composer7;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1258504650, "C488@20705L185,493@20911L29,494@20961L229:EpaperHome.kt#xib241");
                        Modifier modifier$iv4 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function12 = constructor3;
                            $composer3.createNode(function12);
                        } else {
                            function12 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                        str2 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo";
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            measurePolicy$iv5 = measurePolicy$iv4;
                        } else {
                            measurePolicy$iv5 = measurePolicy$iv4;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            $changed$iv = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i13 = ((0 >> 6) & 112) | 6;
                            $composer4 = $composer3;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                            $composer4.startReplaceGroup(-53947217);
                            ComposerKt.sourceInformation($composer4, "*490@20829L13");
                            $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                            index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv3 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                QuickEntry e = (QuickEntry) item$iv;
                                int i14 = index$iv;
                                Composer $composer8 = $composer4;
                                EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i14, e, $composer8, 0);
                                str = str;
                                str2 = str2;
                                measurePolicy$iv3 = measurePolicy$iv3;
                                index$iv = index$iv3;
                                verticalArrangement$iv = verticalArrangement$iv;
                                horizontalAlignment$iv = horizontalAlignment$iv;
                                verticalAlignment$iv = verticalAlignment$iv;
                                function11 = function11;
                                measurePolicy$iv5 = measurePolicy$iv5;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                                $changed$iv = $changed$iv;
                                $composer4 = $composer8;
                                materialized$iv$iv = materialized$iv$iv;
                                $composer2 = $composer2;
                                $composer3 = $composer3;
                            }
                            String str4 = str;
                            Composer $composer9 = $composer4;
                            Composer $composer10 = $composer3;
                            $composer5 = $composer2;
                            $composer9.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer10.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer10);
                            ComposerKt.sourceInformationMarkerEnd($composer10);
                            ComposerKt.sourceInformationMarkerEnd($composer10);
                            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                            Modifier modifier$iv5 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                            measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv5 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                            materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                $composer3.createNode(constructor4);
                            } else {
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                            $composer$iv2 = $composer3;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str4);
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            int i16 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                            $composer$iv2.startReplaceGroup(-53938082);
                            ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                            index$iv2 = 0;
                            for (Object item$iv2 : CollectionsKt.drop(list, half)) {
                                int index$iv4 = index$iv2 + 1;
                                if (index$iv2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                QuickEntry e2 = (QuickEntry) item$iv2;
                                int j = index$iv2;
                                EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j, e2, $composer$iv2, 0);
                                index$iv2 = index$iv4;
                                constructor4 = constructor4;
                                materialized$iv$iv2 = materialized$iv$iv2;
                                measurePolicy$iv6 = measurePolicy$iv6;
                                $composer3 = $composer3;
                            }
                            Composer $composer11 = $composer3;
                            $composer$iv2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer11.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer11);
                            ComposerKt.sourceInformationMarkerEnd($composer11);
                            ComposerKt.sourceInformationMarkerEnd($composer11);
                            ComposerKt.sourceInformationMarkerEnd($composer11);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer7.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            $composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            $composer5.endReplaceGroup();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        int i17 = ((0 >> 6) & 112) | 6;
                        $composer4 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                        $composer4.startReplaceGroup(-53947217);
                        ComposerKt.sourceInformation($composer4, "*490@20829L13");
                        $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                        index$iv = 0;
                        while (r131.hasNext()) {
                            int index$iv5 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e3 = (QuickEntry) item$iv;
                            int i18 = index$iv;
                            Composer $composer12 = $composer4;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i18, e3, $composer12, 0);
                            str = str;
                            str2 = str2;
                            measurePolicy$iv3 = measurePolicy$iv3;
                            index$iv = index$iv5;
                            verticalArrangement$iv = verticalArrangement$iv;
                            horizontalAlignment$iv = horizontalAlignment$iv;
                            verticalAlignment$iv = verticalAlignment$iv;
                            function11 = function11;
                            measurePolicy$iv5 = measurePolicy$iv5;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                            $changed$iv = $changed$iv;
                            $composer4 = $composer12;
                            materialized$iv$iv = materialized$iv$iv;
                            $composer2 = $composer2;
                            $composer3 = $composer3;
                        }
                        String str5 = str;
                        Composer $composer13 = $composer4;
                        Composer $composer14 = $composer3;
                        $composer5 = $composer2;
                        $composer13.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer13);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer14.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer14);
                        ComposerKt.sourceInformationMarkerEnd($composer14);
                        ComposerKt.sourceInformationMarkerEnd($composer14);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                        Modifier modifier$iv6 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                        measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor4);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash6);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                        $composer$iv2 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str5);
                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                        int i110 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                        $composer$iv2.startReplaceGroup(-53938082);
                        ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                        index$iv2 = 0;
                        while (r93.hasNext()) {
                            int index$iv6 = index$iv2 + 1;
                            if (index$iv2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e4 = (QuickEntry) item$iv2;
                            int j2 = index$iv2;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j2, e4, $composer$iv2, 0);
                            index$iv2 = index$iv6;
                            constructor4 = constructor4;
                            materialized$iv$iv2 = materialized$iv$iv2;
                            measurePolicy$iv6 = measurePolicy$iv6;
                            $composer3 = $composer3;
                        }
                        Composer $composer15 = $composer3;
                        $composer$iv2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer15.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer15);
                        ComposerKt.sourceInformationMarkerEnd($composer15);
                        ComposerKt.sourceInformationMarkerEnd($composer15);
                        ComposerKt.sourceInformationMarkerEnd($composer15);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i112 = ((6 >> 6) & 112) | 6;
                    RowScope $this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2456 = RowScopeInstance.INSTANCE;
                    $composer3 = $composer7;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1258504650, "C488@20705L185,493@20911L29,494@20961L229:EpaperHome.kt#xib241");
                    Modifier modifier$iv7 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2456, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv7 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function12 = constructor3;
                        $composer3.createNode(function12);
                    } else {
                        function12 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                    str2 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo";
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                        ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                        int i113 = ((0 >> 6) & 112) | 6;
                        $composer4 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                        $composer4.startReplaceGroup(-53947217);
                        ComposerKt.sourceInformation($composer4, "*490@20829L13");
                        $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                        index$iv = 0;
                        while (r131.hasNext()) {
                            int index$iv7 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e5 = (QuickEntry) item$iv;
                            int i114 = index$iv;
                            Composer $composer16 = $composer4;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i114, e5, $composer16, 0);
                            str = str;
                            str2 = str2;
                            measurePolicy$iv3 = measurePolicy$iv3;
                            index$iv = index$iv7;
                            verticalArrangement$iv = verticalArrangement$iv;
                            horizontalAlignment$iv = horizontalAlignment$iv;
                            verticalAlignment$iv = verticalAlignment$iv;
                            function11 = function11;
                            measurePolicy$iv5 = measurePolicy$iv5;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                            $changed$iv = $changed$iv;
                            $composer4 = $composer16;
                            materialized$iv$iv = materialized$iv$iv;
                            $composer2 = $composer2;
                            $composer3 = $composer3;
                        }
                        String str6 = str;
                        Composer $composer17 = $composer4;
                        Composer $composer18 = $composer3;
                        $composer5 = $composer2;
                        $composer17.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer17);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer18.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                        Modifier modifier$iv8 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2456, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                        measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv8 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor4);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash8);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i115 = ($changed$iv$iv$iv8 >> 6) & 14;
                        $composer$iv2 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str6);
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                        $composer$iv2.startReplaceGroup(-53938082);
                        ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                        index$iv2 = 0;
                        while (r93.hasNext()) {
                            int index$iv8 = index$iv2 + 1;
                            if (index$iv2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e6 = (QuickEntry) item$iv2;
                            int j3 = index$iv2;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j3, e6, $composer$iv2, 0);
                            index$iv2 = index$iv8;
                            constructor4 = constructor4;
                            materialized$iv$iv2 = materialized$iv$iv2;
                            measurePolicy$iv6 = measurePolicy$iv6;
                            $composer3 = $composer3;
                        }
                        Composer $composer19 = $composer3;
                        $composer$iv2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer19.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer19);
                        ComposerKt.sourceInformationMarkerEnd($composer19);
                        ComposerKt.sourceInformationMarkerEnd($composer19);
                        ComposerKt.sourceInformationMarkerEnd($composer19);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv4;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    int i117 = ((0 >> 6) & 112) | 6;
                    $composer4 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                    $composer4.startReplaceGroup(-53947217);
                    ComposerKt.sourceInformation($composer4, "*490@20829L13");
                    $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                    index$iv = 0;
                    while (r131.hasNext()) {
                        int index$iv9 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e7 = (QuickEntry) item$iv;
                        int i118 = index$iv;
                        Composer $composer110 = $composer4;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i118, e7, $composer110, 0);
                        str = str;
                        str2 = str2;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        index$iv = index$iv9;
                        verticalArrangement$iv = verticalArrangement$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        verticalAlignment$iv = verticalAlignment$iv;
                        function11 = function11;
                        measurePolicy$iv5 = measurePolicy$iv5;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        $changed$iv = $changed$iv;
                        $composer4 = $composer110;
                        materialized$iv$iv = materialized$iv$iv;
                        $composer2 = $composer2;
                        $composer3 = $composer3;
                    }
                    String str7 = str;
                    Composer $composer111 = $composer4;
                    Composer $composer112 = $composer3;
                    $composer5 = $composer2;
                    $composer111.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer111);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer112.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer112);
                    ComposerKt.sourceInformationMarkerEnd($composer112);
                    ComposerKt.sourceInformationMarkerEnd($composer112);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                    Modifier modifier$iv9 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2456, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                    measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv9 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor4);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash9);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i119 = ($changed$iv$iv$iv9 >> 6) & 14;
                    $composer$iv2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str7);
                    ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                    int i1110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                    $composer$iv2.startReplaceGroup(-53938082);
                    ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                    index$iv2 = 0;
                    while (r93.hasNext()) {
                        int index$iv10 = index$iv2 + 1;
                        if (index$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e8 = (QuickEntry) item$iv2;
                        int j4 = index$iv2;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j4, e8, $composer$iv2, 0);
                        index$iv2 = index$iv10;
                        constructor4 = constructor4;
                        materialized$iv$iv2 = materialized$iv$iv2;
                        measurePolicy$iv6 = measurePolicy$iv6;
                        $composer3 = $composer3;
                    }
                    Composer $composer113 = $composer3;
                    $composer$iv2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer113.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer113);
                    ComposerKt.sourceInformationMarkerEnd($composer113);
                    ComposerKt.sourceInformationMarkerEnd($composer113);
                    ComposerKt.sourceInformationMarkerEnd($composer113);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endReplaceGroup();
                }
                ef = EpaperAppsBlock$lambda$7(openFolder$delegate);
                $composer6 = $composer5;
                $composer6.startReplaceGroup(830099841);
                ComposerKt.sourceInformation($composer6, "*506@21346L21,507@21397L99,504@21277L233");
                if (ef == null) {
                    str3 = "CC(remember):EpaperHome.kt#9igjgp";
                    function13 = onAppMenu;
                } else {
                    $composer6.startReplaceGroup(-1652781782);
                    str3 = r3;
                    ComposerKt.sourceInformation($composer6, str3);
                    it$iv = $composer6.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        openFolder$delegate2 = openFolder$delegate;
                        value$iv12 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$61$lambda$58$lambda$57(openFolder$delegate2);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv12);
                    } else {
                        openFolder$delegate2 = openFolder$delegate;
                        value$iv12 = it$iv;
                    }
                    Function0 function15 = (Function0) value$iv12;
                    $composer6.endReplaceGroup();
                    $composer6.startReplaceGroup(-1652780072);
                    ComposerKt.sourceInformation($composer6, str3);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv16 = $composer6.rememberedValue();
                    if (!invalid$iv || it$iv16 == Composer.INSTANCE.getEmpty()) {
                        function13 = onAppMenu;
                        value$iv13 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$61$lambda$60$lambda$59(function13, openFolder$delegate2, (AppEntry) obj);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv13);
                    } else {
                        value$iv13 = it$iv16;
                        function13 = onAppMenu;
                    }
                    $composer6.endReplaceGroup();
                    NowHomeKt.FolderPopup(ef, function15, (Function1) value$iv13, $composer6, 48);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer6.endReplaceGroup();
                se = EpaperAppsBlock$lambda$10(mutableState);
                $composer6.startReplaceGroup(830108952);
                ComposerKt.sourceInformation($composer6, "*516@21628L18,517@21676L96,514@21562L224");
                if (se == null) {
                    $composer6.startReplaceGroup(-1652772761);
                    ComposerKt.sourceInformation($composer6, str3);
                    it$iv2 = $composer6.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        openSet$delegate = mutableState;
                        value$iv14 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$66$lambda$63$lambda$62(openSet$delegate);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv14);
                    } else {
                        openSet$delegate = mutableState;
                        value$iv14 = it$iv2;
                    }
                    Function0 function16 = (Function0) value$iv14;
                    $composer6.endReplaceGroup();
                    $composer6.startReplaceGroup(-1652771147);
                    ComposerKt.sourceInformation($composer6, str3);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z4;
                    Object it$iv17 = $composer6.rememberedValue();
                    if (!invalid$iv2 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                        value$iv15 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$66$lambda$65$lambda$64(function13, openSet$delegate, (AppEntry) obj);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv15);
                    } else {
                        value$iv15 = it$iv17;
                    }
                    $composer6.endReplaceGroup();
                    NowHomeKt.SetPopup(se, function16, (Function1) value$iv15, $composer6, 48);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function14;
                set2 = setEmptySet;
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
            int i21 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -38291562, "C:EpaperHome.kt#xib241");
            if (list.isEmpty()) {
                $composer7.startReplaceGroup(-38331150);
                ComposerKt.sourceInformation($composer7, "462@19632L226");
                TextKt.m2373Text4IGK_g("ドロワーでアプリを長押し →「よく使うアプリに登録」", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(6), 1, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer7, 199734, 0, 131024);
                $composer7.endReplaceGroup();
                openFolder$delegate = openFolder$delegate3;
                $composer$iv = $composer7;
                $composer5 = $composer7;
            } else {
                $composer7.startReplaceGroup(-38042850);
                ComposerKt.sourceInformation($composer7, "476@20273L949");
                half = (list.size() + 1) / 2;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float arg0$iv2 = Dp.m6299constructorimpl(32);
                Modifier modifierM714heightInVpY3zN4$default2 = SizeKt.m714heightInVpY3zN4$default(companion2, 0.0f, Dp.m6299constructorimpl(7 * arg0$iv2), 1, null);
                if (EpaperAppsBlock$lambda$28(dragKey$delegate) == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                $composer$iv = $composer7;
                Modifier modifier$iv10 = ScrollKt.verticalScroll$default(modifierM714heightInVpY3zN4$default2, scrollState, z2, null, false, 12, null);
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv10 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer7, modifier$iv10);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                openFolder$delegate = openFolder$delegate3;
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    function9 = constructor;
                    $composer7.createNode(function9);
                } else {
                    function9 = constructor;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer7);
                verticalArrangement$iv = verticalArrangement$iv3;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash10);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i22 = ($changed$iv$iv$iv10 >> 6) & 14;
                str = "C87@4365L9:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer7, -384862393, str);
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                int i120 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 302540924, "C484@20581L83,482@20486L722:EpaperHome.kt#xib241");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer7.startReplaceGroup(-1652806200);
                ComposerKt.sourceInformation($composer7, "CC(remember):EpaperHome.kt#9igjgp");
                value$iv11 = $composer7.rememberedValue();
                if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                    listWidthPx$delegate = listWidthPx$delegate3;
                    value$iv11 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$56$lambda$50$lambda$49(listWidthPx$delegate, (LayoutCoordinates) obj);
                        }
                    };
                    $composer7.updateRememberedValue(value$iv11);
                } else {
                    listWidthPx$delegate = listWidthPx$delegate3;
                }
                $composer7.endReplaceGroup();
                Modifier modifier$iv11 = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierFillMaxWidth$default2, (Function1) value$iv11);
                horizontalAlignment$iv = horizontalAlignment$iv3;
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                $composer2 = $composer7;
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer7, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv11 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv11 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer7, modifier$iv11);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                verticalAlignment$iv = verticalAlignment$iv3;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    function10 = constructor2;
                    $composer7.createNode(function10);
                } else {
                    function10 = constructor2;
                    $composer7.useNode();
                }
                function11 = function10;
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer7);
                listWidthPx$delegate2 = listWidthPx$delegate;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i1112 = ((6 >> 6) & 112) | 6;
                    RowScope $this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2457 = RowScopeInstance.INSTANCE;
                    $composer3 = $composer7;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1258504650, "C488@20705L185,493@20911L29,494@20961L229:EpaperHome.kt#xib241");
                    Modifier modifier$iv12 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2457, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv12 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function12 = constructor3;
                        $composer3.createNode(function12);
                    } else {
                        function12 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                    str2 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo";
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                        ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                        int i1113 = ((0 >> 6) & 112) | 6;
                        $composer4 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                        $composer4.startReplaceGroup(-53947217);
                        ComposerKt.sourceInformation($composer4, "*490@20829L13");
                        $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                        index$iv = 0;
                        while (r131.hasNext()) {
                            int index$iv11 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e9 = (QuickEntry) item$iv;
                            int i1114 = index$iv;
                            Composer $composer114 = $composer4;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i1114, e9, $composer114, 0);
                            str = str;
                            str2 = str2;
                            measurePolicy$iv3 = measurePolicy$iv3;
                            index$iv = index$iv11;
                            verticalArrangement$iv = verticalArrangement$iv;
                            horizontalAlignment$iv = horizontalAlignment$iv;
                            verticalAlignment$iv = verticalAlignment$iv;
                            function11 = function11;
                            measurePolicy$iv5 = measurePolicy$iv5;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                            $changed$iv = $changed$iv;
                            $composer4 = $composer114;
                            materialized$iv$iv = materialized$iv$iv;
                            $composer2 = $composer2;
                            $composer3 = $composer3;
                        }
                        String str8 = str;
                        Composer $composer115 = $composer4;
                        Composer $composer116 = $composer3;
                        $composer5 = $composer2;
                        $composer115.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer115);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer116.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer116);
                        ComposerKt.sourceInformationMarkerEnd($composer116);
                        ComposerKt.sourceInformationMarkerEnd($composer116);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                        Modifier modifier$iv13 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2457, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                        measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv13 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                        materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor4);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash13);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1115 = ($changed$iv$iv$iv13 >> 6) & 14;
                        $composer$iv2 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str8);
                        ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                        int i1116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                        $composer$iv2.startReplaceGroup(-53938082);
                        ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                        index$iv2 = 0;
                        while (r93.hasNext()) {
                            int index$iv12 = index$iv2 + 1;
                            if (index$iv2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            QuickEntry e10 = (QuickEntry) item$iv2;
                            int j5 = index$iv2;
                            EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j5, e10, $composer$iv2, 0);
                            index$iv2 = index$iv12;
                            constructor4 = constructor4;
                            materialized$iv$iv2 = materialized$iv$iv2;
                            measurePolicy$iv6 = measurePolicy$iv6;
                            $composer3 = $composer3;
                        }
                        Composer $composer117 = $composer3;
                        $composer$iv2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer117.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer117);
                        ComposerKt.sourceInformationMarkerEnd($composer117);
                        ComposerKt.sourceInformationMarkerEnd($composer117);
                        ComposerKt.sourceInformationMarkerEnd($composer117);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv4;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                    ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                    int i1117 = ((0 >> 6) & 112) | 6;
                    $composer4 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                    $composer4.startReplaceGroup(-53947217);
                    ComposerKt.sourceInformation($composer4, "*490@20829L13");
                    $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                    index$iv = 0;
                    while (r131.hasNext()) {
                        int index$iv13 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e11 = (QuickEntry) item$iv;
                        int i1118 = index$iv;
                        Composer $composer118 = $composer4;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i1118, e11, $composer118, 0);
                        str = str;
                        str2 = str2;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        index$iv = index$iv13;
                        verticalArrangement$iv = verticalArrangement$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        verticalAlignment$iv = verticalAlignment$iv;
                        function11 = function11;
                        measurePolicy$iv5 = measurePolicy$iv5;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        $changed$iv = $changed$iv;
                        $composer4 = $composer118;
                        materialized$iv$iv = materialized$iv$iv;
                        $composer2 = $composer2;
                        $composer3 = $composer3;
                    }
                    String str9 = str;
                    Composer $composer119 = $composer4;
                    Composer $composer1110 = $composer3;
                    $composer5 = $composer2;
                    $composer119.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer119);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer1110.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer1110);
                    ComposerKt.sourceInformationMarkerEnd($composer1110);
                    ComposerKt.sourceInformationMarkerEnd($composer1110);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                    Modifier modifier$iv14 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2457, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                    measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv14 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor4);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash14);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1119 = ($changed$iv$iv$iv14 >> 6) & 14;
                    $composer$iv2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str9);
                    ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                    int i11110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                    $composer$iv2.startReplaceGroup(-53938082);
                    ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                    index$iv2 = 0;
                    while (r93.hasNext()) {
                        int index$iv14 = index$iv2 + 1;
                        if (index$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e12 = (QuickEntry) item$iv2;
                        int j6 = index$iv2;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j6, e12, $composer$iv2, 0);
                        index$iv2 = index$iv14;
                        constructor4 = constructor4;
                        materialized$iv$iv2 = materialized$iv$iv2;
                        measurePolicy$iv6 = measurePolicy$iv6;
                        $composer3 = $composer3;
                    }
                    Composer $composer1111 = $composer3;
                    $composer$iv2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer1111.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer1111);
                    ComposerKt.sourceInformationMarkerEnd($composer1111);
                    ComposerKt.sourceInformationMarkerEnd($composer1111);
                    ComposerKt.sourceInformationMarkerEnd($composer1111);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endReplaceGroup();
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i11112 = ((6 >> 6) & 112) | 6;
                RowScope $this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2458 = RowScopeInstance.INSTANCE;
                $composer3 = $composer7;
                ComposerKt.sourceInformationMarkerStart($composer3, 1258504650, "C488@20705L185,493@20911L29,494@20961L229:EpaperHome.kt#xib241");
                Modifier modifier$iv15 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2458, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv15 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function12 = constructor3;
                    $composer3.createNode(function12);
                } else {
                    function12 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                str2 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo";
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                    ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                    int i11113 = ((0 >> 6) & 112) | 6;
                    $composer4 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                    $composer4.startReplaceGroup(-53947217);
                    ComposerKt.sourceInformation($composer4, "*490@20829L13");
                    $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                    index$iv = 0;
                    while (r131.hasNext()) {
                        int index$iv15 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e13 = (QuickEntry) item$iv;
                        int i11114 = index$iv;
                        Composer $composer1112 = $composer4;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i11114, e13, $composer1112, 0);
                        str = str;
                        str2 = str2;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        index$iv = index$iv15;
                        verticalArrangement$iv = verticalArrangement$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        verticalAlignment$iv = verticalAlignment$iv;
                        function11 = function11;
                        measurePolicy$iv5 = measurePolicy$iv5;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        $changed$iv = $changed$iv;
                        $composer4 = $composer1112;
                        materialized$iv$iv = materialized$iv$iv;
                        $composer2 = $composer2;
                        $composer3 = $composer3;
                    }
                    String str10 = str;
                    Composer $composer1113 = $composer4;
                    Composer $composer1114 = $composer3;
                    $composer5 = $composer2;
                    $composer1113.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer1113);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer1114.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer1114);
                    ComposerKt.sourceInformationMarkerEnd($composer1114);
                    ComposerKt.sourceInformationMarkerEnd($composer1114);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                    Modifier modifier$iv16 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2458, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                    measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv16 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                    materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv16);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor4);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash16);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11115 = ($changed$iv$iv$iv16 >> 6) & 14;
                    $composer$iv2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str10);
                    ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                    int i11116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                    $composer$iv2.startReplaceGroup(-53938082);
                    ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                    index$iv2 = 0;
                    while (r93.hasNext()) {
                        int index$iv16 = index$iv2 + 1;
                        if (index$iv2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QuickEntry e14 = (QuickEntry) item$iv2;
                        int j7 = index$iv2;
                        EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j7, e14, $composer$iv2, 0);
                        index$iv2 = index$iv16;
                        constructor4 = constructor4;
                        materialized$iv$iv2 = materialized$iv$iv2;
                        measurePolicy$iv6 = measurePolicy$iv6;
                        $composer3 = $composer3;
                    }
                    Composer $composer1115 = $composer3;
                    $composer$iv2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer1115.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer1115);
                    ComposerKt.sourceInformationMarkerEnd($composer1115);
                    ComposerKt.sourceInformationMarkerEnd($composer1115);
                    ComposerKt.sourceInformationMarkerEnd($composer1115);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endReplaceGroup();
                } else {
                    measurePolicy$iv5 = measurePolicy$iv4;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384862393, str);
                ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                int i11117 = ((0 >> 6) & 112) | 6;
                $composer4 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer4, -1672380061, "C:EpaperHome.kt#xib241");
                $composer4.startReplaceGroup(-53947217);
                ComposerKt.sourceInformation($composer4, "*490@20829L13");
                $this$forEachIndexed$iv = CollectionsKt.take(list, half);
                index$iv = 0;
                while (r131.hasNext()) {
                    int index$iv17 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    QuickEntry e15 = (QuickEntry) item$iv;
                    int i11118 = index$iv;
                    Composer $composer1116 = $composer4;
                    EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, i11118, e15, $composer1116, 0);
                    str = str;
                    str2 = str2;
                    measurePolicy$iv3 = measurePolicy$iv3;
                    index$iv = index$iv17;
                    verticalArrangement$iv = verticalArrangement$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv;
                    verticalAlignment$iv = verticalAlignment$iv;
                    function11 = function11;
                    measurePolicy$iv5 = measurePolicy$iv5;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                    $changed$iv = $changed$iv;
                    $composer4 = $composer1116;
                    materialized$iv$iv = materialized$iv$iv;
                    $composer2 = $composer2;
                    $composer3 = $composer3;
                }
                String str11 = str;
                Composer $composer1117 = $composer4;
                Composer $composer1118 = $composer3;
                $composer5 = $composer2;
                $composer1117.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer1117);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer1118.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer1118);
                ComposerKt.sourceInformationMarkerEnd($composer1118);
                ComposerKt.sourceInformationMarkerEnd($composer1118);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer3, 6);
                Modifier modifier$iv17 = RowScope.weight$default($this$EpaperAppsBlock_u24lambda_u2467_u24lambda_u2456_u24lambda_u2458, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str2);
                measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv17 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor4);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash17);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i11119 = ($changed$iv$iv$iv17 >> 6) & 14;
                $composer$iv2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -384862393, str11);
                ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                int i111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1672124745, "C:EpaperHome.kt#xib241");
                $composer$iv2.startReplaceGroup(-53938082);
                ComposerKt.sourceInformation($composer$iv2, "*497@21118L20");
                index$iv2 = 0;
                while (r93.hasNext()) {
                    int index$iv18 = index$iv2 + 1;
                    if (index$iv2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    QuickEntry e16 = (QuickEntry) item$iv2;
                    int j8 = index$iv2;
                    EpaperAppsBlock$NameRow(setEmptySet, list, dragKey$delegate, dragTopLeft$delegate, dragIndex$delegate, rowHPx, gapPx, listWidthPx$delegate2, shownState, swapState, context, openFolder$delegate, mutableState, onAppMenu, onFolderMenu, unpinTarget$delegate, deleteTarget$delegate3, dragList$delegate, dragStartIndex$delegate, half + j8, e16, $composer$iv2, 0);
                    index$iv2 = index$iv18;
                    constructor4 = constructor4;
                    materialized$iv$iv2 = materialized$iv$iv2;
                    measurePolicy$iv6 = measurePolicy$iv6;
                    $composer3 = $composer3;
                }
                Composer $composer1119 = $composer3;
                $composer$iv2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer1119.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer1119);
                ComposerKt.sourceInformationMarkerEnd($composer1119);
                ComposerKt.sourceInformationMarkerEnd($composer1119);
                ComposerKt.sourceInformationMarkerEnd($composer1119);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endReplaceGroup();
            }
            ef = EpaperAppsBlock$lambda$7(openFolder$delegate);
            $composer6 = $composer5;
            $composer6.startReplaceGroup(830099841);
            ComposerKt.sourceInformation($composer6, "*506@21346L21,507@21397L99,504@21277L233");
            if (ef == null) {
                str3 = "CC(remember):EpaperHome.kt#9igjgp";
                function13 = onAppMenu;
            } else {
                $composer6.startReplaceGroup(-1652781782);
                str3 = r3;
                ComposerKt.sourceInformation($composer6, str3);
                it$iv = $composer6.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    openFolder$delegate2 = openFolder$delegate;
                    value$iv12 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$61$lambda$58$lambda$57(openFolder$delegate2);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv12);
                } else {
                    openFolder$delegate2 = openFolder$delegate;
                    value$iv12 = it$iv;
                }
                Function0 function17 = (Function0) value$iv12;
                $composer6.endReplaceGroup();
                $composer6.startReplaceGroup(-1652780072);
                ComposerKt.sourceInformation($composer6, str3);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv18 = $composer6.rememberedValue();
                if (invalid$iv) {
                    function13 = onAppMenu;
                    value$iv13 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$61$lambda$60$lambda$59(function13, openFolder$delegate2, (AppEntry) obj);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv13);
                } else {
                    function13 = onAppMenu;
                    value$iv13 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$61$lambda$60$lambda$59(function13, openFolder$delegate2, (AppEntry) obj);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv13);
                }
                $composer6.endReplaceGroup();
                NowHomeKt.FolderPopup(ef, function17, (Function1) value$iv13, $composer6, 48);
                Unit unit9 = Unit.INSTANCE;
                Unit unit10 = Unit.INSTANCE;
            }
            $composer6.endReplaceGroup();
            se = EpaperAppsBlock$lambda$10(mutableState);
            $composer6.startReplaceGroup(830108952);
            ComposerKt.sourceInformation($composer6, "*516@21628L18,517@21676L96,514@21562L224");
            if (se == null) {
                $composer6.startReplaceGroup(-1652772761);
                ComposerKt.sourceInformation($composer6, str3);
                it$iv2 = $composer6.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    openSet$delegate = mutableState;
                    value$iv14 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$66$lambda$63$lambda$62(openSet$delegate);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv14);
                } else {
                    openSet$delegate = mutableState;
                    value$iv14 = it$iv2;
                }
                Function0 function18 = (Function0) value$iv14;
                $composer6.endReplaceGroup();
                $composer6.startReplaceGroup(-1652771147);
                ComposerKt.sourceInformation($composer6, str3);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z4;
                Object it$iv19 = $composer6.rememberedValue();
                if (invalid$iv2) {
                    value$iv15 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$66$lambda$65$lambda$64(function13, openSet$delegate, (AppEntry) obj);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv15);
                } else {
                    value$iv15 = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EpaperHomeKt.EpaperAppsBlock$lambda$67$lambda$66$lambda$65$lambda$64(function13, openSet$delegate, (AppEntry) obj);
                        }
                    };
                    $composer6.updateRememberedValue(value$iv15);
                }
                $composer6.endReplaceGroup();
                NowHomeKt.SetPopup(se, function18, (Function1) value$iv15, $composer6, 48);
                Unit unit11 = Unit.INSTANCE;
                Unit unit12 = Unit.INSTANCE;
            }
            $composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer6);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function14;
            set2 = setEmptySet;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer7.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super WebShortcut, Unit> function19 = function6;
            final Function1<? super Integer, Unit> function20 = function7;
            final Function1<? super List<String>, Unit> function21 = function5;
            final Set<String> set3 = set2;
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EpaperHomeKt.EpaperAppsBlock$lambda$68(entries, onAppMenu, onFolderMenu, function19, function20, function21, set3, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final QuickEntry.FolderE EpaperAppsBlock$lambda$7(MutableState<QuickEntry.FolderE> mutableState) {
        MutableState<QuickEntry.FolderE> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final QuickEntry.SetE EpaperAppsBlock$lambda$10(MutableState<QuickEntry.SetE> mutableState) {
        MutableState<QuickEntry.SetE> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final WebShortcut EpaperAppsBlock$lambda$13(MutableState<WebShortcut> mutableState) {
        MutableState<WebShortcut> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final QuickEntry.SetE EpaperAppsBlock$lambda$16(MutableState<QuickEntry.SetE> mutableState) {
        MutableState<QuickEntry.SetE> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$20$lambda$19$lambda$18(MutableState $unpinTarget$delegate) {
        $unpinTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$23$lambda$22$lambda$21(MutableState $deleteTarget$delegate) {
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<QuickEntry> EpaperAppsBlock$lambda$25(MutableState<List<QuickEntry>> mutableState) {
        MutableState<List<QuickEntry>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EpaperAppsBlock$lambda$28(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int EpaperAppsBlock$lambda$31(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperAppsBlock$lambda$32(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int EpaperAppsBlock$lambda$34(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperAppsBlock$lambda$35(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long EpaperAppsBlock$lambda$37(MutableState<Offset> mutableState) {
        MutableState<Offset> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperAppsBlock$lambda$38(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m3588boximpl(j));
    }

    private static final int EpaperAppsBlock$lambda$40(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    private static final void EpaperAppsBlock$lambda$41(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EpaperAppsBlock$colWPx(float gapPx, MutableState<Integer> mutableState) {
        return RangesKt.coerceAtLeast((EpaperAppsBlock$lambda$40(mutableState) - gapPx) / 2.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long EpaperAppsBlock$slotTopLeft(float rowHPx, float gapPx, MutableState<Integer> mutableState, int index, int size) {
        int half = (size + 1) / 2;
        if (index < half) {
            return OffsetKt.Offset(0.0f, index * rowHPx);
        }
        return OffsetKt.Offset(EpaperAppsBlock$colWPx(gapPx, mutableState) + gapPx, (index - half) * rowHPx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int EpaperAppsBlock$indexAt(float gapPx, float rowHPx, MutableState<Integer> mutableState, long center, int size) {
        int half = (size + 1) / 2;
        int col = Offset.m3599getXimpl(center) < EpaperAppsBlock$colWPx(gapPx, mutableState) + (gapPx / 2.0f) ? 0 : 1;
        int row = (int) (Offset.m3600getYimpl(center) / rowHPx);
        if (col == 0) {
            return RangesKt.coerceIn(row, 0, half - 1);
        }
        return RangesKt.coerceIn(half + row, half, size - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperAppsBlock$entryTap(Context context, MutableState<QuickEntry.FolderE> mutableState, MutableState<QuickEntry.SetE> mutableState2, QuickEntry e) {
        if (e instanceof QuickEntry.AppE) {
            LaunchHelper.launch$default(LaunchHelper.INSTANCE, context, ((QuickEntry.AppE) e).getApp().getPkg(), null, 4, null);
            return;
        }
        if (!(e instanceof QuickEntry.ScE)) {
            if (!(e instanceof QuickEntry.FolderE)) {
                if (!(e instanceof QuickEntry.SetE)) {
                    throw new NoWhenBranchMatchedException();
                }
                mutableState2.setValue((QuickEntry.SetE) e);
                return;
            }
            mutableState.setValue((QuickEntry.FolderE) e);
            return;
        }
        ShortcutsKt.launchShortcut(context, ((QuickEntry.ScE) e).getSc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperAppsBlock$entryLong(Function1<? super AppEntry, Unit> function1, Function1<? super QuickFolder, Unit> function2, MutableState<WebShortcut> mutableState, MutableState<QuickEntry.SetE> mutableState2, QuickEntry e) {
        if (!(e instanceof QuickEntry.AppE)) {
            if (!(e instanceof QuickEntry.ScE)) {
                if (!(e instanceof QuickEntry.FolderE)) {
                    if (!(e instanceof QuickEntry.SetE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutableState2.setValue((QuickEntry.SetE) e);
                    return;
                }
                function2.invoke(((QuickEntry.FolderE) e).getFolder());
                return;
            }
            mutableState.setValue(((QuickEntry.ScE) e).getSc());
            return;
        }
        function1.invoke(((QuickEntry.AppE) e).getApp());
    }

    private static final Function2<PointerInputScope, Continuation<? super Unit>, Object> EpaperAppsBlock$rowGesture(State<? extends List<? extends QuickEntry>> state, float rowHPx, State<? extends Function1<? super List<String>, Unit>> state2, float gapPx, MutableState<Integer> mutableState, Context context, MutableState<QuickEntry.FolderE> mutableState2, MutableState<QuickEntry.SetE> mutableState3, Function1<? super AppEntry, Unit> function1, Function1<? super QuickFolder, Unit> function2, MutableState<WebShortcut> mutableState4, MutableState<QuickEntry.SetE> mutableState5, MutableState<List<QuickEntry>> mutableState6, MutableState<String> mutableState7, MutableState<Integer> mutableState8, MutableState<Integer> mutableState9, MutableState<Offset> mutableState10, int index) {
        return new EpaperHomeKt$EpaperAppsBlock$rowGesture$1(state, index, rowHPx, state2, gapPx, mutableState, context, mutableState2, mutableState3, function1, function2, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, null);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0305  */
    /* JADX WARN: Code duplicated, block: B:86:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:90:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x0434  */
    /* JADX WARN: Code duplicated, block: B:94:0x04ed  */
    private static final void EpaperAppsBlock$NameRow(Set<String> set, List<? extends QuickEntry> list, MutableState<String> mutableState, MutableState<Offset> mutableState2, MutableState<Integer> mutableState3, float rowHPx, float gapPx, MutableState<Integer> mutableState4, State<? extends List<? extends QuickEntry>> state, State<? extends Function1<? super List<String>, Unit>> state2, Context context, MutableState<QuickEntry.FolderE> mutableState5, MutableState<QuickEntry.SetE> mutableState6, Function1<? super AppEntry, Unit> function1, Function1<? super QuickFolder, Unit> function2, MutableState<WebShortcut> mutableState7, MutableState<QuickEntry.SetE> mutableState8, MutableState<List<QuickEntry>> mutableState9, MutableState<Integer> mutableState10, int index, QuickEntry e, Composer $composer, int $changed) {
        String name;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        TextStyle textStyle;
        $composer.startReplaceGroup(-377793086);
        ComposerKt.sourceInformation($composer, "C(NameRow)P(1)421@18091L167,418@17961L1554:EpaperHome.kt#xib241");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-377793086, $changed, -1, "com.qnaiv.folddesktop.EpaperAppsBlock.NameRow (EpaperHome.kt:402)");
        }
        if (e instanceof QuickEntry.AppE) {
            name = ((QuickEntry.AppE) e).getApp().getLabel();
        } else if (e instanceof QuickEntry.ScE) {
            name = ((QuickEntry.ScE) e).getSc().getLabel();
        } else if (e instanceof QuickEntry.FolderE) {
            name = ((QuickEntry.FolderE) e).getFolder().getName();
        } else {
            if (!(e instanceof QuickEntry.SetE)) {
                throw new NoWhenBranchMatchedException();
            }
            name = NowHomeKt.setGridLabel(((QuickEntry.SetE) e).getSet(), ((QuickEntry.SetE) e).getApps());
        }
        boolean capped = (e instanceof QuickEntry.AppE) && set.contains(((QuickEntry.AppE) e).getApp().getPkg());
        boolean isDragged = EpaperAppsBlock$lambda$28(mutableState) != null && Intrinsics.areEqual(FoldersKt.orderKey(e), EpaperAppsBlock$lambda$28(mutableState));
        final long dragOff = isDragged ? Offset.m3603minusMKHz9U(EpaperAppsBlock$lambda$37(mutableState2), EpaperAppsBlock$slotTopLeft(rowHPx, gapPx, mutableState4, EpaperAppsBlock$lambda$31(mutableState3), list.size())) : Offset.INSTANCE.m3615getZeroF1C5BW0();
        Ledger ledger = Ledger.INSTANCE;
        long fg = isDragged ? ledger.m7128getPaper0d7_KjU() : ledger.m7123getInk0d7_KjU();
        Modifier modifierZIndex = ZIndexModifierKt.zIndex(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(32)), isDragged ? 1.0f : 0.0f);
        $composer.startReplaceGroup(1614584415);
        ComposerKt.sourceInformation($composer, "CC(remember):EpaperHome.kt#9igjgp");
        boolean invalid$iv = $composer.changed(dragOff);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EpaperHomeKt.EpaperAppsBlock$NameRow$lambda$46$lambda$45(dragOff, (Density) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        $composer.endReplaceGroup();
        Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(BackgroundKt.m236backgroundbw27NRU$default(androidx.compose.foundation.layout.OffsetKt.offset(modifierZIndex, (Function1) value$iv), isDragged ? Ledger.INSTANCE.m7123getInk0d7_KjU() : Color.INSTANCE.m3875getTransparent0d7_KjU(), null, 2, null), Unit.INSTANCE, EpaperAppsBlock$rowGesture(state, rowHPx, state2, gapPx, mutableState4, context, mutableState5, mutableState6, function1, function2, mutableState7, mutableState8, mutableState9, mutableState, mutableState3, mutableState10, mutableState2, index));
        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenterStart();
        ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv = (48 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(constructor2);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            localMap$iv$iv = localMap$iv$iv2;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1784679717, "C434@18528L977:EpaperHome.kt#xib241");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            int $changed$iv = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $changed$iv);
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 380792912, "C446@19080L411:EpaperHome.kt#xib241");
            $composer.startReplaceGroup(843567207);
            ComposerKt.sourceInformation($composer, "440@18881L115,444@19017L28");
            if (e instanceof QuickEntry.FolderE) {
                NowHomeKt.m7310FolderBadgeiJQMabo(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(21)), fg, $composer, 6, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(7)), $composer, 6);
            }
            $composer.endReplaceGroup();
            long sp = TextUnitKt.getSp(17);
            FontWeight bold = FontWeight.INSTANCE.getBold();
            int iM6238getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8();
            if (capped) {
                textStyle = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16773119, (DefaultConstructorMarker) null);
            } else {
                textStyle = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, ViewCompat.MEASURED_SIZE_MASK, (DefaultConstructorMarker) null);
            }
            TextKt.m2373Text4IGK_g(name, (Modifier) null, fg, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6238getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, $composer, 199680, 3120, 55250);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
        }
        localMap$iv$iv = localMap$iv$iv2;
        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i5 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        int i6 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1784679717, "C434@18528L977:EpaperHome.kt#xib241");
        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
        Modifier modifier$iv3 = Modifier.INSTANCE;
        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
        int $changed$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, $changed$iv2);
        int $changed$iv$iv3 = (384 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
        constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor;
            $composer.createNode(function0);
        } else {
            function0 = constructor;
            $composer.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
        }
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        int i8 = ((384 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 380792912, "C446@19080L411:EpaperHome.kt#xib241");
        $composer.startReplaceGroup(843567207);
        ComposerKt.sourceInformation($composer, "440@18881L115,444@19017L28");
        if (e instanceof QuickEntry.FolderE) {
            NowHomeKt.m7310FolderBadgeiJQMabo(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(21)), fg, $composer, 6, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(7)), $composer, 6);
        }
        $composer.endReplaceGroup();
        long sp2 = TextUnitKt.getSp(17);
        FontWeight bold2 = FontWeight.INSTANCE.getBold();
        int iM6238getEllipsisgIe3tQ9 = TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8();
        if (capped) {
            textStyle = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16773119, (DefaultConstructorMarker) null);
        } else {
            textStyle = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, ViewCompat.MEASURED_SIZE_MASK, (DefaultConstructorMarker) null);
        }
        TextKt.m2373Text4IGK_g(name, (Modifier) null, fg, sp2, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6238getEllipsisgIe3tQ9, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, $composer, 199680, 3120, 55250);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset EpaperAppsBlock$NameRow$lambda$46$lambda$45(long $dragOff, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m6418boximpl(IntOffsetKt.IntOffset(MathKt.roundToInt(Offset.m3599getXimpl($dragOff)), MathKt.roundToInt(Offset.m3600getYimpl($dragOff))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$67$lambda$56$lambda$50$lambda$49(MutableState $listWidthPx$delegate, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EpaperAppsBlock$lambda$41($listWidthPx$delegate, IntSize.m6469getWidthimpl(it.mo5183getSizeYbymL2g()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$67$lambda$61$lambda$58$lambda$57(MutableState $openFolder$delegate) {
        $openFolder$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$67$lambda$61$lambda$60$lambda$59(Function1 $onAppMenu, MutableState $openFolder$delegate, AppEntry app) {
        Intrinsics.checkNotNullParameter(app, "app");
        $openFolder$delegate.setValue(null);
        $onAppMenu.invoke(app);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$67$lambda$66$lambda$63$lambda$62(MutableState $openSet$delegate) {
        $openSet$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperAppsBlock$lambda$67$lambda$66$lambda$65$lambda$64(Function1 $onAppMenu, MutableState $openSet$delegate, AppEntry app) {
        Intrinsics.checkNotNullParameter(app, "app");
        $openSet$delegate.setValue(null);
        $onAppMenu.invoke(app);
        return Unit.INSTANCE;
    }

    public static final void EpaperPairBlock(final HomeData d, Modifier modifier, boolean fill, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        boolean fill2;
        Object value$iv;
        Object value$iv2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(d, "d");
        Composer $composer2 = $composer.startRestartGroup(-30188755);
        ComposerKt.sourceInformation($composer2, "C(EpaperPairBlock)P(!1,2)557@23193L7,558@23219L50,571@23789L7,572@23821L30,574@23957L3065,574@23913L3109:EpaperHome.kt#xib241");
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
            z = fill;
        } else if (($changed & 384) == 0) {
            z = fill;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = fill;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            fill2 = z;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            fill2 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-30188755, $dirty2, -1, "com.qnaiv.folddesktop.EpaperPairBlock (EpaperHome.kt:556)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1507291521);
            ComposerKt.sourceInformation($composer2, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = AppWidgetManager.getInstance(context);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            AppWidgetManager manager = (AppWidgetManager) value$iv;
            $composer2.endReplaceGroup();
            Iterable $this$mapNotNull$iv = CollectionsKt.listOf((Object[]) new Boolean[]{true, false});
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                boolean it = ((Boolean) element$iv$iv$iv).booleanValue();
                String strEpaperPairBlock$resolve = EpaperPairBlock$resolve(manager, it);
                if (strEpaperPairBlock$resolve != null) {
                    destination$iv$iv.add(strEpaperPairBlock$resolve);
                }
            }
            List visible = (List) destination$iv$iv;
            if (visible.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier5 = modifier4;
                    final boolean z2 = fill2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EpaperHomeKt.EpaperPairBlock$lambda$71(d, modifier5, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume2;
            $composer2.startReplaceGroup(1507310765);
            ComposerKt.sourceInformation($composer2, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState weekHeightPx$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            boolean weekOverNews = Intrinsics.areEqual(visible, CollectionsKt.listOf((Object[]) new String[]{"week", "news"}));
            Modifier modifier6 = modifier4;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(1370378755, true, new AnonymousClass2(weekOverNews, density, weekHeightPx$delegate, visible, d, fill2), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier7 = modifier3;
            final boolean z3 = fill2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EpaperHomeKt.EpaperPairBlock$lambda$75(d, modifier7, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String EpaperPairBlock$resolve(AppWidgetManager manager, boolean left) {
        HomeBlocks homeBlocks = HomeBlocks.INSTANCE;
        String cell = NowHomeKt.pairCellVisible(left ? homeBlocks.getPairLeft() : homeBlocks.getPairRight());
        if (cell == null) {
            return null;
        }
        Integer numCellWidgetId = HomeBlocks.INSTANCE.cellWidgetId(cell);
        if (numCellWidgetId == null) {
            return cell;
        }
        int wid = numCellWidgetId.intValue();
        boolean z = false;
        try {
            if (manager.getAppWidgetInfo(wid) != null) {
                z = true;
            }
        } catch (Throwable th) {
        }
        if (z) {
            return cell;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int EpaperPairBlock$lambda$73(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperPairBlock$lambda$74(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.EpaperHomeKt$EpaperPairBlock$2, reason: invalid class name */
    /* JADX INFO: compiled from: EpaperHome.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ HomeData $d;
        final /* synthetic */ Density $density;
        final /* synthetic */ boolean $fill;
        final /* synthetic */ List<String> $visible;
        final /* synthetic */ MutableState<Integer> $weekHeightPx$delegate;
        final /* synthetic */ boolean $weekOverNews;

        AnonymousClass2(boolean z, Density density, MutableState<Integer> mutableState, List<String> list, HomeData homeData, boolean z2) {
            this.$weekOverNews = z;
            this.$density = density;
            this.$weekHeightPx$delegate = mutableState;
            this.$visible = list;
            this.$d = homeData;
            this.$fill = z2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Dp dpM6297boximpl;
            Function0<ComposeUiNode> function0;
            int $changed2;
            String str;
            String str2;
            Modifier modifierWeight$default;
            Object value$iv;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C590@24652L2364:EpaperHome.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1370378755, $dirty, -1, "com.qnaiv.folddesktop.EpaperPairBlock.<anonymous> (EpaperHome.kt:582)");
                }
                if (this.$weekOverNews && EpaperHomeKt.EpaperPairBlock$lambda$73(this.$weekHeightPx$delegate) > 0 && !Dp.m6304equalsimpl0(BoxWithConstraints.mo589getMaxHeightD9Ej5fM(), Dp.INSTANCE.m6318getInfinityD9Ej5fM())) {
                    Density $this$invoke_u24lambda_u240 = this.$density;
                    float weekDp = $this$invoke_u24lambda_u240.mo370toDpu2uoSUM(EpaperHomeKt.EpaperPairBlock$lambda$73(this.$weekHeightPx$delegate));
                    float arg0$iv = BoxWithConstraints.mo589getMaxHeightD9Ej5fM();
                    float arg0$iv2 = Dp.m6299constructorimpl(arg0$iv - weekDp);
                    float other$iv = Dp.m6299constructorimpl(30);
                    dpM6297boximpl = Dp.m6297boximpl(Dp.m6299constructorimpl(arg0$iv2 - other$iv));
                    float it = dpM6297boximpl.m6313unboximpl();
                    if (!(Dp.m6298compareTo0680j_4(it, EpaperHomeKt.EpaperNewsRowHeight) >= 0)) {
                        dpM6297boximpl = null;
                    }
                } else {
                    dpM6297boximpl = null;
                }
                Dp newsBudget = dpM6297boximpl;
                Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(16), 0.0f, 2, null);
                List<String> list = this.$visible;
                HomeData homeData = this.$d;
                boolean z = this.$fill;
                final MutableState<Integer> mutableState = this.$weekHeightPx$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                String str3 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int $changed3 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u246 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1315681394, "C:EpaperHome.kt#xib241");
                $composer.startReplaceGroup(373200909);
                String str5 = "";
                ComposerKt.sourceInformation($composer, "");
                List<String> $this$forEachIndexed$iv = list;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    String cell = (String) item$iv;
                    int i3 = index$iv;
                    int i4 = i2;
                    $composer.startReplaceGroup(373201139);
                    ComposerKt.sourceInformation($composer, str5);
                    String str6 = str5;
                    if (i3 <= 0) {
                        $changed2 = $changed3;
                    } else {
                        $changed2 = $changed3;
                        String prev = list.get(i3 - 1);
                        if ((Intrinsics.areEqual(prev, "week") && Intrinsics.areEqual(cell, "news")) || (Intrinsics.areEqual(prev, "news") && Intrinsics.areEqual(cell, "week"))) {
                            $composer.startReplaceGroup(521981411);
                            ComposerKt.sourceInformation($composer, "605@25489L30,606@25544L149,610@25718L30");
                            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(13)), $composer, 6);
                            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(40)), Dp.m6299constructorimpl(4)), Ledger.INSTANCE.m7123getInk0d7_KjU(), null, 2, null), $composer, 0);
                            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(13)), $composer, 6);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(522284808);
                            ComposerKt.sourceInformation($composer, "612@25802L30");
                            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), $composer, 6);
                            $composer.endReplaceGroup();
                        }
                    }
                    $composer.endReplaceGroup();
                    if (Intrinsics.areEqual(cell, "week")) {
                        $composer.startReplaceGroup(1125231721);
                        ComposerKt.sourceInformation($composer, "617@25993L85,616@25934L189");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        $composer.startReplaceGroup(1125233505);
                        ComposerKt.sourceInformation($composer, "CC(remember):EpaperHome.kt#9igjgp");
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$EpaperPairBlock$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return EpaperHomeKt.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$3$lambda$2(mutableState, (LayoutCoordinates) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv2 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) value$iv);
                        ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str3);
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        str = str3;
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -692256719, str4);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor2;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer.useNode();
                        }
                        str2 = str4;
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -64709946, "C620@26103L18:EpaperHome.kt#xib241");
                        EpaperHomeKt.EpaperWeekBlock(homeData, $composer, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                    } else {
                        str = str3;
                        str2 = str4;
                        if (Intrinsics.areEqual(cell, "news")) {
                            $composer.startReplaceGroup(1125239395);
                            ComposerKt.sourceInformation($composer, "621@26162L567");
                            if (newsBudget != null && z) {
                                modifierWeight$default = SizeKt.m712height3ABfNKs(Modifier.INSTANCE, newsBudget.m6313unboximpl());
                            } else if (newsBudget != null) {
                                modifierWeight$default = SizeKt.m714heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, ((Dp) ComparisonsKt.minOf(Dp.m6297boximpl(Dp.m6299constructorimpl(340)), newsBudget)).m6313unboximpl(), 1, null);
                            } else {
                                modifierWeight$default = z ? ColumnScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null) : SizeKt.m714heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(340), 1, null);
                            }
                            EpaperHomeKt.EpaperNewsBlock(homeData, modifierWeight$default, $composer, 0, 0);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(523263230);
                            ComposerKt.sourceInformation($composer, "637@26895L31");
                            Integer wid = HomeBlocks.INSTANCE.cellWidgetId(cell);
                            if (wid != null) {
                                WidgetsKt.WidgetBlock(wid.intValue(), 340, null, $composer, 48, 4);
                            }
                            $composer.endReplaceGroup();
                        }
                    }
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    i2 = i4;
                    str5 = str6;
                    $changed3 = $changed2;
                    list = list;
                    measurePolicy$iv = measurePolicy$iv;
                    str3 = str;
                    str4 = str2;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$3$lambda$2(MutableState $weekHeightPx$delegate, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EpaperHomeKt.EpaperPairBlock$lambda$74($weekHeightPx$delegate, IntSize.m6468getHeightimpl(it.mo5183getSizeYbymL2g()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:111:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0508  */
    /* JADX WARN: Code duplicated, block: B:98:0x0514  */
    /* JADX WARN: Code duplicated, block: B:99:0x051a  */
    public static final void EpaperWeekBlock(final HomeData d, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Function0<ComposeUiNode> function0;
        Object value$iv3;
        Function0<ComposeUiNode> function1;
        String str;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String strFmtClock;
        Composer $composer2 = $composer.startRestartGroup(-1744735666);
        ComposerKt.sourceInformation($composer2, "C(EpaperWeekBlock)652@27317L7,653@27342L51,654@27411L51,658@27585L2269:EpaperHome.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(d) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1744735666, $dirty, -1, "com.qnaiv.folddesktop.EpaperWeekBlock (EpaperHome.kt:651)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(352724616);
            String str2 = "CC(remember):EpaperHome.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new SimpleDateFormat("E", Locale.JAPANESE);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            SimpleDateFormat dowFmt = (SimpleDateFormat) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(352726824);
            ComposerKt.sourceInformation($composer2, "CC(remember):EpaperHome.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new SimpleDateFormat("d", Locale.JAPANESE);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            SimpleDateFormat dayFmt = (SimpleDateFormat) value$iv2;
            $composer2.endReplaceGroup();
            Iterable $this$filter$iv = d.getEvents();
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                CalEvent it2 = (CalEvent) element$iv$iv;
                int $dirty2 = $dirty;
                Iterable $this$filter$iv2 = $this$filter$iv;
                if (it2.getStartMs() >= NowHomeKt.dayStartMs$default(0, 1, null) && it2.getStartMs() < NowHomeKt.dayStartMs(7)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $dirty = $dirty2;
                $this$filter$iv = $this$filter$iv2;
            }
            List week = CollectionsKt.take((List) destination$iv$iv, 4);
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            String str3 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            String str4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor2;
                $composer2.createNode(function0);
            } else {
                function0 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            int i2 = 0;
            String str6 = "C87@4365L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1235961602, "C:EpaperHome.kt#xib241");
            if (week.isEmpty()) {
                $composer2.startReplaceGroup(1235921611);
                ComposerKt.sourceInformation($composer2, "660@27661L267");
                TextKt.m2373Text4IGK_g(d.getCalGranted() ? "今週の予定はありません" : "カレンダーを許可すると出ます", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(6), 1, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199728, 0, 131024);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1236266238);
                ComposerKt.sourceInformation($composer2, "*673@28196L33,670@28062L1762");
                List $this$forEachIndexed$iv = week;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final CalEvent e = (CalEvent) item$iv;
                    List week2 = week;
                    $composer2.startReplaceGroup(39879613);
                    ComposerKt.sourceInformation($composer2, "669@28015L30");
                    if (index$iv > 0) {
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(14)), $composer2, 6);
                    }
                    $composer2.endReplaceGroup();
                    int i4 = i2;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer2.startReplaceGroup(704372660);
                    ComposerKt.sourceInformation($composer2, str2);
                    boolean invalid$iv = $composer2.changedInstance(context) | $composer2.changed(e);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EpaperHomeKt.EpaperWeekBlock$lambda$84$lambda$83$lambda$80$lambda$79(context, e);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer2.endReplaceGroup();
                    Context context2 = context;
                    Modifier modifier$iv2 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m272combinedClickablecJG_KMw(modifierFillMaxWidth$default, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : null, (47 & 32) != 0 ? null : null, (Function0) value$iv3), 0.0f, Dp.m6299constructorimpl(2), 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, str3);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                    int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    String str7 = str2;
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str5);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function1 = constructor3;
                        $composer2.createNode(function1);
                    } else {
                        function1 = constructor3;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str = str3;
                    } else {
                        str = str3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -384862393, str6);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        String str8 = str6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1769503549, "C677@28346L1149,701@29516L290:EpaperHome.kt#xib241");
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        String str9 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str5);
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
                        String str10 = str5;
                        $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 779706521, "C678@28424L353,686@28802L226,691@29053L29,692@29107L366:EpaperHome.kt#xib241");
                        String str11 = dayFmt.format(new Date(e.getStartMs()));
                        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                        TextKt.m2373Text4IGK_g(str11, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null), $composer2, 199680, 1572864, 65490);
                        TextKt.m2373Text4IGK_g("（" + dowFmt.format(new Date(e.getStartMs())) + "）", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                        if (e.getAllDay()) {
                            strFmtClock = "終日";
                        } else {
                            strFmtClock = FocusUiKt.fmtClock(e.getStartMs());
                        }
                        TextKt.m2373Text4IGK_g(strFmtClock, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null), $composer2, 199680, 1572864, 65490);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.m2373Text4IGK_g(e.getTitle(), PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(2), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199728, 3120, 120784);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        context = context2;
                        index$iv = index$iv2;
                        week = week2;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        i2 = i4;
                        materialized$iv$iv = materialized$iv$iv;
                        str2 = str7;
                        str3 = str;
                        str6 = str8;
                        str4 = str9;
                        str5 = str10;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384862393, str6);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    String str12 = str6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1769503549, "C677@28346L1149,701@29516L290:EpaperHome.kt#xib241");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier$iv4 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv4 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    String str13 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str5);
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
                    String str14 = str5;
                    $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i12 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 779706521, "C678@28424L353,686@28802L226,691@29053L29,692@29107L366:EpaperHome.kt#xib241");
                    String str15 = dayFmt.format(new Date(e.getStartMs()));
                    Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                    TextKt.m2373Text4IGK_g(str15, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null), $composer2, 199680, 1572864, 65490);
                    TextKt.m2373Text4IGK_g("（" + dowFmt.format(new Date(e.getStartMs())) + "）", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                    if (e.getAllDay()) {
                        strFmtClock = "終日";
                    } else {
                        strFmtClock = FocusUiKt.fmtClock(e.getStartMs());
                    }
                    TextKt.m2373Text4IGK_g(strFmtClock, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null), $composer2, 199680, 1572864, 65490);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.m2373Text4IGK_g(e.getTitle(), PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(2), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199728, 3120, 120784);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    context = context2;
                    index$iv = index$iv2;
                    week = week2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                    i2 = i4;
                    materialized$iv$iv = materialized$iv$iv;
                    str2 = str7;
                    str3 = str;
                    str6 = str12;
                    str4 = str13;
                    str5 = str14;
                }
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EpaperHomeKt.EpaperWeekBlock$lambda$85(d, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperWeekBlock$lambda$84$lambda$83$lambda$80$lambda$79(Context $context, CalEvent $e) {
        NowHomeKt.openCalendarEvent($context, $e);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EpaperNewsBlock(final HomeData d, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1238390792);
        ComposerKt.sourceInformation($composer2, "C(EpaperNewsBlock)725@30381L7,729@30494L21,727@30426L917:EpaperHome.kt#xib241");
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
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1238390792, $dirty, -1, "com.qnaiv.folddesktop.EpaperNewsBlock (EpaperHome.kt:724)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            if (d.getNews().isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EpaperHomeKt.EpaperNewsBlock$lambda$86(d, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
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
            int i4 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1207393674, "C:EpaperHome.kt#xib241");
            $composer2.startReplaceGroup(-2039261303);
            ComposerKt.sourceInformation($composer2, "*738@30910L356,733@30643L684");
            Iterable $this$forEachIndexed$iv = CollectionsKt.take(d.getNews(), 15);
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final NewsItem item = (NewsItem) item$iv;
                int i6 = index$iv;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                $composer2.startReplaceGroup(-2039260770);
                ComposerKt.sourceInformation($composer2, "732@30600L30");
                if (i6 > 0) {
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                String title = item.getTitle();
                long jM7123getInk0d7_KjU = Ledger.INSTANCE.m7123getInk0d7_KjU();
                long sp = TextUnitKt.getSp(15);
                FontWeight bold = FontWeight.INSTANCE.getBold();
                int iM6238getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceGroup(-1492406920);
                ComposerKt.sourceInformation($composer2, "CC(remember):EpaperHome.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(context) | $composer2.changed(item);
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpaperHomeKt.EpaperNewsBlock$lambda$90$lambda$89$lambda$88$lambda$87(context, item);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                TextKt.m2373Text4IGK_g(title, PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m272combinedClickablecJG_KMw(companion, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : null, (47 & 32) != 0 ? null : null, (Function0) value$iv), 0.0f, Dp.m6299constructorimpl(3), 1, null), jM7123getInk0d7_KjU, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6238getEllipsisgIe3tQ8, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3120, 120784);
                context = context;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                materialized$iv$iv = materialized$iv$iv;
                i4 = i4;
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
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.EpaperHomeKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EpaperHomeKt.EpaperNewsBlock$lambda$91(d, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EpaperNewsBlock$lambda$90$lambda$89$lambda$88$lambda$87(Context $context, NewsItem $item) {
        try {
            $context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse($item.getLink())).addFlags(268435456));
        } catch (Throwable th) {
        }
        return Unit.INSTANCE;
    }
}
