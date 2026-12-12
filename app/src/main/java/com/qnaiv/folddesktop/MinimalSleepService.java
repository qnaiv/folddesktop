package com.qnaiv.folddesktop;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.view.accessibility.AccessibilityEvent;

/**
 * AccessibilityService used for:
 * 1. MinimalDreamService -> GLOBAL_ACTION_LOCK_SCREEN -> PowerManager.goToSleep()
 * 2. Optional system-wide E-Ink waveform optimization (scroll/typing fast mode + crisp restore + anti-fade refresh)
 * Never reads window content (canRetrieveWindowContent="false").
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
            if (MinimalOptionsActivity.isSystemEinkOptEnabled(this)) {
                info.eventTypes = AccessibilityEvent.TYPE_VIEW_SCROLLED
                        | AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED
                        | AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
                        | AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED;
                info.notificationTimeout = 40;
            } else {
                info.eventTypes = 0;
                info.notificationTimeout = 1000;
            }
            info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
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
        if (event == null) {
            return;
        }
        MinimalEinkHelper.onSystemAccessibilityEvent(this, event);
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
