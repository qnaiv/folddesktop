package com.qnaiv.folddesktop;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.Method;

/**
 * Minimal Phone (MP01) E-Ink display waveform optimizer.
 * Switches between mode 1 (SLOW / high clarity) and mode 3 (ULTRA / fast scroll & typing)
 * automatically using DisplayManager.setRefreshMode(int) without needing root or explicit buttons.
 */
public final class MinimalEinkHelper {

    public static final int MODE_SLOW_CLEAR = 1;
    public static final int MODE_HYBRID = 2;
    public static final int MODE_ULTRA_FAST = 3;
    public static final int MODE_FULL_REFRESH = 5;

    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private static volatile Method setRefreshModeMethod;
    private static volatile boolean methodChecked;
    private static volatile int currentAppMode = MODE_SLOW_CLEAR;
    private static volatile Context lastContext;

    private static final Runnable RESTORE_SLOW_RUNNABLE = () -> {
        Context ctx = lastContext;
        if (ctx != null) {
            setModeInternal(ctx, MODE_SLOW_CLEAR);
        }
    };

    private MinimalEinkHelper() {}

    public static void pulseFastThenRestore(Context context, long restoreDelayMs) {
        if (!MinimalOptionsActivity.isEinkAutoModeEnabled(context)) {
            return;
        }
        lastContext = context.getApplicationContext();
        HANDLER.removeCallbacks(RESTORE_SLOW_RUNNABLE);
        if (currentAppMode != MODE_ULTRA_FAST) {
            setModeInternal(lastContext, MODE_ULTRA_FAST);
        }
        HANDLER.postDelayed(RESTORE_SLOW_RUNNABLE, restoreDelayMs);
    }

    public static void setFastMode(Context context) {
        if (!MinimalOptionsActivity.isEinkAutoModeEnabled(context)) {
            return;
        }
        lastContext = context.getApplicationContext();
        HANDLER.removeCallbacks(RESTORE_SLOW_RUNNABLE);
        if (currentAppMode != MODE_ULTRA_FAST) {
            setModeInternal(lastContext, MODE_ULTRA_FAST);
        }
    }

    public static void setSlowModeNow(Context context) {
        if (context == null || !MinimalOptionsActivity.isEinkAutoModeEnabled(context)) {
            return;
        }
        lastContext = context.getApplicationContext();
        HANDLER.removeCallbacks(RESTORE_SLOW_RUNNABLE);
        if (currentAppMode != MODE_SLOW_CLEAR) {
            setModeInternal(lastContext, MODE_SLOW_CLEAR);
        }
    }

    public static void triggerFullRefresh(Context context) {
        if (context == null || !MinimalOptionsActivity.isMinimalPhoneDevice()) {
            return;
        }
        setModeInternal(context.getApplicationContext(), MODE_FULL_REFRESH);
        currentAppMode = MODE_SLOW_CLEAR;
    }

    private static void setModeInternal(Context ctx, int mode) {
        try {
            DisplayManager dm = (DisplayManager) ctx.getSystemService(Context.DISPLAY_SERVICE);
            if (dm == null) return;
            if (!methodChecked) {
                methodChecked = true;
                Method m = DisplayManager.class.getMethod("setRefreshMode", Integer.TYPE);
                m.setAccessible(true);
                setRefreshModeMethod = m;
            }
            if (setRefreshModeMethod != null) {
                setRefreshModeMethod.invoke(dm, mode);
                if (mode != MODE_FULL_REFRESH) {
                    currentAppMode = mode;
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
