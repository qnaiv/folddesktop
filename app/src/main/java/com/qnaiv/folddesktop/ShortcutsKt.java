package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Process;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnitKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Shortcuts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u000e\u001aG\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0007¢\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"SC_PREFIX", "", "loadPinnedShortcuts", "", "Lcom/qnaiv/folddesktop/WebShortcut;", "context", "Landroid/content/Context;", "launchShortcut", "", "sc", "rememberShortcutIcon", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "rememberShortcutDomain", "(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ShortcutMenuDialog", "pinned", "", "onLaunch", "Lkotlin/Function0;", "onTogglePin", "onDismiss", "(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ShortcutsKt {
    public static final String SC_PREFIX = "sc:";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShortcutMenuDialog$lambda$10(WebShortcut webShortcut, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        ShortcutMenuDialog(webShortcut, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<WebShortcut> loadPinnedShortcuts(Context context) {
        String s;
        String str = "getPackage(...)";
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LauncherApps la = (LauncherApps) context.getSystemService(LauncherApps.class);
            if (la == null) {
                return CollectionsKt.emptyList();
            }
            if (!la.hasShortcutHostPermission()) {
                return CollectionsKt.emptyList();
            }
            LauncherApps.ShortcutQuery query = new LauncherApps.ShortcutQuery().setQueryFlags(1026);
            Iterable shortcuts = la.getShortcuts(query, Process.myUserHandle());
            if (shortcuts == null) {
                shortcuts = CollectionsKt.emptyList();
            }
            Iterable $this$filter$iv = shortcuts;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ShortcutInfo it = (ShortcutInfo) element$iv$iv;
                if (it.isPinned() && it.isEnabled()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ShortcutInfo it2 = (ShortcutInfo) item$iv$iv;
                String str2 = it2.getPackage();
                Intrinsics.checkNotNullExpressionValue(str2, str);
                String id = it2.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                CharSequence shortLabel = it2.getShortLabel();
                if (shortLabel != null && (s = shortLabel.toString()) != null) {
                    if (!(!StringsKt.isBlank(s))) {
                        s = null;
                    }
                    if (s != null) {
                    }
                    destination$iv$iv2.add(new WebShortcut(str2, id, s));
                    str = str;
                }
                CharSequence longLabel = it2.getLongLabel();
                if (longLabel != null) {
                    s = longLabel.toString();
                } else {
                    s = it2.getPackage();
                    Intrinsics.checkNotNullExpressionValue(s, str);
                }
                destination$iv$iv2.add(new WebShortcut(str2, id, s));
                str = str;
            }
            Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
            HashSet set$iv = new HashSet();
            ArrayList list$iv = new ArrayList();
            for (Object e$iv : $this$distinctBy$iv) {
                if (set$iv.add(((WebShortcut) e$iv).getKey())) {
                    list$iv.add(e$iv);
                }
            }
            ArrayList $this$sortedBy$iv = list$iv;
            return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.ShortcutsKt$loadPinnedShortcuts$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    WebShortcut it3 = (WebShortcut) t;
                    String lowerCase = it3.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    WebShortcut it4 = (WebShortcut) t2;
                    String lowerCase2 = it4.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    public static final void launchShortcut(Context context, WebShortcut sc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sc, "sc");
        try {
            LauncherApps la = (LauncherApps) context.getSystemService(LauncherApps.class);
            if (la == null) {
                return;
            }
            la.startShortcut(sc.getPkg(), sc.getId(), null, null, Process.myUserHandle());
        } catch (Throwable th) {
        }
    }

    public static final ImageBitmap rememberShortcutIcon(WebShortcut sc, Composer $composer, int $changed) {
        ImageBitmap imageBitmapAsImageBitmap;
        Object value$iv;
        ShortcutInfo shortcutInfo;
        Drawable d;
        Iterable shortcuts;
        Object element$iv;
        Intrinsics.checkNotNullParameter(sc, "sc");
        $composer.startReplaceGroup(-384017350);
        ComposerKt.sourceInformation($composer, "C(rememberShortcutIcon)78@2897L7,79@2916L1528:Shortcuts.kt#xib241");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-384017350, $changed, -1, "com.qnaiv.folddesktop.rememberShortcutIcon (Shortcuts.kt:77)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        String key = sc.getKey();
        $composer.startReplaceGroup(-93794911);
        ComposerKt.sourceInformation($composer, "CC(remember):Shortcuts.kt#9igjgp");
        boolean invalid$iv = $composer.changed(key);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            try {
                LauncherApps la = (LauncherApps) context.getSystemService(LauncherApps.class);
                LauncherApps.ShortcutQuery query = new LauncherApps.ShortcutQuery().setPackage(sc.getPkg()).setShortcutIds(CollectionsKt.listOf(sc.getId())).setQueryFlags(1026);
                if (la == null || (shortcuts = la.getShortcuts(query, Process.myUserHandle())) == null) {
                    shortcutInfo = null;
                } else {
                    Iterable $this$firstOrNull$iv = shortcuts;
                    Iterator it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                        ShortcutInfo it2 = (ShortcutInfo) element$iv;
                        Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                        if (Intrinsics.areEqual(it2.getId(), sc.getId())) {
                            break;
                        }
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    }
                    shortcutInfo = (ShortcutInfo) element$iv;
                }
                ShortcutInfo info = shortcutInfo;
                if (la == null || info == null) {
                    d = null;
                } else {
                    try {
                        d = la.getShortcutIconDrawable(info, context.getResources().getDisplayMetrics().densityDpi);
                    } catch (Throwable th) {
                        d = null;
                    }
                }
                if (d != null) {
                    Bitmap bmp = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
                    Canvas canvas = new Canvas(bmp);
                    d.setBounds(0, 0, 96, 96);
                    d.draw(canvas);
                    imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bmp);
                } else {
                    imageBitmapAsImageBitmap = null;
                }
            } catch (Throwable th2) {
                imageBitmapAsImageBitmap = null;
            }
            value$iv = imageBitmapAsImageBitmap;
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        ImageBitmap imageBitmap = (ImageBitmap) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return imageBitmap;
    }

    public static final String rememberShortcutDomain(WebShortcut sc, Composer $composer, int $changed) {
        String it;
        Object value$iv;
        ShortcutInfo shortcutInfo;
        Intent intent;
        Uri data;
        Object element$iv;
        Intrinsics.checkNotNullParameter(sc, "sc");
        $composer.startReplaceGroup(-461561648);
        ComposerKt.sourceInformation($composer, "C(rememberShortcutDomain)128@4805L7,129@4824L755:Shortcuts.kt#xib241");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-461561648, $changed, -1, "com.qnaiv.folddesktop.rememberShortcutDomain (Shortcuts.kt:127)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        String key = sc.getKey();
        $composer.startReplaceGroup(1836379815);
        ComposerKt.sourceInformation($composer, "CC(remember):Shortcuts.kt#9igjgp");
        boolean invalid$iv = $composer.changed(key);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            try {
                LauncherApps la = (LauncherApps) context.getSystemService(LauncherApps.class);
                if (la == null) {
                    it = null;
                } else {
                    LauncherApps.ShortcutQuery query = new LauncherApps.ShortcutQuery().setPackage(sc.getPkg()).setShortcutIds(CollectionsKt.listOf(sc.getId())).setQueryFlags(1026);
                    Iterable shortcuts = la.getShortcuts(query, Process.myUserHandle());
                    if (shortcuts != null) {
                        Iterable $this$firstOrNull$iv = shortcuts;
                        Iterator it2 = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                element$iv = null;
                                break;
                            }
                            element$iv = it2.next();
                            ShortcutInfo it3 = (ShortcutInfo) element$iv;
                            LauncherApps la2 = la;
                            if (Intrinsics.areEqual(it3.getId(), sc.getId())) {
                                break;
                            }
                            la = la2;
                        }
                        shortcutInfo = (ShortcutInfo) element$iv;
                    } else {
                        shortcutInfo = null;
                    }
                    ShortcutInfo info = shortcutInfo;
                    if (info == null || (intent = info.getIntent()) == null || (data = intent.getData()) == null || (it = data.getHost()) == null || !(!StringsKt.isBlank(it))) {
                        it = null;
                    }
                }
            } catch (Throwable th) {
                it = null;
            }
            value$iv = it;
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        String str = (String) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    public static final void ShortcutMenuDialog(final WebShortcut sc, final boolean pinned, final Function0<Unit> onLaunch, final Function0<Unit> onTogglePin, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(sc, "sc");
        Intrinsics.checkNotNullParameter(onLaunch, "onLaunch");
        Intrinsics.checkNotNullParameter(onTogglePin, "onTogglePin");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1208256819);
        ComposerKt.sourceInformation($composer2, "C(ShortcutMenuDialog)P(4,3,1,2)170@6247L69,173@6342L317,162@5994L36,160@5927L738:Shortcuts.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sc) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(pinned) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onLaunch) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onTogglePin) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1208256819, $dirty2, -1, "com.qnaiv.folddesktop.ShortcutMenuDialog (Shortcuts.kt:159)");
            }
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(2105052037, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.ShortcutsKt.ShortcutMenuDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C171@6261L45:Shortcuts.kt#xib241");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2105052037, $changed2, -1, "com.qnaiv.folddesktop.ShortcutMenuDialog.<anonymous> (Shortcuts.kt:171)");
                    }
                    ButtonKt.TextButton(onLaunch, null, false, null, null, null, null, null, null, ComposableSingletons$ShortcutsKt.INSTANCE.m6861getLambda1$app_debug(), $composer3, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1779304893, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.ShortcutsKt.ShortcutMenuDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C174@6356L293:Shortcuts.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1779304893, $changed2, -1, "com.qnaiv.folddesktop.ShortcutMenuDialog.<anonymous> (Shortcuts.kt:174)");
                        }
                        Function0<Unit> function0 = onTogglePin;
                        Function0<Unit> function1 = onDismiss;
                        final boolean z = pinned;
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                        ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -152484422, "C175@6412L159,175@6378L193,181@6588L47:Shortcuts.kt#xib241");
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(553039746, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.ShortcutsKt$ShortcutMenuDialog$2$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation($composer4, "C176@6434L119:Shortcuts.kt#xib241");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(553039746, $changed3, -1, "com.qnaiv.folddesktop.ShortcutMenuDialog.<anonymous>.<anonymous>.<anonymous> (Shortcuts.kt:176)");
                                    }
                                    TextKt.m2373Text4IGK_g(z ? "よく使うアプリから外す" : "よく使うアプリに登録", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 805306368, 510);
                        ButtonKt.TextButton(function1, null, false, null, null, null, null, null, null, ComposableSingletons$ShortcutsKt.INSTANCE.m6862getLambda2$app_debug(), $composer3, 805306368, 510);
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
            }, $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1368694527, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.ShortcutsKt.ShortcutMenuDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C162@5996L32:Shortcuts.kt#xib241");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1368694527, $changed2, -1, "com.qnaiv.folddesktop.ShortcutMenuDialog.<anonymous> (Shortcuts.kt:162)");
                    }
                    TextKt.m2373Text4IGK_g(sc.getLabel(), (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131062);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableSingletons$ShortcutsKt.INSTANCE.m6863getLambda3$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 12) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.ShortcutsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortcutsKt.ShortcutMenuDialog$lambda$10(sc, pinned, onLaunch, onTogglePin, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
