package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Habit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0018\u001a\u00020\u0006H×\u0001J\t\u0010\u0019\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/qnaiv/folddesktop/HabitRule;", "", "id", "", "exerciseId", "startMin", "", "endMin", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getExerciseId", "getStartMin", "()I", "getEndMin", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HabitRule {
    public static final int $stable = 0;
    private final int endMin;
    private final String exerciseId;
    private final String id;
    private final int startMin;

    public static /* synthetic */ HabitRule copy$default(HabitRule habitRule, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = habitRule.id;
        }
        if ((i3 & 2) != 0) {
            str2 = habitRule.exerciseId;
        }
        if ((i3 & 4) != 0) {
            i = habitRule.startMin;
        }
        if ((i3 & 8) != 0) {
            i2 = habitRule.endMin;
        }
        return habitRule.copy(str, str2, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExerciseId() {
        return this.exerciseId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEndMin() {
        return this.endMin;
    }

    public final HabitRule copy(String id, String exerciseId, int startMin, int endMin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        return new HabitRule(id, exerciseId, startMin, endMin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HabitRule)) {
            return false;
        }
        HabitRule habitRule = (HabitRule) other;
        return Intrinsics.areEqual(this.id, habitRule.id) && Intrinsics.areEqual(this.exerciseId, habitRule.exerciseId) && this.startMin == habitRule.startMin && this.endMin == habitRule.endMin;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.exerciseId.hashCode()) * 31) + Integer.hashCode(this.startMin)) * 31) + Integer.hashCode(this.endMin);
    }

    public String toString() {
        return "HabitRule(id=" + this.id + ", exerciseId=" + this.exerciseId + ", startMin=" + this.startMin + ", endMin=" + this.endMin + ")";
    }

    public HabitRule(String id, String exerciseId, int startMin, int endMin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        this.id = id;
        this.exerciseId = exerciseId;
        this.startMin = startMin;
        this.endMin = endMin;
    }

    public final String getId() {
        return this.id;
    }

    public final String getExerciseId() {
        return this.exerciseId;
    }

    public final int getStartMin() {
        return this.startMin;
    }

    public final int getEndMin() {
        return this.endMin;
    }
}
