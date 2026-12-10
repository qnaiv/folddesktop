package com.qnaiv.folddesktop;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eJ\u0006\u0010\u0015\u001a\u00020\u000eJ\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u000eH\u0014J\b\u0010\u001d\u001a\u00020\u000eH\u0014J\b\u0010\u001e\u001a\u00020\u000eH\u0014J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0006\u0010!\u001a\u00020\u000eR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\n¨\u0006\""}, d2 = {"Lcom/qnaiv/folddesktop/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "<set-?>", "", "showSettings", "getShowSettings", "()Z", "setShowSettings", "(Z)V", "showSettings$delegate", "Landroidx/compose/runtime/MutableState;", "openSettings", "", "closeSettings", "showFocusSettings", "getShowFocusSettings", "setShowFocusSettings", "showFocusSettings$delegate", "openFocusSettings", "closeFocusSettings", "onNewIntent", "intent", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "onResume", "onWindowFocusChanged", "hasFocus", "hideStatusBar", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: showSettings$delegate, reason: from kotlin metadata */
    private final MutableState showSettings = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: showFocusSettings$delegate, reason: from kotlin metadata */
    private final MutableState showFocusSettings = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private final void setShowSettings(boolean z) {
        MutableState $this$setValue$iv = this.showSettings;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowSettings() {
        State $this$getValue$iv = this.showSettings;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void openSettings() {
        setShowSettings(true);
    }

    public final void closeSettings() {
        setShowSettings(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowFocusSettings(boolean z) {
        MutableState $this$setValue$iv = this.showFocusSettings;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowFocusSettings() {
        State $this$getValue$iv = this.showFocusSettings;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void openFocusSettings() {
        setShowFocusSettings(true);
    }

    public final void closeFocusSettings() {
        setShowFocusSettings(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("open_settings", false)) {
            setShowSettings(true);
        }
        if (intent.getBooleanExtra("open_focus_settings", false)) {
            setShowFocusSettings(true);
        }
        if (intent.getBooleanExtra("open_pomo", false)) {
            FocusNav.INSTANCE.openPomo(0);
        }
        String it = intent.getStringExtra("focus_block");
        if (it != null) {
            FocusNav.INSTANCE.setBlockKind(it);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String it;
        super.onCreate(savedInstanceState);
        ThemeKt.loadColorTheme(this);
        WidgetHostHolder.INSTANCE.init(this);
        hideStatusBar();
        OverlayDockService.INSTANCE.startIfEnabled(this);
        FocusGuardService.INSTANCE.sync(this);
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("open_settings", false)) {
            setShowSettings(true);
        }
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getBooleanExtra("open_focus_settings", false)) {
            setShowFocusSettings(true);
        }
        Intent intent3 = getIntent();
        if (intent3 != null && intent3.getBooleanExtra("open_pomo", false)) {
            FocusNav.INSTANCE.openPomo(0);
        }
        Intent intent4 = getIntent();
        if (intent4 != null && (it = intent4.getStringExtra("focus_block")) != null) {
            FocusNav.INSTANCE.setBlockKind(it);
        }
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1433900985, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.MainActivity.onCreate.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C435@17083L19,435@17104L5335,435@17055L5384:MainActivity.kt#xib241");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1433900985, $changed, -1, "com.qnaiv.folddesktop.MainActivity.onCreate.<anonymous> (MainActivity.kt:435)");
                    }
                    ColorScheme colorSchemeLedgerColorScheme = ThemeKt.ledgerColorScheme($composer, 0);
                    final MainActivity mainActivity = MainActivity.this;
                    MaterialThemeKt.MaterialTheme(colorSchemeLedgerColorScheme, null, null, ComposableLambdaKt.rememberComposableLambda(579390451, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.MainActivity.onCreate.2.1

                        /* JADX INFO: renamed from: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: MainActivity.kt */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        static final class C01261 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MainActivity this$0;

                            C01261(MainActivity mainActivity) {
                                this.this$0 = mainActivity;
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
                                Object value$iv4;
                                Object value$iv5;
                                Object value$iv6;
                                Object value$iv7;
                                ComposerKt.sourceInformation($composer, "C437@17203L5151,534@22375L32:MainActivity.kt#xib241");
                                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1909708430, $changed, -1, "com.qnaiv.folddesktop.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:437)");
                                    }
                                    Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    final MainActivity mainActivity = this.this$0;
                                    ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv = (6 << 3) & 112;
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
                                    ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    int i2 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer, 764740432, "C438@17257L31,446@17711L243,446@17668L286:MainActivity.kt#xib241");
                                    MainActivityKt.LauncherRoot(mainActivity, $composer, 0);
                                    $composer.startReplaceGroup(994497195);
                                    ComposerKt.sourceInformation($composer, "440@17361L33");
                                    if (mainActivity.getShowSettings()) {
                                        SettingsKt.SettingsScreen(mainActivity, $composer, 0);
                                    }
                                    $composer.endReplaceGroup();
                                    Boolean boolValueOf = Boolean.valueOf(FocusNav.INSTANCE.getSettingsRequested());
                                    $composer.startReplaceGroup(994510067);
                                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                    boolean invalid$iv = $composer.changed(mainActivity);
                                    MainActivity$onCreate$2$1$1$1$1$1 value$iv8 = $composer.rememberedValue();
                                    if (invalid$iv || value$iv8 == Composer.INSTANCE.getEmpty()) {
                                        value$iv8 = new MainActivity$onCreate$2$1$1$1$1$1(mainActivity, null);
                                        $composer.updateRememberedValue(value$iv8);
                                    }
                                    $composer.endReplaceGroup();
                                    EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv8, $composer, 0);
                                    $composer.startReplaceGroup(994519333);
                                    ComposerKt.sourceInformation($composer, "453@18052L834,453@18032L854");
                                    if (mainActivity.getShowFocusSettings()) {
                                        $composer.startReplaceGroup(994521570);
                                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                        boolean invalid$iv2 = $composer.changed(mainActivity);
                                        Object it$iv = $composer.rememberedValue();
                                        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                            value$iv7 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$2$lambda$1(mainActivity);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv7);
                                        } else {
                                            value$iv7 = it$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        FocusUiKt.FocusSettingsScreen((Function0) value$iv7, $composer, 0);
                                    }
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(994550215);
                                    ComposerKt.sourceInformation($composer, "471@19020L639");
                                    if (FocusNav.INSTANCE.getPomoOpen()) {
                                        $composer.startReplaceGroup(994552351);
                                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                        boolean invalid$iv3 = $composer.changed(mainActivity);
                                        Object it$iv2 = $composer.rememberedValue();
                                        if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            value$iv6 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$4$lambda$3(mainActivity);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv6);
                                        } else {
                                            value$iv6 = it$iv2;
                                        }
                                        Function0 onPomoClose = (Function0) value$iv6;
                                        $composer.endReplaceGroup();
                                        if (ThemeState.INSTANCE.getEink2()) {
                                            $composer.startReplaceGroup(767185122);
                                            ComposerKt.sourceInformation($composer, "488@19911L32");
                                            Eink2Kt.Eink2PomodoroScreen(onPomoClose, $composer, 0);
                                            $composer.endReplaceGroup();
                                        } else {
                                            $composer.startReplaceGroup(767286151);
                                            ComposerKt.sourceInformation($composer, "490@20013L27");
                                            FocusUiKt.PomodoroScreen(onPomoClose, $composer, 0);
                                            $composer.endReplaceGroup();
                                        }
                                    }
                                    $composer.endReplaceGroup();
                                    String kind = FocusNav.INSTANCE.getBlockKind();
                                    if (!Intrinsics.areEqual(kind, "night")) {
                                        $composer.startReplaceGroup(994595949);
                                        ComposerKt.sourceInformation($composer, "");
                                        if (kind != null && StringsKt.startsWith$default(kind, "habit:", false, 2, (Object) null)) {
                                            $composer.startReplaceGroup(994599134);
                                            ComposerKt.sourceInformation($composer, "502@20626L29,500@20497L158");
                                            String strRemovePrefix = StringsKt.removePrefix(kind, (CharSequence) "habit:");
                                            $composer.startReplaceGroup(994603133);
                                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                            Object it$iv3 = $composer.rememberedValue();
                                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                value$iv4 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$8$lambda$7();
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv4);
                                            } else {
                                                value$iv4 = it$iv3;
                                            }
                                            $composer.endReplaceGroup();
                                            FocusUiKt.HabitGateScreen(strRemovePrefix, (Function0) value$iv4, $composer, 48);
                                            $composer.endReplaceGroup();
                                        } else if (kind != null && StringsKt.startsWith$default(kind, "breath:", false, 2, (Object) null)) {
                                            $composer.startReplaceGroup(994609020);
                                            ComposerKt.sourceInformation($composer, "507@20933L29,505@20806L156");
                                            String strRemovePrefix2 = StringsKt.removePrefix(kind, (CharSequence) "breath:");
                                            $composer.startReplaceGroup(994612957);
                                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                            Object it$iv4 = $composer.rememberedValue();
                                            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                                value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$10$lambda$9();
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv3);
                                            } else {
                                                value$iv3 = it$iv4;
                                            }
                                            $composer.endReplaceGroup();
                                            FocusUiKt.BreathScreen(strRemovePrefix2, (Function0) value$iv3, $composer, 48);
                                            $composer.endReplaceGroup();
                                        } else if (kind != null && StringsKt.startsWith$default(kind, "limit:", false, 2, (Object) null)) {
                                            $composer.startReplaceGroup(994618815);
                                            ComposerKt.sourceInformation($composer, "512@21242L29,510@21112L159");
                                            String strRemovePrefix3 = StringsKt.removePrefix(kind, (CharSequence) "limit:");
                                            $composer.startReplaceGroup(994622845);
                                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                            Object it$iv5 = $composer.rememberedValue();
                                            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$12$lambda$11();
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv2);
                                            } else {
                                                value$iv2 = it$iv5;
                                            }
                                            $composer.endReplaceGroup();
                                            FocusUiKt.FocusLimitScreen(strRemovePrefix3, (Function0) value$iv2, $composer, 48);
                                            $composer.endReplaceGroup();
                                        } else if (kind != null && StringsKt.startsWith$default(kind, "catlimit:", false, 2, (Object) null)) {
                                            $composer.startReplaceGroup(768708586);
                                            ComposerKt.sourceInformation($composer, "528@22175L29,523@21884L320");
                                            String rest = StringsKt.removePrefix(kind, (CharSequence) "catlimit:");
                                            Integer cat = StringsKt.toIntOrNull(StringsKt.substringBefore$default(rest, ':', (String) null, 2, (Object) null));
                                            if (cat != null) {
                                                int iIntValue = cat.intValue();
                                                String strSubstringAfter = StringsKt.substringAfter(rest, ':', "");
                                                $composer.startReplaceGroup(994652701);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                                Object it$iv6 = $composer.rememberedValue();
                                                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda6
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$14$lambda$13();
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                } else {
                                                    value$iv = it$iv6;
                                                }
                                                $composer.endReplaceGroup();
                                                FocusUiKt.FocusCatLimitScreen(iIntValue, strSubstringAfter, (Function0) value$iv, $composer, 384);
                                            }
                                            $composer.endReplaceGroup();
                                        } else {
                                            $composer.startReplaceGroup(769591714);
                                            $composer.endReplaceGroup();
                                        }
                                        $composer.endReplaceGroup();
                                    } else {
                                        $composer.startReplaceGroup(994589545);
                                        ComposerKt.sourceInformation($composer, "494@20216L88,494@20199L105");
                                        $composer.startReplaceGroup(994590072);
                                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                                        boolean invalid$iv4 = $composer.changed(mainActivity);
                                        Object it$iv7 = $composer.rememberedValue();
                                        if (invalid$iv4 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                            value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.MainActivity$onCreate$2$1$1$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return MainActivity.AnonymousClass2.AnonymousClass1.C01261.invoke$lambda$15$lambda$6$lambda$5(mainActivity);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv5);
                                        } else {
                                            value$iv5 = it$iv7;
                                        }
                                        $composer.endReplaceGroup();
                                        FocusUiKt.FocusBlockScreen((Function0) value$iv5, $composer, 0);
                                        $composer.endReplaceGroup();
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    UpdaterKt.UpdateDialogs(this.this$0, $composer, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$2$lambda$1(MainActivity this$0) {
                                this$0.setShowFocusSettings(false);
                                if (FocusNav.INSTANCE.getSettingsFromBlock()) {
                                    FocusNav.INSTANCE.setSettingsFromBlock(false);
                                    if (FocusStore.INSTANCE.nightActive(this$0, System.currentTimeMillis())) {
                                        FocusNav.INSTANCE.setBlockKind("night");
                                    }
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$4$lambda$3(MainActivity this$0) {
                                FocusNav.INSTANCE.setPomoOpen(false);
                                if (FocusNav.INSTANCE.getPomoFromBlock()) {
                                    FocusNav.INSTANCE.setPomoFromBlock(false);
                                    if (FocusStore.INSTANCE.nightActive(this$0, System.currentTimeMillis())) {
                                        FocusNav.INSTANCE.setBlockKind("night");
                                    }
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$6$lambda$5(MainActivity this$0) {
                                this$0.setShowFocusSettings(true);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$8$lambda$7() {
                                FocusNav.INSTANCE.setBlockKind(null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$10$lambda$9() {
                                FocusNav.INSTANCE.setBlockKind(null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$12$lambda$11() {
                                FocusNav.INSTANCE.setBlockKind(null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$14$lambda$13() {
                                FocusNav.INSTANCE.setBlockKind(null);
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C436@17181L5244,436@17122L5303:MainActivity.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(579390451, $changed2, -1, "com.qnaiv.folddesktop.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:436)");
                                }
                                SurfaceKt.m2223SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, Color.INSTANCE.m3875getTransparent0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1909708430, true, new C01261(mainActivity), $composer2, 54), $composer2, 12583302, 122);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 1, null);
        Updater.INSTANCE.maybeCheck(this);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        WidgetHostHolder.INSTANCE.start();
    }

    @Override // android.app.Activity
    protected void onStop() {
        WidgetHostHolder.INSTANCE.stop();
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            SyncManager.INSTANCE.onHomeShown(this);
        } catch (Throwable th) {
        }
        try {
            if (!LocationLog.INSTANCE.hasPermission(this)) {
                Prefs p = new Prefs(this);
                if (!p.getBool("locAsked", false)) {
                    p.putBool("locAsked", true);
                    requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, 1201);
                }
            }
            if (LocationLog.INSTANCE.hasPermission(this) && !LocationLog.INSTANCE.hasBackgroundPermission(this)) {
                Prefs p2 = new Prefs(this);
                if (!p2.getBool("locBgAsked", false)) {
                    p2.putBool("locBgAsked", true);
                    requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 1202);
                }
            }
            WindowState.INSTANCE.refresh(this);
            LocationLog.INSTANCE.maybeSample(this);
            MediaPlayLog.INSTANCE.sample(this);
            LocationLog.ensureAlarmScheduled$default(LocationLog.INSTANCE, this, false, 2, null);
            LocationLog.INSTANCE.relabelOnce(this);
            FocusGuardService.INSTANCE.sync(this);
            FocusStore.INSTANCE.settlePomodoro(this);
            if (FocusStore.INSTANCE.nightActive(this, System.currentTimeMillis())) {
                FocusNav.INSTANCE.setBlockKind("night");
            } else if (Intrinsics.areEqual(FocusNav.INSTANCE.getBlockKind(), "night")) {
                FocusNav.INSTANCE.setBlockKind(null);
            }
        } catch (Throwable th2) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideStatusBar();
        }
    }

    public final void hideStatusBar() {
        try {
            boolean z = true;
            WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
            getWindow().setStatusBarColor((int) new Prefs(this).getLong("paper_argb", 4294703862L));
            getWindow().setNavigationBarColor(0);
            getWindow().setBackgroundDrawable(new ColorDrawable((int) new Prefs(this).getLong("paper_argb", 4294703862L)));
            WindowInsetsControllerCompat c = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
            c.show(WindowInsetsCompat.Type.statusBars());
            if (ThemeKt.m7469colorIsDark8_81llA(ColorKt.Color((int) new Prefs(this).getLong("paper_argb", 4294703862L)))) {
                z = false;
            }
            c.setAppearanceLightStatusBars(z);
        } catch (Throwable th) {
        }
    }
}
