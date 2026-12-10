package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InfoCardEditor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qnaiv/folddesktop/InfoEditRow;", "", "id", "", "spec", "Lcom/qnaiv/folddesktop/InfoCardSpec;", "<init>", "(JLcom/qnaiv/folddesktop/InfoCardSpec;)V", "getId", "()J", "getSpec", "()Lcom/qnaiv/folddesktop/InfoCardSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class InfoEditRow {
    private final long id;
    private final InfoCardSpec spec;

    public static /* synthetic */ InfoEditRow copy$default(InfoEditRow infoEditRow, long j, InfoCardSpec infoCardSpec, int i, Object obj) {
        if ((i & 1) != 0) {
            j = infoEditRow.id;
        }
        if ((i & 2) != 0) {
            infoCardSpec = infoEditRow.spec;
        }
        return infoEditRow.copy(j, infoCardSpec);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InfoCardSpec getSpec() {
        return this.spec;
    }

    public final InfoEditRow copy(long id, InfoCardSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return new InfoEditRow(id, spec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoEditRow)) {
            return false;
        }
        InfoEditRow infoEditRow = (InfoEditRow) other;
        return this.id == infoEditRow.id && Intrinsics.areEqual(this.spec, infoEditRow.spec);
    }

    public int hashCode() {
        return (Long.hashCode(this.id) * 31) + this.spec.hashCode();
    }

    public String toString() {
        return "InfoEditRow(id=" + this.id + ", spec=" + this.spec + ")";
    }

    public InfoEditRow(long id, InfoCardSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.id = id;
        this.spec = spec;
    }

    public final long getId() {
        return this.id;
    }

    public final InfoCardSpec getSpec() {
        return this.spec;
    }
}
