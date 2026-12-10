package com.qnaiv.folddesktop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Notif.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001b\u001a\u00020\u001cH×\u0001J\t\u0010\u001d\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/qnaiv/folddesktop/NotifEntry;", "", "timeMs", "", "pkg", "", "title", "text", "key", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTimeMs", "()J", "getPkg", "()Ljava/lang/String;", "getTitle", "getText", "getKey", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NotifEntry {
    public static final int $stable = 0;
    private final String key;
    private final String pkg;
    private final String text;
    private final long timeMs;
    private final String title;

    public static /* synthetic */ NotifEntry copy$default(NotifEntry notifEntry, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = notifEntry.timeMs;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = notifEntry.pkg;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = notifEntry.title;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = notifEntry.text;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = notifEntry.key;
        }
        return notifEntry.copy(j2, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeMs() {
        return this.timeMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final NotifEntry copy(long timeMs, String pkg, String title, String text, String key) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(key, "key");
        return new NotifEntry(timeMs, pkg, title, text, key);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotifEntry)) {
            return false;
        }
        NotifEntry notifEntry = (NotifEntry) other;
        return this.timeMs == notifEntry.timeMs && Intrinsics.areEqual(this.pkg, notifEntry.pkg) && Intrinsics.areEqual(this.title, notifEntry.title) && Intrinsics.areEqual(this.text, notifEntry.text) && Intrinsics.areEqual(this.key, notifEntry.key);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.timeMs) * 31) + this.pkg.hashCode()) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.key.hashCode();
    }

    public String toString() {
        return "NotifEntry(timeMs=" + this.timeMs + ", pkg=" + this.pkg + ", title=" + this.title + ", text=" + this.text + ", key=" + this.key + ")";
    }

    public NotifEntry(long timeMs, String pkg, String title, String text, String key) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(key, "key");
        this.timeMs = timeMs;
        this.pkg = pkg;
        this.title = title;
        this.text = text;
        this.key = key;
    }

    public /* synthetic */ NotifEntry(long j, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public final String getTitle() {
        return this.title;
    }
}
