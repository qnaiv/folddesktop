package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001a\u001a\u00020\u0007H×\u0001J\t\u0010\u001b\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/qnaiv/folddesktop/NotifBurst;", "", "startMs", "", "pkg", "", "count", "", "latestTitle", "<init>", "(JLjava/lang/String;ILjava/lang/String;)V", "getStartMs", "()J", "getPkg", "()Ljava/lang/String;", "getCount", "()I", "getLatestTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NotifBurst {
    public static final int $stable = 0;
    private final int count;
    private final String latestTitle;
    private final String pkg;
    private final long startMs;

    public static /* synthetic */ NotifBurst copy$default(NotifBurst notifBurst, long j, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = notifBurst.startMs;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = notifBurst.pkg;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            i = notifBurst.count;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = notifBurst.latestTitle;
        }
        return notifBurst.copy(j2, str3, i3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLatestTitle() {
        return this.latestTitle;
    }

    public final NotifBurst copy(long startMs, String pkg, int count, String latestTitle) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(latestTitle, "latestTitle");
        return new NotifBurst(startMs, pkg, count, latestTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotifBurst)) {
            return false;
        }
        NotifBurst notifBurst = (NotifBurst) other;
        return this.startMs == notifBurst.startMs && Intrinsics.areEqual(this.pkg, notifBurst.pkg) && this.count == notifBurst.count && Intrinsics.areEqual(this.latestTitle, notifBurst.latestTitle);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.startMs) * 31) + this.pkg.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.latestTitle.hashCode();
    }

    public String toString() {
        return "NotifBurst(startMs=" + this.startMs + ", pkg=" + this.pkg + ", count=" + this.count + ", latestTitle=" + this.latestTitle + ")";
    }

    public NotifBurst(long startMs, String pkg, int count, String latestTitle) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(latestTitle, "latestTitle");
        this.startMs = startMs;
        this.pkg = pkg;
        this.count = count;
        this.latestTitle = latestTitle;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getLatestTitle() {
        return this.latestTitle;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final long getStartMs() {
        return this.startMs;
    }
}
