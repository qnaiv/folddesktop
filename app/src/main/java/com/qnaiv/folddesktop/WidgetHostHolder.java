package com.qnaiv.folddesktop;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Widgets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/WidgetHostHolder;", "", "<init>", "()V", "HOST_ID", "", "value", "Landroid/appwidget/AppWidgetHost;", "host", "getHost", "()Landroid/appwidget/AppWidgetHost;", "init", "", "context", "Landroid/content/Context;", "start", "stop", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetHostHolder {
    private static final int HOST_ID = 4711;
    private static AppWidgetHost host;
    public static final WidgetHostHolder INSTANCE = new WidgetHostHolder();
    public static final int $stable = 8;

    private WidgetHostHolder() {
    }

    public final AppWidgetHost getHost() {
        return host;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (host == null) {
            host = new AppWidgetHost(context.getApplicationContext(), HOST_ID);
        }
    }

    public final void start() {
        try {
            AppWidgetHost appWidgetHost = host;
            if (appWidgetHost != null) {
                appWidgetHost.startListening();
            }
        } catch (Throwable th) {
        }
    }

    public final void stop() {
        try {
            AppWidgetHost appWidgetHost = host;
            if (appWidgetHost != null) {
                appWidgetHost.stopListening();
            }
        } catch (Throwable th) {
        }
    }
}
