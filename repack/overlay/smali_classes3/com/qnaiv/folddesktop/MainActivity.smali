.class public final Lcom/qnaiv/folddesktop/MainActivity;
.super Landroidx/activity/ComponentActivity;
.source "MainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/qnaiv/folddesktop/MainActivity\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2986:1\n81#2:2987\n107#2,2:2988\n81#2:2990\n107#2,2:2991\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/qnaiv/folddesktop/MainActivity\n*L\n379#1:2987\n379#1:2988,2\n389#1:2990\n389#1:2991,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eJ\u0006\u0010\u0015\u001a\u00020\u000eJ\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0012\u0010\u0019\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0008\u0010\u001c\u001a\u00020\u000eH\u0014J\u0008\u0010\u001d\u001a\u00020\u000eH\u0014J\u0008\u0010\u001e\u001a\u00020\u000eH\u0014J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0006\u0010!\u001a\u00020\u000eR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR+\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u000c\u001a\u0004\u0008\u0011\u0010\u0008\"\u0004\u0008\u0012\u0010\n\u00a8\u0006\""
    }
    d2 = {
        "Lcom/qnaiv/folddesktop/MainActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "<set-?>",
        "",
        "showSettings",
        "getShowSettings",
        "()Z",
        "setShowSettings",
        "(Z)V",
        "showSettings$delegate",
        "Landroidx/compose/runtime/MutableState;",
        "openSettings",
        "",
        "closeSettings",
        "showFocusSettings",
        "getShowFocusSettings",
        "setShowFocusSettings",
        "showFocusSettings$delegate",
        "openFocusSettings",
        "closeFocusSettings",
        "onNewIntent",
        "intent",
        "Landroid/content/Intent;",
        "onCreate",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "onStart",
        "onStop",
        "onResume",
        "onWindowFocusChanged",
        "hasFocus",
        "hideStatusBar",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final showFocusSettings$delegate:Landroidx/compose/runtime/MutableState;

.field private final showSettings$delegate:Landroidx/compose/runtime/MutableState;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 378
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 379
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v3

    iput-object v3, p0, Lcom/qnaiv/folddesktop/MainActivity;->showSettings$delegate:Landroidx/compose/runtime/MutableState;

    .line 389
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v0

    iput-object v0, p0, Lcom/qnaiv/folddesktop/MainActivity;->showFocusSettings$delegate:Landroidx/compose/runtime/MutableState;

    .line 378
    return-void
.end method

.method public static final synthetic access$setShowFocusSettings(Lcom/qnaiv/folddesktop/MainActivity;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/qnaiv/folddesktop/MainActivity;
    .param p1, "<set-?>"    # Z

    .line 378
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/MainActivity;->setShowFocusSettings(Z)V

    return-void
.end method

.method private final setShowFocusSettings(Z)V
    .locals 4
    .param p1, "<set-?>"    # Z

    .line 389
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivity;->showFocusSettings$delegate:Landroidx/compose/runtime/MutableState;

    .local v0, "$this$setValue$iv":Landroidx/compose/runtime/MutableState;
    const/4 v1, 0x0

    .local v1, "property$iv":Lkotlin/reflect/KProperty;
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .local v2, "value$iv":Ljava/lang/Object;
    const/4 v3, 0x0

    .line 2991
    .local v3, "$i$f$setValue":I
    invoke-interface {v0, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 2992
    nop

    .line 389
    .end local v0    # "$this$setValue$iv":Landroidx/compose/runtime/MutableState;
    .end local v1    # "property$iv":Lkotlin/reflect/KProperty;
    .end local v2    # "value$iv":Ljava/lang/Object;
    .end local v3    # "$i$f$setValue":I
    return-void
.end method

.method private final setShowSettings(Z)V
    .locals 4
    .param p1, "<set-?>"    # Z

    .line 379
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivity;->showSettings$delegate:Landroidx/compose/runtime/MutableState;

    .local v0, "$this$setValue$iv":Landroidx/compose/runtime/MutableState;
    const/4 v1, 0x0

    .local v1, "property$iv":Lkotlin/reflect/KProperty;
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .local v2, "value$iv":Ljava/lang/Object;
    const/4 v3, 0x0

    .line 2988
    .local v3, "$i$f$setValue":I
    invoke-interface {v0, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 2989
    nop

    .line 379
    .end local v0    # "$this$setValue$iv":Landroidx/compose/runtime/MutableState;
    .end local v1    # "property$iv":Lkotlin/reflect/KProperty;
    .end local v2    # "value$iv":Ljava/lang/Object;
    .end local v3    # "$i$f$setValue":I
    return-void
.end method


# virtual methods
.method public final closeFocusSettings()V
    .locals 1

    .line 393
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/MainActivity;->setShowFocusSettings(Z)V

    return-void
.end method

.method public final closeSettings()V
    .locals 1

    .line 383
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/MainActivity;->setShowSettings(Z)V

    return-void
.end method

.method public final getShowFocusSettings()Z
    .locals 3

    .line 389
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivity;->showFocusSettings$delegate:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    .local v0, "$this$getValue$iv":Landroidx/compose/runtime/State;
    const/4 v1, 0x0

    .local v1, "property$iv":Lkotlin/reflect/KProperty;
    const/4 v2, 0x0

    .line 2990
    .local v2, "$i$f$getValue":I
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    .end local v0    # "$this$getValue$iv":Landroidx/compose/runtime/State;
    .end local v1    # "property$iv":Lkotlin/reflect/KProperty;
    .end local v2    # "$i$f$getValue":I
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 389
    return v0
.end method

.method public final getShowSettings()Z
    .locals 3

    .line 379
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivity;->showSettings$delegate:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    .local v0, "$this$getValue$iv":Landroidx/compose/runtime/State;
    const/4 v1, 0x0

    .local v1, "property$iv":Lkotlin/reflect/KProperty;
    const/4 v2, 0x0

    .line 2987
    .local v2, "$i$f$getValue":I
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    .end local v0    # "$this$getValue$iv":Landroidx/compose/runtime/State;
    .end local v1    # "property$iv":Lkotlin/reflect/KProperty;
    .end local v2    # "$i$f$getValue":I
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 379
    return v0
.end method

.method public final hideStatusBar()V
    .locals 9

    .line 638
    const-string v0, "paper_argb"

    .line 640
    :try_start_0
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v1, v2}, Landroidx/core/view/WindowCompat;->setDecorFitsSystemWindows(Landroid/view/Window;Z)V

    .line 641
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 642
    new-instance v3, Lcom/qnaiv/folddesktop/Prefs;

    move-object v4, p0

    check-cast v4, Landroid/content/Context;

    invoke-direct {v3, v4}, Lcom/qnaiv/folddesktop/Prefs;-><init>(Landroid/content/Context;)V

    const-wide v4, 0xfffbfaf6L

    invoke-virtual {v3, v0, v4, v5}, Lcom/qnaiv/folddesktop/Prefs;->getLong(Ljava/lang/String;J)J

    move-result-wide v6

    long-to-int v3, v6

    .line 641
    invoke-virtual {v1, v3}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 643
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 644
    nop

    .line 643
    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 645
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 646
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 647
    new-instance v7, Lcom/qnaiv/folddesktop/Prefs;

    move-object v8, p0

    check-cast v8, Landroid/content/Context;

    invoke-direct {v7, v8}, Lcom/qnaiv/folddesktop/Prefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {v7, v0, v4, v5}, Lcom/qnaiv/folddesktop/Prefs;->getLong(Ljava/lang/String;J)J

    move-result-wide v7

    long-to-int v7, v7

    .line 646
    invoke-direct {v6, v7}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    check-cast v6, Landroid/graphics/drawable/Drawable;

    .line 645
    invoke-virtual {v1, v6}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 650
    new-instance v1, Landroidx/core/view/WindowInsetsControllerCompat;

    .line 651
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v6

    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v7

    .line 650
    invoke-direct {v1, v6, v7}, Landroidx/core/view/WindowInsetsControllerCompat;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 653
    .local v1, "c":Landroidx/core/view/WindowInsetsControllerCompat;
    nop

    .line 654
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->statusBars()I

    move-result v6

    .line 653
    invoke-virtual {v1, v6}, Landroidx/core/view/WindowInsetsControllerCompat;->show(I)V

    .line 659
    nop

    .line 662
    nop

    .line 661
    new-instance v6, Lcom/qnaiv/folddesktop/Prefs;

    move-object v7, p0

    check-cast v7, Landroid/content/Context;

    invoke-direct {v6, v7}, Lcom/qnaiv/folddesktop/Prefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {v6, v0, v4, v5}, Lcom/qnaiv/folddesktop/Prefs;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    .line 662
    long-to-int v0, v4

    .line 660
    invoke-static {v0}, Landroidx/compose/ui/graphics/ColorKt;->Color(I)J

    move-result-wide v4

    .line 659
    invoke-static {v4, v5}, Lcom/qnaiv/folddesktop/ThemeKt;->colorIsDark-8_81llA(J)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    invoke-virtual {v1, v2}, Landroidx/core/view/WindowInsetsControllerCompat;->setAppearanceLightStatusBars(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v1    # "c":Landroidx/core/view/WindowInsetsControllerCompat;
    goto :goto_1

    .line 665
    :catchall_0
    move-exception v0

    .line 666
    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 417
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 418
    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/qnaiv/folddesktop/ThemeKt;->loadColorTheme(Landroid/content/Context;)V

    .line 419
    sget-object v0, Lcom/qnaiv/folddesktop/WidgetHostHolder;->INSTANCE:Lcom/qnaiv/folddesktop/WidgetHostHolder;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/WidgetHostHolder;->init(Landroid/content/Context;)V

    .line 420
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->hideStatusBar()V

    .line 421
    sget-object v0, Lcom/qnaiv/folddesktop/OverlayDockService;->Companion:Lcom/qnaiv/folddesktop/OverlayDockService$Companion;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/OverlayDockService$Companion;->startIfEnabled(Landroid/content/Context;)V

    .line 422
    sget-object v0, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 423
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const-string v3, "open_settings"

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-ne v0, v1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 424
    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/MainActivity;->setShowSettings(Z)V

    .line 426
    :cond_1
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v3, "open_focus_settings"

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-ne v0, v1, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    move v0, v2

    :goto_1
    if-eqz v0, :cond_3

    .line 427
    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/MainActivity;->setShowFocusSettings(Z)V

    .line 429
    :cond_3
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_4

    const-string v3, "open_pomo"

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-ne v0, v1, :cond_4

    move v0, v1

    goto :goto_2

    :cond_4
    move v0, v2

    :goto_2
    if-eqz v0, :cond_5

    .line 430
    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0, v2}, Lcom/qnaiv/folddesktop/FocusNav;->openPomo(I)V

    .line 432
    :cond_5
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_6

    const-string v2, "focus_block"

    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    .local v0, "it":Ljava/lang/String;
    const/4 v2, 0x0

    .line 433
    .local v2, "$i$a$-let-MainActivity$onCreate$1":I
    sget-object v3, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusNav;->setBlockKind(Ljava/lang/String;)V

    .line 434
    nop

    .line 432
    .end local v0    # "it":Ljava/lang/String;
    .end local v2    # "$i$a$-let-MainActivity$onCreate$1":I
    :cond_6
    nop

    .line 435
    move-object v0, p0

    check-cast v0, Landroidx/activity/ComponentActivity;

    new-instance v2, Lcom/qnaiv/folddesktop/MainActivity$onCreate$2;

    invoke-direct {v2, p0}, Lcom/qnaiv/folddesktop/MainActivity$onCreate$2;-><init>(Lcom/qnaiv/folddesktop/MainActivity;)V

    const v3, -0x557797b9

    invoke-static {v3, v1, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x0

    invoke-static {v0, v3, v2, v1, v3}, Landroidx/activity/compose/ComponentActivityKt;->setContent$default(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 539
    sget-object v0, Lcom/qnaiv/folddesktop/Updater;->INSTANCE:Lcom/qnaiv/folddesktop/Updater;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/Updater;->maybeCheck(Landroid/content/Context;)V

    .line 540
    return-void
.end method

.method protected onNewIntent(Landroid/content/Intent;)V
    .locals 3
    .param p1, "intent"    # Landroid/content/Intent;

    const-string v0, "intent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 397
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/MainActivity;->setIntent(Landroid/content/Intent;)V

    .line 398
    const-string v0, "open_settings"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    .line 399
    invoke-direct {p0, v2}, Lcom/qnaiv/folddesktop/MainActivity;->setShowSettings(Z)V

    .line 401
    :cond_0
    const-string v0, "open_focus_settings"

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 402
    invoke-direct {p0, v2}, Lcom/qnaiv/folddesktop/MainActivity;->setShowFocusSettings(Z)V

    .line 406
    :cond_1
    const-string v0, "open_pomo"

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 407
    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusNav;->openPomo(I)V

    .line 411
    :cond_2
    const-string v0, "focus_block"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    .local v0, "it":Ljava/lang/String;
    const/4 v1, 0x0

    .line 412
    .local v1, "$i$a$-let-MainActivity$onNewIntent$1":I
    sget-object v2, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/FocusNav;->setBlockKind(Ljava/lang/String;)V

    .line 413
    nop

    .line 411
    .end local v0    # "it":Ljava/lang/String;
    .end local v1    # "$i$a$-let-MainActivity$onNewIntent$1":I
    nop

    .line 414
    :cond_3
    return-void
.end method

.method protected onResume()V
    .locals 6

    const-string v0, "locBgAsked"

    const-string v1, "locAsked"

    .line 553
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onResume()V

    .line 557
    nop

    .line 558
    :try_start_0
    sget-object v2, Lcom/qnaiv/folddesktop/SyncManager;->INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

    move-object v3, p0

    check-cast v3, Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/qnaiv/folddesktop/SyncManager;->onHomeShown(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 559
    :catchall_0
    move-exception v2

    .line 563
    :goto_0
    nop

    .line 564
    :try_start_1
    sget-object v2, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v3, p0

    check-cast v3, Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/qnaiv/folddesktop/LocationLog;->hasPermission(Landroid/content/Context;)Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v2, :cond_0

    .line 565
    new-instance v2, Lcom/qnaiv/folddesktop/Prefs;

    move-object v5, p0

    check-cast v5, Landroid/content/Context;

    invoke-direct {v2, v5}, Lcom/qnaiv/folddesktop/Prefs;-><init>(Landroid/content/Context;)V

    .line 566
    .local v2, "p":Lcom/qnaiv/folddesktop/Prefs;
    invoke-virtual {v2, v1, v4}, Lcom/qnaiv/folddesktop/Prefs;->getBool(Ljava/lang/String;Z)Z

    move-result v5

    if-nez v5, :cond_0

    .line 567
    invoke-virtual {v2, v1, v3}, Lcom/qnaiv/folddesktop/Prefs;->putBool(Ljava/lang/String;Z)V

    .line 568
    nop

    .line 570
    new-array v1, v3, [Ljava/lang/String;

    .line 571
    const-string v5, "android.permission.ACCESS_COARSE_LOCATION"

    aput-object v5, v1, v4

    .line 570
    nop

    .line 573
    nop

    .line 568
    const/16 v5, 0x4b1

    invoke-virtual {p0, v1, v5}, Lcom/qnaiv/folddesktop/MainActivity;->requestPermissions([Ljava/lang/String;I)V

    .line 583
    .end local v2    # "p":Lcom/qnaiv/folddesktop/Prefs;
    :cond_0
    sget-object v1, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/LocationLog;->hasPermission(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 584
    sget-object v1, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/LocationLog;->hasBackgroundPermission(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 585
    nop

    .line 586
    nop

    .line 585
    nop

    .line 588
    new-instance v1, Lcom/qnaiv/folddesktop/Prefs;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/qnaiv/folddesktop/Prefs;-><init>(Landroid/content/Context;)V

    .line 589
    .local v1, "p2":Lcom/qnaiv/folddesktop/Prefs;
    invoke-virtual {v1, v0, v4}, Lcom/qnaiv/folddesktop/Prefs;->getBool(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_1

    .line 590
    invoke-virtual {v1, v0, v3}, Lcom/qnaiv/folddesktop/Prefs;->putBool(Ljava/lang/String;Z)V

    .line 591
    nop

    .line 593
    new-array v0, v3, [Ljava/lang/String;

    .line 594
    const-string v2, "android.permission.ACCESS_BACKGROUND_LOCATION"

    aput-object v2, v0, v4

    .line 593
    nop

    .line 596
    nop

    .line 591
    const/16 v2, 0x4b2

    invoke-virtual {p0, v0, v2}, Lcom/qnaiv/folddesktop/MainActivity;->requestPermissions([Ljava/lang/String;I)V

    .line 600
    .end local v1    # "p2":Lcom/qnaiv/folddesktop/Prefs;
    :cond_1
    sget-object v0, Lcom/qnaiv/folddesktop/WindowState;->INSTANCE:Lcom/qnaiv/folddesktop/WindowState;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/WindowState;->refresh(Landroid/content/Context;)V

    .line 601
    sget-object v0, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/LocationLog;->maybeSample(Landroid/content/Context;)V

    .line 602
    sget-object v0, Lcom/qnaiv/folddesktop/MediaPlayLog;->INSTANCE:Lcom/qnaiv/folddesktop/MediaPlayLog;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/MediaPlayLog;->sample(Landroid/content/Context;)V

    .line 605
    sget-object v0, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lcom/qnaiv/folddesktop/LocationLog;->ensureAlarmScheduled$default(Lcom/qnaiv/folddesktop/LocationLog;Landroid/content/Context;ZILjava/lang/Object;)V

    .line 608
    sget-object v0, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/LocationLog;->relabelOnce(Landroid/content/Context;)V

    .line 614
    sget-object v0, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 615
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->settlePomodoro(Landroid/content/Context;)V

    .line 616
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 617
    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 616
    invoke-virtual {v0, v1, v4, v5}, Lcom/qnaiv/folddesktop/FocusStore;->nightActive(Landroid/content/Context;J)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const-string v1, "night"

    if-eqz v0, :cond_2

    .line 620
    :try_start_2
    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusNav;->setBlockKind(Ljava/lang/String;)V

    goto :goto_1

    .line 621
    :cond_2
    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/FocusNav;->getBlockKind()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 622
    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0, v3}, Lcom/qnaiv/folddesktop/FocusNav;->setBlockKind(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    .line 624
    :catchall_1
    move-exception v0

    .line 625
    :cond_3
    :goto_1
    return-void
.end method

.method protected onStart()V
    .locals 1

    .line 543
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onStart()V

    .line 544
    sget-object v0, Lcom/qnaiv/folddesktop/WidgetHostHolder;->INSTANCE:Lcom/qnaiv/folddesktop/WidgetHostHolder;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/WidgetHostHolder;->start()V

    .line 545
    return-void
.end method

.method protected onStop()V
    .locals 1

    .line 548
    sget-object v0, Lcom/qnaiv/folddesktop/WidgetHostHolder;->INSTANCE:Lcom/qnaiv/folddesktop/WidgetHostHolder;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/WidgetHostHolder;->stop()V

    .line 549
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onStop()V

    .line 550
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0
    .param p1, "hasFocus"    # Z

    .line 628
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onWindowFocusChanged(Z)V

    .line 629
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/MainActivity;->hideStatusBar()V

    .line 630
    :cond_0
    return-void
.end method

.method public final openFocusSettings()V
    .locals 1

    .line 392
    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/MainActivity;->setShowFocusSettings(Z)V

    return-void
.end method

.method public final openSettings()V
    .locals 1

    .line 382
    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/MainActivity;->setShowSettings(Z)V

    return-void
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1
    .param p1, "event"    # Landroid/view/KeyEvent;

    invoke-static {p0, p1}, Lcom/qnaiv/folddesktop/QuickLauncherActivity;->handleHomeKeyEvent(Landroid/app/Activity;Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_super

    const/4 v0, 0x1

    return v0

    :cond_super
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    return v0
.end method
