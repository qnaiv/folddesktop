package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Sync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u001c\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ'\u00100\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010!2\b\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020!2\u0006\u0010\t\u001a\u00020\nJ\u000e\u00105\u001a\u00020!2\u0006\u0010\t\u001a\u00020\nJ\u0016\u00106\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020!J\u000e\u00107\u001a\u00020!2\u0006\u0010\t\u001a\u00020\nJ\u0016\u00108\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020!J\u0016\u00109\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u0005J\u001e\u0010;\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R/\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010.\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/qnaiv/folddesktop/SyncStore;", "", "<init>", "()V", "PREFS", "", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "token", "setToken", "", "v", "repo", "setRepo", "enabled", "", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "deviceId", "deviceName", "setDeviceName", "<set-?>", "syncing", "getSyncing", "()Z", "setSyncing", "(Z)V", "syncing$delegate", "Landroidx/compose/runtime/MutableState;", "", "lastSyncAtState", "getLastSyncAtState", "()J", "setLastSyncAtState", "(J)V", "lastSyncAtState$delegate", "lastErrorState", "getLastErrorState", "()Ljava/lang/String;", "setLastErrorState", "(Ljava/lang/String;)V", "lastErrorState$delegate", "primed", "prime", "setStatus", "syncAt", "error", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V", "lastSyncAt", "settingsUpdatedAt", "setSettingsUpdatedAt", "habitUpdatedAt", "setHabitUpdatedAt", "syncedHash", "section", "setSyncedHash", "hash", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SyncStore {
    private static final String PREFS = "sync";
    private static boolean primed;
    public static final SyncStore INSTANCE = new SyncStore();

    /* JADX INFO: renamed from: syncing$delegate, reason: from kotlin metadata */
    private static final MutableState syncing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: lastSyncAtState$delegate, reason: from kotlin metadata */
    private static final MutableState lastSyncAtState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);

    /* JADX INFO: renamed from: lastErrorState$delegate, reason: from kotlin metadata */
    private static final MutableState lastErrorState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    public static final int $stable = 8;

    private SyncStore() {
    }

    private final SharedPreferences sp(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }

    public final String token(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("token", "");
        return string == null ? "" : string;
    }

    public final void setToken(Context context, String v) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(v, "v");
        sp(context).edit().putString("token", StringsKt.trim((CharSequence) v).toString()).apply();
    }

    public final String repo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("repo", "qnaiv/folddesktop-sync");
        return string == null ? "qnaiv/folddesktop-sync" : string;
    }

    public final void setRepo(Context context, String v) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(v, "v");
        sp(context).edit().putString("repo", StringsKt.trim((CharSequence) v).toString()).apply();
    }

    public final boolean enabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("enabled", false);
    }

    public final void setEnabled(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean("enabled", on).apply();
    }

    public final String deviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        String it = s.getString("deviceId", null);
        if (it != null) {
            return it;
        }
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        s.edit().putString("deviceId", id).apply();
        return id;
    }

    public final String deviceName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String saved = sp(context).getString("deviceName", null);
        String str = saved;
        if (!(str == null || StringsKt.isBlank(str))) {
            return saved;
        }
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{Build.MANUFACTURER, Build.MODEL});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            Intrinsics.checkNotNull(it);
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String string = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default((List) destination$iv$iv, " ", null, null, 0, null, null, 62, null)).toString();
        if (StringsKt.isBlank(string)) {
            string = "Android";
        }
        return string;
    }

    public final void setDeviceName(Context context, String v) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(v, "v");
        sp(context).edit().putString("deviceName", StringsKt.trim((CharSequence) v).toString()).apply();
    }

    public final boolean getSyncing() {
        State $this$getValue$iv = syncing;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSyncing(boolean z) {
        MutableState $this$setValue$iv = syncing;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final long getLastSyncAtState() {
        State $this$getValue$iv = lastSyncAtState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    public final void setLastSyncAtState(long j) {
        MutableState $this$setValue$iv = lastSyncAtState;
        $this$setValue$iv.setValue(Long.valueOf(j));
    }

    public final String getLastErrorState() {
        State $this$getValue$iv = lastErrorState;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setLastErrorState(String str) {
        MutableState $this$setValue$iv = lastErrorState;
        $this$setValue$iv.setValue(str);
    }

    public final void prime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (primed) {
            return;
        }
        primed = true;
        setLastSyncAtState(sp(context).getLong("lastSyncAt", 0L));
        setLastErrorState(sp(context).getString("lastError", null));
    }

    public final void setStatus(Context context, Long syncAt, String error) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor e = sp(context).edit();
        if (syncAt != null) {
            e.putLong("lastSyncAt", syncAt.longValue());
            setLastSyncAtState(syncAt.longValue());
        }
        if (error == null) {
            e.remove("lastError");
        } else {
            e.putString("lastError", error);
        }
        setLastErrorState(error);
        e.apply();
    }

    public final long lastSyncAt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("lastSyncAt", 0L);
    }

    public final long settingsUpdatedAt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("settingsUpd", 0L);
    }

    public final void setSettingsUpdatedAt(Context context, long v) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putLong("settingsUpd", v).apply();
    }

    public final long habitUpdatedAt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getLong("habitUpd", 0L);
    }

    public final void setHabitUpdatedAt(Context context, long v) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putLong("habitUpd", v).apply();
    }

    public final String syncedHash(Context context, String section) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(section, "section");
        String string = sp(context).getString("syncedHash_" + section, "");
        return string == null ? "" : string;
    }

    public final void setSyncedHash(Context context, String section, String hash) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(hash, "hash");
        sp(context).edit().putString("syncedHash_" + section, hash).apply();
    }
}
