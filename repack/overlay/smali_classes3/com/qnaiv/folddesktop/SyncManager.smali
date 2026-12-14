.class public final Lcom/qnaiv/folddesktop/SyncManager;
.super Ljava/lang/Object;
.source "Sync.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qnaiv/folddesktop/SyncManager$GhResult;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sync.kt\ncom/qnaiv/folddesktop/SyncManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,908:1\n774#2:909\n865#2,2:910\n774#2:912\n865#2,2:913\n1053#2:915\n1863#2,2:916\n1053#2:918\n1863#2,2:919\n1053#2:921\n1557#2:922\n1628#2,3:923\n1053#2:927\n1863#2,2:935\n1863#2,2:944\n1246#2,2:948\n1053#2:950\n1249#2:951\n1#3:926\n381#4,7:928\n381#4,7:937\n462#4:946\n412#4:947\n*S KotlinDebug\n*F\n+ 1 Sync.kt\ncom/qnaiv/folddesktop/SyncManager\n*L\n293#1:909\n293#1:910,2\n294#1:912\n294#1:913,2\n482#1:915\n482#1:916,2\n508#1:918\n509#1:919,2\n540#1:921\n566#1:922\n566#1:923,3\n786#1:927\n837#1:935,2\n841#1:944,2\n849#1:948,2\n850#1:950\n849#1:951\n836#1:928,7\n840#1:937,7\n849#1:946\n849#1:947\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\u0008\u0003\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J&\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u0010\u001d\u001a\u00020\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0016\u0010!\u001a\u00020\u00182\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020$0#H\u0002J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\'H\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\u00182\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020,0#0\u0017H\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00100\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u00101\u001a\u00020*2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0002J \u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\u0008\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0010\u00104\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00105\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u00106\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0018H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010;\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00182\u0008\u0010<\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\tH\u0002J8\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u0018H\u0002J\u0010\u0010F\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006I"
    }
    d2 = {
        "Lcom/qnaiv/folddesktop/SyncManager;",
        "",
        "<init>",
        "()V",
        "PULL_INTERVAL_MS",
        "",
        "CHECK_INTERVAL_MS",
        "RESUME_THROTTLE_MS",
        "MAX_ATTEMPTS",
        "",
        "running",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "lastCheckMs",
        "lastCycleMs",
        "tick",
        "",
        "context",
        "Landroid/content/Context;",
        "onHomeShown",
        "syncNow",
        "manual",
        "",
        "launcherValues",
        "",
        "",
        "applyLauncherValues",
        "values",
        "buildLocal",
        "Lcom/qnaiv/folddesktop/Sections;",
        "canonTyped",
        "map",
        "canonSettings",
        "s",
        "canonSessions",
        "list",
        "",
        "Lcom/qnaiv/folddesktop/FocusSession;",
        "canonPomo",
        "p",
        "Lcom/qnaiv/folddesktop/PomoState;",
        "canonHabitRules",
        "o",
        "Lorg/json/JSONObject;",
        "canonDone",
        "Lcom/qnaiv/folddesktop/HabitDone;",
        "canonAll",
        "md5",
        "text",
        "localDirty",
        "encodeTyped",
        "decodeTyped",
        "buildPayload",
        "parsePayload",
        "ghUrl",
        "ghOpen",
        "Ljava/net/HttpURLConnection;",
        "method",
        "ghGet",
        "Lcom/qnaiv/folddesktop/SyncManager$GhResult;",
        "ghPut",
        "sha",
        "errorText",
        "code",
        "remoteWins",
        "lUpd",
        "lBy",
        "rUpd",
        "rBy",
        "lCanon",
        "rCanon",
        "refreshBridges",
        "cycle",
        "GhResult",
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

.field private static final CHECK_INTERVAL_MS:J = 0x2710L

.field public static final INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

.field private static final MAX_ATTEMPTS:I = 0x3

.field private static final PULL_INTERVAL_MS:J = 0x2bf20L

.field private static final RESUME_THROTTLE_MS:J = 0x7530L

.field private static volatile lastCheckMs:J

.field private static volatile lastCycleMs:J

.field private static final running:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public static synthetic $r8$lambda$LWIlp_usVaVeqGBK_e40tau6ni4(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone$lambda$8(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$P7omuAwxc3UhHscXYmnGuPoggyU(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions$lambda$6(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$TIpL0DOGEryq6iJXugMablAh4Iw(Landroid/content/Context;)V
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->syncNow$lambda$0(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic $r8$lambda$VAC4FBdfKnhyK_aY60aFctL3oHc(B)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->md5$lambda$10(B)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$c-0ITxvoEKQHxIaSjlmNMjvPKr0(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone$lambda$9(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$iiSiwlu78ZbHsgZnwOBIRugm8g0(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions$lambda$4(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$x2FQFJyFAs21T5l5_kVIkXVV_A4(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions$lambda$3(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$zkR_Mcdd-BXhgATbMCvh0AFKJgo(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone$lambda$7(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$zmFUa94a8YAh7GWYpBTSYH4k4TY(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 0

    invoke-static {p0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions$lambda$5(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;

    move-result-object p0

    return-object p0
.end method

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/qnaiv/folddesktop/SyncManager;

    invoke-direct {v0}, Lcom/qnaiv/folddesktop/SyncManager;-><init>()V

    sput-object v0, Lcom/qnaiv/folddesktop/SyncManager;->INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

    .line 205
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, Lcom/qnaiv/folddesktop/SyncManager;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/16 v0, 0x8

    sput v0, Lcom/qnaiv/folddesktop/SyncManager;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 199
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final applyLauncherValues(Landroid/content/Context;Ljava/util/Map;)V
    .locals 17
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "values"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 285
    nop

    .line 286
    nop

    .line 285
    const-string v0, "launcher"

    const/4 v1, 0x0

    move-object/from16 v2, p1

    invoke-virtual {v2, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 288
    .local v0, "s":Landroid/content/SharedPreferences;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 292
    .local v3, "e":Landroid/content/SharedPreferences$Editor;
    invoke-static {}, Lcom/qnaiv/folddesktop/SyncKt;->access$getSYNC_LAUNCHER_KEYS$p()Ljava/util/Set;

    move-result-object v4

    .line 293
    invoke-interface/range {p2 .. p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 909
    .local v6, "$i$f$filter":I
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination$iv$iv":Ljava/util/Collection;
    move-object v8, v5

    .local v8, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 910
    .local v9, "$i$f$filterTo":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_0
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    const/4 v12, 0x0

    const/4 v13, 0x2

    const-string v14, "tl_"

    if-eqz v11, :cond_1

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .local v11, "element$iv$iv":Ljava/lang/Object;
    move-object v15, v11

    check-cast v15, Ljava/lang/String;

    .local v15, "it":Ljava/lang/String;
    const/16 v16, 0x0

    .line 293
    .local v16, "$i$a$-filter-SyncManager$applyLauncherValues$managed$1":I
    invoke-static {v15, v14, v1, v13, v12}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v12

    .line 910
    .end local v15    # "it":Ljava/lang/String;
    .end local v16    # "$i$a$-filter-SyncManager$applyLauncherValues$managed$1":I
    if-eqz v12, :cond_0

    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 911
    .end local v11    # "element$iv$iv":Ljava/lang/Object;
    :cond_1
    nop

    .end local v7    # "destination$iv$iv":Ljava/util/Collection;
    .end local v8    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$filterTo":I
    check-cast v7, Ljava/util/List;

    .line 909
    nop

    .end local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filter":I
    check-cast v7, Ljava/lang/Iterable;

    .line 292
    invoke-static {v4, v7}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    .line 294
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .restart local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 912
    .restart local v6    # "$i$f$filter":I
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    check-cast v7, Ljava/util/Collection;

    .restart local v7    # "destination$iv$iv":Ljava/util/Collection;
    move-object v8, v5

    .restart local v8    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 913
    .restart local v9    # "$i$f$filterTo":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_2
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_3

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .restart local v11    # "element$iv$iv":Ljava/lang/Object;
    move-object v15, v11

    check-cast v15, Ljava/lang/String;

    .restart local v15    # "it":Ljava/lang/String;
    const/16 v16, 0x0

    .line 294
    .local v16, "$i$a$-filter-SyncManager$applyLauncherValues$managed$2":I
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v15, v14, v1, v13, v12}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v15

    .line 913
    .end local v15    # "it":Ljava/lang/String;
    .end local v16    # "$i$a$-filter-SyncManager$applyLauncherValues$managed$2":I
    if-eqz v15, :cond_2

    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 914
    .end local v11    # "element$iv$iv":Ljava/lang/Object;
    :cond_3
    nop

    .end local v7    # "destination$iv$iv":Ljava/util/Collection;
    .end local v8    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$filterTo":I
    move-object v1, v7

    check-cast v1, Ljava/util/List;

    .line 912
    nop

    .end local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filter":I
    check-cast v1, Ljava/lang/Iterable;

    .line 292
    invoke-static {v4, v1}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    .line 295
    .local v1, "managed":Ljava/util/Set;
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 296
    .local v5, "k":Ljava/lang/String;
    move-object/from16 v6, p2

    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 297
    .local v7, "v":Ljava/lang/Object;
    if-nez v7, :cond_5

    .line 298
    invoke-interface {v3, v5}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 299
    :cond_5
    nop

    .line 300
    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_6

    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    invoke-interface {v3, v5, v8}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 301
    :cond_6
    instance-of v8, v7, Ljava/lang/Boolean;

    if-eqz v8, :cond_7

    move-object v8, v7

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-interface {v3, v5, v8}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 302
    :cond_7
    instance-of v8, v7, Ljava/lang/Integer;

    if-eqz v8, :cond_8

    move-object v8, v7

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    invoke-interface {v3, v5, v8}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 303
    :cond_8
    instance-of v8, v7, Ljava/lang/Long;

    if-eqz v8, :cond_9

    move-object v8, v7

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    invoke-interface {v3, v5, v8, v9}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 304
    :cond_9
    instance-of v8, v7, Ljava/lang/Float;

    if-eqz v8, :cond_4

    move-object v8, v7

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-interface {v3, v5, v8}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    .line 307
    .end local v5    # "k":Ljava/lang/String;
    .end local v7    # "v":Ljava/lang/Object;
    :cond_a
    move-object/from16 v6, p2

    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 308
    return-void
.end method

.method private final buildLocal(Landroid/content/Context;)Lcom/qnaiv/folddesktop/Sections;
    .locals 20
    .param p1, "context"    # Landroid/content/Context;

    .line 311
    move-object/from16 v0, p1

    new-instance v1, Lcom/qnaiv/folddesktop/Sections;

    invoke-direct {v1}, Lcom/qnaiv/folddesktop/Sections;-><init>()V

    .line 312
    .local v1, "out":Lcom/qnaiv/folddesktop/Sections;
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/SyncManager;->launcherValues(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSettingsLauncher(Ljava/util/Map;)V

    .line 313
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/FocusStore;->syncSettingValues(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSettingsFocus(Ljava/util/Map;)V

    .line 314
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/SyncStore;->settingsUpdatedAt(Landroid/content/Context;)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lcom/qnaiv/folddesktop/Sections;->setSettingsUpd(J)V

    .line 315
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/SyncStore;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSettingsBy(Ljava/lang/String;)V

    .line 316
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/FocusStore;->loadSessions(Landroid/content/Context;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSessions(Ljava/util/List;)V

    .line 317
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 318
    .local v2, "phase":Ljava/lang/String;
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoOrigin(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 319
    .local v3, "origin":Ljava/lang/String;
    move-object v4, v3

    check-cast v4, Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-nez v4, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_1

    const-string v4, "idle"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    .line 322
    sget-object v4, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v4, v0}, Lcom/qnaiv/folddesktop/SyncStore;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v16, v3

    goto :goto_1

    .line 324
    :cond_1
    move-object/from16 v16, v3

    .end local v3    # "origin":Ljava/lang/String;
    .local v16, "origin":Ljava/lang/String;
    :goto_1
    new-instance v14, Lcom/qnaiv/folddesktop/PomoState;

    .line 325
    nop

    .line 326
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseEnd(Landroid/content/Context;)J

    move-result-wide v5

    .line 327
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseMin(Landroid/content/Context;)I

    move-result v7

    .line 328
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPausedMs(Landroid/content/Context;)J

    move-result-wide v8

    .line 329
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoStartMs(Landroid/content/Context;)J

    move-result-wide v10

    .line 330
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoRoundIdx(Landroid/content/Context;)I

    move-result v12

    .line 331
    nop

    .line 332
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v0}, Lcom/qnaiv/folddesktop/FocusStore;->pomoUpdatedAt(Landroid/content/Context;)J

    move-result-wide v17

    .line 324
    move-object v3, v14

    move-object v4, v2

    move-object/from16 v13, v16

    move-object/from16 v19, v2

    move-object v2, v14

    .end local v2    # "phase":Ljava/lang/String;
    .local v19, "phase":Ljava/lang/String;
    move-wide/from16 v14, v17

    invoke-direct/range {v3 .. v15}, Lcom/qnaiv/folddesktop/PomoState;-><init>(Ljava/lang/String;JIJJILjava/lang/String;J)V

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setPomo(Lcom/qnaiv/folddesktop/PomoState;)V

    .line 334
    sget-object v2, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/HabitStore;->exportRuleState(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setHabitRules(Lorg/json/JSONObject;)V

    .line 335
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/SyncStore;->habitUpdatedAt(Landroid/content/Context;)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lcom/qnaiv/folddesktop/Sections;->setHabitUpd(J)V

    .line 336
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/SyncStore;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setHabitBy(Ljava/lang/String;)V

    .line 337
    sget-object v2, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/HabitStore;->doneSnapshot(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setHabitDone(Ljava/util/Map;)V

    .line 338
    return-object v1
.end method

.method private final buildPayload(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;
    .locals 19
    .param p1, "s"    # Lcom/qnaiv/folddesktop/Sections;

    .line 473
    move-object/from16 v0, p0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 474
    .local v1, "root":Lorg/json/JSONObject;
    const-string v2, "v"

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 475
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 476
    .local v2, "st":Lorg/json/JSONObject;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v3

    const-string v5, "upd"

    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 477
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsBy()Ljava/lang/String;

    move-result-object v3

    const-string v4, "by"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 478
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsLauncher()Ljava/util/Map;

    move-result-object v3

    invoke-direct {v0, v3}, Lcom/qnaiv/folddesktop/SyncManager;->encodeTyped(Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v6, "launcher"

    invoke-virtual {v2, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 479
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsFocus()Ljava/util/Map;

    move-result-object v3

    invoke-direct {v0, v3}, Lcom/qnaiv/folddesktop/SyncManager;->encodeTyped(Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v6, "focus"

    invoke-virtual {v2, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 480
    const-string v3, "settings"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 481
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    .line 482
    .local v3, "rec":Lorg/json/JSONArray;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 915
    .local v7, "$i$f$sortedBy":I
    new-instance v8, Lcom/qnaiv/folddesktop/SyncManager$buildPayload$$inlined$sortedBy$1;

    invoke-direct {v8}, Lcom/qnaiv/folddesktop/SyncManager$buildPayload$$inlined$sortedBy$1;-><init>()V

    check-cast v8, Ljava/util/Comparator;

    invoke-static {v6, v8}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v6

    .end local v6    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$sortedBy":I
    check-cast v6, Ljava/lang/Iterable;

    .line 482
    nop

    .local v6, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 916
    .local v7, "$i$f$forEach":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element$iv":Ljava/lang/Object;
    move-object v10, v9

    check-cast v10, Lcom/qnaiv/folddesktop/FocusSession;

    .local v10, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v11, 0x0

    .line 483
    .local v11, "$i$a$-forEach-SyncManager$buildPayload$2":I
    nop

    .line 484
    new-instance v12, Lorg/json/JSONObject;

    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    const-string v13, "t"

    invoke-virtual {v10}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v14

    invoke-virtual {v12, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v12

    .line 485
    const-string v13, "m"

    invoke-virtual {v10}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v14

    invoke-virtual {v12, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v12

    const-string v13, "s"

    invoke-virtual {v10}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v14

    invoke-virtual {v12, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v12

    .line 483
    invoke-virtual {v3, v12}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 487
    nop

    .line 916
    .end local v10    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v11    # "$i$a$-forEach-SyncManager$buildPayload$2":I
    nop

    .end local v9    # "element$iv":Ljava/lang/Object;
    goto :goto_0

    .line 917
    :cond_0
    nop

    .line 488
    .end local v6    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$forEach":I
    const-string v6, "records"

    invoke-virtual {v1, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 489
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 490
    .local v6, "p":Lorg/json/JSONObject;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getPhase()Ljava/lang/String;

    move-result-object v7

    const-string v8, "phase"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 491
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getEnd()J

    move-result-wide v7

    const-string v9, "end"

    invoke-virtual {v6, v9, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 492
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getMin()I

    move-result v7

    const-string v8, "min"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 493
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getPaused()J

    move-result-wide v7

    const-string v9, "paused"

    invoke-virtual {v6, v9, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 494
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getStart()J

    move-result-wide v7

    const-string v9, "start"

    invoke-virtual {v6, v9, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 495
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getRound()I

    move-result v7

    const-string v8, "round"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 496
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getOrigin()Ljava/lang/String;

    move-result-object v7

    const-string v8, "origin"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 497
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v7

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/PomoState;->getUpd()J

    move-result-wide v7

    invoke-virtual {v6, v5, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 498
    const-string v7, "pomo"

    invoke-virtual {v1, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 499
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 500
    .local v7, "hr":Lorg/json/JSONObject;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v8

    invoke-virtual {v7, v5, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 501
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitBy()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 502
    const-string v4, "state"

    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v7, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 503
    const-string v4, "habitRules"

    invoke-virtual {v1, v4, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 504
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 505
    .local v4, "hd":Lorg/json/JSONObject;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 506
    .local v8, "date":Ljava/lang/String;
    new-instance v9, Lorg/json/JSONArray;

    invoke-direct {v9}, Lorg/json/JSONArray;-><init>()V

    .line 507
    .local v9, "arr":Lorg/json/JSONArray;
    invoke-virtual/range {p1 .. p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v10

    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    if-nez v10, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v10

    :cond_1
    check-cast v10, Ljava/lang/Iterable;

    .line 508
    nop

    .local v10, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 918
    .local v11, "$i$f$sortedBy":I
    new-instance v12, Lcom/qnaiv/folddesktop/SyncManager$buildPayload$$inlined$sortedBy$2;

    invoke-direct {v12}, Lcom/qnaiv/folddesktop/SyncManager$buildPayload$$inlined$sortedBy$2;-><init>()V

    check-cast v12, Ljava/util/Comparator;

    invoke-static {v10, v12}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v10

    .end local v10    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$sortedBy":I
    check-cast v10, Ljava/lang/Iterable;

    .line 509
    nop

    .local v10, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 919
    .local v11, "$i$f$forEach":I
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_2

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .local v13, "element$iv":Ljava/lang/Object;
    move-object v14, v13

    check-cast v14, Lcom/qnaiv/folddesktop/HabitDone;

    .local v14, "it":Lcom/qnaiv/folddesktop/HabitDone;
    const/4 v15, 0x0

    .line 510
    .local v15, "$i$a$-forEach-SyncManager$buildPayload$4":I
    nop

    .line 511
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v16, v2

    .end local v2    # "st":Lorg/json/JSONObject;
    .local v16, "st":Lorg/json/JSONObject;
    const-string v2, "e"

    move-object/from16 v17, v3

    .end local v3    # "rec":Lorg/json/JSONArray;
    .local v17, "rec":Lorg/json/JSONArray;
    invoke-virtual {v14}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 512
    const-string v2, "at"

    move-object/from16 v18, v5

    move-object v3, v6

    .end local v6    # "p":Lorg/json/JSONObject;
    .local v3, "p":Lorg/json/JSONObject;
    invoke-virtual {v14}, Lcom/qnaiv/folddesktop/HabitDone;->getAt()J

    move-result-wide v5

    invoke-virtual {v0, v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "via"

    invoke-virtual {v14}, Lcom/qnaiv/folddesktop/HabitDone;->getVia()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 510
    invoke-virtual {v9, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 514
    nop

    .line 919
    .end local v14    # "it":Lcom/qnaiv/folddesktop/HabitDone;
    .end local v15    # "$i$a$-forEach-SyncManager$buildPayload$4":I
    move-object/from16 v0, p0

    move-object v6, v3

    move-object/from16 v2, v16

    move-object/from16 v3, v17

    move-object/from16 v5, v18

    .end local v13    # "element$iv":Ljava/lang/Object;
    goto :goto_2

    .line 920
    .end local v16    # "st":Lorg/json/JSONObject;
    .end local v17    # "rec":Lorg/json/JSONArray;
    .restart local v2    # "st":Lorg/json/JSONObject;
    .local v3, "rec":Lorg/json/JSONArray;
    .restart local v6    # "p":Lorg/json/JSONObject;
    :cond_2
    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v5

    move-object v3, v6

    .line 515
    .end local v2    # "st":Lorg/json/JSONObject;
    .end local v6    # "p":Lorg/json/JSONObject;
    .end local v10    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$forEach":I
    .local v3, "p":Lorg/json/JSONObject;
    .restart local v16    # "st":Lorg/json/JSONObject;
    .restart local v17    # "rec":Lorg/json/JSONArray;
    invoke-virtual {v4, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v0, p0

    move-object/from16 v3, v17

    .end local v9    # "arr":Lorg/json/JSONArray;
    goto/16 :goto_1

    .line 517
    .end local v8    # "date":Ljava/lang/String;
    .end local v16    # "st":Lorg/json/JSONObject;
    .end local v17    # "rec":Lorg/json/JSONArray;
    .restart local v2    # "st":Lorg/json/JSONObject;
    .local v3, "rec":Lorg/json/JSONArray;
    .restart local v6    # "p":Lorg/json/JSONObject;
    :cond_3
    move-object/from16 v16, v2

    .end local v2    # "st":Lorg/json/JSONObject;
    .restart local v16    # "st":Lorg/json/JSONObject;
    const-string v0, "habitDone"

    invoke-virtual {v1, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 518
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final canonAll(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;
    .locals 10
    .param p1, "s"    # Lcom/qnaiv/folddesktop/Sections;

    .line 408
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v1

    .line 409
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions(Ljava/util/List;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v4

    invoke-direct {p0, v4}, Lcom/qnaiv/folddesktop/SyncManager;->canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;

    move-result-object v4

    .line 410
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v5

    invoke-direct {p0, v5}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v5

    .line 411
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v6

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v8

    invoke-direct {p0, v8}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v9, "\u00a7"

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final canonDone(Ljava/util/Map;)Ljava/lang/String;
    .locals 10
    .param p1, "map"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/HabitDone;",
            ">;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 393
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 394
    .local v0, "sb":Ljava/lang/StringBuilder;
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 395
    .local v2, "date":Ljava/lang/String;
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-nez v3, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    .line 396
    const/4 v4, 0x3

    new-array v4, v4, [Lkotlin/jvm/functions/Function1;

    new-instance v5, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda0;

    invoke-direct {v5}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda0;-><init>()V

    const/4 v6, 0x0

    aput-object v5, v4, v6

    new-instance v5, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda1;

    invoke-direct {v5}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda1;-><init>()V

    const/4 v6, 0x1

    aput-object v5, v4, v6

    new-instance v5, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda2;

    invoke-direct {v5}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda2;-><init>()V

    const/4 v6, 0x2

    aput-object v5, v4, v6

    invoke-static {v4}, Lkotlin/comparisons/ComparisonsKt;->compareBy([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;

    move-result-object v4

    .line 395
    invoke-static {v3, v4}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    .line 398
    .local v3, "entries":Ljava/util/List;
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/qnaiv/folddesktop/HabitDone;

    .line 399
    .local v5, "d":Lcom/qnaiv/folddesktop/HabitDone;
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const/16 v7, 0x7c

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v5}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    .line 400
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v5}, Lcom/qnaiv/folddesktop/HabitDone;->getAt()J

    move-result-wide v8

    invoke-virtual {v6, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v6

    .line 401
    invoke-virtual {v5}, Lcom/qnaiv/folddesktop/HabitDone;->getVia()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const/16 v7, 0xa

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 404
    .end local v2    # "date":Ljava/lang/String;
    .end local v3    # "entries":Ljava/util/List;
    .end local v5    # "d":Lcom/qnaiv/folddesktop/HabitDone;
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1
.end method

.method private static final canonDone$lambda$7(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 1
    .param p0, "it"    # Lcom/qnaiv/folddesktop/HabitDone;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private static final canonDone$lambda$8(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 2
    .param p0, "it"    # Lcom/qnaiv/folddesktop/HabitDone;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/HabitDone;->getAt()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private static final canonDone$lambda$9(Lcom/qnaiv/folddesktop/HabitDone;)Ljava/lang/Comparable;
    .locals 1
    .param p0, "it"    # Lcom/qnaiv/folddesktop/HabitDone;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/HabitDone;->getVia()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private final canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 4
    .param p1, "o"    # Lorg/json/JSONObject;

    .line 379
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 380
    .local v0, "sb":Ljava/lang/StringBuilder;
    const-string v1, "gateOn"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "1"

    goto :goto_0

    :cond_0
    const-string v1, "0"

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    const/4 v1, 0x4

    new-array v1, v1, [Ljava/lang/String;

    const-string v3, "exercises"

    aput-object v3, v1, v2

    const/4 v2, 0x1

    const-string v3, "rules"

    aput-object v3, v1, v2

    const/4 v2, 0x2

    const-string v3, "targetCats"

    aput-object v3, v1, v2

    const/4 v2, 0x3

    const-string v3, "appOverride"

    aput-object v3, v1, v2

    .line 381
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 384
    .local v2, "k":Ljava/lang/String;
    const/16 v3, 0x7c

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 385
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, "\u2205"

    goto :goto_2

    :cond_1
    const-string v3, ""

    invoke-virtual {p1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 387
    .end local v2    # "k":Ljava/lang/String;
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1
.end method

.method private final canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;
    .locals 10
    .param p1, "p"    # Lcom/qnaiv/folddesktop/PomoState;

    .line 374
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getPhase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getEnd()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getMin()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getPaused()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getStart()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 375
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getRound()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 374
    nop

    .line 375
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getOrigin()Ljava/lang/String;

    move-result-object v6

    .line 374
    nop

    .line 375
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/PomoState;->getUpd()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    move-result-object v0

    .line 374
    nop

    .line 373
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    .line 376
    const-string v0, "|"

    move-object v2, v0

    check-cast v2, Ljava/lang/CharSequence;

    const/16 v8, 0x3e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final canonSessions(Ljava/util/List;)Ljava/lang/String;
    .locals 10
    .param p1, "list"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/FocusSession;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 366
    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    .line 367
    const/4 v1, 0x3

    new-array v1, v1, [Lkotlin/jvm/functions/Function1;

    new-instance v2, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda5;

    invoke-direct {v2}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda5;-><init>()V

    const/4 v3, 0x0

    aput-object v2, v1, v3

    new-instance v2, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda6;

    invoke-direct {v2}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda6;-><init>()V

    const/4 v3, 0x1

    aput-object v2, v1, v3

    new-instance v2, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda7;

    invoke-direct {v2}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda7;-><init>()V

    const/4 v3, 0x2

    aput-object v2, v1, v3

    invoke-static {v1}, Lkotlin/comparisons/ComparisonsKt;->compareBy([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;

    move-result-object v1

    .line 366
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    .line 368
    const-string v0, "\n"

    move-object v2, v0

    check-cast v2, Ljava/lang/CharSequence;

    new-instance v7, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda8;

    invoke-direct {v7}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda8;-><init>()V

    const/16 v8, 0x1e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 370
    return-object v0
.end method

.method private static final canonSessions$lambda$3(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 2
    .param p0, "it"    # Lcom/qnaiv/folddesktop/FocusSession;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 367
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private static final canonSessions$lambda$4(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 1
    .param p0, "it"    # Lcom/qnaiv/folddesktop/FocusSession;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 367
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private static final canonSessions$lambda$5(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/Comparable;
    .locals 1
    .param p0, "it"    # Lcom/qnaiv/folddesktop/FocusSession;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 367
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0
.end method

.method private static final canonSessions$lambda$6(Lcom/qnaiv/folddesktop/FocusSession;)Ljava/lang/CharSequence;
    .locals 5
    .param p0, "it"    # Lcom/qnaiv/folddesktop/FocusSession;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v0

    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v2

    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    return-object v0
.end method

.method private final canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;
    .locals 3
    .param p1, "s"    # Lcom/qnaiv/folddesktop/Sections;

    .line 362
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsLauncher()Ljava/util/Map;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonTyped(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    .line 363
    invoke-virtual {p1}, Lcom/qnaiv/folddesktop/Sections;->getSettingsFocus()Ljava/util/Map;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonTyped(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "\u00a7"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final canonTyped(Ljava/util/Map;)Ljava/lang/String;
    .locals 7
    .param p1, "map"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 344
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 345
    .local v0, "sb":Ljava/lang/StringBuilder;
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 346
    .local v2, "k":Ljava/lang/String;
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 347
    .local v3, "v":Ljava/lang/Object;
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const/16 v5, 0x7c

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 348
    nop

    .line 349
    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_1

    const-string v4, "s|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 350
    :cond_1
    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_3

    const-string v4, "b|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_2

    const-string v5, "1"

    goto :goto_1

    :cond_2
    const-string v5, "0"

    :goto_1
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 351
    :cond_3
    instance-of v4, v3, Ljava/lang/Integer;

    if-eqz v4, :cond_4

    const-string v4, "i|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 352
    :cond_4
    instance-of v4, v3, Ljava/lang/Long;

    if-eqz v4, :cond_5

    const-string v4, "l|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 353
    :cond_5
    instance-of v4, v3, Ljava/lang/Float;

    if-eqz v4, :cond_6

    const-string v4, "f|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 354
    :cond_6
    const-string v4, "?|"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    :goto_2
    const/16 v4, 0xa

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .end local v3    # "v":Ljava/lang/Object;
    goto/16 :goto_0

    .line 358
    .end local v2    # "k":Ljava/lang/String;
    :cond_7
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1
.end method

.method private final cycle(Landroid/content/Context;)V
    .locals 36
    .param p1, "context"    # Landroid/content/Context;

    .line 708
    move-object/from16 v10, p0

    move-object/from16 v14, p1

    const/4 v0, 0x0

    .line 709
    .local v0, "attempt":I
    :goto_0
    nop

    .line 710
    const/16 v25, 0x1

    add-int/lit8 v15, v0, 0x1

    .line 711
    .end local v0    # "attempt":I
    .local v15, "attempt":I
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/SyncManager;->ghGet(Landroid/content/Context;)Lcom/qnaiv/folddesktop/SyncManager$GhResult;

    move-result-object v26

    .line 712
    .local v26, "got":Lcom/qnaiv/folddesktop/SyncManager$GhResult;
    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getCode()I

    move-result v0

    const/16 v1, 0x194

    const/16 v13, 0xc8

    const/4 v12, 0x0

    if-eq v0, v13, :cond_0

    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getCode()I

    move-result v0

    if-eq v0, v1, :cond_0

    .line 713
    sget-object v0, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 714
    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getCode()I

    move-result v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->errorText(I)Ljava/lang/String;

    move-result-object v1

    .line 713
    invoke-virtual {v0, v14, v12, v1}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 716
    return-void

    .line 718
    :cond_0
    const/4 v2, 0x0

    .line 719
    .local v2, "remote":Lcom/qnaiv/folddesktop/Sections;
    const/4 v3, 0x0

    .line 720
    .local v3, "remoteCanon":Ljava/lang/String;
    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getCode()I

    move-result v0

    if-eq v0, v1, :cond_2

    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getText()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    .line 724
    :cond_1
    nop

    .line 725
    :try_start_0
    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v10, v0}, Lcom/qnaiv/folddesktop/SyncManager;->parsePayload(Ljava/lang/String;)Lcom/qnaiv/folddesktop/Sections;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 724
    nop

    .line 732
    .end local v2    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .local v0, "remote":Lcom/qnaiv/folddesktop/Sections;
    invoke-direct {v10, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonAll(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    move-object v11, v1

    .end local v3    # "remoteCanon":Ljava/lang/String;
    .local v1, "remoteCanon":Ljava/lang/String;
    goto :goto_2

    .line 726
    .end local v0    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .end local v1    # "remoteCanon":Ljava/lang/String;
    .restart local v2    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .restart local v3    # "remoteCanon":Ljava/lang/String;
    :catchall_0
    move-exception v0

    .line 727
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 728
    nop

    .line 727
    const-string v4, "\u540c\u671f\u30c7\u30fc\u30bf\u3092\u8aad\u3081\u307e\u305b\u3093\u3067\u3057\u305f"

    invoke-virtual {v1, v14, v12, v4}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 730
    return-void

    .line 721
    .end local v0    # "t":Ljava/lang/Throwable;
    :cond_2
    :goto_1
    new-instance v0, Lcom/qnaiv/folddesktop/Sections;

    invoke-direct {v0}, Lcom/qnaiv/folddesktop/Sections;-><init>()V

    .line 722
    .end local v2    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .local v0, "remote":Lcom/qnaiv/folddesktop/Sections;
    invoke-direct {v10, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonAll(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    move-object v11, v1

    .line 734
    .end local v3    # "remoteCanon":Ljava/lang/String;
    .local v11, "remoteCanon":Ljava/lang/String;
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    .line 735
    .local v8, "now":J
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/SyncManager;->buildLocal(Landroid/content/Context;)Lcom/qnaiv/folddesktop/Sections;

    move-result-object v7

    .line 736
    .local v7, "local":Lcom/qnaiv/folddesktop/Sections;
    const/16 v16, 0x0

    .line 737
    .local v16, "adoptedSettings":Z
    const/16 v27, 0x0

    .line 743
    .local v27, "adoptedHabit":Z
    invoke-direct {v10, v7}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 744
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v5, "settings"

    invoke-virtual {v2, v14, v5}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 743
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 746
    nop

    .line 747
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v1

    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    .line 746
    invoke-virtual {v7, v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSettingsUpd(J)V

    .line 748
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 749
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v2

    .line 748
    invoke-virtual {v1, v14, v2, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setSettingsUpdatedAt(Landroid/content/Context;J)V

    .line 752
    :cond_3
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 753
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v6, "habitRules"

    invoke-virtual {v2, v14, v6}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 752
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 755
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v1

    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    invoke-virtual {v7, v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setHabitUpd(J)V

    .line 756
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 757
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v2

    .line 756
    invoke-virtual {v1, v14, v2, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setHabitUpdatedAt(Landroid/content/Context;J)V

    .line 762
    :cond_4
    nop

    .line 763
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v2

    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/Sections;->getSettingsBy()Ljava/lang/String;

    move-result-object v4

    .line 764
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v17

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsBy()Ljava/lang/String;

    move-result-object v19

    .line 765
    invoke-direct {v10, v7}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v20

    invoke-direct {v10, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v21

    .line 762
    move-object/from16 v1, p0

    move-object/from16 v29, v5

    move-object/from16 v28, v6

    move-wide/from16 v5, v17

    move/from16 v17, v15

    move-object v15, v7

    .end local v7    # "local":Lcom/qnaiv/folddesktop/Sections;
    .local v15, "local":Lcom/qnaiv/folddesktop/Sections;
    .local v17, "attempt":I
    move-object/from16 v7, v19

    move-wide/from16 v30, v8

    .end local v8    # "now":J
    .local v30, "now":J
    move-object/from16 v8, v20

    move-object/from16 v9, v21

    invoke-direct/range {v1 .. v9}, Lcom/qnaiv/folddesktop/SyncManager;->remoteWins(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 768
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsLauncher()Ljava/util/Map;

    move-result-object v1

    invoke-direct {v10, v14, v1}, Lcom/qnaiv/folddesktop/SyncManager;->applyLauncherValues(Landroid/content/Context;Ljava/util/Map;)V

    .line 769
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 770
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsFocus()Ljava/util/Map;

    move-result-object v2

    .line 769
    invoke-virtual {v1, v14, v2}, Lcom/qnaiv/folddesktop/FocusStore;->applySyncSettings(Landroid/content/Context;Ljava/util/Map;)V

    .line 772
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsLauncher()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v15, v1}, Lcom/qnaiv/folddesktop/Sections;->setSettingsLauncher(Ljava/util/Map;)V

    .line 773
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsFocus()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v15, v1}, Lcom/qnaiv/folddesktop/Sections;->setSettingsFocus(Ljava/util/Map;)V

    .line 774
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v1

    invoke-virtual {v15, v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setSettingsUpd(J)V

    .line 775
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsBy()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v15, v1}, Lcom/qnaiv/folddesktop/Sections;->setSettingsBy(Ljava/lang/String;)V

    .line 776
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 777
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSettingsUpd()J

    move-result-wide v2

    .line 776
    invoke-virtual {v1, v14, v2, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setSettingsUpdatedAt(Landroid/content/Context;J)V

    .line 779
    const/16 v16, 0x1

    move/from16 v32, v16

    goto :goto_3

    .line 762
    :cond_5
    move/from16 v32, v16

    .line 784
    .end local v16    # "adoptedSettings":Z
    .local v32, "adoptedSettings":Z
    :goto_3
    invoke-virtual {v15}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 785
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 786
    nop

    .local v1, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 927
    .local v2, "$i$f$sortedBy":I
    new-instance v3, Lcom/qnaiv/folddesktop/SyncManager$cycle$$inlined$sortedBy$1;

    invoke-direct {v3}, Lcom/qnaiv/folddesktop/SyncManager$cycle$$inlined$sortedBy$1;-><init>()V

    check-cast v3, Ljava/util/Comparator;

    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    .line 786
    .end local v1    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$sortedBy":I
    nop

    .line 784
    move-object v9, v1

    .line 787
    .local v9, "union":Ljava/util/List;
    invoke-direct {v10, v9}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v15}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions(Ljava/util/List;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    .line 788
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v14, v9}, Lcom/qnaiv/folddesktop/FocusStore;->replaceSessions(Landroid/content/Context;Ljava/util/List;)V

    .line 789
    invoke-virtual {v15, v9}, Lcom/qnaiv/folddesktop/Sections;->setSessions(Ljava/util/List;)V

    goto :goto_4

    .line 791
    :cond_6
    invoke-virtual {v15, v9}, Lcom/qnaiv/folddesktop/Sections;->setSessions(Ljava/util/List;)V

    .line 797
    :goto_4
    nop

    .line 798
    invoke-virtual {v15}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getUpd()J

    move-result-wide v2

    invoke-virtual {v15}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getOrigin()Ljava/lang/String;

    move-result-object v4

    .line 799
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getUpd()J

    move-result-wide v5

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getOrigin()Ljava/lang/String;

    move-result-object v7

    .line 800
    invoke-virtual {v15}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;

    move-result-object v16

    .line 797
    move-object/from16 v1, p0

    move-object/from16 v33, v9

    .end local v9    # "union":Ljava/util/List;
    .local v33, "union":Ljava/util/List;
    move-object/from16 v9, v16

    invoke-direct/range {v1 .. v9}, Lcom/qnaiv/folddesktop/SyncManager;->remoteWins(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 803
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    .line 804
    .local v1, "rp":Lcom/qnaiv/folddesktop/PomoState;
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 805
    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getPhase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getEnd()J

    move-result-wide v4

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getMin()I

    move-result v16

    .line 806
    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getPaused()J

    move-result-wide v6

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getStart()J

    move-result-wide v19

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getRound()I

    move-result v21

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getOrigin()Ljava/lang/String;

    move-result-object v22

    .line 807
    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/PomoState;->getUpd()J

    move-result-wide v23

    .line 804
    move-object v9, v11

    .end local v11    # "remoteCanon":Ljava/lang/String;
    .local v9, "remoteCanon":Ljava/lang/String;
    move-object v11, v2

    move-object v8, v12

    move-object/from16 v12, p1

    move v2, v13

    move-object v13, v3

    move-object/from16 v35, v9

    move-object v3, v14

    move-object v9, v15

    move/from16 v34, v17

    .end local v15    # "local":Lcom/qnaiv/folddesktop/Sections;
    .end local v17    # "attempt":I
    .local v9, "local":Lcom/qnaiv/folddesktop/Sections;
    .local v34, "attempt":I
    .local v35, "remoteCanon":Ljava/lang/String;
    move-wide v14, v4

    move-wide/from16 v17, v6

    invoke-virtual/range {v11 .. v24}, Lcom/qnaiv/folddesktop/FocusStore;->applyRemotePomo(Landroid/content/Context;Ljava/lang/String;JIJJILjava/lang/String;J)V

    .line 809
    invoke-virtual {v9, v1}, Lcom/qnaiv/folddesktop/Sections;->setPomo(Lcom/qnaiv/folddesktop/PomoState;)V

    goto :goto_5

    .line 797
    .end local v1    # "rp":Lcom/qnaiv/folddesktop/PomoState;
    .end local v9    # "local":Lcom/qnaiv/folddesktop/Sections;
    .end local v34    # "attempt":I
    .end local v35    # "remoteCanon":Ljava/lang/String;
    .restart local v11    # "remoteCanon":Ljava/lang/String;
    .restart local v15    # "local":Lcom/qnaiv/folddesktop/Sections;
    .restart local v17    # "attempt":I
    :cond_7
    move-object/from16 v35, v11

    move-object v8, v12

    move v2, v13

    move-object v3, v14

    move-object v9, v15

    move/from16 v34, v17

    .line 813
    .end local v11    # "remoteCanon":Ljava/lang/String;
    .end local v15    # "local":Lcom/qnaiv/folddesktop/Sections;
    .end local v17    # "attempt":I
    .restart local v9    # "local":Lcom/qnaiv/folddesktop/Sections;
    .restart local v34    # "attempt":I
    .restart local v35    # "remoteCanon":Ljava/lang/String;
    :goto_5
    nop

    .line 814
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v4

    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/Sections;->getHabitBy()Ljava/lang/String;

    move-result-object v6

    .line 815
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v11

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitBy()Ljava/lang/String;

    move-result-object v7

    .line 816
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v13

    .line 817
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v14

    .line 813
    move-object/from16 v1, p0

    move-object v15, v3

    move-wide v2, v4

    move-object v4, v6

    move-wide v5, v11

    move-object v11, v8

    move-object v8, v13

    move-object v12, v9

    move-object/from16 v13, v35

    .end local v9    # "local":Lcom/qnaiv/folddesktop/Sections;
    .end local v35    # "remoteCanon":Ljava/lang/String;
    .local v12, "local":Lcom/qnaiv/folddesktop/Sections;
    .local v13, "remoteCanon":Ljava/lang/String;
    move-object v9, v14

    invoke-direct/range {v1 .. v9}, Lcom/qnaiv/folddesktop/SyncManager;->remoteWins(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 820
    sget-object v1, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v1, v15, v2}, Lcom/qnaiv/folddesktop/HabitStore;->importRuleState(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 821
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v12, v1}, Lcom/qnaiv/folddesktop/Sections;->setHabitRules(Lorg/json/JSONObject;)V

    .line 822
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v1

    invoke-virtual {v12, v1, v2}, Lcom/qnaiv/folddesktop/Sections;->setHabitUpd(J)V

    .line 823
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitBy()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12, v1}, Lcom/qnaiv/folddesktop/Sections;->setHabitBy(Ljava/lang/String;)V

    .line 824
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 825
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitUpd()J

    move-result-wide v2

    .line 824
    invoke-virtual {v1, v15, v2, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setHabitUpdatedAt(Landroid/content/Context;J)V

    .line 827
    const/16 v27, 0x1

    .line 834
    :cond_8
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v1, Ljava/util/Map;

    .line 833
    nop

    .line 835
    .local v1, "mergedDone":Ljava/util/Map;
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .local v4, "date":Ljava/lang/String;
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 836
    .local v3, "dones":Ljava/util/List;
    move-object v5, v1

    .local v5, "$this$getOrPut$iv":Ljava/util/Map;
    const/4 v6, 0x0

    .line 928
    .local v6, "$i$f$getOrPut":I
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 929
    .local v7, "value$iv":Ljava/lang/Object;
    if-nez v7, :cond_9

    .line 930
    const/4 v8, 0x0

    .line 836
    .local v8, "$i$a$-getOrPut-SyncManager$cycle$m$1":I
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v9, Ljava/util/Map;

    .line 930
    .end local v8    # "$i$a$-getOrPut-SyncManager$cycle$m$1":I
    move-object v8, v9

    .line 931
    .local v8, "answer$iv":Ljava/lang/Object;
    invoke-interface {v5, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 932
    nop

    .end local v8    # "answer$iv":Ljava/lang/Object;
    goto :goto_7

    .line 934
    :cond_9
    move-object v8, v7

    .line 929
    :goto_7
    nop

    .line 836
    .end local v5    # "$this$getOrPut$iv":Ljava/util/Map;
    .end local v6    # "$i$f$getOrPut":I
    .end local v7    # "value$iv":Ljava/lang/Object;
    move-object v5, v8

    check-cast v5, Ljava/util/Map;

    .line 837
    .local v5, "m":Ljava/util/Map;
    move-object v6, v3

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 935
    .local v7, "$i$f$forEach":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_8
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_a

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element$iv":Ljava/lang/Object;
    move-object v14, v9

    check-cast v14, Lcom/qnaiv/folddesktop/HabitDone;

    .local v14, "it":Lcom/qnaiv/folddesktop/HabitDone;
    const/16 v16, 0x0

    .line 837
    .local v16, "$i$a$-forEach-SyncManager$cycle$1":I
    invoke-virtual {v14}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v5, v11, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 935
    .end local v14    # "it":Lcom/qnaiv/folddesktop/HabitDone;
    .end local v16    # "$i$a$-forEach-SyncManager$cycle$1":I
    const/4 v11, 0x0

    .end local v9    # "element$iv":Ljava/lang/Object;
    goto :goto_8

    .line 936
    :cond_a
    const/4 v11, 0x0

    .end local v3    # "dones":Ljava/util/List;
    .end local v4    # "date":Ljava/lang/String;
    .end local v5    # "m":Ljava/util/Map;
    .end local v6    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$forEach":I
    goto :goto_6

    .line 839
    :cond_b
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .restart local v4    # "date":Ljava/lang/String;
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 840
    .restart local v3    # "dones":Ljava/util/List;
    move-object v5, v1

    .local v5, "$this$getOrPut$iv":Ljava/util/Map;
    const/4 v6, 0x0

    .line 937
    .local v6, "$i$f$getOrPut":I
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 938
    .local v7, "value$iv":Ljava/lang/Object;
    if-nez v7, :cond_c

    .line 939
    const/4 v8, 0x0

    .line 840
    .local v8, "$i$a$-getOrPut-SyncManager$cycle$m$2":I
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v9, Ljava/util/Map;

    .line 939
    .end local v8    # "$i$a$-getOrPut-SyncManager$cycle$m$2":I
    move-object v8, v9

    .line 940
    .local v8, "answer$iv":Ljava/lang/Object;
    invoke-interface {v5, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 941
    nop

    .end local v8    # "answer$iv":Ljava/lang/Object;
    goto :goto_a

    .line 943
    :cond_c
    move-object v8, v7

    .line 938
    :goto_a
    nop

    .line 840
    .end local v5    # "$this$getOrPut$iv":Ljava/util/Map;
    .end local v6    # "$i$f$getOrPut":I
    .end local v7    # "value$iv":Ljava/lang/Object;
    move-object v5, v8

    check-cast v5, Ljava/util/Map;

    .line 841
    .local v5, "m":Ljava/util/Map;
    move-object v6, v3

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 944
    .local v7, "$i$f$forEach":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_f

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .restart local v9    # "element$iv":Ljava/lang/Object;
    move-object v11, v9

    check-cast v11, Lcom/qnaiv/folddesktop/HabitDone;

    .local v11, "d":Lcom/qnaiv/folddesktop/HabitDone;
    const/4 v14, 0x0

    .line 842
    .local v14, "$i$a$-forEach-SyncManager$cycle$2":I
    move-object/from16 v16, v0

    .end local v0    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .local v16, "remote":Lcom/qnaiv/folddesktop/Sections;
    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/qnaiv/folddesktop/HabitDone;

    .line 843
    .local v0, "cur":Lcom/qnaiv/folddesktop/HabitDone;
    if-eqz v0, :cond_e

    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/HabitDone;->getAt()J

    move-result-wide v18

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/HabitDone;->getAt()J

    move-result-wide v20

    cmp-long v18, v18, v20

    if-lez v18, :cond_d

    goto :goto_c

    :cond_d
    move-object/from16 v18, v0

    goto :goto_d

    .line 844
    :cond_e
    :goto_c
    move-object/from16 v18, v0

    .end local v0    # "cur":Lcom/qnaiv/folddesktop/HabitDone;
    .local v18, "cur":Lcom/qnaiv/folddesktop/HabitDone;
    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/HabitDone;->getExerciseId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 846
    :goto_d
    nop

    .line 944
    .end local v11    # "d":Lcom/qnaiv/folddesktop/HabitDone;
    .end local v14    # "$i$a$-forEach-SyncManager$cycle$2":I
    .end local v18    # "cur":Lcom/qnaiv/folddesktop/HabitDone;
    move-object/from16 v0, v16

    .end local v9    # "element$iv":Ljava/lang/Object;
    goto :goto_b

    .line 945
    .end local v16    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .local v0, "remote":Lcom/qnaiv/folddesktop/Sections;
    :cond_f
    move-object/from16 v16, v0

    .end local v0    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .end local v3    # "dones":Ljava/util/List;
    .end local v4    # "date":Ljava/lang/String;
    .end local v5    # "m":Ljava/util/Map;
    .end local v6    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$forEach":I
    .restart local v16    # "remote":Lcom/qnaiv/folddesktop/Sections;
    goto :goto_9

    .line 849
    .end local v16    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .restart local v0    # "remote":Lcom/qnaiv/folddesktop/Sections;
    :cond_10
    move-object/from16 v16, v0

    .end local v0    # "remote":Lcom/qnaiv/folddesktop/Sections;
    .restart local v16    # "remote":Lcom/qnaiv/folddesktop/Sections;
    move-object v0, v1

    .local v0, "$this$mapValues$iv":Ljava/util/Map;
    const/4 v2, 0x0

    .line 946
    .local v2, "$i$f$mapValues":I
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v4

    invoke-static {v4}, Lkotlin/collections/MapsKt;->mapCapacity(I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    check-cast v3, Ljava/util/Map;

    .local v3, "destination$iv$iv":Ljava/util/Map;
    move-object v4, v0

    .local v4, "$this$mapValuesTo$iv$iv":Ljava/util/Map;
    const/4 v5, 0x0

    .line 947
    .local v5, "$i$f$mapValuesTo":I
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$associateByTo$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 948
    .local v7, "$i$f$associateByTo":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_11

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 949
    .local v9, "element$iv$iv$iv":Ljava/lang/Object;
    move-object v11, v9

    check-cast v11, Ljava/util/Map$Entry;

    .local v11, "it$iv$iv":Ljava/util/Map$Entry;
    const/4 v14, 0x0

    .line 947
    .local v14, "$i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv":I
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v11

    .line 949
    .end local v11    # "it$iv$iv":Ljava/util/Map$Entry;
    .end local v14    # "$i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv":I
    move-object v14, v9

    check-cast v14, Ljava/util/Map$Entry;

    const/16 v18, 0x0

    .line 849
    .local v18, "$i$a$-mapValues-SyncManager$cycle$doneMap$1":I
    invoke-interface {v14}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/util/Map;

    .line 850
    .local v14, "m":Ljava/util/Map;
    invoke-interface {v14}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v19

    move-object/from16 v20, v0

    .end local v0    # "$this$mapValues$iv":Ljava/util/Map;
    .local v20, "$this$mapValues$iv":Ljava/util/Map;
    move-object/from16 v0, v19

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/16 v19, 0x0

    .line 950
    .local v19, "$i$f$sortedBy":I
    new-instance v21, Lcom/qnaiv/folddesktop/SyncManager$cycle$lambda$30$$inlined$sortedBy$1;

    invoke-direct/range {v21 .. v21}, Lcom/qnaiv/folddesktop/SyncManager$cycle$lambda$30$$inlined$sortedBy$1;-><init>()V

    move-object/from16 v22, v1

    .end local v1    # "mergedDone":Ljava/util/Map;
    .local v22, "mergedDone":Ljava/util/Map;
    move-object/from16 v1, v21

    check-cast v1, Ljava/util/Comparator;

    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 850
    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v19    # "$i$f$sortedBy":I
    nop

    .line 949
    .end local v14    # "m":Ljava/util/Map;
    .end local v18    # "$i$a$-mapValues-SyncManager$cycle$doneMap$1":I
    invoke-interface {v3, v11, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, v20

    move-object/from16 v1, v22

    goto :goto_e

    .line 951
    .end local v9    # "element$iv$iv$iv":Ljava/lang/Object;
    .end local v20    # "$this$mapValues$iv":Ljava/util/Map;
    .end local v22    # "mergedDone":Ljava/util/Map;
    .local v0, "$this$mapValues$iv":Ljava/util/Map;
    .restart local v1    # "mergedDone":Ljava/util/Map;
    :cond_11
    move-object/from16 v20, v0

    move-object/from16 v22, v1

    .line 947
    .end local v0    # "$this$mapValues$iv":Ljava/util/Map;
    .end local v1    # "mergedDone":Ljava/util/Map;
    .end local v6    # "$this$associateByTo$iv$iv$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$associateByTo":I
    .restart local v20    # "$this$mapValues$iv":Ljava/util/Map;
    .restart local v22    # "mergedDone":Ljava/util/Map;
    nop

    .line 946
    .end local v3    # "destination$iv$iv":Ljava/util/Map;
    .end local v4    # "$this$mapValuesTo$iv$iv":Ljava/util/Map;
    .end local v5    # "$i$f$mapValuesTo":I
    nop

    .line 849
    .end local v2    # "$i$f$mapValues":I
    .end local v20    # "$this$mapValues$iv":Ljava/util/Map;
    nop

    .line 848
    move-object v0, v3

    .line 852
    .local v0, "doneMap":Ljava/util/Map;
    invoke-direct {v10, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    .line 853
    sget-object v1, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v1, v15, v0}, Lcom/qnaiv/folddesktop/HabitStore;->saveDoneMap(Landroid/content/Context;Ljava/util/Map;)V

    .line 855
    :cond_12
    invoke-virtual {v12, v0}, Lcom/qnaiv/folddesktop/Sections;->setHabitDone(Ljava/util/Map;)V

    .line 857
    if-eqz v32, :cond_13

    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/SyncManager;->refreshBridges(Landroid/content/Context;)V

    .line 858
    :cond_13
    if-nez v32, :cond_14

    if-eqz v27, :cond_15

    .line 859
    :cond_14
    sget-object v1, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v1, v15}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 864
    :cond_15
    invoke-direct {v10, v12}, Lcom/qnaiv/folddesktop/SyncManager;->canonAll(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    .line 865
    nop

    .line 866
    invoke-direct {v10, v12}, Lcom/qnaiv/folddesktop/SyncManager;->buildPayload(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {v26 .. v26}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;->getSha()Ljava/lang/String;

    move-result-object v2

    .line 865
    invoke-direct {v10, v15, v1, v2}, Lcom/qnaiv/folddesktop/SyncManager;->ghPut(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    .line 868
    .local v1, "code":I
    sparse-switch v1, :sswitch_data_0

    .line 877
    move/from16 v3, v34

    .end local v34    # "attempt":I
    .local v3, "attempt":I
    const/4 v2, 0x0

    const/16 v4, 0xc8

    if-gt v4, v1, :cond_17

    const/16 v4, 0x12c

    if-ge v1, v4, :cond_17

    goto :goto_f

    .line 871
    .end local v3    # "attempt":I
    .restart local v34    # "attempt":I
    :sswitch_0
    const/4 v2, 0x3

    move/from16 v3, v34

    .end local v34    # "attempt":I
    .restart local v3    # "attempt":I
    if-lt v3, v2, :cond_16

    .line 872
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 873
    nop

    .line 872
    const-string v4, "\u7af6\u5408\u304c\u7d9a\u3044\u3066\u3044\u307e\u3059"

    const/4 v5, 0x0

    invoke-virtual {v2, v15, v5, v4}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 875
    return-void

    .line 871
    :cond_16
    move v0, v3

    move-object v14, v15

    goto/16 :goto_0

    .line 877
    :cond_17
    move/from16 v25, v2

    :goto_f
    if-nez v25, :cond_19

    .line 878
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 879
    invoke-direct {v10, v1}, Lcom/qnaiv/folddesktop/SyncManager;->errorText(I)Ljava/lang/String;

    move-result-object v4

    .line 878
    const/4 v5, 0x0

    invoke-virtual {v2, v15, v5, v4}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 881
    return-void

    .line 864
    .end local v1    # "code":I
    .end local v3    # "attempt":I
    .restart local v34    # "attempt":I
    :cond_18
    move/from16 v3, v34

    .line 885
    .end local v34    # "attempt":I
    .restart local v3    # "attempt":I
    :cond_19
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 886
    invoke-direct {v10, v12}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 885
    move-object/from16 v4, v29

    invoke-virtual {v1, v15, v4, v2}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncedHash(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 888
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 889
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions(Ljava/util/List;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 888
    const-string v4, "records"

    invoke-virtual {v1, v15, v4, v2}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncedHash(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 891
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 892
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 891
    const-string v4, "pomo"

    invoke-virtual {v1, v15, v4, v2}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncedHash(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 894
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 895
    nop

    .line 896
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 894
    move-object/from16 v4, v28

    invoke-virtual {v1, v15, v4, v2}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncedHash(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 898
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 899
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 898
    const-string v4, "habitDone"

    invoke-virtual {v1, v15, v4, v2}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncedHash(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 901
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 902
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 901
    const/4 v4, 0x0

    invoke-virtual {v1, v15, v2, v4}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 904
    return-void

    :sswitch_data_0
    .sparse-switch
        0x199 -> :sswitch_0
        0x1a6 -> :sswitch_0
    .end sparse-switch
.end method

.method private final decodeTyped(Lorg/json/JSONObject;)Ljava/util/Map;
    .locals 9
    .param p1, "o"    # Lorg/json/JSONObject;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 454
    if-nez p1, :cond_0

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v0

    return-object v0

    .line 455
    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    .line 456
    .local v0, "out":Ljava/util/Map;
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    .line 457
    .local v1, "keys":Ljava/util/Iterator;
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    .line 458
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 459
    .local v2, "k":Ljava/lang/String;
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_0

    .line 460
    .local v3, "w":Lorg/json/JSONObject;
    :cond_1
    const-string v4, "t"

    const-string v5, ""

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v6

    const/4 v7, 0x0

    const-string v8, "v"

    sparse-switch v6, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v6, "s"

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_1

    .line 461
    :cond_2
    invoke-virtual {v3, v8, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    .line 460
    :sswitch_1
    const-string v5, "l"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_1

    .line 464
    :cond_3
    const-wide/16 v4, 0x0

    invoke-virtual {v3, v8, v4, v5}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    goto :goto_2

    .line 460
    :sswitch_2
    const-string v5, "i"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_1

    .line 463
    :cond_4
    invoke-virtual {v3, v8, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_2

    .line 460
    :sswitch_3
    const-string v5, "f"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    goto :goto_1

    .line 465
    :cond_5
    const-wide/16 v4, 0x0

    invoke-virtual {v3, v8, v4, v5}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    goto :goto_2

    .line 460
    :sswitch_4
    const-string v5, "b"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_1

    .line 462
    :cond_6
    invoke-virtual {v3, v8, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    goto :goto_2

    .line 466
    :cond_7
    :goto_1
    const/4 v4, 0x0

    .line 460
    :goto_2
    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 469
    .end local v2    # "k":Ljava/lang/String;
    .end local v3    # "w":Lorg/json/JSONObject;
    :cond_8
    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x62 -> :sswitch_4
        0x66 -> :sswitch_3
        0x69 -> :sswitch_2
        0x6c -> :sswitch_1
        0x73 -> :sswitch_0
    .end sparse-switch
.end method

.method private final encodeTyped(Ljava/util/Map;)Lorg/json/JSONObject;
    .locals 9
    .param p1, "map"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lorg/json/JSONObject;"
        }
    .end annotation

    .line 436
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 437
    .local v0, "o":Lorg/json/JSONObject;
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 438
    .local v2, "k":Ljava/lang/String;
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 439
    .local v3, "v":Ljava/lang/Object;
    :cond_0
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 440
    .local v4, "w":Lorg/json/JSONObject;
    nop

    .line 441
    instance-of v5, v3, Ljava/lang/String;

    const-string v6, "v"

    const-string v7, "t"

    if-eqz v5, :cond_1

    const-string v5, "s"

    invoke-virtual {v4, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v4, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    .line 442
    :cond_1
    instance-of v5, v3, Ljava/lang/Boolean;

    if-eqz v5, :cond_2

    const-string v5, "b"

    invoke-virtual {v4, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object v5, v3

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    goto :goto_1

    .line 443
    :cond_2
    instance-of v5, v3, Ljava/lang/Integer;

    if-eqz v5, :cond_3

    const-string v5, "i"

    invoke-virtual {v4, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    goto :goto_1

    .line 444
    :cond_3
    instance-of v5, v3, Ljava/lang/Long;

    if-eqz v5, :cond_4

    const-string v5, "l"

    invoke-virtual {v4, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    invoke-virtual {v4, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    goto :goto_1

    .line 445
    :cond_4
    instance-of v5, v3, Ljava/lang/Float;

    if-eqz v5, :cond_5

    const-string v5, "f"

    invoke-virtual {v4, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object v5, v3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    float-to-double v7, v5

    invoke-virtual {v4, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 448
    :goto_1
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .end local v3    # "v":Ljava/lang/Object;
    .end local v4    # "w":Lorg/json/JSONObject;
    goto :goto_0

    .line 446
    .restart local v3    # "v":Ljava/lang/Object;
    .restart local v4    # "w":Lorg/json/JSONObject;
    :cond_5
    goto :goto_0

    .line 450
    .end local v2    # "k":Ljava/lang/String;
    .end local v3    # "v":Ljava/lang/Object;
    .end local v4    # "w":Lorg/json/JSONObject;
    :cond_6
    return-object v0
.end method

.method private final errorText(I)Ljava/lang/String;
    .locals 2
    .param p1, "code"    # I

    .line 670
    sparse-switch p1, :sswitch_data_0

    .line 674
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\u540c\u671f\u30a8\u30e9\u30fc\uff08HTTP "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\uff09"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 673
    :sswitch_0
    const-string v0, "\u540c\u671f\u30c7\u30fc\u30bf\u304c\u898b\u3064\u304b\u308a\u307e\u305b\u3093\uff08404\uff09"

    goto :goto_0

    .line 672
    :sswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\u8a8d\u8a3c\u30a8\u30e9\u30fc\uff08"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\uff09Google\u306b\u518d\u30ed\u30b0\u30a4\u30f3\u3057\u3066\u304f\u3060\u3055\u3044"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 671
    :sswitch_2
    const-string v0, "\u30cd\u30c3\u30c8\u30ef\u30fc\u30af\u30a8\u30e9\u30fc"

    .line 675
    :goto_0
    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x1 -> :sswitch_2
        0x191 -> :sswitch_1
        0x193 -> :sswitch_1
        0x194 -> :sswitch_0
    .end sparse-switch
.end method

.method private final ghGet(Landroid/content/Context;)Lcom/qnaiv/folddesktop/SyncManager$GhResult;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    invoke-static {p1}, Lcom/qnaiv/folddesktop/GoogleDriveSync;->fetch(Landroid/content/Context;)I

    move-result v0

    invoke-static {}, Lcom/qnaiv/folddesktop/GoogleDriveSync;->lastSha()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/qnaiv/folddesktop/GoogleDriveSync;->lastText()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/qnaiv/folddesktop/SyncManager$GhResult;

    invoke-direct {v3, v0, v1, v2}, Lcom/qnaiv/folddesktop/SyncManager$GhResult;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    return-object v3
.end method

.method private final ghOpen(Landroid/content/Context;Ljava/lang/String;)Ljava/net/HttpURLConnection;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "method"    # Ljava/lang/String;

    .line 592
    new-instance v0, Ljava/net/URL;

    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/SyncManager;->ghUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type java.net.HttpURLConnection"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 594
    .local v0, "conn":Ljava/net/HttpURLConnection;
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 595
    const/16 v1, 0x2710

    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 596
    const/16 v1, 0x7530

    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 597
    nop

    .line 598
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, p1}, Lcom/qnaiv/folddesktop/SyncStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Bearer "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 597
    const-string v2, "Authorization"

    invoke-virtual {v0, v2, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    nop

    .line 601
    nop

    .line 600
    const-string v1, "Accept"

    const-string v2, "application/vnd.github+json"

    invoke-virtual {v0, v1, v2}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 603
    nop

    .line 604
    nop

    .line 603
    const-string v1, "X-GitHub-Api-Version"

    const-string v2, "2022-11-28"

    invoke-virtual {v0, v1, v2}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 606
    const-string v1, "User-Agent"

    const-string v2, "FoldDesktop-Sync"

    invoke-virtual {v0, v1, v2}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 607
    return-object v0
.end method

.method private final ghPut(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "text"    # Ljava/lang/String;
    .param p3, "sha"    # Ljava/lang/String;

    invoke-static {p1, p2, p3}, Lcom/qnaiv/folddesktop/GoogleDriveSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method private final ghUrl(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    .line 587
    sget-object v0, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/SyncStore;->repo(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "https://api.github.com/repos/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/contents/sync.json"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final launcherValues(Landroid/content/Context;)Ljava/util/Map;
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 268
    nop

    .line 269
    nop

    .line 268
    const-string v0, "launcher"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 271
    .local v0, "s":Landroid/content/SharedPreferences;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v2

    .line 272
    .local v2, "all":Ljava/util/Map;
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v3, Ljava/util/Map;

    .line 273
    .local v3, "out":Ljava/util/Map;
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .local v6, "k":Ljava/lang/String;
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    .line 274
    .local v5, "v":Ljava/lang/Object;
    if-eqz v5, :cond_0

    .line 275
    invoke-static {}, Lcom/qnaiv/folddesktop/SyncKt;->access$getSYNC_LAUNCHER_KEYS$p()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-string v9, "tl_"

    invoke-static {v6, v9, v1, v7, v8}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 276
    :cond_1
    invoke-interface {v3, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 279
    .end local v5    # "v":Ljava/lang/Object;
    .end local v6    # "k":Ljava/lang/String;
    :cond_2
    return-object v3
.end method

.method private final localDirty(Landroid/content/Context;)Z
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    .line 420
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/SyncManager;->buildLocal(Landroid/content/Context;)Lcom/qnaiv/folddesktop/Sections;

    move-result-object v0

    .line 421
    .local v0, "local":Lcom/qnaiv/folddesktop/Sections;
    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/SyncManager;->canonSettings(Lcom/qnaiv/folddesktop/Sections;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 422
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v3, "settings"

    invoke-virtual {v2, p1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 421
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 423
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getSessions()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonSessions(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 424
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v3, "records"

    invoke-virtual {v2, p1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 423
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 425
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getPomo()Lcom/qnaiv/folddesktop/PomoState;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonPomo(Lcom/qnaiv/folddesktop/PomoState;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 426
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v3, "pomo"

    invoke-virtual {v2, p1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 425
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 427
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitRules()Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonHabitRules(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 428
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v3, "habitRules"

    invoke-virtual {v2, p1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 427
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 429
    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/Sections;->getHabitDone()Ljava/util/Map;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->canonDone(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/qnaiv/folddesktop/SyncManager;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 430
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    const-string v3, "habitDone"

    invoke-virtual {v2, p1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->syncedHash(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 429
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 421
    :goto_1
    return v1
.end method

.method private final md5(Ljava/lang/String;)Ljava/lang/String;
    .locals 12
    .param p1, "text"    # Ljava/lang/String;

    .line 414
    const-string v0, "MD5"

    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    .line 415
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const-string v2, "getBytes(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v3

    .line 414
    nop

    .line 416
    .local v3, "digest":[B
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-string v0, ""

    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    new-instance v9, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda3;

    invoke-direct {v9}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda3;-><init>()V

    const/16 v10, 0x1e

    const/4 v11, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v3 .. v11}, Lkotlin/collections/ArraysKt;->joinToString$default([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static final md5$lambda$10(B)Ljava/lang/CharSequence;
    .locals 2
    .param p0, "it"    # B

    .line 416
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v1, "%02x"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "format(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/CharSequence;

    return-object v0
.end method

.method private final parsePayload(Ljava/lang/String;)Lcom/qnaiv/folddesktop/Sections;
    .locals 31
    .param p1, "text"    # Ljava/lang/String;

    .line 522
    new-instance v0, Lcom/qnaiv/folddesktop/Sections;

    invoke-direct {v0}, Lcom/qnaiv/folddesktop/Sections;-><init>()V

    .line 523
    .local v0, "out":Lcom/qnaiv/folddesktop/Sections;
    new-instance v1, Lorg/json/JSONObject;

    move-object/from16 v2, p1

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 524
    .local v1, "root":Lorg/json/JSONObject;
    const-string v3, "settings"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "by"

    const-string v5, ""

    const-string v6, "upd"

    const-wide/16 v7, 0x0

    if-eqz v3, :cond_0

    .local v3, "st":Lorg/json/JSONObject;
    const/4 v9, 0x0

    .line 525
    .local v9, "$i$a$-let-SyncManager$parsePayload$1":I
    invoke-virtual {v3, v6, v7, v8}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v10

    invoke-virtual {v0, v10, v11}, Lcom/qnaiv/folddesktop/Sections;->setSettingsUpd(J)V

    .line 526
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0, v10}, Lcom/qnaiv/folddesktop/Sections;->setSettingsBy(Ljava/lang/String;)V

    .line 527
    nop

    .line 528
    sget-object v10, Lcom/qnaiv/folddesktop/SyncManager;->INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

    const-string v11, "launcher"

    invoke-virtual {v3, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v11

    invoke-direct {v10, v11}, Lcom/qnaiv/folddesktop/SyncManager;->decodeTyped(Lorg/json/JSONObject;)Ljava/util/Map;

    move-result-object v10

    .line 527
    invoke-virtual {v0, v10}, Lcom/qnaiv/folddesktop/Sections;->setSettingsLauncher(Ljava/util/Map;)V

    .line 529
    nop

    .line 530
    sget-object v10, Lcom/qnaiv/folddesktop/SyncManager;->INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

    const-string v11, "focus"

    invoke-virtual {v3, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v11

    invoke-direct {v10, v11}, Lcom/qnaiv/folddesktop/SyncManager;->decodeTyped(Lorg/json/JSONObject;)Ljava/util/Map;

    move-result-object v10

    .line 529
    invoke-virtual {v0, v10}, Lcom/qnaiv/folddesktop/Sections;->setSettingsFocus(Ljava/util/Map;)V

    .line 531
    nop

    .line 524
    .end local v3    # "st":Lorg/json/JSONObject;
    .end local v9    # "$i$a$-let-SyncManager$parsePayload$1":I
    nop

    .line 532
    :cond_0
    const-string v3, "records"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    if-eqz v3, :cond_2

    .local v3, "rec":Lorg/json/JSONArray;
    const/4 v9, 0x0

    .line 533
    .local v9, "$i$a$-let-SyncManager$parsePayload$2":I
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    check-cast v10, Ljava/util/List;

    .line 534
    .local v10, "list":Ljava/util/List;
    const/4 v11, 0x0

    .local v11, "i":I
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v12

    :goto_0
    if-ge v11, v12, :cond_1

    .line 535
    invoke-virtual {v3, v11}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v13

    .line 536
    .local v13, "o":Lorg/json/JSONObject;
    move-object v14, v10

    check-cast v14, Ljava/util/Collection;

    new-instance v15, Lcom/qnaiv/folddesktop/FocusSession;

    .line 537
    const-string v7, "t"

    invoke-virtual {v13, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v7

    const-string v2, "m"

    invoke-virtual {v13, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    move-object/from16 v18, v3

    .end local v3    # "rec":Lorg/json/JSONArray;
    .local v18, "rec":Lorg/json/JSONArray;
    const-string v3, "s"

    invoke-virtual {v13, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    .line 536
    invoke-direct {v15, v7, v8, v2, v3}, Lcom/qnaiv/folddesktop/FocusSession;-><init>(JII)V

    invoke-interface {v14, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 534
    .end local v13    # "o":Lorg/json/JSONObject;
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v2, p1

    move-object/from16 v3, v18

    const-wide/16 v7, 0x0

    goto :goto_0

    .end local v18    # "rec":Lorg/json/JSONArray;
    .restart local v3    # "rec":Lorg/json/JSONArray;
    :cond_1
    move-object/from16 v18, v3

    .line 540
    .end local v3    # "rec":Lorg/json/JSONArray;
    .end local v11    # "i":I
    .restart local v18    # "rec":Lorg/json/JSONArray;
    move-object v2, v10

    check-cast v2, Ljava/lang/Iterable;

    .local v2, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 921
    .local v3, "$i$f$sortedBy":I
    new-instance v7, Lcom/qnaiv/folddesktop/SyncManager$parsePayload$lambda$17$$inlined$sortedBy$1;

    invoke-direct {v7}, Lcom/qnaiv/folddesktop/SyncManager$parsePayload$lambda$17$$inlined$sortedBy$1;-><init>()V

    check-cast v7, Ljava/util/Comparator;

    invoke-static {v2, v7}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v2

    .line 540
    .end local v2    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$sortedBy":I
    invoke-virtual {v0, v2}, Lcom/qnaiv/folddesktop/Sections;->setSessions(Ljava/util/List;)V

    .line 541
    nop

    .line 532
    .end local v9    # "$i$a$-let-SyncManager$parsePayload$2":I
    .end local v10    # "list":Ljava/util/List;
    .end local v18    # "rec":Lorg/json/JSONArray;
    nop

    .line 542
    :cond_2
    const-string v2, "pomo"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const/4 v3, 0x0

    const-string v7, "optString(...)"

    if-eqz v2, :cond_3

    .local v2, "p":Lorg/json/JSONObject;
    const/4 v8, 0x0

    .line 543
    .local v8, "$i$a$-let-SyncManager$parsePayload$3":I
    new-instance v9, Lcom/qnaiv/folddesktop/PomoState;

    .line 544
    const-string v10, "phase"

    const-string v11, "idle"

    invoke-virtual {v2, v10, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    const-string v11, "end"

    const-wide/16 v12, 0x0

    invoke-virtual {v2, v11, v12, v13}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v20

    .line 546
    const-string v11, "min"

    invoke-virtual {v2, v11, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v22

    .line 547
    const-string v11, "paused"

    invoke-virtual {v2, v11, v12, v13}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v23

    .line 548
    const-string v11, "start"

    invoke-virtual {v2, v11, v12, v13}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v25

    .line 549
    const-string v11, "round"

    invoke-virtual {v2, v11, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v27

    .line 550
    const-string v11, "origin"

    invoke-virtual {v2, v11, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 551
    invoke-virtual {v2, v6, v12, v13}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v29

    .line 543
    move-object/from16 v18, v9

    move-object/from16 v19, v10

    move-object/from16 v28, v11

    invoke-direct/range {v18 .. v30}, Lcom/qnaiv/folddesktop/PomoState;-><init>(Ljava/lang/String;JIJJILjava/lang/String;J)V

    invoke-virtual {v0, v9}, Lcom/qnaiv/folddesktop/Sections;->setPomo(Lcom/qnaiv/folddesktop/PomoState;)V

    .line 553
    nop

    .line 542
    .end local v2    # "p":Lorg/json/JSONObject;
    .end local v8    # "$i$a$-let-SyncManager$parsePayload$3":I
    nop

    .line 554
    :cond_3
    const-string v2, "habitRules"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_5

    .local v2, "hr":Lorg/json/JSONObject;
    const/4 v8, 0x0

    .line 555
    .local v8, "$i$a$-let-SyncManager$parsePayload$4":I
    const-wide/16 v9, 0x0

    invoke-virtual {v2, v6, v9, v10}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v9

    invoke-virtual {v0, v9, v10}, Lcom/qnaiv/folddesktop/Sections;->setHabitUpd(J)V

    .line 556
    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/qnaiv/folddesktop/Sections;->setHabitBy(Ljava/lang/String;)V

    .line 557
    nop

    .line 558
    const-string v4, "state"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    if-nez v4, :cond_4

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 557
    :cond_4
    invoke-virtual {v0, v4}, Lcom/qnaiv/folddesktop/Sections;->setHabitRules(Lorg/json/JSONObject;)V

    .line 559
    nop

    .line 554
    .end local v2    # "hr":Lorg/json/JSONObject;
    .end local v8    # "$i$a$-let-SyncManager$parsePayload$4":I
    nop

    .line 560
    :cond_5
    const-string v2, "habitDone"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_8

    .local v2, "hd":Lorg/json/JSONObject;
    const/4 v4, 0x0

    .line 561
    .local v4, "$i$a$-let-SyncManager$parsePayload$5":I
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v5, Ljava/util/Map;

    .line 562
    .local v5, "map":Ljava/util/Map;
    invoke-virtual {v2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v6

    .line 563
    .local v6, "keys":Ljava/util/Iterator;
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    .line 564
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 565
    .local v8, "date":Ljava/lang/String;
    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v9

    .line 566
    .local v9, "arr":Lorg/json/JSONArray;
    invoke-virtual {v9}, Lorg/json/JSONArray;->length()I

    move-result v10

    invoke-static {v3, v10}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    .local v10, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 922
    .local v11, "$i$f$map":I
    new-instance v12, Ljava/util/ArrayList;

    const/16 v13, 0xa

    invoke-static {v10, v13}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v12, Ljava/util/Collection;

    .local v12, "destination$iv$iv":Ljava/util/Collection;
    move-object v13, v10

    .local v13, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 923
    .local v14, "$i$f$mapTo":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_2
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_6

    move-object/from16 v16, v15

    check-cast v16, Lkotlin/collections/IntIterator;

    invoke-virtual/range {v16 .. v16}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v16

    .line 924
    .local v16, "item$iv$iv":I
    move/from16 v17, v16

    .local v17, "it":I
    const/16 v18, 0x0

    .line 567
    .local v18, "$i$a$-map-SyncManager$parsePayload$5$1":I
    move/from16 v3, v17

    move-object/from16 v17, v1

    .end local v1    # "root":Lorg/json/JSONObject;
    .local v3, "it":I
    .local v17, "root":Lorg/json/JSONObject;
    invoke-virtual {v9, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v1

    .line 568
    .local v1, "d":Lorg/json/JSONObject;
    move-object/from16 v20, v2

    .end local v2    # "hd":Lorg/json/JSONObject;
    .local v20, "hd":Lorg/json/JSONObject;
    new-instance v2, Lcom/qnaiv/folddesktop/HabitDone;

    .line 569
    move/from16 v21, v3

    .end local v3    # "it":I
    .local v21, "it":I
    const-string v3, "e"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move/from16 v22, v4

    .end local v4    # "$i$a$-let-SyncManager$parsePayload$5":I
    .local v22, "$i$a$-let-SyncManager$parsePayload$5":I
    const-string v4, "getString(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "at"

    move-object/from16 v23, v9

    move-object/from16 v24, v10

    .end local v9    # "arr":Lorg/json/JSONArray;
    .end local v10    # "$this$map$iv":Ljava/lang/Iterable;
    .local v23, "arr":Lorg/json/JSONArray;
    .local v24, "$this$map$iv":Ljava/lang/Iterable;
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v9

    .line 570
    const-string v4, "via"

    move-object/from16 v25, v6

    .end local v6    # "keys":Ljava/util/Iterator;
    .local v25, "keys":Ljava/util/Iterator;
    const-string v6, "check"

    invoke-virtual {v1, v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 568
    invoke-direct {v2, v3, v9, v10, v4}, Lcom/qnaiv/folddesktop/HabitDone;-><init>(Ljava/lang/String;JLjava/lang/String;)V

    .line 571
    nop

    .line 924
    .end local v1    # "d":Lorg/json/JSONObject;
    .end local v18    # "$i$a$-map-SyncManager$parsePayload$5$1":I
    .end local v21    # "it":I
    invoke-interface {v12, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v17

    move-object/from16 v2, v20

    move/from16 v4, v22

    move-object/from16 v9, v23

    move-object/from16 v10, v24

    move-object/from16 v6, v25

    const/4 v3, 0x0

    goto :goto_2

    .line 925
    .end local v16    # "item$iv$iv":I
    .end local v17    # "root":Lorg/json/JSONObject;
    .end local v20    # "hd":Lorg/json/JSONObject;
    .end local v22    # "$i$a$-let-SyncManager$parsePayload$5":I
    .end local v23    # "arr":Lorg/json/JSONArray;
    .end local v24    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v25    # "keys":Ljava/util/Iterator;
    .local v1, "root":Lorg/json/JSONObject;
    .restart local v2    # "hd":Lorg/json/JSONObject;
    .restart local v4    # "$i$a$-let-SyncManager$parsePayload$5":I
    .restart local v6    # "keys":Ljava/util/Iterator;
    .restart local v9    # "arr":Lorg/json/JSONArray;
    .restart local v10    # "$this$map$iv":Ljava/lang/Iterable;
    :cond_6
    move-object/from16 v17, v1

    move-object/from16 v20, v2

    move/from16 v22, v4

    move-object/from16 v25, v6

    move-object/from16 v23, v9

    move-object/from16 v24, v10

    .end local v1    # "root":Lorg/json/JSONObject;
    .end local v2    # "hd":Lorg/json/JSONObject;
    .end local v4    # "$i$a$-let-SyncManager$parsePayload$5":I
    .end local v6    # "keys":Ljava/util/Iterator;
    .end local v9    # "arr":Lorg/json/JSONArray;
    .end local v10    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$mapTo":I
    .restart local v17    # "root":Lorg/json/JSONObject;
    .restart local v20    # "hd":Lorg/json/JSONObject;
    .restart local v22    # "$i$a$-let-SyncManager$parsePayload$5":I
    .restart local v23    # "arr":Lorg/json/JSONArray;
    .restart local v24    # "$this$map$iv":Ljava/lang/Iterable;
    .restart local v25    # "keys":Ljava/util/Iterator;
    move-object v1, v12

    check-cast v1, Ljava/util/List;

    .line 922
    nop

    .line 566
    .end local v11    # "$i$f$map":I
    .end local v24    # "$this$map$iv":Ljava/lang/Iterable;
    invoke-interface {v5, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v1, v17

    const/4 v3, 0x0

    goto/16 :goto_1

    .line 574
    .end local v8    # "date":Ljava/lang/String;
    .end local v17    # "root":Lorg/json/JSONObject;
    .end local v20    # "hd":Lorg/json/JSONObject;
    .end local v22    # "$i$a$-let-SyncManager$parsePayload$5":I
    .end local v23    # "arr":Lorg/json/JSONArray;
    .end local v25    # "keys":Ljava/util/Iterator;
    .restart local v1    # "root":Lorg/json/JSONObject;
    .restart local v2    # "hd":Lorg/json/JSONObject;
    .restart local v4    # "$i$a$-let-SyncManager$parsePayload$5":I
    .restart local v6    # "keys":Ljava/util/Iterator;
    :cond_7
    move-object/from16 v17, v1

    move-object/from16 v20, v2

    move/from16 v22, v4

    move-object/from16 v25, v6

    .end local v1    # "root":Lorg/json/JSONObject;
    .end local v2    # "hd":Lorg/json/JSONObject;
    .end local v4    # "$i$a$-let-SyncManager$parsePayload$5":I
    .end local v6    # "keys":Ljava/util/Iterator;
    .restart local v17    # "root":Lorg/json/JSONObject;
    .restart local v20    # "hd":Lorg/json/JSONObject;
    .restart local v22    # "$i$a$-let-SyncManager$parsePayload$5":I
    .restart local v25    # "keys":Ljava/util/Iterator;
    invoke-virtual {v0, v5}, Lcom/qnaiv/folddesktop/Sections;->setHabitDone(Ljava/util/Map;)V

    .line 575
    nop

    .end local v5    # "map":Ljava/util/Map;
    .end local v20    # "hd":Lorg/json/JSONObject;
    .end local v22    # "$i$a$-let-SyncManager$parsePayload$5":I
    .end local v25    # "keys":Ljava/util/Iterator;
    goto :goto_3

    .line 560
    .end local v17    # "root":Lorg/json/JSONObject;
    .restart local v1    # "root":Lorg/json/JSONObject;
    :cond_8
    move-object/from16 v17, v1

    .end local v1    # "root":Lorg/json/JSONObject;
    .restart local v17    # "root":Lorg/json/JSONObject;
    :goto_3
    nop

    .line 576
    return-object v0
.end method

.method private final refreshBridges(Landroid/content/Context;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    .line 693
    nop

    .line 694
    :try_start_0
    invoke-static {p1}, Lcom/qnaiv/folddesktop/ThemeKt;->loadColorTheme(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 695
    :catchall_0
    move-exception v0

    .line 696
    :goto_0
    nop

    .line 697
    :try_start_1
    sget-object v0, Lcom/qnaiv/folddesktop/HomeDisplay;->INSTANCE:Lcom/qnaiv/folddesktop/HomeDisplay;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/HomeDisplay;->reload(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    .line 698
    :catchall_1
    move-exception v0

    .line 699
    :goto_1
    nop

    .line 700
    :try_start_2
    sget-object v0, Lcom/qnaiv/folddesktop/IconStyle;->INSTANCE:Lcom/qnaiv/folddesktop/IconStyle;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/IconStyle;->reload(Landroid/content/Context;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    .line 701
    :catchall_2
    move-exception v0

    .line 702
    :goto_2
    nop

    .line 703
    :try_start_3
    sget-object v0, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/HabitStore;->reloadHomeFace(Landroid/content/Context;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_3

    .line 704
    :catchall_3
    move-exception v0

    .line 705
    :goto_3
    return-void
.end method

.method private final remoteWins(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3
    .param p1, "lUpd"    # J
    .param p3, "lBy"    # Ljava/lang/String;
    .param p4, "rUpd"    # J
    .param p6, "rBy"    # Ljava/lang/String;
    .param p7, "lCanon"    # Ljava/lang/String;
    .param p8, "rCanon"    # Ljava/lang/String;

    .line 687
    cmp-long v0, p4, p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    cmp-long v0, p4, p1

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    return v1

    .line 688
    :cond_1
    invoke-static {p7, p8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    return v2

    .line 689
    :cond_2
    invoke-virtual {p6, p3}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v0

    if-lez v0, :cond_3

    goto :goto_1

    :cond_3
    move v1, v2

    :goto_1
    return v1
.end method

.method public static synthetic syncNow$default(Lcom/qnaiv/folddesktop/SyncManager;Landroid/content/Context;ZILjava/lang/Object;)V
    .locals 0

    .line 237
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/qnaiv/folddesktop/SyncManager;->syncNow(Landroid/content/Context;Z)V

    return-void
.end method

.method private static final syncNow$lambda$0(Landroid/content/Context;)V
    .locals 5
    .param p0, "$ctx"    # Landroid/content/Context;

    .line 253
    nop

    .line 254
    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/qnaiv/folddesktop/SyncManager;->INSTANCE:Lcom/qnaiv/folddesktop/SyncManager;

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {v1, p0}, Lcom/qnaiv/folddesktop/SyncManager;->cycle(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 258
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sput-wide v1, Lcom/qnaiv/folddesktop/SyncManager;->lastCycleMs:J

    .line 259
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncing(Z)V

    .line 260
    sget-object v1, Lcom/qnaiv/folddesktop/SyncManager;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 261
    goto :goto_1

    .line 255
    :catchall_0
    move-exception v1

    .line 256
    .local v1, "t":Ljava/lang/Throwable;
    :try_start_1
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-string v3, "\u540c\u671f\u30a8\u30e9\u30fc"

    const/4 v4, 0x0

    invoke-virtual {v2, p0, v4, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .end local v1    # "t":Ljava/lang/Throwable;
    goto :goto_0

    .line 262
    :goto_1
    return-void

    .line 258
    :catchall_1
    move-exception v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sput-wide v2, Lcom/qnaiv/folddesktop/SyncManager;->lastCycleMs:J

    .line 259
    sget-object v2, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v2, v0}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncing(Z)V

    .line 260
    sget-object v2, Lcom/qnaiv/folddesktop/SyncManager;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    throw v1
.end method


# virtual methods
.method public final onHomeShown(Landroid/content/Context;)V
    .locals 5
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 229
    .local v0, "ctx":Landroid/content/Context;
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    .line 230
    :cond_0
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    .line 231
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sget-wide v3, Lcom/qnaiv/folddesktop/SyncManager;->lastCycleMs:J

    sub-long/2addr v1, v3

    .line 232
    const-wide/16 v3, 0x7530

    cmp-long v1, v1, v3

    .line 231
    if-gez v1, :cond_2

    .line 233
    return-void

    .line 234
    :cond_2
    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {p0, v0, v3, v1, v2}, Lcom/qnaiv/folddesktop/SyncManager;->syncNow$default(Lcom/qnaiv/folddesktop/SyncManager;Landroid/content/Context;ZILjava/lang/Object;)V

    .line 235
    return-void
.end method

.method public final syncNow(Landroid/content/Context;Z)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "manual"    # Z

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 239
    .local v0, "ctx":Landroid/content/Context;
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    .line 240
    :cond_0
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 241
    if-eqz p2, :cond_1

    .line 242
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->prime(Landroid/content/Context;)V

    .line 243
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    .line 244
    nop

    .line 243
    const/4 v2, 0x0

    const-string v3, "Google\u306b\u30ed\u30b0\u30a4\u30f3\u3057\u3066\u304f\u3060\u3055\u3044"

    invoke-virtual {v1, v0, v2, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setStatus(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V

    .line 247
    :cond_1
    return-void

    .line 249
    :cond_2
    sget-object v1, Lcom/qnaiv/folddesktop/SyncManager;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-nez v1, :cond_3

    return-void

    .line 250
    :cond_3
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->prime(Landroid/content/Context;)V

    .line 251
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v3}, Lcom/qnaiv/folddesktop/SyncStore;->setSyncing(Z)V

    .line 252
    new-instance v1, Ljava/lang/Thread;

    .line 262
    new-instance v2, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda4;

    invoke-direct {v2, v0}, Lcom/qnaiv/folddesktop/SyncManager$$ExternalSyntheticLambda4;-><init>(Landroid/content/Context;)V

    .line 252
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 262
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 263
    return-void
.end method

.method public final tick(Landroid/content/Context;)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 215
    .local v0, "ctx":Landroid/content/Context;
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    .line 216
    :cond_0
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v0}, Lcom/qnaiv/folddesktop/SyncStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    .line 217
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 218
    .local v1, "now":J
    sget-wide v3, Lcom/qnaiv/folddesktop/SyncManager;->lastCheckMs:J

    sub-long v3, v1, v3

    const-wide/16 v5, 0x2710

    cmp-long v3, v3, v5

    if-gez v3, :cond_2

    return-void

    .line 219
    :cond_2
    sput-wide v1, Lcom/qnaiv/folddesktop/SyncManager;->lastCheckMs:J

    .line 220
    sget-wide v3, Lcom/qnaiv/folddesktop/SyncManager;->lastCycleMs:J

    sub-long v3, v1, v3

    const-wide/32 v5, 0x2bf20

    cmp-long v3, v3, v5

    const/4 v4, 0x0

    if-ltz v3, :cond_3

    const/4 v3, 0x1

    goto :goto_0

    :cond_3
    move v3, v4

    .line 221
    .local v3, "due":Z
    :goto_0
    if-nez v3, :cond_4

    invoke-direct {p0, v0}, Lcom/qnaiv/folddesktop/SyncManager;->localDirty(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_5

    :cond_4
    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static {p0, v0, v4, v5, v6}, Lcom/qnaiv/folddesktop/SyncManager;->syncNow$default(Lcom/qnaiv/folddesktop/SyncManager;Landroid/content/Context;ZILjava/lang/Object;)V

    .line 222
    :cond_5
    return-void
.end method
