package com.qnaiv.folddesktop;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconPack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/IconPackInfo;", "", "pkg", "", "label", "icon", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getPkg", "()Ljava/lang/String;", "getLabel", "getIcon", "()Landroid/graphics/Bitmap;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IconPackInfo {
    public static final int $stable = 8;
    private final Bitmap icon;
    private final String label;
    private final String pkg;

    public static /* synthetic */ IconPackInfo copy$default(IconPackInfo iconPackInfo, String str, String str2, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iconPackInfo.pkg;
        }
        if ((i & 2) != 0) {
            str2 = iconPackInfo.label;
        }
        if ((i & 4) != 0) {
            bitmap = iconPackInfo.icon;
        }
        return iconPackInfo.copy(str, str2, bitmap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bitmap getIcon() {
        return this.icon;
    }

    public final IconPackInfo copy(String pkg, String label, Bitmap icon) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        return new IconPackInfo(pkg, label, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconPackInfo)) {
            return false;
        }
        IconPackInfo iconPackInfo = (IconPackInfo) other;
        return Intrinsics.areEqual(this.pkg, iconPackInfo.pkg) && Intrinsics.areEqual(this.label, iconPackInfo.label) && Intrinsics.areEqual(this.icon, iconPackInfo.icon);
    }

    public int hashCode() {
        return (((this.pkg.hashCode() * 31) + this.label.hashCode()) * 31) + (this.icon == null ? 0 : this.icon.hashCode());
    }

    public String toString() {
        return "IconPackInfo(pkg=" + this.pkg + ", label=" + this.label + ", icon=" + this.icon + ")";
    }

    public IconPackInfo(String pkg, String label, Bitmap icon) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        this.pkg = pkg;
        this.label = label;
        this.icon = icon;
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPkg() {
        return this.pkg;
    }
}
