package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÇ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001c\u001a\u00020\u0005H×\u0001J\t\u0010\u001d\u001a\u00020\u0007H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/qnaiv/folddesktop/PhotoBurst;", "", "startMs", "", "count", "", "uri", "", "uris", "", "<init>", "(JILjava/lang/String;Ljava/util/List;)V", "getStartMs", "()J", "getCount", "()I", "getUri", "()Ljava/lang/String;", "getUris", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PhotoBurst {
    public static final int $stable = 8;
    private final int count;
    private final long startMs;
    private final String uri;
    private final List<String> uris;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoBurst copy$default(PhotoBurst photoBurst, long j, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = photoBurst.startMs;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            i = photoBurst.count;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = photoBurst.uri;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            list = photoBurst.uris;
        }
        return photoBurst.copy(j2, i3, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    public final List<String> component4() {
        return this.uris;
    }

    public final PhotoBurst copy(long startMs, int count, String uri, List<String> uris) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uris, "uris");
        return new PhotoBurst(startMs, count, uri, uris);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoBurst)) {
            return false;
        }
        PhotoBurst photoBurst = (PhotoBurst) other;
        return this.startMs == photoBurst.startMs && this.count == photoBurst.count && Intrinsics.areEqual(this.uri, photoBurst.uri) && Intrinsics.areEqual(this.uris, photoBurst.uris);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.startMs) * 31) + Integer.hashCode(this.count)) * 31) + this.uri.hashCode()) * 31) + this.uris.hashCode();
    }

    public String toString() {
        return "PhotoBurst(startMs=" + this.startMs + ", count=" + this.count + ", uri=" + this.uri + ", uris=" + this.uris + ")";
    }

    public PhotoBurst(long startMs, int count, String uri, List<String> uris) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uris, "uris");
        this.startMs = startMs;
        this.count = count;
        this.uri = uri;
        this.uris = uris;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PhotoBurst(long j, int i, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        List listListOf;
        if ((i2 & 8) == 0) {
            listListOf = list;
        } else {
            listListOf = CollectionsKt.listOf(str);
        }
        this(j, i, str, listListOf);
    }

    public final int getCount() {
        return this.count;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUris() {
        return this.uris;
    }
}
