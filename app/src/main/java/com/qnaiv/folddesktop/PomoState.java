package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006("}, d2 = {"Lcom/qnaiv/folddesktop/PomoState;", "", "phase", "", "end", "", "min", "", "paused", "start", "round", "origin", "upd", "<init>", "(Ljava/lang/String;JIJJILjava/lang/String;J)V", "getPhase", "()Ljava/lang/String;", "getEnd", "()J", "getMin", "()I", "getPaused", "getStart", "getRound", "getOrigin", "getUpd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class PomoState {
    private final long end;
    private final int min;
    private final String origin;
    private final long paused;
    private final String phase;
    private final int round;
    private final long start;
    private final long upd;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPaused() {
        return this.paused;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRound() {
        return this.round;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getUpd() {
        return this.upd;
    }

    public final PomoState copy(String phase, long end, int min, long paused, long start, int round, String origin, long upd) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new PomoState(phase, end, min, paused, start, round, origin, upd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PomoState)) {
            return false;
        }
        PomoState pomoState = (PomoState) other;
        return Intrinsics.areEqual(this.phase, pomoState.phase) && this.end == pomoState.end && this.min == pomoState.min && this.paused == pomoState.paused && this.start == pomoState.start && this.round == pomoState.round && Intrinsics.areEqual(this.origin, pomoState.origin) && this.upd == pomoState.upd;
    }

    public int hashCode() {
        return (((((((((((((this.phase.hashCode() * 31) + Long.hashCode(this.end)) * 31) + Integer.hashCode(this.min)) * 31) + Long.hashCode(this.paused)) * 31) + Long.hashCode(this.start)) * 31) + Integer.hashCode(this.round)) * 31) + this.origin.hashCode()) * 31) + Long.hashCode(this.upd);
    }

    public String toString() {
        return "PomoState(phase=" + this.phase + ", end=" + this.end + ", min=" + this.min + ", paused=" + this.paused + ", start=" + this.start + ", round=" + this.round + ", origin=" + this.origin + ", upd=" + this.upd + ")";
    }

    public PomoState(String phase, long end, int min, long paused, long start, int round, String origin, long upd) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.phase = phase;
        this.end = end;
        this.min = min;
        this.paused = paused;
        this.start = start;
        this.round = round;
        this.origin = origin;
        this.upd = upd;
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getMin() {
        return this.min;
    }

    public final String getPhase() {
        return this.phase;
    }

    public final long getPaused() {
        return this.paused;
    }

    public final int getRound() {
        return this.round;
    }

    public final long getStart() {
        return this.start;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final long getUpd() {
        return this.upd;
    }
}
