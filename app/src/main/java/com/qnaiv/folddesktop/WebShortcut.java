package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shortcuts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/WebShortcut;", "", "pkg", "", "id", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPkg", "()Ljava/lang/String;", "getId", "getLabel", "key", "getKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WebShortcut {
    public static final int $stable = 0;
    private final String id;
    private final String label;
    private final String pkg;

    public static /* synthetic */ WebShortcut copy$default(WebShortcut webShortcut, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webShortcut.pkg;
        }
        if ((i & 2) != 0) {
            str2 = webShortcut.id;
        }
        if ((i & 4) != 0) {
            str3 = webShortcut.label;
        }
        return webShortcut.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final WebShortcut copy(String pkg, String id, String label) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        return new WebShortcut(pkg, id, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebShortcut)) {
            return false;
        }
        WebShortcut webShortcut = (WebShortcut) other;
        return Intrinsics.areEqual(this.pkg, webShortcut.pkg) && Intrinsics.areEqual(this.id, webShortcut.id) && Intrinsics.areEqual(this.label, webShortcut.label);
    }

    public int hashCode() {
        return (((this.pkg.hashCode() * 31) + this.id.hashCode()) * 31) + this.label.hashCode();
    }

    public String toString() {
        return "WebShortcut(pkg=" + this.pkg + ", id=" + this.id + ", label=" + this.label + ")";
    }

    public WebShortcut(String pkg, String id, String label) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        this.pkg = pkg;
        this.id = id;
        this.label = label;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getKey() {
        return ShortcutsKt.SC_PREFIX + this.pkg + ":" + this.id;
    }
}
