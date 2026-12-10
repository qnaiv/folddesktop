package com.qnaiv.folddesktop;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÇ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010 \u001a\u00020\bH×\u0001J\t\u0010!\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/qnaiv/folddesktop/AppEntry;", "", "pkg", "", "label", "icon", "Landroid/graphics/Bitmap;", "category", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;I)V", "getPkg", "()Ljava/lang/String;", "getLabel", "getIcon", "()Landroid/graphics/Bitmap;", "getCategory", "()I", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "getImage", "()Landroidx/compose/ui/graphics/ImageBitmap;", "image$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppEntry {
    public static final int $stable = 8;
    private final int category;
    private final Bitmap icon;

    /* JADX INFO: renamed from: image$delegate, reason: from kotlin metadata */
    private final Lazy image;
    private final String label;
    private final String pkg;

    public static /* synthetic */ AppEntry copy$default(AppEntry appEntry, String str, String str2, Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appEntry.pkg;
        }
        if ((i2 & 2) != 0) {
            str2 = appEntry.label;
        }
        if ((i2 & 4) != 0) {
            bitmap = appEntry.icon;
        }
        if ((i2 & 8) != 0) {
            i = appEntry.category;
        }
        return appEntry.copy(str, str2, bitmap, i);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCategory() {
        return this.category;
    }

    public final AppEntry copy(String pkg, String label, Bitmap icon, int category) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new AppEntry(pkg, label, icon, category);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppEntry)) {
            return false;
        }
        AppEntry appEntry = (AppEntry) other;
        return Intrinsics.areEqual(this.pkg, appEntry.pkg) && Intrinsics.areEqual(this.label, appEntry.label) && Intrinsics.areEqual(this.icon, appEntry.icon) && this.category == appEntry.category;
    }

    public int hashCode() {
        return (((((this.pkg.hashCode() * 31) + this.label.hashCode()) * 31) + this.icon.hashCode()) * 31) + Integer.hashCode(this.category);
    }

    public String toString() {
        return "AppEntry(pkg=" + this.pkg + ", label=" + this.label + ", icon=" + this.icon + ", category=" + this.category + ")";
    }

    public AppEntry(String pkg, String label, Bitmap icon, int category) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.pkg = pkg;
        this.label = label;
        this.icon = icon;
        this.category = category;
        this.image = LazyKt.lazy(new Function0() { // from class: com.qnaiv.folddesktop.AppEntry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppEntry.image_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ AppEntry(String str, String str2, Bitmap bitmap, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bitmap, (i2 & 8) != 0 ? -1 : i);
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

    public final int getCategory() {
        return this.category;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageBitmap image_delegate$lambda$0(AppEntry this$0) {
        return AndroidImageBitmap_androidKt.asImageBitmap(this$0.icon);
    }

    public final ImageBitmap getImage() {
        return (ImageBitmap) this.image.getValue();
    }
}
