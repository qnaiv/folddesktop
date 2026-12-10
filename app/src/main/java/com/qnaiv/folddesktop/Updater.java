package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u00011B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010%\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0016\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0011J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J\n\u0010*\u001a\u0004\u0018\u00010\tH\u0002J\u000e\u0010+\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0018\u0010,\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u00100\u001a\u00020.H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00062"}, d2 = {"Lcom/qnaiv/folddesktop/Updater;", "", "<init>", "()V", "LATEST_URL", "", "CHECK_INTERVAL_MS", "", "<set-?>", "Lcom/qnaiv/folddesktop/Updater$Info;", "available", "getAvailable", "()Lcom/qnaiv/folddesktop/Updater$Info;", "setAvailable", "(Lcom/qnaiv/folddesktop/Updater$Info;)V", "available$delegate", "Landroidx/compose/runtime/MutableState;", "", "downloading", "getDownloading", "()Z", "setDownloading", "(Z)V", "downloading$delegate", "", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "()I", "setProgress", "(I)V", "progress$delegate", "toast", "", "ctx", "Landroid/content/Context;", NotificationCompat.CATEGORY_MESSAGE, "installedCode", "maybeCheck", "checkNow", "manual", "httpGet", "url", "fetchLatest", "startDownload", "download", "out", "Ljava/io/File;", "install", "apk", "Info", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Updater {
    public static final int $stable = 0;
    private static final long CHECK_INTERVAL_MS = 21600000;
    private static final String LATEST_URL = "https://api.github.com/repos/qnaiv/folddesktop/releases/latest";
    public static final Updater INSTANCE = new Updater();

    /* JADX INFO: renamed from: available$delegate, reason: from kotlin metadata */
    private static final MutableState available = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: downloading$delegate, reason: from kotlin metadata */
    private static final MutableState downloading = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: progress$delegate, reason: from kotlin metadata */
    private static final MutableState progress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    private Updater() {
    }

    /* JADX INFO: compiled from: Updater.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0003H×\u0001J\t\u0010\u0016\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/qnaiv/folddesktop/Updater$Info;", "", "versionCode", "", "versionName", "", "apkUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getVersionCode", "()I", "getVersionName", "()Ljava/lang/String;", "getApkUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Info {
        public static final int $stable = 0;
        private final String apkUrl;
        private final int versionCode;
        private final String versionName;

        public static /* synthetic */ Info copy$default(Info info, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = info.versionCode;
            }
            if ((i2 & 2) != 0) {
                str = info.versionName;
            }
            if ((i2 & 4) != 0) {
                str2 = info.apkUrl;
            }
            return info.copy(i, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final Info copy(int versionCode, String versionName, String apkUrl) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            return new Info(versionCode, versionName, apkUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return this.versionCode == info.versionCode && Intrinsics.areEqual(this.versionName, info.versionName) && Intrinsics.areEqual(this.apkUrl, info.apkUrl);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.versionCode) * 31) + this.versionName.hashCode()) * 31) + this.apkUrl.hashCode();
        }

        public String toString() {
            return "Info(versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", apkUrl=" + this.apkUrl + ")";
        }

        public Info(int versionCode, String versionName, String apkUrl) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            this.versionCode = versionCode;
            this.versionName = versionName;
            this.apkUrl = apkUrl;
        }

        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public final String getVersionName() {
            return this.versionName;
        }
    }

    public final Info getAvailable() {
        State $this$getValue$iv = available;
        return (Info) $this$getValue$iv.getValue();
    }

    public final void setAvailable(Info info) {
        MutableState $this$setValue$iv = available;
        $this$setValue$iv.setValue(info);
    }

    public final boolean getDownloading() {
        State $this$getValue$iv = downloading;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setDownloading(boolean z) {
        MutableState $this$setValue$iv = downloading;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final int getProgress() {
        State $this$getValue$iv = progress;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setProgress(int i) {
        MutableState $this$setValue$iv = progress;
        $this$setValue$iv.setValue(Integer.valueOf(i));
    }

    private final void toast(final Context ctx, final String msg) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qnaiv.folddesktop.Updater$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Updater.toast$lambda$0(ctx, msg);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$0(Context $ctx, String $msg) {
        Toast.makeText($ctx.getApplicationContext(), $msg, 1).show();
    }

    private final long installedCode(Context ctx) {
        return ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).getLongVersionCode();
    }

    public final void maybeCheck(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (new Prefs(ctx).getBool("update_auto", true)) {
            long last = new Prefs(ctx).getLong("lastUpdateCheck", 0L);
            if (System.currentTimeMillis() - last < CHECK_INTERVAL_MS) {
                return;
            }
            checkNow(ctx, false);
        }
    }

    public final void checkNow(Context ctx, final boolean manual) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Context appCtx = ctx.getApplicationContext();
        new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.Updater$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Updater.checkNow$lambda$1(appCtx, manual);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkNow$lambda$1(Context $appCtx, boolean $manual) {
        Intrinsics.checkNotNull($appCtx);
        new Prefs($appCtx).putLong("lastUpdateCheck", System.currentTimeMillis());
        Info info = INSTANCE.fetchLatest();
        if (info == null) {
            if ($manual) {
                INSTANCE.toast($appCtx, "アップデートを確認できませんでした");
            }
        } else {
            if (info.getVersionCode() <= INSTANCE.installedCode($appCtx)) {
                if ($manual) {
                    INSTANCE.toast($appCtx, "最新版です");
                    return;
                }
                return;
            }
            INSTANCE.setAvailable(info);
        }
    }

    private final String httpGet(String url) {
        HttpURLConnection conn = null;
        String str = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection $this$httpGet_u24lambda_u242 = (HttpURLConnection) uRLConnectionOpenConnection;
            $this$httpGet_u24lambda_u242.setConnectTimeout(10000);
            $this$httpGet_u24lambda_u242.setReadTimeout(30000);
            $this$httpGet_u24lambda_u242.setRequestProperty("User-Agent", "FoldDesktop-Updater");
            $this$httpGet_u24lambda_u242.setRequestProperty("Accept", "application/vnd.github+json");
            conn = $this$httpGet_u24lambda_u242;
            if (conn.getResponseCode() == 200) {
                InputStream inputStream = conn.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    str = text;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            if (conn != null) {
            }
        }
        conn.disconnect();
        return str;
    }

    private final Info fetchLatest() {
        String strHttpGet;
        try {
            String strHttpGet2 = httpGet(LATEST_URL);
            if (strHttpGet2 == null) {
                return null;
            }
            JSONObject rel = new JSONObject(strHttpGet2);
            JSONArray assets = rel.getJSONArray("assets");
            String versionJsonUrl = null;
            String apkUrl = null;
            int length = assets.length();
            for (int i = 0; i < length; i++) {
                JSONObject a = assets.getJSONObject(i);
                String name = a.getString(HintConstants.AUTOFILL_HINT_NAME);
                if (Intrinsics.areEqual(name, "version.json")) {
                    versionJsonUrl = a.getString("browser_download_url");
                } else {
                    Intrinsics.checkNotNull(name);
                    if (StringsKt.endsWith$default(name, ".apk", false, 2, (Object) null)) {
                        apkUrl = a.getString("browser_download_url");
                    }
                }
            }
            if (versionJsonUrl == null || (strHttpGet = httpGet(versionJsonUrl)) == null) {
                return null;
            }
            JSONObject vj = new JSONObject(strHttpGet);
            int i2 = vj.getInt("versionCode");
            String string = vj.getString("versionName");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (apkUrl == null) {
                return null;
            }
            return new Info(i2, string, apkUrl);
        } catch (Throwable th) {
            return null;
        }
    }

    public final void startDownload(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Info info = getAvailable();
        if (info == null) {
            return;
        }
        if (!ctx.getPackageManager().canRequestPackageInstalls()) {
            toast(ctx, "このアプリからのインストールを許可してください");
            Intent i = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + ctx.getPackageName())).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
            try {
                ctx.startActivity(i);
                return;
            } catch (Throwable th) {
                return;
            }
        }
        final Context appCtx = ctx.getApplicationContext();
        setDownloading(true);
        setProgress(0);
        new Thread(new Runnable() { // from class: com.qnaiv.folddesktop.Updater$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws XmlPullParserException, IOException {
                Updater.startDownload$lambda$5(appCtx, info);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDownload$lambda$5(Context $appCtx, Info $info) throws XmlPullParserException, IOException {
        boolean ok;
        File $this$startDownload_u24lambda_u245_u24lambda_u244 = new File($appCtx.getCacheDir(), "updates");
        $this$startDownload_u24lambda_u245_u24lambda_u244.mkdirs();
        File out = new File($this$startDownload_u24lambda_u245_u24lambda_u244, "FoldDesktop.apk");
        try {
            ok = INSTANCE.download($info.getApkUrl(), out);
        } catch (Throwable th) {
            ok = false;
        }
        INSTANCE.setDownloading(false);
        if (ok) {
            INSTANCE.setAvailable(null);
            Updater updater = INSTANCE;
            Intrinsics.checkNotNull($appCtx);
            updater.install($appCtx, out);
            return;
        }
        Updater updater2 = INSTANCE;
        Intrinsics.checkNotNull($appCtx);
        updater2.toast($appCtx, "ダウンロードに失敗しました");
    }

    private final boolean download(String url, File out) {
        Throwable th;
        HttpURLConnection conn = null;
        int i = 0;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection $this$download_u24lambda_u246 = (HttpURLConnection) uRLConnectionOpenConnection;
            $this$download_u24lambda_u246.setConnectTimeout(15000);
            $this$download_u24lambda_u246.setReadTimeout(60000);
            $this$download_u24lambda_u246.setRequestProperty("User-Agent", "FoldDesktop-Updater");
            conn = $this$download_u24lambda_u246;
            if (conn.getResponseCode() == 200) {
                try {
                    long total = conn.getContentLengthLong();
                    InputStream inputStream = conn.getInputStream();
                    try {
                        InputStream input = inputStream;
                        int i2 = 0;
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(out);
                            try {
                                FileOutputStream output = fileOutputStream;
                                byte[] buf = new byte[65536];
                                long done = 0;
                                while (true) {
                                    int n = input.read(buf);
                                    if (n < 0) {
                                        break;
                                    }
                                    output.write(buf, i, n);
                                    done += (long) n;
                                    if (total > 0) {
                                        try {
                                            INSTANCE.setProgress((int) ((((long) 100) * done) / total));
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                    input = input;
                                    i2 = i2;
                                    i = 0;
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th3;
                                    }
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream, null);
                                boolean z = out.length() > 0;
                                conn.disconnect();
                                return z;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            Throwable th6 = th;
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(inputStream, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                }
            } else {
                conn.disconnect();
                return false;
            }
        } catch (Throwable th10) {
        }
        if (conn != null) {
            conn.disconnect();
        }
        return false;
    }

    private final void install(Context ctx, File apk) throws XmlPullParserException, IOException {
        Uri uri = FileProvider.getUriForFile(ctx, ctx.getPackageName() + ".fileprovider", apk);
        Intent i = new Intent("android.intent.action.VIEW").setDataAndType(uri, "application/vnd.android.package-archive").addFlags(268435457);
        Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
        ctx.startActivity(i);
    }
}
