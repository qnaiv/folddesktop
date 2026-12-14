package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.Identity;

/**
 * Transparent screen opened from Settings > 同期 > Googleアカウント.
 * Asks Google Play services for the drive.appdata permission (the consent
 * screen is shown by Play services the first time), or offers sign-out when
 * already signed in.
 */
public final class GoogleSignInActivity extends Activity {

    private static final int REQ_AUTH = 7301;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            return;
        }
        if (GoogleDriveSync.isSignedIn(this)) {
            new AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                    .setTitle("Googleアカウント")
                    .setMessage("Googleドライブで同期しています。ログアウトすると、この端末の同期は止まります。")
                    .setPositiveButton("閉じる", (d, w) -> finish())
                    .setNeutralButton("もう一度ログイン", (d, w) -> startAuth())
                    .setNegativeButton("ログアウト", (d, w) -> {
                        GoogleDriveSync.setSignedIn(this, false);
                        Toast.makeText(this, "ログアウトしました", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setOnCancelListener(d -> finish())
                    .show();
        } else {
            startAuth();
        }
    }

    private void startAuth() {
        Identity.getAuthorizationClient(this)
                .authorize(GoogleDriveSync.request())
                .addOnSuccessListener(this::onAuthResult)
                .addOnFailureListener(e -> fail(e.getMessage()));
    }

    private void onAuthResult(AuthorizationResult result) {
        if (result.hasResolution()) {
            PendingIntent pi = result.getPendingIntent();
            if (pi == null) {
                fail("同意画面を開けませんでした");
                return;
            }
            try {
                startIntentSenderForResult(pi.getIntentSender(), REQ_AUTH, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException e) {
                fail(e.getMessage());
            }
        } else if (result.getAccessToken() != null) {
            done();
        } else {
            fail("アクセスを許可されませんでした");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_AUTH) {
            return;
        }
        if (resultCode != RESULT_OK) {
            fail("キャンセルしました");
            return;
        }
        try {
            AuthorizationResult r = Identity.getAuthorizationClient(this).getAuthorizationResultFromIntent(data);
            if (r.getAccessToken() != null) {
                done();
            } else {
                fail("アクセスを許可されませんでした");
            }
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    private void done() {
        GoogleDriveSync.setSignedIn(this, true);
        Toast.makeText(this, "Googleにログインしました。同期を始めます", Toast.LENGTH_SHORT).show();
        GoogleDriveSync.syncNow(getApplicationContext());
        finish();
    }

    private void fail(String why) {
        String msg = "ログインできませんでした" + (why == null || why.isEmpty() ? "" : "（" + why + "）");
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
        finish();
    }
}
