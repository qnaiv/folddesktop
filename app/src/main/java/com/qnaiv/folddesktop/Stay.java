package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÇ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010 \u001a\u00020!H×\u0001J\t\u0010\"\u001a\u00020\u0015H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/qnaiv/folddesktop/Stay;", "", "startMs", "", "endMs", "spanMs", "rep", "Lcom/qnaiv/folddesktop/LocEntry;", "ongoing", "", "<init>", "(JJJLcom/qnaiv/folddesktop/LocEntry;Z)V", "getStartMs", "()J", "getEndMs", "getSpanMs", "getRep", "()Lcom/qnaiv/folddesktop/LocEntry;", "getOngoing", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Stay {
    public static final int $stable = 0;
    private final long endMs;
    private final boolean ongoing;
    private final LocEntry rep;
    private final long spanMs;
    private final long startMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSpanMs() {
        return this.spanMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocEntry getRep() {
        return this.rep;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final Stay copy(long startMs, long endMs, long spanMs, LocEntry rep, boolean ongoing) {
        Intrinsics.checkNotNullParameter(rep, "rep");
        return new Stay(startMs, endMs, spanMs, rep, ongoing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stay)) {
            return false;
        }
        Stay stay = (Stay) other;
        return this.startMs == stay.startMs && this.endMs == stay.endMs && this.spanMs == stay.spanMs && Intrinsics.areEqual(this.rep, stay.rep) && this.ongoing == stay.ongoing;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + Long.hashCode(this.spanMs)) * 31) + this.rep.hashCode()) * 31) + Boolean.hashCode(this.ongoing);
    }

    public String toString() {
        return "Stay(startMs=" + this.startMs + ", endMs=" + this.endMs + ", spanMs=" + this.spanMs + ", rep=" + this.rep + ", ongoing=" + this.ongoing + ")";
    }

    public Stay(long startMs, long endMs, long spanMs, LocEntry rep, boolean ongoing) {
        Intrinsics.checkNotNullParameter(rep, "rep");
        this.startMs = startMs;
        this.endMs = endMs;
        this.spanMs = spanMs;
        this.rep = rep;
        this.ongoing = ongoing;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getSpanMs() {
        return this.spanMs;
    }

    public final LocEntry getRep() {
        return this.rep;
    }

    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final String getLabel() {
        return this.rep.getLabel();
    }
}
