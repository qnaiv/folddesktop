package com.qnaiv.folddesktop;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: FootprintMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010!\u001a\u00020\bJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u00062"}, d2 = {"Lcom/qnaiv/folddesktop/FpRequest;", "", "mode", "", "points", "", "Lcom/qnaiv/folddesktop/LocEntry;", "chip", "", "widthPx", "heightPx", "dpPx", "", "spPx", "accentArgb", "inkArgb", "labelPoints", "<init>", "(ILjava/util/List;Ljava/lang/String;IIFFIILjava/util/List;)V", "getMode", "()I", "getPoints", "()Ljava/util/List;", "getChip", "()Ljava/lang/String;", "getWidthPx", "getHeightPx", "getDpPx", "()F", "getSpPx", "getAccentArgb", "getInkArgb", "getLabelPoints", "key", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class FpRequest {
    private final int accentArgb;
    private final String chip;
    private final float dpPx;
    private final int heightPx;
    private final int inkArgb;
    private final List<LocEntry> labelPoints;
    private final int mode;
    private final List<LocEntry> points;
    private final float spPx;
    private final int widthPx;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    public final List<LocEntry> component10() {
        return this.labelPoints;
    }

    public final List<LocEntry> component2() {
        return this.points;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChip() {
        return this.chip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidthPx() {
        return this.widthPx;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getDpPx() {
        return this.dpPx;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getSpPx() {
        return this.spPx;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAccentArgb() {
        return this.accentArgb;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getInkArgb() {
        return this.inkArgb;
    }

    public final FpRequest copy(int mode, List<LocEntry> points, String chip, int widthPx, int heightPx, float dpPx, float spPx, int accentArgb, int inkArgb, List<LocEntry> labelPoints) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(chip, "chip");
        Intrinsics.checkNotNullParameter(labelPoints, "labelPoints");
        return new FpRequest(mode, points, chip, widthPx, heightPx, dpPx, spPx, accentArgb, inkArgb, labelPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FpRequest)) {
            return false;
        }
        FpRequest fpRequest = (FpRequest) other;
        return this.mode == fpRequest.mode && Intrinsics.areEqual(this.points, fpRequest.points) && Intrinsics.areEqual(this.chip, fpRequest.chip) && this.widthPx == fpRequest.widthPx && this.heightPx == fpRequest.heightPx && Float.compare(this.dpPx, fpRequest.dpPx) == 0 && Float.compare(this.spPx, fpRequest.spPx) == 0 && this.accentArgb == fpRequest.accentArgb && this.inkArgb == fpRequest.inkArgb && Intrinsics.areEqual(this.labelPoints, fpRequest.labelPoints);
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.mode) * 31) + this.points.hashCode()) * 31) + this.chip.hashCode()) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx)) * 31) + Float.hashCode(this.dpPx)) * 31) + Float.hashCode(this.spPx)) * 31) + Integer.hashCode(this.accentArgb)) * 31) + Integer.hashCode(this.inkArgb)) * 31) + this.labelPoints.hashCode();
    }

    public String toString() {
        return "FpRequest(mode=" + this.mode + ", points=" + this.points + ", chip=" + this.chip + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", dpPx=" + this.dpPx + ", spPx=" + this.spPx + ", accentArgb=" + this.accentArgb + ", inkArgb=" + this.inkArgb + ", labelPoints=" + this.labelPoints + ")";
    }

    public FpRequest(int mode, List<LocEntry> points, String chip, int widthPx, int heightPx, float dpPx, float spPx, int accentArgb, int inkArgb, List<LocEntry> labelPoints) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(chip, "chip");
        Intrinsics.checkNotNullParameter(labelPoints, "labelPoints");
        this.mode = mode;
        this.points = points;
        this.chip = chip;
        this.widthPx = widthPx;
        this.heightPx = heightPx;
        this.dpPx = dpPx;
        this.spPx = spPx;
        this.accentArgb = accentArgb;
        this.inkArgb = inkArgb;
        this.labelPoints = labelPoints;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FpRequest(int i, List list, String str, int i2, int i3, float f, float f2, int i4, int i5, List list2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i6 & 512) == 0) {
            listEmptyList = list2;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(i, list, str, i2, i3, f, f2, i4, i5, listEmptyList);
    }

    public final int getMode() {
        return this.mode;
    }

    public final List<LocEntry> getPoints() {
        return this.points;
    }

    public final String getChip() {
        return this.chip;
    }

    public final int getWidthPx() {
        return this.widthPx;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final float getDpPx() {
        return this.dpPx;
    }

    public final float getSpPx() {
        return this.spPx;
    }

    public final int getAccentArgb() {
        return this.accentArgb;
    }

    public final int getInkArgb() {
        return this.inkArgb;
    }

    public final List<LocEntry> getLabelPoints() {
        return this.labelPoints;
    }

    public final String key() throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder();
        sb.append("z3|");
        sb.append(this.mode).append('|').append(this.chip).append('|').append(this.widthPx).append('x').append(this.heightPx).append('|').append(this.accentArgb).append('|').append(this.inkArgb).append('|');
        for (LocEntry p : this.points) {
            StringBuilder sbAppend = sb.append(p.getTs()).append(',');
            double lat = p.getLat();
            double d = AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength;
            sbAppend.append((int) (lat * d)).append(',').append((int) (p.getLng() * d)).append(';');
        }
        sb.append('#');
        for (LocEntry p2 : this.labelPoints) {
            sb.append(p2.getTs()).append(',').append(p2.getLabel()).append(';');
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qnaiv.folddesktop.FpRequest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FpRequest.key$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence key$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
