package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u000f\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow;", "", "sortMs", "", "getSortMs", "()J", "PastUsage", "FocusSessionRow", "DaySummaryRow", "NightSpanRow", "PastNotif", "PastPhoto", "PastMove", "PastStay", "Section", "DateSection", "WeatherChange", "Now", "FutureEvent", "FutureAlarm", "Note", "Lcom/qnaiv/folddesktop/TlRow$DateSection;", "Lcom/qnaiv/folddesktop/TlRow$DaySummaryRow;", "Lcom/qnaiv/folddesktop/TlRow$FocusSessionRow;", "Lcom/qnaiv/folddesktop/TlRow$FutureAlarm;", "Lcom/qnaiv/folddesktop/TlRow$FutureEvent;", "Lcom/qnaiv/folddesktop/TlRow$NightSpanRow;", "Lcom/qnaiv/folddesktop/TlRow$Note;", "Lcom/qnaiv/folddesktop/TlRow$Now;", "Lcom/qnaiv/folddesktop/TlRow$PastMove;", "Lcom/qnaiv/folddesktop/TlRow$PastNotif;", "Lcom/qnaiv/folddesktop/TlRow$PastPhoto;", "Lcom/qnaiv/folddesktop/TlRow$PastStay;", "Lcom/qnaiv/folddesktop/TlRow$PastUsage;", "Lcom/qnaiv/folddesktop/TlRow$Section;", "Lcom/qnaiv/folddesktop/TlRow$WeatherChange;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TlRow {
    long getSortMs();

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016JL\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÇ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H×\u0003J\t\u0010&\u001a\u00020\tH×\u0001J\t\u0010'\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006("}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$PastUsage;", "Lcom/qnaiv/folddesktop/TlRow;", "pkg", "", "label", "latestStartMs", "", "totalDurMs", "sessions", "", "capMin", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJILjava/lang/Integer;)V", "getPkg", "()Ljava/lang/String;", "getLabel", "getLatestStartMs", "()J", "getTotalDurMs", "getSessions", "()I", "getCapMin", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "sortMs", "getSortMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;JJILjava/lang/Integer;)Lcom/qnaiv/folddesktop/TlRow$PastUsage;", "equals", "", "other", "", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PastUsage implements TlRow {
        public static final int $stable = 0;
        private final Integer capMin;
        private final String label;
        private final long latestStartMs;
        private final String pkg;
        private final int sessions;
        private final long totalDurMs;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getLatestStartMs() {
            return this.latestStartMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTotalDurMs() {
            return this.totalDurMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSessions() {
            return this.sessions;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getCapMin() {
            return this.capMin;
        }

        public final PastUsage copy(String pkg, String label, long latestStartMs, long totalDurMs, int sessions, Integer capMin) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            Intrinsics.checkNotNullParameter(label, "label");
            return new PastUsage(pkg, label, latestStartMs, totalDurMs, sessions, capMin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PastUsage)) {
                return false;
            }
            PastUsage pastUsage = (PastUsage) other;
            return Intrinsics.areEqual(this.pkg, pastUsage.pkg) && Intrinsics.areEqual(this.label, pastUsage.label) && this.latestStartMs == pastUsage.latestStartMs && this.totalDurMs == pastUsage.totalDurMs && this.sessions == pastUsage.sessions && Intrinsics.areEqual(this.capMin, pastUsage.capMin);
        }

        public int hashCode() {
            return (((((((((this.pkg.hashCode() * 31) + this.label.hashCode()) * 31) + Long.hashCode(this.latestStartMs)) * 31) + Long.hashCode(this.totalDurMs)) * 31) + Integer.hashCode(this.sessions)) * 31) + (this.capMin == null ? 0 : this.capMin.hashCode());
        }

        public String toString() {
            return "PastUsage(pkg=" + this.pkg + ", label=" + this.label + ", latestStartMs=" + this.latestStartMs + ", totalDurMs=" + this.totalDurMs + ", sessions=" + this.sessions + ", capMin=" + this.capMin + ")";
        }

        public PastUsage(String pkg, String label, long latestStartMs, long totalDurMs, int sessions, Integer capMin) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            Intrinsics.checkNotNullParameter(label, "label");
            this.pkg = pkg;
            this.label = label;
            this.latestStartMs = latestStartMs;
            this.totalDurMs = totalDurMs;
            this.sessions = sessions;
            this.capMin = capMin;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PastUsage(String str, String str2, long j, long j2, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num2;
            if ((i2 & 32) == 0) {
                num2 = num;
            } else {
                num2 = null;
            }
            this(str, str2, j, j2, i, num2);
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final long getLatestStartMs() {
            return this.latestStartMs;
        }

        public final int getSessions() {
            return this.sessions;
        }

        public final long getTotalDurMs() {
            return this.totalDurMs;
        }

        public final Integer getCapMin() {
            return this.capMin;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.latestStartMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H×\u0003J\t\u0010\u0018\u001a\u00020\u0005H×\u0001J\t\u0010\u0019\u001a\u00020\u001aH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$FocusSessionRow;", "Lcom/qnaiv/folddesktop/TlRow;", "startMs", "", "minutes", "", "sets", "<init>", "(JII)V", "getStartMs", "()J", "getMinutes", "()I", "getSets", "sortMs", "getSortMs", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FocusSessionRow implements TlRow {
        public static final int $stable = 0;
        private final int minutes;
        private final int sets;
        private final long startMs;

        public static /* synthetic */ FocusSessionRow copy$default(FocusSessionRow focusSessionRow, long j, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = focusSessionRow.startMs;
            }
            if ((i3 & 2) != 0) {
                i = focusSessionRow.minutes;
            }
            if ((i3 & 4) != 0) {
                i2 = focusSessionRow.sets;
            }
            return focusSessionRow.copy(j, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartMs() {
            return this.startMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMinutes() {
            return this.minutes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSets() {
            return this.sets;
        }

        public final FocusSessionRow copy(long startMs, int minutes, int sets) {
            return new FocusSessionRow(startMs, minutes, sets);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FocusSessionRow)) {
                return false;
            }
            FocusSessionRow focusSessionRow = (FocusSessionRow) other;
            return this.startMs == focusSessionRow.startMs && this.minutes == focusSessionRow.minutes && this.sets == focusSessionRow.sets;
        }

        public int hashCode() {
            return (((Long.hashCode(this.startMs) * 31) + Integer.hashCode(this.minutes)) * 31) + Integer.hashCode(this.sets);
        }

        public String toString() {
            return "FocusSessionRow(startMs=" + this.startMs + ", minutes=" + this.minutes + ", sets=" + this.sets + ")";
        }

        public FocusSessionRow(long startMs, int minutes, int sets) {
            this.startMs = startMs;
            this.minutes = minutes;
            this.sets = sets;
        }

        public final int getMinutes() {
            return this.minutes;
        }

        public final int getSets() {
            return this.sets;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.startMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÇ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010#H×\u0003J\t\u0010$\u001a\u00020\u0006H×\u0001J\t\u0010%\u001a\u00020&H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$DaySummaryRow;", "Lcom/qnaiv/folddesktop/TlRow;", "dayStart", "", "lastEndMs", "totalMin", "", "sets", "goal", "capOver", "", "isToday", "<init>", "(JJIIIZZ)V", "getDayStart", "()J", "getLastEndMs", "getTotalMin", "()I", "getSets", "getGoal", "getCapOver", "()Z", "sortMs", "getSortMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DaySummaryRow implements TlRow {
        public static final int $stable = 0;
        private final boolean capOver;
        private final long dayStart;
        private final int goal;
        private final boolean isToday;
        private final long lastEndMs;
        private final int sets;
        private final int totalMin;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDayStart() {
            return this.dayStart;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLastEndMs() {
            return this.lastEndMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTotalMin() {
            return this.totalMin;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSets() {
            return this.sets;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getGoal() {
            return this.goal;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCapOver() {
            return this.capOver;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsToday() {
            return this.isToday;
        }

        public final DaySummaryRow copy(long dayStart, long lastEndMs, int totalMin, int sets, int goal, boolean capOver, boolean isToday) {
            return new DaySummaryRow(dayStart, lastEndMs, totalMin, sets, goal, capOver, isToday);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DaySummaryRow)) {
                return false;
            }
            DaySummaryRow daySummaryRow = (DaySummaryRow) other;
            return this.dayStart == daySummaryRow.dayStart && this.lastEndMs == daySummaryRow.lastEndMs && this.totalMin == daySummaryRow.totalMin && this.sets == daySummaryRow.sets && this.goal == daySummaryRow.goal && this.capOver == daySummaryRow.capOver && this.isToday == daySummaryRow.isToday;
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.dayStart) * 31) + Long.hashCode(this.lastEndMs)) * 31) + Integer.hashCode(this.totalMin)) * 31) + Integer.hashCode(this.sets)) * 31) + Integer.hashCode(this.goal)) * 31) + Boolean.hashCode(this.capOver)) * 31) + Boolean.hashCode(this.isToday);
        }

        public String toString() {
            return "DaySummaryRow(dayStart=" + this.dayStart + ", lastEndMs=" + this.lastEndMs + ", totalMin=" + this.totalMin + ", sets=" + this.sets + ", goal=" + this.goal + ", capOver=" + this.capOver + ", isToday=" + this.isToday + ")";
        }

        public DaySummaryRow(long dayStart, long lastEndMs, int totalMin, int sets, int goal, boolean capOver, boolean isToday) {
            this.dayStart = dayStart;
            this.lastEndMs = lastEndMs;
            this.totalMin = totalMin;
            this.sets = sets;
            this.goal = goal;
            this.capOver = capOver;
            this.isToday = isToday;
        }

        public final long getDayStart() {
            return this.dayStart;
        }

        public final long getLastEndMs() {
            return this.lastEndMs;
        }

        public final int getGoal() {
            return this.goal;
        }

        public final int getSets() {
            return this.sets;
        }

        public final int getTotalMin() {
            return this.totalMin;
        }

        public final boolean getCapOver() {
            return this.capOver;
        }

        public final boolean isToday() {
            return this.isToday;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.lastEndMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H×\u0003J\t\u0010\u0017\u001a\u00020\u0018H×\u0001J\t\u0010\u0019\u001a\u00020\u001aH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$NightSpanRow;", "Lcom/qnaiv/folddesktop/TlRow;", "startMs", "", "endMs", "kept", "", "<init>", "(JJZ)V", "getStartMs", "()J", "getEndMs", "getKept", "()Z", "sortMs", "getSortMs", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NightSpanRow implements TlRow {
        public static final int $stable = 0;
        private final long endMs;
        private final boolean kept;
        private final long startMs;

        public static /* synthetic */ NightSpanRow copy$default(NightSpanRow nightSpanRow, long j, long j2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = nightSpanRow.startMs;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = nightSpanRow.endMs;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                z = nightSpanRow.kept;
            }
            return nightSpanRow.copy(j3, j4, z);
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
        public final boolean getKept() {
            return this.kept;
        }

        public final NightSpanRow copy(long startMs, long endMs, boolean kept) {
            return new NightSpanRow(startMs, endMs, kept);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NightSpanRow)) {
                return false;
            }
            NightSpanRow nightSpanRow = (NightSpanRow) other;
            return this.startMs == nightSpanRow.startMs && this.endMs == nightSpanRow.endMs && this.kept == nightSpanRow.kept;
        }

        public int hashCode() {
            return (((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + Boolean.hashCode(this.kept);
        }

        public String toString() {
            return "NightSpanRow(startMs=" + this.startMs + ", endMs=" + this.endMs + ", kept=" + this.kept + ")";
        }

        public NightSpanRow(long startMs, long endMs, boolean kept) {
            this.startMs = startMs;
            this.endMs = endMs;
            this.kept = kept;
        }

        public final long getEndMs() {
            return this.endMs;
        }

        public final boolean getKept() {
            return this.kept;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.endMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÇ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H×\u0003J\t\u0010%\u001a\u00020\u0006H×\u0001J\t\u0010&\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014¨\u0006'"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$PastNotif;", "Lcom/qnaiv/folddesktop/TlRow;", "pkg", "", "label", "count", "", "latestMs", "", "titles", "", "allLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLjava/util/List;Ljava/util/List;)V", "getPkg", "()Ljava/lang/String;", "getLabel", "getCount", "()I", "getLatestMs", "()J", "getTitles", "()Ljava/util/List;", "getAllLines", "sortMs", "getSortMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PastNotif implements TlRow {
        public static final int $stable = 8;
        private final List<String> allLines;
        private final int count;
        private final String label;
        private final long latestMs;
        private final String pkg;
        private final List<String> titles;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PastNotif copy$default(PastNotif pastNotif, String str, String str2, int i, long j, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pastNotif.pkg;
            }
            if ((i2 & 2) != 0) {
                str2 = pastNotif.label;
            }
            String str3 = str2;
            if ((i2 & 4) != 0) {
                i = pastNotif.count;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                j = pastNotif.latestMs;
            }
            long j2 = j;
            if ((i2 & 16) != 0) {
                list = pastNotif.titles;
            }
            List list3 = list;
            if ((i2 & 32) != 0) {
                list2 = pastNotif.allLines;
            }
            return pastNotif.copy(str, str3, i3, j2, list3, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getLatestMs() {
            return this.latestMs;
        }

        public final List<String> component5() {
            return this.titles;
        }

        public final List<String> component6() {
            return this.allLines;
        }

        public final PastNotif copy(String pkg, String label, int count, long latestMs, List<String> titles, List<String> allLines) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(titles, "titles");
            Intrinsics.checkNotNullParameter(allLines, "allLines");
            return new PastNotif(pkg, label, count, latestMs, titles, allLines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PastNotif)) {
                return false;
            }
            PastNotif pastNotif = (PastNotif) other;
            return Intrinsics.areEqual(this.pkg, pastNotif.pkg) && Intrinsics.areEqual(this.label, pastNotif.label) && this.count == pastNotif.count && this.latestMs == pastNotif.latestMs && Intrinsics.areEqual(this.titles, pastNotif.titles) && Intrinsics.areEqual(this.allLines, pastNotif.allLines);
        }

        public int hashCode() {
            return (((((((((this.pkg.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.latestMs)) * 31) + this.titles.hashCode()) * 31) + this.allLines.hashCode();
        }

        public String toString() {
            return "PastNotif(pkg=" + this.pkg + ", label=" + this.label + ", count=" + this.count + ", latestMs=" + this.latestMs + ", titles=" + this.titles + ", allLines=" + this.allLines + ")";
        }

        public PastNotif(String pkg, String label, int count, long latestMs, List<String> titles, List<String> allLines) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(titles, "titles");
            Intrinsics.checkNotNullParameter(allLines, "allLines");
            this.pkg = pkg;
            this.label = label;
            this.count = count;
            this.latestMs = latestMs;
            this.titles = titles;
            this.allLines = allLines;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final long getLatestMs() {
            return this.latestMs;
        }

        public final List<String> getTitles() {
            return this.titles;
        }

        public final List<String> getAllLines() {
            return this.allLines;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.latestMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H×\u0003J\t\u0010\u0012\u001a\u00020\u0013H×\u0001J\t\u0010\u0014\u001a\u00020\u0015H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$PastPhoto;", "Lcom/qnaiv/folddesktop/TlRow;", "b", "Lcom/qnaiv/folddesktop/PhotoBurst;", "<init>", "(Lcom/qnaiv/folddesktop/PhotoBurst;)V", "getB", "()Lcom/qnaiv/folddesktop/PhotoBurst;", "sortMs", "", "getSortMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PastPhoto implements TlRow {
        public static final int $stable = 8;
        private final PhotoBurst b;

        public static /* synthetic */ PastPhoto copy$default(PastPhoto pastPhoto, PhotoBurst photoBurst, int i, Object obj) {
            if ((i & 1) != 0) {
                photoBurst = pastPhoto.b;
            }
            return pastPhoto.copy(photoBurst);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoBurst getB() {
            return this.b;
        }

        public final PastPhoto copy(PhotoBurst b) {
            Intrinsics.checkNotNullParameter(b, "b");
            return new PastPhoto(b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PastPhoto) && Intrinsics.areEqual(this.b, ((PastPhoto) other).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        public String toString() {
            return "PastPhoto(b=" + this.b + ")";
        }

        public PastPhoto(PhotoBurst b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.b = b;
        }

        public final PhotoBurst getB() {
            return this.b;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.b.getStartMs();
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$PastMove;", "Lcom/qnaiv/folddesktop/TlRow;", "ts", "", "label", "", "<init>", "(JLjava/lang/String;)V", "getTs", "()J", "getLabel", "()Ljava/lang/String;", "sortMs", "getSortMs", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PastMove implements TlRow {
        public static final int $stable = 0;
        private final String label;
        private final long ts;

        public static /* synthetic */ PastMove copy$default(PastMove pastMove, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = pastMove.ts;
            }
            if ((i & 2) != 0) {
                str = pastMove.label;
            }
            return pastMove.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTs() {
            return this.ts;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final PastMove copy(long ts, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new PastMove(ts, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PastMove)) {
                return false;
            }
            PastMove pastMove = (PastMove) other;
            return this.ts == pastMove.ts && Intrinsics.areEqual(this.label, pastMove.label);
        }

        public int hashCode() {
            return (Long.hashCode(this.ts) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "PastMove(ts=" + this.ts + ", label=" + this.label + ")";
        }

        public PastMove(long ts, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.ts = ts;
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        public final long getTs() {
            return this.ts;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.ts;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÇ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH×\u0003J\t\u0010\u001c\u001a\u00020\u001dH×\u0001J\t\u0010\u001e\u001a\u00020\u0006H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$PastStay;", "Lcom/qnaiv/folddesktop/TlRow;", "startMs", "", "endMs", "label", "", "ongoing", "", "<init>", "(JJLjava/lang/String;Z)V", "getStartMs", "()J", "getEndMs", "getLabel", "()Ljava/lang/String;", "getOngoing", "()Z", "sortMs", "getSortMs", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PastStay implements TlRow {
        public static final int $stable = 0;
        private final long endMs;
        private final String label;
        private final boolean ongoing;
        private final long startMs;

        public static /* synthetic */ PastStay copy$default(PastStay pastStay, long j, long j2, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = pastStay.startMs;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = pastStay.endMs;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                str = pastStay.label;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                z = pastStay.ongoing;
            }
            return pastStay.copy(j3, j4, str2, z);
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
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getOngoing() {
            return this.ongoing;
        }

        public final PastStay copy(long startMs, long endMs, String label, boolean ongoing) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new PastStay(startMs, endMs, label, ongoing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PastStay)) {
                return false;
            }
            PastStay pastStay = (PastStay) other;
            return this.startMs == pastStay.startMs && this.endMs == pastStay.endMs && Intrinsics.areEqual(this.label, pastStay.label) && this.ongoing == pastStay.ongoing;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.ongoing);
        }

        public String toString() {
            return "PastStay(startMs=" + this.startMs + ", endMs=" + this.endMs + ", label=" + this.label + ", ongoing=" + this.ongoing + ")";
        }

        public PastStay(long startMs, long endMs, String label, boolean ongoing) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.startMs = startMs;
            this.endMs = endMs;
            this.label = label;
            this.ongoing = ongoing;
        }

        public final long getEndMs() {
            return this.endMs;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getOngoing() {
            return this.ongoing;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.startMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H×\u0003J\t\u0010\u0013\u001a\u00020\u0014H×\u0001J\t\u0010\u0015\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$Section;", "Lcom/qnaiv/folddesktop/TlRow;", "label", "", "sortMs", "", "<init>", "(Ljava/lang/String;J)V", "getLabel", "()Ljava/lang/String;", "getSortMs", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Section implements TlRow {
        public static final int $stable = 0;
        private final String label;
        private final long sortMs;

        public static /* synthetic */ Section copy$default(Section section, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = section.label;
            }
            if ((i & 2) != 0) {
                j = section.sortMs;
            }
            return section.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSortMs() {
            return this.sortMs;
        }

        public final Section copy(String label, long sortMs) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Section(label, sortMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.label, section.label) && this.sortMs == section.sortMs;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + Long.hashCode(this.sortMs);
        }

        public String toString() {
            return "Section(label=" + this.label + ", sortMs=" + this.sortMs + ")";
        }

        public Section(String label, long sortMs) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.sortMs = sortMs;
        }

        public final String getLabel() {
            return this.label;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.sortMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H×\u0003J\t\u0010\u0016\u001a\u00020\u0017H×\u0001J\t\u0010\u0018\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$DateSection;", "Lcom/qnaiv/folddesktop/TlRow;", "label", "", "dayStart", "", "sortMs", "<init>", "(Ljava/lang/String;JJ)V", "getLabel", "()Ljava/lang/String;", "getDayStart", "()J", "getSortMs", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DateSection implements TlRow {
        public static final int $stable = 0;
        private final long dayStart;
        private final String label;
        private final long sortMs;

        public static /* synthetic */ DateSection copy$default(DateSection dateSection, String str, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dateSection.label;
            }
            if ((i & 2) != 0) {
                j = dateSection.dayStart;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = dateSection.sortMs;
            }
            return dateSection.copy(str, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDayStart() {
            return this.dayStart;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSortMs() {
            return this.sortMs;
        }

        public final DateSection copy(String label, long dayStart, long sortMs) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new DateSection(label, dayStart, sortMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateSection)) {
                return false;
            }
            DateSection dateSection = (DateSection) other;
            return Intrinsics.areEqual(this.label, dateSection.label) && this.dayStart == dateSection.dayStart && this.sortMs == dateSection.sortMs;
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + Long.hashCode(this.dayStart)) * 31) + Long.hashCode(this.sortMs);
        }

        public String toString() {
            return "DateSection(label=" + this.label + ", dayStart=" + this.dayStart + ", sortMs=" + this.sortMs + ")";
        }

        public DateSection(String label, long dayStart, long sortMs) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.dayStart = dayStart;
            this.sortMs = sortMs;
        }

        public final long getDayStart() {
            return this.dayStart;
        }

        public final String getLabel() {
            return this.label;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.sortMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÇ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH×\u0003J\t\u0010\u001d\u001a\u00020\u001eH×\u0001J\t\u0010\u001f\u001a\u00020\u0007H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006 "}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$WeatherChange;", "Lcom/qnaiv/folddesktop/TlRow;", "atMs", "", "kind", "Lcom/qnaiv/folddesktop/WeatherKind;", "text", "", "sub", "<init>", "(JLcom/qnaiv/folddesktop/WeatherKind;Ljava/lang/String;Ljava/lang/String;)V", "getAtMs", "()J", "getKind", "()Lcom/qnaiv/folddesktop/WeatherKind;", "getText", "()Ljava/lang/String;", "getSub", "sortMs", "getSortMs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WeatherChange implements TlRow {
        public static final int $stable = 0;
        private final long atMs;
        private final WeatherKind kind;
        private final String sub;
        private final String text;

        public static /* synthetic */ WeatherChange copy$default(WeatherChange weatherChange, long j, WeatherKind weatherKind, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = weatherChange.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                weatherKind = weatherChange.kind;
            }
            WeatherKind weatherKind2 = weatherKind;
            if ((i & 4) != 0) {
                str = weatherChange.text;
            }
            String str3 = str;
            if ((i & 8) != 0) {
                str2 = weatherChange.sub;
            }
            return weatherChange.copy(j2, weatherKind2, str3, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final WeatherKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSub() {
            return this.sub;
        }

        public final WeatherChange copy(long atMs, WeatherKind kind, String text, String sub) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(sub, "sub");
            return new WeatherChange(atMs, kind, text, sub);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WeatherChange)) {
                return false;
            }
            WeatherChange weatherChange = (WeatherChange) other;
            return this.atMs == weatherChange.atMs && this.kind == weatherChange.kind && Intrinsics.areEqual(this.text, weatherChange.text) && Intrinsics.areEqual(this.sub, weatherChange.sub);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + this.kind.hashCode()) * 31) + this.text.hashCode()) * 31) + this.sub.hashCode();
        }

        public String toString() {
            return "WeatherChange(atMs=" + this.atMs + ", kind=" + this.kind + ", text=" + this.text + ", sub=" + this.sub + ")";
        }

        public WeatherChange(long atMs, WeatherKind kind, String text, String sub) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(sub, "sub");
            this.atMs = atMs;
            this.kind = kind;
            this.text = text;
            this.sub = sub;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final WeatherKind getKind() {
            return this.kind;
        }

        public final String getSub() {
            return this.sub;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.atMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$Now;", "Lcom/qnaiv/folddesktop/TlRow;", "<init>", "()V", "sortMs", "", "getSortMs", "()J", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Now implements TlRow {
        public static final int $stable = 0;
        public static final Now INSTANCE = new Now();
        private static final long sortMs = Long.MAX_VALUE;

        private Now() {
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return sortMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H×\u0003J\t\u0010\u0012\u001a\u00020\u0013H×\u0001J\t\u0010\u0014\u001a\u00020\u0015H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$FutureEvent;", "Lcom/qnaiv/folddesktop/TlRow;", "e", "Lcom/qnaiv/folddesktop/CalEvent;", "<init>", "(Lcom/qnaiv/folddesktop/CalEvent;)V", "getE", "()Lcom/qnaiv/folddesktop/CalEvent;", "sortMs", "", "getSortMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FutureEvent implements TlRow {
        public static final int $stable = 0;
        private final CalEvent e;

        public static /* synthetic */ FutureEvent copy$default(FutureEvent futureEvent, CalEvent calEvent, int i, Object obj) {
            if ((i & 1) != 0) {
                calEvent = futureEvent.e;
            }
            return futureEvent.copy(calEvent);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CalEvent getE() {
            return this.e;
        }

        public final FutureEvent copy(CalEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return new FutureEvent(e);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FutureEvent) && Intrinsics.areEqual(this.e, ((FutureEvent) other).e);
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "FutureEvent(e=" + this.e + ")";
        }

        public FutureEvent(CalEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            this.e = e;
        }

        public final CalEvent getE() {
            return this.e;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.e.getStartMs();
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH×\u0003J\t\u0010\u0010\u001a\u00020\u0011H×\u0001J\t\u0010\u0012\u001a\u00020\u0013H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$FutureAlarm;", "Lcom/qnaiv/folddesktop/TlRow;", "timeMs", "", "<init>", "(J)V", "getTimeMs", "()J", "sortMs", "getSortMs", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FutureAlarm implements TlRow {
        public static final int $stable = 0;
        private final long timeMs;

        public static /* synthetic */ FutureAlarm copy$default(FutureAlarm futureAlarm, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = futureAlarm.timeMs;
            }
            return futureAlarm.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimeMs() {
            return this.timeMs;
        }

        public final FutureAlarm copy(long timeMs) {
            return new FutureAlarm(timeMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FutureAlarm) && this.timeMs == ((FutureAlarm) other).timeMs;
        }

        public int hashCode() {
            return Long.hashCode(this.timeMs);
        }

        public String toString() {
            return "FutureAlarm(timeMs=" + this.timeMs + ")";
        }

        public FutureAlarm(long timeMs) {
            this.timeMs = timeMs;
        }

        public final long getTimeMs() {
            return this.timeMs;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.timeMs;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H×\u0003J\t\u0010\u0017\u001a\u00020\u0005H×\u0001J\t\u0010\u0018\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/qnaiv/folddesktop/TlRow$Note;", "Lcom/qnaiv/folddesktop/TlRow;", "text", "", "action", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getAction", "()I", "sortMs", "", "getSortMs", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Note implements TlRow {
        public static final int $stable = 0;
        private final int action;
        private final long sortMs;
        private final String text;

        public static /* synthetic */ Note copy$default(Note note, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = note.text;
            }
            if ((i2 & 2) != 0) {
                i = note.action;
            }
            return note.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        public final Note copy(String text, int action) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Note(text, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Note)) {
                return false;
            }
            Note note = (Note) other;
            return Intrinsics.areEqual(this.text, note.text) && this.action == note.action;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Integer.hashCode(this.action);
        }

        public String toString() {
            return "Note(text=" + this.text + ", action=" + this.action + ")";
        }

        public Note(String text, int action) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.action = action;
        }

        public final int getAction() {
            return this.action;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.qnaiv.folddesktop.TlRow
        public long getSortMs() {
            return this.sortMs;
        }
    }
}
