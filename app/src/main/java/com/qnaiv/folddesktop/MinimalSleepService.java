package com.qnaiv.folddesktop;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/**
 * Zero-overhead AccessibilityService (subscribes to NO events, never reads window content)
 * used solely so MinimalDreamService can invoke GLOBAL_ACTION_LOCK_SCREEN -> PowerManager.goToSleep()
 * 1.5s after drawing the E-Ink sleep frame.
 *
 * It also filters key events, only while the AI-key E-Ink toggle is on or being set up, so the
 * Razr Fold's AI key can flip E-Ink mode (see AiKeyToggle). Every other key passes through.
 */
public class MinimalSleepService extends AccessibilityService {

    private static volatile MinimalSleepService instance;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        applyServiceConfig();
    }

    private void applyServiceConfig() {
        try {
            AccessibilityServiceInfo info = getServiceInfo();
            if (info == null) {
                info = new AccessibilityServiceInfo();
            }
            info.eventTypes = 0;
            info.notificationTimeout = 1000;
            info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
            if (AiKeyToggle.needsKeyFilter(this)) {
                info.flags |= AccessibilityServiceInfo.FLAG_REQUEST_FILTER_KEY_EVENTS;
            } else {
                info.flags &= ~AccessibilityServiceInfo.FLAG_REQUEST_FILTER_KEY_EVENTS;
            }
            setServiceInfo(info);
        } catch (Throwable ignored) {
        }
    }

    public static void refreshConfig() {
        MinimalSleepService svc = instance;
        if (svc != null) {
            svc.applyServiceConfig();
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    protected boolean onKeyEvent(KeyEvent event) {
        try {
            return AiKeyToggle.onKeyEvent(this, event);
        } catch (Throwable ignored) {
            return false;
        }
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
