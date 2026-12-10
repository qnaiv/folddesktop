package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0017\u001a\u00020\u0018H×\u0001J\t\u0010\u0019\u001a\u00020\u0006H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/qnaiv/folddesktop/UsageSession;", "", "startMs", "", "endMs", "pkg", "", "<init>", "(JJLjava/lang/String;)V", "getStartMs", "()J", "getEndMs", "getPkg", "()Ljava/lang/String;", "durationMs", "getDurationMs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UsageSession {
    public static final int $stable = 0;
    private final long endMs;
    private final String pkg;
    private final long startMs;

    public static /* synthetic */ UsageSession copy$default(UsageSession usageSession, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = usageSession.startMs;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = usageSession.endMs;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = usageSession.pkg;
        }
        return usageSession.copy(j3, j4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    public final UsageSession copy(long startMs, long endMs, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return new UsageSession(startMs, endMs, pkg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageSession)) {
            return false;
        }
        UsageSession usageSession = (UsageSession) other;
        return this.startMs == usageSession.startMs && this.endMs == usageSession.endMs && Intrinsics.areEqual(this.pkg, usageSession.pkg);
    }

    public int hashCode() {
        return (((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + this.pkg.hashCode();
    }

    public String toString() {
        return "UsageSession(startMs=" + this.startMs + ", endMs=" + this.endMs + ", pkg=" + this.pkg + ")";
    }

    public UsageSession(long startMs, long endMs, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        this.startMs = startMs;
        this.endMs = endMs;
        this.pkg = pkg;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final long getDurationMs() {
        return this.endMs - this.startMs;
    }
}
