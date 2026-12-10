package com.qnaiv.folddesktop;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Notif.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/qnaiv/folddesktop/NotifListener;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "onNotificationPosted", "", "sbn", "Landroid/service/notification/StatusBarNotification;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotifListener extends NotificationListenerService {
    public static final int $stable = 0;

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        CharSequence charSequence;
        String string;
        CharSequence charSequence2;
        String string2;
        CharSequence charSequence3;
        String string3;
        if (sbn == null) {
            return;
        }
        try {
            if (Intrinsics.areEqual(sbn.getPackageName(), getPackageName())) {
                return;
            }
            Notification notification = sbn.getNotification();
            int flags = notification != null ? notification.flags : 0;
            if ((flags & 2) == 0 && (flags & 512) == 0) {
                Notification notification2 = sbn.getNotification();
                String string4 = null;
                Bundle extras = notification2 != null ? notification2.extras : null;
                String title = (extras == null || (charSequence3 = extras.getCharSequence(NotificationCompat.EXTRA_TITLE)) == null || (string3 = charSequence3.toString()) == null) ? null : StringsKt.trim((CharSequence) string3).toString();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String text = (extras == null || (charSequence2 = extras.getCharSequence(NotificationCompat.EXTRA_TEXT)) == null || (string2 = charSequence2.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
                if (text == null) {
                    text = "";
                }
                if (StringsKt.isBlank(text)) {
                    if (extras != null && (charSequence = extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT)) != null && (string = charSequence.toString()) != null) {
                        string4 = StringsKt.trim((CharSequence) string).toString();
                    }
                    if (string4 != null) {
                        str = string4;
                    }
                    text = str;
                }
                long postTime = sbn.getPostTime();
                String packageName = sbn.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                String strTake = StringsKt.take(title, 40);
                String strTake2 = StringsKt.take(text, 400);
                String key = sbn.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                NotifStore.INSTANCE.append(this, new NotifEntry(postTime, packageName, strTake, strTake2, key));
            }
        } catch (Throwable th) {
        }
    }
}
