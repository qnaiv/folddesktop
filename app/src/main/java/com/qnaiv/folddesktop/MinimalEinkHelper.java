package com.qnaiv.folddesktop;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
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

    private static final String MINIMAL_REFRESH_DESCRIPTOR =
            "com.minimalcompany.minimalrefreshservice.IMinimalRefreshService";
    private static final int TRANSACTION_SET_REFRESH_MODE = 1;

    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private static volatile IBinder minimalRefreshBinder;
    private static volatile Method setRefreshModeMethod;
    private static volatile boolean methodChecked;
    private static volatile boolean loggedFailure;
    private static volatile int currentAppMode = MODE_SLOW_CLEAR;
    private static volatile Context lastContext;
    private static volatile String lastFgPackage = "";
    private static int scrollPulseCount = 0;
    private static long lastScrollCountAt = 0L;

    private static final Runnable RESTORE_SLOW_RUNNABLE = () -> {
        Context ctx = lastContext;
        if (ctx != null) {
            setModeInternal(ctx, MODE_SLOW_CLEAR);
        }
    };

    private static final Runnable AUTO_CLEAR_RUNNABLE = () -> {
        Context ctx = lastContext;
        if (ctx != null && scrollPulseCount >= 8 && MinimalOptionsActivity.isSystemEinkOptEnabled(ctx)) {
            scrollPulseCount = 0;
            setModeInternal(ctx, MODE_FULL_REFRESH);
            currentAppMode = MODE_SLOW_CLEAR;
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

    public static void onSystemAccessibilityEvent(Context context, AccessibilityEvent event) {
        if (context == null || event == null || !MinimalOptionsActivity.isSystemEinkOptEnabled(context)) {
            return;
        }
        int type = event.getEventType();
        CharSequence pkgCs = event.getPackageName();
        String pkg = pkgCs != null ? pkgCs.toString() : "";
        if ("com.android.systemui".equals(pkg)) {
            return;
        }
        if (type == AccessibilityEvent.TYPE_VIEW_SCROLLED
                || type == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED
                || type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
            lastContext = context.getApplicationContext();
            HANDLER.removeCallbacks(RESTORE_SLOW_RUNNABLE);
            HANDLER.removeCallbacks(AUTO_CLEAR_RUNNABLE);
            if (currentAppMode != MODE_ULTRA_FAST) {
                setModeInternal(lastContext, MODE_ULTRA_FAST);
            }
            HANDLER.postDelayed(RESTORE_SLOW_RUNNABLE, 450L);

            if (type == AccessibilityEvent.TYPE_VIEW_SCROLLED || type == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
                long now = SystemClock.uptimeMillis();
                if (now - lastScrollCountAt >= 300L) {
                    lastScrollCountAt = now;
                    scrollPulseCount++;
                }
                if (scrollPulseCount >= 10) {
                    HANDLER.postDelayed(AUTO_CLEAR_RUNNABLE, 1400L);
                }
            }
        } else if (type == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            if (pkg.isEmpty()) return;
            if (!pkg.equals(lastFgPackage)) {
                lastFgPackage = pkg;
                scrollPulseCount = 0;
                HANDLER.removeCallbacks(AUTO_CLEAR_RUNNABLE);
                lastContext = context.getApplicationContext();
                HANDLER.removeCallbacks(RESTORE_SLOW_RUNNABLE);
                HANDLER.postDelayed(RESTORE_SLOW_RUNNABLE, 350L);
            }
        }
    }

    private static IBinder getMinimalRefreshBinder() {
        IBinder b = minimalRefreshBinder;
        if (b != null && b.isBinderAlive()) {
            return b;
        }
        try {
            Class<?> sm = Class.forName("android.os.ServiceManager");
            Method m = sm.getMethod("getService", String.class);
            Object res = m.invoke(null, "minimal_refresh");
            if (res instanceof IBinder) {
                b = (IBinder) res;
                minimalRefreshBinder = b;
                return b;
            }
        } catch (Throwable t) {
            if (!loggedFailure) {
                loggedFailure = true;
                Log.w("MinimalEink", "getService(minimal_refresh) failed", t);
            }
        }
        return null;
    }

    private static void setModeInternal(Context ctx, int mode) {
        IBinder binder = getMinimalRefreshBinder();
        if (binder != null) {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(MINIMAL_REFRESH_DESCRIPTOR);
                data.writeInt(mode);
                binder.transact(TRANSACTION_SET_REFRESH_MODE, data, reply, 0);
                reply.readException();
                if (mode != MODE_FULL_REFRESH) {
                    currentAppMode = mode;
                }
                return;
            } catch (Throwable t) {
                minimalRefreshBinder = null;
                if (!loggedFailure) {
                    loggedFailure = true;
                    Log.w("MinimalEink", "minimal_refresh transact failed for mode=" + mode, t);
                }
            } finally {
                reply.recycle();
                data.recycle();
            }
        }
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
