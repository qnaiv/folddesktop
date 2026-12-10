package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tHÇ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010!\u001a\u00020\u0005H×\u0001J\t\u0010\"\u001a\u00020\u0007H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006#"}, d2 = {"Lcom/qnaiv/folddesktop/WeatherNow;", "", "curTempC", "", "curCode", "", "label", "", "days", "", "Lcom/qnaiv/folddesktop/WeatherDay;", "hours", "Lcom/qnaiv/folddesktop/HourPoint;", "<init>", "(DILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCurTempC", "()D", "getCurCode", "()I", "getLabel", "()Ljava/lang/String;", "getDays", "()Ljava/util/List;", "getHours", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WeatherNow {
    public static final int $stable = 8;
    private final int curCode;
    private final double curTempC;
    private final List<WeatherDay> days;
    private final List<HourPoint> hours;
    private final String label;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WeatherNow copy$default(WeatherNow weatherNow, double d, int i, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = weatherNow.curTempC;
        }
        double d2 = d;
        if ((i2 & 2) != 0) {
            i = weatherNow.curCode;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = weatherNow.label;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            list = weatherNow.days;
        }
        List list3 = list;
        if ((i2 & 16) != 0) {
            list2 = weatherNow.hours;
        }
        return weatherNow.copy(d2, i3, str2, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getCurTempC() {
        return this.curTempC;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurCode() {
        return this.curCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<WeatherDay> component4() {
        return this.days;
    }

    public final List<HourPoint> component5() {
        return this.hours;
    }

    public final WeatherNow copy(double curTempC, int curCode, String label, List<WeatherDay> days, List<HourPoint> hours) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(hours, "hours");
        return new WeatherNow(curTempC, curCode, label, days, hours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeatherNow)) {
            return false;
        }
        WeatherNow weatherNow = (WeatherNow) other;
        return Double.compare(this.curTempC, weatherNow.curTempC) == 0 && this.curCode == weatherNow.curCode && Intrinsics.areEqual(this.label, weatherNow.label) && Intrinsics.areEqual(this.days, weatherNow.days) && Intrinsics.areEqual(this.hours, weatherNow.hours);
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.curTempC) * 31) + Integer.hashCode(this.curCode)) * 31) + this.label.hashCode()) * 31) + this.days.hashCode()) * 31) + this.hours.hashCode();
    }

    public String toString() {
        return "WeatherNow(curTempC=" + this.curTempC + ", curCode=" + this.curCode + ", label=" + this.label + ", days=" + this.days + ", hours=" + this.hours + ")";
    }

    public WeatherNow(double curTempC, int curCode, String label, List<WeatherDay> days, List<HourPoint> hours) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(hours, "hours");
        this.curTempC = curTempC;
        this.curCode = curCode;
        this.label = label;
        this.days = days;
        this.hours = hours;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WeatherNow(double d, int i, String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i2 & 16) == 0) {
            listEmptyList = list2;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(d, i, str, list, listEmptyList);
    }

    public final int getCurCode() {
        return this.curCode;
    }

    public final double getCurTempC() {
        return this.curTempC;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<WeatherDay> getDays() {
        return this.days;
    }

    public final List<HourPoint> getHours() {
        return this.hours;
    }
}
