package com.qnaiv.folddesktop;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: OverlayService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r*\u0001/\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001IB\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u00101\u001a\u000202H\u0002J\u0014\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00107\u001a\u000202H\u0016J\b\u00108\u001a\u000202H\u0002J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0<H\u0002J\b\u0010>\u001a\u00020=H\u0002J\b\u0010?\u001a\u00020=H\u0002J\b\u0010@\u001a\u000202H\u0002J\b\u0010A\u001a\u000202H\u0002J\u0010\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020=H\u0002J\b\u0010D\u001a\u000202H\u0016J\b\u0010E\u001a\u000202H\u0002J\b\u0010F\u001a\u00020\u001bH\u0002J\b\u0010G\u001a\u000202H\u0002J\b\u0010H\u001a\u000202H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010*\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/qnaiv/folddesktop/OverlayDockService;", "Landroid/app/Service;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/savedstate/SavedStateRegistryOwner;", "<init>", "()V", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "savedStateController", "Landroidx/savedstate/SavedStateRegistryController;", "store", "Landroidx/lifecycle/ViewModelStore;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "viewModelStore", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "savedStateRegistry", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "wm", "Landroid/view/WindowManager;", "dockView", "Landroidx/compose/ui/platform/ComposeView;", "drawerView", "triggerView", "triggerRightView", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "<set-?>", "", "dockExpanded", "getDockExpanded", "()Z", "setDockExpanded", "(Z)V", "dockExpanded$delegate", "Landroidx/compose/runtime/MutableState;", "lastDrawerOpen", "lastExpanded", "handler", "Landroid/os/Handler;", "poll", "com/qnaiv/folddesktop/OverlayDockService$poll$1", "Lcom/qnaiv/folddesktop/OverlayDockService$poll$1;", "updateDrawerFlags", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "applyDockVisibility", "lastTriggerSize", "", "triggerSizeDp", "Lkotlin/Pair;", "", "triggerWidthPx", "triggerHeightPx", "applyTriggerSize", "addTriggerWindow", "createTriggerWindow", "horizontal", "onDestroy", "startForegroundWithNotification", "newComposeView", "addDockWindow", "addDrawerWindow", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverlayDockService extends Service implements LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner {
    private ComposeView dockView;
    private ComposeView drawerView;
    private boolean lastDrawerOpen;
    private boolean lastExpanded;
    private ComposeView triggerRightView;
    private ComposeView triggerView;
    private WindowManager wm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    private final SavedStateRegistryController savedStateController = SavedStateRegistryController.INSTANCE.create(this);
    private final ViewModelStore store = new ViewModelStore();
    private final CoroutineScope serviceScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: dockExpanded$delegate, reason: from kotlin metadata */
    private final MutableState dockExpanded = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final OverlayDockService$poll$1 poll = new Runnable() { // from class: com.qnaiv.folddesktop.OverlayDockService$poll$1
        @Override // java.lang.Runnable
        public void run() {
            WindowState.INSTANCE.refresh(this.this$0);
            MediaPlayLog.INSTANCE.sample(this.this$0);
            String string = new Prefs(this.this$0).getString("trigger_size", "standard");
            String ts = string != null ? string : "standard";
            if (!Intrinsics.areEqual(ts, this.this$0.lastTriggerSize)) {
                this.this$0.lastTriggerSize = ts;
                this.this$0.applyTriggerSize();
            }
            DisplayMetrics dm = this.this$0.getResources().getDisplayMetrics();
            this.this$0.setDockExpanded(((float) dm.widthPixels) / dm.density >= 800.0f);
            if (this.this$0.getDockExpanded() != this.this$0.lastExpanded) {
                this.this$0.lastExpanded = this.this$0.getDockExpanded();
                this.this$0.applyDockVisibility();
            }
            this.this$0.updateDrawerFlags();
            this.this$0.applyDockVisibility();
            this.this$0.handler.postDelayed(this, 1200L);
        }
    };
    private String lastTriggerSize = "standard";

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
    public ViewModelStore getStore() {
        return this.store;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateController.getSavedStateRegistry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getDockExpanded() {
        State $this$getValue$iv = this.dockExpanded;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDockExpanded(boolean z) {
        MutableState $this$setValue$iv = this.dockExpanded;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDrawerFlags() {
        boolean drawerOpen = OverlayBus.INSTANCE.getDrawerRequested();
        if (drawerOpen == this.lastDrawerOpen) {
            return;
        }
        this.lastDrawerOpen = drawerOpen;
        ComposeView v = this.drawerView;
        if (v != null) {
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams p = (WindowManager.LayoutParams) layoutParams;
            p.flags = drawerOpen ? 0 : 24;
            try {
                WindowManager windowManager = this.wm;
                if (windowManager != null) {
                    windowManager.updateViewLayout(v, p);
                }
            } catch (Throwable th) {
            }
            if (drawerOpen) {
                v.requestFocus();
            }
        }
    }

    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/qnaiv/folddesktop/OverlayDockService$Companion;", "", "<init>", "()V", "start", "", "context", "Landroid/content/Context;", "stop", "startIfEnabled", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ContextCompat.startForegroundService(context, new Intent(context, (Class<?>) OverlayDockService.class));
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.stopService(new Intent(context, (Class<?>) OverlayDockService.class));
        }

        public final void startIfEnabled(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (new Prefs(context).getBool("overlayDock", false) && Settings.canDrawOverlays(context)) {
                start(context);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.savedStateController.performRestore(null);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        ThemeKt.loadColorTheme(this);
        IconStyle.INSTANCE.load(this);
        startForegroundWithNotification();
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new C06521(null), 3, null);
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.wm = (WindowManager) systemService;
        addDockWindow();
        addDrawerWindow();
        addTriggerWindow();
        this.handler.post(this.poll);
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new C06532(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AnonymousClass5(null), 3, null);
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.OverlayDockService$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.qnaiv.folddesktop.OverlayDockService$onCreate$1", f = "OverlayService.kt", i = {}, l = {ComposerKt.compositionLocalMapKey}, m = "invokeSuspend", n = {}, s = {})
    static final class C06521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C06521(Continuation<? super C06521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06521 c06521 = OverlayDockService.this.new C06521(continuation);
            c06521.L$0 = obj;
            return c06521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        OverlayDockService overlayDockService = OverlayDockService.this;
                        Result.Companion companion = Result.INSTANCE;
                        this.label = 1;
                        Object objLoadApps = MainActivityKt.loadApps(overlayDockService, this);
                        if (objLoadApps == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objLoadApps;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = (List) $result;
                    Result.m7495constructorimpl($result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m7495constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.OverlayDockService$onCreate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.qnaiv.folddesktop.OverlayDockService$onCreate$2", f = "OverlayService.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class C06532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06532(Continuation<? super C06532> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverlayDockService.this.new C06532(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06532) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.qnaiv.folddesktop.OverlayDockService$onCreate$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(OverlayDockService.C06532.invokeSuspend$lambda$0());
                        }
                    });
                    final OverlayDockService overlayDockService = OverlayDockService.this;
                    this.label = 1;
                    if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.qnaiv.folddesktop.OverlayDockService.onCreate.2.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(boolean it, Continuation<? super Unit> continuation) {
                            overlayDockService.updateDrawerFlags();
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0() {
            return OverlayBus.INSTANCE.getDrawerRequested();
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.OverlayDockService$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.qnaiv.folddesktop.OverlayDockService$onCreate$3", f = "OverlayService.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverlayDockService.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.qnaiv.folddesktop.OverlayDockService$onCreate$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(OverlayDockService.AnonymousClass3.invokeSuspend$lambda$0());
                        }
                    });
                    final OverlayDockService overlayDockService = OverlayDockService.this;
                    this.label = 1;
                    if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.qnaiv.folddesktop.OverlayDockService.onCreate.3.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(boolean it, Continuation<? super Unit> continuation) {
                            overlayDockService.applyDockVisibility();
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0() {
            return OverlayBus.INSTANCE.getTopMaximized();
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.OverlayDockService$onCreate$4, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.qnaiv.folddesktop.OverlayDockService$onCreate$4", f = "OverlayService.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverlayDockService.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.qnaiv.folddesktop.OverlayDockService$onCreate$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(OverlayDockService.AnonymousClass4.invokeSuspend$lambda$0());
                        }
                    });
                    final OverlayDockService overlayDockService = OverlayDockService.this;
                    this.label = 1;
                    if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.qnaiv.folddesktop.OverlayDockService.onCreate.4.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(boolean it, Continuation<? super Unit> continuation) {
                            overlayDockService.applyDockVisibility();
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0() {
            return OverlayBus.INSTANCE.getManualSummon();
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.OverlayDockService$onCreate$5, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.qnaiv.folddesktop.OverlayDockService$onCreate$5", f = "OverlayService.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverlayDockService.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.qnaiv.folddesktop.OverlayDockService$onCreate$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(OverlayDockService.AnonymousClass5.invokeSuspend$lambda$0());
                        }
                    });
                    final OverlayDockService overlayDockService = OverlayDockService.this;
                    this.label = 1;
                    if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.qnaiv.folddesktop.OverlayDockService.onCreate.5.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(boolean it, Continuation<? super Unit> continuation) {
                            if (it) {
                                OverlayBus.INSTANCE.setManualSummon(false);
                            }
                            overlayDockService.applyDockVisibility();
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0() {
            return OverlayBus.INSTANCE.getDrawerRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    public final void applyDockVisibility() {
        boolean z;
        boolean manualSummon;
        OverlayDockService overlayDockService = this;
        Prefs prefs = new Prefs(overlayDockService);
        String str = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
        String string = prefs.getString("dock_mode", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        if (string != null) {
            str = string;
        }
        String mode = str;
        String fgPkg = WindowState.INSTANCE.getForegroundPkg();
        int i = 0;
        boolean foldedOtherApp = (getDockExpanded() || fgPkg == null || Intrinsics.areEqual(fgPkg, getPackageName()) || Intrinsics.areEqual(fgPkg, "com.android.systemui")) ? false : true;
        if (OverlayBus.INSTANCE.getDrawerRequested()) {
            z = false;
        } else {
            if (Intrinsics.areEqual(mode, "always")) {
                manualSummon = true;
            } else if (Intrinsics.areEqual(mode, "summon")) {
                manualSummon = OverlayBus.INSTANCE.getManualSummon();
            } else {
                manualSummon = OverlayBus.INSTANCE.getManualSummon() || !(OverlayBus.INSTANCE.getTopMaximized() || foldedOtherApp);
            }
            if (manualSummon) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean showBar = z;
        ComposeView v = overlayDockService.dockView;
        if (v != null) {
            v.setVisibility(showBar ? 0 : 4);
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams p = (WindowManager.LayoutParams) layoutParams;
            p.flags = (showBar ? 0 : 16) | 262408;
            try {
                WindowManager windowManager = overlayDockService.wm;
                if (windowManager != null) {
                    windowManager.updateViewLayout(v, p);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        boolean showTrigger = (showBar || OverlayBus.INSTANCE.getDrawerRequested()) ? false : true;
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new ComposeView[]{overlayDockService.triggerView, overlayDockService.triggerRightView});
        for (Object element$iv : $this$forEach$iv) {
            ComposeView tv = (ComposeView) element$iv;
            if (tv != null) {
                tv.setVisibility(showTrigger ? i : 4);
                ViewGroup.LayoutParams layoutParams2 = tv.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams p2 = (WindowManager.LayoutParams) layoutParams2;
                p2.flags = (showTrigger ? 0 : 16) | 264;
                try {
                    WindowManager windowManager2 = overlayDockService.wm;
                    if (windowManager2 != null) {
                        windowManager2.updateViewLayout(tv, p2);
                    }
                } catch (Throwable th2) {
                }
            }
            i = 0;
            overlayDockService = this;
        }
    }

    private final Pair<Integer, Integer> triggerSizeDp() {
        String string = new Prefs(this).getString("trigger_size", "standard");
        if (Intrinsics.areEqual(string, "large")) {
            return TuplesKt.to(Integer.valueOf(ComposerKt.invocationKey), 40);
        }
        return Intrinsics.areEqual(string, "xlarge") ? TuplesKt.to(260, 56) : TuplesKt.to(150, 28);
    }

    private final int triggerWidthPx() {
        float density = getResources().getDisplayMetrics().density;
        int want = MathKt.roundToInt(triggerSizeDp().getFirst().floatValue() * density);
        int cap = (getResources().getDisplayMetrics().widthPixels / 2) - MathKt.roundToInt(8 * density);
        return RangesKt.coerceAtLeast(Math.min(want, cap), 48);
    }

    private final int triggerHeightPx() {
        return MathKt.roundToInt(triggerSizeDp().getSecond().floatValue() * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyTriggerSize() {
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new ComposeView[]{this.triggerView, this.triggerRightView});
        for (Object element$iv : $this$forEach$iv) {
            ComposeView v = (ComposeView) element$iv;
            if (v != null) {
                ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams p = (WindowManager.LayoutParams) layoutParams;
                p.width = triggerWidthPx();
                p.height = triggerHeightPx();
                try {
                    WindowManager windowManager = this.wm;
                    if (windowManager != null) {
                        windowManager.updateViewLayout(v, p);
                    }
                } catch (Throwable th) {
                }
            }
        }
    }

    private final void addTriggerWindow() {
        String string = new Prefs(this).getString("trigger_size", "standard");
        this.lastTriggerSize = string != null ? string : "standard";
        this.triggerView = createTriggerWindow(GravityCompat.START);
        this.triggerRightView = createTriggerWindow(GravityCompat.END);
    }

    private final ComposeView createTriggerWindow(int horizontal) {
        ComposeView view = newComposeView();
        view.setContent(ComposableSingletons$OverlayServiceKt.INSTANCE.m6824getLambda2$app_debug());
        int heightPx = triggerHeightPx();
        int widthPx = triggerWidthPx();
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(widthPx, heightPx, 2038, 280, -3);
        params.gravity = horizontal | 80;
        if (Build.VERSION.SDK_INT >= 30) {
            params.setFitInsetsTypes(0);
        }
        try {
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.addView(view, params);
            }
        } catch (Throwable th) {
        }
        return view;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.handler.removeCallbacks(this.poll);
        CoroutineScopeKt.cancel$default(this.serviceScope, null, 1, null);
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new ComposeView[]{this.dockView, this.drawerView, this.triggerView, this.triggerRightView});
        for (Object element$iv : $this$forEach$iv) {
            ComposeView v = (ComposeView) element$iv;
            if (v != null) {
                try {
                    WindowManager windowManager = this.wm;
                    if (windowManager != null) {
                        windowManager.removeView(v);
                    }
                } catch (Throwable th) {
                }
            }
        }
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    private final void startForegroundWithNotification() {
        NotificationManager nm = (NotificationManager) getSystemService(NotificationManager.class);
        if (nm != null) {
            nm.createNotificationChannel(new NotificationChannel("dock", "Dock", 1));
        }
        Notification notif = new NotificationCompat.Builder(this, "dock").setContentTitle("Fold Desktop").setContentText("ドックを最前面に表示中").setSmallIcon(android.R.drawable.ic_dialog_info).setPriority(-2).build();
        Intrinsics.checkNotNullExpressionValue(notif, "build(...)");
        startForeground(PointerIconCompat.TYPE_CONTEXT_MENU, notif);
    }

    private final ComposeView newComposeView() {
        ComposeView v = new ComposeView(this, null, 0, 6, null);
        ViewTreeLifecycleOwner.set(v, this);
        ViewTreeViewModelStoreOwner.set(v, this);
        ViewTreeSavedStateRegistryOwner.set(v, this);
        return v;
    }

    private final void addDockWindow() {
        ComposeView view = newComposeView();
        view.setContent(ComposableLambdaKt.composableLambdaInstance(-150931560, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.OverlayDockService.addDockWindow.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C404@17461L19,404@17482L42,404@17433L91:OverlayService.kt#xib241");
                if (($changed & 3) == 2 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-150931560, $changed, -1, "com.qnaiv.folddesktop.OverlayDockService.addDockWindow.<anonymous> (OverlayService.kt:404)");
                }
                ColorScheme colorSchemeLedgerColorScheme = ThemeKt.ledgerColorScheme($composer, 0);
                final OverlayDockService overlayDockService = OverlayDockService.this;
                MaterialThemeKt.MaterialTheme(colorSchemeLedgerColorScheme, null, null, ComposableLambdaKt.rememberComposableLambda(1587894892, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.OverlayDockService.addDockWindow.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C404@17484L38:OverlayService.kt#xib241");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1587894892, $changed2, -1, "com.qnaiv.folddesktop.OverlayDockService.addDockWindow.<anonymous>.<anonymous> (OverlayService.kt:404)");
                        }
                        OverlayServiceKt.OverlayDockBar(!overlayDockService.getDockExpanded(), $composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.qnaiv.folddesktop.OverlayDockService$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return OverlayDockService.addDockWindow$lambda$6(view2, motionEvent);
            }
        });
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(-1, -2, 2038, 262408, -3);
        params.gravity = 81;
        if (Build.VERSION.SDK_INT >= 30) {
            params.setFitInsetsTypes(0);
        }
        try {
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.addView(view, params);
            }
        } catch (Throwable th) {
        }
        this.dockView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addDockWindow$lambda$6(View view, MotionEvent ev) {
        if (ev.getAction() == 4) {
            OverlayBus.INSTANCE.setDockMenuPkg(null);
            OverlayBus.INSTANCE.setManualSummon(false);
        }
        return false;
    }

    private final void addDrawerWindow() {
        ComposeView view = newComposeView();
        view.setFocusable(true);
        view.setOnKeyListener(new View.OnKeyListener() { // from class: com.qnaiv.folddesktop.OverlayDockService$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return OverlayDockService.addDrawerWindow$lambda$7(view2, i, keyEvent);
            }
        });
        view.setContent(ComposableLambdaKt.composableLambdaInstance(1096532502, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.OverlayDockService.addDrawerWindow.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C459@19933L19,459@19954L146,459@19905L195:OverlayService.kt#xib241");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1096532502, $changed, -1, "com.qnaiv.folddesktop.OverlayDockService.addDrawerWindow.<anonymous> (OverlayService.kt:459)");
                    }
                    ColorScheme colorSchemeLedgerColorScheme = ThemeKt.ledgerColorScheme($composer, 0);
                    final OverlayDockService overlayDockService = OverlayDockService.this;
                    MaterialThemeKt.MaterialTheme(colorSchemeLedgerColorScheme, null, null, ComposableLambdaKt.rememberComposableLambda(1366474730, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.OverlayDockService.addDrawerWindow.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C461@20026L42:OverlayService.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1366474730, $changed2, -1, "com.qnaiv.folddesktop.OverlayDockService.addDrawerWindow.<anonymous>.<anonymous> (OverlayService.kt:460)");
                                }
                                if (OverlayBus.INSTANCE.getDrawerRequested()) {
                                    OverlayServiceKt.OverlayDrawerHost(overlayDockService.getDockExpanded(), $composer2, 0, 0);
                                }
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
        }));
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(-1, -1, 2038, 280, -3);
        if (Build.VERSION.SDK_INT >= 30) {
            params.setFitInsetsTypes(0);
        }
        try {
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.addView(view, params);
            }
        } catch (Throwable th) {
        }
        this.drawerView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addDrawerWindow$lambda$7(View view, int keyCode, KeyEvent event) {
        if (keyCode != 4 || event.getAction() != 1 || !OverlayBus.INSTANCE.getDrawerRequested()) {
            return false;
        }
        OverlayBus.INSTANCE.setDrawerRequested(false);
        return true;
    }
}
