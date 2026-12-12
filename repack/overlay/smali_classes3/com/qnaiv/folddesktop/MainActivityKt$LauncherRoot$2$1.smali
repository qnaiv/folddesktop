.class final Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MainActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qnaiv/folddesktop/MainActivityKt;->LauncherRoot(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/Composer;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2986:1\n774#2:2987\n865#2,2:2988\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1\n*L\n974#1:2987\n974#1:2988,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.qnaiv.folddesktop.MainActivityKt$LauncherRoot$2$1"
    f = "MainActivity.kt"
    i = {}
    l = {
        0x3c8,
        0x3cd
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $apps$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/AppEntry;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $dockPinned$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $overlayActive$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $overlayPref$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $pinned$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $prefs:Lcom/qnaiv/folddesktop/Prefs;

.field final synthetic $recentPkgs$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $shortcuts$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/WebShortcut;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $usageAccess$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/qnaiv/folddesktop/Prefs;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/qnaiv/folddesktop/Prefs;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/AppEntry;",
            ">;>;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/WebShortcut;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$prefs:Lcom/qnaiv/folddesktop/Prefs;

    iput-object p3, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$usageAccess$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayPref$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p5, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayActive$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p6, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$apps$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p7, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$recentPkgs$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p8, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$pinned$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p9, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$dockPinned$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p10, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$shortcuts$delegate:Landroidx/compose/runtime/MutableState;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p11}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v12, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    iget-object v2, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$prefs:Lcom/qnaiv/folddesktop/Prefs;

    iget-object v3, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$usageAccess$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayPref$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v5, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayActive$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v6, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$apps$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v7, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$recentPkgs$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v8, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$pinned$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v9, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$dockPinned$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v10, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$shortcuts$delegate:Landroidx/compose/runtime/MutableState;

    move-object v0, v12

    move-object v11, p2

    invoke-direct/range {v0 .. v11}, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;-><init>(Landroid/content/Context;Lcom/qnaiv/folddesktop/Prefs;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    check-cast v12, Lkotlin/coroutines/Continuation;

    return-object v12
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 956
    iget v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->label:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .local p1, "$result":Ljava/lang/Object;
    :pswitch_0
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->L$0:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/runtime/MutableState;

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v1, v0

    move-object v0, p1

    goto/16 :goto_2

    :pswitch_1
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroidx/compose/runtime/MutableState;

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v4, v1

    move-object v1, p1

    goto/16 :goto_1

    .end local p1    # "$result":Ljava/lang/Object;
    :pswitch_2
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 957
    .restart local p1    # "$result":Ljava/lang/Object;
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$usageAccess$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-static {v4}, Lcom/qnaiv/folddesktop/MainActivityKt;->hasUsageAccess(Landroid/content/Context;)Z

    move-result v4

    invoke-static {v1, v4}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$61(Landroidx/compose/runtime/MutableState;Z)V

    .line 961
    sget-object v1, Lcom/qnaiv/folddesktop/Updater;->INSTANCE:Lcom/qnaiv/folddesktop/Updater;

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-virtual {v1, v4}, Lcom/qnaiv/folddesktop/Updater;->maybeCheck(Landroid/content/Context;)V

    .line 963
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayPref$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$66(Landroidx/compose/runtime/MutableState;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-static {v1}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayActive$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$69(Landroidx/compose/runtime/MutableState;)Z

    move-result v1

    .line 966
    :cond_0
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayActive$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$overlayPref$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v4}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$66(Landroidx/compose/runtime/MutableState;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-static {v4}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v3

    goto :goto_0

    :cond_1
    move v4, v2

    :goto_0
    invoke-static {v1, v4}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$70(Landroidx/compose/runtime/MutableState;Z)V

    .line 967
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$apps$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$20(Landroidx/compose/runtime/MutableState;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/2addr v1, v3

    if-eqz v1, :cond_3

    .line 968
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$recentPkgs$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v4

    check-cast v4, Lkotlin/coroutines/CoroutineContext;

    new-instance v5, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1$1;

    iget-object v6, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    const/4 v7, 0x0

    invoke-direct {v5, v6, v7}, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1$1;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    check-cast v5, Lkotlin/jvm/functions/Function2;

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    iput-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->label:I

    invoke-static {v4, v5, v6}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_2

    .line 956
    return-object v0

    .line 968
    :cond_2
    move-object v13, v1

    move-object v1, p1

    move-object p1, v4

    move-object v4, v13

    .end local p1    # "$result":Ljava/lang/Object;
    .local v1, "$result":Ljava/lang/Object;
    :goto_1
    check-cast p1, Ljava/util/List;

    invoke-static {v4, p1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$58(Landroidx/compose/runtime/MutableState;Ljava/util/List;)V

    move-object p1, v1

    .line 972
    .end local v1    # "$result":Ljava/lang/Object;
    .restart local p1    # "$result":Ljava/lang/Object;
    :cond_3
    sget-object v1, Lcom/qnaiv/folddesktop/AppsCache;->INSTANCE:Lcom/qnaiv/folddesktop/AppsCache;

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/AppsCache;->getPackKey()Ljava/lang/String;

    move-result-object v1

    sget-object v4, Lcom/qnaiv/folddesktop/IconPack;->INSTANCE:Lcom/qnaiv/folddesktop/IconPack;

    iget-object v5, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/qnaiv/folddesktop/IconPack;->selectedPack(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    .line 973
    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$apps$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    move-object v5, p0

    check-cast v5, Lkotlin/coroutines/Continuation;

    iput-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->L$0:Ljava/lang/Object;

    const/4 v6, 0x2

    iput v6, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->label:I

    invoke-static {v4, v5}, Lcom/qnaiv/folddesktop/MainActivityKt;->loadApps(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_4

    .line 956
    return-object v0

    .line 973
    :cond_4
    move-object v0, p1

    move-object p1, v4

    .line 956
    .end local p1    # "$result":Ljava/lang/Object;
    .local v0, "$result":Ljava/lang/Object;
    :goto_2
    check-cast p1, Ljava/lang/Iterable;

    .line 974
    .local p1, "$this$filter$iv":Ljava/lang/Iterable;
    iget-object v4, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    const/4 v5, 0x0

    .line 2987
    .local v5, "$i$f$filter":I
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    check-cast v6, Ljava/util/Collection;

    .local v6, "destination$iv$iv":Ljava/util/Collection;
    .local p1, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2988
    .local v7, "$i$f$filterTo":I
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    .end local p1    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :cond_5
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    .local p1, "element$iv$iv":Ljava/lang/Object;
    move-object v9, p1

    check-cast v9, Lcom/qnaiv/folddesktop/AppEntry;

    .local v9, "it":Lcom/qnaiv/folddesktop/AppEntry;
    const/4 v10, 0x0

    .line 974
    .local v10, "$i$a$-filter-MainActivityKt$LauncherRoot$2$1$2":I
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/AppEntry;->getPkg()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_6

    move v9, v3

    goto :goto_4

    :cond_6
    move v9, v2

    .line 2988
    .end local v9    # "it":Lcom/qnaiv/folddesktop/AppEntry;
    .end local v10    # "$i$a$-filter-MainActivityKt$LauncherRoot$2$1$2":I
    :goto_4
    if-eqz v9, :cond_5

    invoke-interface {v6, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 2989
    .end local p1    # "element$iv$iv":Ljava/lang/Object;
    :cond_7
    nop

    .end local v6    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$i$f$filterTo":I
    move-object p1, v6

    check-cast p1, Ljava/util/List;

    .line 2987
    nop

    .line 973
    .end local v5    # "$i$f$filter":I
    invoke-static {v1, p1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$21(Landroidx/compose/runtime/MutableState;Ljava/util/List;)V

    move-object p1, v0

    .line 976
    .end local v0    # "$result":Ljava/lang/Object;
    .local p1, "$result":Ljava/lang/Object;
    :cond_8
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$pinned$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$prefs:Lcom/qnaiv/folddesktop/Prefs;

    const-string v2, "pinned"

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Prefs;->loadStringList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$37(Landroidx/compose/runtime/MutableState;Ljava/util/List;)V

    .line 977
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$dockPinned$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$prefs:Lcom/qnaiv/folddesktop/Prefs;

    const-string v2, "dock_pinned"

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Prefs;->loadStringList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$40(Landroidx/compose/runtime/MutableState;Ljava/util/List;)V

    .line 978
    iget-object v0, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$shortcuts$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v0}, Lcom/qnaiv/folddesktop/UninstallHelper;->setShortcutsState(Landroidx/compose/runtime/MutableState;)V

    iget-object v1, p0, Lcom/qnaiv/folddesktop/MainActivityKt$LauncherRoot$2$1;->$context:Landroid/content/Context;

    invoke-static {v1}, Lcom/qnaiv/folddesktop/ShortcutsKt;->loadPinnedShortcuts(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/qnaiv/folddesktop/MainActivityKt;->access$LauncherRoot$lambda$49(Landroidx/compose/runtime/MutableState;Ljava/util/List;)V

    .line 979
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
