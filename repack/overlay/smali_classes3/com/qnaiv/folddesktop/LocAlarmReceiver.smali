.class public final Lcom/qnaiv/folddesktop/LocAlarmReceiver;
.super Landroid/content/BroadcastReceiver;
.source "LocReceivers.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/qnaiv/folddesktop/LocAlarmReceiver;",
        "Landroid/content/BroadcastReceiver;",
        "<init>",
        "()V",
        "onReceive",
        "",
        "context",
        "Landroid/content/Context;",
        "intent",
        "Landroid/content/Intent;",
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


# direct methods
.method public static synthetic $r8$lambda$d8WxCud-Eox-Jg2S_NBYjFZ9xFM(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/qnaiv/folddesktop/LocAlarmReceiver;->onReceive$lambda$0(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 10
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method private static final onReceive$lambda$0(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 1
    .param p0, "$context"    # Landroid/content/Context;
    .param p1, "$pending"    # Landroid/content/BroadcastReceiver$PendingResult;

    .line 14
    nop

    .line 15
    :try_start_0
    sget-object v0, Lcom/qnaiv/folddesktop/LocationLog;->INSTANCE:Lcom/qnaiv/folddesktop/LocationLog;

    invoke-virtual {v0, p0}, Lcom/qnaiv/folddesktop/LocationLog;->onAlarm(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    invoke-virtual {p1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 18
    :goto_0
    goto :goto_1

    .line 16
    :catchall_1
    move-exception v0

    .line 17
    :try_start_2
    invoke-virtual {p1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    goto :goto_0

    .line 19
    :goto_1
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "intent"    # Landroid/content/Intent;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/qnaiv/folddesktop/MinimalOptionsActivity;->isPowerSaveEnabled(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_run_loc

    invoke-static {p1}, Lcom/qnaiv/folddesktop/MinimalOptionsActivity;->applyPowerSaveStopBackground(Landroid/content/Context;)V

    return-void

    :cond_run_loc
    .line 12
    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/LocAlarmReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v0

    .line 13
    .local v0, "pending":Landroid/content/BroadcastReceiver$PendingResult;
    new-instance v1, Ljava/lang/Thread;

    .line 19
    new-instance v2, Lcom/qnaiv/folddesktop/LocAlarmReceiver$$ExternalSyntheticLambda0;

    invoke-direct {v2, p1, v0}, Lcom/qnaiv/folddesktop/LocAlarmReceiver$$ExternalSyntheticLambda0;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 13
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 19
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 20
    return-void
.end method
