package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0018\u001a\u00020\u0003H×\u0001J\t\u0010\u0019\u001a\u00020\u0006H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/qnaiv/folddesktop/HourWeather;", "", "hour", "", "temp", "text", "", "dayOffset", "<init>", "(IILjava/lang/String;I)V", "getHour", "()I", "getTemp", "getText", "()Ljava/lang/String;", "getDayOffset", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HourWeather {
    public static final int $stable = 0;
    private final int dayOffset;
    private final int hour;
    private final int temp;
    private final String text;

    public static /* synthetic */ HourWeather copy$default(HourWeather hourWeather, int i, int i2, String str, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = hourWeather.hour;
        }
        if ((i4 & 2) != 0) {
            i2 = hourWeather.temp;
        }
        if ((i4 & 4) != 0) {
            str = hourWeather.text;
        }
        if ((i4 & 8) != 0) {
            i3 = hourWeather.dayOffset;
        }
        return hourWeather.copy(i, i2, str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTemp() {
        return this.temp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDayOffset() {
        return this.dayOffset;
    }

    public final HourWeather copy(int hour, int temp, String text, int dayOffset) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new HourWeather(hour, temp, text, dayOffset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HourWeather)) {
            return false;
        }
        HourWeather hourWeather = (HourWeather) other;
        return this.hour == hourWeather.hour && this.temp == hourWeather.temp && Intrinsics.areEqual(this.text, hourWeather.text) && this.dayOffset == hourWeather.dayOffset;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.hour) * 31) + Integer.hashCode(this.temp)) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.dayOffset);
    }

    public String toString() {
        return "HourWeather(hour=" + this.hour + ", temp=" + this.temp + ", text=" + this.text + ", dayOffset=" + this.dayOffset + ")";
    }

    public HourWeather(int hour, int temp, String text, int dayOffset) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.hour = hour;
        this.temp = temp;
        this.text = text;
        this.dayOffset = dayOffset;
    }

    public /* synthetic */ HourWeather(int i, int i2, String str, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, (i4 & 8) != 0 ? 0 : i3);
    }

    public final int getDayOffset() {
        return this.dayOffset;
    }

    public final int getHour() {
        return this.hour;
    }

    public final int getTemp() {
        return this.temp;
    }

    public final String getText() {
        return this.text;
    }
}
