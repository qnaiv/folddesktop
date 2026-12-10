package com.qnaiv.folddesktop;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Redesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÇ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001c\u001a\u00020\u001dH×\u0001J\t\u0010\u001e\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/qnaiv/folddesktop/InfoCardSpec;", "", "kind", "Lcom/qnaiv/folddesktop/InfoCardKind;", "url", "", HintConstants.AUTOFILL_HINT_NAME, "visible", "", "halfWidth", "<init>", "(Lcom/qnaiv/folddesktop/InfoCardKind;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getKind", "()Lcom/qnaiv/folddesktop/InfoCardKind;", "getUrl", "()Ljava/lang/String;", "getName", "getVisible", "()Z", "getHalfWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InfoCardSpec {
    public static final int $stable = 0;
    private final boolean halfWidth;
    private final InfoCardKind kind;
    private final String name;
    private final String url;
    private final boolean visible;

    public static /* synthetic */ InfoCardSpec copy$default(InfoCardSpec infoCardSpec, InfoCardKind infoCardKind, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            infoCardKind = infoCardSpec.kind;
        }
        if ((i & 2) != 0) {
            str = infoCardSpec.url;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = infoCardSpec.name;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = infoCardSpec.visible;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = infoCardSpec.halfWidth;
        }
        return infoCardSpec.copy(infoCardKind, str3, str4, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InfoCardKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHalfWidth() {
        return this.halfWidth;
    }

    public final InfoCardSpec copy(InfoCardKind kind, String url, String name, boolean visible, boolean halfWidth) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        return new InfoCardSpec(kind, url, name, visible, halfWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoCardSpec)) {
            return false;
        }
        InfoCardSpec infoCardSpec = (InfoCardSpec) other;
        return this.kind == infoCardSpec.kind && Intrinsics.areEqual(this.url, infoCardSpec.url) && Intrinsics.areEqual(this.name, infoCardSpec.name) && this.visible == infoCardSpec.visible && this.halfWidth == infoCardSpec.halfWidth;
    }

    public int hashCode() {
        return (((((((this.kind.hashCode() * 31) + this.url.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.visible)) * 31) + Boolean.hashCode(this.halfWidth);
    }

    public String toString() {
        return "InfoCardSpec(kind=" + this.kind + ", url=" + this.url + ", name=" + this.name + ", visible=" + this.visible + ", halfWidth=" + this.halfWidth + ")";
    }

    public InfoCardSpec(InfoCardKind kind, String url, String name, boolean visible, boolean halfWidth) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        this.kind = kind;
        this.url = url;
        this.name = name;
        this.visible = visible;
        this.halfWidth = halfWidth;
    }

    public /* synthetic */ InfoCardSpec(InfoCardKind infoCardKind, String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(infoCardKind, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2);
    }

    public final InfoCardKind getKind() {
        return this.kind;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean getHalfWidth() {
        return this.halfWidth;
    }
}
