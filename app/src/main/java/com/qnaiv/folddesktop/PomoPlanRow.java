package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusUi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001 B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J:\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/qnaiv/folddesktop/PomoPlanRow;", "", "timeMs", "", "planMin", "", "session", "Lcom/qnaiv/folddesktop/FocusSession;", "state", "<init>", "(JLjava/lang/Integer;Lcom/qnaiv/folddesktop/FocusSession;I)V", "getTimeMs", "()J", "getPlanMin", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSession", "()Lcom/qnaiv/folddesktop/FocusSession;", "getState", "()I", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/Integer;Lcom/qnaiv/folddesktop/FocusSession;I)Lcom/qnaiv/folddesktop/PomoPlanRow;", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class PomoPlanRow {
    public static final int DONE = 0;
    public static final int MISSED = 3;
    public static final int UNPLANNED = 1;
    public static final int UPCOMING = 2;
    private final Integer planMin;
    private final FocusSession session;
    private final int state;
    private final long timeMs;

    public static /* synthetic */ PomoPlanRow copy$default(PomoPlanRow pomoPlanRow, long j, Integer num, FocusSession focusSession, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = pomoPlanRow.timeMs;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            num = pomoPlanRow.planMin;
        }
        Integer num2 = num;
        if ((i2 & 4) != 0) {
            focusSession = pomoPlanRow.session;
        }
        FocusSession focusSession2 = focusSession;
        if ((i2 & 8) != 0) {
            i = pomoPlanRow.state;
        }
        return pomoPlanRow.copy(j2, num2, focusSession2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeMs() {
        return this.timeMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPlanMin() {
        return this.planMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FocusSession getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final PomoPlanRow copy(long timeMs, Integer planMin, FocusSession session, int state) {
        return new PomoPlanRow(timeMs, planMin, session, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PomoPlanRow)) {
            return false;
        }
        PomoPlanRow pomoPlanRow = (PomoPlanRow) other;
        return this.timeMs == pomoPlanRow.timeMs && Intrinsics.areEqual(this.planMin, pomoPlanRow.planMin) && Intrinsics.areEqual(this.session, pomoPlanRow.session) && this.state == pomoPlanRow.state;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.timeMs) * 31) + (this.planMin == null ? 0 : this.planMin.hashCode())) * 31) + (this.session != null ? this.session.hashCode() : 0)) * 31) + Integer.hashCode(this.state);
    }

    public String toString() {
        return "PomoPlanRow(timeMs=" + this.timeMs + ", planMin=" + this.planMin + ", session=" + this.session + ", state=" + this.state + ")";
    }

    public PomoPlanRow(long timeMs, Integer planMin, FocusSession session, int state) {
        this.timeMs = timeMs;
        this.planMin = planMin;
        this.session = session;
        this.state = state;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public final Integer getPlanMin() {
        return this.planMin;
    }

    public final FocusSession getSession() {
        return this.session;
    }

    public final int getState() {
        return this.state;
    }
}
