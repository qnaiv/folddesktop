package com.qnaiv.folddesktop;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: PinConfirm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/PinConfirmActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "pinRequest", "Landroid/content/pm/LauncherApps$PinItemRequest;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "drawableToBmp", "Landroid/graphics/Bitmap;", "d", "Landroid/graphics/drawable/Drawable;", "acceptAndFinish", "isWidget", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PinConfirmActivity extends ComponentActivity {
    public static final int $stable = 8;
    private LauncherApps.PinItemRequest pinRequest;

    /* JADX WARN: Code duplicated, block: B:31:0x00a0 A[Catch: all -> 0x0103, TryCatch #0 {all -> 0x0103, blocks: (B:18:0x004b, B:20:0x0054, B:22:0x0058, B:23:0x008a, B:25:0x0090, B:27:0x0094, B:29:0x009a, B:35:0x00b5, B:37:0x00c7, B:40:0x00d9, B:42:0x00e5, B:31:0x00a0, B:33:0x00a6, B:34:0x00ab), top: B:50:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6 A[Catch: all -> 0x0103, TryCatch #0 {all -> 0x0103, blocks: (B:18:0x004b, B:20:0x0054, B:22:0x0058, B:23:0x008a, B:25:0x0090, B:27:0x0094, B:29:0x009a, B:35:0x00b5, B:37:0x00c7, B:40:0x00d9, B:42:0x00e5, B:31:0x00a0, B:33:0x00a6, B:34:0x00ab), top: B:50:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab A[Catch: all -> 0x0103, TryCatch #0 {all -> 0x0103, blocks: (B:18:0x004b, B:20:0x0054, B:22:0x0058, B:23:0x008a, B:25:0x0090, B:27:0x0094, B:29:0x009a, B:35:0x00b5, B:37:0x00c7, B:40:0x00d9, B:42:0x00e5, B:31:0x00a0, B:33:0x00a6, B:34:0x00ab), top: B:50:0x0049 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, androidx.compose.ui.graphics.ImageBitmap] */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        LauncherApps.PinItemRequest pinItemRequest;
        CharSequence longLabel;
        T string;
        Drawable shortcutIconDrawable;
        T tAsImageBitmap;
        super.onCreate(savedInstanceState);
        try {
            pinItemRequest = (LauncherApps.PinItemRequest) getIntent().getParcelableExtra("android.content.pm.extra.PIN_ITEM_REQUEST");
        } catch (Throwable th) {
            pinItemRequest = null;
        }
        this.pinRequest = pinItemRequest;
        LauncherApps.PinItemRequest pinItemRequest2 = this.pinRequest;
        if (pinItemRequest2 == null || !pinItemRequest2.isValid()) {
            finish();
            return;
        }
        boolean z = pinItemRequest2.getRequestType() == 2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        try {
            if (z) {
                AppWidgetProviderInfo appWidgetProviderInfo = pinItemRequest2.getAppWidgetProviderInfo(this);
                if (appWidgetProviderInfo == null) {
                    finish();
                    return;
                }
                objectRef.element = appWidgetProviderInfo.loadLabel(getPackageManager());
                objectRef2.element = appWidgetProviderInfo.provider.getPackageName();
                Drawable drawableLoadIcon = appWidgetProviderInfo.loadIcon(this, getResources().getDisplayMetrics().densityDpi);
                Intrinsics.checkNotNull(drawableLoadIcon);
                objectRef3.element = AndroidImageBitmap_androidKt.asImageBitmap(drawableToBmp(drawableLoadIcon));
            } else {
                ShortcutInfo shortcutInfo = pinItemRequest2.getShortcutInfo();
                if (shortcutInfo == null) {
                    finish();
                    return;
                }
                CharSequence shortLabel = shortcutInfo.getShortLabel();
                if (shortLabel != null) {
                    String string2 = shortLabel.toString();
                    string = string2;
                    if (string2 == null) {
                        longLabel = shortcutInfo.getLongLabel();
                        if (longLabel != null) {
                            string = longLabel.toString();
                        } else {
                            String str = shortcutInfo.getPackage();
                            Intrinsics.checkNotNullExpressionValue(str, "getPackage(...)");
                            string = str;
                        }
                    }
                } else {
                    longLabel = shortcutInfo.getLongLabel();
                    if (longLabel != null) {
                        string = longLabel.toString();
                    } else {
                        String str2 = shortcutInfo.getPackage();
                        Intrinsics.checkNotNullExpressionValue(str2, "getPackage(...)");
                        string = str2;
                    }
                }
                objectRef.element = string;
                objectRef2.element = shortcutInfo.getPackage();
                LauncherApps launcherApps = (LauncherApps) getSystemService(LauncherApps.class);
                if (launcherApps == null) {
                    shortcutIconDrawable = null;
                } else {
                    shortcutIconDrawable = launcherApps.getShortcutIconDrawable(shortcutInfo, getResources().getDisplayMetrics().densityDpi);
                }
                if (shortcutIconDrawable == null) {
                    tAsImageBitmap = 0;
                } else {
                    tAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(drawableToBmp(shortcutIconDrawable));
                }
                objectRef3.element = tAsImageBitmap;
            }
            ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-802632910, true, new AnonymousClass2(objectRef, objectRef2, objectRef3, z, this)), 1, null);
        } catch (Throwable th2) {
            finish();
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.PinConfirmActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: PinConfirm.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Ref.ObjectRef<ImageBitmap> $icon;
        final /* synthetic */ boolean $isWidget;
        final /* synthetic */ Ref.ObjectRef<String> $label;
        final /* synthetic */ Ref.ObjectRef<String> $pkg;
        final /* synthetic */ PinConfirmActivity this$0;

        AnonymousClass2(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<ImageBitmap> objectRef3, boolean z, PinConfirmActivity pinConfirmActivity) {
            this.$label = objectRef;
            this.$pkg = objectRef2;
            this.$icon = objectRef3;
            this.$isWidget = z;
            this.this$0 = pinConfirmActivity;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            Object value$iv2;
            ComposerKt.sourceInformation($composer, "C100@3802L29,101@3860L12,97@3668L218:PinConfirm.kt#xib241");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-802632910, $changed, -1, "com.qnaiv.folddesktop.PinConfirmActivity.onCreate.<anonymous> (PinConfirm.kt:97)");
                }
                String str = this.$label.element;
                String str2 = this.$pkg.element;
                ImageBitmap imageBitmap = this.$icon.element;
                boolean z = this.$isWidget;
                $composer.startReplaceGroup(1228155470);
                ComposerKt.sourceInformation($composer, "CC(remember):PinConfirm.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.this$0) | $composer.changed(this.$isWidget);
                final PinConfirmActivity pinConfirmActivity = this.this$0;
                final boolean z2 = this.$isWidget;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.PinConfirmActivity$onCreate$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PinConfirmActivity.AnonymousClass2.invoke$lambda$1$lambda$0(pinConfirmActivity, z2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function0 = (Function0) value$iv;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1228157309);
                ComposerKt.sourceInformation($composer, "CC(remember):PinConfirm.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(this.this$0);
                final PinConfirmActivity pinConfirmActivity2 = this.this$0;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.PinConfirmActivity$onCreate$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PinConfirmActivity.AnonymousClass2.invoke$lambda$3$lambda$2(pinConfirmActivity2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                PinConfirmKt.PinConfirmScreen(str, str2, imageBitmap, z, function0, (Function0) value$iv2, $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PinConfirmActivity this$0, boolean $isWidget) {
            this$0.acceptAndFinish($isWidget);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(PinConfirmActivity this$0) {
            this$0.finish();
            return Unit.INSTANCE;
        }
    }

    private final Bitmap drawableToBmp(Drawable d) {
        Bitmap bmp = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas canvas = new Canvas(bmp);
        d.setBounds(0, 0, 96, 96);
        d.draw(canvas);
        return bmp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptAndFinish(boolean isWidget) {
        LauncherApps.PinItemRequest req = this.pinRequest;
        if (req == null) {
            PinConfirmActivity $this$acceptAndFinish_u24lambda_u241 = this;
            $this$acceptAndFinish_u24lambda_u241.finish();
            return;
        }
        boolean ok = false;
        try {
            if (isWidget) {
                AppWidgetProviderInfo info = req.getAppWidgetProviderInfo(this);
                WidgetHostHolder.INSTANCE.init(this);
                AppWidgetHost host = WidgetHostHolder.INSTANCE.getHost();
                if (info != null && host != null) {
                    int id = host.allocateAppWidgetId();
                    boolean bound = AppWidgetManager.getInstance(this).bindAppWidgetIdIfAllowed(id, info.provider);
                    if (bound) {
                        Bundle extras = new Bundle();
                        extras.putInt("appWidgetId", id);
                        ok = req.accept(extras);
                        if (ok) {
                            WidgetsKt.saveWidgetIds(this, CollectionsKt.plus((Collection<? extends Integer>) WidgetsKt.loadWidgetIds(this), Integer.valueOf(id)));
                        } else {
                            host.deleteAppWidgetId(id);
                        }
                    } else {
                        host.deleteAppWidgetId(id);
                    }
                }
            } else {
                ShortcutInfo info2 = req.getShortcutInfo();
                ok = req.accept();
                if (ok && info2 != null) {
                    Prefs prefs = new Prefs(this);
                    String key = ShortcutsKt.SC_PREFIX + info2.getPackage() + ":" + info2.getId();
                    List<String> listLoadStringList = prefs.loadStringList("pinned");
                    if (!listLoadStringList.contains(key)) {
                        prefs.saveStringList("pinned", CollectionsKt.plus((Collection<? extends String>) listLoadStringList, key));
                    }
                }
            }
        } catch (Throwable th) {
            ok = false;
        }
        Toast.makeText(this, ok ? "ホームに追加しました" : "追加できませんでした", 0).show();
        finish();
    }
}
