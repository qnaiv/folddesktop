package com.qnaiv.folddesktop;

import kotlin.Metadata;

/* JADX INFO: compiled from: Focus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0005H×\u0001J\t\u0010\u0016\u001a\u00020\u0017H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/FocusSession;", "", "startMs", "", "minutes", "", "sets", "<init>", "(JII)V", "getStartMs", "()J", "getMinutes", "()I", "getSets", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FocusSession {
    public static final int $stable = 0;
    private final int minutes;
    private final int sets;
    private final long startMs;

    public static /* synthetic */ FocusSession copy$default(FocusSession focusSession, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = focusSession.startMs;
        }
        if ((i3 & 2) != 0) {
            i = focusSession.minutes;
        }
        if ((i3 & 4) != 0) {
            i2 = focusSession.sets;
        }
        return focusSession.copy(j, i, i2);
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

    public final FocusSession copy(long startMs, int minutes, int sets) {
        return new FocusSession(startMs, minutes, sets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FocusSession)) {
            return false;
        }
        FocusSession focusSession = (FocusSession) other;
        return this.startMs == focusSession.startMs && this.minutes == focusSession.minutes && this.sets == focusSession.sets;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startMs) * 31) + Integer.hashCode(this.minutes)) * 31) + Integer.hashCode(this.sets);
    }

    public String toString() {
        return "FocusSession(startMs=" + this.startMs + ", minutes=" + this.minutes + ", sets=" + this.sets + ")";
    }

    public FocusSession(long startMs, int minutes, int sets) {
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
}
