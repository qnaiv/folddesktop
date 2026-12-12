.class public final Lcom/qnaiv/folddesktop/ShortcutsKt;
.super Ljava/lang/Object;
.source "Shortcuts.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShortcuts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shortcuts.kt\ncom/qnaiv/folddesktop/ShortcutsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,187:1\n774#2:188\n865#2,2:189\n1557#2:191\n1628#2,2:192\n1630#2:195\n1663#2,8:196\n1053#2:204\n295#2,2:209\n295#2,2:218\n1#3:194\n77#4:205\n77#4:214\n1223#5,3:206\n1226#5,3:211\n1223#5,3:215\n1226#5,3:220\n*S KotlinDebug\n*F\n+ 1 Shortcuts.kt\ncom/qnaiv/folddesktop/ShortcutsKt\n*L\n52#1:188\n52#1:189,2\n53#1:191\n53#1:192,2\n53#1:195\n62#1:196,8\n63#1:204\n93#1:209,2\n144#1:218,2\n79#1:205\n129#1:214\n80#1:206,3\n80#1:211,3\n130#1:215,3\n130#1:220,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0014\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0016\u0010\u0007\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0007\u00a2\u0006\u0002\u0010\u000c\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\u0004H\u0007\u00a2\u0006\u0002\u0010\u000e\u001aG\u0010\u000f\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00132\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00132\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0013H\u0007\u00a2\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "SC_PREFIX",
        "",
        "loadPinnedShortcuts",
        "",
        "Lcom/qnaiv/folddesktop/WebShortcut;",
        "context",
        "Landroid/content/Context;",
        "launchShortcut",
        "",
        "sc",
        "rememberShortcutIcon",
        "Landroidx/compose/ui/graphics/ImageBitmap;",
        "(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;",
        "rememberShortcutDomain",
        "(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
        "ShortcutMenuDialog",
        "pinned",
        "",
        "onLaunch",
        "Lkotlin/Function0;",
        "onTogglePin",
        "onDismiss",
        "(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
        "app_debug"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final SC_PREFIX:Ljava/lang/String; = "sc:"


# direct methods
.method public static synthetic $r8$lambda$sNnDvm9Bvo90MvEg7AYPADFiZBo(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 0

    invoke-static/range {p0 .. p7}, Lcom/qnaiv/folddesktop/ShortcutsKt;->ShortcutMenuDialog$lambda$10(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static final ShortcutMenuDialog(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    .locals 33
    .param p0, "sc"    # Lcom/qnaiv/folddesktop/WebShortcut;
    .param p1, "pinned"    # Z
    .param p2, "onLaunch"    # Lkotlin/jvm/functions/Function0;
    .param p3, "onTogglePin"    # Lkotlin/jvm/functions/Function0;
    .param p4, "onDismiss"    # Lkotlin/jvm/functions/Function0;
    .param p5, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p6, "$changed"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/qnaiv/folddesktop/WebShortcut;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    move-object/from16 v7, p0

    move/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    move-object/from16 v6, p4

    move/from16 v5, p6

    const-string v0, "sc"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onLaunch"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onTogglePin"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onDismiss"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    const v0, -0x48048933

    move-object/from16 v1, p5

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    move-result-object v4

    .end local p5    # "$composer":Landroidx/compose/runtime/Composer;
    .local v4, "$composer":Landroidx/compose/runtime/Composer;
    const-string v1, "C(ShortcutMenuDialog)P(4,3,1,2)170@6247L69,173@6342L317,162@5994L36,160@5927L738:Shortcuts.kt#xib241"

    invoke-static {v4, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    move/from16 v1, p6

    .local v1, "$dirty":I
    and-int/lit8 v2, v5, 0x6

    if-nez v2, :cond_1

    invoke-interface {v4, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v1, v2

    :cond_1
    and-int/lit8 v2, v5, 0x30

    if-nez v2, :cond_3

    invoke-interface {v4, v8}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_1

    :cond_2
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v5, 0x180

    if-nez v2, :cond_5

    invoke-interface {v4, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_2

    :cond_4
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v5, 0xc00

    if-nez v2, :cond_7

    invoke-interface {v4, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_3

    :cond_6
    const/16 v2, 0x400

    :goto_3
    or-int/2addr v1, v2

    :cond_7
    and-int/lit16 v2, v5, 0x6000

    if-nez v2, :cond_9

    invoke-interface {v4, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_4

    :cond_8
    const/16 v2, 0x2000

    :goto_4
    or-int/2addr v1, v2

    :cond_9
    move v3, v1

    .end local v1    # "$dirty":I
    .local v3, "$dirty":I
    and-int/lit16 v1, v3, 0x2493

    const/16 v2, 0x2492

    if-ne v1, v2, :cond_b

    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_5

    .line 186
    :cond_a
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto :goto_6

    .line 160
    :cond_b
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_c

    const/4 v1, -0x1

    const-string v2, "com.qnaiv.folddesktop.ShortcutMenuDialog (Shortcuts.kt:159)"

    invoke-static {v0, v3, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 162
    :cond_c
    nop

    .line 171
    new-instance v0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$1;

    invoke-direct {v0, v9}, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$1;-><init>(Lkotlin/jvm/functions/Function0;)V

    const v1, 0x7d788b85

    const/4 v2, 0x1

    const/16 v11, 0x36

    invoke-static {v1, v2, v0, v4, v11}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Lkotlin/jvm/functions/Function2;

    .line 174
    new-instance v0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2;

    invoke-direct {v0, v10, v6, v8, v7}, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLcom/qnaiv/folddesktop/WebShortcut;)V

    const v1, -0x6a0e09bd

    invoke-static {v1, v2, v0, v4, v11}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Lkotlin/jvm/functions/Function2;

    .line 163
    new-instance v0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$3;

    invoke-direct {v0, v7}, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$3;-><init>(Lcom/qnaiv/folddesktop/WebShortcut;)V

    const v1, -0x51949eff

    invoke-static {v1, v2, v0, v4, v11}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, Lkotlin/jvm/functions/Function2;

    sget-object v0, Lcom/qnaiv/folddesktop/ComposableSingletons$ShortcutsKt;->INSTANCE:Lcom/qnaiv/folddesktop/ComposableSingletons$ShortcutsKt;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/ComposableSingletons$ShortcutsKt;->getLambda-3$app_debug()Lkotlin/jvm/functions/Function2;

    move-result-object v17

    shr-int/lit8 v0, v3, 0xc

    and-int/lit8 v0, v0, 0xe

    const v1, 0x1b0c30

    or-int v30, v0, v1

    .line 161
    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x3f94

    move-object/from16 v11, p4

    move-object/from16 v29, v4

    invoke-static/range {v11 .. v32}, Landroidx/compose/material3/AndroidAlertDialog_androidKt;->AlertDialog-Oix01E0(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJJJFLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;III)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 186
    :cond_d
    :goto_6
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    move-result-object v11

    if-eqz v11, :cond_e

    new-instance v12, Lcom/qnaiv/folddesktop/ShortcutsKt$$ExternalSyntheticLambda0;

    move-object v0, v12

    move-object/from16 v1, p0

    move/from16 v2, p1

    move v13, v3

    .end local v3    # "$dirty":I
    .local v13, "$dirty":I
    move-object/from16 v3, p2

    move-object v14, v4

    .end local v4    # "$composer":Landroidx/compose/runtime/Composer;
    .local v14, "$composer":Landroidx/compose/runtime/Composer;
    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/qnaiv/folddesktop/ShortcutsKt$$ExternalSyntheticLambda0;-><init>(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V

    invoke-interface {v11, v12}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Lkotlin/jvm/functions/Function2;)V

    goto :goto_7

    .end local v13    # "$dirty":I
    .end local v14    # "$composer":Landroidx/compose/runtime/Composer;
    .restart local v3    # "$dirty":I
    .restart local v4    # "$composer":Landroidx/compose/runtime/Composer;
    :cond_e
    move v13, v3

    move-object v14, v4

    .end local v3    # "$dirty":I
    .end local v4    # "$composer":Landroidx/compose/runtime/Composer;
    .restart local v13    # "$dirty":I
    .restart local v14    # "$composer":Landroidx/compose/runtime/Composer;
    :goto_7
    return-void
.end method

.method private static final ShortcutMenuDialog$lambda$10(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 8

    or-int/lit8 v0, p5, 0x1

    invoke-static {v0}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v7

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p6

    invoke-static/range {v1 .. v7}, Lcom/qnaiv/folddesktop/ShortcutsKt;->ShortcutMenuDialog(Lcom/qnaiv/folddesktop/WebShortcut;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public static final launchShortcut(Landroid/content/Context;Lcom/qnaiv/folddesktop/WebShortcut;)V
    .locals 7
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "sc"    # Lcom/qnaiv/folddesktop/WebShortcut;

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sc"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    nop

    .line 69
    :try_start_0
    const-class v0, Landroid/content/pm/LauncherApps;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/content/pm/LauncherApps;

    if-nez v1, :cond_0

    .line 70
    return-void

    .line 71
    .local v1, "la":Landroid/content/pm/LauncherApps;
    :cond_0
    nop

    .line 72
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/WebShortcut;->getPkg()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    move-result-object v6

    .line 71
    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-virtual/range {v1 .. v6}, Landroid/content/pm/LauncherApps;->startShortcut(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;Landroid/os/Bundle;Landroid/os/UserHandle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v1    # "la":Landroid/content/pm/LauncherApps;
    goto :goto_0

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    :goto_0
    return-void
.end method

.method public static final loadPinnedShortcuts(Landroid/content/Context;)Ljava/util/List;
    .locals 20
    .param p0, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/WebShortcut;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    const-string v0, "getPackage(...)"

    const-string v2, "context"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    nop

    .line 39
    :try_start_0
    const-class v2, Landroid/content/pm/LauncherApps;

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/LauncherApps;

    if-nez v2, :cond_0

    .line 40
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 41
    .local v2, "la":Landroid/content/pm/LauncherApps;
    :cond_0
    invoke-virtual {v2}, Landroid/content/pm/LauncherApps;->hasShortcutHostPermission()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 44
    :cond_1
    new-instance v3, Landroid/content/pm/LauncherApps$ShortcutQuery;

    invoke-direct {v3}, Landroid/content/pm/LauncherApps$ShortcutQuery;-><init>()V

    .line 46
    nop

    .line 45
    const/16 v4, 0x402

    invoke-virtual {v3, v4}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setQueryFlags(I)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v3

    .line 44
    nop

    .line 50
    .local v3, "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/content/pm/LauncherApps;->getShortcuts(Landroid/content/pm/LauncherApps$ShortcutQuery;Landroid/os/UserHandle;)Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    .line 51
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v4

    :cond_2
    check-cast v4, Ljava/lang/Iterable;

    .line 52
    nop

    .local v4, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 188
    .local v5, "$i$f$filter":I
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    check-cast v6, Ljava/util/Collection;

    .local v6, "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v4

    .local v7, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 189
    .local v8, "$i$f$filterTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_3
    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_5

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .local v10, "element$iv$iv":Ljava/lang/Object;
    move-object v12, v10

    check-cast v12, Landroid/content/pm/ShortcutInfo;

    .local v12, "it":Landroid/content/pm/ShortcutInfo;
    const/4 v13, 0x0

    .line 52
    .local v13, "$i$a$-filter-ShortcutsKt$loadPinnedShortcuts$1":I
    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->isPinned()Z

    move-result v14

    if-eqz v14, :cond_4

    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->isEnabled()Z

    move-result v14

    if-eqz v14, :cond_4

    const/4 v11, 0x1

    goto :goto_1

    :cond_4
    const/4 v11, 0x0

    .line 189
    .end local v12    # "it":Landroid/content/pm/ShortcutInfo;
    .end local v13    # "$i$a$-filter-ShortcutsKt$loadPinnedShortcuts$1":I
    :goto_1
    if-eqz v11, :cond_3

    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 190
    .end local v10    # "element$iv$iv":Ljava/lang/Object;
    :cond_5
    nop

    .end local v6    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filterTo":I
    check-cast v6, Ljava/util/List;

    .line 188
    nop

    .end local v4    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filter":I
    check-cast v6, Ljava/lang/Iterable;

    .line 53
    move-object v4, v6

    .local v4, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 191
    .local v5, "$i$f$map":I
    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v4, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v6, Ljava/util/Collection;

    .restart local v6    # "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v4

    .local v7, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 192
    .local v8, "$i$f$mapTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_b

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 193
    .local v10, "item$iv$iv":Ljava/lang/Object;
    move-object v12, v10

    check-cast v12, Landroid/content/pm/ShortcutInfo;

    .restart local v12    # "it":Landroid/content/pm/ShortcutInfo;
    const/4 v13, 0x0

    .line 54
    .local v13, "$i$a$-map-ShortcutsKt$loadPinnedShortcuts$2":I
    nop

    .line 55
    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->getPackage()Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->getId()Ljava/lang/String;

    move-result-object v15

    const-string v11, "getId(...)"

    invoke-static {v15, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    nop

    .line 57
    nop

    .line 56
    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->getShortLabel()Ljava/lang/CharSequence;

    move-result-object v11

    if-eqz v11, :cond_8

    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    .line 57
    if-eqz v11, :cond_7

    .line 56
    nop

    .line 57
    nop

    .line 194
    move-object/from16 v17, v11

    .local v17, "s":Ljava/lang/String;
    const/16 v18, 0x0

    .line 57
    .local v18, "$i$a$-takeIf-ShortcutsKt$loadPinnedShortcuts$2$1":I
    move-object/from16 v19, v17

    check-cast v19, Ljava/lang/CharSequence;

    invoke-static/range {v19 .. v19}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v19

    const/16 v16, 0x1

    xor-int/lit8 v19, v19, 0x1

    .end local v17    # "s":Ljava/lang/String;
    .end local v18    # "$i$a$-takeIf-ShortcutsKt$loadPinnedShortcuts$2$1":I
    if-eqz v19, :cond_6

    goto :goto_3

    :cond_6
    const/4 v11, 0x0

    .line 56
    :goto_3
    if-eqz v11, :cond_9

    goto :goto_5

    .line 57
    :cond_7
    const/16 v16, 0x1

    goto :goto_4

    .line 56
    :cond_8
    const/16 v16, 0x1

    .line 58
    :cond_9
    :goto_4
    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->getLongLabel()Ljava/lang/CharSequence;

    move-result-object v11

    if-eqz v11, :cond_a

    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    goto :goto_5

    .line 56
    :cond_a
    nop

    .line 59
    invoke-virtual {v12}, Landroid/content/pm/ShortcutInfo;->getPackage()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    :goto_5
    move-object/from16 v17, v0

    new-instance v0, Lcom/qnaiv/folddesktop/WebShortcut;

    invoke-direct {v0, v14, v15, v11}, Lcom/qnaiv/folddesktop/WebShortcut;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    nop

    .line 193
    .end local v12    # "it":Landroid/content/pm/ShortcutInfo;
    .end local v13    # "$i$a$-map-ShortcutsKt$loadPinnedShortcuts$2":I
    invoke-interface {v6, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, v17

    goto :goto_2

    .line 195
    .end local v10    # "item$iv$iv":Ljava/lang/Object;
    :cond_b
    nop

    .end local v6    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$mapTo":I
    move-object v0, v6

    check-cast v0, Ljava/util/List;

    .line 191
    nop

    .end local v4    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$map":I
    check-cast v0, Ljava/lang/Iterable;

    .line 62
    nop

    .local v0, "$this$distinctBy$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 196
    .local v4, "$i$f$distinctBy":I
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 197
    .local v5, "set$iv":Ljava/util/HashSet;
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 198
    .local v6, "list$iv":Ljava/util/ArrayList;
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_c
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 199
    .local v8, "e$iv":Ljava/lang/Object;
    move-object v9, v8

    check-cast v9, Lcom/qnaiv/folddesktop/WebShortcut;

    .local v9, "it":Lcom/qnaiv/folddesktop/WebShortcut;
    const/4 v10, 0x0

    .line 62
    .local v10, "$i$a$-distinctBy-ShortcutsKt$loadPinnedShortcuts$3":I
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/WebShortcut;->getKey()Ljava/lang/String;

    move-result-object v11

    .line 199
    .end local v9    # "it":Lcom/qnaiv/folddesktop/WebShortcut;
    .end local v10    # "$i$a$-distinctBy-ShortcutsKt$loadPinnedShortcuts$3":I
    move-object v9, v11

    .line 200
    .local v9, "key$iv":Ljava/lang/Object;
    invoke-virtual {v5, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c

    .line 201
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 203
    .end local v8    # "e$iv":Ljava/lang/Object;
    .end local v9    # "key$iv":Ljava/lang/Object;
    :cond_d
    move-object v7, v6

    check-cast v7, Ljava/util/List;

    .end local v0    # "$this$distinctBy$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$distinctBy":I
    .end local v5    # "set$iv":Ljava/util/HashSet;
    .end local v6    # "list$iv":Ljava/util/ArrayList;
    check-cast v7, Ljava/lang/Iterable;

    .line 63
    move-object v0, v7

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 204
    .local v4, "$i$f$sortedBy":I
    new-instance v5, Lcom/qnaiv/folddesktop/ShortcutsKt$loadPinnedShortcuts$$inlined$sortedBy$1;

    invoke-direct {v5}, Lcom/qnaiv/folddesktop/ShortcutsKt$loadPinnedShortcuts$$inlined$sortedBy$1;-><init>()V

    check-cast v5, Ljava/util/Comparator;

    invoke-static {v0, v5}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v2    # "la":Landroid/content/pm/LauncherApps;
    .end local v3    # "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    .end local v4    # "$i$f$sortedBy":I
    goto :goto_7

    .line 64
    :catchall_0
    move-exception v0

    .local v0, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v5

    .line 38
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_7
    return-object v5
.end method

.method public static final rememberShortcutDomain(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;
    .locals 20
    .param p0, "sc"    # Lcom/qnaiv/folddesktop/WebShortcut;
    .param p1, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p2, "$changed"    # I

    move-object/from16 v1, p1

    const-string v0, "sc"

    move-object/from16 v2, p0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x1b82df30

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v3, "C(rememberShortcutDomain)128@4805L7,129@4824L755:Shortcuts.kt#xib241"

    invoke-static {v1, v3}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 128
    const/4 v3, -0x1

    const-string v4, "com.qnaiv.folddesktop.rememberShortcutDomain (Shortcuts.kt:127)"

    move/from16 v5, p2

    invoke-static {v0, v5, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    goto :goto_0

    .line 0
    :cond_0
    move/from16 v5, p2

    .line 129
    :goto_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v0

    check-cast v0, Landroidx/compose/runtime/CompositionLocal;

    .local v0, "this_$iv":Landroidx/compose/runtime/CompositionLocal;
    const/4 v3, 0x0

    .local v3, "$changed$iv":I
    const/4 v4, 0x0

    .line 214
    .local v4, "$i$f$getCurrent":I
    const v6, 0x789c5f52

    const-string v7, "CC:CompositionLocal.kt#9igjgp"

    invoke-static {v1, v6, v7}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v6

    invoke-static/range {p1 .. p1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 129
    .end local v0    # "this_$iv":Landroidx/compose/runtime/CompositionLocal;
    .end local v3    # "$changed$iv":I
    .end local v4    # "$i$f$getCurrent":I
    move-object v3, v6

    check-cast v3, Landroid/content/Context;

    .line 130
    .local v3, "context":Landroid/content/Context;
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getKey()Ljava/lang/String;

    move-result-object v0

    const v4, 0x6d74eea7

    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v4, "CC(remember):Shortcuts.kt#9igjgp"

    invoke-static {v1, v4}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v4

    .local v4, "invalid$iv":Z
    move-object/from16 v6, p1

    .local v6, "$this$cache$iv":Landroidx/compose/runtime/Composer;
    const/4 v7, 0x0

    .line 215
    .local v7, "$i$f$cache":I
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v8

    .local v8, "it$iv":Ljava/lang/Object;
    const/4 v9, 0x0

    .line 216
    .local v9, "$i$a$-let-ComposerKt$cache$1$iv":I
    if-nez v4, :cond_2

    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v0

    if-ne v8, v0, :cond_1

    goto :goto_1

    .line 222
    :cond_1
    move-object v0, v8

    goto/16 :goto_7

    .line 217
    :cond_2
    :goto_1
    const/4 v10, 0x0

    .line 131
    .local v10, "$i$a$-cache-ShortcutsKt$rememberShortcutDomain$1":I
    nop

    .line 132
    :try_start_0
    const-class v0, Landroid/content/pm/LauncherApps;

    invoke-virtual {v3, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/LauncherApps;

    if-nez v0, :cond_3

    .line 133
    const/4 v11, 0x0

    goto/16 :goto_6

    .line 134
    .local v0, "la":Landroid/content/pm/LauncherApps;
    :cond_3
    new-instance v12, Landroid/content/pm/LauncherApps$ShortcutQuery;

    invoke-direct {v12}, Landroid/content/pm/LauncherApps$ShortcutQuery;-><init>()V

    .line 135
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getPkg()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setPackage(Ljava/lang/String;)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v12

    .line 136
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    invoke-virtual {v12, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setShortcutIds(Ljava/util/List;)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v12

    .line 138
    nop

    .line 137
    const/16 v13, 0x402

    invoke-virtual {v12, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setQueryFlags(I)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v12

    .line 134
    nop

    .line 144
    .local v12, "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    nop

    .line 142
    nop

    .line 143
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    move-result-object v13

    .line 142
    invoke-virtual {v0, v12, v13}, Landroid/content/pm/LauncherApps;->getShortcuts(Landroid/content/pm/LauncherApps$ShortcutQuery;Landroid/os/UserHandle;)Ljava/util/List;

    move-result-object v13

    .line 144
    if-eqz v13, :cond_6

    .line 142
    check-cast v13, Ljava/lang/Iterable;

    .line 144
    nop

    .local v13, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 218
    .local v14, "$i$f$firstOrNull":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_2
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_5

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    .local v16, "element$iv":Ljava/lang/Object;
    move-object/from16 v17, v16

    check-cast v17, Landroid/content/pm/ShortcutInfo;

    .local v17, "it":Landroid/content/pm/ShortcutInfo;
    const/16 v18, 0x0

    .line 144
    .local v18, "$i$a$-firstOrNull-ShortcutsKt$rememberShortcutDomain$1$info$1":I
    invoke-virtual/range {v17 .. v17}, Landroid/content/pm/ShortcutInfo;->getId()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v19, v0

    .end local v0    # "la":Landroid/content/pm/LauncherApps;
    .local v19, "la":Landroid/content/pm/LauncherApps;
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    .line 218
    .end local v17    # "it":Landroid/content/pm/ShortcutInfo;
    .end local v18    # "$i$a$-firstOrNull-ShortcutsKt$rememberShortcutDomain$1$info$1":I
    if-eqz v0, :cond_4

    goto :goto_3

    :cond_4
    move-object/from16 v0, v19

    goto :goto_2

    .line 219
    .end local v16    # "element$iv":Ljava/lang/Object;
    .end local v19    # "la":Landroid/content/pm/LauncherApps;
    .restart local v0    # "la":Landroid/content/pm/LauncherApps;
    :cond_5
    move-object/from16 v19, v0

    .end local v0    # "la":Landroid/content/pm/LauncherApps;
    .restart local v19    # "la":Landroid/content/pm/LauncherApps;
    const/16 v16, 0x0

    .end local v13    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$firstOrNull":I
    :goto_3
    check-cast v16, Landroid/content/pm/ShortcutInfo;

    goto :goto_4

    .line 144
    .end local v19    # "la":Landroid/content/pm/LauncherApps;
    .restart local v0    # "la":Landroid/content/pm/LauncherApps;
    :cond_6
    move-object/from16 v19, v0

    .end local v0    # "la":Landroid/content/pm/LauncherApps;
    .restart local v19    # "la":Landroid/content/pm/LauncherApps;
    const/16 v16, 0x0

    .line 142
    :goto_4
    move-object/from16 v0, v16

    .line 145
    .local v0, "info":Landroid/content/pm/ShortcutInfo;
    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroid/content/pm/ShortcutInfo;->getIntent()Landroid/content/Intent;

    move-result-object v11

    if-eqz v11, :cond_7

    invoke-virtual {v11}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v11

    if-eqz v11, :cond_7

    invoke-virtual {v11}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_7

    move-object v13, v11

    .line 194
    .local v13, "it":Ljava/lang/String;
    const/4 v14, 0x0

    .line 145
    .local v14, "$i$a$-takeIf-ShortcutsKt$rememberShortcutDomain$1$1":I
    move-object v15, v13

    check-cast v15, Ljava/lang/CharSequence;

    invoke-static {v15}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/lit8 v15, v15, 0x1

    .end local v13    # "it":Ljava/lang/String;
    .end local v14    # "$i$a$-takeIf-ShortcutsKt$rememberShortcutDomain$1$1":I
    if-eqz v15, :cond_7

    goto :goto_5

    :cond_7
    const/4 v11, 0x0

    goto :goto_5

    .line 146
    .end local v0    # "info":Landroid/content/pm/ShortcutInfo;
    .end local v12    # "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    .end local v19    # "la":Landroid/content/pm/LauncherApps;
    :catchall_0
    move-exception v0

    const/4 v11, 0x0

    :goto_5
    nop

    .line 217
    .end local v10    # "$i$a$-cache-ShortcutsKt$rememberShortcutDomain$1":I
    :goto_6
    move-object v0, v11

    .line 220
    .local v0, "value$iv":Ljava/lang/Object;
    invoke-interface {v6, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 221
    nop

    .line 216
    .end local v0    # "value$iv":Ljava/lang/Object;
    :goto_7
    nop

    .line 215
    .end local v8    # "it$iv":Ljava/lang/Object;
    .end local v9    # "$i$a$-let-ComposerKt$cache$1$iv":I
    nop

    .line 130
    .end local v4    # "invalid$iv":Z
    .end local v6    # "$this$cache$iv":Landroidx/compose/runtime/Composer;
    .end local v7    # "$i$f$cache":I
    check-cast v0, Ljava/lang/String;

    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_8
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    return-object v0
.end method

.method public static final rememberShortcutIcon(Lcom/qnaiv/folddesktop/WebShortcut;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;
    .locals 20
    .param p0, "sc"    # Lcom/qnaiv/folddesktop/WebShortcut;
    .param p1, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p2, "$changed"    # I

    move-object/from16 v1, p1

    const-string v0, "sc"

    move-object/from16 v2, p0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x16e3a3c6

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v3, "C(rememberShortcutIcon)78@2897L7,79@2916L1528:Shortcuts.kt#xib241"

    invoke-static {v1, v3}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 78
    const/4 v3, -0x1

    const-string v4, "com.qnaiv.folddesktop.rememberShortcutIcon (Shortcuts.kt:77)"

    move/from16 v5, p2

    invoke-static {v0, v5, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    goto :goto_0

    .line 0
    :cond_0
    move/from16 v5, p2

    .line 79
    :goto_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v0

    check-cast v0, Landroidx/compose/runtime/CompositionLocal;

    .local v0, "this_$iv":Landroidx/compose/runtime/CompositionLocal;
    const/4 v3, 0x0

    .local v3, "$changed$iv":I
    const/4 v4, 0x0

    .line 205
    .local v4, "$i$f$getCurrent":I
    const v6, 0x789c5f52

    const-string v7, "CC:CompositionLocal.kt#9igjgp"

    invoke-static {v1, v6, v7}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v6

    invoke-static/range {p1 .. p1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 79
    .end local v0    # "this_$iv":Landroidx/compose/runtime/CompositionLocal;
    .end local v3    # "$changed$iv":I
    .end local v4    # "$i$f$getCurrent":I
    move-object v3, v6

    check-cast v3, Landroid/content/Context;

    .line 80
    .local v3, "context":Landroid/content/Context;
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getKey()Ljava/lang/String;

    move-result-object v0

    const v4, -0x597325f

    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v4, "CC(remember):Shortcuts.kt#9igjgp"

    invoke-static {v1, v4}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v4

    .local v4, "invalid$iv":Z
    move-object/from16 v6, p1

    .local v6, "$this$cache$iv":Landroidx/compose/runtime/Composer;
    const/4 v7, 0x0

    .line 206
    .local v7, "$i$f$cache":I
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v8

    .local v8, "it$iv":Ljava/lang/Object;
    const/4 v9, 0x0

    .line 207
    .local v9, "$i$a$-let-ComposerKt$cache$1$iv":I
    if-nez v4, :cond_2

    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v0

    if-ne v8, v0, :cond_1

    goto :goto_1

    .line 213
    :cond_1
    move-object v0, v8

    goto/16 :goto_9

    .line 208
    :cond_2
    :goto_1
    const/4 v10, 0x0

    .line 81
    .local v10, "$i$a$-cache-ShortcutsKt$rememberShortcutIcon$1":I
    nop

    .line 82
    :try_start_0
    const-class v0, Landroid/content/pm/LauncherApps;

    invoke-virtual {v3, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/LauncherApps;

    move-object v12, v0

    .line 83
    .local v12, "la":Landroid/content/pm/LauncherApps;
    new-instance v0, Landroid/content/pm/LauncherApps$ShortcutQuery;

    invoke-direct {v0}, Landroid/content/pm/LauncherApps$ShortcutQuery;-><init>()V

    .line 84
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getPkg()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v0, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setPackage(Ljava/lang/String;)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v0

    .line 85
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    invoke-virtual {v0, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setShortcutIds(Ljava/util/List;)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v0

    .line 87
    nop

    .line 86
    const/16 v13, 0x402

    invoke-virtual {v0, v13}, Landroid/content/pm/LauncherApps$ShortcutQuery;->setQueryFlags(I)Landroid/content/pm/LauncherApps$ShortcutQuery;

    move-result-object v0

    .line 83
    move-object v13, v0

    .line 91
    .local v13, "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    nop

    .line 93
    nop

    .line 91
    if-eqz v12, :cond_5

    .line 92
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    move-result-object v0

    .line 91
    invoke-virtual {v12, v13, v0}, Landroid/content/pm/LauncherApps;->getShortcuts(Landroid/content/pm/LauncherApps$ShortcutQuery;Landroid/os/UserHandle;)Ljava/util/List;

    move-result-object v0

    .line 93
    if-eqz v0, :cond_5

    .line 91
    check-cast v0, Ljava/lang/Iterable;

    .line 93
    nop

    .local v0, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 209
    .local v14, "$i$f$firstOrNull":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_2
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_4

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    .local v16, "element$iv":Ljava/lang/Object;
    move-object/from16 v17, v16

    check-cast v17, Landroid/content/pm/ShortcutInfo;

    .local v17, "it":Landroid/content/pm/ShortcutInfo;
    const/16 v18, 0x0

    .line 93
    .local v18, "$i$a$-firstOrNull-ShortcutsKt$rememberShortcutIcon$1$info$1":I
    invoke-virtual/range {v17 .. v17}, Landroid/content/pm/ShortcutInfo;->getId()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v19, v0

    .end local v0    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .local v19, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    .line 209
    .end local v17    # "it":Landroid/content/pm/ShortcutInfo;
    .end local v18    # "$i$a$-firstOrNull-ShortcutsKt$rememberShortcutIcon$1$info$1":I
    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    move-object/from16 v0, v19

    goto :goto_2

    .line 210
    .end local v16    # "element$iv":Ljava/lang/Object;
    .end local v19    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .restart local v0    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    :cond_4
    move-object/from16 v19, v0

    .end local v0    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .restart local v19    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/16 v16, 0x0

    .end local v14    # "$i$f$firstOrNull":I
    .end local v19    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    :goto_3
    check-cast v16, Landroid/content/pm/ShortcutInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_4

    .line 91
    :cond_5
    const/16 v16, 0x0

    :goto_4
    move-object/from16 v11, v16

    .line 96
    .local v11, "info":Landroid/content/pm/ShortcutInfo;
    if-eqz v12, :cond_6

    if-eqz v11, :cond_6

    .line 97
    nop

    .line 98
    nop

    .line 99
    nop

    .line 100
    :try_start_1
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 98
    invoke-virtual {v12, v11, v0}, Landroid/content/pm/LauncherApps;->getShortcutIconDrawable(Landroid/content/pm/ShortcutInfo;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    .line 102
    :catchall_0
    move-exception v0

    const/4 v0, 0x0

    :goto_5
    goto :goto_6

    .line 104
    :cond_6
    const/4 v0, 0x0

    .line 96
    :goto_6
    nop

    .line 106
    .local v0, "d":Landroid/graphics/drawable/Drawable;
    if-eqz v0, :cond_7

    .line 108
    nop

    .line 109
    :try_start_2
    sget-object v14, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 107
    const/16 v15, 0x60

    invoke-static {v15, v15, v14}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v14

    const-string v15, "createBitmap(...)"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .local v14, "bmp":Landroid/graphics/Bitmap;
    new-instance v15, Landroid/graphics/Canvas;

    invoke-direct {v15, v14}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 112
    .local v15, "canvas":Landroid/graphics/Canvas;
    const/4 v1, 0x0

    const/16 v2, 0x60

    invoke-virtual {v0, v1, v1, v2, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 113
    invoke-virtual {v0, v15}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 114
    invoke-static {v14}, Landroidx/compose/ui/graphics/AndroidImageBitmap_androidKt;->asImageBitmap(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/ImageBitmap;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object v11, v1

    .end local v14    # "bmp":Landroid/graphics/Bitmap;
    .end local v15    # "canvas":Landroid/graphics/Canvas;
    goto :goto_7

    .line 116
    :cond_7
    const/4 v11, 0x0

    .end local v0    # "d":Landroid/graphics/drawable/Drawable;
    .end local v11    # "info":Landroid/content/pm/ShortcutInfo;
    .end local v12    # "la":Landroid/content/pm/LauncherApps;
    .end local v13    # "query":Landroid/content/pm/LauncherApps$ShortcutQuery;
    :goto_7
    goto :goto_8

    .line 118
    :catchall_1
    move-exception v0

    const/4 v11, 0x0

    :goto_8
    nop

    .line 208
    .end local v10    # "$i$a$-cache-ShortcutsKt$rememberShortcutIcon$1":I
    move-object v0, v11

    .line 211
    .local v0, "value$iv":Ljava/lang/Object;
    invoke-interface {v6, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 212
    nop

    .line 207
    .end local v0    # "value$iv":Ljava/lang/Object;
    :goto_9
    nop

    .line 206
    .end local v8    # "it$iv":Ljava/lang/Object;
    .end local v9    # "$i$a$-let-ComposerKt$cache$1$iv":I
    nop

    .line 80
    .end local v4    # "invalid$iv":Z
    .end local v6    # "$this$cache$iv":Landroidx/compose/runtime/Composer;
    .end local v7    # "$i$f$cache":I
    check-cast v0, Landroidx/compose/ui/graphics/ImageBitmap;

    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_8
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    return-object v0
.end method
