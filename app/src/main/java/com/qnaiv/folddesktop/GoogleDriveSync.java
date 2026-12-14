package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Tasks;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/**
 * Google Drive transport for the launcher's sync.
 *
 * SyncManager keeps its merge logic; its GitHub calls (ghGet / ghPut) are
 * redirected here by the repack smali. The sync file is a single sync.json in
 * the Drive appDataFolder, which only this app can see. Access comes from
 * Google Play services' AuthorizationClient with the drive.appdata scope, so
 * no token is stored by the app itself.
 *
 * Return codes follow what SyncManager expects from the GitHub API:
 * 200 ok, 404 no file yet, 409 someone else wrote first (retry),
 * 401 needs sign-in, -1 network error.
 */
public final class GoogleDriveSync {

    public static final String SCOPE_APPDATA = "https://www.googleapis.com/auth/drive.appdata";

    private static final String FILE_NAME = "sync.json";
    private static final String PREFS = "sync";
    private static final String KEY_ON = "google_on";
    private static final String KEY_ENABLED = "enabled";
    private static final String DRIVE = "https://www.googleapis.com/drive/v3/files";
    private static final String UPLOAD = "https://www.googleapis.com/upload/drive/v3/files";

    private static volatile Context appContext;
    private static volatile String lastSha;
    private static volatile String lastText;

    private GoogleDriveSync() {
    }

    // ---------------------------------------------------------------- state

    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    private static void remember(Context c) {
        if (c != null && appContext == null) {
            appContext = c.getApplicationContext();
        }
    }

    /** Stands in for SyncStore.token(): non-blank while signed in to Google. */
    public static String marker(Context c) {
        remember(c);
        return isSignedIn(c) ? "google" : "";
    }

    public static boolean isSignedIn(Context c) {
        return sp(c).getBoolean(KEY_ON, false);
    }

    public static void setSignedIn(Context c, boolean on) {
        SharedPreferences.Editor e = sp(c).edit().putBoolean(KEY_ON, on);
        if (on) {
            e.putBoolean(KEY_ENABLED, true);
        }
        e.apply();
    }

    /** Called from the settings row ("Googleアカウント"). */
    public static void openLogin() {
        Context c = appContext;
        if (c == null) {
            return;
        }
        Intent i = new Intent(c, GoogleSignInActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        c.startActivity(i);
    }

    public static AuthorizationRequest request() {
        return AuthorizationRequest.builder()
                .setRequestedScopes(Collections.singletonList(new Scope(SCOPE_APPDATA)))
                .build();
    }

    /** Asks SyncManager for a sync right away (called after sign-in). */
    public static void syncNow(Context c) {
        try {
            Class<?> k = Class.forName("com.qnaiv.folddesktop.SyncManager");
            Object inst = k.getField("INSTANCE").get(null);
            k.getMethod("syncNow", Context.class, boolean.class).invoke(inst, c, true);
        } catch (Throwable ignored) {
        }
    }

    public static String lastSha() {
        return lastSha;
    }

    public static String lastText() {
        return lastText;
    }

    // ---------------------------------------------------------------- token

    private static final class NeedsSignIn extends Exception {
    }

    private static String accessToken(Context c) throws Exception {
        AuthorizationResult r = Tasks.await(
                Identity.getAuthorizationClient(c).authorize(request()), 30, TimeUnit.SECONDS);
        if (r.hasResolution() || r.getAccessToken() == null) {
            throw new NeedsSignIn();
        }
        return r.getAccessToken();
    }

    // ----------------------------------------------------------------- http

    private static final class Resp {
        final int code;
        final String body;

        Resp(int code, String body) {
            this.code = code;
            this.body = body;
        }
    }

    private static Resp http(String method, String url, String token,
                             String contentType, byte[] body) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        try {
            if ("PATCH".equals(method)) {
                // HttpURLConnection has no PATCH; Google APIs accept the override header.
                conn.setRequestMethod("POST");
                conn.setRequestProperty("X-HTTP-Method-Override", "PATCH");
            } else {
                conn.setRequestMethod(method);
            }
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(30000);
            conn.setRequestProperty("Authorization", "Bearer " + token);
            conn.setRequestProperty("User-Agent", "FoldDesktop-Sync");
            if (body != null) {
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", contentType);
                OutputStream os = conn.getOutputStream();
                try {
                    os.write(body);
                } finally {
                    os.close();
                }
            }
            int code = conn.getResponseCode();
            InputStream is = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
            return new Resp(code, is == null ? "" : readAll(is));
        } finally {
            conn.disconnect();
        }
    }

    private static String readAll(InputStream is) throws IOException {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = is.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        } finally {
            is.close();
        }
    }

    /** One call with a fresh token; on 401 the cached token is dropped and the call is retried once. */
    private static Resp call(Context c, String method, String url,
                             String contentType, byte[] body) throws Exception {
        String token = accessToken(c);
        Resp r = http(method, url, token, contentType, body);
        if (r.code == 401) {
            try {
                GoogleAuthUtil.clearToken(c, token);
            } catch (Exception ignored) {
            }
            token = accessToken(c);
            r = http(method, url, token, contentType, body);
        }
        return r;
    }

    /** Returns {id, version} of sync.json in appDataFolder, or null when there is none. */
    private static String[] findFile(Context c) throws Exception {
        String q = URLEncoder.encode("name='" + FILE_NAME + "' and trashed=false", "UTF-8");
        Resp r = call(c, "GET", DRIVE + "?spaces=appDataFolder&orderBy=createdTime&pageSize=10"
                + "&fields=files(id,version)&q=" + q, null, null);
        if (r.code != 200) {
            throw new HttpError(r.code);
        }
        JSONArray files = new JSONObject(r.body).optJSONArray("files");
        if (files == null || files.length() == 0) {
            return null;
        }
        JSONObject f = files.getJSONObject(0);
        return new String[]{f.getString("id"), f.optString("version", "")};
    }

    private static final class HttpError extends Exception {
        final int code;

        HttpError(int code) {
            this.code = code;
        }
    }

    private static int codeFor(Throwable t) {
        if (t instanceof HttpError) {
            return ((HttpError) t).code;
        }
        if (t instanceof NeedsSignIn) {
            return 401;
        }
        return -1;
    }

    // ------------------------------------------------------- sync transport

    /** Replaces SyncManager.ghGet. Sets lastSha ("id:version") and lastText. */
    public static int fetch(Context c) {
        remember(c);
        lastSha = null;
        lastText = null;
        try {
            String[] f = findFile(c);
            if (f == null) {
                return 404;
            }
            Resp r = call(c, "GET", DRIVE + "/" + f[0] + "?alt=media", null, null);
            if (r.code != 200) {
                return r.code;
            }
            lastSha = f[0] + ":" + f[1];
            lastText = r.body;
            return 200;
        } catch (Throwable t) {
            return codeFor(t);
        }
    }

    /** Replaces SyncManager.ghPut. sha is what fetch() returned (null when there was no file). */
    public static int put(Context c, String text, String sha) {
        remember(c);
        try {
            byte[] content = text.getBytes(StandardCharsets.UTF_8);
            String[] f = findFile(c);
            if (sha == null) {
                if (f != null) {
                    return 409;
                }
                String boundary = "folddesktop" + System.nanoTime();
                JSONObject meta = new JSONObject();
                meta.put("name", FILE_NAME);
                meta.put("parents", new JSONArray().put("appDataFolder"));
                meta.put("mimeType", "application/json");
                ByteArrayOutputStream body = new ByteArrayOutputStream();
                String head = "--" + boundary + "\r\n"
                        + "Content-Type: application/json; charset=UTF-8\r\n\r\n"
                        + meta + "\r\n"
                        + "--" + boundary + "\r\n"
                        + "Content-Type: application/json; charset=UTF-8\r\n\r\n";
                body.write(head.getBytes(StandardCharsets.UTF_8));
                body.write(content);
                body.write(("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
                Resp r = call(c, "POST", UPLOAD + "?uploadType=multipart&fields=id,version",
                        "multipart/related; boundary=" + boundary, body.toByteArray());
                return r.code;
            }
            int sep = sha.lastIndexOf(':');
            String id = sep < 0 ? sha : sha.substring(0, sep);
            String version = sep < 0 ? "" : sha.substring(sep + 1);
            if (f == null || !f[0].equals(id) || !f[1].equals(version)) {
                return 409;
            }
            Resp r = call(c, "PATCH", UPLOAD + "/" + id + "?uploadType=media&fields=id,version",
                    "application/json; charset=UTF-8", content);
            return r.code;
        } catch (Throwable t) {
            return codeFor(t);
        }
    }
}
