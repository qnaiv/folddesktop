package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÇ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001d\u001a\u00020\u0005H×\u0001J\t\u0010\u001e\u001a\u00020\u001fH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/qnaiv/folddesktop/HourPoint;", "", "ms", "", "code", "", "tempC", "", "precipPct", "<init>", "(JIDLjava/lang/Integer;)V", "getMs", "()J", "getCode", "()I", "getTempC", "()D", "getPrecipPct", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(JIDLjava/lang/Integer;)Lcom/qnaiv/folddesktop/HourPoint;", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HourPoint {
    public static final int $stable = 0;
    private final int code;
    private final long ms;
    private final Integer precipPct;
    private final double tempC;

    public static /* synthetic */ HourPoint copy$default(HourPoint hourPoint, long j, int i, double d, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = hourPoint.ms;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            i = hourPoint.code;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            d = hourPoint.tempC;
        }
        double d2 = d;
        if ((i2 & 8) != 0) {
            num = hourPoint.precipPct;
        }
        return hourPoint.copy(j2, i3, d2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getMs() {
        return this.ms;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTempC() {
        return this.tempC;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPrecipPct() {
        return this.precipPct;
    }

    public final HourPoint copy(long ms, int code, double tempC, Integer precipPct) {
        return new HourPoint(ms, code, tempC, precipPct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HourPoint)) {
            return false;
        }
        HourPoint hourPoint = (HourPoint) other;
        return this.ms == hourPoint.ms && this.code == hourPoint.code && Double.compare(this.tempC, hourPoint.tempC) == 0 && Intrinsics.areEqual(this.precipPct, hourPoint.precipPct);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.ms) * 31) + Integer.hashCode(this.code)) * 31) + Double.hashCode(this.tempC)) * 31) + (this.precipPct == null ? 0 : this.precipPct.hashCode());
    }

    public String toString() {
        return "HourPoint(ms=" + this.ms + ", code=" + this.code + ", tempC=" + this.tempC + ", precipPct=" + this.precipPct + ")";
    }

    public HourPoint(long ms, int code, double tempC, Integer precipPct) {
        this.ms = ms;
        this.code = code;
        this.tempC = tempC;
        this.precipPct = precipPct;
    }

    public final int getCode() {
        return this.code;
    }

    public final long getMs() {
        return this.ms;
    }

    public final Integer getPrecipPct() {
        return this.precipPct;
    }

    public final double getTempC() {
        return this.tempC;
    }
}
