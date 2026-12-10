package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FootprintMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/qnaiv/folddesktop/FpHomeModel;", "", "None", "Show", "Lcom/qnaiv/folddesktop/FpHomeModel$None;", "Lcom/qnaiv/folddesktop/FpHomeModel$Show;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
interface FpHomeModel {

    /* JADX INFO: compiled from: FootprintMap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qnaiv/folddesktop/FpHomeModel$None;", "Lcom/qnaiv/folddesktop/FpHomeModel;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class None implements FpHomeModel {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
        }
    }

    /* JADX INFO: compiled from: FootprintMap.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H×\u0003J\t\u0010\u0019\u001a\u00020\u0006H×\u0001J\t\u0010\u001a\u001a\u00020\bH×\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/qnaiv/folddesktop/FpHomeModel$Show;", "Lcom/qnaiv/folddesktop/FpHomeModel;", "points", "", "Lcom/qnaiv/folddesktop/LocEntry;", "mode", "", "chip", "", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "getPoints", "()Ljava/util/List;", "getMode", "()I", "getChip", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Show implements FpHomeModel {
        public static final int $stable = 8;
        private final String chip;
        private final int mode;
        private final List<LocEntry> points;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Show copy$default(Show show, List list, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = show.points;
            }
            if ((i2 & 2) != 0) {
                i = show.mode;
            }
            if ((i2 & 4) != 0) {
                str = show.chip;
            }
            return show.copy(list, i, str);
        }

        public final List<LocEntry> component1() {
            return this.points;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getChip() {
            return this.chip;
        }

        public final Show copy(List<LocEntry> points, int mode, String chip) {
            Intrinsics.checkNotNullParameter(points, "points");
            Intrinsics.checkNotNullParameter(chip, "chip");
            return new Show(points, mode, chip);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Show)) {
                return false;
            }
            Show show = (Show) other;
            return Intrinsics.areEqual(this.points, show.points) && this.mode == show.mode && Intrinsics.areEqual(this.chip, show.chip);
        }

        public int hashCode() {
            return (((this.points.hashCode() * 31) + Integer.hashCode(this.mode)) * 31) + this.chip.hashCode();
        }

        public String toString() {
            return "Show(points=" + this.points + ", mode=" + this.mode + ", chip=" + this.chip + ")";
        }

        public Show(List<LocEntry> points, int mode, String chip) {
            Intrinsics.checkNotNullParameter(points, "points");
            Intrinsics.checkNotNullParameter(chip, "chip");
            this.points = points;
            this.mode = mode;
            this.chip = chip;
        }

        public final List<LocEntry> getPoints() {
            return this.points;
        }

        public final int getMode() {
            return this.mode;
        }

        public final String getChip() {
            return this.chip;
        }
    }
}
