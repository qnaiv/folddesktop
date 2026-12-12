package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.net.Uri;
import android.os.Process;
import androidx.compose.runtime.MutableState;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class UninstallHelper {
    private static volatile WeakReference<MutableState<Object>> shortcutsStateRef;

    private UninstallHelper() {
    }

    public static void setShortcutsState(MutableState<Object> state) {
        shortcutsStateRef = state != null ? new WeakReference<>(state) : null;
    }

    public static void updateShortcutsState(Object list) {
        WeakReference<MutableState<Object>> ref = shortcutsStateRef;
        if (ref == null) {
            return;
        }
        MutableState<Object> state = ref.get();
        if (state != null && list != null) {
            state.setValue(list);
        }
    }

    public static boolean canUninstall(Context context, String pkg) {
        if (context == null || pkg == null || pkg.isEmpty()) {
            return false;
        }
        if (pkg.equals(context.getPackageName())) {
            return false;
        }
        try {
            PackageManager pm = context.getPackageManager();
            ApplicationInfo ai = pm.getApplicationInfo(pkg, 0);
            boolean isSystem = (ai.flags & ApplicationInfo.FLAG_SYSTEM) != 0;
            boolean isUpdatedSystem = (ai.flags & ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) != 0;
            return !isSystem || isUpdatedSystem;
        } catch (Throwable t) {
            return false;
        }
    }

    public static void uninstallApp(Context context, String pkg) {
        if (context == null || pkg == null || pkg.isEmpty()) {
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_DELETE, Uri.parse("package:" + pkg));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable ignored) {
        }
    }

    public static Function0<Unit> createAppUninstallAction(final Context context, final String pkg, final Function0<Unit> onDismiss) {
        if (!canUninstall(context, pkg)) {
            return null;
        }
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                if (onDismiss != null) {
                    onDismiss.invoke();
                }
                uninstallApp(context, pkg);
                return Unit.INSTANCE;
            }
        };
    }

    public static void uninstallShortcut(Context context, String pkg, String id, String key) {
        if (context == null || pkg == null || id == null) {
            return;
        }
        try {
            LauncherApps la = (LauncherApps) context.getSystemService(Context.LAUNCHER_APPS_SERVICE);
            if (la != null && la.hasShortcutHostPermission()) {
                LauncherApps.ShortcutQuery q = new LauncherApps.ShortcutQuery()
                        .setPackage(pkg)
                        .setQueryFlags(LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED);
                List<ShortcutInfo> current = la.getShortcuts(q, Process.myUserHandle());
                List<String> remaining = new ArrayList<>();
                if (current != null) {
                    for (ShortcutInfo info : current) {
                        if (info.isPinned() && !id.equals(info.getId())) {
                            remaining.add(info.getId());
                        }
                    }
                }
                la.pinShortcuts(pkg, remaining, Process.myUserHandle());
            }
        } catch (Throwable ignored) {
        }
        if (key != null && !key.isEmpty()) {
            try {
                SharedPreferences sp = context.getSharedPreferences("launcher", Context.MODE_PRIVATE);
                removeFromCommaList(sp, "pinned", key);
                removeFromCommaList(sp, "dock_pinned", key);
            } catch (Throwable ignored) {
            }
        }
    }

    private static void removeFromCommaList(SharedPreferences sp, String prefKey, String target) {
        String raw = sp.getString(prefKey, null);
        if (raw == null || raw.isEmpty()) {
            return;
        }
        String[] parts = raw.split(",");
        StringBuilder sb = new StringBuilder();
        boolean changed = false;
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (trimmed.equals(target)) {
                changed = true;
                continue;
            }
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(trimmed);
        }
        if (changed) {
            sp.edit().putString(prefKey, sb.toString()).apply();
        }
    }
}
