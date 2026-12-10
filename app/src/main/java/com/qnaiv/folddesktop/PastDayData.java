package com.qnaiv.folddesktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/qnaiv/folddesktop/PastDayData;", "", "sessions", "", "Lcom/qnaiv/folddesktop/UsageSession;", "events", "Lcom/qnaiv/folddesktop/CalEvent;", "photoBursts", "Lcom/qnaiv/folddesktop/PhotoBurst;", "notifEntries", "Lcom/qnaiv/folddesktop/NotifEntry;", "locEntries", "Lcom/qnaiv/folddesktop/LocEntry;", "focusSessions", "Lcom/qnaiv/folddesktop/FocusSession;", "nightRecords", "Lcom/qnaiv/folddesktop/NightRecord;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSessions", "()Ljava/util/List;", "getEvents", "getPhotoBursts", "getNotifEntries", "getLocEntries", "getFocusSessions", "getNightRecords", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PastDayData {
    public static final int $stable = 8;
    private final List<CalEvent> events;
    private final List<FocusSession> focusSessions;
    private final List<LocEntry> locEntries;
    private final List<NightRecord> nightRecords;
    private final List<NotifEntry> notifEntries;
    private final List<PhotoBurst> photoBursts;
    private final List<UsageSession> sessions;

    public PastDayData(List<UsageSession> sessions, List<CalEvent> events, List<PhotoBurst> photoBursts, List<NotifEntry> notifEntries, List<LocEntry> locEntries, List<FocusSession> focusSessions, List<NightRecord> nightRecords) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(photoBursts, "photoBursts");
        Intrinsics.checkNotNullParameter(notifEntries, "notifEntries");
        Intrinsics.checkNotNullParameter(locEntries, "locEntries");
        Intrinsics.checkNotNullParameter(focusSessions, "focusSessions");
        Intrinsics.checkNotNullParameter(nightRecords, "nightRecords");
        this.sessions = sessions;
        this.events = events;
        this.photoBursts = photoBursts;
        this.notifEntries = notifEntries;
        this.locEntries = locEntries;
        this.focusSessions = focusSessions;
        this.nightRecords = nightRecords;
    }

    public final List<UsageSession> getSessions() {
        return this.sessions;
    }

    public final List<CalEvent> getEvents() {
        return this.events;
    }

    public final List<PhotoBurst> getPhotoBursts() {
        return this.photoBursts;
    }

    public final List<NotifEntry> getNotifEntries() {
        return this.notifEntries;
    }

    public final List<LocEntry> getLocEntries() {
        return this.locEntries;
    }

    public final List<FocusSession> getFocusSessions() {
        return this.focusSessions;
    }

    public final List<NightRecord> getNightRecords() {
        return this.nightRecords;
    }
}
