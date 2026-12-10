package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÇ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010 \u001a\u00020\u0005H×\u0001J\t\u0010!\u001a\u00020\"H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/qnaiv/folddesktop/WeatherDay;", "", "dateMs", "", "code", "", "maxC", "", "minC", "precipPct", "<init>", "(JIDDLjava/lang/Integer;)V", "getDateMs", "()J", "getCode", "()I", "getMaxC", "()D", "getMinC", "getPrecipPct", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(JIDDLjava/lang/Integer;)Lcom/qnaiv/folddesktop/WeatherDay;", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WeatherDay {
    public static final int $stable = 0;
    private final int code;
    private final long dateMs;
    private final double maxC;
    private final double minC;
    private final Integer precipPct;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDateMs() {
        return this.dateMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getMaxC() {
        return this.maxC;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMinC() {
        return this.minC;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPrecipPct() {
        return this.precipPct;
    }

    public final WeatherDay copy(long dateMs, int code, double maxC, double minC, Integer precipPct) {
        return new WeatherDay(dateMs, code, maxC, minC, precipPct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeatherDay)) {
            return false;
        }
        WeatherDay weatherDay = (WeatherDay) other;
        return this.dateMs == weatherDay.dateMs && this.code == weatherDay.code && Double.compare(this.maxC, weatherDay.maxC) == 0 && Double.compare(this.minC, weatherDay.minC) == 0 && Intrinsics.areEqual(this.precipPct, weatherDay.precipPct);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.dateMs) * 31) + Integer.hashCode(this.code)) * 31) + Double.hashCode(this.maxC)) * 31) + Double.hashCode(this.minC)) * 31) + (this.precipPct == null ? 0 : this.precipPct.hashCode());
    }

    public String toString() {
        return "WeatherDay(dateMs=" + this.dateMs + ", code=" + this.code + ", maxC=" + this.maxC + ", minC=" + this.minC + ", precipPct=" + this.precipPct + ")";
    }

    public WeatherDay(long dateMs, int code, double maxC, double minC, Integer precipPct) {
        this.dateMs = dateMs;
        this.code = code;
        this.maxC = maxC;
        this.minC = minC;
        this.precipPct = precipPct;
    }

    public final int getCode() {
        return this.code;
    }

    public final long getDateMs() {
        return this.dateMs;
    }

    public final double getMaxC() {
        return this.maxC;
    }

    public final double getMinC() {
        return this.minC;
    }

    public final Integer getPrecipPct() {
        return this.precipPct;
    }
}
