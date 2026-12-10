package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Habit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0016\u001a\u00020\u0017H×\u0001J\t\u0010\u0018\u001a\u00020\u0019H×\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/qnaiv/folddesktop/HabitBand;", "", "rules", "", "Lcom/qnaiv/folddesktop/HabitRule;", "startMs", "", "endMs", "<init>", "(Ljava/util/List;JJ)V", "getRules", "()Ljava/util/List;", "getStartMs", "()J", "getEndMs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HabitBand {
    public static final int $stable = 8;
    private final long endMs;
    private final List<HabitRule> rules;
    private final long startMs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HabitBand copy$default(HabitBand habitBand, List list, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = habitBand.rules;
        }
        if ((i & 2) != 0) {
            j = habitBand.startMs;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = habitBand.endMs;
        }
        return habitBand.copy(list, j3, j2);
    }

    public final List<HabitRule> component1() {
        return this.rules;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    public final HabitBand copy(List<HabitRule> rules, long startMs, long endMs) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new HabitBand(rules, startMs, endMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HabitBand)) {
            return false;
        }
        HabitBand habitBand = (HabitBand) other;
        return Intrinsics.areEqual(this.rules, habitBand.rules) && this.startMs == habitBand.startMs && this.endMs == habitBand.endMs;
    }

    public int hashCode() {
        return (((this.rules.hashCode() * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs);
    }

    public String toString() {
        return "HabitBand(rules=" + this.rules + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ")";
    }

    public HabitBand(List<HabitRule> rules, long startMs, long endMs) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.rules = rules;
        this.startMs = startMs;
        this.endMs = endMs;
    }

    public final List<HabitRule> getRules() {
        return this.rules;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final long getEndMs() {
        return this.endMs;
    }
}
