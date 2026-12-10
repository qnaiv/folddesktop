package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Habit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/HabitDone;", "", "exerciseId", "", "at", "", "via", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getExerciseId", "()Ljava/lang/String;", "getAt", "()J", "getVia", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HabitDone {
    public static final int $stable = 0;
    private final long at;
    private final String exerciseId;
    private final String via;

    public static /* synthetic */ HabitDone copy$default(HabitDone habitDone, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = habitDone.exerciseId;
        }
        if ((i & 2) != 0) {
            j = habitDone.at;
        }
        if ((i & 4) != 0) {
            str2 = habitDone.via;
        }
        return habitDone.copy(str, j, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExerciseId() {
        return this.exerciseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVia() {
        return this.via;
    }

    public final HabitDone copy(String exerciseId, long at, String via) {
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Intrinsics.checkNotNullParameter(via, "via");
        return new HabitDone(exerciseId, at, via);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HabitDone)) {
            return false;
        }
        HabitDone habitDone = (HabitDone) other;
        return Intrinsics.areEqual(this.exerciseId, habitDone.exerciseId) && this.at == habitDone.at && Intrinsics.areEqual(this.via, habitDone.via);
    }

    public int hashCode() {
        return (((this.exerciseId.hashCode() * 31) + Long.hashCode(this.at)) * 31) + this.via.hashCode();
    }

    public String toString() {
        return "HabitDone(exerciseId=" + this.exerciseId + ", at=" + this.at + ", via=" + this.via + ")";
    }

    public HabitDone(String exerciseId, long at, String via) {
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Intrinsics.checkNotNullParameter(via, "via");
        this.exerciseId = exerciseId;
        this.at = at;
        this.via = via;
    }

    public final String getExerciseId() {
        return this.exerciseId;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getVia() {
        return this.via;
    }
}
