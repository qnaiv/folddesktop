package com.qnaiv.folddesktop;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.outlined.ArticleKt;
import androidx.compose.material.icons.outlined.CalendarMonthKt;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.VisibilityKt;
import androidx.compose.material.icons.outlined.VisibilityOffKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InfoCardEditor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0005\u001aC\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001aC\u0010\n\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001aU\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001ae\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010$\u001a#\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010(\u001a-\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u00100\u001a?\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00062\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u00106\u001a=\u00107\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010:\u001a7\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\u00042\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010?¨\u0006@²\u0006\u0010\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190\u0003X\u008a\u008e\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010CX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010CX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"InfoCardEditorSheet", "", "cards", "", "Lcom/qnaiv/folddesktop/InfoCardSpec;", "onCardsChange", "Lkotlin/Function1;", "onClose", "Lkotlin/Function0;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InfoCardEditorDialog", "InfoCardEditorContent", "handleBack", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "kindIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "kind", "Lcom/qnaiv/folddesktop/InfoCardKind;", "kindLabel", "", "InfoEditorRow", "row", "Lcom/qnaiv/folddesktop/InfoEditRow;", "isDragging", "dragOffsetPx", "", "handleModifier", "onToggleVisible", "onDelete", "onToggleWidth", "onEdit", "(Lcom/qnaiv/folddesktop/InfoEditRow;ZFLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DragDots", "(Landroidx/compose/runtime/Composer;I)V", "WidthChip", "half", "onClick", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IconAction", "icon", "tint", "Landroidx/compose/ui/graphics/Color;", "IconAction-iJQMabo", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DashedAddButton", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddCardForm", "hasWeek", "hasNews", "onAdd", "onBack", "(ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KindChip", "selected", "enabled", "(Lcom/qnaiv/folddesktop/InfoCardKind;ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "WebSpecEditDialog", "spec", "onSave", "onDismiss", "(Lcom/qnaiv/folddesktop/InfoCardSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "rows", "draggingId", "", "dragOffset", "adding", "editingId", "urlText", "nameText"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class InfoCardEditorKt {

    /* JADX INFO: compiled from: InfoCardEditor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InfoCardKind.values().length];
            try {
                iArr[InfoCardKind.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InfoCardKind.NEWS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InfoCardKind.WEB.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$109(boolean z, boolean z2, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        AddCardForm(z, z2, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashedAddButton$lambda$80(Function0 function0, int i, Composer composer, int i2) {
        DashedAddButton(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DragDots$lambda$64(int i, Composer composer, int i2) {
        DragDots(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconAction_iJQMabo$lambda$72(ImageVector imageVector, long j, Function0 function0, int i, Composer composer, int i2) {
        m7095IconActioniJQMabo(imageVector, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$50(List list, Function1 function1, Function0 function0, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InfoCardEditorContent(list, function1, function0, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorDialog$lambda$1(List list, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        InfoCardEditorDialog(list, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorSheet$lambda$0(List list, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        InfoCardEditorSheet(list, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoEditorRow$lambda$61(InfoEditRow infoEditRow, boolean z, float f, Modifier modifier, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        InfoEditorRow(infoEditRow, z, f, modifier, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KindChip$lambda$115(InfoCardKind infoCardKind, boolean z, boolean z2, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        KindChip(infoCardKind, z, z2, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSpecEditDialog$lambda$122(InfoCardSpec infoCardSpec, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        WebSpecEditDialog(infoCardSpec, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidthChip$lambda$68(boolean z, Function0 function0, int i, Composer composer, int i2) {
        WidthChip(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InfoCardEditorSheet(final List<InfoCardSpec> cards, final Function1<? super List<InfoCardSpec>, Unit> onCardsChange, final Function0<Unit> onClose, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(onCardsChange, "onCardsChange");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer $composer2 = $composer.startRestartGroup(-1641121963);
        ComposerKt.sourceInformation($composer2, "C(InfoCardEditorSheet)97@4361L666,97@4325L702:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(cards) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onCardsChange) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onClose) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1641121963, $dirty, -1, "com.qnaiv.folddesktop.InfoCardEditorSheet (InfoCardEditor.kt:91)");
            }
            RedesignKt.BottomSheetFrame(onClose, ComposableLambdaKt.rememberComposableLambda(-1134649552, true, new Function3<Function0<? extends Unit>, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt.InfoCardEditorSheet.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Composer composer, Integer num) {
                    invoke((Function0<Unit>) function0, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:35:0x01ec  */
                /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
                public final void invoke(Function0<Unit> close, Composer $composer3, int $changed2) {
                    CompositionLocalMap localMap$iv$iv;
                    Intrinsics.checkNotNullParameter(close, "close");
                    ComposerKt.sourceInformation($composer3, "C98@4380L641:InfoCardEditor.kt#xib241");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer3.changedInstance(close) ? 4 : 2;
                    }
                    int $dirty3 = $dirty2;
                    if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1134649552, $dirty3, -1, "com.qnaiv.folddesktop.InfoCardEditorSheet.<anonymous> (InfoCardEditor.kt:98)");
                        }
                        Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7128getPaper0d7_KjU(), RoundedCornerShapeKt.m966RoundedCornerShapea9UjIt4$default(UiSpec.INSTANCE.m7474getRadiusSheetD9Ej5fM(), UiSpec.INSTANCE.m7474getRadiusSheetD9Ej5fM(), 0.0f, 0.0f, 12, null)), Dp.m6299constructorimpl(18), 0.0f, 2, null);
                        List<InfoCardSpec> list = cards;
                        Function1<List<InfoCardSpec>, Unit> function1 = onCardsChange;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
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
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            localMap$iv$iv = localMap$iv$iv2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i2 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1010522978, "C109@4743L13,110@4769L242:InfoCardEditor.kt#xib241");
                            RedesignKt.SheetHandle($composer3, 0);
                            InfoCardEditorKt.InfoCardEditorContent(list, function1, close, true, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(20), 7, null), $composer3, (($dirty3 << 6) & 896) | 27648, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        localMap$iv$iv = localMap$iv$iv2;
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1010522978, "C109@4743L13,110@4769L242:InfoCardEditor.kt#xib241");
                        RedesignKt.SheetHandle($composer3, 0);
                        InfoCardEditorKt.InfoCardEditorContent(list, function1, close, true, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(20), 7, null), $composer3, (($dirty3 << 6) & 896) | 27648, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty >> 6) & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.InfoCardEditorSheet$lambda$0(cards, onCardsChange, onClose, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void InfoCardEditorDialog(final List<InfoCardSpec> cards, final Function1<? super List<InfoCardSpec>, Unit> onCardsChange, final Function0<Unit> onClose, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(onCardsChange, "onCardsChange");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer $composer2 = $composer.startRestartGroup(-1126324230);
        ComposerKt.sourceInformation($composer2, "C(InfoCardEditorDialog)127@5216L410,127@5181L445:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(cards) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onCardsChange) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onClose) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126324230, $dirty2, -1, "com.qnaiv.folddesktop.InfoCardEditorDialog (InfoCardEditor.kt:126)");
            }
            AndroidDialog_androidKt.Dialog(onClose, null, ComposableLambdaKt.rememberComposableLambda(2026392017, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt.InfoCardEditorDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C128@5226L394:InfoCardEditor.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2026392017, $changed2, -1, "com.qnaiv.folddesktop.InfoCardEditorDialog.<anonymous> (InfoCardEditor.kt:128)");
                        }
                        Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Ledger.INSTANCE.m7128getPaper0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(20))), Dp.m6299constructorimpl(18), Dp.m6299constructorimpl(16));
                        List<InfoCardSpec> list = cards;
                        Function1<List<InfoCardSpec>, Unit> function1 = onCardsChange;
                        Function0<Unit> function0 = onClose;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -273077571, "C133@5426L184:InfoCardEditor.kt#xib241");
                        InfoCardEditorKt.InfoCardEditorContent(list, function1, function0, false, null, $composer3, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.InfoCardEditorDialog$lambda$1(cards, onCardsChange, onClose, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0427  */
    /* JADX WARN: Code duplicated, block: B:137:0x0449  */
    /* JADX WARN: Code duplicated, block: B:140:0x0453  */
    /* JADX WARN: Code duplicated, block: B:142:0x046d  */
    /* JADX WARN: Code duplicated, block: B:143:0x046f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0475 A[LOOP:3: B:138:0x044d->B:146:0x0475, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0497  */
    /* JADX WARN: Code duplicated, block: B:156:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:158:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:162:0x04c3 A[LOOP:2: B:154:0x049b->B:162:0x04c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:167:0x04df  */
    /* JADX WARN: Code duplicated, block: B:178:0x053c  */
    /* JADX WARN: Code duplicated, block: B:179:0x054a  */
    /* JADX WARN: Code duplicated, block: B:181:0x057e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0603  */
    /* JADX WARN: Code duplicated, block: B:186:0x060f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0615  */
    /* JADX WARN: Code duplicated, block: B:198:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:199:0x082b  */
    /* JADX WARN: Code duplicated, block: B:201:0x086a  */
    /* JADX WARN: Code duplicated, block: B:202:0x086d  */
    /* JADX WARN: Code duplicated, block: B:205:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:206:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:213:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:217:0x0963  */
    /* JADX WARN: Code duplicated, block: B:218:0x096f  */
    /* JADX WARN: Code duplicated, block: B:222:0x099a  */
    /* JADX WARN: Code duplicated, block: B:223:0x099e  */
    /* JADX WARN: Code duplicated, block: B:226:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:228:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:229:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:235:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:237:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:238:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:245:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:248:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:249:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:251:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:255:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:262:0x09cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[LOOP:1: B:224:0x09b0->B:265:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x047a A[SYNTHETIC] */
    public static final void InfoCardEditorContent(final List<InfoCardSpec> cards, final Function1<? super List<InfoCardSpec>, Unit> onCardsChange, final Function0<Unit> onClose, final boolean handleBack, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        final MutableState adding$delegate;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int $dirty;
        Object obj;
        final LazyListState listState;
        final float fMo373toPx0680j_4;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        Composer $composer2;
        boolean invalid$iv;
        Object value$iv7;
        Composer $composer3;
        Composer $composer4;
        Object it$iv;
        Object value$iv8;
        Long lInfoCardEditorContent$lambda$17;
        final long id;
        InfoEditRow row;
        boolean z4;
        boolean invalid$iv2;
        Composer $this$cache$iv;
        Object value$iv9;
        Composer $this$cache$iv2;
        Object it$iv2;
        Object value$iv10;
        InfoEditRow it;
        boolean z5;
        Iterable $this$any$iv;
        int $i$f$any;
        Iterator it2;
        boolean z6;
        InfoEditRow it3;
        Iterable $this$any$iv2;
        int $i$f$any2;
        boolean z7;
        Iterable $this$any$iv3;
        int $i$f$any3;
        Iterator it4;
        boolean z8;
        InfoEditRow it5;
        Iterable $this$any$iv4;
        int $i$f$any4;
        boolean z9;
        boolean z10;
        boolean invalid$iv3;
        Object value$iv11;
        Object value$iv12;
        Object value$iv13;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(onCardsChange, "onCardsChange");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer $composer5 = $composer.startRestartGroup(-1681567004);
        ComposerKt.sourceInformation($composer5, "C(InfoCardEditorContent)P(!1,3,4)159@6055L37,160@6109L106,165@6238L40,166@6301L31,167@6351L34,168@6407L40,175@6707L168,175@6685L190,199@7298L9726:InfoCardEditor.kt#xib241");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer5.changedInstance(cards) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer5.changedInstance(onCardsChange) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer5.changedInstance(onClose) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer5.changed(handleBack) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty2 |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer5.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 9363) == 9362 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer5;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1681567004, $dirty3, -1, "com.qnaiv.folddesktop.InfoCardEditorContent (InfoCardEditor.kt:158)");
            }
            $composer5.startReplaceGroup(1396138486);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv3 = $composer5.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = new InfoCardEditorKt$InfoCardEditorContent$idGen$1$1();
                $composer5.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            final InfoCardEditorKt$InfoCardEditorContent$idGen$1$1 idGen = (InfoCardEditorKt$InfoCardEditorContent$idGen$1$1) value$iv;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396140283);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            int $i$f$cache = 0;
            Object it$iv4 = $composer5.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                List<InfoCardSpec> $this$map$iv = cards;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    int $i$f$cache2 = $i$f$cache;
                    InfoCardSpec it6 = (InfoCardSpec) item$iv$iv;
                    long next = idGen.getNext();
                    idGen.setNext(next + 1);
                    destination$iv$iv.add(new InfoEditRow(next, it6));
                    $i$f$cache = $i$f$cache2;
                    $this$map$iv = $this$map$iv;
                    it$iv4 = it$iv4;
                }
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default((List) destination$iv$iv, null, 2, null);
                $composer5.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            final MutableState rows$delegate = (MutableState) value$iv2;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396144345);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv5 = $composer5.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer5.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv5;
            }
            final MutableState draggingId$delegate = (MutableState) value$iv3;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396146352);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv6 = $composer5.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                $composer5.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv6;
            }
            final MutableState dragOffset$delegate = (MutableState) value$iv4;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396147955);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv7 = $composer5.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv7;
            }
            final MutableState adding$delegate2 = (MutableState) value$iv5;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396149753);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv8 = $composer5.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer5.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv8;
            }
            final MutableState editingId$delegate = (MutableState) value$iv6;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(1396159481);
            ComposerKt.sourceInformation($composer5, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv4 = $composer5.changedInstance(cards) | $composer5.changedInstance(idGen);
            Object value$iv14 = $composer5.rememberedValue();
            if (invalid$iv4 || value$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv14 = new InfoCardEditorKt$InfoCardEditorContent$1$1(cards, draggingId$delegate, rows$delegate, idGen, null);
                $composer5.updateRememberedValue(value$iv14);
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(cards, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv14, $composer5, $dirty3 & 14);
            $composer5.startReplaceGroup(1396164958);
            ComposerKt.sourceInformation($composer5, "183@6918L65,183@6906L77");
            if (handleBack) {
                $composer5.startReplaceGroup(1396166130);
                ComposerKt.sourceInformation($composer5, r5);
                boolean invalid$iv5 = ($dirty3 & 896) == 256;
                Object it$iv9 = $composer5.rememberedValue();
                if (invalid$iv5 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    value$iv13 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.InfoCardEditorContent$lambda$21$lambda$20(onClose, adding$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv13);
                } else {
                    value$iv13 = it$iv9;
                }
                $composer5.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) value$iv13, $composer5, 0, 1);
            }
            $composer5.endReplaceGroup();
            int $changed$iv = ($dirty3 >> 12) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier4);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            modifier3 = modifier4;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function0 = constructor2;
                $composer5.createNode(function0);
            } else {
                function0 = constructor2;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer5);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = (($changed$iv >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, 198727350, "C:InfoCardEditor.kt#xib241");
                if (InfoCardEditorContent$lambda$14(adding$delegate2)) {
                    $composer5.startReplaceGroup(198454735);
                    ComposerKt.sourceInformation($composer5, "208@7608L175,214@7810L18,201@7351L491");
                    $this$any$iv = InfoCardEditorContent$lambda$5(rows$delegate);
                    $i$f$any = 0;
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        z6 = false;
                    } else {
                        it2 = $this$any$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z6 = false;
                                break;
                            }
                            it3 = (InfoEditRow) it2.next();
                            $this$any$iv2 = $this$any$iv;
                            $i$f$any2 = $i$f$any;
                            if (it3.getSpec().getKind() == InfoCardKind.WEEK) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z6 = true;
                                break;
                            } else {
                                $i$f$any = $i$f$any2;
                                $this$any$iv = $this$any$iv2;
                            }
                        }
                    }
                    $this$any$iv3 = InfoCardEditorContent$lambda$5(rows$delegate);
                    $i$f$any3 = 0;
                    if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                        z8 = false;
                    } else {
                        it4 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z8 = false;
                                break;
                            }
                            it5 = (InfoEditRow) it4.next();
                            $this$any$iv4 = $this$any$iv3;
                            $i$f$any4 = $i$f$any3;
                            if (it5.getSpec().getKind() == InfoCardKind.NEWS) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                z8 = true;
                                break;
                            } else {
                                $i$f$any3 = $i$f$any4;
                                $this$any$iv3 = $this$any$iv4;
                            }
                        }
                    }
                    $composer5.startReplaceGroup(1530430751);
                    ComposerKt.sourceInformation($composer5, r5);
                    if (($dirty3 & 112) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    invalid$iv3 = z10 | $composer5.changedInstance(idGen);
                    Object it$iv10 = $composer5.rememberedValue();
                    if (!invalid$iv3 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                        value$iv11 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$27$lambda$26(idGen, rows$delegate, onCardsChange, adding$delegate2, (InfoCardSpec) obj2);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11);
                    } else {
                        value$iv11 = it$iv10;
                    }
                    Function1 function2 = (Function1) value$iv11;
                    $composer5.endReplaceGroup();
                    $composer5.startReplaceGroup(1530437058);
                    ComposerKt.sourceInformation($composer5, r5);
                    value$iv12 = $composer5.rememberedValue();
                    if (value$iv12 == Composer.INSTANCE.getEmpty()) {
                        value$iv12 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$29$lambda$28(adding$delegate2);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv12);
                    }
                    $composer5.endReplaceGroup();
                    AddCardForm(z6, z8, function2, (Function0) value$iv12, $composer5, 3072);
                    $composer5.endReplaceGroup();
                    $composer4 = $composer5;
                    $dirty = $dirty3;
                    str = r5;
                    $composer2 = $composer5;
                    $composer$iv = $composer5;
                    obj = null;
                    z2 = true;
                } else {
                    $composer$iv = $composer5;
                    $composer5.startReplaceGroup(199239562);
                    ComposerKt.sourceInformation($composer5, "217@7872L529,231@8414L176,383@16932L30,384@16991L17,384@16975L33");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer5, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    adding$delegate = adding$delegate2;
                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        function1 = constructor;
                        $composer5.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer5);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i6 = ((384 >> 6) & 112) | 6;
                    RowScope $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2430 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer5, 1015018391, "C218@7942L139,222@8098L27,223@8142L245:InfoCardEditor.kt#xib241");
                    TextKt.m2373Text4IGK_g("今日の情報", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199686, 0, 131026);
                    SpacerKt.Spacer(RowScope.weight$default($this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2430, Modifier.INSTANCE, 1.0f, false, 2, null), $composer5, 0);
                    $dirty = $dirty3;
                    obj = null;
                    ButtonKt.TextButton(onClose, null, false, null, null, null, null, null, null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6759getLambda1$app_debug(), $composer5, (($dirty3 >> 6) & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    TextKt.m2373Text4IGK_g("カードの並び替え・表示・削除ができます", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(12), 7, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3126, 0, 131056);
                    if (InfoCardEditorContent$lambda$5(rows$delegate).isEmpty()) {
                        $composer5.startReplaceGroup(199721178);
                        ComposerKt.sourceInformation($composer5, "237@8641L184");
                        TextKt.m2373Text4IGK_g("カードがありません", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(18), 1, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3126, 0, 131056);
                        $composer5.endReplaceGroup();
                        $composer3 = $composer5;
                        obj = null;
                        $composer$iv = $composer$iv;
                        adding$delegate = adding$delegate;
                        $composer2 = $composer5;
                        str = "CC(remember):InfoCardEditor.kt#9igjgp";
                        z2 = true;
                    } else {
                        $composer5.startReplaceGroup(200185000);
                        ComposerKt.sourceInformation($composer5, "243@8879L23,*244@8953L7,253@9318L7587,247@9031L7874");
                        listState = LazyListStateKt.rememberLazyListState(0, 0, $composer5, 0, 3);
                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer5.consume(localDensity);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        Density $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2431 = (Density) objConsume;
                        fMo373toPx0680j_4 = $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2431.mo373toPx0680j_4(Dp.m6299constructorimpl(10));
                        if (InfoCardEditorContent$lambda$8(draggingId$delegate) == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(10));
                        z2 = true;
                        Modifier modifierM714heightInVpY3zN4$default = SizeKt.m714heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(430), 1, null);
                        Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM561spacedBy0680j_4;
                        $composer5.startReplaceGroup(1530492883);
                        str = "CC(remember):InfoCardEditor.kt#9igjgp";
                        ComposerKt.sourceInformation($composer5, str);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        $composer2 = $composer5;
                        invalid$iv = $composer2.changed(listState) | z3 | $composer2.changed(fMo373toPx0680j_4);
                        value$iv7 = $composer5.rememberedValue();
                        if (!invalid$iv || value$iv7 == Composer.INSTANCE.getEmpty()) {
                            $composer3 = $composer5;
                            value$iv7 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$40$lambda$39(rows$delegate, onCardsChange, listState, fMo373toPx0680j_4, draggingId$delegate, dragOffset$delegate, editingId$delegate, (LazyListScope) obj2);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv7);
                        } else {
                            $composer3 = $composer5;
                        }
                        $composer3.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierM714heightInVpY3zN4$default, listState, null, false, horizontalOrVertical, null, null, z, (Function1) value$iv7, $composer3, 24582, 108);
                        $composer3.endReplaceGroup();
                    }
                    $composer4 = $composer3;
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer4, 6);
                    $composer4.startReplaceGroup(1530730849);
                    ComposerKt.sourceInformation($composer4, str);
                    it$iv = $composer4.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$42$lambda$41(adding$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv;
                    }
                    $composer4.endReplaceGroup();
                    DashedAddButton((Function0) value$iv8, $composer4, 6);
                    $composer4.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                lInfoCardEditorContent$lambda$17 = InfoCardEditorContent$lambda$17(editingId$delegate);
                if (lInfoCardEditorContent$lambda$17 == null) {
                    id = lInfoCardEditorContent$lambda$17.longValue();
                    Iterable $this$firstOrNull$iv = InfoCardEditorContent$lambda$5(rows$delegate);
                    for (Object element$iv : $this$firstOrNull$iv) {
                        it = (InfoEditRow) element$iv;
                        if (it.getId() == id) {
                            z5 = z2;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            obj = element$iv;
                            break;
                        }
                    }
                    row = (InfoEditRow) obj;
                    $composer2.startReplaceGroup(1396492534);
                    ComposerKt.sourceInformation($composer2, "392@17219L111,396@17360L20,390@17142L252");
                    if (row != null) {
                        InfoCardSpec spec = row.getSpec();
                        $composer2.startReplaceGroup(1530738239);
                        ComposerKt.sourceInformation($composer2, str);
                        if (($dirty & 112) == 32) {
                            z4 = z2;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = $composer2.changed(id) | z4;
                        $this$cache$iv = $composer2;
                        value$iv9 = $this$cache$iv.rememberedValue();
                        if (invalid$iv2 || value$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return InfoCardEditorKt.InfoCardEditorContent$lambda$49$lambda$46$lambda$45(id, rows$delegate, onCardsChange, editingId$delegate, (InfoCardSpec) obj2);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv9);
                        }
                        Function1 function3 = (Function1) value$iv9;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1530742660);
                        ComposerKt.sourceInformation($composer2, str);
                        $this$cache$iv2 = $composer2;
                        it$iv2 = $this$cache$iv2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv10 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InfoCardEditorKt.InfoCardEditorContent$lambda$49$lambda$48$lambda$47(editingId$delegate);
                                }
                            };
                            $this$cache$iv2.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = it$iv2;
                        }
                        $composer2.endReplaceGroup();
                        WebSpecEditDialog(spec, function3, (Function0) value$iv10, $composer2, 384);
                    }
                    $composer2.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, 198727350, "C:InfoCardEditor.kt#xib241");
            if (InfoCardEditorContent$lambda$14(adding$delegate2)) {
                $composer5.startReplaceGroup(198454735);
                ComposerKt.sourceInformation($composer5, "208@7608L175,214@7810L18,201@7351L491");
                $this$any$iv = InfoCardEditorContent$lambda$5(rows$delegate);
                $i$f$any = 0;
                if ($this$any$iv instanceof Collection) {
                    it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z6 = false;
                            break;
                        }
                        it3 = (InfoEditRow) it2.next();
                        $this$any$iv2 = $this$any$iv;
                        $i$f$any2 = $i$f$any;
                        if (it3.getSpec().getKind() == InfoCardKind.WEEK) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            z6 = true;
                            break;
                        } else {
                            $i$f$any = $i$f$any2;
                            $this$any$iv = $this$any$iv2;
                        }
                    }
                } else {
                    it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z6 = false;
                            break;
                        }
                        it3 = (InfoEditRow) it2.next();
                        $this$any$iv2 = $this$any$iv;
                        $i$f$any2 = $i$f$any;
                        if (it3.getSpec().getKind() == InfoCardKind.WEEK) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            z6 = true;
                            break;
                        } else {
                            $i$f$any = $i$f$any2;
                            $this$any$iv = $this$any$iv2;
                        }
                    }
                }
                $this$any$iv3 = InfoCardEditorContent$lambda$5(rows$delegate);
                $i$f$any3 = 0;
                if ($this$any$iv3 instanceof Collection) {
                    it4 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z8 = false;
                            break;
                        }
                        it5 = (InfoEditRow) it4.next();
                        $this$any$iv4 = $this$any$iv3;
                        $i$f$any4 = $i$f$any3;
                        if (it5.getSpec().getKind() == InfoCardKind.NEWS) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            z8 = true;
                            break;
                        } else {
                            $i$f$any3 = $i$f$any4;
                            $this$any$iv3 = $this$any$iv4;
                        }
                    }
                } else {
                    it4 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z8 = false;
                            break;
                        }
                        it5 = (InfoEditRow) it4.next();
                        $this$any$iv4 = $this$any$iv3;
                        $i$f$any4 = $i$f$any3;
                        if (it5.getSpec().getKind() == InfoCardKind.NEWS) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            z8 = true;
                            break;
                        } else {
                            $i$f$any3 = $i$f$any4;
                            $this$any$iv3 = $this$any$iv4;
                        }
                    }
                }
                $composer5.startReplaceGroup(1530430751);
                ComposerKt.sourceInformation($composer5, r5);
                if (($dirty3 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv3 = z10 | $composer5.changedInstance(idGen);
                Object it$iv11 = $composer5.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv11 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$27$lambda$26(idGen, rows$delegate, onCardsChange, adding$delegate2, (InfoCardSpec) obj2);
                    }
                };
                $composer5.updateRememberedValue(value$iv11);
                Function1 function4 = (Function1) value$iv11;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(1530437058);
                ComposerKt.sourceInformation($composer5, r5);
                value$iv12 = $composer5.rememberedValue();
                if (value$iv12 == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$29$lambda$28(adding$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv12);
                }
                $composer5.endReplaceGroup();
                AddCardForm(z6, z8, function4, (Function0) value$iv12, $composer5, 3072);
                $composer5.endReplaceGroup();
                $composer4 = $composer5;
                $dirty = $dirty3;
                str = r5;
                $composer2 = $composer5;
                $composer$iv = $composer5;
                obj = null;
                z2 = true;
            } else {
                $composer$iv = $composer5;
                $composer5.startReplaceGroup(199239562);
                ComposerKt.sourceInformation($composer5, "217@7872L529,231@8414L176,383@16932L30,384@16991L17,384@16975L33");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer5, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                adding$delegate = adding$delegate2;
                ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function1 = constructor;
                    $composer5.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer5);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i10 = ((384 >> 6) & 112) | 6;
                RowScope $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2432 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer5, 1015018391, "C218@7942L139,222@8098L27,223@8142L245:InfoCardEditor.kt#xib241");
                TextKt.m2373Text4IGK_g("今日の情報", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199686, 0, 131026);
                SpacerKt.Spacer(RowScope.weight$default($this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2432, Modifier.INSTANCE, 1.0f, false, 2, null), $composer5, 0);
                $dirty = $dirty3;
                obj = null;
                ButtonKt.TextButton(onClose, null, false, null, null, null, null, null, null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6759getLambda1$app_debug(), $composer5, (($dirty3 >> 6) & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                TextKt.m2373Text4IGK_g("カードの並び替え・表示・削除ができます", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(12), 7, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3126, 0, 131056);
                if (InfoCardEditorContent$lambda$5(rows$delegate).isEmpty()) {
                    $composer5.startReplaceGroup(199721178);
                    ComposerKt.sourceInformation($composer5, "237@8641L184");
                    TextKt.m2373Text4IGK_g("カードがありません", PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(18), 1, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(12.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3126, 0, 131056);
                    $composer5.endReplaceGroup();
                    $composer3 = $composer5;
                    obj = null;
                    $composer$iv = $composer$iv;
                    adding$delegate = adding$delegate;
                    $composer2 = $composer5;
                    str = "CC(remember):InfoCardEditor.kt#9igjgp";
                    z2 = true;
                } else {
                    $composer5.startReplaceGroup(200185000);
                    ComposerKt.sourceInformation($composer5, "243@8879L23,*244@8953L7,253@9318L7587,247@9031L7874");
                    listState = LazyListStateKt.rememberLazyListState(0, 0, $composer5, 0, 3);
                    ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer5.consume(localDensity2);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    Density $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2433 = (Density) objConsume2;
                    fMo373toPx0680j_4 = $this$InfoCardEditorContent_u24lambda_u2443_u24lambda_u2433.mo373toPx0680j_4(Dp.m6299constructorimpl(10));
                    if (InfoCardEditorContent$lambda$8(draggingId$delegate) == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_5 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(10));
                    z2 = true;
                    Modifier modifierM714heightInVpY3zN4$default2 = SizeKt.m714heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(430), 1, null);
                    Arrangement.HorizontalOrVertical horizontalOrVertical2 = horizontalOrVerticalM561spacedBy0680j_5;
                    $composer5.startReplaceGroup(1530492883);
                    str = "CC(remember):InfoCardEditor.kt#9igjgp";
                    ComposerKt.sourceInformation($composer5, str);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    $composer2 = $composer5;
                    invalid$iv = $composer2.changed(listState) | z3 | $composer2.changed(fMo373toPx0680j_4);
                    value$iv7 = $composer5.rememberedValue();
                    if (invalid$iv) {
                        $composer3 = $composer5;
                        value$iv7 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$40$lambda$39(rows$delegate, onCardsChange, listState, fMo373toPx0680j_4, draggingId$delegate, dragOffset$delegate, editingId$delegate, (LazyListScope) obj2);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv7);
                    } else {
                        $composer3 = $composer5;
                        value$iv7 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$40$lambda$39(rows$delegate, onCardsChange, listState, fMo373toPx0680j_4, draggingId$delegate, dragOffset$delegate, editingId$delegate, (LazyListScope) obj2);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv7);
                    }
                    $composer3.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierM714heightInVpY3zN4$default2, listState, null, false, horizontalOrVertical2, null, null, z, (Function1) value$iv7, $composer3, 24582, 108);
                    $composer3.endReplaceGroup();
                }
                $composer4 = $composer3;
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(12)), $composer4, 6);
                $composer4.startReplaceGroup(1530730849);
                ComposerKt.sourceInformation($composer4, str);
                it$iv = $composer4.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$42$lambda$41(adding$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv;
                }
                $composer4.endReplaceGroup();
                DashedAddButton((Function0) value$iv8, $composer4, 6);
                $composer4.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            lInfoCardEditorContent$lambda$17 = InfoCardEditorContent$lambda$17(editingId$delegate);
            if (lInfoCardEditorContent$lambda$17 == null) {
                id = lInfoCardEditorContent$lambda$17.longValue();
                Iterable $this$firstOrNull$iv2 = InfoCardEditorContent$lambda$5(rows$delegate);
                while (r2.hasNext()) {
                    it = (InfoEditRow) element$iv;
                    if (it.getId() == id) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        obj = element$iv;
                        break;
                    }
                }
                row = (InfoEditRow) obj;
                $composer2.startReplaceGroup(1396492534);
                ComposerKt.sourceInformation($composer2, "392@17219L111,396@17360L20,390@17142L252");
                if (row != null) {
                    InfoCardSpec spec2 = row.getSpec();
                    $composer2.startReplaceGroup(1530738239);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty & 112) == 32) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = $composer2.changed(id) | z4;
                    $this$cache$iv = $composer2;
                    value$iv9 = $this$cache$iv.rememberedValue();
                    if (invalid$iv2) {
                        value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$49$lambda$46$lambda$45(id, rows$delegate, onCardsChange, editingId$delegate, (InfoCardSpec) obj2);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv9);
                    } else {
                        value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$49$lambda$46$lambda$45(id, rows$delegate, onCardsChange, editingId$delegate, (InfoCardSpec) obj2);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv9);
                    }
                    Function1 function5 = (Function1) value$iv9;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1530742660);
                    ComposerKt.sourceInformation($composer2, str);
                    $this$cache$iv2 = $composer2;
                    it$iv2 = $this$cache$iv2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv10 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InfoCardEditorKt.InfoCardEditorContent$lambda$49$lambda$48$lambda$47(editingId$delegate);
                            }
                        };
                        $this$cache$iv2.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceGroup();
                    WebSpecEditDialog(spec2, function5, (Function0) value$iv10, $composer2, 384);
                }
                $composer2.endReplaceGroup();
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InfoCardEditorKt.InfoCardEditorContent$lambda$50(cards, onCardsChange, onClose, handleBack, modifier5, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InfoEditRow> InfoCardEditorContent$lambda$5(MutableState<List<InfoEditRow>> mutableState) {
        MutableState<List<InfoEditRow>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long InfoCardEditorContent$lambda$8(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float InfoCardEditorContent$lambda$11(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoCardEditorContent$lambda$12(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final boolean InfoCardEditorContent$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void InfoCardEditorContent$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Long InfoCardEditorContent$lambda$17(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$21$lambda$20(Function0 $onClose, MutableState $adding$delegate) {
        if (InfoCardEditorContent$lambda$14($adding$delegate)) {
            InfoCardEditorContent$lambda$15($adding$delegate, false);
        } else {
            $onClose.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoCardEditorContent$commit(Function1<? super List<InfoCardSpec>, Unit> function1, MutableState<List<InfoEditRow>> mutableState, List<InfoEditRow> list) {
        mutableState.setValue(list);
        List<InfoEditRow> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            InfoEditRow it = (InfoEditRow) item$iv$iv;
            destination$iv$iv.add(it.getSpec());
        }
        function1.invoke((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoCardEditorContent$updateSpec(MutableState<List<InfoEditRow>> mutableState, Function1<? super List<InfoCardSpec>, Unit> function1, long id, InfoCardSpec spec) {
        Iterable $this$map$iv = InfoCardEditorContent$lambda$5(mutableState);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            InfoEditRow it = (InfoEditRow) item$iv$iv;
            if (it.getId() == id) {
                it = InfoEditRow.copy$default(it, 0L, spec, 1, null);
            }
            destination$iv$iv.add(it);
        }
        InfoCardEditorContent$commit(function1, mutableState, (List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$43$lambda$27$lambda$26(InfoCardEditorKt$InfoCardEditorContent$idGen$1$1 $idGen, MutableState $rows$delegate, Function1 $onCardsChange, MutableState $adding$delegate, InfoCardSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        List<InfoEditRow> listInfoCardEditorContent$lambda$5 = InfoCardEditorContent$lambda$5($rows$delegate);
        long next = $idGen.getNext();
        $idGen.setNext(1 + next);
        InfoCardEditorContent$commit($onCardsChange, $rows$delegate, CollectionsKt.plus((Collection<? extends InfoEditRow>) listInfoCardEditorContent$lambda$5, new InfoEditRow(next, spec)));
        InfoCardEditorContent$lambda$15($adding$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$43$lambda$29$lambda$28(MutableState $adding$delegate) {
        InfoCardEditorContent$lambda$15($adding$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$43$lambda$40$lambda$39(final MutableState $rows$delegate, final Function1 $onCardsChange, final LazyListState $listState, final float $spacingPx, final MutableState $draggingId$delegate, final MutableState $dragOffset$delegate, final MutableState $editingId$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<InfoEditRow> listInfoCardEditorContent$lambda$5 = InfoCardEditorContent$lambda$5($rows$delegate);
        final Function1 key$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InfoCardEditorKt.InfoCardEditorContent$lambda$43$lambda$40$lambda$39$lambda$32((InfoEditRow) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$lambda$43$lambda$40$lambda$39$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((InfoEditRow) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(InfoEditRow infoEditRow) {
                return null;
            }
        };
        LazyColumn.items(listInfoCardEditorContent$lambda$5.size(), new Function1<Integer, Object>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$lambda$43$lambda$40$lambda$39$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listInfoCardEditorContent$lambda$5.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$lambda$43$lambda$40$lambda$39$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listInfoCardEditorContent$lambda$5.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$lambda$43$lambda$40$lambda$39$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:101:0x0249  */
            /* JADX WARN: Code duplicated, block: B:116:0x029a  */
            /* JADX WARN: Code duplicated, block: B:119:0x02c9  */
            /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:63:0x017e A[PHI: r3
  0x017e: PHI (r3v10 'row' com.qnaiv.folddesktop.InfoEditRow) = (r3v8 'row' com.qnaiv.folddesktop.InfoEditRow), (r3v11 'row' com.qnaiv.folddesktop.InfoEditRow) binds: [B:62:0x017c, B:58:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:71:0x0199  */
            /* JADX WARN: Code duplicated, block: B:86:0x01f0  */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                float fInfoCardEditorContent$lambda$11;
                final InfoEditRow row;
                boolean z;
                boolean invalid$iv;
                Object value$iv;
                boolean invalid$iv2;
                Object value$iv2;
                boolean invalid$iv3;
                Object value$iv3;
                boolean invalid$iv4;
                Object value$iv4;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int $changed2 = $dirty & 14;
                InfoEditRow row2 = (InfoEditRow) listInfoCardEditorContent$lambda$5.get(it);
                $composer.startReplaceGroup(-649294289);
                ComposerKt.sourceInformation($composer, "C*263@9820L5982,356@15850L310,364@16201L173,369@16420L358,378@16817L22,255@9402L7463:InfoCardEditor.kt#xib241");
                Long lInfoCardEditorContent$lambda$8 = InfoCardEditorKt.InfoCardEditorContent$lambda$8($draggingId$delegate);
                boolean z2 = true;
                boolean z3 = lInfoCardEditorContent$lambda$8 != null && lInfoCardEditorContent$lambda$8.longValue() == row2.getId();
                Long lInfoCardEditorContent$lambda$9 = InfoCardEditorKt.InfoCardEditorContent$lambda$8($draggingId$delegate);
                long id = row2.getId();
                if (lInfoCardEditorContent$lambda$9 != null && lInfoCardEditorContent$lambda$9.longValue() == id) {
                    fInfoCardEditorContent$lambda$11 = InfoCardEditorKt.InfoCardEditorContent$lambda$11($dragOffset$delegate);
                } else {
                    fInfoCardEditorContent$lambda$11 = 0.0f;
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Long lValueOf = Long.valueOf(row2.getId());
                $composer.startReplaceGroup(1225992907);
                ComposerKt.sourceInformation($composer, "CC(remember):InfoCardEditor.kt#9igjgp");
                boolean invalid$iv5 = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(row2)) || ($changed2 & 48) == 32) | $composer.changed($onCardsChange) | $composer.changed($listState) | $composer.changed($spacingPx);
                Object value$iv5 = $composer.rememberedValue();
                if (invalid$iv5 || value$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$1$1(row2, $draggingId$delegate, $dragOffset$delegate, $onCardsChange, $rows$delegate, $listState, $spacingPx, null);
                    $composer.updateRememberedValue(value$iv5);
                }
                r15.endReplaceGroup();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, lValueOf, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5);
                r15.startReplaceGroup(1226180195);
                ComposerKt.sourceInformation(r15, r12);
                boolean zChanged = r15.changed($onCardsChange);
                if ((($changed2 & 112) ^ 48) > 32) {
                    row = row2;
                    if ($composer.changed(row)) {
                        z = true;
                    }
                    invalid$iv = zChanged | z;
                    Object it$iv = r15.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState = $rows$delegate;
                        final Function1 function1 = $onCardsChange;
                        value$iv = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState, function1, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, !row.getSpec().getVisible(), false, 23, null));
                            }
                        };
                        r15.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    Function0 function0 = (Function0) value$iv;
                    r15.endReplaceGroup();
                    r15.startReplaceGroup(1226191290);
                    ComposerKt.sourceInformation(r15, r12);
                    invalid$iv2 = r15.changed($onCardsChange) | (((($changed2 & 112) ^ 48) <= 32 && r15.changed(row)) || ($changed2 & 48) == 32);
                    Object it$iv2 = r15.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState2 = $rows$delegate;
                        final Function1 function2 = $onCardsChange;
                        value$iv2 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$3$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                Function1<List<InfoCardSpec>, Unit> function3 = function2;
                                MutableState<List<InfoEditRow>> mutableState3 = mutableState2;
                                Iterable $this$filter$iv = InfoCardEditorKt.InfoCardEditorContent$lambda$5(mutableState2);
                                InfoEditRow infoEditRow = row;
                                Collection destination$iv$iv = new ArrayList();
                                for (Object element$iv$iv : $this$filter$iv) {
                                    InfoEditRow it2 = (InfoEditRow) element$iv$iv;
                                    if (it2.getId() != infoEditRow.getId()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                InfoCardEditorKt.InfoCardEditorContent$commit(function3, mutableState3, (List) destination$iv$iv);
                            }
                        };
                        r15.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    Function0 function3 = (Function0) value$iv2;
                    r15.endReplaceGroup();
                    r15.startReplaceGroup(1226198483);
                    ComposerKt.sourceInformation(r15, r12);
                    invalid$iv3 = r15.changed($onCardsChange) | (((($changed2 & 112) ^ 48) <= 32 && r15.changed(row)) || ($changed2 & 48) == 32);
                    Object it$iv3 = r15.rememberedValue();
                    if (!invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState3 = $rows$delegate;
                        final Function1 function4 = $onCardsChange;
                        value$iv3 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$4$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState3, function4, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, false, !row.getSpec().getHalfWidth(), 15, null));
                            }
                        };
                        r15.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    Function0 function5 = (Function0) value$iv3;
                    r15.endReplaceGroup();
                    r15.startReplaceGroup(1226210851);
                    ComposerKt.sourceInformation(r15, "CC(remember):InfoCardEditor.kt#9igjgp");
                    if (((($changed2 & 112) ^ 48) > 32 || !r15.changed(row)) && ($changed2 & 48) != 32) {
                    }
                    invalid$iv4 = z2;
                    Object it$iv4 = r15.rememberedValue();
                    if (!invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState4 = $editingId$delegate;
                        value$iv4 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$5$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState4.setValue(Long.valueOf(row.getId()));
                            }
                        };
                        r15.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    r15.endReplaceGroup();
                    InfoCardEditorKt.InfoEditorRow(row, z3, fInfoCardEditorContent$lambda$11, modifierPointerInput, function0, function3, function5, (Function0) value$iv4, r15, ($changed2 >> 3) & 14);
                    r15.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                row = row2;
                if (($changed2 & 48) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv = zChanged | z;
                Object it$iv5 = r15.rememberedValue();
                if (!invalid$iv) {
                    final MutableState<List<InfoEditRow>> mutableState5 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function6 = $onCardsChange;
                    value$iv = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState5, function6, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, !row.getSpec().getVisible(), false, 23, null));
                        }
                    };
                    r15.updateRememberedValue(value$iv);
                } else {
                    final MutableState<List<InfoEditRow>> mutableState6 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function7 = $onCardsChange;
                    value$iv = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState6, function7, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, !row.getSpec().getVisible(), false, 23, null));
                        }
                    };
                    r15.updateRememberedValue(value$iv);
                }
                Function0 function8 = (Function0) value$iv;
                r15.endReplaceGroup();
                r15.startReplaceGroup(1226191290);
                ComposerKt.sourceInformation(r15, r12);
                invalid$iv2 = r15.changed($onCardsChange) | (((($changed2 & 112) ^ 48) <= 32 && r15.changed(row)) || ($changed2 & 48) == 32);
                Object it$iv6 = r15.rememberedValue();
                if (!invalid$iv2) {
                    final MutableState<List<InfoEditRow>> mutableState7 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function9 = $onCardsChange;
                    value$iv2 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$3$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Function1<List<InfoCardSpec>, Unit> function10 = function9;
                            MutableState<List<InfoEditRow>> mutableState8 = mutableState7;
                            Iterable $this$filter$iv = InfoCardEditorKt.InfoCardEditorContent$lambda$5(mutableState7);
                            InfoEditRow infoEditRow = row;
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                InfoEditRow it2 = (InfoEditRow) element$iv$iv;
                                if (it2.getId() != infoEditRow.getId()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            InfoCardEditorKt.InfoCardEditorContent$commit(function10, mutableState8, (List) destination$iv$iv);
                        }
                    };
                    r15.updateRememberedValue(value$iv2);
                } else {
                    final MutableState<List<InfoEditRow>> mutableState8 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function10 = $onCardsChange;
                    value$iv2 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$3$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Function1<List<InfoCardSpec>, Unit> function11 = function10;
                            MutableState<List<InfoEditRow>> mutableState9 = mutableState8;
                            Iterable $this$filter$iv = InfoCardEditorKt.InfoCardEditorContent$lambda$5(mutableState8);
                            InfoEditRow infoEditRow = row;
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                InfoEditRow it2 = (InfoEditRow) element$iv$iv;
                                if (it2.getId() != infoEditRow.getId()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            InfoCardEditorKt.InfoCardEditorContent$commit(function11, mutableState9, (List) destination$iv$iv);
                        }
                    };
                    r15.updateRememberedValue(value$iv2);
                }
                Function0 function11 = (Function0) value$iv2;
                r15.endReplaceGroup();
                r15.startReplaceGroup(1226198483);
                ComposerKt.sourceInformation(r15, r12);
                invalid$iv3 = r15.changed($onCardsChange) | (((($changed2 & 112) ^ 48) <= 32 && r15.changed(row)) || ($changed2 & 48) == 32);
                Object it$iv7 = r15.rememberedValue();
                if (invalid$iv3) {
                    final MutableState<List<InfoEditRow>> mutableState9 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function12 = $onCardsChange;
                    value$iv3 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$4$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState9, function12, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, false, !row.getSpec().getHalfWidth(), 15, null));
                        }
                    };
                    r15.updateRememberedValue(value$iv3);
                } else {
                    final MutableState<List<InfoEditRow>> mutableState10 = $rows$delegate;
                    final Function1<? super List<InfoCardSpec>, Unit> function13 = $onCardsChange;
                    value$iv3 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$4$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            InfoCardEditorKt.InfoCardEditorContent$updateSpec(mutableState10, function13, row.getId(), InfoCardSpec.copy$default(row.getSpec(), null, null, null, false, !row.getSpec().getHalfWidth(), 15, null));
                        }
                    };
                    r15.updateRememberedValue(value$iv3);
                }
                Function0 function14 = (Function0) value$iv3;
                r15.endReplaceGroup();
                r15.startReplaceGroup(1226210851);
                ComposerKt.sourceInformation(r15, "CC(remember):InfoCardEditor.kt#9igjgp");
                z2 = (($changed2 & 112) ^ 48) > 32 ? false : false;
                invalid$iv4 = z2;
                Object it$iv8 = r15.rememberedValue();
                if (!invalid$iv4) {
                    final MutableState<Long> mutableState11 = $editingId$delegate;
                    value$iv4 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$5$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState11.setValue(Long.valueOf(row.getId()));
                        }
                    };
                    r15.updateRememberedValue(value$iv4);
                } else {
                    final MutableState<Long> mutableState12 = $editingId$delegate;
                    value$iv4 = new Function0<Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$InfoCardEditorContent$3$6$1$2$5$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState12.setValue(Long.valueOf(row.getId()));
                        }
                    };
                    r15.updateRememberedValue(value$iv4);
                }
                r15.endReplaceGroup();
                InfoCardEditorKt.InfoEditorRow(row, z3, fInfoCardEditorContent$lambda$11, modifierPointerInput, function8, function11, function14, (Function0) value$iv4, r15, ($changed2 >> 3) & 14);
                r15.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object InfoCardEditorContent$lambda$43$lambda$40$lambda$39$lambda$32(InfoEditRow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$43$lambda$42$lambda$41(MutableState $adding$delegate) {
        InfoCardEditorContent$lambda$15($adding$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$49$lambda$46$lambda$45(long $id, MutableState $rows$delegate, Function1 $onCardsChange, MutableState $editingId$delegate, InfoCardSpec newSpec) {
        Intrinsics.checkNotNullParameter(newSpec, "newSpec");
        InfoCardEditorContent$updateSpec($rows$delegate, $onCardsChange, $id, newSpec);
        $editingId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoCardEditorContent$lambda$49$lambda$48$lambda$47(MutableState $editingId$delegate) {
        $editingId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final ImageVector kindIcon(InfoCardKind kind) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return CalendarMonthKt.getCalendarMonth(Icons.Outlined.INSTANCE);
            case 2:
                return ArticleKt.getArticle(Icons.Outlined.INSTANCE);
            case 3:
                return LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final String kindLabel(InfoCardKind kind) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return "予定";
            case 2:
                return "ニュース";
            case 3:
                return "Web";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoEditorRow(final InfoEditRow row, final boolean isDragging, final float dragOffsetPx, final Modifier handleModifier, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Composer $composer2;
        Function0<ComposeUiNode> function6;
        Modifier.Companion companionM269clickableXHw0xAI$default;
        Function0<ComposeUiNode> function7;
        Function0<ComposeUiNode> function8;
        String strKindLabel;
        String url;
        ImageVector visibilityOff;
        long jM7124getMuted0d7_KjU;
        Object value$iv2;
        Composer $composer3 = $composer.startRestartGroup(-533087848);
        ComposerKt.sourceInformation($composer3, "C(InfoEditorRow)P(7,2!2,5!1,6)431@18214L200,428@18124L3115:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(row) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isDragging) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(dragOffsetPx) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(handleModifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 8388608 : 4194304;
        }
        int $dirty2 = $dirty;
        if ((4793491 & $dirty2) != 4793490 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-533087848, $dirty2, -1, "com.qnaiv.folddesktop.InfoEditorRow (InfoCardEditor.kt:426)");
            }
            InfoCardSpec spec = row.getSpec();
            Modifier modifierZIndex = ZIndexModifierKt.zIndex(Modifier.INSTANCE, isDragging ? 1.0f : 0.0f);
            $composer3.startReplaceGroup(760180554);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 112) == 32) | (($dirty2 & 896) == 256);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InfoCardEditorKt.InfoEditorRow$lambda$52$lambda$51(isDragging, dragOffsetPx, (Density) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(SizeKt.fillMaxWidth$default(OffsetKt.offset(modifierZIndex, (Function1) value$iv), 0.0f, 1, null), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(14))), Dp.m6299constructorimpl(8), Dp.m6299constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                function4 = constructor;
                $composer3.createNode(function4);
            } else {
                function4 = constructor;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$InfoEditorRow_u24lambda_u2460 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1204666115, "C446@18674L161,452@18844L469,467@19322L29,468@19360L1442,506@20811L288,515@21108L125:InfoCardEditor.kt#xib241");
            Modifier modifier$iv2 = SizeKt.m728sizeVpY3zN4(handleModifier, Dp.m6299constructorimpl(28), Dp.m6299constructorimpl(42));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor2;
                $composer3.createNode(function5);
            } else {
                function5 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            $composer2 = $composer3;
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1026124775, "C450@18815L10:InfoCardEditor.kt#xib241");
            DragDots($composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv3 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(40)), Ledger.INSTANCE.m7128getPaper0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(10)));
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function6 = constructor3;
                $composer3.createNode(function6);
            } else {
                function6 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1025872590, "C459@19062L241:InfoCardEditor.kt#xib241");
            IconKt.m1830Iconww6aTOc(kindIcon(spec.getKind()), (String) null, AlphaKt.alpha(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(21)), spec.getVisible() ? 1.0f : 0.4f), Ledger.INSTANCE.m7123getInk0d7_KjU(), $composer3, 48, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer3, 6);
            Modifier modifierWeight$default = RowScope.weight$default($this$InfoEditorRow_u24lambda_u2460, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer3.startReplaceGroup(-1208043615);
            ComposerKt.sourceInformation($composer3, "472@19523L12");
            if (spec.getKind() == InfoCardKind.WEB) {
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer3.startReplaceGroup(-1208041171);
                ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
                boolean invalid$iv2 = (29360128 & $dirty2) == 8388608;
                Object it$iv2 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.InfoEditorRow$lambda$60$lambda$56$lambda$55(function3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer3.endReplaceGroup();
                companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv2, 7, null);
            } else {
                companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv4 = AlphaKt.alpha(modifierWeight$default.then(companionM269clickableXHw0xAI$default), spec.getVisible() ? 1.0f : 0.45f);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function7 = constructor4;
                $composer3.createNode(function7);
            } else {
                function7 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1025242143, "C477@19670L696,495@20379L413:InfoCardEditor.kt#xib241");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv5 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function8 = constructor5;
                $composer3.createNode(function8);
            } else {
                function8 = constructor5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i10 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2047886528, "C478@19740L435,489@20192L28,490@20237L115:InfoCardEditor.kt#xib241");
            if (WhenMappings.$EnumSwitchMapping$0[spec.getKind().ordinal()] == 3) {
                String name = spec.getName();
                if (StringsKt.isBlank(name)) {
                    name = "Web";
                }
                strKindLabel = name;
            } else {
                strKindLabel = kindLabel(spec.getKind());
            }
            TextKt.m2373Text4IGK_g(strKindLabel, (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(14.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer3, 6);
            WidthChip(spec.getHalfWidth(), function2, $composer3, ($dirty2 >> 15) & 112);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            switch (WhenMappings.$EnumSwitchMapping$0[spec.getKind().ordinal()]) {
                case 1:
                    url = "カレンダーの予定を表示";
                    break;
                case 2:
                    url = "Yahoo!ニュースの見出し";
                    break;
                case 3:
                    url = spec.getUrl();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            TextKt.m2373Text4IGK_g(url, PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(2), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 3120, 120816);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (spec.getVisible()) {
                visibilityOff = VisibilityKt.getVisibility(Icons.Outlined.INSTANCE);
            } else {
                visibilityOff = VisibilityOffKt.getVisibilityOff(Icons.Outlined.INSTANCE);
            }
            if (spec.getVisible()) {
                jM7124getMuted0d7_KjU = Ledger.INSTANCE.m7123getInk0d7_KjU();
            } else {
                jM7124getMuted0d7_KjU = Ledger.INSTANCE.m7124getMuted0d7_KjU();
            }
            m7095IconActioniJQMabo(visibilityOff, jM7124getMuted0d7_KjU, function0, $composer3, ($dirty2 >> 6) & 896);
            m7095IconActioniJQMabo(DeleteKt.getDelete(Icons.Outlined.INSTANCE), Ledger.INSTANCE.m7136getSub0d7_KjU(), function1, $composer3, ($dirty2 >> 9) & 896);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.InfoEditorRow$lambda$61(row, isDragging, dragOffsetPx, handleModifier, function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset InfoEditorRow$lambda$52$lambda$51(boolean $isDragging, float $dragOffsetPx, Density offset) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if ($isDragging) {
            iRoundToInt = MathKt.roundToInt($dragOffsetPx);
        } else {
            iRoundToInt = 0;
        }
        return IntOffset.m6418boximpl(IntOffsetKt.IntOffset(0, iRoundToInt));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoEditorRow$lambda$60$lambda$56$lambda$55(Function0 $onEdit) {
        $onEdit.invoke();
        return Unit.INSTANCE;
    }

    private static final void DragDots(Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(1664208312);
        ComposerKt.sourceInformation($composer2, "C(DragDots)527@21414L410,527@21361L463:InfoCardEditor.kt#xib241");
        if ($changed == 0 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1664208312, $changed, -1, "com.qnaiv.folddesktop.DragDots (InfoCardEditor.kt:526)");
            }
            Modifier modifierM728sizeVpY3zN4 = SizeKt.m728sizeVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(12), Dp.m6299constructorimpl(20));
            $composer2.startReplaceGroup(1350342453);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InfoCardEditorKt.DragDots$lambda$63$lambda$62((DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM728sizeVpY3zN4, (Function1) value$iv, $composer2, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.DragDots$lambda$64($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DragDots$lambda$63$lambda$62(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float r = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 1.5d));
        for (int col = 0; col < 2; col++) {
            for (int rowI = 0; rowI < 3; rowI++) {
                DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, Ledger.INSTANCE.m7124getMuted0d7_KjU(), r, androidx.compose.ui.geometry.OffsetKt.Offset(Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) * ((col * 0.4f) + 0.3f), Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) * ((rowI * 0.3f) + 0.2f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final void WidthChip(final boolean half, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function1;
        FontWeight normal;
        Composer $composer2 = $composer.startRestartGroup(-1333395444);
        ComposerKt.sourceInformation($composer2, "C(WidthChip)557@22287L13,550@22070L562:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(half) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1333395444, $dirty, -1, "com.qnaiv.folddesktop.WidthChip (InfoCardEditor.kt:549)");
            }
            Modifier modifierM247borderxT4_qwU = BorderKt.m247borderxT4_qwU(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, Ledger.INSTANCE.m7128getPaper0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(999))), Dp.m6299constructorimpl(1), Ledger.INSTANCE.m7120getHair0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(999)));
            $composer2.startReplaceGroup(1545393026);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv = ($dirty & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.WidthChip$lambda$66$lambda$65(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierM247borderxT4_qwU, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(8), Dp.m6299constructorimpl(3));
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
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 554029107, "C560@22374L252:InfoCardEditor.kt#xib241");
            String str = half ? "半幅" : "全幅";
            Ledger ledger = Ledger.INSTANCE;
            long jM7099getAccent0d7_KjU = half ? ledger.m7099getAccent0d7_KjU() : ledger.m7136getSub0d7_KjU();
            long sp = TextUnitKt.getSp(10.5d);
            if (half) {
                normal = FontWeight.INSTANCE.getBold();
            } else {
                normal = FontWeight.INSTANCE.getNormal();
            }
            TextKt.m2373Text4IGK_g(str, (Modifier) null, jM7099getAccent0d7_KjU, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.WidthChip$lambda$68(half, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WidthChip$lambda$66$lambda$65(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: IconAction-iJQMabo, reason: not valid java name */
    private static final void m7095IconActioniJQMabo(final ImageVector icon, final long tint, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-1547221966);
        ComposerKt.sourceInformation($composer2, "C(IconAction)P(!1,2:c#ui.graphics.Color)578@22788L13,577@22744L242:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1547221966, $dirty2, -1, "com.qnaiv.folddesktop.IconAction (InfoCardEditor.kt:576)");
            }
            Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(38));
            $composer2.startReplaceGroup(547768921);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 896) == 256;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.IconAction_iJQMabo$lambda$70$lambda$69(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m269clickableXHw0xAI$default(modifierM726size3ABfNKs, false, null, null, (Function0) value$iv, 7, null);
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
            ComposerKt.sourceInformationMarkerStart($composer2, -840613917, "C581@22863L117:InfoCardEditor.kt#xib241");
            IconKt.m1830Iconww6aTOc(icon, (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(20)), tint, $composer2, ($dirty2 & 14) | 432 | (($dirty2 << 6) & 7168), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.IconAction_iJQMabo$lambda$72(icon, tint, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconAction_iJQMabo$lambda$70$lambda$69(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void DashedAddButton(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2 = $composer.startRestartGroup(-1363731584);
        ComposerKt.sourceInformation($composer2, "C(DashedAddButton)595@23267L835,620@24171L13,593@23192L1487:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1363731584, $dirty, -1, "com.qnaiv.folddesktop.DashedAddButton (InfoCardEditor.kt:592)");
            }
            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(52));
            $composer2.startReplaceGroup(69306952);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InfoCardEditorKt.DashedAddButton$lambda$75$lambda$74((DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(DrawModifierKt.drawBehind(modifierM712height3ABfNKs, (Function1) value$iv), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(14)));
            $composer2.startReplaceGroup(69335058);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.DashedAddButton$lambda$77$lambda$76(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m269clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) value$iv2, 7, null);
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
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 526335060, "C623@24246L427:InfoCardEditor.kt#xib241");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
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
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1524827841, "C624@24312L166,629@24491L28,630@24532L131:InfoCardEditor.kt#xib241");
            IconKt.m1830Iconww6aTOc(AddKt.getAdd(Icons.Filled.INSTANCE), (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), Ledger.INSTANCE.m7099getAccent0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(4)), $composer2, 6);
            TextKt.m2373Text4IGK_g("カードを追加", (Modifier) null, Ledger.INSTANCE.m7099getAccent0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.DashedAddButton$lambda$80(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashedAddButton$lambda$75$lambda$74(DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float inset = drawBehind.mo373toPx0680j_4(Dp.m6299constructorimpl(1));
        Path $this$DashedAddButton_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473 = AndroidPath_androidKt.Path();
        Path.addRoundRect$default($this$DashedAddButton_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473, RoundRectKt.m3653RoundRectgG7oq9Y(inset, inset, Size.m3668getWidthimpl(drawBehind.mo4396getSizeNHjbRc()) - inset, Size.m3665getHeightimpl(drawBehind.mo4396getSizeNHjbRc()) - inset, CornerRadiusKt.CornerRadius$default(drawBehind.mo373toPx0680j_4(Dp.m6299constructorimpl(13)), 0.0f, 2, null)), null, 2, null);
        DrawScope.m4386drawPathLG529CI$default(drawBehind, $this$DashedAddButton_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473, Ledger.INSTANCE.m7099getAccent0d7_KjU(), 0.0f, new Stroke(drawBehind.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 1.2d)), 0.0f, 0, 0, PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{drawBehind.mo373toPx0680j_4(Dp.m6299constructorimpl(7)), drawBehind.mo373toPx0680j_4(Dp.m6299constructorimpl(5))}, 0.0f, 2, null), 14, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashedAddButton$lambda$77$lambda$76(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void AddCardForm(final boolean hasWeek, final boolean hasNews, final Function1<? super InfoCardSpec, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Function0<ComposeUiNode> function3;
        Object value$iv4;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Object value$iv5;
        Object value$iv6;
        final MutableState nameText$delegate;
        final MutableState urlText$delegate;
        Object value$iv7;
        Function0<ComposeUiNode> function6;
        Object value$iv8;
        Object value$iv9;
        Composer $composer3 = $composer.startRestartGroup(-1502764744);
        ComposerKt.sourceInformation($composer3, "C(AddCardForm)P(1)650@25065L57,653@25142L70,656@25233L31,657@25300L21,657@25269L4314:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(hasWeek) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(hasNews) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502764744, $dirty2, -1, "com.qnaiv.folddesktop.AddCardForm (InfoCardEditor.kt:649)");
            }
            $composer3.startReplaceGroup(753641969);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(InfoCardKind.WEB, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState kind$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(753644446);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(InfoCardStore.DEFAULT_WEB_URL, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState urlText$delegate2 = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(753647319);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState nameText$delegate2 = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -83868839, "C658@25334L622,676@25965L185,681@26159L814,747@28508L30,756@28888L478,750@28629L948:InfoCardEditor.kt#xib241");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            $composer2 = $composer3;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor2;
                $composer3.createNode(function3);
            } else {
                function3 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$AddCardForm_u24lambda_u24108_u24lambda_u2493 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1705991115, "C659@25400L128,663@25541L27,665@25633L12,664@25581L365:InfoCardEditor.kt#xib241");
            TextKt.m2373Text4IGK_g("カードを追加", (Modifier) null, Ledger.INSTANCE.m7123getInk0d7_KjU(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
            SpacerKt.Spacer(RowScope.weight$default($this$AddCardForm_u24lambda_u24108_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
            Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(34));
            $composer3.startReplaceGroup(747775554);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 7168) == 2048;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.AddCardForm$lambda$108$lambda$93$lambda$91$lambda$90(function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv3 = ClickableKt.m269clickableXHw0xAI$default(modifierM726size3ABfNKs, false, null, null, (Function0) value$iv4, 7, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor3;
                $composer3.createNode(function4);
            } else {
                function4 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 788890501, "C668@25731L201:InfoCardEditor.kt#xib241");
            IconKt.m1830Iconww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(20)), Ledger.INSTANCE.m7123getInk0d7_KjU(), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m2373Text4IGK_g("種類", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(14), 0.0f, Dp.m6299constructorimpl(8), 5, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199734, 0, 131024);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier$iv4 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv4 << 6;
            int $changed$iv$iv$iv4 = ($i$f$Row & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor4;
                $composer3.createNode(function5);
            } else {
                function5 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i8 = ((48 >> 6) & 112) | 6;
            RowScope $this$AddCardForm_u24lambda_u24108_u24lambda_u24100 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1706840453, "C689@26454L28,684@26251L231,695@26698L28,690@26495L231,701@26936L27,696@26739L224:InfoCardEditor.kt#xib241");
            InfoCardKind infoCardKind = InfoCardKind.WEEK;
            boolean z = AddCardForm$lambda$82(kind$delegate) == InfoCardKind.WEEK;
            boolean z2 = !hasWeek;
            Modifier modifierWeight$default = RowScope.weight$default($this$AddCardForm_u24lambda_u24108_u24lambda_u24100, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer3.startReplaceGroup(747801842);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.AddCardForm$lambda$108$lambda$100$lambda$95$lambda$94(kind$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
            }
            $composer3.endReplaceGroup();
            KindChip(infoCardKind, z, z2, modifierWeight$default, (Function0) value$iv10, $composer3, 24582, 0);
            InfoCardKind infoCardKind2 = InfoCardKind.NEWS;
            boolean z3 = AddCardForm$lambda$82(kind$delegate) == InfoCardKind.NEWS;
            boolean z4 = !hasNews;
            Modifier modifierWeight$default2 = RowScope.weight$default($this$AddCardForm_u24lambda_u24108_u24lambda_u24100, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer3.startReplaceGroup(747809650);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.AddCardForm$lambda$108$lambda$100$lambda$97$lambda$96(kind$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            $composer3.endReplaceGroup();
            KindChip(infoCardKind2, z3, z4, modifierWeight$default2, (Function0) value$iv5, $composer3, 24582, 0);
            InfoCardKind infoCardKind3 = InfoCardKind.WEB;
            boolean z5 = AddCardForm$lambda$82(kind$delegate) == InfoCardKind.WEB;
            Modifier modifierWeight$default3 = RowScope.weight$default($this$AddCardForm_u24lambda_u24108_u24lambda_u24100, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer3.startReplaceGroup(747817265);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.AddCardForm$lambda$108$lambda$100$lambda$99$lambda$98(kind$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            $composer3.endReplaceGroup();
            KindChip(infoCardKind3, z5, true, modifierWeight$default3, (Function0) value$iv6, $composer3, 24966, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (AddCardForm$lambda$82(kind$delegate) == InfoCardKind.WEB) {
                $composer3.startReplaceGroup(-82300147);
                ComposerKt.sourceInformation($composer3, "704@27026L240,713@27363L16,711@27279L201,717@27493L171,722@27677L259,732@28034L17,730@27949L203");
                TextKt.m2373Text4IGK_g("URL", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(16), 0.0f, Dp.m6299constructorimpl(8), 5, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199734, 0, 131024);
                String strAddCardForm$lambda$85 = AddCardForm$lambda$85(urlText$delegate2);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(551544583);
                ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
                Object it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    urlText$delegate = urlText$delegate2;
                    value$iv8 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InfoCardEditorKt.AddCardForm$lambda$108$lambda$102$lambda$101(urlText$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv8);
                } else {
                    urlText$delegate = urlText$delegate2;
                    value$iv8 = it$iv7;
                }
                $composer3.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strAddCardForm$lambda$85, (Function1<? super String, Unit>) value$iv8, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer3, 432, 12582912, 0, 8257528);
                TextKt.m2373Text4IGK_g("ホームにWebページをそのまま表示します", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(4), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3126, 0, 131056);
                TextKt.m2373Text4IGK_g("名前（任意）", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(14), 0.0f, Dp.m6299constructorimpl(8), 5, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199734, 0, 131024);
                String strAddCardForm$lambda$88 = AddCardForm$lambda$88(nameText$delegate2);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(551566056);
                ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
                Object it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    nameText$delegate = nameText$delegate2;
                    value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InfoCardEditorKt.AddCardForm$lambda$108$lambda$104$lambda$103(nameText$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                } else {
                    nameText$delegate = nameText$delegate2;
                    value$iv9 = it$iv8;
                }
                $composer3.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strAddCardForm$lambda$88, (Function1<? super String, Unit>) value$iv9, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer3, 432, 12582912, 0, 8257528);
                $composer3.endReplaceGroup();
            } else {
                nameText$delegate = nameText$delegate2;
                urlText$delegate = urlText$delegate2;
                $composer3.startReplaceGroup(-81178784);
                ComposerKt.sourceInformation($composer3, "737@28182L307");
                TextKt.m2373Text4IGK_g(AddCardForm$lambda$82(kind$delegate) == InfoCardKind.WEEK ? "カレンダーの予定を表示します" : "Yahoo!ニュースの見出しを表示します", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(14), 0.0f, 0.0f, 13, null), Ledger.INSTANCE.m7124getMuted0d7_KjU(), TextUnitKt.getSp(11.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                $composer3.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(20)), $composer3, 6);
            boolean canAdd = AddCardForm$lambda$82(kind$delegate) != InfoCardKind.WEB || (StringsKt.isBlank(AddCardForm$lambda$85(urlText$delegate)) ^ true);
            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(50));
            Ledger ledger = Ledger.INSTANCE;
            Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(modifierM712height3ABfNKs, canAdd ? ledger.m7099getAccent0d7_KjU() : ledger.m7124getMuted0d7_KjU(), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(999)));
            $composer3.startReplaceGroup(551593845);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 896) == 256;
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InfoCardEditorKt.AddCardForm$lambda$108$lambda$106$lambda$105(function1, kind$delegate, urlText$delegate, nameText$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv9;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv5 = ClickableKt.m269clickableXHw0xAI$default(modifierM235backgroundbw27NRU, canAdd, null, null, (Function0) value$iv7, 6, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function6 = constructor5;
                $composer3.createNode(function6);
            } else {
                function6 = constructor5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1709985806, "C771@29440L127:InfoCardEditor.kt#xib241");
            TextKt.m2373Text4IGK_g("追加する", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.AddCardForm$lambda$109(hasWeek, hasNews, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final InfoCardKind AddCardForm$lambda$82(MutableState<InfoCardKind> mutableState) {
        MutableState<InfoCardKind> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AddCardForm$lambda$85(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String AddCardForm$lambda$88(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$93$lambda$91$lambda$90(Function0 $onBack) {
        $onBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$100$lambda$95$lambda$94(MutableState $kind$delegate) {
        $kind$delegate.setValue(InfoCardKind.WEEK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$100$lambda$97$lambda$96(MutableState $kind$delegate) {
        $kind$delegate.setValue(InfoCardKind.NEWS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$100$lambda$99$lambda$98(MutableState $kind$delegate) {
        $kind$delegate.setValue(InfoCardKind.WEB);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$102$lambda$101(MutableState $urlText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $urlText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$104$lambda$103(MutableState $nameText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $nameText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCardForm$lambda$108$lambda$106$lambda$105(Function1 $onAdd, MutableState $kind$delegate, MutableState $urlText$delegate, MutableState $nameText$delegate) {
        String string;
        InfoCardKind infoCardKindAddCardForm$lambda$82 = AddCardForm$lambda$82($kind$delegate);
        if (AddCardForm$lambda$82($kind$delegate) == InfoCardKind.WEB) {
            string = StringsKt.trim((CharSequence) AddCardForm$lambda$85($urlText$delegate)).toString();
        } else {
            string = "";
        }
        $onAdd.invoke(new InfoCardSpec(infoCardKindAddCardForm$lambda$82, string, AddCardForm$lambda$82($kind$delegate) == InfoCardKind.WEB ? StringsKt.trim((CharSequence) AddCardForm$lambda$88($nameText$delegate)).toString() : "", false, false, 24, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:105:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:106:0x0301  */
    /* JADX WARN: Code duplicated, block: B:117:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x0407  */
    /* JADX WARN: Code duplicated, block: B:126:0x0410  */
    /* JADX WARN: Code duplicated, block: B:129:0x0463  */
    /* JADX WARN: Code duplicated, block: B:131:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0506  */
    /* JADX WARN: Code duplicated, block: B:135:0x050c  */
    /* JADX WARN: Code duplicated, block: B:147:0x060a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x022d  */
    private static final void KindChip(final InfoCardKind kind, final boolean selected, final boolean enabled, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        MeasurePolicy measurePolicy$iv;
        String str;
        BoxScope $this$KindChip_u24lambda_u24114;
        long jM7100getAreaSurface0d7_KjU;
        boolean z;
        boolean invalid$iv;
        Object value$iv;
        String str2;
        Modifier modifier3;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        long jM7123getInk0d7_KjU;
        long jM7123getInk0d7_KjU2;
        FontWeight normal;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-303666713);
        ComposerKt.sourceInformation($composer2, "C(KindChip)P(1,4)787@29757L1716:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(kind) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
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
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-303666713, $dirty2, -1, "com.qnaiv.folddesktop.KindChip (InfoCardEditor.kt:786)");
            }
            Modifier modifier$iv = AlphaKt.alpha(modifier4, enabled ? 1.0f : 0.35f);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i4 = ((0 >> 6) & 112) | 6;
                $this$KindChip_u24lambda_u24114 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1281536141, "C796@30150L13,788@29815L1106:InfoCardEditor.kt#xib241");
                Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(46));
                if (selected) {
                    long jM7099getAccent0d7_KjU = Ledger.INSTANCE.m7099getAccent0d7_KjU();
                    jM7100getAreaSurface0d7_KjU = Color.m3838copywmQWz5c(jM7099getAccent0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM7099getAccent0d7_KjU) : 0.13f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM7099getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM7099getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM7099getAccent0d7_KjU) : 0.0f);
                } else {
                    jM7100getAreaSurface0d7_KjU = Ledger.INSTANCE.m7100getAreaSurface0d7_KjU();
                }
                Modifier modifierM235backgroundbw27NRU = BackgroundKt.m235backgroundbw27NRU(modifierM712height3ABfNKs, jM7100getAreaSurface0d7_KjU, RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
                $composer2.startReplaceGroup(-456972791);
                ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
                if ((57344 & $dirty2) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv = z;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.KindChip$lambda$114$lambda$111$lambda$110(function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceGroup();
                str2 = str;
                modifier3 = modifier4;
                Modifier modifier$iv2 = ClickableKt.m269clickableXHw0xAI$default(modifierM235backgroundbw27NRU, enabled, null, null, (Function0) value$iv, 6, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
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
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 397012905, "C800@30304L234,807@30551L28,808@30592L319:InfoCardEditor.kt#xib241");
                ImageVector imageVectorKindIcon = kindIcon(kind);
                if (selected) {
                    jM7123getInk0d7_KjU = Ledger.INSTANCE.m7099getAccent0d7_KjU();
                } else {
                    jM7123getInk0d7_KjU = Ledger.INSTANCE.m7123getInk0d7_KjU();
                }
                IconKt.m1830Iconww6aTOc(imageVectorKindIcon, (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), jM7123getInk0d7_KjU, $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(6)), $composer2, 6);
                String strKindLabel = kindLabel(kind);
                if (selected) {
                    jM7123getInk0d7_KjU2 = Ledger.INSTANCE.m7099getAccent0d7_KjU();
                } else {
                    jM7123getInk0d7_KjU2 = Ledger.INSTANCE.m7123getInk0d7_KjU();
                }
                long sp = TextUnitKt.getSp(13.5d);
                if (selected) {
                    normal = FontWeight.INSTANCE.getBold();
                } else {
                    normal = FontWeight.INSTANCE.getNormal();
                }
                TextKt.m2373Text4IGK_g(strKindLabel, (Modifier) null, jM7123getInk0d7_KjU2, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-456947307);
                ComposerKt.sourceInformation($composer2, "820@30958L499");
                if (selected) {
                    Modifier modifier$iv3 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(OffsetKt.m641offsetVpY3zN4($this$KindChip_u24lambda_u24114.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6299constructorimpl(3), Dp.m6299constructorimpl(-3)), Dp.m6299constructorimpl(17)), Ledger.INSTANCE.m7099getAccent0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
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
                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 397929854, "C827@31241L202:InfoCardEditor.kt#xib241");
                    IconKt.m1830Iconww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11)), Color.INSTANCE.m3877getWhite0d7_KjU(), $composer2, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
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
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i10 = ((0 >> 6) & 112) | 6;
            $this$KindChip_u24lambda_u24114 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1281536141, "C796@30150L13,788@29815L1106:InfoCardEditor.kt#xib241");
            Modifier modifierM712height3ABfNKs2 = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(46));
            if (selected) {
                long jM7099getAccent0d7_KjU2 = Ledger.INSTANCE.m7099getAccent0d7_KjU();
                jM7100getAreaSurface0d7_KjU = Color.m3838copywmQWz5c(jM7099getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM7099getAccent0d7_KjU2) : 0.13f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM7099getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM7099getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM7099getAccent0d7_KjU2) : 0.0f);
            } else {
                jM7100getAreaSurface0d7_KjU = Ledger.INSTANCE.m7100getAreaSurface0d7_KjU();
            }
            Modifier modifierM235backgroundbw27NRU2 = BackgroundKt.m235backgroundbw27NRU(modifierM712height3ABfNKs2, jM7100getAreaSurface0d7_KjU, RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(12)));
            $composer2.startReplaceGroup(-456972791);
            ComposerKt.sourceInformation($composer2, "CC(remember):InfoCardEditor.kt#9igjgp");
            if ((57344 & $dirty2) == 16384) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv = z;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv) {
            }
            value$iv = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InfoCardEditorKt.KindChip$lambda$114$lambda$111$lambda$110(function0);
                }
            };
            $composer2.updateRememberedValue(value$iv);
            $composer2.endReplaceGroup();
            str2 = str;
            modifier3 = modifier4;
            Modifier modifier$iv4 = ClickableKt.m269clickableXHw0xAI$default(modifierM235backgroundbw27NRU2, enabled, null, null, (Function0) value$iv, 6, null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv4 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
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
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            int i12 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 397012905, "C800@30304L234,807@30551L28,808@30592L319:InfoCardEditor.kt#xib241");
            ImageVector imageVectorKindIcon2 = kindIcon(kind);
            if (selected) {
                jM7123getInk0d7_KjU = Ledger.INSTANCE.m7099getAccent0d7_KjU();
            } else {
                jM7123getInk0d7_KjU = Ledger.INSTANCE.m7123getInk0d7_KjU();
            }
            IconKt.m1830Iconww6aTOc(imageVectorKindIcon2, (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(18)), jM7123getInk0d7_KjU, $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(6)), $composer2, 6);
            String strKindLabel2 = kindLabel(kind);
            if (selected) {
                jM7123getInk0d7_KjU2 = Ledger.INSTANCE.m7099getAccent0d7_KjU();
            } else {
                jM7123getInk0d7_KjU2 = Ledger.INSTANCE.m7123getInk0d7_KjU();
            }
            long sp2 = TextUnitKt.getSp(13.5d);
            if (selected) {
                normal = FontWeight.INSTANCE.getBold();
            } else {
                normal = FontWeight.INSTANCE.getNormal();
            }
            TextKt.m2373Text4IGK_g(strKindLabel2, (Modifier) null, jM7123getInk0d7_KjU2, sp2, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-456947307);
            ComposerKt.sourceInformation($composer2, "820@30958L499");
            if (selected) {
                Modifier modifier$iv5 = BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(OffsetKt.m641offsetVpY3zN4($this$KindChip_u24lambda_u24114.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6299constructorimpl(3), Dp.m6299constructorimpl(-3)), Dp.m6299constructorimpl(17)), Ledger.INSTANCE.m7099getAccent0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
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
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 397929854, "C827@31241L202:InfoCardEditor.kt#xib241");
                IconKt.m1830Iconww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11)), Color.INSTANCE.m3877getWhite0d7_KjU(), $composer2, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.KindChip$lambda$115(kind, selected, enabled, modifier5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KindChip$lambda$114$lambda$111$lambda$110(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void WebSpecEditDialog(final InfoCardSpec spec, final Function1<? super InfoCardSpec, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-301711549);
        ComposerKt.sourceInformation($composer3, "C(WebSpecEditDialog)P(2,1)850@31902L37,851@31960L38,889@33262L421,904@33709L121,860@32239L997,852@32003L1872:InfoCardEditor.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(spec) ? 4 : 2;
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
                ComposerKt.traceEventStart(-301711549, $dirty2, -1, "com.qnaiv.folddesktop.WebSpecEditDialog (InfoCardEditor.kt:849)");
            }
            $composer3.startReplaceGroup(421886473);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(spec.getUrl(), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState urlText$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(421888330);
            ComposerKt.sourceInformation($composer3, "CC(remember):InfoCardEditor.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(spec.getName(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState nameText$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(2018238347, true, new C06371(function1, spec, urlText$delegate, nameText$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1583732749, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt.WebSpecEditDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C905@33723L97:InfoCardEditor.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1583732749, $changed2, -1, "com.qnaiv.folddesktop.WebSpecEditDialog.<anonymous> (InfoCardEditor.kt:905)");
                        }
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6761getLambda3$app_debug(), $composer4, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6762getLambda4$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1215509296, true, new AnonymousClass3(urlText$delegate, nameText$delegate), $composer3, 54), null, Ledger.INSTANCE.m7128getPaper0d7_KjU(), 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 6) & 14) | 1772592, 0, 16020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InfoCardEditorKt.WebSpecEditDialog$lambda$122(spec, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WebSpecEditDialog$lambda$117(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSpecEditDialog$lambda$118(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WebSpecEditDialog$lambda$120(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSpecEditDialog$lambda$121(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: InfoCardEditor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $nameText$delegate;
        final /* synthetic */ MutableState<String> $urlText$delegate;

        AnonymousClass3(MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$urlText$delegate = mutableState;
            this.$nameText$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C861@32253L973:InfoCardEditor.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1215509296, $changed, -1, "com.qnaiv.folddesktop.WebSpecEditDialog.<anonymous> (InfoCardEditor.kt:861)");
                }
                final MutableState<String> mutableState = this.$urlText$delegate;
                final MutableState<String> mutableState2 = this.$nameText$delegate;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1036305147, "C864@32370L16,862@32278L266,870@32603L87,869@32561L318,881@32989L17,879@32896L316:InfoCardEditor.kt#xib241");
                String strWebSpecEditDialog$lambda$117 = InfoCardEditorKt.WebSpecEditDialog$lambda$117(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1973093874);
                ComposerKt.sourceInformation($composer, "CC(remember):InfoCardEditor.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InfoCardEditorKt.AnonymousClass3.invoke$lambda$6$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strWebSpecEditDialog$lambda$117, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$InfoCardEditorKt.INSTANCE.m6763getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                $composer.startReplaceGroup(1973101401);
                ComposerKt.sourceInformation($composer, "CC(remember):InfoCardEditor.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.AnonymousClass3.invoke$lambda$6$lambda$3$lambda$2(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6764getLambda6$app_debug(), $composer, 805306374, 510);
                String strWebSpecEditDialog$lambda$120 = InfoCardEditorKt.WebSpecEditDialog$lambda$120(mutableState2);
                Modifier modifierM685paddingqDBjuR0$default = PaddingKt.m685paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6299constructorimpl(8), 0.0f, 0.0f, 13, null);
                $composer.startReplaceGroup(1973113683);
                ComposerKt.sourceInformation($composer, "CC(remember):InfoCardEditor.kt#9igjgp");
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function1() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InfoCardEditorKt.AnonymousClass3.invoke$lambda$6$lambda$5$lambda$4(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strWebSpecEditDialog$lambda$120, (Function1<? super String, Unit>) value$iv3, modifierM685paddingqDBjuR0$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$InfoCardEditorKt.INSTANCE.m6765getLambda7$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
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
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $urlText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InfoCardEditorKt.WebSpecEditDialog$lambda$118($urlText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $urlText$delegate) {
            InfoCardEditorKt.WebSpecEditDialog$lambda$118($urlText$delegate, InfoCardStore.DEFAULT_WEB_URL);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $nameText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InfoCardEditorKt.WebSpecEditDialog$lambda$121($nameText$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InfoCardEditor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C06371 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $nameText$delegate;
        final /* synthetic */ Function1<InfoCardSpec, Unit> $onSave;
        final /* synthetic */ InfoCardSpec $spec;
        final /* synthetic */ MutableState<String> $urlText$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C06371(Function1<? super InfoCardSpec, Unit> function1, InfoCardSpec infoCardSpec, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$onSave = function1;
            this.$spec = infoCardSpec;
            this.$urlText$delegate = mutableState;
            this.$nameText$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C892@33362L231,890@33276L397:InfoCardEditor.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2018238347, $changed, -1, "com.qnaiv.folddesktop.WebSpecEditDialog.<anonymous> (InfoCardEditor.kt:890)");
                }
                boolean z = !StringsKt.isBlank(InfoCardEditorKt.WebSpecEditDialog$lambda$117(this.$urlText$delegate));
                $composer.startReplaceGroup(-908894902);
                ComposerKt.sourceInformation($composer, "CC(remember):InfoCardEditor.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onSave) | $composer.changed(this.$spec);
                final Function1<InfoCardSpec, Unit> function1 = this.$onSave;
                final InfoCardSpec infoCardSpec = this.$spec;
                final MutableState<String> mutableState = this.$urlText$delegate;
                final MutableState<String> mutableState2 = this.$nameText$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.InfoCardEditorKt$WebSpecEditDialog$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InfoCardEditorKt.C06371.invoke$lambda$1$lambda$0(function1, infoCardSpec, mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, z, null, null, null, null, null, null, ComposableSingletons$InfoCardEditorKt.INSTANCE.m6760getLambda2$app_debug(), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onSave, InfoCardSpec $spec, MutableState $urlText$delegate, MutableState $nameText$delegate) {
            $onSave.invoke(InfoCardSpec.copy$default($spec, null, StringsKt.trim((CharSequence) InfoCardEditorKt.WebSpecEditDialog$lambda$117($urlText$delegate)).toString(), StringsKt.trim((CharSequence) InfoCardEditorKt.WebSpecEditDialog$lambda$120($nameText$delegate)).toString(), false, false, 25, null));
            return Unit.INSTANCE;
        }
    }
}
