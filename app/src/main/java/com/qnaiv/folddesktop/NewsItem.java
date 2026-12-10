package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/NewsItem;", "", "title", "", "link", "pubMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getTitle", "()Ljava/lang/String;", "getLink", "getPubMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewsItem {
    public static final int $stable = 0;
    private final String link;
    private final long pubMs;
    private final String title;

    public static /* synthetic */ NewsItem copy$default(NewsItem newsItem, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newsItem.title;
        }
        if ((i & 2) != 0) {
            str2 = newsItem.link;
        }
        if ((i & 4) != 0) {
            j = newsItem.pubMs;
        }
        return newsItem.copy(str, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPubMs() {
        return this.pubMs;
    }

    public final NewsItem copy(String title, String link, long pubMs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(link, "link");
        return new NewsItem(title, link, pubMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsItem)) {
            return false;
        }
        NewsItem newsItem = (NewsItem) other;
        return Intrinsics.areEqual(this.title, newsItem.title) && Intrinsics.areEqual(this.link, newsItem.link) && this.pubMs == newsItem.pubMs;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.link.hashCode()) * 31) + Long.hashCode(this.pubMs);
    }

    public String toString() {
        return "NewsItem(title=" + this.title + ", link=" + this.link + ", pubMs=" + this.pubMs + ")";
    }

    public NewsItem(String title, String link, long pubMs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(link, "link");
        this.title = title;
        this.link = link;
        this.pubMs = pubMs;
    }

    public /* synthetic */ NewsItem(String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? 0L : j);
    }

    public final String getLink() {
        return this.link;
    }

    public final long getPubMs() {
        return this.pubMs;
    }

    public final String getTitle() {
        return this.title;
    }
}
