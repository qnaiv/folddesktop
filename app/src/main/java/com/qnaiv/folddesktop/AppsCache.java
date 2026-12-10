package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/AppsCache;", "", "<init>", "()V", HomeBlocks.APPS, "", "Lcom/qnaiv/folddesktop/AppEntry;", "getApps", "()Ljava/util/List;", "setApps", "(Ljava/util/List;)V", "packKey", "", "getPackKey", "()Ljava/lang/String;", "setPackKey", "(Ljava/lang/String;)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppsCache {
    private static volatile List<AppEntry> apps;
    public static final AppsCache INSTANCE = new AppsCache();
    private static volatile String packKey = "";
    public static final int $stable = 8;

    private AppsCache() {
    }

    public final List<AppEntry> getApps() {
        return apps;
    }

    public final void setApps(List<AppEntry> list) {
        apps = list;
    }

    public final String getPackKey() {
        return packKey;
    }

    public final void setPackKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        packKey = str;
    }
}
