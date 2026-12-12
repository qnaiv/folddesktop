.class final Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;
.super Ljava/lang/Object;
.source "Shortcuts.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $onDismiss:Lkotlin/jvm/functions/Function0;

.field final synthetic $sc:Lcom/qnaiv/folddesktop/WebShortcut;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/qnaiv/folddesktop/WebShortcut;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    iput-object p1, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$sc:Lcom/qnaiv/folddesktop/WebShortcut;

    iput-object p3, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$onDismiss:Lkotlin/jvm/functions/Function0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    iget-object v0, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$context:Landroid/content/Context;

    iget-object v1, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$sc:Lcom/qnaiv/folddesktop/WebShortcut;

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/WebShortcut;->getPkg()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/WebShortcut;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/qnaiv/folddesktop/WebShortcut;->getKey()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v2, v3, v4}, Lcom/qnaiv/folddesktop/UninstallHelper;->uninstallShortcut(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/qnaiv/folddesktop/ShortcutsKt;->loadPinnedShortcuts(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lcom/qnaiv/folddesktop/UninstallHelper;->updateShortcutsState(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/qnaiv/folddesktop/ShortcutsKt$ShortcutMenuDialog$2$uninstall$1;->$onDismiss:Lkotlin/jvm/functions/Function0;

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    return-void
.end method
