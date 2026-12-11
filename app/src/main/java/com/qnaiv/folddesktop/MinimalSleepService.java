package com.qnaiv.folddesktop;

import android.accessibilityservice.AccessibilityService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.view.accessibility.AccessibilityEvent;

/**
 * Zero-overhead AccessibilityService (subscribes to NO events, never reads window content)
 * used solely so MinimalDreamService can invoke GLOBAL_ACTION_LOCK_SCREEN -> PowerManager.goToSleep()
 * 1.5s after drawing the E-Ink sleep frame—matching Minimal Phone's stock MyDreamService (uid 1000)
 * while preserving fingerprint unlock and dropping display/SoC power to 0 mW (mWakefulness=Asleep).
 */
public class MinimalSleepService extends AccessibilityService {

    private static volatile MinimalSleepService instance;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Intentionally empty: accessibilityEventTypes="" subscribes to zero events.
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public boolean onUnbind(Intent intent) {
        if (instance == this) {
            instance = null;
        }
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        if (instance == this) {
            instance = null;
        }
        super.onDestroy();
    }

    public static boolean lockScreenNow() {
        MinimalSleepService svc = instance;
        if (svc == null) {
            return false;
        }
        try {
            return svc.performGlobalAction(GLOBAL_ACTION_LOCK_SCREEN);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean isEnabled(Context ctx) {
        if (instance != null) {
            return true;
        }
        if (ctx == null) {
            return false;
        }
        try {
            String enabled = Settings.Secure.getString(
                    ctx.getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
            if (enabled == null || enabled.isEmpty()) {
                return false;
            }
            String flat = new ComponentName(ctx, MinimalSleepService.class).flattenToString();
            String shortFlat = new ComponentName(ctx, MinimalSleepService.class).flattenToShortString();
            return enabled.contains(flat) || enabled.contains(shortFlat);
        } catch (Throwable ignored) {
            return false;
        }
    }
}
