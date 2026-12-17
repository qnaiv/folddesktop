package com.qnaiv.folddesktop;

import android.content.Context;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/**
 * Reflection bridge from plain Java to the base app's Compose components.
 *
 * The base app (classes.dex..classes4.dex) already ships a full Compose
 * settings UI (Settings.kt / FocusUi.kt). Those composables are not on the
 * javac classpath of the repack pipeline, so — following the pattern set by
 * LastNightCardHook — they are invoked reflectively with descriptors verified
 * against the decoded base APK. SettingsRow / SettingsSection /
 * SettingsMenuRow were flipped from private to public in the repack overlay
 * (SettingsKt.smali) so they can be reached with getMethod; the FocusUiKt
 * dialogs stay private and are reached with setAccessible(true).
 *
 * All color values come from the base Ledger singleton (the same source the
 * base settings screen uses), so every theme — 生成り / ダーク琥珀 /
 * 純白＋墨 / 森 / 藍 / epaper / eink2 — is followed automatically once
 * ThemeKt.loadColorTheme() has run.
 */
public final class ComposeBridge {

    private ComposeBridge() {
    }

    // ------------------------------------------------------------ class cache

    private static final Map<String, Class<?>> CLASSES = new HashMap<>();

    private static Class<?> cls(String name) {
        Class<?> c = CLASSES.get(name);
        if (c == null) {
            try {
                c = Class.forName(name);
            } catch (Throwable t) {
                throw new RuntimeException("class not found: " + name, t);
            }
            CLASSES.put(name, c);
        }
        return c;
    }

    private static Method method(Class<?> owner, String name, Class<?>... sig) {
        try {
            return owner.getMethod(name, sig);
        } catch (Throwable ignored) {
            try {
                Method m = owner.getDeclaredMethod(name, sig);
                m.setAccessible(true);
                return m;
            } catch (Throwable t) {
                throw new RuntimeException("method not found: " + owner.getName() + "." + name, t);
            }
        }
    }

    private static Object invoke(Method m, Object target, Object... args) {
        try {
            return m.invoke(target, args);
        } catch (Throwable t) {
            throw new RuntimeException("invoke failed: " + m, t);
        }
    }

    // ------------------------------------------------------------- grouping

    /** Wraps a block of composable calls in a replace group with a stable key. */
    public static void group(Composer c, int key, Runnable body) {
        c.startReplaceGroup(key);
        try {
            body.run();
        } finally {
            c.endReplaceGroup();
        }
    }

    // ---------------------------------------------------------------- state

    public static MutableState<Integer> intState(int initial) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initial, null, 2, null);
    }

    // ---------------------------------------------------------------- theme

    /** ThemeKt.loadColorTheme(Context) — loads the persisted theme into Ledger. */
    public static void loadColorTheme(Context ctx) {
        Method m = method(cls("com.qnaiv.folddesktop.ThemeKt"), "loadColorTheme",
                Context.class);
        invoke(m, null, ctx);
    }

    /** Ledger color as an ARGB int. Getter names look like "getPaper-0d7_KjU". */
    private static Object ledgerInstance;
    private static final Map<String, Method> LEDGER_GETTERS = new HashMap<>();

    public static int ledger(String getterName) {
        try {
            if (ledgerInstance == null) {
                Class<?> ledger = cls("com.qnaiv.folddesktop.Ledger");
                ledgerInstance = ledger.getField("INSTANCE").get(null);
            }
            Method m = LEDGER_GETTERS.get(getterName);
            if (m == null) {
                m = ledgerInstance.getClass().getMethod(getterName);
                LEDGER_GETTERS.put(getterName, m);
            }
            long packed = (Long) m.invoke(ledgerInstance);
            return (int) (packed >>> 32);
        } catch (Throwable t) {
            throw new RuntimeException("ledger getter failed: " + getterName, t);
        }
    }

    public static int paper() {
        return ledger("getPaper-0d7_KjU");
    }

    public static int ink() {
        return ledger("getInk-0d7_KjU");
    }

    public static int sub() {
        return ledger("getSub-0d7_KjU");
    }

    public static int muted() {
        return ledger("getMuted-0d7_KjU");
    }

    public static int accent() {
        return ledger("getAccent-0d7_KjU");
    }

    public static int areaSurface() {
        return ledger("getAreaSurface-0d7_KjU");
    }

    /** ThemeKt.ledgerColorScheme(Composer, int) -> material3 ColorScheme. */
    public static Object colorScheme(Composer c) {
        Method m = method(cls("com.qnaiv.folddesktop.ThemeKt"), "ledgerColorScheme",
                Composer.class, int.class);
        return invoke(m, null, c, 0);
    }

    private static Object shapesInstance;
    private static Object typographyInstance;

    /** MaterialTheme(colorScheme, Shapes(), Typography(), content) — the same
     *  wrapper MainActivity puts around the home UI. */
    public static void materialTheme(Composer c, Object scheme,
                                     Function2<Composer, Integer, kotlin.Unit> content) {
        try {
            if (shapesInstance == null) {
                shapesInstance = cls("androidx.compose.material3.Shapes")
                        .getConstructor().newInstance();
                typographyInstance = cls("androidx.compose.material3.Typography")
                        .getConstructor().newInstance();
            }
        } catch (Throwable t) {
            throw new RuntimeException("material3 defaults unavailable", t);
        }
        Method m = method(cls("androidx.compose.material3.MaterialThemeKt"), "MaterialTheme",
                cls("androidx.compose.material3.ColorScheme"),
                cls("androidx.compose.material3.Shapes"),
                cls("androidx.compose.material3.Typography"),
                Function2.class, Composer.class, int.class, int.class);
        invoke(m, null, scheme, shapesInstance, typographyInstance, content, c, 0, 0);
    }

    // ------------------------------------------------------------ modifiers

    /** Compose Color packing: ARGB in the high 32 bits of the ULong. */
    private static long colorLong(int argb) {
        return (argb & 0xFFFFFFFFL) << 32;
    }

    /** Modifier.background(color, shape=null) — BackgroundKt.background-bw27NRU. */
    public static Modifier bg(Modifier m, int argb) {
        Method mm = method(cls("androidx.compose.foundation.BackgroundKt"),
                "background-bw27NRU", Modifier.class, long.class,
                cls("androidx.compose.ui.graphics.Shape"));
        return (Modifier) invoke(mm, null, m, colorLong(argb), null);
    }

    /** Modifier.padding(l, t, r, b) in dp — PaddingKt.padding-qDBjuR0. */
    public static Modifier pad(Modifier m, float l, float t, float r, float b) {
        Method mm = method(cls("androidx.compose.foundation.layout.PaddingKt"),
                "padding-qDBjuR0", Modifier.class,
                float.class, float.class, float.class, float.class);
        return (Modifier) invoke(mm, null, m, l, t, r, b);
    }

    // ---------------------------------------------------- settings components

    private static Class<?> settingsKt() {
        return cls("com.qnaiv.folddesktop.SettingsKt");
    }

    /** SettingsSection(title) — small muted section label. */
    public static void section(Composer c, String title) {
        Method m = method(settingsKt(), "SettingsSection",
                String.class, Composer.class, int.class);
        invoke(m, null, title, c, 0);
    }

    /** SettingsRow(label, value, alert, onClick) — the standard card row. */
    public static void row(Composer c, String label, String value, boolean alert,
                           Function0<kotlin.Unit> onClick) {
        Method m = method(settingsKt(), "SettingsRow",
                String.class, String.class, boolean.class, Function0.class,
                Composer.class, int.class, int.class);
        invoke(m, null, label, value, alert, onClick, c, 0, 0);
    }

    /** SettingsMenuRow(kind, title, sub, onClick) — icon chip + title/sub + ›. */
    public static void menuRow(Composer c, String kind, String title, String sub,
                               Function0<kotlin.Unit> onClick) {
        Method m = method(settingsKt(), "SettingsMenuRow",
                String.class, String.class, String.class, Function0.class,
                Composer.class, int.class);
        invoke(m, null, kind, title, sub, onClick, c, 0);
    }

    // ----------------------------------------------------------------- text

    private static Object fontWeightBold;

    private static Object boldWeight() {
        if (fontWeightBold == null) {
            try {
                Class<?> fw = cls("androidx.compose.ui.text.font.FontWeight");
                Object companion = fw.getField("Companion").get(null);
                fontWeightBold = companion.getClass().getMethod("getBold").invoke(companion);
            } catch (Throwable t) {
                throw new RuntimeException("FontWeight.Bold unavailable", t);
            }
        }
        return fontWeightBold;
    }

    /**
     * material3 Text with only text / color / fontSize / fontWeight provided;
     * every other parameter takes its Kotlin default (mask 131026, the same
     * mask the base app's own Text calls use).
     */
    public static void text(Composer c, String s, float sp, int argb, boolean bold) {
        Method m = method(cls("androidx.compose.material3.TextKt"), "Text--4IGK_g",
                String.class, Modifier.class, long.class, long.class,
                cls("androidx.compose.ui.text.font.FontStyle"),
                cls("androidx.compose.ui.text.font.FontWeight"),
                cls("androidx.compose.ui.text.font.FontFamily"),
                long.class,
                cls("androidx.compose.ui.text.style.TextDecoration"),
                cls("androidx.compose.ui.text.style.TextAlign"),
                long.class, int.class, boolean.class, int.class, int.class,
                kotlin.jvm.functions.Function1.class,
                cls("androidx.compose.ui.text.TextStyle"),
                Composer.class, int.class, int.class, int.class);
        invoke(m, null, s, null, colorLong(argb), TextUnitKt.getSp(sp),
                null, bold ? boldWeight() : null, null, 0L, null, null, 0L,
                0, false, 0, 0, null, null, c, 0, 0, 131026);
    }

    /** material3 TextButton with a plain text label (mirrors the base
     *  CategoryDetailScreen's back button: all styling defaulted, mask 510). */
    public static void textButton(Composer c, final String label, final int argb,
                                  Function0<kotlin.Unit> onClick) {
        Method m = method(cls("androidx.compose.material3.ButtonKt"), "TextButton",
                Function0.class, Modifier.class, boolean.class,
                cls("androidx.compose.ui.graphics.Shape"),
                cls("androidx.compose.material3.ButtonColors"),
                cls("androidx.compose.material3.ButtonElevation"),
                cls("androidx.compose.foundation.BorderStroke"),
                cls("androidx.compose.foundation.layout.PaddingValues"),
                cls("androidx.compose.foundation.interaction.MutableInteractionSource"),
                kotlin.jvm.functions.Function3.class,
                Composer.class, int.class, int.class);
        kotlin.jvm.functions.Function3<Object, Composer, Integer, kotlin.Unit> content =
                new kotlin.jvm.functions.Function3<Object, Composer, Integer, kotlin.Unit>() {
                    @Override
                    public kotlin.Unit invoke(Object scope, Composer cc, Integer x) {
                        text(cc, label, 14f, argb, false);
                        return kotlin.Unit.INSTANCE;
                    }
                };
        invoke(m, null, onClick, null, false, null, null, null, null, null, null,
                content, c, 0, 510);
    }

    // ------------------------------------------------------- focus components

    private static Class<?> focusUiKt() {
        return cls("com.qnaiv.folddesktop.FocusUiKt");
    }

    /** FocusUiKt.CategoryDetailScreen(cat, apps, onBack, onChanged) — renders
     *  the whole category page (its own chrome and back button). cat=-1 is the
     *  unclassified page. */
    public static void categoryDetail(Composer c, int cat, List<?> apps,
                                      Function0<kotlin.Unit> onBack,
                                      Function0<kotlin.Unit> onChanged) {
        Method m = method(focusUiKt(), "CategoryDetailScreen",
                int.class, List.class, Function0.class, Function0.class,
                Composer.class, int.class);
        invoke(m, null, cat, apps, onBack, onChanged, c, 0);
    }

    /**
     * Invokes one of the private FocusUiKt dialogs reflectively. The caller
     * supplies the exact parameter types (excluding the trailing Composer/int,
     * which are appended here) and the matching arguments.
     */
    public static void dialog(Composer c, String name, Class<?>[] sig, Object... args) {
        Class<?>[] full = new Class<?>[sig.length + 2];
        System.arraycopy(sig, 0, full, 0, sig.length);
        full[sig.length] = Composer.class;
        full[sig.length + 1] = int.class;
        Method m = method(focusUiKt(), name, full);
        Object[] fullArgs = new Object[args.length + 2];
        System.arraycopy(args, 0, fullArgs, 0, args.length);
        fullArgs[args.length] = c;
        fullArgs[args.length + 1] = 0;
        invoke(m, null, fullArgs);
    }
}
