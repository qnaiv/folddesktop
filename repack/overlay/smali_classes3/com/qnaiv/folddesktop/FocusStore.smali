.class public final Lcom/qnaiv/folddesktop/FocusStore;
.super Ljava/lang/Object;
.source "Focus.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focus.kt\ncom/qnaiv/folddesktop/FocusStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2098:1\n1557#2:2099\n1628#2,3:2100\n1863#2,2:2103\n774#2:2105\n865#2,2:2106\n1557#2:2115\n1628#2,3:2116\n1053#2:2119\n774#2:2120\n865#2,2:2121\n1863#2,2:2123\n774#2:2125\n865#2,2:2126\n1053#2:2128\n1863#2,2:2129\n360#2,7:2131\n1863#2,2:2138\n774#2:2140\n865#2,2:2141\n774#2:2143\n865#2,2:2144\n1557#2:2146\n1628#2,3:2147\n1053#2:2150\n774#2:2151\n865#2,2:2152\n1863#2,2:2154\n295#2,2:2156\n295#2,2:2158\n1557#2:2160\n1628#2,3:2161\n1557#2:2164\n1628#2,3:2165\n1611#2,9:2168\n1863#2:2177\n1864#2:2179\n1620#2:2180\n774#2:2181\n865#2,2:2182\n216#3,2:2108\n216#3,2:2111\n216#3,2:2113\n1#4:2110\n1#4:2178\n*S KotlinDebug\n*F\n+ 1 Focus.kt\ncom/qnaiv/folddesktop/FocusStore\n*L\n537#1:2099\n537#1:2100,3\n552#1:2103,2\n600#1:2105\n600#1:2106,2\n914#1:2115\n914#1:2116,3\n919#1:2119\n926#1:2120\n926#1:2121,2\n928#1:2123,2\n944#1:2125\n944#1:2126,2\n945#1:2128\n947#1:2129,2\n1017#1:2131,7\n1025#1:2138,2\n1066#1:2140\n1066#1:2141,2\n1071#1:2143\n1071#1:2144,2\n1081#1:2146\n1081#1:2147,3\n1087#1:2150\n1093#1:2151\n1093#1:2152,2\n1095#1:2154,2\n1111#1:2156,2\n1119#1:2158,2\n1122#1:2160\n1122#1:2161,3\n1140#1:2164\n1140#1:2165,3\n1229#1:2168,9\n1229#1:2177\n1229#1:2179\n1229#1:2180\n1230#1:2181\n1230#1:2182,2\n627#1:2108,2\n656#1:2111,2\n684#1:2113,2\n1229#1:2178\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010$\n\u0002\u0008/\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008-\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0003\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\u000cH\u0002\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u000fJ \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u000b\u001a\u00020\u000cJ(\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u0014J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u001e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016J\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u0007\u00a2\u0006\u0002\u0010 J\u0014\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u000b\u001a\u00020\u000cJ\u001c\u0010\"\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0014J\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\u000cJ%\u0010&\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u00052\u0008\u0010(\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010)J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\u000cJ%\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010,\u001a\u00020\u00162\u0008\u0010(\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010-J\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000b\u001a\u00020\u000cJ%\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u00052\u0008\u0010,\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010)J\u000e\u00100\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u00101\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u00102\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u00103\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u00104\u001a\u00020\u0016J\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00152\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u00106\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u0005J\u000e\u00107\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u00108\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u00109\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010;\u001a\u00020\u0016J\u000e\u0010<\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010>\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010?\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010@\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u00104\u001a\u00020\u0007J\u000e\u0010A\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010B\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u001a\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u000b\u001a\u00020\u000cJ\u001e\u0010D\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005J\u000e\u0010G\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010H\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010I\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010J\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ.\u0010K\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010L\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u0016J\u000e\u0010P\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010Q\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u0007J\u0016\u0010S\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u0007J\u0014\u0010T\u001a\u0008\u0012\u0004\u0012\u00020U0\u00142\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010V\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010W\u001a\u00020UJ\u001c\u0010X\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020U0\u0014J\u001c\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010%2\u0006\u0010\u000b\u001a\u00020\u000cJ$\u0010_\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0014\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\u0016\u0010a\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010b\u001a\u00020UJ\u0016\u0010c\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010(\u001a\u00020\u0016J\u0016\u0010d\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010e\u001a\u00020\u0007J\u0016\u0010f\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010e\u001a\u00020\u0007J\u0014\u0010g\u001a\u0008\u0012\u0004\u0012\u00020h0\u00142\u0006\u0010\u000b\u001a\u00020\u000cJ\u001e\u0010i\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020h0\u0014H\u0002J\u001e\u0010j\u001a\u00020h2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u0007J\u001e\u0010m\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010E\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0016J\u000e\u0010n\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010o\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010p\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010q\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010s\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010u\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010v\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u000cJ\u0014\u0010w\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u000b\u001a\u00020\u000cJ\u0016\u0010x\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010y\u001a\u00020\u0016J\u0016\u0010z\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010y\u001a\u00020\u0016J\u001e\u0010{\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0014H\u0002J\u0016\u0010|\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010}\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010~\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010\u007f\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cJ\u000f\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cJ\u0011\u0010\u0081\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cH\u0002J\u000f\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000cJ\u000f\u0010\u0083\u0001\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000cJU\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0007\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00162\u0007\u0010\u0087\u0001\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00162\u0007\u0010\u0089\u0001\u001a\u00020\u00052\u0007\u0010\u008a\u0001\u001a\u00020\u0007J#\u0010\u008b\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0007\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0007H\u0002J3\u0010\u008e\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000c2\u0007\u0010\u008f\u0001\u001a\u00020\u000f2\u0007\u0010\u0090\u0001\u001a\u00020\u000f2\u0007\u0010\u0091\u0001\u001a\u00020\u00162\u0007\u0010\u0092\u0001\u001a\u00020\u0016J\u000f\u0010\u0094\u0001\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u0017\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u00050[\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\\\u0010]R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0016X\u0082T\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0095\u0001"
    }
    d2 = {
        "Lcom/qnaiv/folddesktop/FocusStore;",
        "",
        "<init>",
        "()V",
        "PREFS",
        "",
        "KEEP_MS",
        "",
        "sp",
        "Landroid/content/SharedPreferences;",
        "kotlin.jvm.PlatformType",
        "context",
        "Landroid/content/Context;",
        "(Landroid/content/Context;)Landroid/content/SharedPreferences;",
        "nightOn",
        "",
        "setNightOn",
        "",
        "on",
        "nightWindows",
        "",
        "Lkotlin/Pair;",
        "",
        "setNightWindows",
        "windows",
        "nightStartMin",
        "nightEndMin",
        "setNightWindow",
        "startMin",
        "endMin",
        "nextNightStart",
        "now",
        "(Landroid/content/Context;J)Ljava/lang/Long;",
        "allowedPkgs",
        "setAllowedPkgs",
        "pkgs",
        "caps",
        "",
        "setCap",
        "pkg",
        "minutes",
        "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V",
        "catCaps",
        "setCatCap",
        "cat",
        "(Landroid/content/Context;ILjava/lang/Integer;)V",
        "catOverrides",
        "setCatOverride",
        "breathEnabled",
        "setBreathEnabled",
        "breathSeconds",
        "setBreathSeconds",
        "sec",
        "breathDone",
        "markBreathDone",
        "earnedEnabled",
        "setEarnedEnabled",
        "earnRateMin",
        "setEarnRateMin",
        "min",
        "earnedTodayMin",
        "addEarned",
        "lastEarnedMin",
        "poolUsedSecToday",
        "addPoolUsedSec",
        "poolRemainingSec",
        "poolRemainingMin",
        "mediaLog",
        "saveMediaLog",
        "date",
        "json",
        "pomoFocusMin",
        "pomoBreakMin",
        "pomoRoundSets",
        "goalSets",
        "setPomo",
        "focus",
        "brk",
        "round",
        "goal",
        "restrictionNeeded",
        "guardNeeded",
        "windowContaining",
        "nightActive",
        "loadSessions",
        "Lcom/qnaiv/folddesktop/FocusSession;",
        "addSession",
        "s",
        "replaceSessions",
        "list",
        "SYNC_SETTING_KEYS",
        "",
        "getSYNC_SETTING_KEYS",
        "()Ljava/util/Set;",
        "syncSettingValues",
        "applySyncSettings",
        "values",
        "removeSession",
        "target",
        "subtractEarned",
        "setsOnDay",
        "dayStart",
        "minutesOnDay",
        "loadNights",
        "Lcom/qnaiv/folddesktop/NightRecord;",
        "saveNights",
        "ensureNight",
        "winStart",
        "winEnd",
        "addViolationSec",
        "materializeNights",
        "pomoPhase",
        "pomoPhaseEnd",
        "pomoPhaseMin",
        "pomoPausedMs",
        "pomoRunning",
        "pomoRoundIdx",
        "pomoStartMs",
        "pomoSetsToday",
        "pomoPlans",
        "addPomoPlan",
        "minuteOfDay",
        "removePomoPlan",
        "savePomoPlans",
        "pomoStartFocus",
        "pomoStartBreak",
        "pomoPause",
        "pomoResume",
        "pomoStop",
        "pomoSetReady",
        "pomoOrigin",
        "pomoUpdatedAt",
        "applyRemotePomo",
        "phase",
        "end",
        "paused",
        "start",
        "origin",
        "updatedAt",
        "mirrorAdvancePomodoro",
        "POMO_CHANNEL_ID",
        "POMO_NOTIF_ID",
        "signalPhaseEnd",
        "finishedFocus",
        "breakAlreadyOver",
        "focusMin",
        "breakMin",
        "SETTLE_LOCK",
        "settlePomodoro",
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

.field public static final INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

.field private static final KEEP_MS:J = 0x39ef8b000L

.field private static final POMO_CHANNEL_ID:Ljava/lang/String; = "pomo_phase_end"

.field private static final POMO_NOTIF_ID:I = 0x1133

.field private static final PREFS:Ljava/lang/String; = "focus"

.field private static final SETTLE_LOCK:Ljava/lang/Object;

.field private static final SYNC_SETTING_KEYS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v0}, Lcom/qnaiv/folddesktop/FocusStore;-><init>()V

    sput-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 965
    nop

    .line 966
    const/16 v0, 0x11

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "nightOn"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "nightSince"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "nightStart"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "nightEnd"

    aput-object v2, v0, v1

    .line 967
    const-string v1, "nightWindows"

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 966
    nop

    .line 968
    const-string v1, "allowed"

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 966
    nop

    .line 968
    const-string v1, "caps"

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 966
    nop

    .line 968
    const-string v1, "catCaps"

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 966
    nop

    .line 968
    const-string v1, "catOverride"

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 966
    nop

    .line 969
    const-string v1, "breathOn"

    const/16 v3, 0x9

    aput-object v1, v0, v3

    .line 966
    nop

    .line 969
    const-string v1, "breathSec"

    const/16 v3, 0xa

    aput-object v1, v0, v3

    .line 966
    nop

    .line 969
    const-string v1, "earnOn"

    const/16 v3, 0xb

    aput-object v1, v0, v3

    .line 966
    nop

    .line 969
    const-string v1, "earnRate"

    const/16 v3, 0xc

    aput-object v1, v0, v3

    .line 966
    nop

    .line 970
    const-string v1, "pomoFocus"

    const/16 v3, 0xd

    aput-object v1, v0, v3

    .line 966
    nop

    .line 970
    const-string v1, "pomoBreak"

    const/16 v3, 0xe

    aput-object v1, v0, v3

    .line 966
    nop

    .line 970
    const-string v1, "pomoRound"

    const/16 v3, 0xf

    aput-object v1, v0, v3

    .line 966
    nop

    .line 970
    const-string v1, "goalSets"

    const/16 v3, 0x10

    aput-object v1, v0, v3

    .line 966
    nop

    .line 965
    invoke-static {v0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/qnaiv/folddesktop/FocusStore;->SYNC_SETTING_KEYS:Ljava/util/Set;

    .line 1517
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/qnaiv/folddesktop/FocusStore;->SETTLE_LOCK:Ljava/lang/Object;

    sput v2, Lcom/qnaiv/folddesktop/FocusStore;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 501
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final mirrorAdvancePomodoro(Landroid/content/Context;Ljava/lang/String;J)V
    .locals 11
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "phase"    # Ljava/lang/String;
    .param p3, "end"    # J

    .line 1379
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1380
    .local v0, "e":Landroid/content/SharedPreferences$Editor;
    const-string v1, "focus"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "pmPaused"

    const-string v3, "pmEnd"

    const-string v4, "pmPhase"

    const-wide/16 v5, 0x0

    if-eqz v1, :cond_0

    .line 1381
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoBreakMin(Landroid/content/Context;)I

    move-result v1

    .line 1382
    .local v1, "min":I
    const-string v7, "break"

    invoke-interface {v0, v4, v7}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 1383
    int-to-long v7, v1

    const-wide/32 v9, 0xea60

    mul-long/2addr v7, v9

    add-long/2addr v7, p3

    invoke-interface {v4, v3, v7, v8}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1384
    const-string v4, "pmMin"

    invoke-interface {v3, v4, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1385
    invoke-interface {v3, v2, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .end local v1    # "min":I
    goto :goto_0

    .line 1387
    :cond_0
    const-string v1, "ready"

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 1388
    invoke-interface {v1, v3, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1, v2, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 1390
    :goto_0
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1391
    return-void
.end method

.method private final pomoSetReady(Landroid/content/Context;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    .line 1325
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1326
    const-string v1, "pmPhase"

    const-string v2, "ready"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1327
    const-string v1, "pmEnd"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "pmPaused"

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1328
    const-string v1, "pmUpdatedAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1329
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1330
    return-void
.end method

.method private final saveNights(Landroid/content/Context;Ljava/util/List;)V
    .locals 15
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "list"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/NightRecord;",
            ">;)V"
        }
    .end annotation

    .line 1092
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 1093
    .local v0, "now":J
    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Iterable;

    .local v2, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 2151
    .local v3, "$i$f$filter":I
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    check-cast v4, Ljava/util/Collection;

    .local v4, "destination$iv$iv":Ljava/util/Collection;
    move-object v5, v2

    .local v5, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 2152
    .local v6, "$i$f$filterTo":I
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_0
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .local v8, "element$iv$iv":Ljava/lang/Object;
    move-object v9, v8

    check-cast v9, Lcom/qnaiv/folddesktop/NightRecord;

    .local v9, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v10, 0x0

    .line 1093
    .local v10, "$i$a$-filter-FocusStore$saveNights$kept$1":I
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/NightRecord;->getStartMs()J

    move-result-wide v11

    sub-long v11, v0, v11

    const-wide v13, 0x39ef8b000L

    cmp-long v11, v11, v13

    if-gez v11, :cond_1

    const/4 v11, 0x1

    goto :goto_1

    :cond_1
    const/4 v11, 0x0

    .line 2152
    .end local v9    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v10    # "$i$a$-filter-FocusStore$saveNights$kept$1":I
    :goto_1
    if-eqz v11, :cond_0

    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2153
    .end local v8    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v4    # "destination$iv$iv":Ljava/util/Collection;
    .end local v5    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filterTo":I
    check-cast v4, Ljava/util/List;

    .line 2151
    nop

    .line 1093
    .end local v2    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$filter":I
    move-object v2, v4

    .line 1094
    .local v2, "kept":Ljava/util/List;
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    .line 1095
    .local v3, "arr":Lorg/json/JSONArray;
    move-object v4, v2

    check-cast v4, Ljava/lang/Iterable;

    .local v4, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2154
    .local v5, "$i$f$forEach":I
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .local v7, "element$iv":Ljava/lang/Object;
    move-object v8, v7

    check-cast v8, Lcom/qnaiv/folddesktop/NightRecord;

    .local v8, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v9, 0x0

    .line 1096
    .local v9, "$i$a$-forEach-FocusStore$saveNights$1":I
    nop

    .line 1097
    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10}, Lorg/json/JSONObject;-><init>()V

    const-string v11, "d"

    invoke-virtual {v8}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v10

    const-string v11, "s"

    invoke-virtual {v8}, Lcom/qnaiv/folddesktop/NightRecord;->getStartMs()J

    move-result-wide v12

    invoke-virtual {v10, v11, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v10

    .line 1098
    const-string v11, "e"

    invoke-virtual {v8}, Lcom/qnaiv/folddesktop/NightRecord;->getEndMs()J

    move-result-wide v12

    invoke-virtual {v10, v11, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v10

    const-string v11, "v"

    invoke-virtual {v8}, Lcom/qnaiv/folddesktop/NightRecord;->getViolationSec()I

    move-result v12

    invoke-virtual {v10, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v10

    .line 1096
    invoke-virtual {v3, v10}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 1100
    nop

    .line 2154
    .end local v8    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v9    # "$i$a$-forEach-FocusStore$saveNights$1":I
    nop

    .end local v7    # "element$iv":Ljava/lang/Object;
    goto :goto_2

    .line 2155
    :cond_3
    nop

    .line 1101
    .end local v4    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$forEach":I
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    const-string v5, "nights"

    invoke-virtual {v3}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v4, v5, v6}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1102
    return-void
.end method

.method private final savePomoPlans(Landroid/content/Context;Ljava/util/List;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "list"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1247
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1248
    const-string v1, "pmPlanDate"

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1249
    move-object v1, p2

    check-cast v1, Ljava/lang/Iterable;

    const-string v2, ","

    check-cast v2, Ljava/lang/CharSequence;

    const/16 v8, 0x3e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "pmPlans"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1250
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1251
    return-void
.end method

.method private final sp(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    .line 506
    const-string v0, "focus"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final addEarned(Landroid/content/Context;I)V
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "minutes"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 767
    if-gtz p2, :cond_0

    return-void

    .line 768
    :cond_0
    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v0

    .line 769
    .local v0, "today":Ljava/lang/String;
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 770
    .local v1, "s":Landroid/content/SharedPreferences;
    const-string v2, ""

    const-string v3, "earnDate"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const-string v4, "earnTotal"

    const/4 v5, 0x0

    if-eqz v2, :cond_1

    .line 771
    invoke-interface {v1, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    goto :goto_0

    .line 772
    :cond_1
    nop

    .line 770
    :goto_0
    move v2, v5

    .line 773
    .local v2, "prev":I
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    .line 774
    invoke-interface {v5, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 775
    add-int v5, v2, p2

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 776
    const-string v4, "earnLastMin"

    invoke-interface {v3, v4, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 777
    const-string v4, "earnLastDate"

    invoke-interface {v3, v4, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 778
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 779
    return-void
.end method

.method public final addPomoPlan(Landroid/content/Context;I)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "minuteOfDay"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1235
    const/4 v0, 0x0

    if-ltz p2, :cond_0

    const/16 v1, 0x5a0

    if-ge p2, v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    if-nez v0, :cond_1

    return-void

    .line 1236
    :cond_1
    nop

    .line 1237
    nop

    .line 1238
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPlans(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    .line 1236
    invoke-direct {p0, p1, v0}, Lcom/qnaiv/folddesktop/FocusStore;->savePomoPlans(Landroid/content/Context;Ljava/util/List;)V

    .line 1240
    return-void
.end method

.method public final addPoolUsedSec(Landroid/content/Context;J)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "sec"    # J

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 807
    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-gtz v0, :cond_0

    return-void

    .line 808
    :cond_0
    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v0

    .line 809
    .local v0, "today":Ljava/lang/String;
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->poolUsedSecToday(Landroid/content/Context;)J

    move-result-wide v1

    .line 810
    .local v1, "prev":J
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 811
    const-string v4, "poolDate"

    invoke-interface {v3, v4, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 812
    const-string v4, "poolUsedSec"

    add-long v5, v1, p2

    invoke-interface {v3, v4, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 813
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 814
    return-void
.end method

.method public final addSession(Landroid/content/Context;Lcom/qnaiv/folddesktop/FocusSession;)V
    .locals 18
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "s"    # Lcom/qnaiv/folddesktop/FocusSession;

    move-object/from16 v0, p2

    const-string v1, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "s"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 924
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 925
    .local v3, "now":J
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadSessions(Landroid/content/Context;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 926
    nop

    .local v5, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 2120
    .local v6, "$i$f$filter":I
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination$iv$iv":Ljava/util/Collection;
    move-object v8, v5

    .local v8, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 2121
    .local v9, "$i$f$filterTo":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_0
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .local v11, "element$iv$iv":Ljava/lang/Object;
    move-object v12, v11

    check-cast v12, Lcom/qnaiv/folddesktop/FocusSession;

    .local v12, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v13, 0x0

    .line 926
    .local v13, "$i$a$-filter-FocusStore$addSession$list$1":I
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v14

    sub-long v14, v3, v14

    const-wide v16, 0x39ef8b000L

    cmp-long v14, v14, v16

    if-gez v14, :cond_1

    const/4 v14, 0x1

    goto :goto_1

    :cond_1
    const/4 v14, 0x0

    .line 2121
    .end local v12    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v13    # "$i$a$-filter-FocusStore$addSession$list$1":I
    :goto_1
    if-eqz v14, :cond_0

    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2122
    .end local v11    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v7    # "destination$iv$iv":Ljava/util/Collection;
    .end local v8    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$filterTo":I
    check-cast v7, Ljava/util/List;

    .line 2120
    nop

    .end local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filter":I
    check-cast v7, Ljava/util/Collection;

    .line 926
    nop

    .line 925
    invoke-static {v7, v0}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 927
    .local v5, "list":Ljava/util/List;
    new-instance v6, Lorg/json/JSONArray;

    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 928
    .local v6, "arr":Lorg/json/JSONArray;
    move-object v7, v5

    check-cast v7, Ljava/lang/Iterable;

    .local v7, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 2123
    .local v8, "$i$f$forEach":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_3

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .local v10, "element$iv":Ljava/lang/Object;
    move-object v11, v10

    check-cast v11, Lcom/qnaiv/folddesktop/FocusSession;

    .local v11, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v12, 0x0

    .line 929
    .local v12, "$i$a$-forEach-FocusStore$addSession$1":I
    nop

    .line 930
    new-instance v13, Lorg/json/JSONObject;

    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    const-string v14, "t"

    move-wide v15, v3

    .end local v3    # "now":J
    .local v15, "now":J
    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v2

    invoke-virtual {v13, v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v2

    .line 931
    const-string v3, "m"

    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v2

    .line 929
    invoke-virtual {v6, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 933
    nop

    .line 2123
    .end local v11    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v12    # "$i$a$-forEach-FocusStore$addSession$1":I
    move-object/from16 v2, p1

    move-wide v3, v15

    .end local v10    # "element$iv":Ljava/lang/Object;
    goto :goto_2

    .line 2124
    .end local v15    # "now":J
    .restart local v3    # "now":J
    :cond_3
    move-wide v15, v3

    .line 934
    .end local v3    # "now":J
    .end local v7    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$forEach":I
    .restart local v15    # "now":J
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "sessions"

    invoke-virtual {v6}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 935
    return-void
.end method

.method public final addViolationSec(Landroid/content/Context;Ljava/lang/String;I)V
    .locals 22
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "date"    # Ljava/lang/String;
    .param p3, "sec"    # I

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v2, "context"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "date"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1118
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadNights(Landroid/content/Context;)Ljava/util/List;

    move-result-object v2

    .line 1119
    .local v2, "list":Ljava/util/List;
    move-object v3, v2

    check-cast v3, Ljava/lang/Iterable;

    .local v3, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2158
    .local v4, "$i$f$firstOrNull":I
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .local v6, "element$iv":Ljava/lang/Object;
    move-object v7, v6

    check-cast v7, Lcom/qnaiv/folddesktop/NightRecord;

    .local v7, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v8, 0x0

    .line 1119
    .local v8, "$i$a$-firstOrNull-FocusStore$addViolationSec$rec$1":I
    invoke-virtual {v7}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    .line 2158
    .end local v7    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v8    # "$i$a$-firstOrNull-FocusStore$addViolationSec$rec$1":I
    if-eqz v7, :cond_0

    goto :goto_0

    .line 2159
    .end local v6    # "element$iv":Ljava/lang/Object;
    :cond_1
    const/4 v6, 0x0

    .line 1119
    .end local v3    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$firstOrNull":I
    :goto_0
    check-cast v6, Lcom/qnaiv/folddesktop/NightRecord;

    if-nez v6, :cond_2

    return-void

    :cond_2
    move-object v3, v6

    .line 1120
    .local v3, "rec":Lcom/qnaiv/folddesktop/NightRecord;
    nop

    .line 1121
    nop

    .line 1122
    move-object v4, v2

    check-cast v4, Ljava/lang/Iterable;

    .local v4, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2160
    .local v5, "$i$f$map":I
    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v4, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v6, Ljava/util/Collection;

    .local v6, "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v4

    .local v7, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 2161
    .local v8, "$i$f$mapTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 2162
    .local v10, "item$iv$iv":Ljava/lang/Object;
    move-object/from16 v20, v10

    check-cast v20, Lcom/qnaiv/folddesktop/NightRecord;

    .local v20, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/16 v21, 0x0

    .line 1123
    .local v21, "$i$a$-map-FocusStore$addViolationSec$1":I
    invoke-virtual/range {v20 .. v20}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_3

    .line 1124
    invoke-virtual/range {v20 .. v20}, Lcom/qnaiv/folddesktop/NightRecord;->getViolationSec()I

    move-result v11

    add-int v17, v11, p3

    const/16 v18, 0x7

    const/16 v19, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    move-object/from16 v11, v20

    invoke-static/range {v11 .. v19}, Lcom/qnaiv/folddesktop/NightRecord;->copy$default(Lcom/qnaiv/folddesktop/NightRecord;Ljava/lang/String;JJIILjava/lang/Object;)Lcom/qnaiv/folddesktop/NightRecord;

    move-result-object v11

    goto :goto_2

    .line 1125
    :cond_3
    move-object/from16 v11, v20

    .line 2162
    .end local v20    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v21    # "$i$a$-map-FocusStore$addViolationSec$1":I
    :goto_2
    invoke-interface {v6, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 2163
    .end local v10    # "item$iv$iv":Ljava/lang/Object;
    :cond_4
    nop

    .end local v6    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$mapTo":I
    check-cast v6, Ljava/util/List;

    .line 2160
    nop

    .line 1120
    .end local v4    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$map":I
    move-object/from16 v4, p0

    invoke-direct {v4, v0, v6}, Lcom/qnaiv/folddesktop/FocusStore;->saveNights(Landroid/content/Context;Ljava/util/List;)V

    .line 1128
    return-void
.end method

.method public final allowedPkgs(Landroid/content/Context;)Ljava/util/List;
    .locals 12
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 599
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "allowed"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    move-object v0, v2

    .line 600
    .local v0, "raw":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v7, 0x1

    new-array v2, v7, [Ljava/lang/String;

    const/4 v3, 0x0

    const-string v4, ","

    aput-object v4, v2, v3

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 2105
    .local v2, "$i$f$filter":I
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .local v3, "destination$iv$iv":Ljava/util/Collection;
    move-object v4, v1

    .local v4, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2106
    .local v5, "$i$f$filterTo":I
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .local v8, "element$iv$iv":Ljava/lang/Object;
    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    .local v9, "it":Ljava/lang/String;
    const/4 v10, 0x0

    .line 600
    .local v10, "$i$a$-filter-FocusStore$allowedPkgs$1":I
    move-object v11, v9

    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v11}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v11

    xor-int/2addr v11, v7

    .line 2106
    .end local v9    # "it":Ljava/lang/String;
    .end local v10    # "$i$a$-filter-FocusStore$allowedPkgs$1":I
    if-eqz v11, :cond_1

    invoke-interface {v3, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 2107
    .end local v8    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v3    # "destination$iv$iv":Ljava/util/Collection;
    .end local v4    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filterTo":I
    check-cast v3, Ljava/util/List;

    .line 2105
    nop

    .line 600
    .end local v1    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$filter":I
    return-object v3
.end method

.method public final applyRemotePomo(Landroid/content/Context;Ljava/lang/String;JIJJILjava/lang/String;J)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "phase"    # Ljava/lang/String;
    .param p3, "end"    # J
    .param p5, "min"    # I
    .param p6, "paused"    # J
    .param p8, "start"    # J
    .param p10, "round"    # I
    .param p11, "origin"    # Ljava/lang/String;
    .param p12, "updatedAt"    # J

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "phase"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "origin"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1354
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1355
    const-string v1, "pmPhase"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1356
    const-string v1, "pmEnd"

    invoke-interface {v0, v1, p3, p4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1357
    const-string v1, "pmMin"

    invoke-interface {v0, v1, p5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1358
    const-string v1, "pmPaused"

    invoke-interface {v0, v1, p6, p7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1359
    const-string v1, "pmStart"

    invoke-interface {v0, v1, p8, p9}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1360
    const-string v1, "pmRound"

    invoke-interface {v0, v1, p10}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1361
    const-string v1, "pmOrigin"

    invoke-interface {v0, v1, p11}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1362
    const-string v1, "pmUpdatedAt"

    invoke-interface {v0, v1, p12, p13}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1363
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1364
    sget-object v0, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 1365
    return-void
.end method

.method public final applySyncSettings(Landroid/content/Context;Ljava/util/Map;)V
    .locals 6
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

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "values"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 988
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 989
    .local v0, "e":Landroid/content/SharedPreferences$Editor;
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->SYNC_SETTING_KEYS:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 990
    .local v2, "k":Ljava/lang/String;
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 991
    .local v3, "v":Ljava/lang/Object;
    if-nez v3, :cond_1

    .line 992
    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 993
    :cond_1
    nop

    .line 994
    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_2

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    invoke-interface {v0, v2, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 995
    :cond_2
    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_3

    move-object v4, v3

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-interface {v0, v2, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 996
    :cond_3
    instance-of v4, v3, Ljava/lang/Integer;

    if-eqz v4, :cond_4

    move-object v4, v3

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-interface {v0, v2, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 997
    :cond_4
    instance-of v4, v3, Ljava/lang/Long;

    if-eqz v4, :cond_5

    move-object v4, v3

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-interface {v0, v2, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 998
    :cond_5
    instance-of v4, v3, Ljava/lang/Float;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-interface {v0, v2, v4}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 1001
    .end local v2    # "k":Ljava/lang/String;
    .end local v3    # "v":Ljava/lang/Object;
    :cond_6
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1002
    return-void
.end method

.method public final breathDone(Landroid/content/Context;)Lkotlin/Pair;
    .locals 5
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 715
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 716
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "breathDonePkg"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v1

    .line 717
    :goto_0
    const-string v1, "breathDoneAt"

    const-wide/16 v3, 0x0

    invoke-interface {v0, v1, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 716
    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    return-object v1
.end method

.method public final breathEnabled(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 694
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "breathOn"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public final breathSeconds(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 701
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "breathSec"

    const/4 v2, 0x6

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final caps(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 609
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "caps"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    move-object v0, v2

    .line 610
    .local v0, "raw":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v1

    return-object v1

    .line 611
    :cond_1
    nop

    .line 612
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 613
    .local v1, "o":Lorg/json/JSONObject;
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v2, Ljava/util/Map;

    .line 614
    .local v2, "out":Ljava/util/Map;
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v3

    .line 615
    .local v3, "keys":Ljava/util/Iterator;
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 616
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 617
    .local v4, "k":Ljava/lang/String;
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 619
    .end local v4    # "k":Ljava/lang/String;
    :cond_2
    nop

    .end local v1    # "o":Lorg/json/JSONObject;
    .end local v2    # "out":Ljava/util/Map;
    .end local v3    # "keys":Ljava/util/Iterator;
    goto :goto_2

    .line 620
    :catchall_0
    move-exception v1

    .local v1, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v2

    .line 611
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v2
.end method

.method public final catCaps(Landroid/content/Context;)Ljava/util/Map;
    .locals 9
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 638
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "catCaps"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    move-object v0, v2

    .line 639
    .local v0, "raw":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v1

    return-object v1

    .line 640
    :cond_1
    nop

    .line 641
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 642
    .local v1, "o":Lorg/json/JSONObject;
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v2, Ljava/util/Map;

    .line 643
    .local v2, "out":Ljava/util/Map;
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v3

    .line 644
    .local v3, "keys":Ljava/util/Iterator;
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    .line 645
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 646
    .local v4, "k":Ljava/lang/String;
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v4}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_2

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    .line 2110
    .local v5, "it":I
    const/4 v6, 0x0

    .local v6, "$i$a$-let-FocusStore$catCaps$1":I
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    .line 646
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v2, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v5    # "it":I
    .end local v6    # "$i$a$-let-FocusStore$catCaps$1":I
    goto :goto_1

    .end local v4    # "k":Ljava/lang/String;
    :cond_2
    goto :goto_1

    .line 648
    :cond_3
    nop

    .end local v1    # "o":Lorg/json/JSONObject;
    .end local v2    # "out":Ljava/util/Map;
    .end local v3    # "keys":Ljava/util/Iterator;
    goto :goto_2

    .line 649
    :catchall_0
    move-exception v1

    .local v1, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v2

    .line 640
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v2
.end method

.method public final catOverrides(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 666
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "catOverride"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    move-object v0, v2

    .line 667
    .local v0, "raw":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v1

    return-object v1

    .line 668
    :cond_1
    nop

    .line 669
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 670
    .local v1, "o":Lorg/json/JSONObject;
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v2, Ljava/util/Map;

    .line 671
    .local v2, "out":Ljava/util/Map;
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v3

    .line 672
    .local v3, "keys":Ljava/util/Iterator;
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 673
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 674
    .local v4, "k":Ljava/lang/String;
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 676
    .end local v4    # "k":Ljava/lang/String;
    :cond_2
    nop

    .end local v1    # "o":Lorg/json/JSONObject;
    .end local v2    # "out":Ljava/util/Map;
    .end local v3    # "keys":Ljava/util/Iterator;
    goto :goto_2

    .line 677
    :catchall_0
    move-exception v1

    .local v1, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v2

    .line 668
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v2
.end method

.method public final earnRateMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 751
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "earnRate"

    const/16 v2, 0xa

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    const/4 v1, 0x5

    const/16 v2, 0x19

    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v0

    return v0
.end method

.method public final earnedEnabled(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 742
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "earnOn"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public final earnedTodayMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 759
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 760
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "earnDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    .line 761
    return v2

    .line 763
    :cond_0
    const-string v1, "earnTotal"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    return v1
.end method

.method public final ensureNight(Landroid/content/Context;JJ)Lcom/qnaiv/folddesktop/NightRecord;
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "winStart"    # J
    .param p4, "winEnd"    # J

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1109
    invoke-static {p2, p3}, Lcom/qnaiv/folddesktop/FocusKt;->focusDateStr(J)Ljava/lang/String;

    move-result-object v0

    .line 1110
    .local v0, "date":Ljava/lang/String;
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadNights(Landroid/content/Context;)Ljava/util/List;

    move-result-object v8

    .line 1111
    .local v8, "list":Ljava/util/List;
    move-object v1, v8

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 2156
    .local v2, "$i$f$firstOrNull":I
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element$iv":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/qnaiv/folddesktop/NightRecord;

    .local v5, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v6, 0x0

    .line 1111
    .local v6, "$i$a$-firstOrNull-FocusStore$ensureNight$1":I
    invoke-virtual {v5}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    .line 2156
    .end local v5    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v6    # "$i$a$-firstOrNull-FocusStore$ensureNight$1":I
    if-eqz v5, :cond_0

    goto :goto_0

    .line 2157
    .end local v4    # "element$iv":Ljava/lang/Object;
    :cond_1
    const/4 v4, 0x0

    .line 1111
    .end local v1    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$firstOrNull":I
    :goto_0
    check-cast v4, Lcom/qnaiv/folddesktop/NightRecord;

    if-eqz v4, :cond_2

    move-object v1, v4

    .line 2110
    .local v1, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v2, 0x0

    .line 1111
    .local v2, "$i$a$-let-FocusStore$ensureNight$2":I
    return-object v1

    .line 1112
    .end local v1    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v2    # "$i$a$-let-FocusStore$ensureNight$2":I
    :cond_2
    new-instance v9, Lcom/qnaiv/folddesktop/NightRecord;

    const/4 v7, 0x0

    move-object v1, v9

    move-object v2, v0

    move-wide v3, p2

    move-wide v5, p4

    invoke-direct/range {v1 .. v7}, Lcom/qnaiv/folddesktop/NightRecord;-><init>(Ljava/lang/String;JJI)V

    .line 1113
    .local v1, "rec":Lcom/qnaiv/folddesktop/NightRecord;
    move-object v2, v8

    check-cast v2, Ljava/util/Collection;

    invoke-static {v2, v1}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-direct {p0, p1, v2}, Lcom/qnaiv/folddesktop/FocusStore;->saveNights(Landroid/content/Context;Ljava/util/List;)V

    .line 1114
    return-object v1
.end method

.method public final getSYNC_SETTING_KEYS()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 965
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->SYNC_SETTING_KEYS:Ljava/util/Set;

    return-object v0
.end method

.method public final goalSets(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 851
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "goalSets"

    const/16 v2, 0x8

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final guardNeeded(Landroid/content/Context;)Z
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 872
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->restrictionNeeded(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoRunning(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/qnaiv/folddesktop/GateRules;->anyEnabled(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final lastEarnedMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 785
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 786
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "earnLastDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    .line 787
    return v2

    .line 789
    :cond_0
    const-string v1, "earnLastMin"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    return v1
.end method

.method public final loadNights(Landroid/content/Context;)Ljava/util/List;
    .locals 22
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/NightRecord;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1077
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "nights"

    const-string v3, ""

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v0

    :goto_0
    move-object v2, v3

    .line 1078
    .local v2, "raw":Ljava/lang/String;
    move-object v0, v2

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 1079
    :cond_1
    nop

    .line 1080
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 1081
    .local v0, "arr":Lorg/json/JSONArray;
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v3

    const/4 v4, 0x0

    invoke-static {v4, v3}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .local v3, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2146
    .local v4, "$i$f$map":I
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v5, Ljava/util/Collection;

    .local v5, "destination$iv$iv":Ljava/util/Collection;
    move-object v6, v3

    .local v6, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2147
    .local v7, "$i$f$mapTo":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    move-object v9, v8

    check-cast v9, Lkotlin/collections/IntIterator;

    invoke-virtual {v9}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v9

    .line 2148
    .local v9, "item$iv$iv":I
    move v10, v9

    .local v10, "it":I
    const/4 v11, 0x0

    .line 1082
    .local v11, "$i$a$-map-FocusStore$loadNights$1":I
    invoke-virtual {v0, v10}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v12

    .line 1083
    .local v12, "o":Lorg/json/JSONObject;
    new-instance v15, Lcom/qnaiv/folddesktop/NightRecord;

    .line 1084
    const-string v13, "d"

    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v13, "getString(...)"

    invoke-static {v14, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v13, "s"

    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v16

    .line 1085
    const-string v13, "e"

    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v18

    const-string v13, "v"

    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v20

    .line 1083
    move-object v13, v15

    move-object/from16 v21, v0

    move-object v0, v15

    .end local v0    # "arr":Lorg/json/JSONArray;
    .local v21, "arr":Lorg/json/JSONArray;
    move-wide/from16 v15, v16

    move-wide/from16 v17, v18

    move/from16 v19, v20

    invoke-direct/range {v13 .. v19}, Lcom/qnaiv/folddesktop/NightRecord;-><init>(Ljava/lang/String;JJI)V

    .line 1086
    nop

    .line 2148
    .end local v10    # "it":I
    .end local v11    # "$i$a$-map-FocusStore$loadNights$1":I
    .end local v12    # "o":Lorg/json/JSONObject;
    invoke-interface {v5, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, v21

    goto :goto_1

    .line 2149
    .end local v9    # "item$iv$iv":I
    .end local v21    # "arr":Lorg/json/JSONArray;
    .restart local v0    # "arr":Lorg/json/JSONArray;
    :cond_2
    move-object/from16 v21, v0

    .end local v0    # "arr":Lorg/json/JSONArray;
    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v6    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$mapTo":I
    .restart local v21    # "arr":Lorg/json/JSONArray;
    move-object v0, v5

    check-cast v0, Ljava/util/List;

    .line 2146
    nop

    .end local v3    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$map":I
    check-cast v0, Ljava/lang/Iterable;

    .line 1087
    nop

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 2150
    .local v3, "$i$f$sortedBy":I
    new-instance v4, Lcom/qnaiv/folddesktop/FocusStore$loadNights$$inlined$sortedBy$1;

    invoke-direct {v4}, Lcom/qnaiv/folddesktop/FocusStore$loadNights$$inlined$sortedBy$1;-><init>()V

    check-cast v4, Ljava/util/Comparator;

    invoke-static {v0, v4}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$sortedBy":I
    .end local v21    # "arr":Lorg/json/JSONArray;
    goto :goto_2

    .line 1088
    :catchall_0
    move-exception v0

    .local v0, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v4

    .line 1079
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v4
.end method

.method public final loadSessions(Landroid/content/Context;)Ljava/util/List;
    .locals 17
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/FocusSession;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 910
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "sessions"

    const-string v3, ""

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v0

    :goto_0
    move-object v2, v3

    .line 911
    .local v2, "raw":Ljava/lang/String;
    move-object v0, v2

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 912
    :cond_1
    nop

    .line 913
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 914
    .local v0, "arr":Lorg/json/JSONArray;
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v3

    const/4 v4, 0x0

    invoke-static {v4, v3}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .local v3, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2115
    .local v4, "$i$f$map":I
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v5, Ljava/util/Collection;

    .local v5, "destination$iv$iv":Ljava/util/Collection;
    move-object v6, v3

    .local v6, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2116
    .local v7, "$i$f$mapTo":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    move-object v9, v8

    check-cast v9, Lkotlin/collections/IntIterator;

    invoke-virtual {v9}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v9

    .line 2117
    .local v9, "item$iv$iv":I
    move v10, v9

    .local v10, "it":I
    const/4 v11, 0x0

    .line 915
    .local v11, "$i$a$-map-FocusStore$loadSessions$1":I
    invoke-virtual {v0, v10}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v12

    .line 916
    .local v12, "o":Lorg/json/JSONObject;
    new-instance v13, Lcom/qnaiv/folddesktop/FocusSession;

    .line 917
    const-string v14, "t"

    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v14

    move-object/from16 v16, v0

    .end local v0    # "arr":Lorg/json/JSONArray;
    .local v16, "arr":Lorg/json/JSONArray;
    const-string v0, "m"

    invoke-virtual {v12, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    const-string v1, "s"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 916
    invoke-direct {v13, v14, v15, v0, v1}, Lcom/qnaiv/folddesktop/FocusSession;-><init>(JII)V

    .line 918
    nop

    .line 2117
    .end local v10    # "it":I
    .end local v11    # "$i$a$-map-FocusStore$loadSessions$1":I
    .end local v12    # "o":Lorg/json/JSONObject;
    invoke-interface {v5, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p1

    move-object/from16 v0, v16

    goto :goto_1

    .line 2118
    .end local v9    # "item$iv$iv":I
    .end local v16    # "arr":Lorg/json/JSONArray;
    .restart local v0    # "arr":Lorg/json/JSONArray;
    :cond_2
    move-object/from16 v16, v0

    .end local v0    # "arr":Lorg/json/JSONArray;
    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v6    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$mapTo":I
    .restart local v16    # "arr":Lorg/json/JSONArray;
    move-object v0, v5

    check-cast v0, Ljava/util/List;

    .line 2115
    nop

    .end local v3    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$map":I
    check-cast v0, Ljava/lang/Iterable;

    .line 919
    nop

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 2119
    .local v1, "$i$f$sortedBy":I
    new-instance v3, Lcom/qnaiv/folddesktop/FocusStore$loadSessions$$inlined$sortedBy$1;

    invoke-direct {v3}, Lcom/qnaiv/folddesktop/FocusStore$loadSessions$$inlined$sortedBy$1;-><init>()V

    check-cast v3, Ljava/util/Comparator;

    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$sortedBy":I
    .end local v16    # "arr":Lorg/json/JSONArray;
    goto :goto_2

    .line 920
    :catchall_0
    move-exception v0

    .local v0, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    .line 912
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v3
.end method

.method public final markBreathDone(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "pkg"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pkg"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 721
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 722
    const-string v1, "breathDonePkg"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 723
    const-string v1, "breathDoneAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 724
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 725
    return-void
.end method

.method public final materializeNights(Landroid/content/Context;)V
    .locals 27
    .param p1, "context"    # Landroid/content/Context;

    move-object/from16 v1, p1

    const-string v0, "context"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1135
    nop

    .line 1136
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightOn(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1137
    :cond_0
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "nightSince"

    const-wide/16 v3, 0x0

    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v5

    .line 1138
    .local v5, "since":J
    cmp-long v0, v5, v3

    if-nez v0, :cond_1

    return-void

    .line 1139
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    .line 1140
    .local v2, "now":J
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadNights(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2164
    .local v4, "$i$f$map":I
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v0, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination$iv$iv":Ljava/util/Collection;
    move-object v8, v0

    .local v8, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 2165
    .local v9, "$i$f$mapTo":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .line 2166
    .local v11, "item$iv$iv":Ljava/lang/Object;
    move-object v12, v11

    check-cast v12, Lcom/qnaiv/folddesktop/NightRecord;

    .local v12, "it":Lcom/qnaiv/folddesktop/NightRecord;
    const/4 v13, 0x0

    .line 1140
    .local v13, "$i$a$-map-FocusStore$materializeNights$existing$1":I
    invoke-virtual {v12}, Lcom/qnaiv/folddesktop/NightRecord;->getDate()Ljava/lang/String;

    move-result-object v14

    .line 2166
    .end local v12    # "it":Lcom/qnaiv/folddesktop/NightRecord;
    .end local v13    # "$i$a$-map-FocusStore$materializeNights$existing$1":I
    invoke-interface {v7, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2167
    .end local v11    # "item$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v7    # "destination$iv$iv":Ljava/util/Collection;
    .end local v8    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$mapTo":I
    check-cast v7, Ljava/util/List;

    .line 2164
    nop

    .end local v0    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$map":I
    check-cast v7, Ljava/lang/Iterable;

    .line 1140
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    .line 1141
    .local v0, "existing":Ljava/util/Set;
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadNights(Landroid/content/Context;)Ljava/util/List;

    move-result-object v4

    .line 1142
    .local v4, "list":Ljava/util/List;
    const/4 v7, 0x0

    .line 1150
    .local v7, "changed":Z
    move-object v8, v0

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 1151
    .local v8, "covered":Ljava/util/Set;
    const/16 v9, -0xe

    .local v9, "dayOff":I
    :goto_1
    const/4 v10, 0x1

    if-ge v9, v10, :cond_9

    .line 1152
    :try_start_1
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_8

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lkotlin/Pair;

    invoke-virtual {v11}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    .local v12, "sMin":I
    invoke-virtual {v11}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    .line 1153
    .local v11, "eMin":I
    if-eq v12, v11, :cond_7

    .line 1154
    invoke-static {v9}, Lcom/qnaiv/folddesktop/NowHomeKt;->dayStartMs(I)J

    move-result-wide v13

    move-object v15, v0

    .end local v0    # "existing":Ljava/util/Set;
    .local v15, "existing":Ljava/util/Set;
    int-to-long v0, v12

    const-wide/32 v16, 0xea60

    mul-long v0, v0, v16

    add-long/2addr v13, v0

    .line 1155
    .local v13, "start":J
    invoke-static {v9}, Lcom/qnaiv/folddesktop/NowHomeKt;->dayStartMs(I)J

    move-result-wide v0

    move/from16 v25, v9

    move-object/from16 v26, v10

    .end local v9    # "dayOff":I
    .local v25, "dayOff":I
    int-to-long v9, v11

    mul-long v9, v9, v16

    add-long/2addr v0, v9

    .line 1156
    .local v0, "end":J
    cmp-long v9, v0, v13

    if-gtz v9, :cond_3

    const-wide/32 v9, 0x5265c00

    add-long/2addr v0, v9

    .line 1157
    :cond_3
    cmp-long v9, v13, v5

    if-ltz v9, :cond_6

    cmp-long v9, v0, v2

    if-lez v9, :cond_4

    move-wide/from16 v16, v2

    goto :goto_3

    .line 1158
    :cond_4
    invoke-static {v13, v14}, Lcom/qnaiv/folddesktop/FocusKt;->focusDateStr(J)Ljava/lang/String;

    move-result-object v9

    .line 1159
    .local v9, "date":Ljava/lang/String;
    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5

    .line 1160
    move-object v10, v8

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1161
    move-object v10, v4

    check-cast v10, Ljava/util/Collection;

    move-wide/from16 v16, v2

    .end local v2    # "now":J
    .local v16, "now":J
    new-instance v2, Lcom/qnaiv/folddesktop/NightRecord;

    const/16 v24, 0x0

    move-object/from16 v18, v2

    move-object/from16 v19, v9

    move-wide/from16 v20, v13

    move-wide/from16 v22, v0

    invoke-direct/range {v18 .. v24}, Lcom/qnaiv/folddesktop/NightRecord;-><init>(Ljava/lang/String;JJI)V

    invoke-static {v10, v2}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v4, v2

    .line 1162
    const/4 v7, 0x1

    move-object/from16 v1, p1

    move-object v0, v15

    move-wide/from16 v2, v16

    move/from16 v9, v25

    move-object/from16 v10, v26

    .end local v0    # "end":J
    .end local v9    # "date":Ljava/lang/String;
    .end local v11    # "eMin":I
    .end local v12    # "sMin":I
    .end local v13    # "start":J
    goto/16 :goto_2

    .line 1159
    .end local v16    # "now":J
    .restart local v0    # "end":J
    .restart local v2    # "now":J
    .restart local v9    # "date":Ljava/lang/String;
    .restart local v11    # "eMin":I
    .restart local v12    # "sMin":I
    .restart local v13    # "start":J
    :cond_5
    move-wide/from16 v16, v2

    .end local v2    # "now":J
    .restart local v16    # "now":J
    goto :goto_3

    .line 1157
    .end local v9    # "date":Ljava/lang/String;
    .end local v16    # "now":J
    .restart local v2    # "now":J
    :cond_6
    move-wide/from16 v16, v2

    .end local v2    # "now":J
    .restart local v16    # "now":J
    goto :goto_3

    .line 1153
    .end local v13    # "start":J
    .end local v15    # "existing":Ljava/util/Set;
    .end local v16    # "now":J
    .end local v25    # "dayOff":I
    .local v0, "existing":Ljava/util/Set;
    .restart local v2    # "now":J
    .local v9, "dayOff":I
    :cond_7
    move-object v15, v0

    move-wide/from16 v16, v2

    move/from16 v25, v9

    move-object/from16 v26, v10

    .line 1152
    .end local v0    # "existing":Ljava/util/Set;
    .end local v2    # "now":J
    .end local v9    # "dayOff":I
    .end local v11    # "eMin":I
    .end local v12    # "sMin":I
    .restart local v15    # "existing":Ljava/util/Set;
    .restart local v16    # "now":J
    .restart local v25    # "dayOff":I
    :goto_3
    move-object/from16 v1, p1

    move-object v0, v15

    move-wide/from16 v2, v16

    move/from16 v9, v25

    move-object/from16 v10, v26

    goto/16 :goto_2

    .line 1151
    .end local v15    # "existing":Ljava/util/Set;
    .end local v16    # "now":J
    .end local v25    # "dayOff":I
    .restart local v0    # "existing":Ljava/util/Set;
    .restart local v2    # "now":J
    .restart local v9    # "dayOff":I
    :cond_8
    move-object v15, v0

    move-wide/from16 v16, v2

    move/from16 v25, v9

    .end local v0    # "existing":Ljava/util/Set;
    .end local v2    # "now":J
    .end local v9    # "dayOff":I
    .restart local v15    # "existing":Ljava/util/Set;
    .restart local v16    # "now":J
    .restart local v25    # "dayOff":I
    add-int/lit8 v9, v25, 0x1

    move-object/from16 v1, p1

    .end local v25    # "dayOff":I
    .restart local v9    # "dayOff":I
    goto/16 :goto_1

    .line 1166
    .end local v4    # "list":Ljava/util/List;
    .end local v5    # "since":J
    .end local v7    # "changed":Z
    .end local v8    # "covered":Ljava/util/Set;
    .end local v9    # "dayOff":I
    .end local v15    # "existing":Ljava/util/Set;
    .end local v16    # "now":J
    :catchall_0
    move-exception v0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    goto :goto_4

    .line 1151
    .restart local v0    # "existing":Ljava/util/Set;
    .restart local v2    # "now":J
    .restart local v4    # "list":Ljava/util/List;
    .restart local v5    # "since":J
    .restart local v7    # "changed":Z
    .restart local v8    # "covered":Ljava/util/Set;
    .restart local v9    # "dayOff":I
    :cond_9
    move-object v15, v0

    move-wide/from16 v16, v2

    move/from16 v25, v9

    .line 1165
    .end local v0    # "existing":Ljava/util/Set;
    .end local v2    # "now":J
    .end local v9    # "dayOff":I
    .restart local v15    # "existing":Ljava/util/Set;
    .restart local v16    # "now":J
    if-eqz v7, :cond_a

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    :try_start_2
    invoke-direct {v1, v2, v4}, Lcom/qnaiv/folddesktop/FocusStore;->saveNights(Landroid/content/Context;Ljava/util/List;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .end local v4    # "list":Ljava/util/List;
    .end local v5    # "since":J
    .end local v7    # "changed":Z
    .end local v8    # "covered":Ljava/util/Set;
    .end local v15    # "existing":Ljava/util/Set;
    .end local v16    # "now":J
    goto :goto_4

    .line 1166
    :catchall_1
    move-exception v0

    goto :goto_4

    .line 1165
    .restart local v4    # "list":Ljava/util/List;
    .restart local v5    # "since":J
    .restart local v7    # "changed":Z
    .restart local v8    # "covered":Ljava/util/Set;
    .restart local v15    # "existing":Ljava/util/Set;
    .restart local v16    # "now":J
    :cond_a
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    goto :goto_4

    .line 1166
    .end local v4    # "list":Ljava/util/List;
    .end local v5    # "since":J
    .end local v7    # "changed":Z
    .end local v8    # "covered":Ljava/util/Set;
    .end local v15    # "existing":Ljava/util/Set;
    .end local v16    # "now":J
    :catchall_2
    move-exception v0

    move-object v2, v1

    move-object/from16 v1, p0

    .line 1167
    :goto_4
    return-void
.end method

.method public final mediaLog(Landroid/content/Context;)Lkotlin/Pair;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 830
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 831
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "mediaDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    move-object v1, v2

    .line 832
    :cond_0
    const-string v3, "mediaLog"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v3

    .line 831
    :goto_0
    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    return-object v1
.end method

.method public final minutesOnDay(Landroid/content/Context;J)I
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "dayStart"    # J

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1070
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadSessions(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 1071
    nop

    .local v0, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 2143
    .local v2, "$i$f$filter":I
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .local v3, "destination$iv$iv":Ljava/util/Collection;
    move-object v4, v0

    .local v4, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2144
    .local v5, "$i$f$filterTo":I
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .local v7, "element$iv$iv":Ljava/lang/Object;
    move-object v9, v7

    check-cast v9, Lcom/qnaiv/folddesktop/FocusSession;

    .local v9, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v10, 0x0

    .line 1071
    .local v10, "$i$a$-filter-FocusStore$minutesOnDay$1":I
    const-wide/32 v11, 0x5265c00

    add-long v11, p2, v11

    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v13

    cmp-long v15, p2, v13

    if-gtz v15, :cond_1

    cmp-long v11, v13, v11

    if-gez v11, :cond_1

    const/4 v8, 0x1

    .line 2144
    .end local v9    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v10    # "$i$a$-filter-FocusStore$minutesOnDay$1":I
    :cond_1
    if-eqz v8, :cond_0

    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2145
    .end local v7    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v3    # "destination$iv$iv":Ljava/util/Collection;
    .end local v4    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filterTo":I
    check-cast v3, Ljava/util/List;

    .line 2143
    nop

    .end local v0    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$filter":I
    check-cast v3, Ljava/lang/Iterable;

    .line 1072
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/qnaiv/folddesktop/FocusSession;

    .line 2110
    nop

    .local v2, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v3, 0x0

    .line 1072
    .local v3, "$i$a$-sumOfInt-FocusStore$minutesOnDay$2":I
    invoke-virtual {v2}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v2

    .end local v2    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v3    # "$i$a$-sumOfInt-FocusStore$minutesOnDay$2":I
    add-int/2addr v8, v2

    goto :goto_1

    :cond_3
    return v8
.end method

.method public final nextNightStart(Landroid/content/Context;J)Ljava/lang/Long;
    .locals 12
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "now"    # J

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 585
    const/4 v0, 0x0

    .line 586
    .local v0, "best":Ljava/lang/Long;
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .local v3, "sMin":I
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    .line 587
    .local v2, "eMin":I
    if-eq v3, v2, :cond_0

    .line 588
    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Integer;

    const/4 v5, 0x0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    .line 589
    .local v5, "dayOff":I
    invoke-static {v5}, Lcom/qnaiv/folddesktop/NowHomeKt;->dayStartMs(I)J

    move-result-wide v6

    int-to-long v8, v3

    const-wide/32 v10, 0xea60

    mul-long/2addr v8, v10

    add-long/2addr v6, v8

    .line 590
    .local v6, "start":J
    cmp-long v8, v6, p2

    if-ltz v8, :cond_1

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v8, v6, v8

    if-gez v8, :cond_1

    .line 591
    :cond_2
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    .end local v5    # "dayOff":I
    .end local v6    # "start":J
    goto :goto_0

    .line 595
    .end local v2    # "eMin":I
    .end local v3    # "sMin":I
    :cond_3
    return-object v0
.end method

.method public final nightActive(Landroid/content/Context;J)Z
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "now"    # J

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 905
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightOn(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2, p3}, Lcom/qnaiv/folddesktop/FocusStore;->windowContaining(Landroid/content/Context;J)Lkotlin/Pair;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final nightEndMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 570
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    goto :goto_0

    .line 571
    :cond_0
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "nightEnd"

    const/16 v2, 0x186

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    :goto_0
    return v0
.end method

.method public final nightOn(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 511
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "nightOn"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public final nightStartMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 566
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    goto :goto_0

    .line 567
    :cond_0
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "nightStart"

    const/16 v2, 0x582

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    :goto_0
    return v0
.end method

.method public final nightWindows(Landroid/content/Context;)Ljava/util/List;
    .locals 14
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 533
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "nightWindows"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 534
    .local v0, "raw":Ljava/lang/String;
    if-eqz v0, :cond_1

    .line 535
    nop

    .line 536
    :try_start_0
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 537
    .local v1, "arr":Lorg/json/JSONArray;
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v3, v2}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .local v2, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 2099
    .local v3, "$i$f$map":I
    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v4, Ljava/util/Collection;

    .local v4, "destination$iv$iv":Ljava/util/Collection;
    move-object v5, v2

    .local v5, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 2100
    .local v6, "$i$f$mapTo":I
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    move-object v8, v7

    check-cast v8, Lkotlin/collections/IntIterator;

    invoke-virtual {v8}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v8

    .line 2101
    .local v8, "item$iv$iv":I
    move v9, v8

    .local v9, "it":I
    const/4 v10, 0x0

    .line 538
    .local v10, "$i$a$-map-FocusStore$nightWindows$1":I
    invoke-virtual {v1, v9}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v11

    .line 539
    .local v11, "o":Lorg/json/JSONObject;
    const-string v12, "s"

    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const-string v13, "e"

    invoke-virtual {v11, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v13

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v12

    .line 2101
    .end local v9    # "it":I
    .end local v10    # "$i$a$-map-FocusStore$nightWindows$1":I
    .end local v11    # "o":Lorg/json/JSONObject;
    invoke-interface {v4, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2102
    .end local v8    # "item$iv$iv":I
    :cond_0
    nop

    .end local v4    # "destination$iv$iv":Ljava/util/Collection;
    .end local v5    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$mapTo":I
    check-cast v4, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2099
    nop

    .end local v1    # "arr":Lorg/json/JSONArray;
    .end local v2    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$map":I
    goto :goto_1

    .line 541
    :catchall_0
    move-exception v1

    .local v1, "t":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v4

    .line 535
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_1
    return-object v4

    .line 543
    :cond_1
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "nightStart"

    const/16 v3, 0x582

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    .line 544
    .local v1, "sMin":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "nightEnd"

    const/16 v4, 0x186

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    .line 545
    .local v2, "eMin":I
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    return-object v3
.end method

.method public final pomoBreakMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 845
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pomoBreak"

    const/4 v2, 0x5

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final pomoFocusMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 842
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pomoFocus"

    const/16 v2, 0x19

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final pomoOrigin(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1339
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmOrigin"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    return-object v2
.end method

.method public final pomoPause(Landroid/content/Context;)V
    .locals 8
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1289
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseEnd(Landroid/content/Context;)J

    move-result-wide v0

    .line 1290
    .local v0, "end":J
    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    return-void

    .line 1291
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long v4, v0, v4

    invoke-static {v4, v5, v2, v3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(JJ)J

    move-result-wide v4

    .line 1292
    .local v4, "remain":J
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v6

    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    .line 1293
    const-string v7, "pmPaused"

    invoke-interface {v6, v7, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    const-string v7, "pmEnd"

    invoke-interface {v6, v7, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1294
    const-string v3, "pmUpdatedAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-interface {v2, v3, v6, v7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1295
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1298
    sget-object v2, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v2, p1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 1299
    return-void
.end method

.method public final pomoPausedMs(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1191
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmPaused"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final pomoPhase(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1182
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmPhase"

    const-string v2, "idle"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    return-object v2
.end method

.method public final pomoPhaseEnd(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1185
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmEnd"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final pomoPhaseMin(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1188
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmMin"

    const/16 v2, 0x19

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final pomoPlans(Landroid/content/Context;)Ljava/util/List;
    .locals 19
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1225
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "pmPlanDate"

    const-string v3, ""

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    move-object v0, v3

    .line 1226
    .local v0, "date":Ljava/lang/String;
    :cond_0
    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v2

    return-object v2

    .line 1227
    :cond_1
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v4, "pmPlans"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    move-object v3, v2

    :goto_0
    move-object v2, v3

    .line 1228
    .local v2, "raw":Ljava/lang/String;
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    const/4 v9, 0x1

    new-array v4, v9, [Ljava/lang/String;

    const-string v5, ","

    const/4 v10, 0x0

    aput-object v5, v4, v10

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 1229
    nop

    .local v3, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2168
    .local v4, "$i$f$mapNotNull":I
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    check-cast v5, Ljava/util/Collection;

    .local v5, "destination$iv$iv":Ljava/util/Collection;
    move-object v6, v3

    .local v6, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2176
    .local v7, "$i$f$mapNotNullTo":I
    move-object v8, v6

    .local v8, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 2177
    .local v11, "$i$f$forEach":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_4

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .local v13, "element$iv$iv$iv":Ljava/lang/Object;
    move-object v14, v13

    .local v14, "element$iv$iv":Ljava/lang/Object;
    const/4 v15, 0x0

    .line 2176
    .local v15, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v16, v14

    check-cast v16, Ljava/lang/String;

    .local v16, "it":Ljava/lang/String;
    const/16 v17, 0x0

    .line 1229
    .local v17, "$i$a$-mapNotNull-FocusStore$pomoPlans$1":I
    move-object/from16 v18, v16

    check-cast v18, Ljava/lang/CharSequence;

    invoke-static/range {v18 .. v18}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v18

    invoke-static/range {v18 .. v18}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v16

    .line 2176
    .end local v16    # "it":Ljava/lang/String;
    .end local v17    # "$i$a$-mapNotNull-FocusStore$pomoPlans$1":I
    if-eqz v16, :cond_3

    move-object/from16 v17, v16

    .line 2178
    .local v17, "it$iv$iv":Ljava/lang/Object;
    const/16 v16, 0x0

    .line 2176
    .local v16, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    move-object/from16 v9, v17

    .end local v17    # "it$iv$iv":Ljava/lang/Object;
    .local v9, "it$iv$iv":Ljava/lang/Object;
    invoke-interface {v5, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 2177
    .end local v9    # "it$iv$iv":Ljava/lang/Object;
    .end local v14    # "element$iv$iv":Ljava/lang/Object;
    .end local v15    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    .end local v16    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    :cond_3
    const/4 v9, 0x1

    .end local v13    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_1

    .line 2179
    :cond_4
    nop

    .line 2180
    .end local v8    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$forEach":I
    nop

    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v6    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$mapNotNullTo":I
    check-cast v5, Ljava/util/List;

    .line 2168
    nop

    .end local v3    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$mapNotNull":I
    check-cast v5, Ljava/lang/Iterable;

    .line 1230
    move-object v3, v5

    .local v3, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 2181
    .local v4, "$i$f$filter":I
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    check-cast v5, Ljava/util/Collection;

    .restart local v5    # "destination$iv$iv":Ljava/util/Collection;
    move-object v6, v3

    .local v6, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2182
    .local v7, "$i$f$filterTo":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_5
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element$iv$iv":Ljava/lang/Object;
    move-object v11, v9

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    .local v11, "it":I
    const/4 v12, 0x0

    .line 1230
    .local v12, "$i$a$-filter-FocusStore$pomoPlans$2":I
    if-ltz v11, :cond_6

    const/16 v13, 0x5a0

    if-ge v11, v13, :cond_6

    const/4 v11, 0x1

    goto :goto_3

    :cond_6
    move v11, v10

    .line 2182
    .end local v11    # "it":I
    .end local v12    # "$i$a$-filter-FocusStore$pomoPlans$2":I
    :goto_3
    if-eqz v11, :cond_5

    invoke-interface {v5, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 2183
    .end local v9    # "element$iv$iv":Ljava/lang/Object;
    :cond_7
    nop

    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v6    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$filterTo":I
    check-cast v5, Ljava/util/List;

    .line 2181
    nop

    .end local v3    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$filter":I
    check-cast v5, Ljava/lang/Iterable;

    .line 1231
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    .line 1228
    return-object v3
.end method

.method public final pomoResume(Landroid/content/Context;)V
    .locals 8
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1302
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPausedMs(Landroid/content/Context;)J

    move-result-wide v0

    .line 1303
    .local v0, "remain":J
    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-gtz v4, :cond_0

    return-void

    .line 1304
    :cond_0
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 1305
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    add-long/2addr v5, v0

    const-string v7, "pmEnd"

    invoke-interface {v4, v7, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 1306
    const-string v5, "pmPaused"

    invoke-interface {v4, v5, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1307
    const-string v3, "pmUpdatedAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1308
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1311
    sget-object v2, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v2, p1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 1312
    return-void
.end method

.method public final pomoRoundIdx(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1206
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmRound"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final pomoRoundSets(Landroid/content/Context;)I
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 848
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pomoRound"

    const/4 v2, 0x4

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final pomoRunning(Landroid/content/Context;)Z
    .locals 7
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1199
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 1200
    .local v0, "phase":Ljava/lang/String;
    const-string v1, "focus"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-string v1, "break"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    return v2

    .line 1201
    :cond_0
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPausedMs(Landroid/content/Context;)J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v1, v3, v5

    if-lez v1, :cond_1

    return v2

    .line 1202
    :cond_1
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseEnd(Landroid/content/Context;)J

    move-result-wide v3

    cmp-long v1, v3, v5

    if-lez v1, :cond_2

    const/4 v2, 0x1

    :cond_2
    return v2
.end method

.method public final pomoSetsToday(Landroid/content/Context;)I
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1212
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmSetsDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    move-object v0, v2

    .line 1213
    .local v0, "d":Ljava/lang/String;
    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    .line 1214
    :cond_1
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v3, "pmSets"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    return v1
.end method

.method public final pomoStartBreak(Landroid/content/Context;)V
    .locals 8
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1276
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 1277
    .local v0, "now":J
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoBreakMin(Landroid/content/Context;)I

    move-result v2

    .line 1278
    .local v2, "min":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1279
    const-string v4, "pmPhase"

    const-string v5, "break"

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1280
    int-to-long v4, v2

    const-wide/32 v6, 0xea60

    mul-long/2addr v4, v6

    add-long/2addr v4, v0

    const-string v6, "pmEnd"

    invoke-interface {v3, v6, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1281
    const-string v4, "pmMin"

    invoke-interface {v3, v4, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1282
    const-string v4, "pmPaused"

    const-wide/16 v5, 0x0

    invoke-interface {v3, v4, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1283
    const-string v4, "pmStart"

    invoke-interface {v3, v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1284
    const-string v4, "pmUpdatedAt"

    invoke-interface {v3, v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 1285
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1286
    return-void
.end method

.method public final pomoStartFocus(Landroid/content/Context;I)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "minutes"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1254
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 1255
    .local v0, "now":J
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1256
    const-string v3, "pmPhase"

    const-string v4, "focus"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1257
    int-to-long v3, p2

    const-wide/32 v5, 0xea60

    mul-long/2addr v3, v5

    add-long/2addr v3, v0

    const-string v5, "pmEnd"

    invoke-interface {v2, v5, v3, v4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1258
    const-string v3, "pmMin"

    invoke-interface {v2, v3, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1259
    const-string v3, "pmPaused"

    const-wide/16 v4, 0x0

    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1260
    const-string v3, "pmStart"

    invoke-interface {v2, v3, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1266
    sget-object v3, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v3, p1}, Lcom/qnaiv/folddesktop/SyncStore;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "pmOrigin"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1267
    const-string v3, "pmUpdatedAt"

    invoke-interface {v2, v3, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 1268
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1272
    sget-object v2, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v2, p1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 1273
    return-void
.end method

.method public final pomoStartMs(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1209
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmStart"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final pomoStop(Landroid/content/Context;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1315
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1316
    const-string v1, "pmPhase"

    const-string v2, "idle"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1317
    const-string v1, "pmEnd"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "pmPaused"

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1318
    const-string v1, "pmRound"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1319
    const-string v1, "pmUpdatedAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1320
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1321
    sget-object v0, Lcom/qnaiv/folddesktop/FocusGuardService;->Companion:Lcom/qnaiv/folddesktop/FocusGuardService$Companion;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/FocusGuardService$Companion;->sync(Landroid/content/Context;)V

    .line 1322
    return-void
.end method

.method public final pomoUpdatedAt(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1342
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "pmUpdatedAt"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final poolRemainingMin(Landroid/content/Context;)I
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 822
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->poolRemainingSec(Landroid/content/Context;)J

    move-result-wide v0

    const/16 v2, 0x3c

    int-to-long v2, v2

    div-long/2addr v0, v2

    long-to-int v0, v0

    return v0
.end method

.method public final poolRemainingSec(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 818
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->earnedTodayMin(Landroid/content/Context;)I

    move-result v0

    int-to-long v0, v0

    const-wide/16 v2, 0x3c

    mul-long/2addr v0, v2

    .line 819
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->poolUsedSecToday(Landroid/content/Context;)J

    move-result-wide v2

    .line 818
    sub-long/2addr v0, v2

    .line 819
    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public final poolUsedSecToday(Landroid/content/Context;)J
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 799
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 800
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "poolDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-wide/16 v2, 0x0

    if-nez v1, :cond_0

    .line 801
    return-wide v2

    .line 803
    :cond_0
    const-string v1, "poolUsedSec"

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v1

    return-wide v1
.end method

.method public final removePomoPlan(Landroid/content/Context;I)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "minuteOfDay"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1243
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPlans(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->minus(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/qnaiv/folddesktop/FocusStore;->savePomoPlans(Landroid/content/Context;Ljava/util/List;)V

    .line 1244
    return-void
.end method

.method public final removeSession(Landroid/content/Context;Lcom/qnaiv/folddesktop/FocusSession;)V
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "target"    # Lcom/qnaiv/folddesktop/FocusSession;

    move-object/from16 v0, p1

    const-string v1, "context"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "target"

    move-object/from16 v2, p2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1016
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadSessions(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->toMutableList(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    .line 1017
    .local v1, "list":Ljava/util/List;
    move-object v3, v1

    .local v3, "$this$indexOfFirst$iv":Ljava/util/List;
    const/4 v4, 0x0

    .line 2131
    .local v4, "$i$f$indexOfFirst":I
    const/4 v5, 0x0

    .line 2132
    .local v5, "index$iv":I
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 2133
    .local v7, "item$iv":Ljava/lang/Object;
    move-object v9, v7

    check-cast v9, Lcom/qnaiv/folddesktop/FocusSession;

    .local v9, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v10, 0x0

    .line 1018
    .local v10, "$i$a$-indexOfFirst-FocusStore$removeSession$idx$1":I
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v11

    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v13

    cmp-long v11, v11, v13

    if-nez v11, :cond_0

    .line 1019
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v11

    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getMinutes()I

    move-result v12

    if-ne v11, v12, :cond_0

    .line 1020
    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v11

    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v12

    if-ne v11, v12, :cond_0

    const/4 v11, 0x1

    goto :goto_1

    :cond_0
    move v11, v8

    .line 2133
    .end local v9    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v10    # "$i$a$-indexOfFirst-FocusStore$removeSession$idx$1":I
    :goto_1
    if-eqz v11, :cond_1

    .line 2134
    goto :goto_2

    .line 2135
    :cond_1
    nop

    .end local v7    # "item$iv":Ljava/lang/Object;
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 2137
    :cond_2
    const/4 v6, -0x1

    move v5, v6

    .line 1017
    .end local v3    # "$this$indexOfFirst$iv":Ljava/util/List;
    .end local v4    # "$i$f$indexOfFirst":I
    .end local v5    # "index$iv":I
    :goto_2
    move v3, v5

    .line 1022
    .local v3, "idx":I
    if-gez v3, :cond_3

    return-void

    .line 1023
    :cond_3
    invoke-interface {v1, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 1024
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4}, Lorg/json/JSONArray;-><init>()V

    .line 1025
    .local v4, "arr":Lorg/json/JSONArray;
    move-object v5, v1

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 2138
    .local v6, "$i$f$forEach":I
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element$iv":Ljava/lang/Object;
    move-object v10, v9

    check-cast v10, Lcom/qnaiv/folddesktop/FocusSession;

    .local v10, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v11, 0x0

    .line 1026
    .local v11, "$i$a$-forEach-FocusStore$removeSession$1":I
    nop

    .line 1027
    new-instance v12, Lorg/json/JSONObject;

    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    const-string v13, "t"

    invoke-virtual {v10}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v14

    invoke-virtual {v12, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v12

    .line 1028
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

    .line 1026
    invoke-virtual {v4, v12}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 1030
    nop

    .line 2138
    .end local v10    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v11    # "$i$a$-forEach-FocusStore$removeSession$1":I
    nop

    .end local v9    # "element$iv":Ljava/lang/Object;
    goto :goto_3

    .line 2139
    :cond_4
    nop

    .line 1031
    .end local v5    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$forEach":I
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v5

    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    const-string v6, "sessions"

    invoke-virtual {v4}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v6, v7}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    invoke-interface {v5}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1032
    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v5

    invoke-static {v5, v6}, Lcom/qnaiv/folddesktop/FocusKt;->focusDateStr(J)Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    return-void

    .line 1033
    :cond_5
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->earnedEnabled(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_6

    .line 1034
    nop

    .line 1035
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->earnRateMin(Landroid/content/Context;)I

    move-result v5

    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v6

    mul-int/2addr v5, v6

    .line 1034
    move-object/from16 v6, p0

    invoke-virtual {v6, v0, v5}, Lcom/qnaiv/folddesktop/FocusStore;->subtractEarned(Landroid/content/Context;I)V

    goto :goto_4

    .line 1033
    :cond_6
    move-object/from16 v6, p0

    .line 1038
    :goto_4
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v5

    .line 1039
    .local v5, "s":Landroid/content/SharedPreferences;
    const-string v7, "pmSetsDate"

    const-string v9, ""

    invoke-interface {v5, v7, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v9

    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    .line 1040
    const-string v7, "pmSets"

    invoke-interface {v5, v7, v8}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v9

    .line 1041
    .local v9, "prev":I
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v10

    .line 1043
    nop

    .line 1044
    invoke-virtual/range {p2 .. p2}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v11

    sub-int v11, v9, v11

    invoke-static {v11, v8}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v8

    .line 1042
    invoke-interface {v10, v7, v8}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    .line 1046
    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1048
    .end local v9    # "prev":I
    :cond_7
    return-void
.end method

.method public final replaceSessions(Landroid/content/Context;Ljava/util/List;)V
    .locals 17
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "list"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/qnaiv/folddesktop/FocusSession;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p2

    const-string v1, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "list"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 943
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 944
    .local v3, "now":J
    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2125
    .local v5, "$i$f$filter":I
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    check-cast v6, Ljava/util/Collection;

    .local v6, "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v1

    .local v7, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 2126
    .local v8, "$i$f$filterTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_0
    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .local v10, "element$iv$iv":Ljava/lang/Object;
    move-object v11, v10

    check-cast v11, Lcom/qnaiv/folddesktop/FocusSession;

    .local v11, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v12, 0x0

    .line 944
    .local v12, "$i$a$-filter-FocusStore$replaceSessions$kept$1":I
    invoke-virtual {v11}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v13

    sub-long v13, v3, v13

    const-wide v15, 0x39ef8b000L

    cmp-long v13, v13, v15

    if-gez v13, :cond_1

    const/4 v13, 0x1

    goto :goto_1

    :cond_1
    const/4 v13, 0x0

    .line 2126
    .end local v11    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v12    # "$i$a$-filter-FocusStore$replaceSessions$kept$1":I
    :goto_1
    if-eqz v13, :cond_0

    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2127
    .end local v10    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v6    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filterTo":I
    check-cast v6, Ljava/util/List;

    .line 2125
    nop

    .end local v1    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filter":I
    check-cast v6, Ljava/lang/Iterable;

    .line 945
    move-object v1, v6

    .local v1, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2128
    .local v5, "$i$f$sortedBy":I
    new-instance v6, Lcom/qnaiv/folddesktop/FocusStore$replaceSessions$$inlined$sortedBy$1;

    invoke-direct {v6}, Lcom/qnaiv/folddesktop/FocusStore$replaceSessions$$inlined$sortedBy$1;-><init>()V

    check-cast v6, Ljava/util/Comparator;

    invoke-static {v1, v6}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    .line 945
    .end local v1    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$sortedBy":I
    nop

    .line 944
    nop

    .line 946
    .local v1, "kept":Ljava/util/List;
    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 947
    .local v5, "arr":Lorg/json/JSONArray;
    move-object v6, v1

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 2129
    .local v7, "$i$f$forEach":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element$iv":Ljava/lang/Object;
    move-object v10, v9

    check-cast v10, Lcom/qnaiv/folddesktop/FocusSession;

    .local v10, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v11, 0x0

    .line 948
    .local v11, "$i$a$-forEach-FocusStore$replaceSessions$1":I
    nop

    .line 949
    new-instance v12, Lorg/json/JSONObject;

    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    const-string v13, "t"

    invoke-virtual {v10}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v14

    invoke-virtual {v12, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v12

    .line 950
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

    .line 948
    invoke-virtual {v5, v12}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 952
    nop

    .line 2129
    .end local v10    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v11    # "$i$a$-forEach-FocusStore$replaceSessions$1":I
    nop

    .end local v9    # "element$iv":Ljava/lang/Object;
    goto :goto_2

    .line 2130
    :cond_3
    nop

    .line 953
    .end local v6    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$forEach":I
    invoke-direct/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v6

    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    const-string v7, "sessions"

    invoke-virtual {v5}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v6, v7, v8}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 954
    return-void
.end method

.method public final restrictionNeeded(Landroid/content/Context;)Z
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 862
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightOn(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->caps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    xor-int/2addr v0, v1

    if-nez v0, :cond_1

    .line 863
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->catCaps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    xor-int/2addr v0, v1

    if-nez v0, :cond_1

    .line 864
    sget-object v0, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/HabitStore;->gateEnabled(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 865
    sget-object v0, Lcom/qnaiv/folddesktop/HabitStore;->INSTANCE:Lcom/qnaiv/folddesktop/HabitStore;

    invoke-virtual {v0, p1}, Lcom/qnaiv/folddesktop/HabitStore;->rules(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/2addr v0, v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    nop

    :goto_1
    return v1
.end method

.method public final saveMediaLog(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "date"    # Ljava/lang/String;
    .param p3, "json"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "date"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 836
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 837
    const-string v1, "mediaDate"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 838
    const-string v1, "mediaLog"

    invoke-interface {v0, v1, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 839
    return-void
.end method

.method public final setAllowedPkgs(Landroid/content/Context;Ljava/util/List;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "pkgs"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pkgs"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 604
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 605
    move-object v1, p2

    check-cast v1, Ljava/lang/Iterable;

    const-string v2, ","

    check-cast v2, Ljava/lang/CharSequence;

    const/16 v8, 0x3e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "allowed"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 606
    return-void
.end method

.method public final setBreathEnabled(Landroid/content/Context;Z)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "on"    # Z

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 697
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "breathOn"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 698
    return-void
.end method

.method public final setBreathSeconds(Landroid/content/Context;I)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "sec"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 704
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "breathSec"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 705
    return-void
.end method

.method public final setCap(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 9
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "pkg"    # Ljava/lang/String;
    .param p3, "minutes"    # Ljava/lang/Integer;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pkg"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 624
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->caps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/MapsKt;->toMutableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    .line 625
    .local v0, "m":Ljava/util/Map;
    if-nez p3, :cond_0

    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {v0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 626
    :goto_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 627
    .local v1, "o":Lorg/json/JSONObject;
    move-object v2, v0

    .local v2, "$this$forEach$iv":Ljava/util/Map;
    const/4 v3, 0x0

    .line 2108
    .local v3, "$i$f$forEach":I
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .local v5, "element$iv":Ljava/util/Map$Entry;
    const/4 v6, 0x0

    .line 627
    .local v6, "$i$a$-forEach-FocusStore$setCap$1":I
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .local v7, "k":Ljava/lang/String;
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    .local v8, "v":I
    invoke-virtual {v1, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 2108
    .end local v6    # "$i$a$-forEach-FocusStore$setCap$1":I
    .end local v7    # "k":Ljava/lang/String;
    .end local v8    # "v":I
    nop

    .end local v5    # "element$iv":Ljava/util/Map$Entry;
    goto :goto_1

    .line 2109
    :cond_1
    nop

    .line 628
    .end local v2    # "$this$forEach$iv":Ljava/util/Map;
    .end local v3    # "$i$f$forEach":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "caps"

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 629
    return-void
.end method

.method public final setCatCap(Landroid/content/Context;ILjava/lang/Integer;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "cat"    # I
    .param p3, "minutes"    # Ljava/lang/Integer;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 653
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->catCaps(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/MapsKt;->toMutableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    .line 654
    .local v0, "m":Ljava/util/Map;
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-nez p3, :cond_0

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 655
    :goto_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 656
    .local v1, "o":Lorg/json/JSONObject;
    move-object v2, v0

    .local v2, "$this$forEach$iv":Ljava/util/Map;
    const/4 v3, 0x0

    .line 2111
    .local v3, "$i$f$forEach":I
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .local v5, "element$iv":Ljava/util/Map$Entry;
    const/4 v6, 0x0

    .line 656
    .local v6, "$i$a$-forEach-FocusStore$setCatCap$1":I
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    .local v7, "k":I
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    .local v8, "v":I
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 2111
    .end local v6    # "$i$a$-forEach-FocusStore$setCatCap$1":I
    .end local v7    # "k":I
    .end local v8    # "v":I
    nop

    .end local v5    # "element$iv":Ljava/util/Map$Entry;
    goto :goto_1

    .line 2112
    :cond_1
    nop

    .line 657
    .end local v2    # "$this$forEach$iv":Ljava/util/Map;
    .end local v3    # "$i$f$forEach":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "catCaps"

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 658
    return-void
.end method

.method public final setCatOverride(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 9
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "pkg"    # Ljava/lang/String;
    .param p3, "cat"    # Ljava/lang/Integer;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pkg"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 681
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->catOverrides(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/MapsKt;->toMutableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    .line 682
    .local v0, "m":Ljava/util/Map;
    if-nez p3, :cond_0

    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {v0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 683
    :goto_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 684
    .local v1, "o":Lorg/json/JSONObject;
    move-object v2, v0

    .local v2, "$this$forEach$iv":Ljava/util/Map;
    const/4 v3, 0x0

    .line 2113
    .local v3, "$i$f$forEach":I
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .local v5, "element$iv":Ljava/util/Map$Entry;
    const/4 v6, 0x0

    .line 684
    .local v6, "$i$a$-forEach-FocusStore$setCatOverride$1":I
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .local v7, "k":Ljava/lang/String;
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    .local v8, "v":I
    invoke-virtual {v1, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 2113
    .end local v6    # "$i$a$-forEach-FocusStore$setCatOverride$1":I
    .end local v7    # "k":Ljava/lang/String;
    .end local v8    # "v":I
    nop

    .end local v5    # "element$iv":Ljava/util/Map$Entry;
    goto :goto_1

    .line 2114
    :cond_1
    nop

    .line 685
    .end local v2    # "$this$forEach$iv":Ljava/util/Map;
    .end local v3    # "$i$f$forEach":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "catOverride"

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 686
    return-void
.end method

.method public final setEarnRateMin(Landroid/content/Context;I)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "min"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 754
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 755
    const/4 v1, 0x5

    const/16 v2, 0x19

    invoke-static {p2, v1, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v1

    const-string v2, "earnRate"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 756
    return-void
.end method

.method public final setEarnedEnabled(Landroid/content/Context;Z)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "on"    # Z

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 745
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "earnOn"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 746
    return-void
.end method

.method public final setNightOn(Landroid/content/Context;Z)V
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "on"    # Z

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 514
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "nightOn"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 515
    .local v0, "e":Landroid/content/SharedPreferences$Editor;
    const-wide/16 v1, 0x0

    const-string v3, "nightSince"

    if-eqz p2, :cond_0

    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v3, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    cmp-long v4, v4, v1

    if-nez v4, :cond_0

    .line 516
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-interface {v0, v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 518
    :cond_0
    if-nez p2, :cond_1

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 519
    :cond_1
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 520
    return-void
.end method

.method public final setNightWindow(Landroid/content/Context;II)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "startMin"    # I
    .param p3, "endMin"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 576
    invoke-virtual {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toMutableList(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    .line 577
    .local v0, "ws":Ljava/util/List;
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 578
    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v0, v2, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 579
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/qnaiv/folddesktop/FocusStore;->setNightWindows(Landroid/content/Context;Ljava/util/List;)V

    .line 580
    return-void
.end method

.method public final setNightWindows(Landroid/content/Context;Ljava/util/List;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "windows"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "windows"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 551
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 552
    .local v0, "arr":Lorg/json/JSONArray;
    move-object v1, p2

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 2103
    .local v2, "$i$f$forEach":I
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element$iv":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lkotlin/Pair;

    .local v5, "it":Lkotlin/Pair;
    const/4 v6, 0x0

    .line 553
    .local v6, "$i$a$-forEach-FocusStore$setNightWindows$1":I
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    const-string v9, "s"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    const-string v9, "e"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v0, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 554
    nop

    .line 2103
    .end local v5    # "it":Lkotlin/Pair;
    .end local v6    # "$i$a$-forEach-FocusStore$setNightWindows$1":I
    nop

    .end local v4    # "element$iv":Ljava/lang/Object;
    goto :goto_0

    .line 2104
    :cond_0
    nop

    .line 555
    .end local v1    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$forEach":I
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 556
    const-string v2, "nightWindows"

    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 555
    nop

    .line 557
    .local v1, "e":Landroid/content/SharedPreferences$Editor;
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    .line 558
    .local v2, "first":Lkotlin/Pair;
    if-eqz v2, :cond_1

    .line 559
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "nightStart"

    invoke-interface {v1, v4, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 560
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    const-string v5, "nightEnd"

    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 562
    :cond_1
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 563
    return-void
.end method

.method public final setPomo(Landroid/content/Context;IIII)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "focus"    # I
    .param p3, "brk"    # I
    .param p4, "round"    # I
    .param p5, "goal"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 854
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 855
    const-string v1, "pomoFocus"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "pomoBreak"

    invoke-interface {v0, v1, p3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 856
    const-string v1, "pomoRound"

    invoke-interface {v0, v1, p4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "goalSets"

    invoke-interface {v0, v1, p5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 857
    return-void
.end method

.method public final setsOnDay(Landroid/content/Context;J)I
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "dayStart"    # J

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1065
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->loadSessions(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 1066
    nop

    .local v0, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 2140
    .local v2, "$i$f$filter":I
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .local v3, "destination$iv$iv":Ljava/util/Collection;
    move-object v4, v0

    .local v4, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 2141
    .local v5, "$i$f$filterTo":I
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .local v7, "element$iv$iv":Ljava/lang/Object;
    move-object v9, v7

    check-cast v9, Lcom/qnaiv/folddesktop/FocusSession;

    .local v9, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v10, 0x0

    .line 1066
    .local v10, "$i$a$-filter-FocusStore$setsOnDay$1":I
    const-wide/32 v11, 0x5265c00

    add-long v11, p2, v11

    invoke-virtual {v9}, Lcom/qnaiv/folddesktop/FocusSession;->getStartMs()J

    move-result-wide v13

    cmp-long v15, p2, v13

    if-gtz v15, :cond_1

    cmp-long v11, v13, v11

    if-gez v11, :cond_1

    const/4 v8, 0x1

    .line 2141
    .end local v9    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v10    # "$i$a$-filter-FocusStore$setsOnDay$1":I
    :cond_1
    if-eqz v8, :cond_0

    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 2142
    .end local v7    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v3    # "destination$iv$iv":Ljava/util/Collection;
    .end local v4    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filterTo":I
    check-cast v3, Ljava/util/List;

    .line 2140
    nop

    .end local v0    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$filter":I
    check-cast v3, Ljava/lang/Iterable;

    .line 1067
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/qnaiv/folddesktop/FocusSession;

    .line 2110
    nop

    .local v2, "it":Lcom/qnaiv/folddesktop/FocusSession;
    const/4 v3, 0x0

    .line 1067
    .local v3, "$i$a$-sumOfInt-FocusStore$setsOnDay$2":I
    invoke-virtual {v2}, Lcom/qnaiv/folddesktop/FocusSession;->getSets()I

    move-result v2

    .end local v2    # "it":Lcom/qnaiv/folddesktop/FocusSession;
    .end local v3    # "$i$a$-sumOfInt-FocusStore$setsOnDay$2":I
    add-int/2addr v8, v2

    goto :goto_1

    :cond_3
    return v8
.end method

.method public final settlePomodoro(Landroid/content/Context;)V
    .locals 22
    .param p1, "context"    # Landroid/content/Context;

    move-object/from16 v7, p1

    const-string v0, "context"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1524
    sget-object v8, Lcom/qnaiv/folddesktop/FocusStore;->SETTLE_LOCK:Ljava/lang/Object;

    monitor-enter v8

    const/4 v9, 0x0

    .line 1525
    .local v9, "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    nop

    .line 1526
    :try_start_0
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 1527
    .local v0, "phase":Ljava/lang/String;
    const-string v1, "focus"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "break"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    .end local v0    # "phase":Ljava/lang/String;
    .end local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    monitor-exit v8

    return-void

    .line 1528
    .restart local v0    # "phase":Ljava/lang/String;
    .restart local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    :cond_0
    :try_start_1
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPausedMs(Landroid/content/Context;)J

    move-result-wide v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-lez v1, :cond_1

    .end local v0    # "phase":Ljava/lang/String;
    .end local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    monitor-exit v8

    return-void

    .line 1529
    .restart local v0    # "phase":Ljava/lang/String;
    .restart local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    :cond_1
    :try_start_2
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseEnd(Landroid/content/Context;)J

    move-result-wide v1

    move-wide v10, v1

    .line 1530
    .local v10, "end":J
    cmp-long v1, v10, v3

    if-eqz v1, :cond_b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    cmp-long v1, v1, v10

    if-gez v1, :cond_2

    goto/16 :goto_3

    .line 1537
    :cond_2
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoOrigin(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    move-object v12, v1

    .line 1538
    .local v12, "origin":Ljava/lang/String;
    move-object v1, v12

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-lez v1, :cond_3

    move v1, v3

    goto :goto_0

    :cond_3
    move v1, v2

    :goto_0
    if-eqz v1, :cond_4

    .line 1539
    sget-object v1, Lcom/qnaiv/folddesktop/SyncStore;->INSTANCE:Lcom/qnaiv/folddesktop/SyncStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/SyncStore;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v12, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 1541
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7, v0, v10, v11}, Lcom/qnaiv/folddesktop/FocusStore;->mirrorAdvancePomodoro(Landroid/content/Context;Ljava/lang/String;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 1542
    nop

    .end local v0    # "phase":Ljava/lang/String;
    .end local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    .end local v10    # "end":J
    .end local v12    # "origin":Ljava/lang/String;
    monitor-exit v8

    return-void

    .line 1544
    .restart local v0    # "phase":Ljava/lang/String;
    .restart local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    .restart local v10    # "end":J
    .restart local v12    # "origin":Ljava/lang/String;
    :cond_4
    :try_start_3
    const-string v1, "focus"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 1545
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseMin(Landroid/content/Context;)I

    move-result v1

    move v13, v1

    .line 1546
    .local v13, "min":I
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v4, "pmStart"

    int-to-long v5, v13

    const-wide/32 v14, 0xea60

    mul-long/2addr v5, v14

    sub-long v5, v10, v5

    invoke-interface {v1, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    move-wide v14, v4

    .line 1547
    .local v14, "start":J
    int-to-double v4, v13

    const-wide/high16 v16, 0x4039000000000000L    # 25.0

    div-double v4, v4, v16

    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    move-result-wide v4

    long-to-int v1, v4

    invoke-static {v1, v3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v1

    move v6, v1

    .line 1548
    .local v6, "sets":I
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    new-instance v4, Lcom/qnaiv/folddesktop/FocusSession;

    invoke-direct {v4, v14, v15, v13, v6}, Lcom/qnaiv/folddesktop/FocusSession;-><init>(JII)V

    invoke-virtual {v1, v7, v4}, Lcom/qnaiv/folddesktop/FocusStore;->addSession(Landroid/content/Context;Lcom/qnaiv/folddesktop/FocusSession;)V

    .line 1549
    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v1

    move-object v5, v1

    .line 1550
    .local v5, "today":Ljava/lang/String;
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v4, "pmSetsDate"

    const-string v3, ""

    invoke-interface {v1, v4, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_5

    const-string v1, ""

    :cond_5
    move-object v4, v1

    .line 1551
    .local v4, "prevDate":Ljava/lang/String;
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 1552
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v3, "pmSets"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    goto :goto_1

    .line 1553
    :cond_6
    move v1, v2

    .line 1551
    :goto_1
    move/from16 v17, v1

    .line 1554
    .local v17, "prev":I
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 1555
    const-string v3, "pmSetsDate"

    invoke-interface {v1, v3, v5}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 1556
    const-string v3, "pmSets"

    add-int v2, v17, v6

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 1558
    const-string v2, "pmRound"

    .line 1559
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v3, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoRoundIdx(Landroid/content/Context;)I

    move-result v3

    move-object/from16 v19, v0

    const/4 v0, 0x1

    .end local v0    # "phase":Ljava/lang/String;
    .local v19, "phase":Ljava/lang/String;
    add-int/2addr v3, v0

    .line 1560
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoRoundSets(Landroid/content/Context;)I

    move-result v0

    move-object/from16 v20, v4

    const/4 v4, 0x1

    .end local v4    # "prevDate":Ljava/lang/String;
    .local v20, "prevDate":Ljava/lang/String;
    invoke-static {v0, v4}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v0

    .line 1559
    rem-int/2addr v3, v0

    .line 1557
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1562
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1569
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->earnedEnabled(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 1570
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 1571
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->earnRateMin(Landroid/content/Context;)I

    move-result v1

    mul-int/2addr v1, v6

    .line 1570
    invoke-virtual {v0, v7, v1}, Lcom/qnaiv/folddesktop/FocusStore;->addEarned(Landroid/content/Context;I)V

    .line 1574
    :cond_7
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoStartBreak(Landroid/content/Context;)V

    .line 1579
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v2, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseEnd(Landroid/content/Context;)J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-ltz v0, :cond_8

    move v2, v4

    goto :goto_2

    :cond_8
    const/4 v2, 0x0

    .line 1578
    :goto_2
    move v0, v2

    .line 1580
    .local v0, "breakOver":Z
    if-eqz v0, :cond_9

    .line 1581
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v1, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoSetReady(Landroid/content/Context;)V

    .line 1585
    :cond_9
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 1586
    nop

    .line 1587
    nop

    .line 1588
    nop

    .line 1589
    nop

    .line 1590
    sget-object v2, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v2, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoBreakMin(Landroid/content/Context;)I

    move-result v16

    .line 1585
    const/4 v3, 0x1

    move-object/from16 v2, p1

    move-object/from16 v18, v20

    .end local v20    # "prevDate":Ljava/lang/String;
    .local v18, "prevDate":Ljava/lang/String;
    move v4, v0

    move-object/from16 v20, v5

    .end local v5    # "today":Ljava/lang/String;
    .local v20, "today":Ljava/lang/String;
    move v5, v13

    move/from16 v21, v6

    .end local v6    # "sets":I
    .local v21, "sets":I
    move/from16 v6, v16

    invoke-virtual/range {v1 .. v6}, Lcom/qnaiv/folddesktop/FocusStore;->signalPhaseEnd(Landroid/content/Context;ZZII)V

    .end local v0    # "breakOver":Z
    .end local v13    # "min":I
    .end local v14    # "start":J
    .end local v17    # "prev":I
    .end local v18    # "prevDate":Ljava/lang/String;
    .end local v20    # "today":Ljava/lang/String;
    .end local v21    # "sets":I
    goto :goto_4

    .line 1593
    .end local v19    # "phase":Ljava/lang/String;
    .local v0, "phase":Ljava/lang/String;
    :cond_a
    move-object/from16 v19, v0

    .end local v0    # "phase":Ljava/lang/String;
    .restart local v19    # "phase":Ljava/lang/String;
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-direct {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoSetReady(Landroid/content/Context;)V

    .line 1595
    sget-object v1, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    .line 1596
    nop

    .line 1597
    nop

    .line 1598
    nop

    .line 1599
    nop

    .line 1600
    sget-object v0, Lcom/qnaiv/folddesktop/FocusStore;->INSTANCE:Lcom/qnaiv/folddesktop/FocusStore;

    invoke-virtual {v0, v7}, Lcom/qnaiv/folddesktop/FocusStore;->pomoPhaseMin(Landroid/content/Context;)I

    move-result v6

    .line 1595
    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/qnaiv/folddesktop/FocusStore;->signalPhaseEnd(Landroid/content/Context;ZZII)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .end local v10    # "end":J
    .end local v12    # "origin":Ljava/lang/String;
    .end local v19    # "phase":Ljava/lang/String;
    goto :goto_4

    .line 1530
    .restart local v0    # "phase":Ljava/lang/String;
    .restart local v10    # "end":J
    :cond_b
    move-object/from16 v19, v0

    .end local v0    # "phase":Ljava/lang/String;
    .end local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    .end local v10    # "end":J
    :goto_3
    monitor-exit v8

    return-void

    .line 1603
    .restart local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    :catchall_0
    move-exception v0

    .line 1604
    :goto_4
    nop

    .end local v9    # "$i$a$-synchronized-FocusStore$settlePomodoro$1":I
    :try_start_4
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1524
    monitor-exit v8

    .line 1605
    return-void

    .line 1524
    :catchall_1
    move-exception v0

    move-object v1, v0

    monitor-exit v8

    throw v1
.end method

.method public final signalPhaseEnd(Landroid/content/Context;ZZII)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "finishedFocus"    # Z
    .param p3, "breakAlreadyOver"    # Z
    .param p4, "focusMin"    # I
    .param p5, "breakMin"    # I

    const-string v0, "pomo_phase_end"

    const-string v1, "context"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1421
    nop

    .line 1422
    nop

    .line 1423
    const/4 v1, 0x4

    const/4 v2, 0x0

    const/4 v3, 0x0

    :try_start_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1424
    nop

    .line 1423
    const/16 v5, 0x1f

    if-lt v4, v5, :cond_2

    .line 1426
    nop

    .line 1427
    const-string v4, "vibrator_manager"

    .line 1426
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Landroid/os/VibratorManager;

    if-eqz v5, :cond_0

    check-cast v4, Landroid/os/VibratorManager;

    goto :goto_0

    :cond_0
    move-object v4, v3

    .line 1429
    .local v4, "vm":Landroid/os/VibratorManager;
    :goto_0
    if-eqz v4, :cond_1

    invoke-virtual {v4}, Landroid/os/VibratorManager;->getDefaultVibrator()Landroid/os/Vibrator;

    move-result-object v5

    goto :goto_1

    :cond_1
    move-object v5, v3

    .end local v4    # "vm":Landroid/os/VibratorManager;
    goto :goto_1

    .line 1432
    :cond_2
    nop

    .line 1433
    const-string v4, "vibrator"

    .line 1432
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Landroid/os/Vibrator;

    if-eqz v5, :cond_3

    move-object v5, v4

    check-cast v5, Landroid/os/Vibrator;

    goto :goto_1

    :cond_3
    move-object v5, v3

    .line 1422
    :goto_1
    move-object v4, v5

    .line 1436
    .local v4, "vibrator":Landroid/os/Vibrator;
    const/4 v5, 0x0

    .line 1437
    .local v5, "timings":[J
    const/4 v6, 0x0

    .line 1438
    .local v6, "amplitudes":[I
    if-eqz p2, :cond_4

    .line 1439
    const/4 v7, 0x6

    new-array v8, v7, [J

    fill-array-data v8, :array_0

    move-object v5, v8

    .line 1440
    new-array v7, v7, [I

    fill-array-data v7, :array_1

    move-object v6, v7

    goto :goto_2

    .line 1442
    :cond_4
    new-array v7, v1, [J

    fill-array-data v7, :array_2

    move-object v5, v7

    .line 1443
    const/16 v7, 0xff

    filled-new-array {v2, v7, v2, v7}, [I

    move-result-object v7

    move-object v6, v7

    .line 1445
    :goto_2
    if-eqz v4, :cond_5

    .line 1447
    nop

    .line 1446
    const/4 v7, -0x1

    invoke-static {v5, v6, v7}, Landroid/os/VibrationEffect;->createWaveform([J[II)Landroid/os/VibrationEffect;

    move-result-object v7

    .line 1445
    invoke-virtual {v4, v7}, Landroid/os/Vibrator;->vibrate(Landroid/os/VibrationEffect;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    .line 1450
    .end local v4    # "vibrator":Landroid/os/Vibrator;
    .end local v5    # "timings":[J
    .end local v6    # "amplitudes":[I
    :catchall_0
    move-exception v4

    .line 1452
    :cond_5
    :goto_3
    nop

    .line 1453
    nop

    .line 1454
    :try_start_1
    const-class v4, Landroid/app/NotificationManager;

    .line 1453
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/NotificationManager;

    if-nez v4, :cond_6

    .line 1455
    return-void

    .line 1456
    .local v4, "nm":Landroid/app/NotificationManager;
    :cond_6
    nop

    .line 1457
    new-instance v5, Landroid/app/NotificationChannel;

    .line 1458
    const-string v6, "\u30dd\u30e2\u30c9\u30fc\u30ed\u7d42\u4e86"

    check-cast v6, Ljava/lang/CharSequence;

    .line 1459
    nop

    .line 1457
    invoke-direct {v5, v0, v6, v1}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 1460
    move-object v1, v5

    .local v1, "$this$signalPhaseEnd_u24lambda_u2431":Landroid/app/NotificationChannel;
    const/4 v6, 0x0

    .line 1461
    .local v6, "$i$a$-apply-FocusStore$signalPhaseEnd$1":I
    invoke-virtual {v1, v3, v3}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 1462
    invoke-virtual {v1, v2}, Landroid/app/NotificationChannel;->enableVibration(Z)V

    .line 1463
    nop

    .line 1460
    .end local v1    # "$this$signalPhaseEnd_u24lambda_u2431":Landroid/app/NotificationChannel;
    .end local v6    # "$i$a$-apply-FocusStore$signalPhaseEnd$1":I
    nop

    .line 1456
    invoke-virtual {v4, v5}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1465
    const/4 v1, 0x0

    .line 1466
    .local v1, "title":Ljava/lang/String;
    const/4 v2, 0x0

    .line 1467
    .local v2, "text":Ljava/lang/String;
    nop

    .line 1468
    const-string v5, "\u30bb\u30c3\u30c8\u7d42\u4e86"

    if-eqz p2, :cond_7

    if-eqz p3, :cond_7

    .line 1469
    move-object v1, v5

    .line 1470
    :try_start_2
    const-string v5, "\u4f11\u61a9\u3082\u7d42\u308f\u3063\u3066\u3044\u307e\u3059\u3002\u6b21\u306e\u30bb\u30c3\u30c8\u3092\u59cb\u3081\u3089\u308c\u307e\u3059"

    move-object v2, v5

    goto :goto_4

    .line 1472
    :cond_7
    if-eqz p2, :cond_8

    .line 1473
    move-object v1, v5

    .line 1474
    nop

    .line 1475
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "\u5206\u306e\u96c6\u4e2d\u304c\u7d42\u308f\u308a\u307e\u3057\u305f\u3002"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "\u5206\u306e\u4f11\u61a9\u3092\u3069\u3046\u305e"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 1474
    move-object v2, v5

    goto :goto_4

    .line 1478
    :cond_8
    const-string v5, "\u4f11\u61a9\u304a\u308f\u308a"

    move-object v1, v5

    .line 1479
    const-string v5, "\u6b21\u306e\u30bb\u30c3\u30c8\u3092\u59cb\u3081\u3089\u308c\u307e\u3059"

    move-object v2, v5

    .line 1482
    :goto_4
    new-instance v5, Landroid/content/Intent;

    const-class v6, Lcom/qnaiv/folddesktop/MainActivity;

    invoke-direct {v5, p1, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1484
    nop

    .line 1483
    const/high16 v6, 0x30000000

    invoke-virtual {v5, v6}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v5

    .line 1487
    const-string v6, "open_pomo"

    const/4 v7, 0x1

    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v5

    const-string v6, "putExtra(...)"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1482
    nop

    .line 1489
    .local v5, "intent":Landroid/content/Intent;
    nop

    .line 1490
    nop

    .line 1488
    const/16 v6, 0x1133

    const/high16 v8, 0xc000000

    invoke-static {p1, v6, v5, v8}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    .line 1493
    .local v8, "pending":Landroid/app/PendingIntent;
    new-instance v9, Landroidx/core/app/NotificationCompat$Builder;

    invoke-direct {v9, p1, v0}, Landroidx/core/app/NotificationCompat$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 1494
    move-object v0, v1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v9, v0}, Landroidx/core/app/NotificationCompat$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1495
    move-object v9, v2

    check-cast v9, Ljava/lang/CharSequence;

    invoke-virtual {v0, v9}, Landroidx/core/app/NotificationCompat$Builder;->setContentText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1496
    const v9, 0x108002e

    invoke-virtual {v0, v9}, Landroidx/core/app/NotificationCompat$Builder;->setSmallIcon(I)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1497
    invoke-virtual {v0, v7}, Landroidx/core/app/NotificationCompat$Builder;->setPriority(I)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1498
    const-string v9, "alarm"

    invoke-virtual {v0, v9}, Landroidx/core/app/NotificationCompat$Builder;->setCategory(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1499
    invoke-virtual {v0, v3}, Landroidx/core/app/NotificationCompat$Builder;->setSound(Landroid/net/Uri;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1500
    invoke-virtual {v0, v3}, Landroidx/core/app/NotificationCompat$Builder;->setVibrate([J)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1501
    invoke-virtual {v0, v7}, Landroidx/core/app/NotificationCompat$Builder;->setAutoCancel(Z)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1502
    invoke-virtual {v0, v8}, Landroidx/core/app/NotificationCompat$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v0

    .line 1503
    invoke-virtual {v0}, Landroidx/core/app/NotificationCompat$Builder;->build()Landroid/app/Notification;

    move-result-object v0

    const-string v3, "build(...)"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1493
    nop

    .line 1508
    .local v0, "notif":Landroid/app/Notification;
    invoke-static {p1}, Landroidx/core/app/NotificationManagerCompat;->from(Landroid/content/Context;)Landroidx/core/app/NotificationManagerCompat;

    move-result-object v3

    invoke-virtual {v3, v6, v0}, Landroidx/core/app/NotificationManagerCompat;->notify(ILandroid/app/Notification;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .end local v0    # "notif":Landroid/app/Notification;
    .end local v1    # "title":Ljava/lang/String;
    .end local v2    # "text":Ljava/lang/String;
    .end local v4    # "nm":Landroid/app/NotificationManager;
    .end local v5    # "intent":Landroid/content/Intent;
    .end local v8    # "pending":Landroid/app/PendingIntent;
    goto :goto_5

    .line 1509
    :catchall_1
    move-exception v0

    .line 1510
    :goto_5
    return-void

    nop

    :array_0
    .array-data 8
        0x0
        0x190
        0xc8
        0x190
        0xc8
        0x258
    .end array-data

    :array_1
    .array-data 4
        0x0
        0xff
        0x0
        0xff
        0x0
        0xff
    .end array-data

    :array_2
    .array-data 8
        0x0
        0x12c
        0x96
        0x12c
    .end array-data
.end method

.method public final subtractEarned(Landroid/content/Context;I)V
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "minutes"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1055
    if-gtz p2, :cond_0

    return-void

    .line 1056
    :cond_0
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 1057
    .local v0, "s":Landroid/content/SharedPreferences;
    const-string v1, "earnDate"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/qnaiv/folddesktop/FocusKt;->focusTodayStr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    return-void

    .line 1058
    :cond_1
    const-string v1, "earnTotal"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    .line 1059
    .local v3, "prev":I
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 1060
    sub-int v5, v3, p2

    invoke-static {v5, v2}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v2

    invoke-interface {v4, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 1061
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1062
    return-void
.end method

.method public final syncSettingValues(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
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

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 974
    invoke-direct {p0, p1}, Lcom/qnaiv/folddesktop/FocusStore;->sp(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 975
    .local v0, "s":Landroid/content/SharedPreferences;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v1

    .line 976
    .local v1, "all":Ljava/util/Map;
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v2, Ljava/util/Map;

    .line 977
    .local v2, "out":Ljava/util/Map;
    sget-object v3, Lcom/qnaiv/folddesktop/FocusStore;->SYNC_SETTING_KEYS:Ljava/util/Set;

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 978
    .local v4, "k":Ljava/lang/String;
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 980
    .end local v4    # "k":Ljava/lang/String;
    :cond_1
    return-object v2
.end method

.method public final windowContaining(Landroid/content/Context;J)Lkotlin/Pair;
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "now"    # J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "J)",
            "Lkotlin/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 887
    const/4 v0, 0x0

    .line 888
    .local v0, "best":Lkotlin/Pair;
    invoke-virtual/range {p0 .. p1}, Lcom/qnaiv/folddesktop/FocusStore;->nightWindows(Landroid/content/Context;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    .local v4, "sMin":I
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 889
    .local v3, "eMin":I
    if-eq v4, v3, :cond_0

    .line 890
    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Integer;

    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v5, v6

    const/4 v7, -0x1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x1

    aput-object v7, v5, v8

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    .line 891
    .local v7, "dayOff":I
    invoke-static {v7}, Lcom/qnaiv/folddesktop/NowHomeKt;->dayStartMs(I)J

    move-result-wide v9

    int-to-long v11, v4

    const-wide/32 v13, 0xea60

    mul-long/2addr v11, v13

    add-long/2addr v9, v11

    .line 892
    .local v9, "start":J
    invoke-static {v7}, Lcom/qnaiv/folddesktop/NowHomeKt;->dayStartMs(I)J

    move-result-wide v11

    move v15, v7

    .end local v7    # "dayOff":I
    .local v15, "dayOff":I
    int-to-long v6, v3

    mul-long/2addr v6, v13

    add-long/2addr v11, v6

    .line 893
    .local v11, "end":J
    cmp-long v6, v11, v9

    if-gtz v6, :cond_1

    const-wide/32 v6, 0x5265c00

    add-long/2addr v11, v6

    .line 894
    :cond_1
    cmp-long v6, v9, p2

    if-gtz v6, :cond_2

    cmp-long v6, p2, v11

    if-gez v6, :cond_2

    move v6, v8

    goto :goto_1

    :cond_2
    const/4 v6, 0x0

    :goto_1
    if-eqz v6, :cond_4

    .line 895
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    cmp-long v6, v9, v6

    if-gez v6, :cond_4

    .line 897
    :cond_3
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-static {v6, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    const/4 v6, 0x0

    .end local v9    # "start":J
    .end local v11    # "end":J
    .end local v15    # "dayOff":I
    goto :goto_0

    .line 890
    :cond_4
    const/4 v6, 0x0

    goto :goto_0

    .line 901
    .end local v3    # "eMin":I
    .end local v4    # "sMin":I
    :cond_5
    return-object v0
.end method
