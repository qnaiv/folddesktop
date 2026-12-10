package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÇ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001f\u001a\u00020 H×\u0001J\t\u0010!\u001a\u00020\u0007H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/qnaiv/folddesktop/CalEvent;", "", "id", "", "startMs", "endMs", "title", "", "location", "allDay", "", "<init>", "(JJJLjava/lang/String;Ljava/lang/String;Z)V", "getId", "()J", "getStartMs", "getEndMs", "getTitle", "()Ljava/lang/String;", "getLocation", "getAllDay", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalEvent {
    public static final int $stable = 0;
    private final boolean allDay;
    private final long endMs;
    private final long id;
    private final String location;
    private final long startMs;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAllDay() {
        return this.allDay;
    }

    public final CalEvent copy(long id, long startMs, long endMs, String title, String location, boolean allDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new CalEvent(id, startMs, endMs, title, location, allDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalEvent)) {
            return false;
        }
        CalEvent calEvent = (CalEvent) other;
        return this.id == calEvent.id && this.startMs == calEvent.startMs && this.endMs == calEvent.endMs && Intrinsics.areEqual(this.title, calEvent.title) && Intrinsics.areEqual(this.location, calEvent.location) && this.allDay == calEvent.allDay;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs)) * 31) + this.title.hashCode()) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + Boolean.hashCode(this.allDay);
    }

    public String toString() {
        return "CalEvent(id=" + this.id + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", title=" + this.title + ", location=" + this.location + ", allDay=" + this.allDay + ")";
    }

    public CalEvent(long id, long startMs, long endMs, String title, String location, boolean allDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.startMs = startMs;
        this.endMs = endMs;
        this.title = title;
        this.location = location;
        this.allDay = allDay;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getId() {
        return this.id;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final boolean getAllDay() {
        return this.allDay;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getTitle() {
        return this.title;
    }
}
