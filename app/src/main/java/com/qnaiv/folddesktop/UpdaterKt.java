package com.qnaiv.folddesktop;

import androidx.activity.ComponentActivity;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"UpdateDialogs", "", "activity", "Landroidx/activity/ComponentActivity;", "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/Composer;I)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UpdaterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDialogs$lambda$4(ComponentActivity componentActivity, int i, Composer composer, int i2) {
        UpdateDialogs(componentActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UpdateDialogs(final ComponentActivity activity, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3;
        Object value$iv;
        Object value$iv2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Composer $composer4 = $composer.startRestartGroup(1301652102);
        ComposerKt.sourceInformation($composer4, "C(UpdateDialogs)222@8295L2,221@8251L797:Updater.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(activity) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer4.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1301652102, $dirty2, -1, "com.qnaiv.folddesktop.UpdateDialogs (Updater.kt:201)");
            }
            final Updater.Info info = Updater.INSTANCE.getAvailable();
            $composer4.startReplaceGroup(1460119997);
            ComposerKt.sourceInformation($composer4, "205@7707L28,208@7887L144,207@7801L56,204@7663L542");
            if (info == null || Updater.INSTANCE.getDownloading()) {
                $composer2 = $composer4;
            } else {
                $composer4.startReplaceGroup(1460122497);
                ComposerKt.sourceInformation($composer4, "CC(remember):Updater.kt#9igjgp");
                Object it$iv = $composer4.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.UpdaterKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdaterKt.UpdateDialogs$lambda$1$lambda$0();
                        }
                    };
                    $composer4.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv;
                }
                $composer4.endReplaceGroup();
                $composer2 = $composer4;
                AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv2, ComposableLambdaKt.rememberComposableLambda(133028947, true, new AnonymousClass2(activity), $composer4, 54), null, ComposableSingletons$UpdaterKt.INSTANCE.m6866getLambda3$app_debug(), null, ComposableSingletons$UpdaterKt.INSTANCE.m6867getLambda4$app_debug(), ComposableLambdaKt.rememberComposableLambda(309588888, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.UpdaterKt.UpdateDialogs.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer5, int $changed2) {
                        ComposerKt.sourceInformation($composer5, "C207@7803L52:Updater.kt#xib241");
                        if (($changed2 & 3) == 2 && $composer5.getSkipping()) {
                            $composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(309588888, $changed2, -1, "com.qnaiv.folddesktop.UpdateDialogs.<anonymous> (Updater.kt:207)");
                        }
                        TextKt.m2373Text4IGK_g("FoldDesktop " + info.getVersionName() + " をインストールできます。", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer4, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            $composer2.endReplaceGroup();
            if (!Updater.INSTANCE.getDownloading()) {
                $composer3 = $composer2;
            } else {
                Composer $composer5 = $composer2;
                $composer5.startReplaceGroup(1460141287);
                ComposerKt.sourceInformation($composer5, "CC(remember):Updater.kt#9igjgp");
                Object it$iv2 = $composer5.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.UpdaterKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer5.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                }
                $composer5.endReplaceGroup();
                $composer3 = $composer5;
                AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv, ComposableSingletons$UpdaterKt.INSTANCE.m6868getLambda5$app_debug(), null, null, null, ComposableSingletons$UpdaterKt.INSTANCE.m6869getLambda6$app_debug(), ComposableSingletons$UpdaterKt.INSTANCE.m6870getLambda7$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1769526, 0, 16284);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.UpdaterKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdaterKt.UpdateDialogs$lambda$4(activity, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDialogs$lambda$1$lambda$0() {
        Updater.INSTANCE.setAvailable(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.UpdaterKt$UpdateDialogs$2, reason: invalid class name */
    /* JADX INFO: compiled from: Updater.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ComponentActivity $activity;

        AnonymousClass2(ComponentActivity componentActivity) {
            this.$activity = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ComponentActivity $activity) {
            Updater.INSTANCE.startDownload($activity);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C209@7926L35,209@7905L112:Updater.kt#xib241");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(133028947, $changed, -1, "com.qnaiv.folddesktop.UpdateDialogs.<anonymous> (Updater.kt:209)");
            }
            $composer.startReplaceGroup(-820498073);
            ComposerKt.sourceInformation($composer, "CC(remember):Updater.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$activity);
            final ComponentActivity componentActivity = this.$activity;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.UpdaterKt$UpdateDialogs$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdaterKt.AnonymousClass2.invoke$lambda$1$lambda$0(componentActivity);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$UpdaterKt.INSTANCE.m6864getLambda1$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
