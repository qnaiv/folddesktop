package com.qnaiv.folddesktop;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Widgets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u001a\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002\u001a\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r\u001a\u0016\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010\u001a'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a=\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0007¢\u0006\u0002\u0010\u001b\u001a\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002\u001a\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#H\u0002\u001a/\u0010$\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u0017H\u0007¢\u0006\u0002\u0010'¨\u0006(²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u0002X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"loadWidgetIds", "", "", "context", "Landroid/content/Context;", "saveWidgetIds", "", "ids", "", "deleteWidget", "id", "widgetNaturalHeight", "info", "Landroid/appwidget/AppWidgetProviderInfo;", "widgetHeightDp", "preset", "", "WidgetBlock", "widthDp", "modifier", "Landroidx/compose/ui/Modifier;", "(IILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "rememberWidgetAdder", "Lkotlin/Function1;", "onAdded", "onFailed", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function1;", "widgetAppLabel", "pm", "Landroid/content/pm/PackageManager;", "pkg", "previewBitmap", "Landroid/graphics/Bitmap;", "d", "Landroid/graphics/drawable/Drawable;", "WidgetPickerDialog", "onDismiss", "onPick", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_debug", "pendingId", "query"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WidgetsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidgetBlock$lambda$11(int i, int i2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        WidgetBlock(i, i2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidgetBlock$lambda$4(int i, int i2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        WidgetBlock(i, i2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidgetBlock$lambda$6(int i, int i2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        WidgetBlock(i, i2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidgetPickerDialog$lambda$33(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        WidgetPickerDialog(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<Integer> loadWidgetIds(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$mapNotNull$iv = new Prefs(context).loadStringList("widget_ids");
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(it);
            if (intOrNull != null) {
                destination$iv$iv.add(intOrNull);
            }
        }
        return CollectionsKt.toMutableList(destination$iv$iv);
    }

    public static final void saveWidgetIds(Context context, List<Integer> ids) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Prefs prefs = new Prefs(context);
        List<Integer> $this$map$iv = ids;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            int it = ((Number) item$iv$iv).intValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        prefs.saveStringList("widget_ids", (List) destination$iv$iv);
    }

    public static final void deleteWidget(Context context, int id) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            AppWidgetHost host = WidgetHostHolder.INSTANCE.getHost();
            if (host != null) {
                host.deleteAppWidgetId(id);
            }
        } catch (Throwable th) {
        }
        List<Integer> listLoadWidgetIds = loadWidgetIds(context);
        if (listLoadWidgetIds.remove(Integer.valueOf(id))) {
            saveWidgetIds(context, listLoadWidgetIds);
        }
    }

    public static final int widgetNaturalHeight(AppWidgetProviderInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Integer numValueOf = Integer.valueOf(RangesKt.coerceIn(info.minHeight, 110, 360));
        int it = numValueOf.intValue();
        if (!(it > 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 160;
    }

    public static final int widgetHeightDp(AppWidgetProviderInfo info, String preset) {
        int h;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(preset, "preset");
        int natural = widgetNaturalHeight(info);
        if (Intrinsics.areEqual(preset, "s")) {
            h = (int) (natural * 0.75f);
        } else {
            h = Intrinsics.areEqual(preset, "l") ? (int) (natural * 1.5f) : natural;
        }
        int i = info.minHeight;
        boolean z = false;
        if (1 <= i && i < 561) {
            z = true;
        }
        if (z) {
            h = Math.max(h, info.minHeight);
        }
        return RangesKt.coerceIn(h, 60, 560);
    }

    public static final void WidgetBlock(final int id, final int widthDp, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object value$iv;
        Object value$iv2;
        final int heightDp;
        boolean z;
        Object value$iv3;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(133163258);
        ComposerKt.sourceInformation($composer2, "C(WidgetBlock)P(!1,2)124@5056L7,125@5082L50,127@5195L45,131@5387L240,139@5646L130,130@5356L490:Widgets.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(id) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(widthDp) ? 32 : 16;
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
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(133163258, $dirty2, -1, "com.qnaiv.folddesktop.WidgetBlock (Widgets.kt:123)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-2013126658);
            ComposerKt.sourceInformation($composer2, "CC(remember):Widgets.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = AppWidgetManager.getInstance(context);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            AppWidgetManager manager = (AppWidgetManager) value$iv;
            $composer2.endReplaceGroup();
            final AppWidgetHost host = WidgetHostHolder.INSTANCE.getHost();
            if (host == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier5 = modifier4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WidgetsKt.WidgetBlock$lambda$4(id, widthDp, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-2013123047);
            ComposerKt.sourceInformation($composer2, "CC(remember):Widgets.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = manager.getAppWidgetInfo(id);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final AppWidgetProviderInfo info = (AppWidgetProviderInfo) value$iv2;
            $composer2.endReplaceGroup();
            if (info == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier6 = modifier4;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WidgetsKt.WidgetBlock$lambda$6(id, widthDp, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str = HomeBlocks.INSTANCE.getWidgetHeights().get(Integer.valueOf(id));
            if (str == null) {
                str = "m";
            }
            String preset = str;
            int heightDp2 = widgetHeightDp(info, preset);
            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m6299constructorimpl(heightDp2));
            $composer2.startReplaceGroup(-2013116708);
            ComposerKt.sourceInformation($composer2, "CC(remember):Widgets.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(host) | (($dirty2 & 14) == 4) | $composer2.changedInstance(info) | (($dirty2 & 112) == 32) | $composer2.changed(heightDp2);
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                heightDp = heightDp2;
                z = true;
                value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WidgetsKt.WidgetBlock$lambda$8$lambda$7(host, id, info, widthDp, heightDp, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            } else {
                heightDp = heightDp2;
                z = true;
            }
            Function1 function1 = (Function1) value$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2013108530);
            ComposerKt.sourceInformation($composer2, "CC(remember):Widgets.kt#9igjgp");
            if (($dirty2 & 112) != 32) {
                z = false;
            }
            final int heightDp3 = heightDp;
            boolean invalid$iv3 = z | $composer2.changed(heightDp3);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WidgetsKt.WidgetBlock$lambda$10$lambda$9(widthDp, heightDp3, (AppWidgetHostView) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer2.endReplaceGroup();
            modifier3 = modifier4;
            AndroidView_androidKt.AndroidView(function1, modifierM712height3ABfNKs, (Function1) value$iv3, $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WidgetsKt.WidgetBlock$lambda$11(id, widthDp, modifier7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppWidgetHostView WidgetBlock$lambda$8$lambda$7(AppWidgetHost $host, int $id, AppWidgetProviderInfo $info, int $widthDp, int $heightDp, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        AppWidgetHostView view = $host.createView(ctx, $id, $info);
        view.setAppWidget($id, $info);
        view.updateAppWidgetSize(null, $widthDp, $heightDp, $widthDp, $heightDp);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidgetBlock$lambda$10$lambda$9(int $widthDp, int $heightDp, AppWidgetHostView view) {
        view.updateAppWidgetSize(null, $widthDp, $heightDp, $widthDp, $heightDp);
        return Unit.INSTANCE;
    }

    public static final Function1<AppWidgetProviderInfo, Unit> rememberWidgetAdder(Function1<? super Integer, Unit> onAdded, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        Function0<Unit> function1;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Intrinsics.checkNotNullParameter(onAdded, "onAdded");
        $composer.startReplaceGroup(1510723335);
        ComposerKt.sourceInformation($composer, "C(rememberWidgetAdder)161@6524L2,163@6595L7,164@6621L50,165@6693L39,166@6754L29,167@6806L30,184@7273L172,182@7175L270,211@8108L303,209@8010L401,223@8424L1405:Widgets.kt#xib241");
        if ((i & 2) != 0) {
            $composer.startReplaceGroup(1665058786);
            ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv;
            }
            function1 = (Function0) value$iv5;
            $composer.endReplaceGroup();
        } else {
            function1 = function0;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1510723335, $changed, -1, "com.qnaiv.folddesktop.rememberWidgetAdder (Widgets.kt:162)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(1665061938);
        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv = AppWidgetManager.getInstance(context);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv2;
        }
        final AppWidgetManager manager = (AppWidgetManager) value$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(1665064231);
        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv3;
        }
        final MutableState pendingId$delegate = (MutableState) value$iv2;
        $composer.endReplaceGroup();
        final State addedState = SnapshotStateKt.rememberUpdatedState(onAdded, $composer, $changed & 14);
        final State failedState = SnapshotStateKt.rememberUpdatedState(function1, $composer, ($changed >> 3) & 14);
        ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
        $composer.startReplaceGroup(1665082924);
        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
        boolean invalid$iv = $composer.changed(addedState) | $composer.changed(failedState);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WidgetsKt.rememberWidgetAdder$lambda$19$lambda$18(pendingId$delegate, addedState, failedState, (ActivityResult) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
        } else {
            value$iv3 = it$iv4;
        }
        $composer.endReplaceGroup();
        final ManagedActivityResultLauncher configureLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) value$iv3, $composer, 0);
        ActivityResultContracts.StartActivityForResult startActivityForResult2 = new ActivityResultContracts.StartActivityForResult();
        $composer.startReplaceGroup(1665109775);
        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(manager) | $composer.changedInstance(configureLauncher) | $composer.changed(addedState) | $composer.changed(failedState);
        Object value$iv6 = $composer.rememberedValue();
        if (invalid$iv2 || value$iv6 == Composer.INSTANCE.getEmpty()) {
            value$iv6 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WidgetsKt.rememberWidgetAdder$lambda$21$lambda$20(manager, pendingId$delegate, configureLauncher, addedState, failedState, (ActivityResult) obj);
                }
            };
            $composer.updateRememberedValue(value$iv6);
        }
        $composer.endReplaceGroup();
        final ManagedActivityResultLauncher bindLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult2, (Function1) value$iv6, $composer, 0);
        $composer.startReplaceGroup(1665120989);
        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
        Object it$iv5 = $composer.rememberedValue();
        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WidgetsKt.rememberWidgetAdder$lambda$23$lambda$22(manager, bindLauncher, pendingId$delegate, configureLauncher, addedState, failedState, (AppWidgetProviderInfo) obj);
                }
            };
            $composer.updateRememberedValue(value$iv4);
        } else {
            value$iv4 = it$iv5;
        }
        Function1<AppWidgetProviderInfo, Unit> function2 = (Function1) value$iv4;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return function2;
    }

    private static final Integer rememberWidgetAdder$lambda$16(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final void rememberWidgetAdder$drop(State<? extends Function0<Unit>> state, MutableState<Integer> mutableState, int id) {
        try {
            AppWidgetHost host = WidgetHostHolder.INSTANCE.getHost();
            if (host != null) {
                host.deleteAppWidgetId(id);
            }
        } catch (Throwable th) {
        }
        Integer numRememberWidgetAdder$lambda$16 = rememberWidgetAdder$lambda$16(mutableState);
        if (numRememberWidgetAdder$lambda$16 != null && numRememberWidgetAdder$lambda$16.intValue() == id) {
            mutableState.setValue(null);
        }
        state.getValue().invoke();
    }

    private static final void rememberWidgetAdder$keep(State<? extends Function1<? super Integer, Unit>> state, MutableState<Integer> mutableState, int id) {
        mutableState.setValue(null);
        state.getValue().invoke(Integer.valueOf(id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberWidgetAdder$lambda$19$lambda$18(MutableState $pendingId$delegate, State $addedState, State $failedState, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Integer id = rememberWidgetAdder$lambda$16($pendingId$delegate);
        if (id != null) {
            if (result.getResultCode() == -1) {
                rememberWidgetAdder$keep($addedState, $pendingId$delegate, id.intValue());
            } else {
                rememberWidgetAdder$drop($failedState, $pendingId$delegate, id.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    private static final void rememberWidgetAdder$finishAdd(ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher, MutableState<Integer> mutableState, State<? extends Function1<? super Integer, Unit>> state, int id, AppWidgetProviderInfo info) {
        ComponentName configure = info.configure;
        if (configure == null) {
            rememberWidgetAdder$keep(state, mutableState, id);
            return;
        }
        mutableState.setValue(Integer.valueOf(id));
        Intent intent = new Intent("android.appwidget.action.APPWIDGET_CONFIGURE").setComponent(configure).putExtra("appWidgetId", id);
        Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
        try {
            managedActivityResultLauncher.launch(intent);
        } catch (Throwable th) {
            rememberWidgetAdder$keep(state, mutableState, id);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberWidgetAdder$lambda$21$lambda$20(AppWidgetManager $manager, MutableState $pendingId$delegate, ManagedActivityResultLauncher $configureLauncher, State $addedState, State $failedState, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Integer id = rememberWidgetAdder$lambda$16($pendingId$delegate);
        if (id != null) {
            AppWidgetProviderInfo info = $manager.getAppWidgetInfo(id.intValue());
            if (result.getResultCode() == -1 && info != null) {
                rememberWidgetAdder$finishAdd($configureLauncher, $pendingId$delegate, $addedState, id.intValue(), info);
            } else {
                rememberWidgetAdder$drop($failedState, $pendingId$delegate, id.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberWidgetAdder$lambda$23$lambda$22(AppWidgetManager $manager, ManagedActivityResultLauncher $bindLauncher, MutableState $pendingId$delegate, ManagedActivityResultLauncher $configureLauncher, State $addedState, State $failedState, AppWidgetProviderInfo info) {
        Integer id;
        boolean bound;
        Intrinsics.checkNotNullParameter(info, "info");
        AppWidgetHost h = WidgetHostHolder.INSTANCE.getHost();
        if (h != null) {
            try {
                id = Integer.valueOf(h.allocateAppWidgetId());
            } catch (Throwable th) {
                id = null;
            }
            if (id != null) {
                $pendingId$delegate.setValue(id);
                try {
                    bound = $manager.bindAppWidgetIdIfAllowed(id.intValue(), info.provider);
                } catch (Throwable th2) {
                    bound = false;
                }
                if (bound) {
                    rememberWidgetAdder$finishAdd($configureLauncher, $pendingId$delegate, $addedState, id.intValue(), info);
                } else {
                    Intent intent = new Intent("android.appwidget.action.APPWIDGET_BIND").putExtra("appWidgetId", id.intValue()).putExtra("appWidgetProvider", info.provider).putExtra("appWidgetProviderProfile", info.getProfile());
                    Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
                    try {
                        $bindLauncher.launch(intent);
                    } catch (Throwable th3) {
                        rememberWidgetAdder$drop($failedState, $pendingId$delegate, id.intValue());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String widgetAppLabel(PackageManager pm, String pkg) {
        try {
            return pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString();
        } catch (Throwable th) {
            return pkg;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap previewBitmap(Drawable d) {
        int w = d.getIntrinsicWidth();
        int h = d.getIntrinsicHeight();
        if (w <= 0 || h <= 0) {
            return null;
        }
        float scale = Math.min(1.0f, Math.min(576.0f / w, 228.0f / h));
        int bw = RangesKt.coerceAtLeast((int) (w * scale), 1);
        int bh = RangesKt.coerceAtLeast((int) (h * scale), 1);
        Bitmap bmp = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas canvas = new Canvas(bmp);
        d.setBounds(0, 0, bw, bh);
        d.draw(canvas);
        return bmp;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01d1  */
    public static final void WidgetPickerDialog(final Function0<Unit> onDismiss, final Function1<? super AppWidgetProviderInfo, Unit> onPick, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object element$iv$iv;
        String wl;
        boolean z;
        Object value$iv3;
        Object answer$iv$iv$iv;
        Composer $composer2;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Composer $composer3 = $composer.startRestartGroup(-752830029);
        ComposerKt.sourceInformation($composer3, "C(WidgetPickerDialog)303@11441L7,305@11505L263,314@11786L31,315@11835L566,465@18701L71,332@12529L6118,329@12406L6372:Widgets.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onPick) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-752830029, $dirty2, -1, "com.qnaiv.folddesktop.WidgetPickerDialog (Widgets.kt:302)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            final PackageManager pm = context.getPackageManager();
            $composer3.startReplaceGroup(1998505214);
            ComposerKt.sourceInformation($composer3, "CC(remember):Widgets.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                try {
                    Iterable installedProviders = AppWidgetManager.getInstance(context).getInstalledProviders();
                    Intrinsics.checkNotNullExpressionValue(installedProviders, "getInstalledProviders(...)");
                    Iterable $this$sortedBy$iv = installedProviders;
                    listEmptyList = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$lambda$25$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            AppWidgetProviderInfo it = (AppWidgetProviderInfo) t;
                            String strLoadLabel = it.loadLabel(pm);
                            Intrinsics.checkNotNullExpressionValue(strLoadLabel, "loadLabel(...)");
                            String lowerCase = strLoadLabel.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            AppWidgetProviderInfo it2 = (AppWidgetProviderInfo) t2;
                            String strLoadLabel2 = it2.loadLabel(pm);
                            Intrinsics.checkNotNullExpressionValue(strLoadLabel2, "loadLabel(...)");
                            String lowerCase2 = strLoadLabel2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                        }
                    });
                } catch (Throwable th) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                value$iv = listEmptyList;
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Object providers = (List) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1998513974);
            ComposerKt.sourceInformation($composer3, "CC(remember):Widgets.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState query$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            String strWidgetPickerDialog$lambda$27 = WidgetPickerDialog$lambda$27(query$delegate);
            $composer3.startReplaceGroup(1998516077);
            ComposerKt.sourceInformation($composer3, "CC(remember):Widgets.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(strWidgetPickerDialog$lambda$27) | $composer3.changed(providers);
            int $i$f$cache = 0;
            Object it$iv3 = $composer3.rememberedValue();
            int i = 0;
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                String q = StringsKt.trim((CharSequence) WidgetPickerDialog$lambda$27(query$delegate)).toString();
                if (q.length() == 0) {
                    element$iv$iv = providers;
                } else {
                    Iterable $this$filter$iv = (Iterable) providers;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        boolean invalid$iv2 = invalid$iv;
                        int $i$f$cache2 = $i$f$cache;
                        AppWidgetProviderInfo info = (AppWidgetProviderInfo) element$iv$iv2;
                        try {
                            wl = info.loadLabel(pm);
                        } catch (Throwable th2) {
                            wl = "";
                        }
                        Intrinsics.checkNotNull(wl);
                        Object it$iv4 = it$iv3;
                        int i2 = i;
                        if (StringsKt.contains((CharSequence) wl, (CharSequence) q, true)) {
                            z = true;
                        } else {
                            Intrinsics.checkNotNull(pm);
                            String packageName = info.provider.getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                            if (StringsKt.contains((CharSequence) widgetAppLabel(pm, packageName), (CharSequence) q, true)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                        invalid$iv = invalid$iv2;
                        $i$f$cache = $i$f$cache2;
                        it$iv3 = it$iv4;
                        i = i2;
                    }
                    element$iv$iv = (List) destination$iv$iv;
                }
                Iterable $this$groupBy$iv = (Iterable) element$iv$iv;
                int $i$f$groupBy = 0;
                Map destination$iv$iv2 = new LinkedHashMap();
                Iterable $this$groupByTo$iv$iv = $this$groupBy$iv;
                for (Object element$iv$iv3 : $this$groupByTo$iv$iv) {
                    Object filtered = element$iv$iv;
                    Iterable $this$groupBy$iv2 = $this$groupBy$iv;
                    AppWidgetProviderInfo it = (AppWidgetProviderInfo) element$iv$iv3;
                    int $i$f$groupBy2 = $i$f$groupBy;
                    String packageName2 = it.provider.getPackageName();
                    Object value$iv$iv$iv = destination$iv$iv2.get(packageName2);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv2.put(packageName2, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv = (List) answer$iv$iv$iv;
                    list$iv$iv.add(element$iv$iv3);
                    element$iv$iv = filtered;
                    $this$groupBy$iv = $this$groupBy$iv2;
                    $i$f$groupBy = $i$f$groupBy2;
                    $this$groupByTo$iv$iv = $this$groupByTo$iv$iv;
                }
                Iterable $this$sortedBy$iv2 = MapsKt.toList(destination$iv$iv2);
                value$iv3 = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$lambda$32$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Object objComponent1 = ((Pair) t).component1();
                        Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                        String pkg = (String) objComponent1;
                        Intrinsics.checkNotNull(pm);
                        String lowerCase = WidgetsKt.widgetAppLabel(pm, pkg).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Object objComponent2 = ((Pair) t2).component1();
                        Intrinsics.checkNotNullExpressionValue(objComponent2, "component1(...)");
                        String pkg2 = (String) objComponent2;
                        Intrinsics.checkNotNull(pm);
                        String lowerCase2 = WidgetsKt.widgetAppLabel(pm, pkg2).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                    }
                });
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            List groups = (List) value$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(onDismiss, ComposableSingletons$WidgetsKt.INSTANCE.m6871getLambda1$app_debug(), null, ComposableLambdaKt.rememberComposableLambda(1153601833, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.WidgetsKt.WidgetPickerDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C466@18715L47:Widgets.kt#xib241");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1153601833, $changed2, -1, "com.qnaiv.folddesktop.WidgetPickerDialog.<anonymous> (Widgets.kt:466)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$WidgetsKt.INSTANCE.m6872getLambda2$app_debug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableSingletons$WidgetsKt.INSTANCE.m6873getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1806146234, true, new AnonymousClass2(groups, pm, context, onPick, query$delegate), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, ($dirty2 & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.WidgetsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WidgetsKt.WidgetPickerDialog$lambda$33(onDismiss, onPick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WidgetPickerDialog$lambda$27(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WidgetPickerDialog$lambda$28(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: Widgets.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<Pair<String, List<AppWidgetProviderInfo>>> $groups;
        final /* synthetic */ Function1<AppWidgetProviderInfo, Unit> $onPick;
        final /* synthetic */ PackageManager $pm;
        final /* synthetic */ MutableState<String> $query$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Pair<String, ? extends List<? extends AppWidgetProviderInfo>>> list, PackageManager packageManager, Context context, Function1<? super AppWidgetProviderInfo, Unit> function1, MutableState<String> mutableState) {
            this.$groups = list;
            this.$pm = packageManager;
            this.$context = context;
            this.$onPick = function1;
            this.$query$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object value$iv;
            Object value$iv2;
            ComposerKt.sourceInformation($composer, "C333@12543L6094:Widgets.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1806146234, $changed, -1, "com.qnaiv.folddesktop.WidgetPickerDialog.<anonymous> (Widgets.kt:333)");
            }
            final List<Pair<String, List<AppWidgetProviderInfo>>> list = this.$groups;
            final PackageManager packageManager = this.$pm;
            final Context context = this.$context;
            final Function1<AppWidgetProviderInfo, Unit> function2 = this.$onPick;
            final MutableState<String> mutableState = this.$query$delegate;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1583584903, "C334@12568L1548,370@14133L10,371@14204L4419,371@14160L4463:Widgets.kt#xib241");
            Modifier modifier$iv2 = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6299constructorimpl(6), 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2413_u24lambda_u244 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1439956181, "C340@12845L14,346@13141L487,338@12750L900:Widgets.kt#xib241");
            String strWidgetPickerDialog$lambda$27 = WidgetsKt.WidgetPickerDialog$lambda$27(mutableState);
            TextStyle textStyle = new TextStyle(Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-600637822);
            ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
            Object value$iv3 = $composer.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WidgetsKt.AnonymousClass2.invoke$lambda$13$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strWidgetPickerDialog$lambda$27, (Function1<? super String, Unit>) value$iv3, modifierWeight$default, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(566627471, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$1$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function3, Composer composer, Integer num) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) function3, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer2, int $changed2) {
                    Function0<ComposeUiNode> function3;
                    Intrinsics.checkNotNullParameter(inner, "inner");
                    ComposerKt.sourceInformation($composer2, "C347@13180L422:Widgets.kt#xib241");
                    int $dirty = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty |= $composer2.changedInstance(inner) ? 4 : 2;
                    }
                    if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(566627471, $dirty, -1, "com.qnaiv.folddesktop.WidgetPickerDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Widgets.kt:347)");
                        }
                        MutableState<String> mutableState2 = mutableState;
                        ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.INSTANCE;
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function3 = constructor3;
                            $composer2.createNode(function3);
                        } else {
                            function3 = constructor3;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1981378929, "C355@13565L7:Widgets.kt#xib241");
                        $composer2.startReplaceGroup(1460105164);
                        ComposerKt.sourceInformation($composer2, "349@13277L221");
                        if (WidgetsKt.WidgetPickerDialog$lambda$27(mutableState2).length() == 0) {
                            TextKt.m2373Text4IGK_g("アプリ・ウィジェットを検索", (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                        }
                        $composer2.endReplaceGroup();
                        inner.invoke($composer2, Integer.valueOf($dirty & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 100663344, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 32472);
            $composer.startReplaceGroup(-600610977);
            ComposerKt.sourceInformation($composer, "363@13889L14,360@13721L355");
            if (WidgetsKt.WidgetPickerDialog$lambda$27(mutableState).length() > 0) {
                long jM7136getSub0d7_KjU = Ledger.INSTANCE.m7136getSub0d7_KjU();
                long sp = TextUnitKt.getSp(13);
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(-600604414);
                ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WidgetsKt.AnonymousClass2.invoke$lambda$13$lambda$4$lambda$3$lambda$2(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv;
                }
                $composer.endReplaceGroup();
                TextKt.m2373Text4IGK_g("✕", PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv2, 7, null), Dp.m6299constructorimpl(6), Dp.m6299constructorimpl(2)), jM7136getSub0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131056);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer, 0, 1);
            Modifier modifierM714heightInVpY3zN4$default = SizeKt.m714heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(440), 1, null);
            $composer.startReplaceGroup(189681432);
            ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(list) | $composer.changedInstance(packageManager) | $composer.changedInstance(context) | $composer.changed(function2);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WidgetsKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11(list, packageManager, function2, context, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            $composer.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierM714heightInVpY3zN4$default, null, null, false, null, null, null, false, (Function1) value$iv, $composer, 6, 254);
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
        public static final Unit invoke$lambda$13$lambda$4$lambda$1$lambda$0(MutableState $query$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WidgetsKt.WidgetPickerDialog$lambda$28($query$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$4$lambda$3$lambda$2(MutableState $query$delegate) {
            WidgetsKt.WidgetPickerDialog$lambda$28($query$delegate, "");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11(List $groups, final PackageManager $pm, final Function1 $onPick, final Context $context, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if ($groups.isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WidgetsKt.INSTANCE.m6874getLambda4$app_debug(), 3, null);
            }
            List $this$forEach$iv = $groups;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                Object objComponent1 = pair.component1();
                Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                final String pkg = (String) objComponent1;
                final List infos = (List) pair.component2();
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-528787803, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$1$2$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                        Object value$iv;
                        Function0<ComposeUiNode> function0;
                        Composer $composer2;
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C383@14712L322,390@15063L1055:Widgets.kt#xib241");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-528787803, $changed, -1, "com.qnaiv.folddesktop.WidgetPickerDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Widgets.kt:383)");
                            }
                            $composer.startReplaceGroup(-1757249133);
                            ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(pkg);
                            PackageManager packageManager = $pm;
                            String str = pkg;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                try {
                                    Drawable applicationIcon = packageManager.getApplicationIcon(str);
                                    Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                                    value$iv = AndroidImageBitmap_androidKt.asImageBitmap(MainActivityKt.drawableToBitmap$default(applicationIcon, 0, 2, null));
                                } catch (Throwable th) {
                                    value$iv = null;
                                }
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            ImageBitmap appIcon = (ImageBitmap) value$iv;
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.m685paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6299constructorimpl(10), 0.0f, Dp.m6299constructorimpl(2), 5, null);
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            PackageManager packageManager2 = $pm;
                            String str2 = pkg;
                            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i2 = ((390 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1019555884, "C404@15809L279:Widgets.kt#xib241");
                            $composer.startReplaceGroup(-382753409);
                            ComposerKt.sourceInformation($composer, "397@15436L241,402@15714L28");
                            if (appIcon != null) {
                                ImageKt.m292Image5hnEew(appIcon, null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), null, null, 0.0f, null, 0, $composer, 432, 248);
                                $composer2 = $composer;
                                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(7)), $composer2, 6);
                            } else {
                                $composer2 = $composer;
                            }
                            $composer2.endReplaceGroup();
                            Intrinsics.checkNotNull(packageManager2);
                            TextKt.m2373Text4IGK_g(WidgetsKt.widgetAppLabel(packageManager2, str2), (Modifier) null, Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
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
                }), 3, null);
                final Function1 contentType$iv = new Function1() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$invoke$lambda$13$lambda$12$lambda$11$lambda$10$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke((AppWidgetProviderInfo) p1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(AppWidgetProviderInfo appWidgetProviderInfo) {
                        return null;
                    }
                };
                LazyColumn.items(infos.size(), null, new Function1<Integer, Object>() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$invoke$lambda$13$lambda$12$lambda$11$lambda$10$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(infos.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$invoke$lambda$13$lambda$12$lambda$11$lambda$10$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                        String label;
                        ImageBitmap imageBitmapAsImageBitmap;
                        Object value$iv;
                        Bitmap bitmapPreviewBitmap;
                        Object value$iv2;
                        Function0<ComposeUiNode> function0;
                        ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer.changed(it) ? 32 : 16;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 147) == 146 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632812321, $dirty2, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                        }
                        int i = $dirty2 & 14;
                        final AppWidgetProviderInfo info = (AppWidgetProviderInfo) infos.get(it);
                        $composer.startReplaceGroup(1361410129);
                        ComposerKt.sourceInformation($composer, "C*422@16712L597,436@17449L16,434@17338L1180,458@18547L10:Widgets.kt#xib241");
                        try {
                            label = info.loadLabel($pm);
                        } catch (Throwable th) {
                            label = info.provider.getPackageName();
                        }
                        Object obj = info.provider;
                        $composer.startReplaceGroup(-1757184858);
                        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(obj);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            try {
                                Drawable it2 = info.loadPreviewImage($context, $context.getResources().getDisplayMetrics().densityDpi);
                                imageBitmapAsImageBitmap = (it2 == null || (bitmapPreviewBitmap = WidgetsKt.previewBitmap(it2)) == null) ? null : AndroidImageBitmap_androidKt.asImageBitmap(bitmapPreviewBitmap);
                            } catch (Throwable th2) {
                                imageBitmapAsImageBitmap = null;
                            }
                            value$iv = imageBitmapAsImageBitmap;
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        ImageBitmap preview = (ImageBitmap) value$iv;
                        $composer.endReplaceGroup();
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(-1757161855);
                        ComposerKt.sourceInformation($composer, "CC(remember):Widgets.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changed($onPick) | $composer.changedInstance(info);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function1 = $onPick;
                            value$iv2 = (Function0) new Function0<Unit>() { // from class: com.qnaiv.folddesktop.WidgetsKt$WidgetPickerDialog$2$1$2$1$1$2$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    Function1<AppWidgetProviderInfo, Unit> function2 = function1;
                                    AppWidgetProviderInfo appWidgetProviderInfo = info;
                                    Intrinsics.checkNotNull(appWidgetProviderInfo);
                                    function2.invoke(appWidgetProviderInfo);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv2, 7, null), Dp.m6299constructorimpl(2), Dp.m6299constructorimpl(7));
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
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i3 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1021890556, "C442@17729L155:Widgets.kt#xib241");
                        Intrinsics.checkNotNull(label);
                        TextKt.m2373Text4IGK_g(label, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                        $composer.startReplaceGroup(-382671957);
                        ComposerKt.sourceInformation($composer, "447@17976L478");
                        if (preview != null) {
                            ImageKt.m292Image5hnEew(preview, null, SizeKt.m714heightInVpY3zN4$default(PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(5), 0.0f, 0.0f, 13, null), 0.0f, Dp.m6299constructorimpl(76), 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, $composer, 25008, 232);
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        NowHomeKt.m7311HairlineIv8Zu3U(0L, $composer, 0, 1);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
                $this$forEach$iv = $this$forEach$iv;
            }
            return Unit.INSTANCE;
        }
    }
}
