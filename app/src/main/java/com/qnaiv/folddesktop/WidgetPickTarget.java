package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/qnaiv/folddesktop/WidgetPickTarget;", "", "Insert", "Cell", "Lcom/qnaiv/folddesktop/WidgetPickTarget$Cell;", "Lcom/qnaiv/folddesktop/WidgetPickTarget$Insert;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
interface WidgetPickTarget {

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH×\u0003J\t\u0010\u000e\u001a\u00020\u0003H×\u0001J\t\u0010\u000f\u001a\u00020\u0010H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/WidgetPickTarget$Insert;", "Lcom/qnaiv/folddesktop/WidgetPickTarget;", "afterIndex", "", "<init>", "(I)V", "getAfterIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Insert implements WidgetPickTarget {
        public static final int $stable = 0;
        private final int afterIndex;

        public static /* synthetic */ Insert copy$default(Insert insert, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = insert.afterIndex;
            }
            return insert.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAfterIndex() {
            return this.afterIndex;
        }

        public final Insert copy(int afterIndex) {
            return new Insert(afterIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Insert) && this.afterIndex == ((Insert) other).afterIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.afterIndex);
        }

        public String toString() {
            return "Insert(afterIndex=" + this.afterIndex + ")";
        }

        public Insert(int afterIndex) {
            this.afterIndex = afterIndex;
        }

        public final int getAfterIndex() {
            return this.afterIndex;
        }
    }

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H×\u0003J\t\u0010\u0012\u001a\u00020\u0013H×\u0001J\t\u0010\u0014\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/qnaiv/folddesktop/WidgetPickTarget$Cell;", "Lcom/qnaiv/folddesktop/WidgetPickTarget;", "left", "", "builtin", "", "<init>", "(ZLjava/lang/String;)V", "getLeft", "()Z", "getBuiltin", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Cell implements WidgetPickTarget {
        public static final int $stable = 0;
        private final String builtin;
        private final boolean left;

        public static /* synthetic */ Cell copy$default(Cell cell, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cell.left;
            }
            if ((i & 2) != 0) {
                str = cell.builtin;
            }
            return cell.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBuiltin() {
            return this.builtin;
        }

        public final Cell copy(boolean left, String builtin) {
            Intrinsics.checkNotNullParameter(builtin, "builtin");
            return new Cell(left, builtin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cell)) {
                return false;
            }
            Cell cell = (Cell) other;
            return this.left == cell.left && Intrinsics.areEqual(this.builtin, cell.builtin);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.left) * 31) + this.builtin.hashCode();
        }

        public String toString() {
            return "Cell(left=" + this.left + ", builtin=" + this.builtin + ")";
        }

        public Cell(boolean left, String builtin) {
            Intrinsics.checkNotNullParameter(builtin, "builtin");
            this.left = left;
            this.builtin = builtin;
        }

        public final String getBuiltin() {
            return this.builtin;
        }

        public final boolean getLeft() {
            return this.left;
        }
    }
}
