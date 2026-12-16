.class public final Lcom/qnaiv/folddesktop/FocusGuardService;
.super Landroid/app/Service;
.source "Focus.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qnaiv/folddesktop/FocusGuardService$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focus.kt\ncom/qnaiv/folddesktop/FocusGuardService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2098:1\n1#2:2099\n295#3,2:2100\n295#3,2:2102\n*S KotlinDebug\n*F\n+ 1 Focus.kt\ncom/qnaiv/folddesktop/FocusGuardService\n*L\n1904#1:2100,2\n1933#1:2102,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0008\r*\u0001&\u0008\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0008\u0010\u001d\u001a\u00020\u001eH\u0016J\"\u0010\u001f\u001a\u00020 2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016J\u0008\u0010#\u001a\u00020\u001eH\u0016J\u0008\u0010$\u001a\u00020\u001eH\u0002J\u0008\u0010(\u001a\u00020\u001eH\u0002J \u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002J0\u0010.\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002J\'\u00101\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0002J*\u00109\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r06052\u0006\u0010*\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000bH\u0002J2\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b052\u0006\u0010*\u001a\u00020+2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\r062\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0018\u0010B\u001a\u00020\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010C\u001a\u00020\rH\u0002J \u0010D\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+2\u0006\u0010C\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010F\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\'R\"\u00104\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r06\u0018\u000105X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u00107\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 \u0018\u000105X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b05X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\r0<X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010@\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010<X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010<X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006I"
    }
    d2 = {
        "Lcom/qnaiv/folddesktop/FocusGuardService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "thread",
        "Landroid/os/HandlerThread;",
        "handler",
        "Landroid/os/Handler;",
        "running",
        "",
        "lastEventTs",
        "",
        "fgPkg",
        "",
        "fgSince",
        "lastBlockAt",
        "",
        "usageCachePkg",
        "usageCacheMs",
        "usageCacheAt",
        "curNightDate",
        "prevFgPkg",
        "breathSessionPkg",
        "poolFg",
        "poolAt",
        "onBind",
        "Landroid/os/IBinder;",
        "intent",
        "Landroid/content/Intent;",
        "onCreate",
        "",
        "onStartCommand",
        "",
        "flags",
        "startId",
        "onDestroy",
        "startForegroundNow",
        "poll",
        "com/qnaiv/folddesktop/FocusGuardService$poll$1",
        "Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;",
        "tick",
        "habitGateBlocks",
        "ctx",
        "Landroid/content/Context;",
        "fg",
        "now",
        "maybeBreath",
        "justArrived",
        "hasCap",
        "categoryCapExceeded",
        "(Landroid/content/Context;Ljava/lang/String;J)Ljava/lang/Integer;",
        "isScreenInteractive",
        "catGroupsCache",
        "",
        "",
        "catGroupsOverrides",
        "catGroupsAt",
        "categoryGroupsCached",
        "catUsageCache",
        "catUsageKey",
        "",
        "catUsageAt",
        "categoryUsageCached",
        "members",
        "settingsPkgsCache",
        "clockPkgsCache",
        "isAllowedAtNight",
        "pkg",
        "todayUsageCached",
        "pollForeground",
        "openBlock",
        "kind",
        "Companion",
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

.field private static final CHANNEL_ID:Ljava/lang/String; = "focus_guard"

.field public static final Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

.field private static final NOTIF_ID:I = 0x1131


# instance fields
.field private breathSessionPkg:Ljava/lang/String;

.field private catGroupsAt:J

.field private catGroupsCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private catGroupsOverrides:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private catUsageAt:J

.field private catUsageCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private catUsageKey:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private clockPkgsCache:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private curNightDate:Ljava/lang/String;

.field private fgPkg:Ljava/lang/String;

.field private fgSince:J

.field private handler:Landroid/os/Handler;

.field private final lastBlockAt:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private lastEventTs:J

.field private final poll:Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;

.field private poolAt:J

.field private poolFg:Ljava/lang/String;

.field private prevFgPkg:Ljava/lang/String;

.field private volatile running:Z

.field private settingsPkgsCache:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private thread:Landroid/os/HandlerThread;

.field private usageCacheAt:J

.field private usageCacheMs:J

.field private usageCachePkg:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/qnaiv/folddesktop/FocusGuardService;->$stable:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1618
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 1626
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastBlockAt:Ljava/util/Map;

    .line 1713
    new-instance v0, Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;

    invoke-direct {v0, p0}, Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;-><init>(Lcom/qnaiv/folddesktop/FocusGuardService;)V

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->poll:Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;

    .line 1974
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageCache:Ljava/util/Map;

    .line 1975
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageKey:Ljava/util/Set;

    .line 1618
    return-void
.end method

.method public static final synthetic access$getHandler$p(Lcom/qnaiv/folddesktop/FocusGuardService;)Landroid/os/Handler;
    .locals 1
    .param p0, "$this"    # Lcom/qnaiv/folddesktop/FocusGuardService;

    .line 1618
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->handler:Landroid/os/Handler;

    return-object v0
.end method

.method public static final synthetic access$getRunning$p(Lcom/qnaiv/folddesktop/FocusGuardService;)Z
    .locals 1
    .param p0, "$this"    # Lcom/qnaiv/folddesktop/FocusGuardService;

    .line 1618
    iget-boolean v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->running:Z

    return v0
.end method

.method public static final synthetic access$tick(Lcom/qnaiv/folddesktop/FocusGuardService;)V
    .locals 0
    .param p0, "$this"    # Lcom/qnaiv/folddesktop/FocusGuardService;

    .line 1618
    invoke-direct {p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->tick()V

    return-void
.end method

.method private final categoryCapExceeded(Landroid/content/Context;Ljava/lang/String;J)Ljava/lang/Integer;
    .locals 21
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "fg"    # Ljava/lang/String;
    .param p3, "now"    # J

    .line 1929
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v2, p3

    sget-object v4, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v4, v1}, Lcom/qnaiv/folddesktop/FocusStore;->catCaps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v4

    .line 1930
    .local v4, "catCaps":Ljava/util/Map;
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    return-object v6

    .line 1931
    :cond_0
    invoke-direct {v0, v1, v2, v3}, Lcom/qnaiv/folddesktop/FocusGuardService;->categoryGroupsCached(Landroid/content/Context;J)Ljava/util/Map;

    move-result-object v5

    .line 1932
    .local v5, "groups":Ljava/util/Map;
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    .line 1933
    nop

    .local v7, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 2102
    .local v8, "$i$f$firstOrNull":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .local v10, "element$iv":Ljava/lang/Object;
    move-object v11, v10

    check-cast v11, Ljava/util/Map$Entry;

    .local v11, "it":Ljava/util/Map$Entry;
    const/4 v12, 0x0

    .line 1933
    .local v12, "$i$a$-firstOrNull-FocusGuardService$categoryCapExceeded$cat$1":I
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/List;

    move-object/from16 v14, p2

    invoke-interface {v13, v14}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v11

    .line 2102
    .end local v11    # "it":Ljava/util/Map$Entry;
    .end local v12    # "$i$a$-firstOrNull-FocusGuardService$categoryCapExceeded$cat$1":I
    if-eqz v11, :cond_1

    goto :goto_0

    .line 2103
    .end local v10    # "element$iv":Ljava/lang/Object;
    :cond_2
    move-object/from16 v14, p2

    move-object v10, v6

    .line 1933
    .end local v7    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$firstOrNull":I
    :goto_0
    check-cast v10, Ljava/util/Map$Entry;

    if-eqz v10, :cond_8

    .line 1932
    nop

    .line 1933
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    .line 1932
    nop

    .line 1934
    .local v7, "cat":I
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v4, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    if-eqz v8, :cond_7

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    .line 1935
    .local v8, "cap":I
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v5, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    if-nez v9, :cond_3

    return-object v6

    .line 1936
    .local v9, "members":Ljava/util/List;
    :cond_3
    invoke-direct {v0, v1, v9, v2, v3}, Lcom/qnaiv/folddesktop/FocusGuardService;->categoryUsageCached(Landroid/content/Context;Ljava/util/List;J)Ljava/util/Map;

    move-result-object v10

    .line 1937
    .local v10, "usage":Ljava/util/Map;
    move-object v11, v9

    check-cast v11, Ljava/lang/Iterable;

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    const-wide/16 v15, 0x0

    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_5

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/lang/String;

    .line 2099
    move-object/from16 v18, v17

    .local v18, "it":Ljava/lang/String;
    const/16 v17, 0x0

    .line 1937
    .local v17, "$i$a$-sumOfLong-FocusGuardService$categoryCapExceeded$total$1":I
    move-object/from16 v12, v18

    .end local v18    # "it":Ljava/lang/String;
    .local v12, "it":Ljava/lang/String;
    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Long;

    if-eqz v13, :cond_4

    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    move-result-wide v19

    goto :goto_2

    :cond_4
    const-wide/16 v19, 0x0

    .end local v12    # "it":Ljava/lang/String;
    .end local v17    # "$i$a$-sumOfLong-FocusGuardService$categoryCapExceeded$total$1":I
    :goto_2
    add-long v15, v15, v19

    goto :goto_1

    :cond_5
    move-wide v11, v15

    .line 1938
    .local v11, "total":J
    move v15, v7

    .end local v7    # "cat":I
    .local v15, "cat":I
    int-to-long v6, v8

    const-wide/32 v16, 0xea60

    mul-long v6, v6, v16

    cmp-long v6, v11, v6

    if-ltz v6, :cond_6

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_3

    :cond_6
    const/4 v6, 0x0

    :goto_3
    return-object v6

    .line 1934
    .end local v8    # "cap":I
    .end local v9    # "members":Ljava/util/List;
    .end local v10    # "usage":Ljava/util/Map;
    .end local v11    # "total":J
    .end local v15    # "cat":I
    .restart local v7    # "cat":I
    :cond_7
    const/4 v6, 0x0

    return-object v6

    .line 1933
    .end local v7    # "cat":I
    :cond_8
    return-object v6
.end method

.method private final categoryGroupsCached(Landroid/content/Context;J)Ljava/util/Map;
    .locals 6
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "now"    # J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "J)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1962
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->catOverrides(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    .line 1963
    .local v0, "overrides":Ljava/util/Map;
    iget-object v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsCache:Ljava/util/Map;

    .line 1964
    .local v1, "cached":Ljava/util/Map;
    if-eqz v1, :cond_0

    iget-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsOverrides:Ljava/util/Map;

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 1965
    iget-wide v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsAt:J

    sub-long v2, p2, v2

    const-wide/32 v4, 0x493e0

    cmp-long v2, v2, v4

    if-gez v2, :cond_0

    .line 1966
    return-object v1

    .line 1967
    :cond_0
    invoke-static {p1, v0}, Lcom/qnaiv/folddesktop/FocusKt;->categoryMemberPkgs(Landroid/content/Context;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v2

    .line 1968
    .local v2, "built":Ljava/util/Map;
    iput-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsCache:Ljava/util/Map;

    .line 1969
    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsOverrides:Ljava/util/Map;

    .line 1970
    iput-wide p2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catGroupsAt:J

    .line 1971
    return-object v2
.end method

.method private final categoryUsageCached(Landroid/content/Context;Ljava/util/List;J)Ljava/util/Map;
    .locals 5
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "members"    # Ljava/util/List;
    .param p3, "now"    # J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;J)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1985
    move-object v0, p2

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    .line 1986
    .local v0, "key":Ljava/util/Set;
    iget-object v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageKey:Ljava/util/Set;

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageAt:J

    sub-long v1, p3, v1

    const-wide/16 v3, 0x1388

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    .line 1987
    iget-object v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageCache:Ljava/util/Map;

    return-object v1

    .line 1989
    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-static {p1, v1}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayUsageMap(Landroid/content/Context;Ljava/util/Collection;)Ljava/util/Map;

    move-result-object v1

    .line 1990
    .local v1, "v":Ljava/util/Map;
    iput-object v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageCache:Ljava/util/Map;

    .line 1991
    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageKey:Ljava/util/Set;

    .line 1992
    iput-wide p3, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->catUsageAt:J

    .line 1993
    return-object v1
.end method

.method private final habitGateBlocks(Landroid/content/Context;Ljava/lang/String;J)Z
    .locals 2
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "fg"    # Ljava/lang/String;
    .param p3, "now"    # J

    .line 1862
    sget-object v0, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/HabitStore;->gateEnabled(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 1863
    :cond_0
    sget-object v0, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/qnaiv/folddesktop/HabitStore;->shouldGate(Landroid/content/Context;Ljava/lang/String;J)Z

    move-result v0

    if-nez v0, :cond_1

    return v1

    .line 1864
    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1865
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1866
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "habit:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/qnaiv/folddesktop/FocusGuardService;->openBlock(Ljava/lang/String;Ljava/lang/String;)V

    .line 1867
    const/4 v0, 0x1

    return v0
.end method

.method private final isAllowedAtNight(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 6
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "pkg"    # Ljava/lang/String;

    .line 2003
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 2004
    :cond_0
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->settingsPkgsCache:Ljava/util/Set;

    if-nez v0, :cond_1

    .line 2005
    invoke-static {p1}, Lcom/qnaiv/folddesktop/FocusKt;->focusSettingsPkgs(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v0

    move-object v2, v0

    .line 2099
    .local v2, "it":Ljava/util/Set;
    const/4 v3, 0x0

    .line 2005
    .local v3, "$i$a$-also-FocusGuardService$isAllowedAtNight$settingsPkgs$1":I
    iput-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->settingsPkgsCache:Ljava/util/Set;

    .line 2004
    .end local v2    # "it":Ljava/util/Set;
    .end local v3    # "$i$a$-also-FocusGuardService$isAllowedAtNight$settingsPkgs$1":I
    :cond_1
    nop

    .line 2006
    .local v0, "settingsPkgs":Ljava/util/Set;
    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return v1

    .line 2010
    :cond_2
    iget-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->clockPkgsCache:Ljava/util/Set;

    if-nez v2, :cond_3

    .line 2011
    invoke-static {p1}, Lcom/qnaiv/folddesktop/FocusKt;->focusClockPkgs(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v2

    move-object v3, v2

    .line 2099
    .local v3, "it":Ljava/util/Set;
    const/4 v4, 0x0

    .line 2011
    .local v4, "$i$a$-also-FocusGuardService$isAllowedAtNight$clockPkgs$1":I
    iput-object v3, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->clockPkgsCache:Ljava/util/Set;

    .line 2010
    .end local v3    # "it":Ljava/util/Set;
    .end local v4    # "$i$a$-also-FocusGuardService$isAllowedAtNight$clockPkgs$1":I
    :cond_3
    nop

    .line 2012
    .local v2, "clockPkgs":Ljava/util/Set;
    invoke-interface {v2, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    return v1

    .line 2013
    :cond_4
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, p1}, Lcom/qnaiv/folddesktop/FocusStore;->allowedPkgs(Landroid/content/Context;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    return v1

    .line 2014
    :cond_5
    const-string v3, "com.android.incallui"

    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    .line 2015
    const-string v3, "com.android.server.telecom"

    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_2

    .line 2017
    :cond_6
    nop

    .line 2020
    nop

    .line 2018
    const/4 v3, 0x0

    :try_start_0
    const-string v4, "telecom"

    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Landroid/telecom/TelecomManager;

    if-eqz v5, :cond_7

    check-cast v4, Landroid/telecom/TelecomManager;

    goto :goto_0

    :cond_7
    move-object v4, v3

    .line 2020
    :goto_0
    if-eqz v4, :cond_8

    .line 2018
    nop

    .line 2020
    invoke-virtual {v4}, Landroid/telecom/TelecomManager;->getDefaultDialerPackage()Ljava/lang/String;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 2021
    :catchall_0
    move-exception v4

    .line 2017
    :cond_8
    :goto_1
    nop

    .line 2022
    .local v3, "dialer":Ljava/lang/String;
    if-eqz v3, :cond_9

    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    return v1

    .line 2023
    :cond_9
    const/4 v1, 0x0

    return v1

    .line 2016
    .end local v3    # "dialer":Ljava/lang/String;
    :cond_a
    :goto_2
    return v1
.end method

.method private final isScreenInteractive(Landroid/content/Context;)Z
    .locals 3
    .param p1, "ctx"    # Landroid/content/Context;

    .line 1946
    nop

    .line 1947
    const/4 v0, 0x1

    :try_start_0
    const-string v1, "power"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Landroid/os/PowerManager;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/os/PowerManager;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 1948
    :goto_0
    if-eqz v1, :cond_1

    .line 1947
    nop

    .line 1948
    invoke-virtual {v1}, Landroid/os/PowerManager;->isInteractive()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1947
    nop

    .line 1948
    :cond_1
    goto :goto_1

    .line 1949
    :catchall_0
    move-exception v1

    :goto_1
    return v0
.end method

.method private final maybeBreath(Landroid/content/Context;Ljava/lang/String;JZZ)V
    .locals 18
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "fg"    # Ljava/lang/String;
    .param p3, "now"    # J
    .param p5, "justArrived"    # Z
    .param p6, "hasCap"    # Z

    .line 1896
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-wide/from16 v3, p3

    if-nez p5, :cond_0

    return-void

    .line 1897
    :cond_0
    sget-object v5, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v5, v1}, Lcom/qnaiv/folddesktop/FocusStore;->breathEnabled(Landroid/content/Context;)Z

    move-result v5

    if-nez v5, :cond_1

    return-void

    .line 1898
    :cond_1
    iget-object v5, v0, Lcom/qnaiv/folddesktop/FocusGuardService;->breathSessionPkg:Ljava/lang/String;

    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    return-void

    .line 1899
    :cond_2
    sget-object v5, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v5, v1}, Lcom/qnaiv/folddesktop/FocusStore;->breathDone(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v5

    invoke-virtual {v5}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .local v6, "donePkg":Ljava/lang/String;
    invoke-virtual {v5}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    .line 1900
    .local v7, "doneAt":J
    invoke-static {v6, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sub-long v9, v3, v7

    const-wide/32 v11, 0xea60

    cmp-long v5, v9, v11

    if-gez v5, :cond_3

    return-void

    .line 1901
    :cond_3
    if-nez p6, :cond_7

    move-object v5, v0

    check-cast v5, Lcom/qnaiv/folddesktop/FocusGuardService;

    .local v5, "$this$maybeBreath_u24lambda_u242":Lcom/qnaiv/folddesktop/FocusGuardService;
    const/4 v9, 0x0

    .line 1902
    .local v9, "$i$a$-run-FocusGuardService$maybeBreath$targeted$1":I
    invoke-direct {v5, v1, v3, v4}, Lcom/qnaiv/folddesktop/FocusGuardService;->categoryGroupsCached(Landroid/content/Context;J)Ljava/util/Map;

    move-result-object v10

    .line 1903
    .local v10, "groups":Ljava/util/Map;
    invoke-interface {v10}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v11

    check-cast v11, Ljava/lang/Iterable;

    .line 1904
    nop

    .local v11, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 2100
    .local v12, "$i$f$firstOrNull":I
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_0
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_5

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .local v14, "element$iv":Ljava/lang/Object;
    move-object v15, v14

    check-cast v15, Ljava/util/Map$Entry;

    .local v15, "it":Ljava/util/Map$Entry;
    const/16 v16, 0x0

    .line 1904
    .local v16, "$i$a$-firstOrNull-FocusGuardService$maybeBreath$targeted$1$cat$1":I
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v3, v17

    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    .line 2100
    .end local v15    # "it":Ljava/util/Map$Entry;
    .end local v16    # "$i$a$-firstOrNull-FocusGuardService$maybeBreath$targeted$1$cat$1":I
    if-eqz v3, :cond_4

    goto :goto_1

    :cond_4
    move-wide/from16 v3, p3

    goto :goto_0

    .line 2101
    .end local v14    # "element$iv":Ljava/lang/Object;
    :cond_5
    const/4 v14, 0x0

    .line 1904
    .end local v11    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v12    # "$i$f$firstOrNull":I
    :goto_1
    check-cast v14, Ljava/util/Map$Entry;

    const/4 v3, 0x0

    if-eqz v14, :cond_6

    .line 1903
    nop

    .line 1904
    invoke-interface {v14}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    .line 1903
    nop

    .line 1908
    .local v4, "cat":I
    sget-object v11, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v11, v1}, Lcom/qnaiv/folddesktop/FocusStore;->catCaps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v11

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    goto :goto_2

    .line 1905
    .end local v4    # "cat":I
    :cond_6
    move v11, v3

    .line 1901
    .end local v5    # "$this$maybeBreath_u24lambda_u242":Lcom/qnaiv/folddesktop/FocusGuardService;
    .end local v9    # "$i$a$-run-FocusGuardService$maybeBreath$targeted$1":I
    .end local v10    # "groups":Ljava/util/Map;
    :goto_2
    if-eqz v11, :cond_8

    :cond_7
    const/4 v3, 0x1

    .line 1910
    .local v3, "targeted":Z
    :cond_8
    if-nez v3, :cond_9

    return-void

    .line 1911
    :cond_9
    iput-object v2, v0, Lcom/qnaiv/folddesktop/FocusGuardService;->breathSessionPkg:Ljava/lang/String;

    .line 1912
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "breath:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v4, v2}, Lcom/qnaiv/folddesktop/FocusGuardService;->openBlock(Ljava/lang/String;Ljava/lang/String;)V

    .line 1913
    return-void
.end method

.method private final openBlock(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8
    .param p1, "kind"    # Ljava/lang/String;
    .param p2, "pkg"    # Ljava/lang/String;

    .line 2060
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 2061
    .local v0, "now":J
    iget-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastBlockAt:Ljava/util/Map;

    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x0

    .line 2062
    .local v2, "last":J
    :goto_0
    sub-long v4, v0, v2

    const-wide/16 v6, 0xbb8

    cmp-long v4, v4, v6

    if-gez v4, :cond_1

    return-void

    :cond_1
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 2063
    iget-object v5, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastBlockAt:Ljava/util/Map;

    invoke-interface {v5, p2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2064
    nop

    .line 2065
    :try_start_0
    new-instance v4, Landroid/content/Intent;

    move-object v5, p0

    check-cast v5, Landroid/content/Context;

    const-class v6, Lcom/qnaiv/folddesktop/MainActivity;

    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 2067
    nop

    .line 2066
    const/high16 v5, 0x30000000

    invoke-virtual {v4, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v4

    .line 2070
    const-string v5, "focus_block"

    invoke-virtual {v4, v5, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v4

    const-string v5, "putExtra(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2065
    nop

    .line 2071
    .local v4, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v4}, Lcom/qnaiv/folddesktop/FocusGuardService;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v4    # "intent":Landroid/content/Intent;
    goto :goto_1

    .line 2072
    :catchall_0
    move-exception v4

    .line 2073
    :goto_1
    return-void
.end method

.method private final pollForeground(Landroid/content/Context;)V
    .locals 9
    .param p1, "ctx"    # Landroid/content/Context;

    .line 2040
    const-string v0, "usagestats"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/app/usage/UsageStatsManager;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/usage/UsageStatsManager;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    .line 2041
    return-void

    .line 2042
    .local v0, "usm":Landroid/app/usage/UsageStatsManager;
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 2043
    .local v1, "now":J
    iget-wide v3, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastEventTs:J

    invoke-virtual {v0, v3, v4, v1, v2}, Landroid/app/usage/UsageStatsManager;->queryEvents(JJ)Landroid/app/usage/UsageEvents;

    move-result-object v3

    .line 2044
    .local v3, "events":Landroid/app/usage/UsageEvents;
    new-instance v4, Landroid/app/usage/UsageEvents$Event;

    invoke-direct {v4}, Landroid/app/usage/UsageEvents$Event;-><init>()V

    .line 2045
    .local v4, "ev":Landroid/app/usage/UsageEvents$Event;
    iget-wide v5, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastEventTs:J

    .line 2046
    .local v5, "maxTs":J
    :cond_2
    :goto_1
    invoke-virtual {v3}, Landroid/app/usage/UsageEvents;->hasNextEvent()Z

    move-result v7

    if-eqz v7, :cond_4

    .line 2047
    invoke-virtual {v3, v4}, Landroid/app/usage/UsageEvents;->getNextEvent(Landroid/app/usage/UsageEvents$Event;)Z

    .line 2048
    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getTimeStamp()J

    move-result-wide v7

    cmp-long v7, v7, v5

    if-lez v7, :cond_3

    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getTimeStamp()J

    move-result-wide v5

    .line 2049
    :cond_3
    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getEventType()I

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_2

    .line 2050
    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->fgPkg:Ljava/lang/String;

    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    .line 2051
    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->fgPkg:Ljava/lang/String;

    .line 2052
    invoke-virtual {v4}, Landroid/app/usage/UsageEvents$Event;->getTimeStamp()J

    move-result-wide v7

    iput-wide v7, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->fgSince:J

    goto :goto_1

    .line 2056
    :cond_4
    const-wide/16 v7, 0x0

    cmp-long v7, v5, v7

    if-lez v7, :cond_5

    iput-wide v5, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastEventTs:J

    .line 2057
    :cond_5
    return-void
.end method

.method private final startForegroundNow()V
    .locals 7

    .line 1678
    nop

    .line 1679
    :try_start_0
    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Lcom/qnaiv/folddesktop/FocusGuardService;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1680
    .local v0, "nm":Landroid/app/NotificationManager;
    const/4 v1, 0x1

    const-string v2, "\u96c6\u4e2d\u30ac\u30fc\u30c9"

    const-string v3, "focus_guard"

    if-eqz v0, :cond_0

    .line 1681
    :try_start_1
    new-instance v4, Landroid/app/NotificationChannel;

    .line 1682
    move-object v5, v2

    check-cast v5, Ljava/lang/CharSequence;

    .line 1683
    nop

    .line 1681
    invoke-direct {v4, v3, v5, v1}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 1680
    invoke-virtual {v0, v4}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 1687
    :cond_0
    nop

    .line 1688
    sget-object v4, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v5, p0

    check-cast v5, Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/qnaiv/folddesktop/FocusStore;->pomoRunning(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 1689
    sget-object v4, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v5, p0

    check-cast v5, Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/qnaiv/folddesktop/FocusStore;->restrictionNeeded(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :cond_1

    .line 1691
    const-string v4, "\u30dd\u30e2\u30c9\u30fc\u30ed\u306e\u7d42\u4e86\u3092\u898b\u5b88\u3063\u3066\u3044\u307e\u3059"

    goto :goto_0

    .line 1693
    :cond_1
    const-string v4, "\u591c\u306e\u5236\u9650\u30681\u65e5\u306e\u4e0a\u9650\u3092\u898b\u5b88\u3063\u3066\u3044\u307e\u3059"

    .line 1687
    :goto_0
    nop

    .line 1695
    .local v4, "body":Ljava/lang/String;
    new-instance v5, Landroidx/core/app/NotificationCompat$Builder;

    move-object v6, p0

    check-cast v6, Landroid/content/Context;

    invoke-direct {v5, v6, v3}, Landroidx/core/app/NotificationCompat$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 1696
    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v5, v2}, Landroidx/core/app/NotificationCompat$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v2

    .line 1697
    move-object v3, v4

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v2, v3}, Landroidx/core/app/NotificationCompat$Builder;->setContentText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v2

    .line 1698
    const v3, 0x108002e

    invoke-virtual {v2, v3}, Landroidx/core/app/NotificationCompat$Builder;->setSmallIcon(I)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v2

    .line 1699
    invoke-virtual {v2, v1}, Landroidx/core/app/NotificationCompat$Builder;->setOngoing(Z)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v1

    .line 1700
    const/4 v2, -0x2

    invoke-virtual {v1, v2}, Landroidx/core/app/NotificationCompat$Builder;->setPriority(I)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v1

    .line 1701
    invoke-virtual {v1}, Landroidx/core/app/NotificationCompat$Builder;->build()Landroid/app/Notification;

    move-result-object v1

    const-string v2, "build(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1695
    nop

    .line 1702
    .local v1, "notif":Landroid/app/Notification;
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x22

    const/16 v5, 0x1131

    if-lt v2, v3, :cond_2

    .line 1704
    move-object v2, p0

    check-cast v2, Landroid/app/Service;

    .line 1705
    nop

    .line 1703
    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {v2, v5, v1, v3}, Landroidx/core/app/ServiceCompat;->startForeground(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_1

    .line 1708
    :cond_2
    invoke-virtual {p0, v5, v1}, Lcom/qnaiv/folddesktop/FocusGuardService;->startForeground(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v0    # "nm":Landroid/app/NotificationManager;
    .end local v1    # "notif":Landroid/app/Notification;
    .end local v4    # "body":Ljava/lang/String;
    goto :goto_1

    .line 1710
    :catchall_0
    move-exception v0

    .line 1711
    :goto_1
    return-void
.end method

.method private final tick()V
    .locals 26

    .line 1722
    move-object/from16 v7, p0

    move-object/from16 v8, p0

    .line 1730
    .local v8, "ctx":Lcom/qnaiv/folddesktop/FocusGuardService;
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->settlePomodoro(Landroid/content/Context;)V

    .line 1731
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->guardNeeded(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->stopSelf()V

    return-void

    .line 1732
    :cond_0
    move-object v0, v8

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/qnaiv/folddesktop/MainActivityKt;->hasUsageAccess(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 1733
    :cond_1
    sget-object v0, Lcom/qnaiv/folddesktop/MediaPlayLog;->INSTANCE:Lcom/qnaiv/folddesktop/MediaPlayLog;

    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/MediaPlayLog;->sample(Landroid/content/Context;)V

    .line 1734
    move-object v0, v8

    check-cast v0, Landroid/content/Context;

    invoke-direct {v7, v0}, Lcom/qnaiv/folddesktop/FocusGuardService;->pollForeground(Landroid/content/Context;)V

    .line 1735
    iget-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->fgPkg:Ljava/lang/String;

    if-nez v0, :cond_2

    return-void

    :cond_2
    move-object v9, v0

    .line 1736
    .local v9, "fg":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    .line 1746
    .local v10, "now":J
    iget-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->prevFgPkg:Ljava/lang/String;

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    xor-int/lit8 v5, v0, 0x1

    .line 1747
    .local v5, "justArrived":Z
    iput-object v9, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->prevFgPkg:Ljava/lang/String;

    .line 1748
    iget-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->breathSessionPkg:Ljava/lang/String;

    const-string v2, "com.android.systemui"

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    iget-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->breathSessionPkg:Ljava/lang/String;

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 1749
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 1750
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lcom/qnaiv/folddesktop/FocusNav;->INSTANCE:Lcom/qnaiv/folddesktop/FocusNav;

    invoke-virtual {v0}, Lcom/qnaiv/folddesktop/FocusNav;->getBlockKind()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    .line 1752
    :cond_3
    iput-object v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->breathSessionPkg:Ljava/lang/String;

    .line 1754
    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-wide/16 v12, 0x0

    if-nez v0, :cond_18

    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    goto/16 :goto_7

    .line 1763
    :cond_5
    move-object v0, v8

    check-cast v0, Landroid/content/Context;

    invoke-static {v0, v9, v10, v11}, Lcom/qnaiv/folddesktop/GateRules;->blocksNow(Landroid/content/Context;Ljava/lang/String;J)Z

    move-result v0

    if-eqz v0, :fd_gate_pass

    return-void

    :fd_gate_pass
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v2, v8

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/qnaiv/folddesktop/FocusStore;->nightOn(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 1764
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v2, v8

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v0, v2, v10, v11}, Lcom/qnaiv/folddesktop/FocusStore;->windowContaining(Landroid/content/Context;J)Lkotlin/Pair;

    move-result-object v0

    goto :goto_0

    .line 1765
    :cond_6
    move-object v0, v3

    .line 1763
    :goto_0
    move-object v14, v0

    .line 1766
    .local v14, "win":Lkotlin/Pair;
    const/16 v0, 0x3e8

    if-eqz v14, :cond_b

    .line 1769
    iput-object v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1770
    iput-wide v12, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1771
    sget-object v15, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object/from16 v16, v8

    check-cast v16, Landroid/content/Context;

    invoke-virtual {v14}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    invoke-virtual {v14}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v19

    invoke-virtual/range {v15 .. v20}, Lcom/qnaiv/folddesktop/FocusStore;->ensureNight(Landroid/content/Context;JJ)Lcom/qnaiv/folddesktop/NightRecord;

    move-result-object v1

    .line 1772
    .local v1, "rec":Lcom/qnaiv/folddesktop/NightRecord;
    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->curNightDate:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->curNightDate:Ljava/lang/String;

    .line 1773
    :cond_7
    move-object v3, v8

    check-cast v3, Landroid/content/Context;

    invoke-direct {v7, v3, v9}, Lcom/qnaiv/folddesktop/FocusGuardService;->isAllowedAtNight(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_a

    .line 1777
    iget-wide v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->fgSince:J

    cmp-long v3, v3, v12

    if-lez v3, :cond_8

    .line 1778
    iget-wide v2, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->fgSince:J

    sub-long v2, v10, v2

    int-to-long v12, v0

    div-long/2addr v2, v12

    long-to-int v2, v2

    goto :goto_1

    .line 1779
    :cond_8
    const/4 v2, 0x0

    .line 1777
    :goto_1
    move v0, v2

    .line 1780
    .local v0, "elapsed":I
    if-lez v0, :cond_9

    .line 1781
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v3, v8

    check-cast v3, Landroid/content/Context;

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4, v0}, Lcom/qnaiv/folddesktop/FocusStore;->addViolationSec(Landroid/content/Context;Ljava/lang/String;I)V

    .line 1782
    iput-wide v10, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->fgSince:J

    .line 1784
    :cond_9
    const-string v2, "night"

    invoke-direct {v7, v2, v9}, Lcom/qnaiv/folddesktop/FocusGuardService;->openBlock(Ljava/lang/String;Ljava/lang/String;)V

    .line 1785
    return-void

    .line 1791
    .end local v0    # "elapsed":I
    :cond_a
    move-object v0, v8

    check-cast v0, Landroid/content/Context;

    invoke-direct {v7, v0, v9, v10, v11}, Lcom/qnaiv/folddesktop/FocusGuardService;->habitGateBlocks(Landroid/content/Context;Ljava/lang/String;J)Z

    return-void

    .line 1794
    .end local v1    # "rec":Lcom/qnaiv/folddesktop/NightRecord;
    :cond_b
    iput-object v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->curNightDate:Ljava/lang/String;

    .line 1797
    move-object v4, v8

    check-cast v4, Landroid/content/Context;

    invoke-direct {v7, v4, v9, v10, v11}, Lcom/qnaiv/folddesktop/FocusGuardService;->habitGateBlocks(Landroid/content/Context;Ljava/lang/String;J)Z

    move-result v4

    if-eqz v4, :cond_c

    return-void

    .line 1807
    :cond_c
    sget-object v4, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v6, v8

    check-cast v6, Landroid/content/Context;

    invoke-virtual {v4, v6}, Lcom/qnaiv/folddesktop/FocusStore;->caps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v15, v4

    check-cast v15, Ljava/lang/Integer;

    .line 1808
    .local v15, "cap":Ljava/lang/Integer;
    if-eqz v15, :cond_d

    .line 1809
    move-object v4, v8

    check-cast v4, Landroid/content/Context;

    invoke-direct {v7, v4, v9, v10, v11}, Lcom/qnaiv/folddesktop/FocusGuardService;->todayUsageCached(Landroid/content/Context;Ljava/lang/String;J)J

    move-result-wide v16

    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-long v1, v4

    const-wide/32 v19, 0xea60

    mul-long v1, v1, v19

    cmp-long v1, v16, v1

    if-ltz v1, :cond_d

    const/4 v1, 0x1

    goto :goto_2

    :cond_d
    const/4 v1, 0x0

    .line 1808
    :goto_2
    move/from16 v16, v1

    .line 1810
    .local v16, "overCap":Z
    if-eqz v16, :cond_e

    move-object v1, v3

    goto :goto_3

    .line 1811
    :cond_e
    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    invoke-direct {v7, v1, v9, v10, v11}, Lcom/qnaiv/folddesktop/FocusGuardService;->categoryCapExceeded(Landroid/content/Context;Ljava/lang/String;J)Ljava/lang/Integer;

    move-result-object v1

    .line 1810
    :goto_3
    move-object v4, v1

    .line 1812
    .local v4, "overCat":Ljava/lang/Integer;
    nop

    .line 1813
    if-eqz v16, :cond_f

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "limit:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_4

    .line 1814
    :cond_f
    if-eqz v4, :cond_10

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "catlimit:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ":"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_4

    .line 1815
    :cond_10
    move-object v1, v3

    .line 1812
    :goto_4
    move-object v2, v1

    .line 1817
    .local v2, "overKind":Ljava/lang/String;
    if-eqz v2, :cond_16

    .line 1818
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v6, v8

    check-cast v6, Landroid/content/Context;

    invoke-virtual {v1, v6}, Lcom/qnaiv/folddesktop/FocusStore;->earnedEnabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_14

    .line 1819
    iget-object v1, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_13

    move-object/from16 v17, v4

    .end local v4    # "overCat":Ljava/lang/Integer;
    .local v17, "overCat":Ljava/lang/Integer;
    iget-wide v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    cmp-long v3, v3, v12

    if-lez v3, :cond_12

    .line 1820
    move-object v3, v8

    check-cast v3, Landroid/content/Context;

    invoke-direct {v7, v3}, Lcom/qnaiv/folddesktop/FocusGuardService;->isScreenInteractive(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_11

    .line 1828
    iget-wide v3, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    sub-long v3, v10, v3

    move-object/from16 v19, v2

    .end local v2    # "overKind":Ljava/lang/String;
    .local v19, "overKind":Ljava/lang/String;
    int-to-long v1, v0

    div-long v20, v3, v1

    .line 1829
    const-wide/16 v22, 0x0

    const-wide/16 v24, 0x5

    invoke-static/range {v20 .. v25}, Lkotlin/ranges/RangesKt;->coerceIn(JJJ)J

    move-result-wide v0

    .line 1828
    nop

    .line 1830
    .local v0, "deltaSec":J
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v3, v8

    check-cast v3, Landroid/content/Context;

    invoke-virtual {v2, v3, v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->addPoolUsedSec(Landroid/content/Context;J)V

    goto :goto_5

    .line 1820
    .end local v0    # "deltaSec":J
    .end local v19    # "overKind":Ljava/lang/String;
    .restart local v2    # "overKind":Ljava/lang/String;
    :cond_11
    move-object/from16 v19, v2

    .end local v2    # "overKind":Ljava/lang/String;
    .restart local v19    # "overKind":Ljava/lang/String;
    goto :goto_5

    .line 1819
    .end local v19    # "overKind":Ljava/lang/String;
    .restart local v2    # "overKind":Ljava/lang/String;
    :cond_12
    move-object/from16 v19, v2

    .end local v2    # "overKind":Ljava/lang/String;
    .restart local v19    # "overKind":Ljava/lang/String;
    goto :goto_5

    .end local v17    # "overCat":Ljava/lang/Integer;
    .end local v19    # "overKind":Ljava/lang/String;
    .restart local v2    # "overKind":Ljava/lang/String;
    .restart local v4    # "overCat":Ljava/lang/Integer;
    :cond_13
    move-object/from16 v19, v2

    move-object/from16 v17, v4

    .line 1832
    .end local v2    # "overKind":Ljava/lang/String;
    .end local v4    # "overCat":Ljava/lang/Integer;
    .restart local v17    # "overCat":Ljava/lang/Integer;
    .restart local v19    # "overKind":Ljava/lang/String;
    :goto_5
    iput-object v9, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1833
    iput-wide v10, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1834
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->poolRemainingSec(Landroid/content/Context;)J

    move-result-wide v0

    cmp-long v0, v0, v12

    if-lez v0, :cond_15

    .line 1835
    return-void

    .line 1818
    .end local v17    # "overCat":Ljava/lang/Integer;
    .end local v19    # "overKind":Ljava/lang/String;
    .restart local v2    # "overKind":Ljava/lang/String;
    .restart local v4    # "overCat":Ljava/lang/Integer;
    :cond_14
    move-object/from16 v19, v2

    move-object/from16 v17, v4

    .line 1838
    .end local v2    # "overKind":Ljava/lang/String;
    .end local v4    # "overCat":Ljava/lang/Integer;
    .restart local v17    # "overCat":Ljava/lang/Integer;
    .restart local v19    # "overKind":Ljava/lang/String;
    :cond_15
    const/4 v0, 0x0

    iput-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1839
    iput-wide v12, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1840
    move-object/from16 v2, v19

    .end local v19    # "overKind":Ljava/lang/String;
    .restart local v2    # "overKind":Ljava/lang/String;
    invoke-direct {v7, v2, v9}, Lcom/qnaiv/folddesktop/FocusGuardService;->openBlock(Ljava/lang/String;Ljava/lang/String;)V

    .line 1841
    return-void

    .line 1843
    .end local v17    # "overCat":Ljava/lang/Integer;
    .restart local v4    # "overCat":Ljava/lang/Integer;
    :cond_16
    move-object v0, v3

    move-object/from16 v17, v4

    .end local v4    # "overCat":Ljava/lang/Integer;
    .restart local v17    # "overCat":Ljava/lang/Integer;
    iput-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1844
    iput-wide v12, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1850
    move-object v1, v8

    check-cast v1, Landroid/content/Context;

    if-eqz v15, :cond_17

    const/4 v6, 0x1

    goto :goto_6

    :cond_17
    const/4 v6, 0x0

    :goto_6
    move-object/from16 v0, p0

    move-object v12, v2

    .end local v2    # "overKind":Ljava/lang/String;
    .local v12, "overKind":Ljava/lang/String;
    move-object v2, v9

    move-object/from16 v13, v17

    .end local v17    # "overCat":Ljava/lang/Integer;
    .local v13, "overCat":Ljava/lang/Integer;
    move-wide v3, v10

    invoke-direct/range {v0 .. v6}, Lcom/qnaiv/folddesktop/FocusGuardService;->maybeBreath(Landroid/content/Context;Ljava/lang/String;JZZ)V

    .line 1851
    return-void

    .line 1757
    .end local v12    # "overKind":Ljava/lang/String;
    .end local v13    # "overCat":Ljava/lang/Integer;
    .end local v14    # "win":Lkotlin/Pair;
    .end local v15    # "cap":Ljava/lang/Integer;
    .end local v16    # "overCap":Z
    :cond_18
    :goto_7
    const/4 v0, 0x0

    iput-object v0, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolFg:Ljava/lang/String;

    .line 1758
    iput-wide v12, v7, Lcom/qnaiv/folddesktop/FocusGuardService;->poolAt:J

    .line 1759
    return-void
.end method

.method private final todayUsageCached(Landroid/content/Context;Ljava/lang/String;J)J
    .locals 4
    .param p1, "ctx"    # Landroid/content/Context;
    .param p2, "pkg"    # Ljava/lang/String;
    .param p3, "now"    # J

    .line 2029
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCachePkg:Ljava/lang/String;

    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCacheAt:J

    sub-long v0, p3, v0

    const-wide/16 v2, 0x1388

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    .line 2030
    iget-wide v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCacheMs:J

    return-wide v0

    .line 2032
    :cond_0
    invoke-static {p1, p2}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayUsageMs(Landroid/content/Context;Ljava/lang/String;)J

    move-result-wide v0

    .line 2033
    .local v0, "v":J
    iput-object p2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCachePkg:Ljava/lang/String;

    .line 2034
    iput-wide v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCacheMs:J

    .line 2035
    iput-wide p3, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->usageCacheAt:J

    .line 2036
    return-wide v0
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1
    .param p1, "intent"    # Landroid/content/Intent;

    .line 1646
    const/4 v0, 0x0

    return-object v0
.end method

.method public onCreate()V
    .locals 0

    .line 1649
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 1650
    invoke-direct {p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->startForegroundNow()V

    .line 1651
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1671
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->running:Z

    .line 1672
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->handler:Landroid/os/Handler;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->poll:Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;

    check-cast v1, Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 1673
    :cond_0
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->thread:Landroid/os/HandlerThread;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 1674
    :cond_1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 1675
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 6
    .param p1, "intent"    # Landroid/content/Intent;
    .param p2, "flags"    # I
    .param p3, "startId"    # I

    .line 1656
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/qnaiv/folddesktop/FocusStore;->guardNeeded(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 1657
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/FocusGuardService;->stopSelf()V

    .line 1658
    const/4 v0, 0x2

    return v0

    .line 1660
    :cond_0
    iget-boolean v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->running:Z

    const/4 v1, 0x1

    if-nez v0, :cond_1

    .line 1661
    iput-boolean v1, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->running:Z

    .line 1662
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const/16 v0, 0x3a98

    int-to-long v4, v0

    sub-long/2addr v2, v4

    iput-wide v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->lastEventTs:J

    .line 1663
    new-instance v0, Landroid/os/HandlerThread;

    const-string v2, "focus-guard"

    invoke-direct {v0, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 2099
    move-object v2, v0

    .local v2, "it":Landroid/os/HandlerThread;
    const/4 v3, 0x0

    .line 1663
    .local v3, "$i$a$-also-FocusGuardService$onStartCommand$1":I
    invoke-virtual {v2}, Landroid/os/HandlerThread;->start()V

    .end local v2    # "it":Landroid/os/HandlerThread;
    .end local v3    # "$i$a$-also-FocusGuardService$onStartCommand$1":I
    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->thread:Landroid/os/HandlerThread;

    .line 1664
    new-instance v0, Landroid/os/Handler;

    iget-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->thread:Landroid/os/HandlerThread;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->handler:Landroid/os/Handler;

    .line 1665
    iget-object v0, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->handler:Landroid/os/Handler;

    if-eqz v0, :cond_1

    iget-object v2, p0, Lcom/qnaiv/folddesktop/FocusGuardService;->poll:Lcom/qnaiv/folddesktop/FocusGuardService$poll$1;

    check-cast v2, Ljava/lang/Runnable;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1667
    :cond_1
    return v1
.end method
