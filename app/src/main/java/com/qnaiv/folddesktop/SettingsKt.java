package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u001f\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a5\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\f\u001aE\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a3\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001d\u001a7\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010#\u001a+\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010'\u001aE\u0010(\u001a\u00020\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010+\u001a-\u0010,\u001a\u00020\u00012\b\u0010-\u001a\u0004\u0018\u00010*2\u0006\u0010&\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010.\u001a(\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u00032\u0006\u00101\u001a\u00020\t2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u001aQ\u00103\u001a\u00020\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u00104\u001a-\u00105\u001a\u00020\u00012\b\u00106\u001a\u0004\u0018\u00010\u00142\u0006\u0010&\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u00107¨\u00068²\u0006\n\u00109\u001a\u00020:X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\tX\u008a\u008e\u0002²\u0006\u0010\u0010I\u001a\b\u0012\u0004\u0012\u00020*0\u0013X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\tX\u008a\u008e\u0002²\u0006\u0010\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010N\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010O\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"SettingsSection", "", "title", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "SettingsRow", "label", "value", "alert", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "IconShapeChip", "Landroidx/compose/foundation/layout/RowScope;", "kind", "Lcom/qnaiv/folddesktop/IconShape;", "selected", "samples", "", "Lcom/qnaiv/folddesktop/AppEntry;", "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;Lcom/qnaiv/folddesktop/IconShape;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SettingsMenuChip", "SettingsMenuRow", "sub", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SettingsScreen", "activity", "Lcom/qnaiv/folddesktop/MainActivity;", "(Lcom/qnaiv/folddesktop/MainActivity;Landroidx/compose/runtime/Composer;I)V", "ThemeDialog", "onSelect", "Lkotlin/Function1;", "Lcom/qnaiv/folddesktop/ColorTheme;", "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ThemeRow", "theme", "checked", "(Lcom/qnaiv/folddesktop/ColorTheme;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IconPackDialog", "packs", "Lcom/qnaiv/folddesktop/IconPackInfo;", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IconPackRow", "pack", "(Lcom/qnaiv/folddesktop/IconPackInfo;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "edgeSwipeLabel", "raw", "right", HomeBlocks.APPS, "EdgeSwipeAppDialog", "(Ljava/util/List;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EdgeSwipeAppRow", "app", "(Lcom/qnaiv/folddesktop/AppEntry;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "refresh", "", "dockMode", "updateAuto", "dockOn", "triggerSize", "iconPack", "labelsOn", "homeAppsOn", "homeWeekOn", "homeNewsOn", "homeFocusOn", "homeMapOn", "homeWidgetsOn", "iconShape", "iconFrame", "packList", "showPackDialog", "showThemeDialog", "appList", "edgeRight", "edgeLeft", "edgePickRight", "showInfoEditor", "syncOn", "syncTokenSet", "showSyncTokenDialog", "showSyncRepoDialog", "showSyncNameDialog", "page", "tokenText", "repoText", "nameText"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SettingsKt {

    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IconShape.values().length];
            try {
                iArr[IconShape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[IconShape.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[IconShape.ROUNDED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EdgeSwipeAppDialog$lambda$253(List list, boolean z, String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        EdgeSwipeAppDialog(list, z, str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EdgeSwipeAppRow$lambda$257(AppEntry appEntry, boolean z, Function0 function0, int i, Composer composer, int i2) {
        EdgeSwipeAppRow(appEntry, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconPackDialog$lambda$245(List list, String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        IconPackDialog(list, str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconPackRow$lambda$249(IconPackInfo iconPackInfo, boolean z, Function0 function0, int i, Composer composer, int i2) {
        IconPackRow(iconPackInfo, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconShapeChip$lambda$10(RowScope rowScope, String str, IconShape iconShape, boolean z, List list, Function0 function0, int i, Composer composer, int i2) {
        IconShapeChip(rowScope, str, iconShape, z, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsMenuChip$lambda$14(String str, int i, Composer composer, int i2) {
        SettingsMenuChip(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsMenuRow$lambda$19(String str, String str2, String str3, Function0 function0, int i, Composer composer, int i2) {
        SettingsMenuRow(str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsRow$lambda$4(String str, String str2, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        SettingsRow(str, str2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$237(MainActivity mainActivity, int i, Composer composer, int i2) {
        SettingsScreen(mainActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSection$lambda$0(String str, int i, Composer composer, int i2) {
        SettingsSection(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeDialog$lambda$238(String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ThemeDialog(str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeRow$lambda$244(ColorTheme colorTheme, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ThemeRow(colorTheme, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void SettingsSection(final String title, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1153260329);
        ComposerKt.sourceInformation($composer3, "C(SettingsSection)54@2408L192:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1153260329, $dirty2, -1, "com.qnaiv.folddesktop.SettingsSection (Settings.kt:53)");
            }
            $composer2 = $composer3;
            TextKt.m2373Text4IGK_g(title, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(16), 0.0f, Dp.m6299constructorimpl(8), 5, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1.2d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 12782640, 0, 130896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.SettingsSection$lambda$0(title, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SettingsRow(final String label, final String value, boolean alert, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        Object value$iv;
        boolean alert2;
        Composer $composer2 = $composer.startRestartGroup(-2094786247);
        ComposerKt.sourceInformation($composer2, "C(SettingsRow)P(1,3)74@3103L13,71@2972L612,88@3589L29:Settings.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = alert;
        } else if (($changed & 384) == 0) {
            z = alert;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = alert;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            alert2 = z;
        } else {
            boolean alert3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2094786247, $dirty2, -1, "com.qnaiv.folddesktop.SettingsRow (Settings.kt:70)");
            }
            Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
            $composer2.startReplaceGroup(-156989689);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 7168) == 2048;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.SettingsRow$lambda$2$lambda$1(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierM235backgroundbw27NRU, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(14), Dp.m6299constructorimpl(13));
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$SettingsRow_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 194029312, "C78@3248L95,80@3352L226:Settings.kt#xib241");
            TextKt.m2373Text4IGK_g(label, RowScope.weight$default($this$SettingsRow_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072, 0, 131056);
            Ledger ledger = Ledger.INSTANCE;
            TextKt.m2373Text4IGK_g(value, (Modifier) null, alert3 ? ledger.m7112getChipNotifLine0d7_KjU() : ledger.m7136getSub0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, alert3 ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3072, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            alert2 = alert3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = alert2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.SettingsRow$lambda$4(label, value, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsRow$lambda$2$lambda$1(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void IconShapeChip(final RowScope $this$IconShapeChip, final String label, final IconShape kind, final boolean selected, final List<AppEntry> list, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Modifier.Companion companionM247borderxT4_qwU;
        Object value$iv;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2 = $composer.startRestartGroup(160364919);
        ComposerKt.sourceInformation($composer2, "C(IconShapeChip)P(1!1,4,3)112@4362L13,104@4051L1403:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed($this$IconShapeChip) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(kind) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(selected) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(160364919, $dirty2, -1, "com.qnaiv.folddesktop.IconShapeChip (Settings.kt:103)");
            }
            Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(RowScope.weight$default($this$IconShapeChip, Modifier.INSTANCE, 1.0f, false, 2, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
            if (selected) {
                companionM247borderxT4_qwU = BorderKt.m247borderxT4_qwU(Modifier.INSTANCE, Dp.m6299constructorimpl((float) 1.5d), Ledger.INSTANCE.m7099getAccent0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
            } else {
                companionM247borderxT4_qwU = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifierM235backgroundbw27NRU.then(companionM247borderxT4_qwU);
            $composer2.startReplaceGroup(665522372);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = (458752 & $dirty2) == 131072;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.IconShapeChip$lambda$6$lambda$5(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierThen, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(10), 1, null);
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -298871216, "C116@4491L691,134@5191L29,135@5229L219:Settings.kt#xib241");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -430957941, "C:Settings.kt#xib241");
            if (list.isEmpty()) {
                $composer2.startReplaceGroup(-430946937);
                ComposerKt.sourceInformation($composer2, "118@4602L198");
                BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), Ledger.INSTANCE.m7120getHair0d7_KjU(), IconStyle.INSTANCE.m7082shapeOf3ABfNKs(kind, Dp.m6299constructorimpl(28))), $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-430709043);
                ComposerKt.sourceInformation($composer2, "*126@4919L221");
                Iterable $this$forEach$iv = CollectionsKt.take(list, 2);
                int $i$f$forEach = 0;
                for (Iterator it = $this$forEach$iv.iterator(); it.hasNext(); it = it) {
                    Object element$iv = it.next();
                    AppEntry app = (AppEntry) element$iv;
                    ImageKt.m292Image5hnEew(app.getImage(), null, ClipKt.clip(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), IconStyle.INSTANCE.m7082shapeOf3ABfNKs(kind, Dp.m6299constructorimpl(28))), null, null, 0.0f, null, 0, $composer2, 48, 248);
                    $this$forEach$iv = $this$forEach$iv;
                    $i$f$forEach = $i$f$forEach;
                }
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(6)), $composer2, 6);
            Ledger ledger = Ledger.INSTANCE;
            TextKt.m2373Text4IGK_g(label, (Modifier) null, selected ? ledger.m7099getAccent0d7_KjU() : ledger.m7136getSub0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, selected ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3072, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.IconShapeChip$lambda$10($this$IconShapeChip, label, kind, selected, list, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconShapeChip$lambda$6$lambda$5(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    private static final void SettingsMenuChip(final String kind, Composer $composer, final int $changed) {
        Pair pair;
        Composer $composer2 = $composer.startRestartGroup(-853140287);
        ComposerKt.sourceInformation($composer2, "C(SettingsMenuChip)158@6084L3929:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(kind) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-853140287, $dirty, -1, "com.qnaiv.folddesktop.SettingsMenuChip (Settings.kt:151)");
            }
            switch (kind) {
                case "update":
                    pair = TuplesKt.to(Color.m3830boximpl(Ledger.INSTANCE.m7135getSetChipUpdateBg0d7_KjU()), Color.m3830boximpl(Ledger.INSTANCE.m7114getChipPhotoLine0d7_KjU()));
                    break;
                case "focus":
                    pair = TuplesKt.to(Color.m3830boximpl(Ledger.INSTANCE.m7133getSetChipFocusBg0d7_KjU()), Color.m3830boximpl(Ledger.INSTANCE.m7112getChipNotifLine0d7_KjU()));
                    break;
                case "perms":
                    pair = TuplesKt.to(Color.m3830boximpl(Ledger.INSTANCE.m7134getSetChipPermBg0d7_KjU()), Color.m3830boximpl(Ledger.INSTANCE.m7106getChipEventLine0d7_KjU()));
                    break;
                default:
                    pair = TuplesKt.to(Color.m3830boximpl(Ledger.INSTANCE.m7132getSetChipDisplayBg0d7_KjU()), Color.m3830boximpl(Ledger.INSTANCE.m7108getChipMoveLine0d7_KjU()));
                    break;
            }
            long bg = ((Color) pair.component1()).m3850unboximpl();
            final long line = ((Color) pair.component2()).m3850unboximpl();
            Modifier modifier$iv = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(46)), bg, RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 431158684, "C163@6263L3744,163@6234L3773:Settings.kt#xib241");
            Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(25));
            $composer2.startReplaceGroup(-1648658742);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | $composer2.changed(line);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda63
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsKt.SettingsMenuChip$lambda$13$lambda$12$lambda$11(kind, line, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM726size3ABfNKs, (Function1) value$iv, $composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.SettingsMenuChip$lambda$14(kind, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x017e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Unit SettingsMenuChip$lambda$13$lambda$12$lambda$11(String $kind, long $line, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float sw = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 1.7d));
        float cx = Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) / 2.0f;
        float cy = Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) / 2.0f;
        float d = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(1));
        Stroke stroke = new Stroke(sw, 0.0f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), StrokeJoin.INSTANCE.m4205getRoundLxFBmk8(), null, 18, null);
        switch ($kind.hashCode()) {
            case -838846263:
                if ($kind.equals("update")) {
                    DrawScope.m4375drawArcyD3GUKo$default(Canvas, $line, 15.0f, 300.0f, false, OffsetKt.Offset(cx - (d * 7.5f), cy - (7.5f * d)), androidx.compose.ui.geometry.SizeKt.Size(d * 15.0f, 15.0f * d), 0.0f, stroke, null, 0, 832, null);
                    long tip = OffsetKt.Offset(cx + (d * 5.3f), cy - (5.3f * d));
                    DrawScope.m4382drawLineNGM6Ib0$default(Canvas, $line, tip, OffsetKt.Offset(Offset.m3599getXimpl(tip) - (d * 4.1f), Offset.m3600getYimpl(tip) - (d * 0.7f)), sw, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    DrawScope.m4382drawLineNGM6Ib0$default(Canvas, $line, tip, OffsetKt.Offset(Offset.m3599getXimpl(tip) - (0.7f * d), Offset.m3600getYimpl(tip) - (4.1f * d)), sw, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                } else {
                    Path p = AndroidPath_androidKt.Path();
                    p.moveTo(cx - (d * 9.5f), cy);
                    p.cubicTo(cx - (d * 5.0f), cy - (d * 6.5f), cx + (d * 5.0f), cy - (d * 6.5f), cx + (d * 9.5f), cy);
                    p.cubicTo(cx + (d * 5.0f), cy + (d * 6.5f), cx - (5.0f * d), cy + (6.5f * d), cx - (9.5f * d), cy);
                    p.close();
                    DrawScope.m4386drawPathLG529CI$default(Canvas, p, $line, 0.0f, stroke, null, 0, 52, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 3.2f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                }
                break;
            case 97604824:
                if ($kind.equals(HomeBlocks.FOCUS)) {
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 8.0f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 3.6f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 1.1f, OffsetKt.Offset(cx, cy), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                } else {
                    Path p2 = AndroidPath_androidKt.Path();
                    p2.moveTo(cx - (d * 9.5f), cy);
                    p2.cubicTo(cx - (d * 5.0f), cy - (d * 6.5f), cx + (d * 5.0f), cy - (d * 6.5f), cx + (d * 9.5f), cy);
                    p2.cubicTo(cx + (d * 5.0f), cy + (d * 6.5f), cx - (5.0f * d), cy + (6.5f * d), cx - (9.5f * d), cy);
                    p2.close();
                    DrawScope.m4386drawPathLG529CI$default(Canvas, p2, $line, 0.0f, stroke, null, 0, 52, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 3.2f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                }
                break;
            case 106556291:
                if ($kind.equals("perms")) {
                    Path p3 = AndroidPath_androidKt.Path();
                    p3.moveTo(cx, cy - (8.5f * d));
                    p3.lineTo((d * 6.8f) + cx, cy - (d * 5.8f));
                    p3.lineTo((d * 6.8f) + cx, (d * 0.5f) + cy);
                    p3.cubicTo(cx + (d * 6.8f), cy + (d * 5.5f), cx + (d * 3.6f), cy + (d * 8.0f), cx, cy + (9.5f * d));
                    p3.cubicTo(cx - (d * 3.6f), cy + (8.0f * d), cx - (d * 6.8f), cy + (5.5f * d), cx - (d * 6.8f), cy + (0.5f * d));
                    p3.lineTo(cx - (6.8f * d), cy - (5.8f * d));
                    p3.close();
                    DrawScope.m4386drawPathLG529CI$default(Canvas, p3, $line, 0.0f, stroke, null, 0, 52, null);
                    Path c = AndroidPath_androidKt.Path();
                    c.moveTo(cx - (3.4f * d), (0.2f * d) + cy);
                    c.lineTo(cx - (1.1f * d), (2.6f * d) + cy);
                    c.lineTo(cx + (3.6f * d), cy - (2.2f * d));
                    DrawScope.m4386drawPathLG529CI$default(Canvas, c, $line, 0.0f, stroke, null, 0, 52, null);
                } else {
                    Path p4 = AndroidPath_androidKt.Path();
                    p4.moveTo(cx - (d * 9.5f), cy);
                    p4.cubicTo(cx - (d * 5.0f), cy - (d * 6.5f), cx + (d * 5.0f), cy - (d * 6.5f), cx + (d * 9.5f), cy);
                    p4.cubicTo(cx + (d * 5.0f), cy + (d * 6.5f), cx - (5.0f * d), cy + (6.5f * d), cx - (9.5f * d), cy);
                    p4.close();
                    DrawScope.m4386drawPathLG529CI$default(Canvas, p4, $line, 0.0f, stroke, null, 0, 52, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 3.2f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                }
                break;
            default:
                Path p5 = AndroidPath_androidKt.Path();
                p5.moveTo(cx - (d * 9.5f), cy);
                p5.cubicTo(cx - (d * 5.0f), cy - (d * 6.5f), cx + (d * 5.0f), cy - (d * 6.5f), cx + (d * 9.5f), cy);
                p5.cubicTo(cx + (d * 5.0f), cy + (d * 6.5f), cx - (5.0f * d), cy + (6.5f * d), cx - (9.5f * d), cy);
                p5.close();
                DrawScope.m4386drawPathLG529CI$default(Canvas, p5, $line, 0.0f, stroke, null, 0, 52, null);
                DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, $line, d * 3.2f, OffsetKt.Offset(cx, cy), 0.0f, stroke, null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0464  */
    private static final void SettingsMenuRow(final String kind, final String title, final String sub, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Arrangement.Horizontal horizontalArrangement$iv;
        Composer $composer2 = $composer.startRestartGroup(134448703);
        ComposerKt.sourceInformation($composer2, "C(SettingsMenuRow)P(!1,3,2)270@10409L13,267@10278L738,288@11021L30:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(kind) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(sub) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(134448703, $dirty2, -1, "com.qnaiv.folddesktop.SettingsMenuRow (Settings.kt:266)");
            }
            Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(14)));
            $composer2.startReplaceGroup(352433704);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 7168) == 2048;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda61
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.SettingsMenuRow$lambda$16$lambda$15(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierM235backgroundbw27NRU, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(14), Dp.m6299constructorimpl(13));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            RowScope $this$SettingsMenuRow_u24lambda_u2418 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1322976449, "C274@10554L22,275@10585L29,276@10623L328,286@10960L50:Settings.kt#xib241");
            SettingsMenuChip(kind, $composer2, $dirty2 & 14);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(13)), $composer2, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$SettingsMenuRow_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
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
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                horizontalArrangement$iv = horizontalArrangement$iv2;
            } else {
                horizontalArrangement$iv = horizontalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1019174410, "C277@10665L125,281@10803L138:Settings.kt#xib241");
                TextKt.m2373Text4IGK_g(title, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 199680, 0, 131026);
                TextKt.m2373Text4IGK_g(sub, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(3), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 6) & 14) | 3120, 0, 131056);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.m2373Text4IGK_g("›", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1019174410, "C277@10665L125,281@10803L138:Settings.kt#xib241");
            TextKt.m2373Text4IGK_g(title, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 199680, 0, 131026);
            TextKt.m2373Text4IGK_g(sub, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(3), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 6) & 14) | 3120, 0, 131056);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.m2373Text4IGK_g("›", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda62
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.SettingsMenuRow$lambda$19(kind, title, sub, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsMenuRow$lambda$16$lambda$15(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:229:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:652:0x22b0 A[PHI: r2 r9 r11 r12 r13 r29 r38 r61 r63 r64 r65 r164 r165
  0x22b0: PHI (r2v59 'page$delegate' androidx.compose.runtime.MutableState) = 
  (r2v58 'page$delegate' androidx.compose.runtime.MutableState)
  (r2v60 'page$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r9v12 'edgePickRight$delegate' androidx.compose.runtime.MutableState) = 
  (r9v11 'edgePickRight$delegate' androidx.compose.runtime.MutableState)
  (r9v13 'edgePickRight$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r11v11 'iconShape$delegate' androidx.compose.runtime.MutableState) = 
  (r11v10 'iconShape$delegate' androidx.compose.runtime.MutableState)
  (r11v12 'iconShape$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r12v22 'context' android.content.Context) = (r12v21 'context' android.content.Context), (r12v23 'context' android.content.Context) binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r13v20 'showInfoEditor$delegate' androidx.compose.runtime.MutableState) = 
  (r13v18 'showInfoEditor$delegate' androidx.compose.runtime.MutableState)
  (r13v22 'showInfoEditor$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r29v5 'homeWeekOn$delegate' androidx.compose.runtime.MutableState) = 
  (r29v4 'homeWeekOn$delegate' androidx.compose.runtime.MutableState)
  (r29v6 'homeWeekOn$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r38v5 'labelsOn$delegate' androidx.compose.runtime.MutableState) = 
  (r38v4 'labelsOn$delegate' androidx.compose.runtime.MutableState)
  (r38v6 'labelsOn$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r61v6 'dockOn$delegate' androidx.compose.runtime.MutableState) = 
  (r61v5 'dockOn$delegate' androidx.compose.runtime.MutableState)
  (r61v7 'dockOn$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r63v7 'labelsOn$delegate' androidx.compose.runtime.MutableState) = 
  (r63v6 'labelsOn$delegate' androidx.compose.runtime.MutableState)
  (r63v8 'labelsOn$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r64v7 'showPackDialog$delegate' androidx.compose.runtime.MutableState) = 
  (r64v6 'showPackDialog$delegate' androidx.compose.runtime.MutableState)
  (r64v8 'showPackDialog$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r65v6 'showThemeDialog$delegate' androidx.compose.runtime.MutableState) = 
  (r65v5 'showThemeDialog$delegate' androidx.compose.runtime.MutableState)
  (r65v7 'showThemeDialog$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r164v3 '$dirty' int) = (r164v2 '$dirty' int), (r164v4 '$dirty' int) binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]
  0x22b0: PHI (r165v7 'page$delegate' androidx.compose.runtime.MutableState) = 
  (r165v6 'page$delegate' androidx.compose.runtime.MutableState)
  (r165v8 'page$delegate' androidx.compose.runtime.MutableState)
 binds: [B:651:0x22ae, B:600:0x20e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:754:0x2822  */
    /* JADX WARN: Code duplicated, block: B:756:0x283a  */
    /* JADX WARN: Code duplicated, block: B:757:0x283c  */
    /* JADX WARN: Code duplicated, block: B:760:0x2847  */
    /* JADX WARN: Code duplicated, block: B:763:0x2852  */
    /* JADX WARN: Code duplicated, block: B:764:0x2858  */
    /* JADX WARN: Code duplicated, block: B:768:0x288e  */
    /* JADX WARN: Code duplicated, block: B:769:0x289c  */
    /* JADX WARN: Code duplicated, block: B:771:0x28aa  */
    /* JADX WARN: Code duplicated, block: B:774:0x28c4  */
    /* JADX WARN: Code duplicated, block: B:776:0x28e2  */
    /* JADX WARN: Code duplicated, block: B:780:0x28f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:784:0x2935  */
    /* JADX WARN: Code duplicated, block: B:785:0x2943  */
    /* JADX WARN: Code duplicated, block: B:787:0x297d  */
    /* JADX WARN: Code duplicated, block: B:790:0x29b7  */
    /* JADX WARN: Code duplicated, block: B:791:0x29be  */
    /* JADX WARN: Code duplicated, block: B:793:0x29cb  */
    /* JADX WARN: Code duplicated, block: B:794:0x29d0  */
    /* JADX WARN: Code duplicated, block: B:797:0x29f2  */
    /* JADX WARN: Code duplicated, block: B:801:0x29fd  */
    /* JADX WARN: Code duplicated, block: B:804:0x2a3a  */
    /* JADX WARN: Code duplicated, block: B:805:0x2a48  */
    /* JADX WARN: Code duplicated, block: B:809:0x2a77  */
    /* JADX WARN: Code duplicated, block: B:811:0x2a91  */
    /* JADX WARN: Code duplicated, block: B:812:0x2aa4  */
    /* JADX WARN: Code duplicated, block: B:815:0x2ad1  */
    /* JADX WARN: Code duplicated, block: B:816:0x2add  */
    /* JADX WARN: Code duplicated, block: B:818:0x2b71  */
    /* JADX WARN: Code duplicated, block: B:821:0x2ba8  */
    /* JADX WARN: Code duplicated, block: B:823:0x2bc4  */
    /* JADX WARN: Code duplicated, block: B:824:0x2bd7  */
    /* JADX WARN: Code duplicated, block: B:827:0x2c02  */
    /* JADX WARN: Code duplicated, block: B:828:0x2c10  */
    /* JADX WARN: Code duplicated, block: B:830:0x2c7c  */
    /* JADX WARN: Code duplicated, block: B:833:0x2c98  */
    /* JADX WARN: Code duplicated, block: B:835:0x2cb4  */
    /* JADX WARN: Code duplicated, block: B:836:0x2cc7  */
    /* JADX WARN: Code duplicated, block: B:839:0x2cf0  */
    /* JADX WARN: Code duplicated, block: B:840:0x2cfe  */
    /* JADX WARN: Code duplicated, block: B:842:0x2d69  */
    /* JADX WARN: Code duplicated, block: B:845:0x2d78  */
    /* JADX WARN: Code duplicated, block: B:847:0x2d96  */
    /* JADX WARN: Code duplicated, block: B:848:0x2da3  */
    /* JADX WARN: Code duplicated, block: B:851:0x2dc2  */
    /* JADX WARN: Code duplicated, block: B:855:0x2dcd  */
    /* JADX WARN: Code duplicated, block: B:858:0x2df9  */
    /* JADX WARN: Code duplicated, block: B:859:0x2e0b  */
    /* JADX WARN: Code duplicated, block: B:861:0x2e1f  */
    /* JADX WARN: Code duplicated, block: B:864:0x2e2d  */
    public static final void SettingsScreen(final MainActivity activity, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Object value$iv10;
        Object value$iv11;
        Object value$iv12;
        Object value$iv13;
        Object value$iv14;
        SettingsKt$SettingsScreen$6$1 value$iv15;
        SettingsKt$SettingsScreen$7$1 value$iv16;
        Object value$iv17;
        String pageTitle;
        Object value$iv18;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        final MainActivity mainActivity;
        int $dirty;
        MutableState showPackDialog$delegate;
        final MutableState edgePickRight$delegate;
        final MutableState iconShape$delegate;
        final MutableState labelsOn$delegate;
        MutableState showThemeDialog$delegate;
        final MutableState dockOn$delegate;
        final Context context;
        MutableState page$delegate;
        final MutableState labelsOn$delegate2;
        final MutableState page$delegate2;
        MutableState homeWeekOn$delegate;
        Object value$iv19;
        Object value$iv20;
        final MutableState showSyncNameDialog$delegate;
        Object value$iv21;
        Object value$iv22;
        Object value$iv23;
        Object value$iv24;
        Object value$iv25;
        MutableState showInfoEditor$delegate;
        Object value$iv26;
        Object value$iv27;
        Object value$iv28;
        final MutableState showSyncRepoDialog$delegate;
        Object value$iv29;
        Object value$iv30;
        String syncStatus;
        Object value$iv31;
        Object value$iv32;
        Object value$iv33;
        Object value$iv34;
        Object value$iv35;
        Object value$iv36;
        final MutableState dockMode$delegate;
        Object element$iv;
        String strSettingsScreen$lambda$41;
        String label;
        final MutableState dockOn$delegate2;
        Object value$iv37;
        Object value$iv38;
        final MutableState labelsOn$delegate3;
        Object value$iv39;
        Object value$iv40;
        Object value$iv41;
        Object value$iv42;
        Object value$iv43;
        final MutableState homeMapOn$delegate;
        Function0<ComposeUiNode> function2;
        Object value$iv44;
        Object value$iv45;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Object value$iv46;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        String str;
        Object value$iv47;
        Object value$iv48;
        final MutableState showInfoEditor$delegate2;
        Object value$iv49;
        MutableState iconFrame$delegate;
        final MutableState edgePickRight$delegate2;
        Boolean boolSettingsScreen$lambda$91;
        final boolean right;
        String strSettingsScreen$lambda$88;
        boolean invalid$iv;
        Object value$iv50;
        Object it$iv;
        Object value$iv51;
        Composer $composer2;
        boolean z;
        Composer $composer3;
        Composer $composer4;
        String str2;
        Composer $composer5;
        Composer $composer6;
        String str3;
        Composer $composer7;
        Object it$iv2;
        Object value$iv52;
        boolean invalid$iv2;
        Object value$iv53;
        Object it$iv3;
        Object value$iv54;
        Object it$iv4;
        Object value$iv55;
        Object it$iv5;
        final MutableState showSyncNameDialog$delegate2;
        Object value$iv56;
        Object it$iv6;
        Object value$iv57;
        Object it$iv7;
        final MutableState showSyncRepoDialog$delegate2;
        Object value$iv58;
        Object it$iv8;
        Object value$iv59;
        Object it$iv9;
        Object value$iv60;
        boolean invalid$iv3;
        Object value$iv61;
        final MutableState iconPack$delegate;
        final MutableState showThemeDialog$delegate2;
        Object value$iv62;
        boolean z2;
        boolean invalid$iv4;
        Object it$iv10;
        Object value$iv63;
        Object it$iv11;
        Object value$iv64;
        Object value$iv65;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Composer $composer8 = $composer.startRestartGroup(1320609495);
        ComposerKt.sourceInformation($composer8, "C(SettingsScreen)293@11143L7,294@11167L27,295@11214L30,298@11416L7,299@11461L281,299@11428L314,307@11764L87,310@11874L75,313@11968L76,318@12174L120,323@12315L79,329@12555L44,330@12620L51,331@12694L49,332@12766L49,333@12838L49,334@12911L50,335@12983L48,336@13057L64,343@13323L42,344@13387L44,345@13453L44,346@13518L72,349@13617L34,350@13679L34,356@13980L68,359@14070L82,362@14173L81,365@14280L55,371@14513L34,376@14750L43,377@14812L67,380@14904L78,383@15014L34,384@15079L34,385@15144L34,386@15204L213,386@15183L234,394@15443L146,394@15422L167,399@15625L198,399@15594L229,406@15846L177,418@16313L34,426@16565L85,426@16537L113,442@17052L21,439@16874L15182,1074@38861L60,1079@39013L63,1082@39100L272,1077@38930L452:Settings.kt#xib241");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer8.changed(activity) ? 4 : 2;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 3) != 2 || !$composer8.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1320609495, $dirty3, -1, "com.qnaiv.folddesktop.SettingsScreen (Settings.kt:292)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer8, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer8.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            Context context2 = (Context) objConsume;
            $composer8.startReplaceGroup(1312315815);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv12 = $composer8.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Prefs(context2);
                $composer8.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv12;
            }
            Prefs prefs = (Prefs) value$iv;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312317322);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv13 = $composer8.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer8.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv13;
            }
            final MutableState refresh$delegate = (MutableState) value$iv2;
            $composer8.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer8, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer8.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            $composer8.startReplaceGroup(1312325477);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv5 = $composer8.changedInstance(lifecycleOwner);
            Object it$iv14 = $composer8.rememberedValue();
            if (invalid$iv5 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsKt.SettingsScreen$lambda$27$lambda$26(lifecycleOwner, refresh$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer8.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv14;
            }
            $composer8.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv3, $composer8, 0);
            $composer8.startReplaceGroup(1312334979);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv15 = $composer8.rememberedValue();
            if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                String string = prefs.getString("dock_mode", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
                if (string == null) {
                    string = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
                $composer8.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv15;
            }
            MutableState dockMode$delegate2 = (MutableState) value$iv4;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312338487);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv16 = $composer8.rememberedValue();
            if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBool("update_auto", true)), null, 2, null);
                $composer8.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv16;
            }
            final MutableState updateAuto$delegate = (MutableState) value$iv5;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312341496);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv17 = $composer8.rememberedValue();
            if (it$iv17 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBool("overlayDock", false)), null, 2, null);
                $composer8.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv17;
            }
            final MutableState dockOn$delegate3 = (MutableState) value$iv6;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312348132);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv18 = $composer8.rememberedValue();
            if (it$iv18 == Composer.INSTANCE.getEmpty()) {
                String string2 = prefs.getString("trigger_size", "standard");
                if (string2 == null) {
                    string2 = "standard";
                }
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string2, null, 2, null);
                $composer8.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv18;
            }
            MutableState triggerSize$delegate = (MutableState) value$iv7;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312352603);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv19 = $composer8.rememberedValue();
            if (it$iv19 == Composer.INSTANCE.getEmpty()) {
                String string3 = prefs.getString(IconPack.PREF_KEY, "");
                if (string3 == null) {
                    string3 = "";
                }
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string3, null, 2, null);
                $composer8.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv19;
            }
            MutableState mutableState = (MutableState) value$iv8;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312360248);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            if ($composer8.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                HomeDisplay.INSTANCE.load(context2);
                Object value$iv66 = Unit.INSTANCE;
                $composer8.updateRememberedValue(value$iv66);
            }
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312362335);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv20 = $composer8.rememberedValue();
            if (it$iv20 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowLabels()), null, 2, null);
                $composer8.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv20;
            }
            MutableState page$delegate3 = (MutableState) value$iv9;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312364701);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv67 = $composer8.rememberedValue();
            if (value$iv67 == Composer.INSTANCE.getEmpty()) {
                value$iv67 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowApps()), null, 2, null);
                $composer8.updateRememberedValue(value$iv67);
            }
            MutableState mutableState2 = (MutableState) value$iv67;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312367005);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv68 = $composer8.rememberedValue();
            if (value$iv68 == Composer.INSTANCE.getEmpty()) {
                value$iv68 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowWeek()), null, 2, null);
                $composer8.updateRememberedValue(value$iv68);
            }
            MutableState mutableState3 = (MutableState) value$iv68;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312369309);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv69 = $composer8.rememberedValue();
            if (value$iv69 == Composer.INSTANCE.getEmpty()) {
                value$iv69 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowNews()), null, 2, null);
                $composer8.updateRememberedValue(value$iv69);
            }
            final MutableState homeNewsOn$delegate = (MutableState) value$iv69;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312371646);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv70 = $composer8.rememberedValue();
            if (value$iv70 == Composer.INSTANCE.getEmpty()) {
                value$iv70 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowFocus()), null, 2, null);
                $composer8.updateRememberedValue(value$iv70);
            }
            final MutableState homeFocusOn$delegate = (MutableState) value$iv70;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312373948);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv71 = $composer8.rememberedValue();
            if (value$iv71 == Composer.INSTANCE.getEmpty()) {
                value$iv71 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowMap()), null, 2, null);
                $composer8.updateRememberedValue(value$iv71);
            }
            final MutableState homeMapOn$delegate2 = (MutableState) value$iv71;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312376332);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv72 = $composer8.rememberedValue();
            if (value$iv72 == Composer.INSTANCE.getEmpty()) {
                value$iv72 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HomeDisplay.INSTANCE.getShowWidgets()), null, 2, null);
                $composer8.updateRememberedValue(value$iv72);
            }
            MutableState homeWidgetsOn$delegate = (MutableState) value$iv72;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312384822);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            if ($composer8.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                IconStyle.INSTANCE.load(context2);
                Object value$iv73 = Unit.INSTANCE;
                $composer8.updateRememberedValue(value$iv73);
            }
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312386872);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv74 = $composer8.rememberedValue();
            if (value$iv74 == Composer.INSTANCE.getEmpty()) {
                value$iv74 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IconStyle.INSTANCE.getShape(), null, 2, null);
                $composer8.updateRememberedValue(value$iv74);
            }
            MutableState mutableState4 = (MutableState) value$iv74;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312388984);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv75 = $composer8.rememberedValue();
            if (value$iv75 == Composer.INSTANCE.getEmpty()) {
                value$iv75 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(IconStyle.INSTANCE.getFrame()), null, 2, null);
                $composer8.updateRememberedValue(value$iv75);
            }
            MutableState mutableState5 = (MutableState) value$iv75;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312391092);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv76 = $composer8.rememberedValue();
            if (value$iv76 == Composer.INSTANCE.getEmpty()) {
                value$iv76 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer8.updateRememberedValue(value$iv76);
            }
            MutableState packList$delegate = (MutableState) value$iv76;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312394222);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv77 = $composer8.rememberedValue();
            if (value$iv77 == Composer.INSTANCE.getEmpty()) {
                value$iv77 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv77);
            }
            MutableState showPackDialog$delegate2 = (MutableState) value$iv77;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312396206);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv21 = $composer8.rememberedValue();
            if (it$iv21 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv21;
            }
            MutableState page$delegate4 = (MutableState) value$iv10;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312405872);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv78 = $composer8.rememberedValue();
            if (value$iv78 == Composer.INSTANCE.getEmpty()) {
                value$iv78 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer8.updateRememberedValue(value$iv78);
            }
            MutableState appList$delegate = (MutableState) value$iv78;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312408766);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv79 = $composer8.rememberedValue();
            if (value$iv79 == Composer.INSTANCE.getEmpty()) {
                value$iv79 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(prefs.getString("edge_swipe_right", null), null, 2, null);
                $composer8.updateRememberedValue(value$iv79);
            }
            final MutableState edgePickRight$delegate3 = (MutableState) value$iv79;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312412061);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv22 = $composer8.rememberedValue();
            if (it$iv22 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(prefs.getString("edge_swipe_left", null), null, 2, null);
                $composer8.updateRememberedValue(value$iv11);
            } else {
                value$iv11 = it$iv22;
            }
            final MutableState edgeLeft$delegate = (MutableState) value$iv11;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312415459);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv80 = $composer8.rememberedValue();
            if (value$iv80 == Composer.INSTANCE.getEmpty()) {
                value$iv80 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer8.updateRememberedValue(value$iv80);
            }
            MutableState mutableState6 = (MutableState) value$iv80;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312422894);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv23 = $composer8.rememberedValue();
            if (it$iv23 == Composer.INSTANCE.getEmpty()) {
                value$iv12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv12);
            } else {
                value$iv12 = it$iv23;
            }
            MutableState showInfoEditor$delegate3 = (MutableState) value$iv12;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312430487);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            if ($composer8.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                SyncStore.INSTANCE.prime(context2);
                Object value$iv81 = Unit.INSTANCE;
                $composer8.updateRememberedValue(value$iv81);
            }
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312432495);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv82 = $composer8.rememberedValue();
            if (value$iv82 == Composer.INSTANCE.getEmpty()) {
                value$iv82 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(SyncStore.INSTANCE.enabled(context2)), null, 2, null);
                $composer8.updateRememberedValue(value$iv82);
            }
            final MutableState syncOn$delegate = (MutableState) value$iv82;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312435450);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv24 = $composer8.rememberedValue();
            if (it$iv24 == Composer.INSTANCE.getEmpty()) {
                value$iv13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(!StringsKt.isBlank(SyncStore.INSTANCE.token(context2))), null, 2, null);
                $composer8.updateRememberedValue(value$iv13);
            } else {
                value$iv13 = it$iv24;
            }
            MutableState syncTokenSet$delegate = (MutableState) value$iv13;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312438926);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv83 = $composer8.rememberedValue();
            if (value$iv83 == Composer.INSTANCE.getEmpty()) {
                value$iv83 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv83);
            }
            MutableState page$delegate5 = (MutableState) value$iv83;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312441006);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv25 = $composer8.rememberedValue();
            if (it$iv25 == Composer.INSTANCE.getEmpty()) {
                value$iv14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv14);
            } else {
                value$iv14 = it$iv25;
            }
            final MutableState showSyncRepoDialog$delegate3 = (MutableState) value$iv14;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312443086);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv84 = $composer8.rememberedValue();
            if (value$iv84 == Composer.INSTANCE.getEmpty()) {
                value$iv84 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer8.updateRememberedValue(value$iv84);
            }
            MutableState showSyncNameDialog$delegate3 = (MutableState) value$iv84;
            $composer8.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer8.startReplaceGroup(1312445185);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv6 = $composer8.changedInstance(context2);
            MutableState showSyncNameDialog$delegate4 = showSyncNameDialog$delegate3;
            SettingsKt$SettingsScreen$5$1 value$iv85 = $composer8.rememberedValue();
            if (invalid$iv6 || value$iv85 == Composer.INSTANCE.getEmpty()) {
                value$iv85 = new SettingsKt$SettingsScreen$5$1(context2, appList$delegate, null);
                $composer8.updateRememberedValue(value$iv85);
            }
            $composer8.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv85, $composer8, 6);
            Unit unit2 = Unit.INSTANCE;
            $composer8.startReplaceGroup(1312452766);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv7 = $composer8.changedInstance(context2);
            Object it$iv26 = $composer8.rememberedValue();
            if (invalid$iv7 || it$iv26 == Composer.INSTANCE.getEmpty()) {
                value$iv15 = new SettingsKt$SettingsScreen$6$1(context2, packList$delegate, null);
                $composer8.updateRememberedValue(value$iv15);
            } else {
                value$iv15 = it$iv26;
            }
            $composer8.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv15, $composer8, 6);
            Boolean boolValueOf = Boolean.valueOf(SettingsScreen$lambda$76(showPackDialog$delegate2));
            $composer8.startReplaceGroup(1312458642);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv8 = $composer8.changedInstance(context2);
            Object it$iv27 = $composer8.rememberedValue();
            if (invalid$iv8 || it$iv27 == Composer.INSTANCE.getEmpty()) {
                value$iv16 = new SettingsKt$SettingsScreen$7$1(showPackDialog$delegate2, context2, packList$delegate, null);
                $composer8.updateRememberedValue(value$iv16);
            } else {
                value$iv16 = it$iv27;
            }
            $composer8.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv16, $composer8, 0);
            $composer8.startReplaceGroup(1312465693);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object it$iv28 = $composer8.rememberedValue();
            if (it$iv28 == Composer.INSTANCE.getEmpty()) {
                try {
                    try {
                        try {
                            value$iv17 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                            if (value$iv17 == null) {
                                value$iv17 = r4;
                            }
                        } catch (Throwable th) {
                            value$iv17 = r4;
                        }
                    } catch (Throwable th2) {
                    }
                } catch (Throwable th3) {
                }
                $composer8.updateRememberedValue(value$iv17);
            } else {
                value$iv17 = it$iv28;
            }
            String versionName = (String) value$iv17;
            $composer8.endReplaceGroup();
            $composer8.startReplaceGroup(1312480494);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            Object value$iv86 = $composer8.rememberedValue();
            if (value$iv86 == Composer.INSTANCE.getEmpty()) {
                value$iv86 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("top", null, 2, null);
                $composer8.updateRememberedValue(value$iv86);
            }
            final MutableState page$delegate6 = (MutableState) value$iv86;
            $composer8.endReplaceGroup();
            switch (SettingsScreen$lambda$117(page$delegate6)) {
                case "update":
                    pageTitle = "更新";
                    break;
                case "sync":
                    pageTitle = "同期";
                    break;
                case "perms":
                    pageTitle = "権限";
                    break;
                case "display":
                    pageTitle = "表示";
                    break;
                default:
                    pageTitle = "設定";
                    break;
            }
            $composer8.startReplaceGroup(1312488609);
            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv9 = ($dirty3 & 14) == 4;
            Object it$iv29 = $composer8.rememberedValue();
            if (invalid$iv9 || it$iv29 == Composer.INSTANCE.getEmpty()) {
                value$iv18 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.SettingsScreen$lambda$120$lambda$119(activity, page$delegate6);
                    }
                };
                $composer8.updateRememberedValue(value$iv18);
            } else {
                value$iv18 = it$iv29;
            }
            $composer8.endReplaceGroup();
            BackHandlerKt.BackHandler(true, (Function0) value$iv18, $composer8, 6, 0);
            Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.m684paddingqDBjuR0(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7128getPaper0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(18), Dp.m6299constructorimpl(30), Dp.m6299constructorimpl(18), NowHomeKt.getDockClearance()), ScrollKt.rememberScrollState(0, $composer8, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer8, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer8, $i$f$Column);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
            CompositionLocalMap localMap$iv$iv = $composer8.getCurrentCompositionLocalMap();
            final MutableState triggerSize$delegate2 = triggerSize$delegate;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer8, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            final MutableState dockMode$delegate3 = dockMode$delegate2;
            ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer8.startReusableNode();
            if ($composer8.getInserting()) {
                function0 = constructor;
                $composer8.createNode(function0);
            } else {
                function0 = constructor;
                $composer8.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
            final Prefs prefs2 = prefs;
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer8, 1370846921, "C444@17091L612,462@17817L199,467@18025L186,874@32020L30:Settings.kt#xib241");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer8, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer8, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer8.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer8, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer8.startReusableNode();
            if ($composer8.getInserting()) {
                function1 = constructor2;
                $composer8.createNode(function1);
            } else {
                function1 = constructor2;
                $composer8.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer8, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$SettingsScreen_u24lambda_u24203_u24lambda_u24125 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer8, 881048161, "C454@17535L27,455@17575L118:Settings.kt#xib241");
            if (Intrinsics.areEqual(SettingsScreen$lambda$117(page$delegate6), "top")) {
                $composer8.startReplaceGroup(881055848);
                ComposerKt.sourceInformation($composer8, "446@17215L28,446@17194L144");
                $composer8.startReplaceGroup(1829537574);
                ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                boolean invalid$iv10 = ($dirty3 & 14) == 4;
                Object it$iv30 = $composer8.rememberedValue();
                if (invalid$iv10 || it$iv30 == Composer.INSTANCE.getEmpty()) {
                    value$iv65 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.SettingsScreen$lambda$203$lambda$125$lambda$122$lambda$121(activity);
                        }
                    };
                    $composer8.updateRememberedValue(value$iv65);
                } else {
                    value$iv65 = it$iv30;
                }
                $composer8.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv65, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6845getLambda1$app_debug(), $composer8, 805306368, 510);
                $composer8.endReplaceGroup();
            } else {
                $composer8.startReplaceGroup(881236020);
                ComposerKt.sourceInformation($composer8, "450@17397L16,450@17376L132");
                $composer8.startReplaceGroup(1829543386);
                ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                Object value$iv87 = $composer8.rememberedValue();
                if (value$iv87 == Composer.INSTANCE.getEmpty()) {
                    value$iv87 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.SettingsScreen$lambda$203$lambda$125$lambda$124$lambda$123(page$delegate6);
                        }
                    };
                    $composer8.updateRememberedValue(value$iv87);
                }
                $composer8.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv87, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6853getLambda2$app_debug(), $composer8, 805306374, 510);
                $composer8.endReplaceGroup();
            }
            SpacerKt.Spacer(RowScope.weight$default($this$SettingsScreen_u24lambda_u24203_u24lambda_u24125, Modifier.INSTANCE, 1.0f, false, 2, null), $composer8, 0);
            TextKt.m2373Text4IGK_g("FoldDesktop " + versionName, (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            $composer8.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer8);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            ComposerKt.sourceInformationMarkerEnd($composer8);
            TextKt.m2373Text4IGK_g("FOLDDESKTOP", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(8), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(4), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 12782646, 0, 130896);
            TextKt.m2373Text4IGK_g(pageTitle, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(4), 0.0f, Dp.m6299constructorimpl(14), 5, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(23), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 199728, 0, 131024);
            String strSettingsScreen$lambda$117 = SettingsScreen$lambda$117(page$delegate6);
            switch (strSettingsScreen$lambda$117.hashCode()) {
                case -838846263:
                    mainActivity = activity;
                    dockOn$delegate3 = dockOn$delegate3;
                    $dirty = $dirty3;
                    showPackDialog$delegate = showPackDialog$delegate2;
                    edgePickRight$delegate = mutableState6;
                    iconShape$delegate = mutableState4;
                    labelsOn$delegate = page$delegate3;
                    showThemeDialog$delegate = page$delegate4;
                    dockOn$delegate = page$delegate5;
                    context = context2;
                    page$delegate = page$delegate6;
                    labelsOn$delegate2 = mutableState3;
                    page$delegate2 = mutableState5;
                    homeWeekOn$delegate = mutableState2;
                    if (strSettingsScreen$lambda$117.equals("update")) {
                        $composer8.startReplaceGroup(1383216695);
                        ComposerKt.sourceInformation($composer8, "818@30120L101,815@30028L193,822@30260L64,822@30230L94");
                        String str4 = SettingsScreen$lambda$32(updateAuto$delegate) ? "入" : "切";
                        $composer8.startReplaceGroup(1845738256);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        prefs2 = prefs2;
                        boolean invalid$iv11 = $composer8.changedInstance(prefs2);
                        Object it$iv31 = $composer8.rememberedValue();
                        if (invalid$iv11 || it$iv31 == Composer.INSTANCE.getEmpty()) {
                            updateAuto$delegate = updateAuto$delegate;
                            value$iv19 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$190$lambda$189(prefs2, updateAuto$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv19);
                        } else {
                            value$iv19 = it$iv31;
                            updateAuto$delegate = updateAuto$delegate;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("アップデートを自動で確認", str4, false, (Function0) value$iv19, $composer8, 6, 4);
                        $composer8.startReplaceGroup(1845742699);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv12 = $composer8.changedInstance(context);
                        Object it$iv32 = $composer8.rememberedValue();
                        if (invalid$iv12 || it$iv32 == Composer.INSTANCE.getEmpty()) {
                            value$iv20 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$192$lambda$191(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv20);
                        } else {
                            value$iv20 = it$iv32;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("いま確認する", "確認 →", false, (Function0) value$iv20, $composer8, 54, 4);
                        $composer8.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        page$delegate = page$delegate;
                        $composer8.startReplaceGroup(1385183831);
                        $composer8.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                        } else {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function7 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId, function7, (Function0) value$iv64, $composer8, 384);
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function8 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId, function8, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$73 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$42 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv33 = $composer8.rememberedValue();
                        if (!invalid$iv3 || it$iv33 == Composer.INSTANCE.getEmpty()) {
                            iconPack$delegate = mutableState;
                            showThemeDialog$delegate2 = showPackDialog$delegate;
                            value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv61);
                        } else {
                            value$iv61 = it$iv33;
                            iconPack$delegate = mutableState;
                            showThemeDialog$delegate2 = showPackDialog$delegate;
                        }
                        Function1 function9 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$73, strSettingsScreen$lambda$42, function9, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$82 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str5 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv34 = r8.rememberedValue();
                        if (!invalid$iv || it$iv34 == Composer.INSTANCE.getEmpty()) {
                            final Prefs prefs3 = prefs2;
                            final MutableState mutableState7 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs3, edgePickRight$delegate3, edgeLeft$delegate, mutableState7, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            value$iv50 = it$iv34;
                        }
                        Function1 function10 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$82, right, str5, function10, (Function0) value$iv51, r8, 24576);
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate), r8, 54), null, jM7128getPaper0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU2 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate), $composer3, 54), null, jM7128getPaper0d7_KjU2, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str6 = str2;
                        ComposerKt.sourceInformation($composer5, str6);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU3 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str6);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str6;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate), $composer5, 54), null, jM7128getPaper0d7_KjU3, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str7 = str3;
                        ComposerKt.sourceInformation($composer7, str7);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str7);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv35 = $composer7.rememberedValue();
                        if (!invalid$iv2 || it$iv35 == Composer.INSTANCE.getEmpty()) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = it$iv35;
                        }
                        Function1 function11 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str7);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate4 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate2 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate2 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate4, homeWeekOn$delegate2, homeNewsOn$delegate2);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards, function11, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 115029:
                    page$delegate = page$delegate6;
                    dockOn$delegate3 = dockOn$delegate3;
                    $dirty = $dirty3;
                    showPackDialog$delegate = showPackDialog$delegate2;
                    edgePickRight$delegate = mutableState6;
                    iconShape$delegate = mutableState4;
                    page$delegate2 = mutableState5;
                    labelsOn$delegate = page$delegate3;
                    showThemeDialog$delegate = page$delegate4;
                    showSyncNameDialog$delegate4 = showSyncNameDialog$delegate4;
                    showInfoEditor$delegate3 = showInfoEditor$delegate3;
                    dockOn$delegate = page$delegate5;
                    context = context2;
                    labelsOn$delegate2 = mutableState3;
                    homeWeekOn$delegate = mutableState2;
                    if (strSettingsScreen$lambda$117.equals("top")) {
                        $composer8.startReplaceGroup(1371562772);
                        ComposerKt.sourceInformation($composer8, "478@18394L20,475@18274L140,482@18545L32,479@18431L146,486@18705L18,483@18594L129,490@18843L19,487@18740L122,494@18996L17,491@18879L134");
                        $composer8.startReplaceGroup(1845362943);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv36 = $composer8.rememberedValue();
                        if (it$iv36 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate = page$delegate;
                            value$iv21 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda51
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$127$lambda$126(showSyncNameDialog$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv21);
                        } else {
                            showSyncNameDialog$delegate = page$delegate;
                            value$iv21 = it$iv36;
                        }
                        $composer8.endReplaceGroup();
                        SettingsMenuRow("display", "表示", "ドック・カラーテーマ・アイコンパック・ホームの表示", (Function0) value$iv21, $composer8, 3510);
                        $composer8.startReplaceGroup(1845367787);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv13 = ($dirty & 14) == 4;
                        Object it$iv37 = $composer8.rememberedValue();
                        if (invalid$iv13 || it$iv37 == Composer.INSTANCE.getEmpty()) {
                            mainActivity = activity;
                            value$iv22 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda53
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$129$lambda$128(mainActivity);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv22);
                        } else {
                            value$iv22 = it$iv37;
                            mainActivity = activity;
                        }
                        $composer8.endReplaceGroup();
                        SettingsMenuRow(HomeBlocks.FOCUS, "集中", "時間帯の制限・上限・ポモドーロ・稼いだ時間", (Function0) value$iv22, $composer8, 438);
                        $composer8.startReplaceGroup(1845372893);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv38 = $composer8.rememberedValue();
                        if (it$iv38 == Composer.INSTANCE.getEmpty()) {
                            value$iv23 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda54
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$131$lambda$130(showSyncNameDialog$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv23);
                        } else {
                            value$iv23 = it$iv38;
                        }
                        $composer8.endReplaceGroup();
                        SettingsMenuRow("perms", "権限", "使用状況・通知・位置情報 などの状態", (Function0) value$iv23, $composer8, 3510);
                        $composer8.startReplaceGroup(1845377310);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv39 = $composer8.rememberedValue();
                        if (it$iv39 == Composer.INSTANCE.getEmpty()) {
                            value$iv24 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda56
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$133$lambda$132(showSyncNameDialog$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv24);
                        } else {
                            value$iv24 = it$iv39;
                        }
                        $composer8.endReplaceGroup();
                        SettingsMenuRow("update", "更新", "アップデートの確認", (Function0) value$iv24, $composer8, 3510);
                        $composer8.startReplaceGroup(1845382204);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv40 = $composer8.rememberedValue();
                        if (it$iv40 == Composer.INSTANCE.getEmpty()) {
                            value$iv25 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda57
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$135$lambda$134(showSyncNameDialog$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv25);
                        } else {
                            value$iv25 = it$iv40;
                        }
                        $composer8.endReplaceGroup();
                        SettingsMenuRow("update", "同期", "設定・集中・習慣を端末間で同期（GitHub）", (Function0) value$iv25, $composer8, 3510);
                        $composer8.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                        page$delegate = showSyncNameDialog$delegate;
                        updateAuto$delegate = updateAuto$delegate;
                        prefs2 = prefs2;
                    } else {
                        showInfoEditor$delegate3 = showInfoEditor$delegate3;
                        showSyncNameDialog$delegate4 = showSyncNameDialog$delegate4;
                        mainActivity = activity;
                        $composer8.startReplaceGroup(1385183831);
                        $composer8.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId2 = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance2 = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance2 | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function12 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId2, function12, (Function0) value$iv64, $composer8, 384);
                        } else {
                            iconFrame$delegate = page$delegate2;
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function13 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId2, function13, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$74 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$43 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv310 = $composer8.rememberedValue();
                        if (invalid$iv3) {
                            break;
                        }
                        iconPack$delegate = mutableState;
                        showThemeDialog$delegate2 = showPackDialog$delegate;
                        value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv61);
                        Function1 function14 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$74, strSettingsScreen$lambda$43, function14, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$83 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str8 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv311 = r8.rememberedValue();
                        if (invalid$iv) {
                            final Prefs prefs4 = prefs2;
                            final MutableState mutableState8 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs4, edgePickRight$delegate3, edgeLeft$delegate, mutableState8, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            final Prefs prefs5 = prefs2;
                            final MutableState mutableState9 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs5, edgePickRight$delegate3, edgeLeft$delegate, mutableState9, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        }
                        Function1 function15 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$83, right, str8, function15, (Function0) value$iv51, r8, 24576);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate2 = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU4 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate2, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate2), r8, 54), null, jM7128getPaper0d7_KjU4, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate2 = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU5 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate2, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate2), $composer3, 54), null, jM7128getPaper0d7_KjU5, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str9 = str2;
                        ComposerKt.sourceInformation($composer5, str9);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate2 = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU6 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str9);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str9;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate2, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate2), $composer5, 54), null, jM7128getPaper0d7_KjU6, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str10 = str3;
                        ComposerKt.sourceInformation($composer7, str10);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards2 = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str10);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv312 = $composer7.rememberedValue();
                        if (invalid$iv2) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        }
                        Function1 function16 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str10);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate5 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate3 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate3 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate5, homeWeekOn$delegate3, homeNewsOn$delegate3);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards2, function16, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 3545755:
                    page$delegate = page$delegate6;
                    dockOn$delegate3 = dockOn$delegate3;
                    $dirty = $dirty3;
                    showPackDialog$delegate = showPackDialog$delegate2;
                    edgePickRight$delegate = mutableState6;
                    iconShape$delegate = mutableState4;
                    page$delegate2 = mutableState5;
                    labelsOn$delegate = page$delegate3;
                    showThemeDialog$delegate = page$delegate4;
                    showInfoEditor$delegate = showInfoEditor$delegate3;
                    context = context2;
                    labelsOn$delegate2 = mutableState3;
                    homeWeekOn$delegate = mutableState2;
                    if (strSettingsScreen$lambda$117.equals("sync")) {
                        $composer8.startReplaceGroup(1383597871);
                        ComposerKt.sourceInformation($composer8, "830@30452L158,827@30371L239,839@30747L30,835@30619L158,843@30866L29,840@30786L109,847@30992L29,844@30904L117,848@31059L67,848@31030L96,863@31611L133,867@31753L234");
                        String str11 = SettingsScreen$lambda$98(syncOn$delegate) ? "入" : "切";
                        $composer8.startReplaceGroup(1845748937);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv14 = $composer8.changedInstance(context);
                        Object it$iv41 = $composer8.rememberedValue();
                        if (invalid$iv14 || it$iv41 == Composer.INSTANCE.getEmpty()) {
                            syncOn$delegate = syncOn$delegate;
                            value$iv26 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$194$lambda$193(context, syncOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv26);
                        } else {
                            value$iv26 = it$iv41;
                            syncOn$delegate = syncOn$delegate;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("端末間同期", str11, false, (Function0) value$iv26, $composer8, 6, 4);
                        String str12 = SettingsScreen$lambda$101(syncTokenSet$delegate) ? "設定済み" : "未設定 →";
                        boolean z3 = !SettingsScreen$lambda$101(syncTokenSet$delegate);
                        $composer8.startReplaceGroup(1845758249);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv42 = $composer8.rememberedValue();
                        if (it$iv42 == Composer.INSTANCE.getEmpty()) {
                            dockOn$delegate = page$delegate5;
                            value$iv27 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$196$lambda$195(dockOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv27);
                        } else {
                            dockOn$delegate = page$delegate5;
                            value$iv27 = it$iv42;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("トークン", str12, z3, (Function0) value$iv27, $composer8, 3078, 0);
                        String strRepo = SyncStore.INSTANCE.repo(context);
                        $composer8.startReplaceGroup(1845762056);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv43 = $composer8.rememberedValue();
                        if (it$iv43 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate3 = showSyncRepoDialog$delegate3;
                            value$iv28 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$198$lambda$197(showSyncRepoDialog$delegate3);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv28);
                        } else {
                            showSyncRepoDialog$delegate3 = showSyncRepoDialog$delegate3;
                            value$iv28 = it$iv43;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("リポジトリ", strRepo, false, (Function0) value$iv28, $composer8, 3078, 4);
                        String strDeviceName = SyncStore.INSTANCE.deviceName(context);
                        $composer8.startReplaceGroup(1845766088);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv44 = $composer8.rememberedValue();
                        if (it$iv44 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate = showSyncNameDialog$delegate4;
                            value$iv29 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$200$lambda$199(showSyncRepoDialog$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv29);
                        } else {
                            showSyncRepoDialog$delegate = showSyncNameDialog$delegate4;
                            value$iv29 = it$iv44;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("この端末の名前", strDeviceName, false, (Function0) value$iv29, $composer8, 3078, 4);
                        $composer8.startReplaceGroup(1845768270);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv15 = $composer8.changedInstance(context);
                        Object it$iv45 = $composer8.rememberedValue();
                        if (invalid$iv15 || it$iv45 == Composer.INSTANCE.getEmpty()) {
                            value$iv30 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$202$lambda$201(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv30);
                        } else {
                            value$iv30 = it$iv45;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("今すぐ同期", "同期 →", false, (Function0) value$iv30, $composer8, 54, 4);
                        if (SyncStore.INSTANCE.getSyncing()) {
                            syncStatus = "同期中…";
                        } else if (SyncStore.INSTANCE.getLastErrorState() != null) {
                            syncStatus = "エラー：" + SyncStore.INSTANCE.getLastErrorState();
                        } else {
                            syncStatus = SyncStore.INSTANCE.getLastSyncAtState() > 0 ? "最終同期：" + new SimpleDateFormat("M月d日 HH:mm", Locale.JAPAN).format(new Date(SyncStore.INSTANCE.getLastSyncAtState())) : "まだ同期していません";
                        }
                        TextKt.m2373Text4IGK_g(syncStatus, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(2), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3120, 0, 131056);
                        TextKt.m2373Text4IGK_g("設定・集中の記録・ポモドーロ・習慣が、リポジトリの sync.json を介して端末間で揃います。ポモドーロの記録と終了の合図は、開始した端末だけが行います。移動ログと通知ログは同期されません。", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(8), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3126, 0, 131056);
                        $composer8.endReplaceGroup();
                        Unit unit11 = Unit.INSTANCE;
                        showInfoEditor$delegate3 = showInfoEditor$delegate;
                        showSyncNameDialog$delegate4 = showSyncRepoDialog$delegate;
                        updateAuto$delegate = updateAuto$delegate;
                        prefs2 = prefs2;
                        mainActivity = activity;
                    } else {
                        showInfoEditor$delegate3 = showInfoEditor$delegate;
                        dockOn$delegate = page$delegate5;
                        mainActivity = activity;
                        $composer8.startReplaceGroup(1385183831);
                        $composer8.endReplaceGroup();
                        Unit unit12 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId3 = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance3 = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance3 | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function17 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId3, function17, (Function0) value$iv64, $composer8, 384);
                        } else {
                            iconFrame$delegate = page$delegate2;
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function18 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId3, function18, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$75 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$44 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv313 = $composer8.rememberedValue();
                        if (invalid$iv3) {
                            break;
                        }
                        iconPack$delegate = mutableState;
                        showThemeDialog$delegate2 = showPackDialog$delegate;
                        value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv61);
                        Function1 function19 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$75, strSettingsScreen$lambda$44, function19, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$84 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str13 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv314 = r8.rememberedValue();
                        if (invalid$iv) {
                            final Prefs prefs6 = prefs2;
                            final MutableState mutableState10 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs6, edgePickRight$delegate3, edgeLeft$delegate, mutableState10, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            final Prefs prefs7 = prefs2;
                            final MutableState mutableState11 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs7, edgePickRight$delegate3, edgeLeft$delegate, mutableState11, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        }
                        Function1 function110 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$84, right, str13, function110, (Function0) value$iv51, r8, 24576);
                        Unit unit13 = Unit.INSTANCE;
                        Unit unit14 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate3 = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU7 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate3, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate3), r8, 54), null, jM7128getPaper0d7_KjU7, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate3 = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU8 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate3, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate3), $composer3, 54), null, jM7128getPaper0d7_KjU8, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str14 = str2;
                        ComposerKt.sourceInformation($composer5, str14);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate3 = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU9 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str14);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str14;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate3, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate3), $composer5, 54), null, jM7128getPaper0d7_KjU9, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str15 = str3;
                        ComposerKt.sourceInformation($composer7, str15);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards3 = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str15);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv315 = $composer7.rememberedValue();
                        if (invalid$iv2) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        }
                        Function1 function111 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str15);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate6 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate4 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate4 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate6, homeWeekOn$delegate4, homeNewsOn$delegate4);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards3, function111, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 106556291:
                    page$delegate = page$delegate6;
                    dockOn$delegate3 = dockOn$delegate3;
                    $dirty = $dirty3;
                    showPackDialog$delegate = showPackDialog$delegate2;
                    edgePickRight$delegate = mutableState6;
                    iconShape$delegate = mutableState4;
                    page$delegate2 = mutableState5;
                    labelsOn$delegate = page$delegate3;
                    showThemeDialog$delegate = page$delegate4;
                    showInfoEditor$delegate = showInfoEditor$delegate3;
                    context = context2;
                    labelsOn$delegate2 = mutableState3;
                    homeWeekOn$delegate = mutableState2;
                    if (strSettingsScreen$lambda$117.equals("perms")) {
                        $composer8.startReplaceGroup(1381116786);
                        ComposerKt.sourceInformation($composer8, "");
                        $composer8.startMovableGroup(1845667767, Integer.valueOf(SettingsScreen$lambda$22(refresh$delegate)));
                        ComposerKt.sourceInformation($composer8, "756@28050L219,752@27881L388,768@28449L228,764@28282L395,783@28974L292,776@28690L576,802@29673L295,792@29279L689");
                        String str16 = MainActivityKt.hasUsageAccess(context) ? "有効" : "無効 →";
                        boolean z4 = !MainActivityKt.hasUsageAccess(context);
                        $composer8.startReplaceGroup(1845672134);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv16 = $composer8.changedInstance(context);
                        Object it$iv46 = $composer8.rememberedValue();
                        if (invalid$iv16 || it$iv46 == Composer.INSTANCE.getEmpty()) {
                            value$iv31 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$182$lambda$181(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv31);
                        } else {
                            value$iv31 = it$iv46;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("使用状況へのアクセス", str16, z4, (Function0) value$iv31, $composer8, 6, 0);
                        String str17 = NotifKt.hasNotifAccess(context) ? "有効" : "無効 →";
                        boolean z5 = !NotifKt.hasNotifAccess(context);
                        $composer8.startReplaceGroup(1845684911);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv17 = $composer8.changedInstance(context);
                        Object it$iv47 = $composer8.rememberedValue();
                        if (invalid$iv17 || it$iv47 == Composer.INSTANCE.getEmpty()) {
                            value$iv32 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$184$lambda$183(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv32);
                        } else {
                            value$iv32 = it$iv47;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("通知へのアクセス", str17, z5, (Function0) value$iv32, $composer8, 6, 0);
                        String str18 = Settings.canDrawOverlays(context) ? "有効" : "無効 →";
                        boolean z6 = !Settings.canDrawOverlays(context);
                        $composer8.startReplaceGroup(1845701775);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv18 = $composer8.changedInstance(context);
                        Object it$iv48 = $composer8.rememberedValue();
                        if (invalid$iv18 || it$iv48 == Composer.INSTANCE.getEmpty()) {
                            value$iv33 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$186$lambda$185(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv33);
                        } else {
                            value$iv33 = it$iv48;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("他のアプリの上に表示", str18, z6, (Function0) value$iv33, $composer8, 6, 0);
                        String str19 = LocationLog.INSTANCE.hasPermission(context) ? LocationLog.INSTANCE.hasBackgroundPermission(context) ? "常に許可" : "使用中のみ →" : "未許可 →";
                        boolean z7 = !LocationLog.INSTANCE.hasBackgroundPermission(context);
                        $composer8.startReplaceGroup(1845724146);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv19 = $composer8.changedInstance(context);
                        Object it$iv49 = $composer8.rememberedValue();
                        if (invalid$iv19 || it$iv49 == Composer.INSTANCE.getEmpty()) {
                            value$iv34 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$188$lambda$187(context);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv34);
                        } else {
                            value$iv34 = it$iv49;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("位置情報（移動ログ）", str19, z7, (Function0) value$iv34, $composer8, 6, 0);
                        $composer8.endMovableGroup();
                        $composer8.endReplaceGroup();
                        Unit unit15 = Unit.INSTANCE;
                        showInfoEditor$delegate3 = showInfoEditor$delegate;
                        updateAuto$delegate = updateAuto$delegate;
                        dockOn$delegate = page$delegate5;
                        prefs2 = prefs2;
                        mainActivity = activity;
                    } else {
                        showInfoEditor$delegate3 = showInfoEditor$delegate;
                        dockOn$delegate = page$delegate5;
                        mainActivity = activity;
                        $composer8.startReplaceGroup(1385183831);
                        $composer8.endReplaceGroup();
                        Unit unit16 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId4 = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance4 = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance4 | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function112 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId4, function112, (Function0) value$iv64, $composer8, 384);
                        } else {
                            iconFrame$delegate = page$delegate2;
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function113 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId4, function113, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$76 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$45 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv316 = $composer8.rememberedValue();
                        if (invalid$iv3) {
                            break;
                        }
                        iconPack$delegate = mutableState;
                        showThemeDialog$delegate2 = showPackDialog$delegate;
                        value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv61);
                        Function1 function114 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$76, strSettingsScreen$lambda$45, function114, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$85 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str110 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv317 = r8.rememberedValue();
                        if (invalid$iv) {
                            final Prefs prefs8 = prefs2;
                            final MutableState mutableState12 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs8, edgePickRight$delegate3, edgeLeft$delegate, mutableState12, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            final Prefs prefs9 = prefs2;
                            final MutableState mutableState13 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs9, edgePickRight$delegate3, edgeLeft$delegate, mutableState13, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        }
                        Function1 function115 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$85, right, str110, function115, (Function0) value$iv51, r8, 24576);
                        Unit unit17 = Unit.INSTANCE;
                        Unit unit18 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate4 = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU10 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate4, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate4), r8, 54), null, jM7128getPaper0d7_KjU10, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate4 = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU11 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate4, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate4), $composer3, 54), null, jM7128getPaper0d7_KjU11, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str111 = str2;
                        ComposerKt.sourceInformation($composer5, str111);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate4 = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU12 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str111);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str111;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate4, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate4), $composer5, 54), null, jM7128getPaper0d7_KjU12, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str112 = str3;
                        ComposerKt.sourceInformation($composer7, str112);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards4 = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str112);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv318 = $composer7.rememberedValue();
                        if (invalid$iv2) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        }
                        Function1 function116 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str112);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate7 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate5 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate5 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate7, homeWeekOn$delegate5, homeNewsOn$delegate5);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards4, function116, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 1671764162:
                    if (strSettingsScreen$lambda$117.equals("display")) {
                        $composer8.startReplaceGroup(1372601272);
                        ComposerKt.sourceInformation($composer8, "500@19145L258,497@19063L340,516@19609L220,509@19412L417,531@20029L238,524@19838L429,547@20673L46,544@20573L146,555@20911L45,550@20728L228,559@20966L25,563@21085L112,560@21000L197,570@21299L115,567@21206L208,577@21511L115,574@21423L203,584@21725L115,581@21635L205,591@21938L119,588@21849L208,603@22385L111,600@22301L195,614@22810L127,611@22721L216,626@23319L27,627@23355L175,632@23539L907,658@24455L29,659@24493L1211,692@25713L29,693@25751L177,698@25937L1014,725@26961L30,729@27101L24,726@27000L125,733@27235L25,730@27134L126,743@27677L24,747@27780L25,744@27710L95");
                        String str20 = SettingsScreen$lambda$35(dockOn$delegate3) ? "入" : "切";
                        $composer8.startReplaceGroup(1845387213);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        context = context2;
                        boolean invalid$iv20 = $composer8.changedInstance(prefs2) | $composer8.changedInstance(context);
                        Object value$iv88 = $composer8.rememberedValue();
                        if (invalid$iv20 || value$iv88 == Composer.INSTANCE.getEmpty()) {
                            value$iv88 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda58
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$137$lambda$136(prefs2, context, dockOn$delegate3);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv88);
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("最前面ドック", str20, false, (Function0) value$iv88, $composer8, 6, 4);
                        String strSettingsScreen$lambda$29 = SettingsScreen$lambda$29(dockMode$delegate3);
                        String str21 = Intrinsics.areEqual(strSettingsScreen$lambda$29, "always") ? "常時表示" : Intrinsics.areEqual(strSettingsScreen$lambda$29, "summon") ? "召喚のみ" : "自動（最大化で隠す）";
                        $composer8.startReplaceGroup(1845402023);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv21 = $composer8.changedInstance(prefs2);
                        Object it$iv50 = $composer8.rememberedValue();
                        if (invalid$iv21 || it$iv50 == Composer.INSTANCE.getEmpty()) {
                            dockMode$delegate3 = dockMode$delegate3;
                            value$iv35 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$139$lambda$138(prefs2, dockMode$delegate3);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv35);
                        } else {
                            value$iv35 = it$iv50;
                            dockMode$delegate3 = dockMode$delegate3;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("ドックの出し方", str21, false, (Function0) value$iv35, $composer8, 6, 4);
                        String strSettingsScreen$lambda$38 = SettingsScreen$lambda$38(triggerSize$delegate2);
                        String str22 = Intrinsics.areEqual(strSettingsScreen$lambda$38, "large") ? "大きめ" : Intrinsics.areEqual(strSettingsScreen$lambda$38, "xlarge") ? "特大" : "標準";
                        $composer8.startReplaceGroup(1845415481);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv22 = $composer8.changedInstance(prefs2);
                        Object it$iv51 = $composer8.rememberedValue();
                        if (invalid$iv22 || it$iv51 == Composer.INSTANCE.getEmpty()) {
                            triggerSize$delegate2 = triggerSize$delegate2;
                            value$iv36 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$141$lambda$140(prefs2, triggerSize$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv36);
                        } else {
                            value$iv36 = it$iv51;
                            triggerSize$delegate2 = triggerSize$delegate2;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("召喚トリガーの大きさ", str22, false, (Function0) value$iv36, $composer8, 6, 4);
                        String label2 = ThemeKt.colorThemeById(ThemeState.INSTANCE.getCurrentId()).getLabel();
                        $composer8.startReplaceGroup(1845435897);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object value$iv89 = $composer8.rememberedValue();
                        if (value$iv89 == Composer.INSTANCE.getEmpty()) {
                            dockMode$delegate = page$delegate4;
                            value$iv89 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$143$lambda$142(dockMode$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv89);
                        } else {
                            dockMode$delegate = page$delegate4;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("カラーテーマ", label2, false, (Function0) value$iv89, $composer8, 3078, 4);
                        if (SettingsScreen$lambda$41(mutableState).length() == 0) {
                            strSettingsScreen$lambda$41 = "標準";
                        } else {
                            Iterable $this$firstOrNull$iv = SettingsScreen$lambda$73(packList$delegate);
                            int $i$f$firstOrNull = 0;
                            Iterator it = $this$firstOrNull$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    IconPackInfo it2 = (IconPackInfo) element$iv;
                                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                                    int $i$f$firstOrNull2 = $i$f$firstOrNull;
                                    if (!Intrinsics.areEqual(it2.getPkg(), SettingsScreen$lambda$41(mutableState))) {
                                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                                        $i$f$firstOrNull = $i$f$firstOrNull2;
                                    }
                                } else {
                                    element$iv = null;
                                }
                            }
                            IconPackInfo iconPackInfo = (IconPackInfo) element$iv;
                            strSettingsScreen$lambda$41 = (iconPackInfo == null || (label = iconPackInfo.getLabel()) == null) ? SettingsScreen$lambda$41(mutableState) : label;
                        }
                        $composer8.startReplaceGroup(1845443512);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object value$iv90 = $composer8.rememberedValue();
                        if (value$iv90 == Composer.INSTANCE.getEmpty()) {
                            dockOn$delegate2 = showPackDialog$delegate2;
                            value$iv90 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$146$lambda$145(dockOn$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv90);
                        } else {
                            dockOn$delegate2 = showPackDialog$delegate2;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("アイコンパック", strSettingsScreen$lambda$41, false, (Function0) value$iv90, $composer8, 3078, 4);
                        SettingsSection("ホームの表示", $composer8, 6);
                        String str23 = SettingsScreen$lambda$45(page$delegate3) ? "入" : "切";
                        $composer8.startReplaceGroup(1845449147);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv23 = $composer8.changedInstance(context);
                        Object it$iv52 = $composer8.rememberedValue();
                        if (invalid$iv23 || it$iv52 == Composer.INSTANCE.getEmpty()) {
                            labelsOn$delegate = page$delegate3;
                            value$iv37 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$148$lambda$147(context, labelsOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv37);
                        } else {
                            value$iv37 = it$iv52;
                            labelsOn$delegate = page$delegate3;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("アプリ名を表示", str23, false, (Function0) value$iv37, $composer8, 6, 4);
                        String str24 = SettingsScreen$lambda$48(mutableState2) ? r6 : r7;
                        $composer8.startReplaceGroup(1845455998);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv24 = $composer8.changedInstance(context);
                        Object it$iv53 = $composer8.rememberedValue();
                        if (invalid$iv24 || it$iv53 == Composer.INSTANCE.getEmpty()) {
                            labelsOn$delegate3 = mutableState2;
                            value$iv38 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$150$lambda$149(context, labelsOn$delegate3);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv38);
                        } else {
                            value$iv38 = it$iv53;
                            labelsOn$delegate3 = mutableState2;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("APPS（よく使うアプリ）", str24, false, (Function0) value$iv38, $composer8, 6, 4);
                        String str25 = SettingsScreen$lambda$51(mutableState3) ? r6 : r7;
                        $composer8.startReplaceGroup(1845462782);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv25 = $composer8.changedInstance(context);
                        Object it$iv54 = $composer8.rememberedValue();
                        if (invalid$iv25 || it$iv54 == Composer.INSTANCE.getEmpty()) {
                            labelsOn$delegate2 = mutableState3;
                            value$iv39 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$152$lambda$151(context, labelsOn$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv39);
                        } else {
                            value$iv39 = it$iv54;
                            labelsOn$delegate2 = mutableState3;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("WEEK（予定）", str25, false, (Function0) value$iv39, $composer8, 6, 4);
                        String str26 = SettingsScreen$lambda$54(homeNewsOn$delegate) ? r6 : r7;
                        $composer8.startReplaceGroup(1845469630);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv26 = $composer8.changedInstance(context);
                        Object it$iv55 = $composer8.rememberedValue();
                        if (invalid$iv26 || it$iv55 == Composer.INSTANCE.getEmpty()) {
                            homeNewsOn$delegate = homeNewsOn$delegate;
                            value$iv40 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$154$lambda$153(context, homeNewsOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv40);
                        } else {
                            value$iv40 = it$iv55;
                            homeNewsOn$delegate = homeNewsOn$delegate;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("NEWS（ニュース）", str26, false, (Function0) value$iv40, $composer8, 6, 4);
                        String str27 = SettingsScreen$lambda$57(homeFocusOn$delegate) ? r6 : r7;
                        $composer8.startReplaceGroup(1845476450);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv27 = $composer8.changedInstance(context);
                        Object it$iv56 = $composer8.rememberedValue();
                        if (invalid$iv27 || it$iv56 == Composer.INSTANCE.getEmpty()) {
                            homeFocusOn$delegate = homeFocusOn$delegate;
                            value$iv41 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$156$lambda$155(context, homeFocusOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv41);
                        } else {
                            value$iv41 = it$iv56;
                            homeFocusOn$delegate = homeFocusOn$delegate;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("集中と習慣を出す", str27, false, (Function0) value$iv41, $composer8, 6, 4);
                        String str28 = SettingsScreen$lambda$60(homeMapOn$delegate2) ? r6 : r7;
                        $composer8.startReplaceGroup(1845490746);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv28 = $composer8.changedInstance(context);
                        Object it$iv57 = $composer8.rememberedValue();
                        if (invalid$iv28 || it$iv57 == Composer.INSTANCE.getEmpty()) {
                            homeMapOn$delegate2 = homeMapOn$delegate2;
                            value$iv42 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$158$lambda$157(context, homeMapOn$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv42);
                        } else {
                            value$iv42 = it$iv57;
                            homeMapOn$delegate2 = homeMapOn$delegate2;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("地図を出す", str28, false, (Function0) value$iv42, $composer8, 6, 4);
                        String str29 = SettingsScreen$lambda$63(homeWidgetsOn$delegate) ? r6 : "切";
                        $composer8.startReplaceGroup(1845504362);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv29 = $composer8.changedInstance(context);
                        Object it$iv58 = $composer8.rememberedValue();
                        if (invalid$iv29 || it$iv58 == Composer.INSTANCE.getEmpty()) {
                            homeMapOn$delegate = homeWidgetsOn$delegate;
                            value$iv43 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$160$lambda$159(context, homeMapOn$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv43);
                        } else {
                            value$iv43 = it$iv58;
                            homeMapOn$delegate = homeWidgetsOn$delegate;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("ウィジェット", str29, false, (Function0) value$iv43, $composer8, 6, 4);
                        SettingsSection("アプリのアイコン", $composer8, 6);
                        TextKt.m2373Text4IGK_g("かたち", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(7), 7, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13.5d), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 199734, 0, 131024);
                        homeWidgetsOn$delegate = homeMapOn$delegate;
                        Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart($composer8, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        homeWeekOn$delegate = labelsOn$delegate3;
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer8, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv3 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer8.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer8, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        showPackDialog$delegate = dockOn$delegate2;
                        showThemeDialog$delegate = dockMode$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer8.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer8.startReusableNode();
                        if ($composer8.getInserting()) {
                            function2 = constructor3;
                            $composer8.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer8.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer8, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int $changed2 = ((54 >> 6) & 112) | 6;
                        RowScope $this$SettingsScreen_u24lambda_u24203_u24lambda_u24167 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer8, 887514265, "C639@23792L122,636@23668L246,646@24053L124,643@23927L250,653@24314L122,650@24190L246:Settings.kt#xib241");
                        IconShape iconShape = IconShape.CIRCLE;
                        boolean z8 = SettingsScreen$lambda$67(mutableState4) == IconShape.CIRCLE;
                        List<AppEntry> listSettingsScreen$lambda$86 = SettingsScreen$lambda$82(appList$delegate);
                        $composer8.startReplaceGroup(1829748132);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv30 = $composer8.changedInstance(context);
                        Object it$iv59 = $composer8.rememberedValue();
                        if (invalid$iv30 || it$iv59 == Composer.INSTANCE.getEmpty()) {
                            iconShape$delegate = mutableState4;
                            value$iv44 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$167$lambda$162$lambda$161(context, iconShape$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv44);
                        } else {
                            value$iv44 = it$iv59;
                            iconShape$delegate = mutableState4;
                        }
                        $composer8.endReplaceGroup();
                        IconShapeChip($this$SettingsScreen_u24lambda_u24203_u24lambda_u24167, "まる", iconShape, z8, listSettingsScreen$lambda$86, (Function0) value$iv44, $composer8, ($changed2 & 14) | 432);
                        IconShape iconShape2 = IconShape.ROUNDED;
                        boolean z9 = SettingsScreen$lambda$67(iconShape$delegate) == IconShape.ROUNDED;
                        List<AppEntry> listSettingsScreen$lambda$87 = SettingsScreen$lambda$82(appList$delegate);
                        $composer8.startReplaceGroup(1829756486);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv31 = $composer8.changedInstance(context);
                        Object value$iv91 = $composer8.rememberedValue();
                        if (invalid$iv31 || value$iv91 == Composer.INSTANCE.getEmpty()) {
                            value$iv91 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$167$lambda$164$lambda$163(context, iconShape$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv91);
                        }
                        $composer8.endReplaceGroup();
                        IconShapeChip($this$SettingsScreen_u24lambda_u24203_u24lambda_u24167, "角丸", iconShape2, z9, listSettingsScreen$lambda$87, (Function0) value$iv91, $composer8, ($changed2 & 14) | 432);
                        IconShape iconShape3 = IconShape.SQUARE;
                        boolean z10 = SettingsScreen$lambda$67(iconShape$delegate) == IconShape.SQUARE;
                        List<AppEntry> listSettingsScreen$lambda$88 = SettingsScreen$lambda$82(appList$delegate);
                        $composer8.startReplaceGroup(1829764836);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv32 = $composer8.changedInstance(context);
                        Object it$iv60 = $composer8.rememberedValue();
                        if (invalid$iv32 || it$iv60 == Composer.INSTANCE.getEmpty()) {
                            value$iv45 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$167$lambda$166$lambda$165(context, iconShape$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv45);
                        } else {
                            value$iv45 = it$iv60;
                        }
                        $composer8.endReplaceGroup();
                        IconShapeChip($this$SettingsScreen_u24lambda_u24203_u24lambda_u24167, "四角", iconShape3, z10, listSettingsScreen$lambda$88, (Function0) value$iv45, $composer8, ($changed2 & 14) | 432);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer8, 6);
                        Modifier modifier$iv4 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12))), Dp.m6299constructorimpl(14), Dp.m6299constructorimpl(6));
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer8, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer8, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv4 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer8.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer8, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer8.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer8.startReusableNode();
                        if ($composer8.getInserting()) {
                            function3 = constructor4;
                            $composer8.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer8.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer8, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i7 = ((384 >> 6) & 112) | 6;
                        RowScope $this$SettingsScreen_u24lambda_u24203_u24lambda_u24171 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer8, 888634388, "C667@24793L288,678@25173L109,682@25324L356,676@25094L600:Settings.kt#xib241");
                        Modifier modifier$iv5 = RowScope.weight$default($this$SettingsScreen_u24lambda_u24203_u24lambda_u24171, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer8, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer8, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer8.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer8, modifier$iv5);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        $dirty = $dirty3;
                        ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer8.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer8.startReusableNode();
                        if ($composer8.getInserting()) {
                            function4 = constructor5;
                            $composer8.createNode(function4);
                        } else {
                            function4 = constructor5;
                            $composer8.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
                        page$delegate = page$delegate6;
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i9 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, 469789110, "C668@24839L88,671@24944L123:Settings.kt#xib241");
                        TextKt.m2373Text4IGK_g("枠線", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3078, 0, 131058);
                        TextKt.m2373Text4IGK_g("アイコンの周りに細い枠線を付けます", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3078, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        boolean zSettingsScreen$lambda$70 = SettingsScreen$lambda$70(mutableState5);
                        $composer8.startReplaceGroup(1829792311);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean invalid$iv33 = $composer8.changedInstance(context);
                        Object it$iv61 = $composer8.rememberedValue();
                        if (invalid$iv33 || it$iv61 == Composer.INSTANCE.getEmpty()) {
                            page$delegate2 = mutableState5;
                            value$iv46 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$171$lambda$170$lambda$169(context, page$delegate2, ((Boolean) obj).booleanValue());
                                }
                            };
                            $composer8.updateRememberedValue(value$iv46);
                        } else {
                            value$iv46 = it$iv61;
                            page$delegate2 = mutableState5;
                        }
                        $composer8.endReplaceGroup();
                        SwitchKt.Switch(zSettingsScreen$lambda$70, (Function1) value$iv46, null, null, false, SwitchDefaults.INSTANCE.m2255colorsV1nXRL4(Ledger.INSTANCE.m7128getPaper0d7_KjU(), Ledger.INSTANCE.m7099getAccent0d7_KjU(), Ledger.INSTANCE.m7099getAccent0d7_KjU(), 0L, Ledger.INSTANCE.m7128getPaper0d7_KjU(), Ledger.INSTANCE.m7120getHair0d7_KjU(), Ledger.INSTANCE.m7120getHair0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer8, 0, SwitchDefaults.$stable << 18, 65416), null, $composer8, 0, 92);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer8, 6);
                        TextKt.m2373Text4IGK_g("プレビュー", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(7), 7, null), Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13.5d), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 199734, 0, 131024);
                        Modifier modifier$iv6 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12))), Dp.m6299constructorimpl(14), Dp.m6299constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer8, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer8, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
                        CompositionLocalMap localMap$iv$iv6 = $composer8.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer8, modifier$iv6);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer8.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer8.startReusableNode();
                        if ($composer8.getInserting()) {
                            function5 = constructor6;
                            $composer8.createNode(function5);
                        } else {
                            function5 = constructor6;
                            $composer8.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        int i11 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, 890006913, "C705@26181L392,714@26586L29,715@26628L313:Settings.kt#xib241");
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer8, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier$iv7 = Modifier.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer8, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv7 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer8, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer8, 0);
                        CompositionLocalMap localMap$iv$iv7 = $composer8.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer8, modifier$iv7);
                        Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer8.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer8.startReusableNode();
                        if ($composer8.getInserting()) {
                            function6 = constructor7;
                            $composer8.createNode(function6);
                        } else {
                            function6 = constructor7;
                            $composer8.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv7 = androidx.compose.runtime.Updater.m3333constructorimpl($composer8);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int $changed$iv = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer8, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i12 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer8, 471197099, "C:Settings.kt#xib241");
                        $composer8.startReplaceGroup(1816315720);
                        ComposerKt.sourceInformation($composer8, "*707@26337L204");
                        Iterable $this$forEach$iv = CollectionsKt.take(SettingsScreen$lambda$82(appList$delegate), 5);
                        int $i$f$forEach = 0;
                        for (Object element$iv2 : $this$forEach$iv) {
                            AppEntry app = (AppEntry) element$iv2;
                            ImageKt.m292Image5hnEew(app.getImage(), null, NowHomeKt.m7320appIconFrame3ABfNKs(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(44)), Dp.m6299constructorimpl(44)), null, null, 0.0f, null, 0, $composer8, 48, 248);
                            $this$forEach$iv = $this$forEach$iv;
                            $i$f$forEach = $i$f$forEach;
                            $changed$iv = $changed$iv;
                        }
                        $composer8.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer8, 6);
                        switch (WhenMappings.$EnumSwitchMapping$0[SettingsScreen$lambda$67(iconShape$delegate).ordinal()]) {
                            case 1:
                                str = "まる";
                                break;
                            case 2:
                                str = "四角";
                                break;
                            case 3:
                                str = "角丸";
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        TextKt.m2373Text4IGK_g("現在の設定：" + str + (SettingsScreen$lambda$70(page$delegate2) ? "・枠線あり" : "・枠線なし"), (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        $composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        ComposerKt.sourceInformationMarkerEnd($composer8);
                        SettingsSection("端部スワイプ（ホーム）", $composer8, 6);
                        String strEdgeSwipeLabel = edgeSwipeLabel(SettingsScreen$lambda$85(edgePickRight$delegate3), true, SettingsScreen$lambda$82(appList$delegate));
                        $composer8.startReplaceGroup(1845641571);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv62 = $composer8.rememberedValue();
                        if (it$iv62 == Composer.INSTANCE.getEmpty()) {
                            edgePickRight$delegate = mutableState6;
                            value$iv47 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda21
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$176$lambda$175(edgePickRight$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv47);
                        } else {
                            edgePickRight$delegate = mutableState6;
                            value$iv47 = it$iv62;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("右へスワイプで起動", strEdgeSwipeLabel, false, (Function0) value$iv47, $composer8, 3078, 4);
                        String strEdgeSwipeLabel2 = edgeSwipeLabel(SettingsScreen$lambda$88(edgeLeft$delegate), false, SettingsScreen$lambda$82(appList$delegate));
                        $composer8.startReplaceGroup(1845645860);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv63 = $composer8.rememberedValue();
                        if (it$iv63 == Composer.INSTANCE.getEmpty()) {
                            value$iv48 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$178$lambda$177(edgePickRight$delegate);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv48);
                        } else {
                            value$iv48 = it$iv63;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("左へスワイプで起動", strEdgeSwipeLabel2, false, (Function0) value$iv48, $composer8, 3078, 4);
                        SettingsSection("今日の情報", $composer8, 6);
                        $composer8.startReplaceGroup(1845663300);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        Object it$iv64 = $composer8.rememberedValue();
                        if (it$iv64 == Composer.INSTANCE.getEmpty()) {
                            showInfoEditor$delegate2 = showInfoEditor$delegate3;
                            value$iv49 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$203$lambda$180$lambda$179(showInfoEditor$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv49);
                        } else {
                            showInfoEditor$delegate2 = showInfoEditor$delegate3;
                            value$iv49 = it$iv64;
                        }
                        $composer8.endReplaceGroup();
                        SettingsRow("今日の情報のカードを編集", "編集 →", false, (Function0) value$iv49, $composer8, 3126, 4);
                        $composer8.endReplaceGroup();
                        Unit unit19 = Unit.INSTANCE;
                        showInfoEditor$delegate3 = showInfoEditor$delegate2;
                        updateAuto$delegate = updateAuto$delegate;
                        dockOn$delegate = page$delegate5;
                        prefs2 = prefs2;
                        mainActivity = activity;
                    } else {
                        mainActivity = activity;
                        page$delegate = page$delegate6;
                        dockOn$delegate3 = dockOn$delegate3;
                        $dirty = $dirty3;
                        showPackDialog$delegate = showPackDialog$delegate2;
                        edgePickRight$delegate = mutableState6;
                        iconShape$delegate = mutableState4;
                        page$delegate2 = mutableState5;
                        labelsOn$delegate = page$delegate3;
                        showThemeDialog$delegate = page$delegate4;
                        dockOn$delegate = page$delegate5;
                        context = context2;
                        labelsOn$delegate2 = mutableState3;
                        homeWeekOn$delegate = mutableState2;
                        $composer8.startReplaceGroup(1385183831);
                        $composer8.endReplaceGroup();
                        Unit unit110 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId5 = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance5 = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance5 | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function117 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId5, function117, (Function0) value$iv64, $composer8, 384);
                        } else {
                            iconFrame$delegate = page$delegate2;
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function118 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId5, function118, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$77 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$46 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv319 = $composer8.rememberedValue();
                        if (invalid$iv3) {
                            break;
                        }
                        iconPack$delegate = mutableState;
                        showThemeDialog$delegate2 = showPackDialog$delegate;
                        value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv61);
                        Function1 function119 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$77, strSettingsScreen$lambda$46, function119, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$89 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str113 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv3110 = r8.rememberedValue();
                        if (invalid$iv) {
                            final Prefs prefs10 = prefs2;
                            final MutableState mutableState14 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs10, edgePickRight$delegate3, edgeLeft$delegate, mutableState14, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            final Prefs prefs11 = prefs2;
                            final MutableState mutableState15 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs11, edgePickRight$delegate3, edgeLeft$delegate, mutableState15, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        }
                        Function1 function1110 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$89, right, str113, function1110, (Function0) value$iv51, r8, 24576);
                        Unit unit111 = Unit.INSTANCE;
                        Unit unit112 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate5 = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU13 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate5, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate5), r8, 54), null, jM7128getPaper0d7_KjU13, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate5 = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU14 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate5, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate5), $composer3, 54), null, jM7128getPaper0d7_KjU14, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str114 = str2;
                        ComposerKt.sourceInformation($composer5, str114);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate5 = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU15 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str114);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str114;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate5, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate5), $composer5, 54), null, jM7128getPaper0d7_KjU15, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str115 = str3;
                        ComposerKt.sourceInformation($composer7, str115);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards5 = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str115);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv3111 = $composer7.rememberedValue();
                        if (invalid$iv2) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        }
                        Function1 function1111 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str115);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate8 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate6 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate6 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate8, homeWeekOn$delegate6, homeNewsOn$delegate6);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards5, function1111, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                default:
                    mainActivity = activity;
                    page$delegate = page$delegate6;
                    dockOn$delegate3 = dockOn$delegate3;
                    $dirty = $dirty3;
                    showPackDialog$delegate = showPackDialog$delegate2;
                    edgePickRight$delegate = mutableState6;
                    iconShape$delegate = mutableState4;
                    page$delegate2 = mutableState5;
                    labelsOn$delegate = page$delegate3;
                    showThemeDialog$delegate = page$delegate4;
                    dockOn$delegate = page$delegate5;
                    context = context2;
                    labelsOn$delegate2 = mutableState3;
                    homeWeekOn$delegate = mutableState2;
                    $composer8.startReplaceGroup(1385183831);
                    $composer8.endReplaceGroup();
                    Unit unit113 = Unit.INSTANCE;
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(28)), $composer8, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    $composer8.startReplaceGroup(1312984762);
                    ComposerKt.sourceInformation($composer8, "880@32174L153,885@32353L27,878@32093L297");
                    if (SettingsScreen$lambda$79(showThemeDialog$delegate)) {
                        String currentId6 = ThemeState.INSTANCE.getCurrentId();
                        $composer8.startReplaceGroup(1312988165);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        boolean zChangedInstance6 = $composer8.changedInstance(context);
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv4 = zChangedInstance6 | z2;
                        it$iv10 = $composer8.rememberedValue();
                        if (invalid$iv4) {
                            iconFrame$delegate = page$delegate2;
                            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                value$iv63 = it$iv10;
                                edgePickRight$delegate2 = showThemeDialog$delegate;
                            }
                            Function1 function1112 = (Function1) value$iv63;
                            $composer8.endReplaceGroup();
                            $composer8.startReplaceGroup(1312993767);
                            ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                            it$iv11 = $composer8.rememberedValue();
                            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                                value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                    }
                                };
                                $composer8.updateRememberedValue(value$iv64);
                            } else {
                                value$iv64 = it$iv11;
                            }
                            $composer8.endReplaceGroup();
                            ThemeDialog(currentId6, function1112, (Function0) value$iv64, $composer8, 384);
                        } else {
                            iconFrame$delegate = page$delegate2;
                        }
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                        value$iv63 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$205$lambda$204(context, mainActivity, edgePickRight$delegate2, (ColorTheme) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv63);
                        Function1 function1113 = (Function1) value$iv63;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1312993767);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        it$iv11 = $composer8.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            value$iv64 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$207$lambda$206(edgePickRight$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv64);
                        } else {
                            value$iv64 = it$iv11;
                        }
                        $composer8.endReplaceGroup();
                        ThemeDialog(currentId6, function1113, (Function0) value$iv64, $composer8, 384);
                    } else {
                        iconFrame$delegate = page$delegate2;
                        edgePickRight$delegate = edgePickRight$delegate;
                        edgePickRight$delegate2 = showThemeDialog$delegate;
                    }
                    $composer8.endReplaceGroup();
                    $composer8.startReplaceGroup(1312995618);
                    ComposerKt.sourceInformation($composer8, "892@32533L142,897@32701L26,889@32431L306");
                    if (SettingsScreen$lambda$76(showPackDialog$delegate)) {
                        List<IconPackInfo> listSettingsScreen$lambda$78 = SettingsScreen$lambda$73(packList$delegate);
                        String strSettingsScreen$lambda$47 = SettingsScreen$lambda$41(mutableState);
                        $composer8.startReplaceGroup(1312999642);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv3 = $composer8.changedInstance(prefs2);
                        Object it$iv3112 = $composer8.rememberedValue();
                        if (invalid$iv3) {
                            break;
                        }
                        iconPack$delegate = mutableState;
                        showThemeDialog$delegate2 = showPackDialog$delegate;
                        value$iv61 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsKt.SettingsScreen$lambda$209$lambda$208(prefs2, iconPack$delegate, showThemeDialog$delegate2, (String) obj);
                            }
                        };
                        $composer8.updateRememberedValue(value$iv61);
                        Function1 function1114 = (Function1) value$iv61;
                        $composer8.endReplaceGroup();
                        $composer8.startReplaceGroup(1313004902);
                        ComposerKt.sourceInformation($composer8, "CC(remember):Settings.kt#9igjgp");
                        value$iv62 = $composer8.rememberedValue();
                        if (value$iv62 == Composer.INSTANCE.getEmpty()) {
                            value$iv62 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$211$lambda$210(showThemeDialog$delegate2);
                                }
                            };
                            $composer8.updateRememberedValue(value$iv62);
                        }
                        $composer8.endReplaceGroup();
                        IconPackDialog(listSettingsScreen$lambda$78, strSettingsScreen$lambda$47, function1114, (Function0) value$iv62, $composer8, 3072);
                    } else {
                        edgePickRight$delegate2 = edgePickRight$delegate2;
                    }
                    r8.endReplaceGroup();
                    boolSettingsScreen$lambda$91 = SettingsScreen$lambda$91(edgePickRight$delegate);
                    r8.startReplaceGroup(1313007528);
                    ComposerKt.sourceInformation(r8, "*905@32938L427,919@33391L24,901@32786L639");
                    if (boolSettingsScreen$lambda$91 == null) {
                        right = boolSettingsScreen$lambda$91.booleanValue();
                        List<AppEntry> listSettingsScreen$lambda$810 = SettingsScreen$lambda$82(appList$delegate);
                        if (right) {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$85(edgePickRight$delegate3);
                        } else {
                            strSettingsScreen$lambda$88 = SettingsScreen$lambda$88(edgeLeft$delegate);
                        }
                        String str116 = strSettingsScreen$lambda$88;
                        r8.startReplaceGroup(1845828758);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        invalid$iv = r8.changed(right) | r8.changedInstance(prefs2);
                        Object it$iv3113 = r8.rememberedValue();
                        if (invalid$iv) {
                            final Prefs prefs12 = prefs2;
                            final MutableState mutableState16 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs12, edgePickRight$delegate3, edgeLeft$delegate, mutableState16, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        } else {
                            final Prefs prefs13 = prefs2;
                            final MutableState mutableState17 = edgePickRight$delegate;
                            value$iv50 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$213$lambda$212(right, prefs13, edgePickRight$delegate3, edgeLeft$delegate, mutableState17, (String) obj);
                                }
                            };
                            r8.updateRememberedValue(value$iv50);
                        }
                        Function1 function1115 = (Function1) value$iv50;
                        r8.endReplaceGroup();
                        r8.startReplaceGroup(1845842851);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv = r8.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv51 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$216$lambda$215$lambda$214(edgePickRight$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv51);
                        } else {
                            value$iv51 = it$iv;
                        }
                        r8.endReplaceGroup();
                        EdgeSwipeAppDialog(listSettingsScreen$lambda$810, right, str116, function1115, (Function0) value$iv51, r8, 24576);
                        Unit unit114 = Unit.INSTANCE;
                        Unit unit115 = Unit.INSTANCE;
                    }
                    r8.endReplaceGroup();
                    r8.startReplaceGroup(1313030321);
                    ComposerKt.sourceInformation(r8, "923@33488L73,927@33614L31,951@34593L394,961@35017L285,934@33860L703,926@33570L1785");
                    if (SettingsScreen$lambda$104(dockOn$delegate)) {
                        r8.startReplaceGroup(1313030133);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv8 = r8.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv59 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.token(context), null, 2, null);
                            r8.updateRememberedValue(value$iv59);
                        } else {
                            value$iv59 = it$iv8;
                        }
                        MutableState tokenText$delegate6 = (MutableState) value$iv59;
                        r8.endReplaceGroup();
                        long jM7128getPaper0d7_KjU16 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        r8.startReplaceGroup(1313034123);
                        ComposerKt.sourceInformation(r8, "CC(remember):Settings.kt#9igjgp");
                        it$iv9 = r8.rememberedValue();
                        if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv60 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$221$lambda$220(dockOn$delegate);
                                }
                            };
                            r8.updateRememberedValue(value$iv60);
                        } else {
                            value$iv60 = it$iv9;
                        }
                        r8.endReplaceGroup();
                        z = false;
                        $composer2 = $composer8;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv60, ComposableLambdaKt.rememberComposableLambda(-306458910, true, new AnonymousClass16(context, tokenText$delegate6, syncTokenSet$delegate, dockOn$delegate), r8, 54), null, ComposableLambdaKt.rememberComposableLambda(1857157664, true, new AnonymousClass17(dockOn$delegate), r8, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6856getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(807615229, true, new AnonymousClass18(tokenText$delegate6), r8, 54), null, jM7128getPaper0d7_KjU16, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $composer2 = r8;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1313091956);
                    ComposerKt.sourceInformation($composer3, "975@35416L72,979@35541L30,1001@36384L409,1012@36823L284,986@35787L567,978@35497L1663");
                    if (SettingsScreen$lambda$107(showSyncRepoDialog$delegate3)) {
                        $composer3.startReplaceGroup(1313091828);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv57 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.repo(context), null, 2, null);
                            $composer3.updateRememberedValue(value$iv57);
                        } else {
                            value$iv57 = it$iv6;
                        }
                        MutableState repoText$delegate6 = (MutableState) value$iv57;
                        $composer3.endReplaceGroup();
                        long jM7128getPaper0d7_KjU17 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer3.startReplaceGroup(1313095786);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Settings.kt#9igjgp");
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda47
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$226$lambda$225(showSyncRepoDialog$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv58);
                        } else {
                            showSyncRepoDialog$delegate2 = showSyncRepoDialog$delegate3;
                            value$iv58 = it$iv7;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        str2 = "CC(remember):Settings.kt#9igjgp";
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv58, ComposableLambdaKt.rememberComposableLambda(-835377949, true, new AnonymousClass20(context, repoText$delegate6, showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1328238625, true, new AnonymousClass21(showSyncRepoDialog$delegate2), $composer3, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6859getLambda8$app_debug(), ComposableLambdaKt.rememberComposableLambda(278696190, true, new AnonymousClass22(repoText$delegate6), $composer3, 54), null, jM7128getPaper0d7_KjU17, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16020);
                    } else {
                        $composer4 = $composer3;
                        str2 = r14;
                    }
                    $composer4.endReplaceGroup();
                    $composer5 = $composer4;
                    $composer5.startReplaceGroup(1313149553);
                    ComposerKt.sourceInformation($composer5, "1026@37221L78,1030@37352L30,1052@38160L275,1060@38465L284,1037@37598L532,1029@37308L1494");
                    if (SettingsScreen$lambda$110(showSyncNameDialog$delegate4)) {
                        $composer5.startReplaceGroup(1313149594);
                        String str117 = str2;
                        ComposerKt.sourceInformation($composer5, str117);
                        it$iv4 = $composer5.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SyncStore.INSTANCE.deviceName(context), null, 2, null);
                            $composer5.updateRememberedValue(value$iv55);
                        } else {
                            value$iv55 = it$iv4;
                        }
                        MutableState nameText$delegate6 = (MutableState) value$iv55;
                        $composer5.endReplaceGroup();
                        long jM7128getPaper0d7_KjU18 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
                        $composer5.startReplaceGroup(1313153738);
                        ComposerKt.sourceInformation($composer5, str117);
                        it$iv5 = $composer5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda48
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$231$lambda$230(showSyncNameDialog$delegate2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv56);
                        } else {
                            showSyncNameDialog$delegate2 = showSyncNameDialog$delegate4;
                            value$iv56 = it$iv5;
                        }
                        $composer5.endReplaceGroup();
                        $composer6 = $composer5;
                        str3 = str117;
                        AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv56, ComposableLambdaKt.rememberComposableLambda(-1364296988, true, new AnonymousClass24(context, nameText$delegate6, showSyncNameDialog$delegate2), $composer5, 54), null, ComposableLambdaKt.rememberComposableLambda(799319586, true, new AnonymousClass25(showSyncNameDialog$delegate2), $composer5, 54), null, ComposableSingletons$SettingsKt.INSTANCE.m6847getLambda11$app_debug(), ComposableLambdaKt.rememberComposableLambda(-250222849, true, new AnonymousClass26(nameText$delegate6), $composer5, 54), null, jM7128getPaper0d7_KjU18, 0L, 0L, 0L, 0.0f, null, $composer6, 1772598, 0, 16020);
                    } else {
                        $composer6 = $composer5;
                        str3 = str2;
                    }
                    $composer6.endReplaceGroup();
                    if (SettingsScreen$lambda$94(showInfoEditor$delegate3)) {
                        $composer7 = $composer6;
                        $composer7.startReplaceGroup(1313202056);
                        String str118 = str3;
                        ComposerKt.sourceInformation($composer7, str118);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv52 = InfoCardStore.INSTANCE.load(context);
                            $composer7.updateRememberedValue(value$iv52);
                        } else {
                            value$iv52 = it$iv2;
                        }
                        List editorCards6 = (List) value$iv52;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313206923);
                        ComposerKt.sourceInformation($composer7, str118);
                        invalid$iv2 = $composer7.changedInstance(context);
                        Object it$iv3114 = $composer7.rememberedValue();
                        if (invalid$iv2) {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        } else {
                            value$iv53 = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SettingsKt.SettingsScreen$lambda$234$lambda$233(context, (List) obj);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv53);
                        }
                        Function1 function1116 = (Function1) value$iv53;
                        $composer7.endReplaceGroup();
                        $composer7.startReplaceGroup(1313209916);
                        ComposerKt.sourceInformation($composer7, str118);
                        it$iv3 = $composer7.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final MutableState showInfoEditor$delegate9 = showInfoEditor$delegate3;
                            final MutableState homeNewsOn$delegate7 = homeNewsOn$delegate;
                            final MutableState homeWeekOn$delegate7 = labelsOn$delegate2;
                            value$iv54 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SettingsKt.SettingsScreen$lambda$236$lambda$235(showInfoEditor$delegate9, homeWeekOn$delegate7, homeNewsOn$delegate7);
                                }
                            };
                            $composer7.updateRememberedValue(value$iv54);
                        } else {
                            value$iv54 = it$iv3;
                        }
                        $composer7.endReplaceGroup();
                        InfoCardEditorKt.InfoCardEditorDialog(editorCards6, function1116, (Function0) value$iv54, $composer7, 384);
                    } else {
                        $composer7 = $composer6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
            }
        } else {
            $composer8.skipToGroupEnd();
            $composer7 = $composer8;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer7.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.SettingsScreen$lambda$237(activity, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int SettingsScreen$lambda$22(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    private static final void SettingsScreen$lambda$23(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SettingsScreen$lambda$27$lambda$26(final LifecycleOwner $lifecycleOwner, final MutableState $refresh$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver obs = new LifecycleEventObserver() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda68
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                SettingsKt.SettingsScreen$lambda$27$lambda$26$lambda$24($refresh$delegate, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(obs);
        return new DisposableEffectResult() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$lambda$27$lambda$26$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(obs);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$27$lambda$26$lambda$24(MutableState $refresh$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event e) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e == Lifecycle.Event.ON_RESUME) {
            SettingsScreen$lambda$23($refresh$delegate, SettingsScreen$lambda$22($refresh$delegate) + 1);
        }
    }

    private static final String SettingsScreen$lambda$29(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SettingsScreen$lambda$32(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$35(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SettingsScreen$lambda$38(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String SettingsScreen$lambda$41(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SettingsScreen$lambda$45(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$48(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$51(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$54(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$57(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$60(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$63(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$64(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final IconShape SettingsScreen$lambda$67(MutableState<IconShape> mutableState) {
        MutableState<IconShape> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SettingsScreen$lambda$70(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<IconPackInfo> SettingsScreen$lambda$73(MutableState<List<IconPackInfo>> mutableState) {
        MutableState<List<IconPackInfo>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SettingsScreen$lambda$76(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$79(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$80(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<AppEntry> SettingsScreen$lambda$82(MutableState<List<AppEntry>> mutableState) {
        MutableState<List<AppEntry>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String SettingsScreen$lambda$85(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String SettingsScreen$lambda$88(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final Boolean SettingsScreen$lambda$91(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean SettingsScreen$lambda$94(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$95(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$98(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$99(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$101(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$102(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$104(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$105(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$107(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$108(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$110(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$111(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SettingsScreen$lambda$117(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$120$lambda$119(MainActivity $activity, MutableState $page$delegate) {
        if (Intrinsics.areEqual(SettingsScreen$lambda$117($page$delegate), "top")) {
            $activity.closeSettings();
        } else {
            $page$delegate.setValue("top");
        }
        return Unit.INSTANCE;
    }

    private static final void SettingsScreen$openSystem(Context context, Intent intent) {
        try {
            context.startActivity(intent.addFlags(268435456));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$125$lambda$122$lambda$121(MainActivity $activity) {
        $activity.closeSettings();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$125$lambda$124$lambda$123(MutableState $page$delegate) {
        $page$delegate.setValue("top");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$127$lambda$126(MutableState $page$delegate) {
        $page$delegate.setValue("display");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$129$lambda$128(MainActivity $activity) {
        $activity.openFocusSettings();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$131$lambda$130(MutableState $page$delegate) {
        $page$delegate.setValue("perms");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$133$lambda$132(MutableState $page$delegate) {
        $page$delegate.setValue("update");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$135$lambda$134(MutableState $page$delegate) {
        $page$delegate.setValue("sync");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$137$lambda$136(Prefs $prefs, Context $context, MutableState $dockOn$delegate) {
        SettingsScreen$lambda$36($dockOn$delegate, !SettingsScreen$lambda$35($dockOn$delegate));
        $prefs.putBool("overlayDock", SettingsScreen$lambda$35($dockOn$delegate));
        if (SettingsScreen$lambda$35($dockOn$delegate)) {
            OverlayDockService.INSTANCE.startIfEnabled($context);
        } else {
            OverlayDockService.INSTANCE.stop($context);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$139$lambda$138(Prefs $prefs, MutableState $dockMode$delegate) {
        String strSettingsScreen$lambda$29 = SettingsScreen$lambda$29($dockMode$delegate);
        String str = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
        if (Intrinsics.areEqual(strSettingsScreen$lambda$29, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            str = "always";
        } else if (Intrinsics.areEqual(strSettingsScreen$lambda$29, "always")) {
            str = "summon";
        }
        $dockMode$delegate.setValue(str);
        $prefs.putString("dock_mode", SettingsScreen$lambda$29($dockMode$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$141$lambda$140(Prefs $prefs, MutableState $triggerSize$delegate) {
        String strSettingsScreen$lambda$38 = SettingsScreen$lambda$38($triggerSize$delegate);
        String str = "standard";
        if (Intrinsics.areEqual(strSettingsScreen$lambda$38, "standard")) {
            str = "large";
        } else if (Intrinsics.areEqual(strSettingsScreen$lambda$38, "large")) {
            str = "xlarge";
        }
        $triggerSize$delegate.setValue(str);
        $prefs.putString("trigger_size", SettingsScreen$lambda$38($triggerSize$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$143$lambda$142(MutableState $showThemeDialog$delegate) {
        SettingsScreen$lambda$80($showThemeDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$146$lambda$145(MutableState $showPackDialog$delegate) {
        SettingsScreen$lambda$77($showPackDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$148$lambda$147(Context $context, MutableState $labelsOn$delegate) {
        SettingsScreen$lambda$46($labelsOn$delegate, !SettingsScreen$lambda$45($labelsOn$delegate));
        HomeDisplay.INSTANCE.set($context, "quick_show_labels", SettingsScreen$lambda$45($labelsOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$150$lambda$149(Context $context, MutableState $homeAppsOn$delegate) {
        SettingsScreen$lambda$49($homeAppsOn$delegate, !SettingsScreen$lambda$48($homeAppsOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_apps", SettingsScreen$lambda$48($homeAppsOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$152$lambda$151(Context $context, MutableState $homeWeekOn$delegate) {
        SettingsScreen$lambda$52($homeWeekOn$delegate, !SettingsScreen$lambda$51($homeWeekOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_week", SettingsScreen$lambda$51($homeWeekOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$154$lambda$153(Context $context, MutableState $homeNewsOn$delegate) {
        SettingsScreen$lambda$55($homeNewsOn$delegate, !SettingsScreen$lambda$54($homeNewsOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_news", SettingsScreen$lambda$54($homeNewsOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$156$lambda$155(Context $context, MutableState $homeFocusOn$delegate) {
        SettingsScreen$lambda$58($homeFocusOn$delegate, !SettingsScreen$lambda$57($homeFocusOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_focus", SettingsScreen$lambda$57($homeFocusOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$158$lambda$157(Context $context, MutableState $homeMapOn$delegate) {
        SettingsScreen$lambda$61($homeMapOn$delegate, !SettingsScreen$lambda$60($homeMapOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_map", SettingsScreen$lambda$60($homeMapOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$160$lambda$159(Context $context, MutableState $homeWidgetsOn$delegate) {
        SettingsScreen$lambda$64($homeWidgetsOn$delegate, !SettingsScreen$lambda$63($homeWidgetsOn$delegate));
        HomeDisplay.INSTANCE.set($context, "home_show_widgets", SettingsScreen$lambda$63($homeWidgetsOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$167$lambda$162$lambda$161(Context $context, MutableState $iconShape$delegate) {
        $iconShape$delegate.setValue(IconShape.CIRCLE);
        IconStyle.INSTANCE.setShape($context, IconShape.CIRCLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$167$lambda$164$lambda$163(Context $context, MutableState $iconShape$delegate) {
        $iconShape$delegate.setValue(IconShape.ROUNDED);
        IconStyle.INSTANCE.setShape($context, IconShape.ROUNDED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$167$lambda$166$lambda$165(Context $context, MutableState $iconShape$delegate) {
        $iconShape$delegate.setValue(IconShape.SQUARE);
        IconStyle.INSTANCE.setShape($context, IconShape.SQUARE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$171$lambda$170$lambda$169(Context $context, MutableState $iconFrame$delegate, boolean v) {
        SettingsScreen$lambda$71($iconFrame$delegate, v);
        IconStyle.INSTANCE.setFrame($context, v);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$176$lambda$175(MutableState $edgePickRight$delegate) {
        $edgePickRight$delegate.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$178$lambda$177(MutableState $edgePickRight$delegate) {
        $edgePickRight$delegate.setValue(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$180$lambda$179(MutableState $showInfoEditor$delegate) {
        SettingsScreen$lambda$95($showInfoEditor$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$182$lambda$181(Context $context) {
        SettingsScreen$openSystem($context, new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$184$lambda$183(Context $context) {
        SettingsScreen$openSystem($context, new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$186$lambda$185(Context $context) {
        SettingsScreen$openSystem($context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + $context.getPackageName())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$188$lambda$187(Context $context) {
        SettingsScreen$openSystem($context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + $context.getPackageName())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$190$lambda$189(Prefs $prefs, MutableState $updateAuto$delegate) {
        SettingsScreen$lambda$33($updateAuto$delegate, !SettingsScreen$lambda$32($updateAuto$delegate));
        $prefs.putBool("update_auto", SettingsScreen$lambda$32($updateAuto$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$192$lambda$191(Context $context) {
        Updater.INSTANCE.checkNow($context, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$194$lambda$193(Context $context, MutableState $syncOn$delegate) {
        SettingsScreen$lambda$99($syncOn$delegate, !SettingsScreen$lambda$98($syncOn$delegate));
        SyncStore.INSTANCE.setEnabled($context, SettingsScreen$lambda$98($syncOn$delegate));
        if (SettingsScreen$lambda$98($syncOn$delegate)) {
            SyncManager.INSTANCE.syncNow($context, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$196$lambda$195(MutableState $showSyncTokenDialog$delegate) {
        SettingsScreen$lambda$105($showSyncTokenDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$198$lambda$197(MutableState $showSyncRepoDialog$delegate) {
        SettingsScreen$lambda$108($showSyncRepoDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$200$lambda$199(MutableState $showSyncNameDialog$delegate) {
        SettingsScreen$lambda$111($showSyncNameDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$203$lambda$202$lambda$201(Context $context) {
        SyncManager.INSTANCE.syncNow($context, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$205$lambda$204(Context $context, MainActivity $activity, MutableState $showThemeDialog$delegate, ColorTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        ThemeKt.applyColorTheme$default($context, theme, false, 4, null);
        $activity.hideStatusBar();
        SettingsScreen$lambda$80($showThemeDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$207$lambda$206(MutableState $showThemeDialog$delegate) {
        SettingsScreen$lambda$80($showThemeDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$209$lambda$208(Prefs $prefs, MutableState $iconPack$delegate, MutableState $showPackDialog$delegate, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        $iconPack$delegate.setValue(pkg);
        $prefs.putString(IconPack.PREF_KEY, pkg);
        SettingsScreen$lambda$77($showPackDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$211$lambda$210(MutableState $showPackDialog$delegate) {
        SettingsScreen$lambda$77($showPackDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$216$lambda$213$lambda$212(boolean $right, Prefs $prefs, MutableState $edgeRight$delegate, MutableState $edgeLeft$delegate, MutableState $edgePickRight$delegate, String pkg) {
        if ($right) {
            $edgeRight$delegate.setValue(pkg);
            $prefs.putString("edge_swipe_right", pkg != null ? pkg : "");
        } else {
            $edgeLeft$delegate.setValue(pkg);
            $prefs.putString("edge_swipe_left", pkg != null ? pkg : "");
        }
        $edgePickRight$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$216$lambda$215$lambda$214(MutableState $edgePickRight$delegate) {
        $edgePickRight$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsScreen$lambda$218(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$219(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$221$lambda$220(MutableState $showSyncTokenDialog$delegate) {
        SettingsScreen$lambda$105($showSyncTokenDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$18, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass18 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $tokenText$delegate;

        AnonymousClass18(MutableState<String> mutableState) {
            this.$tokenText$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C935@33878L671:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(807615229, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:935)");
                }
                final MutableState<String> mutableState = this.$tokenText$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 897666889, "C936@33907L200,940@34128L30,943@34281L18,941@34179L352:Settings.kt#xib241");
                TextKt.m2373Text4IGK_g("同期リポジトリだけに Contents の読み書きができる、細かい権限のトークンを貼ってください。トークンはこの端末の中にだけ保存され、同期されることはありません。", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                String strSettingsScreen$lambda$218 = SettingsKt.SettingsScreen$lambda$218(mutableState);
                PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1830083676);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$18$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsKt.AnonymousClass18.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strSettingsScreen$lambda$218, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) passwordVisualTransformation, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 432, 12582912, 0, 8241144);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $tokenText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SettingsKt.SettingsScreen$lambda$219($tokenText$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$16, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass16 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $showSyncTokenDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $syncTokenSet$delegate;
        final /* synthetic */ MutableState<String> $tokenText$delegate;

        AnonymousClass16(Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$context = context;
            this.$tokenText$delegate = mutableState;
            this.$syncTokenSet$delegate = mutableState2;
            this.$showSyncTokenDialog$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C952@34632L248,952@34611L362:Settings.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-306458910, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:952)");
            }
            $composer.startReplaceGroup(1845882787);
            ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<String> mutableState = this.$tokenText$delegate;
            final MutableState<Boolean> mutableState2 = this.$syncTokenSet$delegate;
            final MutableState<Boolean> mutableState3 = this.$showSyncTokenDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$16$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.AnonymousClass16.invoke$lambda$1$lambda$0(context, mutableState, mutableState2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6854getLambda3$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $tokenText$delegate, MutableState $syncTokenSet$delegate, MutableState $showSyncTokenDialog$delegate) {
            SyncStore.INSTANCE.setToken($context, SettingsKt.SettingsScreen$lambda$218($tokenText$delegate));
            SettingsKt.SettingsScreen$lambda$102($syncTokenSet$delegate, !StringsKt.isBlank(SettingsKt.SettingsScreen$lambda$218($tokenText$delegate)));
            SettingsKt.SettingsScreen$lambda$105($showSyncTokenDialog$delegate, false);
            SyncManager.INSTANCE.syncNow($context, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$17, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showSyncTokenDialog$delegate;

        AnonymousClass17(MutableState<Boolean> mutableState) {
            this.$showSyncTokenDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C963@35077L31,962@35035L253:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1857157664, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:962)");
                }
                $composer.startReplaceGroup(1845896810);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showSyncTokenDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$17$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.AnonymousClass17.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6855getLambda4$app_debug(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showSyncTokenDialog$delegate) {
            SettingsKt.SettingsScreen$lambda$105($showSyncTokenDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsScreen$lambda$223(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$224(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$226$lambda$225(MutableState $showSyncRepoDialog$delegate) {
        SettingsScreen$lambda$108($showSyncRepoDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$22, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass22 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $repoText$delegate;

        AnonymousClass22(MutableState<String> mutableState) {
            this.$repoText$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C987@35805L535:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(278696190, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:987)");
                }
                final MutableState<String> mutableState = this.$repoText$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 899574257, "C988@35834L173,992@36028L30,995@36180L17,993@36079L243:Settings.kt#xib241");
                TextKt.m2373Text4IGK_g("owner/name の形で入力してください。このリポジトリの sync.json が同期の置き場になります。", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                String strSettingsScreen$lambda$223 = SettingsKt.SettingsScreen$lambda$223(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1830144443);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$22$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsKt.AnonymousClass22.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strSettingsScreen$lambda$223, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 432, 12582912, 0, 8257528);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $repoText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SettingsKt.SettingsScreen$lambda$224($repoText$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$20, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass20 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $repoText$delegate;
        final /* synthetic */ MutableState<Boolean> $showSyncRepoDialog$delegate;

        AnonymousClass20(Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$context = context;
            this.$repoText$delegate = mutableState;
            this.$showSyncRepoDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1002@36423L263,1002@36402L377:Settings.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-835377949, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:1002)");
            }
            $composer.startReplaceGroup(1845940114);
            ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<String> mutableState = this.$repoText$delegate;
            final MutableState<Boolean> mutableState2 = this.$showSyncRepoDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$20$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.AnonymousClass20.invoke$lambda$1$lambda$0(context, mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6857getLambda6$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $repoText$delegate, MutableState $showSyncRepoDialog$delegate) {
            if (StringsKt.contains$default((CharSequence) SettingsKt.SettingsScreen$lambda$223($repoText$delegate), (CharSequence) "/", false, 2, (Object) null)) {
                SyncStore.INSTANCE.setRepo($context, SettingsKt.SettingsScreen$lambda$223($repoText$delegate));
            }
            SettingsKt.SettingsScreen$lambda$108($showSyncRepoDialog$delegate, false);
            SyncManager.INSTANCE.syncNow($context, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$21, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass21 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showSyncRepoDialog$delegate;

        AnonymousClass21(MutableState<Boolean> mutableState) {
            this.$showSyncRepoDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1014@36883L30,1013@36841L252:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1328238625, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:1013)");
                }
                $composer.startReplaceGroup(1845954601);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showSyncRepoDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$21$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.AnonymousClass21.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6858getLambda7$app_debug(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showSyncRepoDialog$delegate) {
            SettingsKt.SettingsScreen$lambda$108($showSyncRepoDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsScreen$lambda$228(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$229(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$231$lambda$230(MutableState $showSyncNameDialog$delegate) {
        SettingsScreen$lambda$111($showSyncNameDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$26, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass26 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $nameText$delegate;

        AnonymousClass26(MutableState<String> mutableState) {
            this.$nameText$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1038@37616L500:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-250222849, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:1038)");
                }
                final MutableState<String> mutableState = this.$nameText$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 901369684, "C1039@37645L138,1043@37804L30,1046@37956L17,1044@37855L243:Settings.kt#xib241");
                TextKt.m2373Text4IGK_g("同期のコミットメッセージに出る名前です。", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                String strSettingsScreen$lambda$228 = SettingsKt.SettingsScreen$lambda$228(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1830201275);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$26$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsKt.AnonymousClass26.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strSettingsScreen$lambda$228, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 432, 12582912, 0, 8257528);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $nameText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SettingsKt.SettingsScreen$lambda$229($nameText$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$24, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass24 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $nameText$delegate;
        final /* synthetic */ MutableState<Boolean> $showSyncNameDialog$delegate;

        AnonymousClass24(Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$context = context;
            this.$nameText$delegate = mutableState;
            this.$showSyncNameDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1053@38199L129,1053@38178L243:Settings.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1364296988, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:1053)");
            }
            $composer.startReplaceGroup(1845996812);
            ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<String> mutableState = this.$nameText$delegate;
            final MutableState<Boolean> mutableState2 = this.$showSyncNameDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$24$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.AnonymousClass24.invoke$lambda$1$lambda$0(context, mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6860getLambda9$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $nameText$delegate, MutableState $showSyncNameDialog$delegate) {
            SyncStore.INSTANCE.setDeviceName($context, SettingsKt.SettingsScreen$lambda$228($nameText$delegate));
            SettingsKt.SettingsScreen$lambda$111($showSyncNameDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$25, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass25 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showSyncNameDialog$delegate;

        AnonymousClass25(MutableState<Boolean> mutableState) {
            this.$showSyncNameDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1062@38525L30,1061@38483L252:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(799319586, $changed, -1, "com.qnaiv.folddesktop.SettingsScreen.<anonymous> (Settings.kt:1061)");
                }
                $composer.startReplaceGroup(1846007145);
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showSyncNameDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$SettingsScreen$25$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.AnonymousClass25.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6846getLambda10$app_debug(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showSyncNameDialog$delegate) {
            SettingsKt.SettingsScreen$lambda$111($showSyncNameDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$234$lambda$233(Context $context, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InfoCardStore.INSTANCE.save($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$236$lambda$235(MutableState $showInfoEditor$delegate, MutableState $homeWeekOn$delegate, MutableState $homeNewsOn$delegate) {
        SettingsScreen$lambda$95($showInfoEditor$delegate, false);
        SettingsScreen$lambda$52($homeWeekOn$delegate, HomeDisplay.INSTANCE.getShowWeek());
        SettingsScreen$lambda$55($homeNewsOn$delegate, HomeDisplay.INSTANCE.getShowNews());
        return Unit.INSTANCE;
    }

    private static final void ThemeDialog(final String selected, final Function1<? super ColorTheme, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1571984909);
        ComposerKt.sourceInformation($composer3, "C(ThemeDialog)P(2,1)1122@40364L140,1113@40057L281,1105@39821L728:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(selected) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1571984909, $dirty2, -1, "com.qnaiv.folddesktop.ThemeDialog (Settings.kt:1104)");
            }
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1563554757, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.SettingsKt.ThemeDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C1123@40378L116:Settings.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1563554757, $changed2, -1, "com.qnaiv.folddesktop.ThemeDialog.<anonymous> (Settings.kt:1123)");
                        }
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6848getLambda12$app_debug(), $composer4, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6849getLambda13$app_debug(), ComposableLambdaKt.rememberComposableLambda(134951104, true, new C06612(selected, function1), $composer3, 54), null, Ledger.INSTANCE.m7128getPaper0d7_KjU(), 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 6) & 14) | 1769520, 0, 16028);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.ThemeDialog$lambda$238(selected, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$ThemeDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C06612 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<ColorTheme, Unit> $onSelect;
        final /* synthetic */ String $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C06612(String str, Function1<? super ColorTheme, Unit> function1) {
            this.$selected = str;
            this.$onSelect = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C1114@40102L21,1114@40071L257:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(134951104, $changed, -1, "com.qnaiv.folddesktop.ThemeDialog.<anonymous> (Settings.kt:1114)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                String str = this.$selected;
                final Function1<ColorTheme, Unit> function1 = this.$onSelect;
                int $changed$iv = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1417396487, "C:Settings.kt#xib241");
                $composer.startReplaceGroup(877006832);
                ComposerKt.sourceInformation($composer, "*1116@40233L63,1116@40195L101");
                Iterable $this$forEach$iv = ThemeKt.getColorThemes();
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final ColorTheme theme = (ColorTheme) element$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    boolean zAreEqual = Intrinsics.areEqual(str, theme.getId());
                    String str2 = str;
                    $composer.startReplaceGroup(1654009904);
                    ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(theme);
                    int $changed$iv2 = $changed$iv;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$ThemeDialog$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsKt.C06612.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function1, theme);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsKt.ThemeRow(theme, zAreEqual, (Function0) value$iv, $composer, 0);
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    str = str2;
                    $changed$iv = $changed$iv2;
                    function1 = function1;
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
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onSelect, ColorTheme $theme) {
            $onSelect.invoke($theme);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThemeRow(final ColorTheme theme, final boolean checked, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        FontWeight normal;
        Composer $composer2 = $composer.startRestartGroup(-1554308261);
        ComposerKt.sourceInformation($composer2, "C(ThemeRow)P(2)1136@40703L13,1135@40656L1033:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(theme) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(checked) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1554308261, $dirty, -1, "com.qnaiv.folddesktop.ThemeRow (Settings.kt:1134)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-569385029);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = ($dirty & 896) == 256;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.ThemeRow$lambda$240$lambda$239(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(9), 1, null);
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            RowScope $this$ThemeRow_u24lambda_u24243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -136576738, "C1140@40827L420,1153@41256L29,1154@41294L289:Settings.kt#xib241");
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            int $i$f$Row = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, $i$f$Row);
            int $changed$iv$iv2 = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 462383119, "C:Settings.kt#xib241");
            $composer2.startReplaceGroup(-400722723);
            ComposerKt.sourceInformation($composer2, "*1145@40997L181,1150@41195L28");
            Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(theme.m6684getPaper0d7_KjU()), Color.m3830boximpl(theme.m6693getSurface0d7_KjU()), Color.m3830boximpl(theme.m6671getDeep0d7_KjU()), Color.m3830boximpl(theme.m6653getAccent0d7_KjU()), Color.m3830boximpl(theme.m6670getDark0d7_KjU())});
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                int compositeKeyHash$iv$iv3 = compositeKeyHash$iv$iv2;
                long col = ((Color) element$iv).m3850unboximpl();
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(20)), col, RoundedCornerShapeKt.getCircleShape());
                float fM6299constructorimpl = Dp.m6299constructorimpl(1);
                long col2 = Ledger.INSTANCE.m7120getHair0d7_KjU();
                BoxKt.Box(BorderKt.m247borderxT4_qwU(modifierM235backgroundbw27NRU, fM6299constructorimpl, col2, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(4)), $composer2, 6);
                compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv3;
                materialized$iv$iv2 = materialized$iv$iv2;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv2;
                $changed$iv$iv$iv2 = $changed$iv$iv$iv2;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            String label = theme.getLabel();
            Ledger ledger = Ledger.INSTANCE;
            long jM7099getAccent0d7_KjU = checked ? ledger.m7099getAccent0d7_KjU() : ledger.m7123getInk0d7_KjU();
            long sp = TextUnitKt.getSp(13.5d);
            if (checked) {
                normal = FontWeight.INSTANCE.getBold();
            } else {
                normal = FontWeight.INSTANCE.getNormal();
            }
            TextKt.m2373Text4IGK_g(label, RowScope.weight$default($this$ThemeRow_u24lambda_u24243, Modifier.INSTANCE, 1.0f, false, 2, null), jM7099getAccent0d7_KjU, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131024);
            $composer2.startReplaceGroup(-1805497304);
            ComposerKt.sourceInformation($composer2, "1164@41619L54");
            if (checked) {
                TextKt.m2373Text4IGK_g("使用中", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.ThemeRow$lambda$244(theme, checked, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeRow$lambda$240$lambda$239(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void IconPackDialog(final List<IconPackInfo> list, final String selected, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1016693380);
        ComposerKt.sourceInformation($composer2, "C(IconPackDialog)P(2,3,1)1203@42955L140,1188@42344L585,1180@42107L1033:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1016693380, $dirty2, -1, "com.qnaiv.folddesktop.IconPackDialog (Settings.kt:1179)");
            }
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1164203972, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.SettingsKt.IconPackDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C1204@42969L116:Settings.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1164203972, $changed2, -1, "com.qnaiv.folddesktop.IconPackDialog.<anonymous> (Settings.kt:1204)");
                        }
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6850getLambda14$app_debug(), $composer3, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6851getLambda15$app_debug(), ComposableLambdaKt.rememberComposableLambda(-993319095, true, new C06592(selected, function1, list), $composer2, 54), null, Ledger.INSTANCE.m7128getPaper0d7_KjU(), 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 9) & 14) | 1769520, 0, 16028);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.IconPackDialog$lambda$245(list, selected, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$IconPackDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C06592 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ List<IconPackInfo> $packs;
        final /* synthetic */ String $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C06592(String str, Function1<? super String, Unit> function1, List<IconPackInfo> list) {
            this.$selected = str;
            this.$onSelect = function1;
            this.$packs = list;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C1189@42389L21,1189@42358L561:Settings.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-993319095, $changed, -1, "com.qnaiv.folddesktop.IconPackDialog.<anonymous> (Settings.kt:1189)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            String str = this.$selected;
            final Function1<String, Unit> function1 = this.$onSelect;
            List<IconPackInfo> list = this.$packs;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -138532588, "C1190@42469L16,1190@42431L54:Settings.kt#xib241");
            boolean z = str.length() == 0;
            $composer.startReplaceGroup(272626629);
            String str2 = "CC(remember):Settings.kt#9igjgp";
            ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1);
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$IconPackDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.C06592.invoke$lambda$5$lambda$1$lambda$0(function1);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            SettingsKt.IconPackRow(null, z, (Function0) value$iv, $composer, 6);
            $composer.startReplaceGroup(272627967);
            ComposerKt.sourceInformation($composer, "*1192@42577L19,1192@42543L53");
            List<IconPackInfo> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                final IconPackInfo p = (IconPackInfo) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                boolean zAreEqual = Intrinsics.areEqual(str, p.getPkg());
                int $i$f$forEach2 = $i$f$forEach;
                $composer.startReplaceGroup(1154370503);
                ComposerKt.sourceInformation($composer, str2);
                boolean invalid$iv2 = $composer.changed(function1) | $composer.changedInstance(p);
                String str3 = str2;
                Object value$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$IconPackDialog$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.C06592.invoke$lambda$5$lambda$4$lambda$3$lambda$2(function1, p);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                SettingsKt.IconPackRow(p, zAreEqual, (Function0) value$iv2, $composer, 0);
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                str2 = str3;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(272632071);
            ComposerKt.sourceInformation($composer, "1195@42674L213");
            if (list.isEmpty()) {
                TextKt.m2373Text4IGK_g("インストールされているアイコンパックはありません", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(10), 1, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3126, 0, 131056);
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$1$lambda$0(Function1 $onSelect) {
            $onSelect.invoke("");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1 $onSelect, IconPackInfo $p) {
            $onSelect.invoke($p.getPkg());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IconPackRow(final IconPackInfo pack, final boolean checked, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function1;
        String label;
        FontWeight normal;
        Composer $composer2 = $composer.startRestartGroup(-720806854);
        ComposerKt.sourceInformation($composer2, "C(IconPackRow)P(2)1217@43299L13,1216@43252L915:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(pack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(checked) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720806854, $dirty, -1, "com.qnaiv.folddesktop.IconPackRow (Settings.kt:1215)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(1370007256);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = ($dirty & 896) == 256;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.IconPackRow$lambda$247$lambda$246(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(8), 1, null);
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            RowScope $this$IconPackRow_u24lambda_u24248 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1999872727, "C1230@43726L29,1231@43764L297:Settings.kt#xib241");
            if ((pack != null ? pack.getIcon() : null) != null) {
                $composer2.startReplaceGroup(1999880321);
                ComposerKt.sourceInformation($composer2, "1222@43489L163");
                ImageKt.m292Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(pack.getIcon()), null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(34)), null, null, 0.0f, null, 0, $composer2, 432, 248);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2000094407);
                ComposerKt.sourceInformation($composer2, "1228@43682L25");
                BoxKt.Box(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(34)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            if (pack == null || (label = pack.getLabel()) == null) {
                label = "標準";
            }
            Ledger ledger = Ledger.INSTANCE;
            long jM7099getAccent0d7_KjU = checked ? ledger.m7099getAccent0d7_KjU() : ledger.m7123getInk0d7_KjU();
            long sp = TextUnitKt.getSp(13.5d);
            if (checked) {
                normal = FontWeight.INSTANCE.getBold();
            } else {
                normal = FontWeight.INSTANCE.getNormal();
            }
            TextKt.m2373Text4IGK_g(label, RowScope.weight$default($this$IconPackRow_u24lambda_u24248, Modifier.INSTANCE, 1.0f, false, 2, null), jM7099getAccent0d7_KjU, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131024);
            $composer2.startReplaceGroup(757268741);
            ComposerKt.sourceInformation($composer2, "1241@44097L54");
            if (checked) {
                TextKt.m2373Text4IGK_g("使用中", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.IconPackRow$lambda$249(pack, checked, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconPackRow$lambda$247$lambda$246(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final String edgeSwipeLabel(String raw, boolean right, List<AppEntry> list) {
        String label;
        String it;
        String it2;
        Object obj = null;
        if (raw == null) {
            if (!right) {
                return "なし";
            }
            List<AppEntry> $this$firstOrNull$iv = list;
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(((AppEntry) element$iv).getPkg(), MainActivityKt.EDGE_SWIPE_GOOGLE_PKG)) {
                    obj = element$iv;
                    break;
                }
            }
            AppEntry appEntry = (AppEntry) obj;
            return (appEntry == null || (it = appEntry.getLabel()) == null || (it2 = new StringBuilder().append(it).append("（初期値）").toString()) == null) ? "なし" : it2;
        }
        if (raw.length() == 0) {
            return "なし";
        }
        List<AppEntry> $this$firstOrNull$iv2 = list;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            if (Intrinsics.areEqual(((AppEntry) element$iv2).getPkg(), raw)) {
                obj = element$iv2;
                break;
            }
        }
        AppEntry appEntry2 = (AppEntry) obj;
        return (appEntry2 == null || (label = appEntry2.getLabel()) == null) ? "なし" : label;
    }

    private static final void EdgeSwipeAppDialog(final List<AppEntry> list, final boolean right, final String raw, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        String effective;
        Composer $composer2 = $composer.startRestartGroup(-1076499374);
        ComposerKt.sourceInformation($composer2, "C(EdgeSwipeAppDialog)P(!1,4,3,2)1306@46142L140,1282@45381L215,1290@45613L503,1280@45314L1013:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(right) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(raw) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1076499374, $dirty2, -1, "com.qnaiv.folddesktop.EdgeSwipeAppDialog (Settings.kt:1277)");
            }
            if (raw != null) {
                effective = raw;
            } else {
                effective = right ? MainActivityKt.EDGE_SWIPE_GOOGLE_PKG : "";
            }
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-692675942, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.SettingsKt.EdgeSwipeAppDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C1307@46156L116:Settings.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-692675942, $changed2, -1, "com.qnaiv.folddesktop.EdgeSwipeAppDialog.<anonymous> (Settings.kt:1307)");
                        }
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsKt.INSTANCE.m6852getLambda16$app_debug(), $composer3, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(1706187422, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.SettingsKt.EdgeSwipeAppDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C1283@45395L191:Settings.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1706187422, $changed2, -1, "com.qnaiv.folddesktop.EdgeSwipeAppDialog.<anonymous> (Settings.kt:1283)");
                        }
                        TextKt.m2373Text4IGK_g(right ? "右へスワイプで起動" : "左へスワイプで起動", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1232161439, true, new AnonymousClass3(effective, function1, list), $composer2, 54), null, Ledger.INSTANCE.m7128getPaper0d7_KjU(), 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 12) & 14) | 1769520, 0, 16028);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.EdgeSwipeAppDialog$lambda$253(list, right, raw, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.SettingsKt$EdgeSwipeAppDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<AppEntry> $apps;
        final /* synthetic */ String $effective;
        final /* synthetic */ Function1<String, Unit> $onSelect;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(String str, Function1<? super String, Unit> function1, List<AppEntry> list) {
            this.$effective = str;
            this.$onSelect = function1;
            this.$apps = list;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C1292@45675L21,1291@45627L479:Settings.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1232161439, $changed, -1, "com.qnaiv.folddesktop.EdgeSwipeAppDialog.<anonymous> (Settings.kt:1291)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                String str = this.$effective;
                final Function1<String, Unit> function1 = this.$onSelect;
                Iterable iterable = this.$apps;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -975742798, "C1297@45847L18,1294@45730L135:Settings.kt#xib241");
                boolean z = str.length() == 0;
                $composer.startReplaceGroup(-862756167);
                String str2 = "CC(remember):Settings.kt#9igjgp";
                ComposerKt.sourceInformation($composer, "CC(remember):Settings.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1);
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$EdgeSwipeAppDialog$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsKt.AnonymousClass3.invoke$lambda$5$lambda$1$lambda$0(function1);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                SettingsKt.EdgeSwipeAppRow(null, z, (Function0) value$iv, $composer, 6);
                $composer.startReplaceGroup(-862754700);
                ComposerKt.sourceInformation($composer, "*1302@46053L21,1299@45924L150");
                Iterable $this$forEach$iv = iterable;
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    final AppEntry app = (AppEntry) element$iv;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    boolean zAreEqual = Intrinsics.areEqual(str, app.getPkg());
                    int $i$f$forEach2 = $i$f$forEach;
                    $composer.startReplaceGroup(1137724411);
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv2 = $composer.changed(function1) | $composer.changedInstance(app);
                    String str3 = str2;
                    Object value$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$EdgeSwipeAppDialog$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsKt.AnonymousClass3.invoke$lambda$5$lambda$4$lambda$3$lambda$2(function1, app);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    SettingsKt.EdgeSwipeAppRow(app, zAreEqual, (Function0) value$iv2, $composer, 0);
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    str2 = str3;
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
        public static final Unit invoke$lambda$5$lambda$1$lambda$0(Function1 $onSelect) {
            $onSelect.invoke(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1 $onSelect, AppEntry $app) {
            $onSelect.invoke($app.getPkg());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EdgeSwipeAppRow(final AppEntry app, final boolean checked, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function1;
        String label;
        FontWeight normal;
        Composer $composer2 = $composer.startRestartGroup(936073341);
        ComposerKt.sourceInformation($composer2, "C(EdgeSwipeAppRow)1320@46485L13,1319@46438L895:Settings.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(app) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(checked) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(936073341, $dirty, -1, "com.qnaiv.folddesktop.EdgeSwipeAppRow (Settings.kt:1318)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-1123957850);
            ComposerKt.sourceInformation($composer2, "CC(remember):Settings.kt#9igjgp");
            boolean invalid$iv = ($dirty & 896) == 256;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsKt.EdgeSwipeAppRow$lambda$255$lambda$254(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(8), 1, null);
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            RowScope $this$EdgeSwipeAppRow_u24lambda_u24256 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1068965283, "C1332@46893L29,1333@46931L296:Settings.kt#xib241");
            if (app != null) {
                $composer2.startReplaceGroup(-1068964385);
                ComposerKt.sourceInformation($composer2, "1325@46668L151");
                ImageKt.m292Image5hnEew(app.getImage(), null, NowHomeKt.m7320appIconFrame3ABfNKs(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(34)), Dp.m6299constructorimpl(34)), null, null, 0.0f, null, 0, $composer2, 48, 248);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1068761831);
                ComposerKt.sourceInformation($composer2, "1330@46849L25");
                BoxKt.Box(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(34)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
            if (app == null || (label = app.getLabel()) == null) {
                label = "なし";
            }
            Ledger ledger = Ledger.INSTANCE;
            long jM7099getAccent0d7_KjU = checked ? ledger.m7099getAccent0d7_KjU() : ledger.m7123getInk0d7_KjU();
            long sp = TextUnitKt.getSp(13.5d);
            if (checked) {
                normal = FontWeight.INSTANCE.getBold();
            } else {
                normal = FontWeight.INSTANCE.getNormal();
            }
            TextKt.m2373Text4IGK_g(label, RowScope.weight$default($this$EdgeSwipeAppRow_u24lambda_u24256, Modifier.INSTANCE, 1.0f, false, 2, null), jM7099getAccent0d7_KjU, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131024);
            $composer2.startReplaceGroup(1212462675);
            ComposerKt.sourceInformation($composer2, "1343@47263L54");
            if (checked) {
                TextKt.m2373Text4IGK_g("使用中", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.SettingsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsKt.EdgeSwipeAppRow$lambda$257(app, checked, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EdgeSwipeAppRow$lambda$255$lambda$254(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }
}
