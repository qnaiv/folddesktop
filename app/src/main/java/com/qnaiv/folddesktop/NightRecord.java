package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÇ\u0001J\u0013\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001d\u001a\u00020\bH×\u0001J\t\u0010\u001e\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/qnaiv/folddesktop/NightRecord;", "", "date", "", "startMs", "", "endMs", "violationSec", "", "<init>", "(Ljava/lang/String;JJI)V", "getDate", "()Ljava/lang/String;", "getStartMs", "()J", "getEndMs", "getViolationSec", "()I", "kept", "", "getKept", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NightRecord {
    public static final int $stable = 0;
    private final String date;
    private final long endMs;
    private final long startMs;
    private final int violationSec;

    public static /* synthetic */ NightRecord copy$default(NightRecord nightRecord, String str, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nightRecord.date;
        }
        if ((i2 & 2) != 0) {
            j = nightRecord.startMs;
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            j2 = nightRecord.endMs;
        }
        long j4 = j2;
        if ((i2 & 8) != 0) {
            i = nightRecord.violationSec;
        }
        return nightRecord.copy(str, j3, j4, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getViolationSec() {
        return this.violationSec;
    }

    public final NightRecord copy(String date, long startMs, long endMs, int violationSec) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new NightRecord(date, startMs, endMs, violationSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NightRecord)) {
            return false;
        }
        NightRecord nightRecord = (NightRecord) other;
        return Intrinsics.areEqual(this.date, nightRecord.date) && this.startMs == nightRecord.startMs && this.endMs == nightRecord.endMs && this.violationSec == nightRecord.violationSec;
    }

    public int hashCode() {
        return (((((this.date.hashCode() * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs)) * 31) + Integer.hashCode(this.violationSec);
    }

    public String toString() {
        return "NightRecord(date=" + this.date + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", violationSec=" + this.violationSec + ")";
    }

    public NightRecord(String date, long startMs, long endMs, int violationSec) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
        this.startMs = startMs;
        this.endMs = endMs;
        this.violationSec = violationSec;
    }

    public final String getDate() {
        return this.date;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final int getViolationSec() {
        return this.violationSec;
    }

    public final boolean getKept() {
        return this.violationSec <= 10;
    }
}
