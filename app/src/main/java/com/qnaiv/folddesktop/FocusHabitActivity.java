package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/**
 * 「集中と習慣」 — hub + sub-pages, rebuilt as a Compose screen (plan A).
 *
 * The UI is composed from the base app's own settings components
 * (SettingsRow / SettingsSection / SettingsMenuRow, the FocusUiKt dialogs and
 * CategoryDetailScreen) through {@link ComposeBridge}, so colours, spacing,
 * typography, dialogs and theme tracking (Ledger) match the existing
 * settings screen exactly. The previous native (SleepUi) implementation is
 * gone from this screen; SleepUi itself remains for UsageAnalysisActivity
 * and GateBlockActivity.
 *
 * Pages:
 *   hub      — 「いまの状態」 status rows + group menu rows + footer note
 *   集中     — pomodoro / ポモドーロで貯めた時間 / 開く前のひと呼吸
 *   習慣     — 習慣ゲート (toggle, exercises, 時間帯ごとの運動,
 *              対象カテゴリ, 例外にするアプリ)
 *   制限     — 時間帯の制限 / チェックで解除する制限 (GateRules) /
 *              アプリごとの1日の上限 / カテゴリごとの1日の上限
 *   category — delegated to the base CategoryDetailScreen (also -1 =
 *              カテゴリ未設定のアプリ)
 *   gateEdit — チェックで解除する制限 add/edit sub-page (draft based)
 *
 * All values are read/written through the same SharedPreferences keys the
 * base app uses (focus / habit / gate_rules) via FocusPrefs / HabitPrefs /
 * GateRules, so existing settings and the guard service keep working
 * unchanged.
 */
public class FocusHabitActivity extends Activity {

    public static final String EXTRA_PAGE = "page";
    public static final String PAGE_FOCUS = "focus";
    public static final String PAGE_HABIT = "habit";
    public static final String PAGE_RESTRICT = "restrict";

    private static final int PAGE_HUB = 0;
    private static final int PAGE_FOCUS_I = 1;
    private static final int PAGE_HABIT_I = 2;
    private static final int PAGE_RESTRICT_I = 3;
    private static final int PAGE_CAT_I = 4;
    private static final int PAGE_UNCLASSIFIED_I = 5;
    private static final int PAGE_GATE_EDIT_I = 6;

    /** Category display order, same as the base CategoryResolver. */
    private static final int[] CAT_ORDER = {2, 1, 0, 3, 4, 5, 6, 7};

    // dialog kinds (Compose dialogs from FocusUiKt, via ComposeBridge)
    private static final int DLG_NONE = 0;
    private static final int DLG_PRESET = 1;
    private static final int DLG_STEPPER = 2;
    private static final int DLG_TIME = 3;
    private static final int DLG_EXERCISE = 4;
    private static final int DLG_HABIT_RULE = 5;
    private static final int DLG_CAP = 6;
    private static final int DLG_ALLOWED = 7;
    private static final int DLG_APP_PICK = 8;

    private int page = PAGE_HUB;
    private int catDetail = 0;

    private MutableState<Integer> tick;
    private int seq;

    private Map<String, Long> todayUsageMs;
    private List<Object> entriesCache;
    private Set<String> settingsPkgsCache;

    // ---- dialog state (one dialog at a time)
    private int dlg = DLG_NONE;
    private String dlgTitle;
    private int dlgValue;
    private String dlgUnit;
    private List<Integer> dlgOptions;
    private int dlgMin;
    private int dlgMax;
    private Integer dlgBoxed;
    private Object dlgObj;
    private List<?> dlgList;
    private List<String> dlgStrList;
    private Function1<Integer, Unit> dlgOnInt;
    private Function1<Object, Unit> dlgOnObj;
    private Function1<String, Unit> dlgOnStr;
    private Function0<Unit> dlgOnDelete;
    private Runnable dlgOnDismissAction;

    // ---- night window edit chain (開始 -> 終了)
    private int winEditIdx = -1;
    private int[] winWork;
    private List<int[]> winBase;

    // ---- gate rule editor draft
    private GateRules.Rule gateDraft;
    private boolean gateIsNew;

    // ------------------------------------------------------------ lifecycle

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GateRules.ensurePreset(this);
        String p = getIntent() != null ? getIntent().getStringExtra(EXTRA_PAGE) : null;
        if (PAGE_FOCUS.equals(p)) page = PAGE_FOCUS_I;
        else if (PAGE_HABIT.equals(p)) page = PAGE_HABIT_I;
        else if (PAGE_RESTRICT.equals(p)) page = PAGE_RESTRICT_I;

        ComposeBridge.loadColorTheme(this);
        try {
            getWindow().setBackgroundDrawable(new ColorDrawable(ComposeBridge.paper()));
        } catch (Throwable ignored) {
        }
        tick = ComposeBridge.intState(0);
        ComposeView cv = new ComposeView(this);
        cv.setContent(new Function2<Composer, Integer, Unit>() {
            @Override
            public Unit invoke(Composer c, Integer x) {
                compose(c);
                return Unit.INSTANCE;
            }
        });
        setContentView(cv);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (tick != null) refresh();
    }

    @Override
    protected void onPause() {
        super.onPause();
        cancelHold();
    }

    @Override
    public void onBackPressed() {
        cancelHold();
        if (page == PAGE_GATE_EDIT_I || page == PAGE_CAT_I || page == PAGE_UNCLASSIFIED_I) {
            page = PAGE_RESTRICT_I;
            refresh();
        } else if (page != PAGE_HUB) {
            page = PAGE_HUB;
            refresh();
        } else {
            super.onBackPressed();
        }
    }

    // ---------------------------------------------------------- composition

    private void compose(Composer c) {
        Object scheme = ComposeBridge.colorScheme(c);
        ComposeBridge.materialTheme(c, scheme, new Function2<Composer, Integer, Unit>() {
            @Override
            public Unit invoke(Composer cc, Integer x) {
                composePage(cc);
                return Unit.INSTANCE;
            }
        });
    }

    private void composePage(Composer c) {
        tick.getValue();
        seq = 0;
        // The page body sits in a replace group keyed by the page itself.
        // With purely positional keys, different pages emitted groups with
        // the same keys inside the same recompose scope, so on navigation
        // the runtime matched e.g. the habit page's groups against the
        // hub's slot table and reused remembered values of the wrong type
        // (ClassCastException -> force close when opening 習慣 / 制限,
        // whose group sequences diverge from the hub's early on). Keying
        // the root group by page makes a page switch replace the whole
        // subtree cleanly instead of reusing slots across pages.
        final int p = page;
        ComposeBridge.group(c, 0x300000 + p * 0x10000, new Runnable() {
            @Override
            public void run() {
                composePageBody(c);
            }
        });
        composeDialogs(c);
    }

    private void composePageBody(Composer c) {
        if (page == PAGE_CAT_I || page == PAGE_UNCLASSIFIED_I) {
            final int cat = page == PAGE_CAT_I ? catDetail : -1;
            // CategoryDetailScreen brings its own chrome (background, back).
            g(c, new Runnable() {
                @Override
                public void run() {
                    ComposeBridge.categoryDetail(c, cat, appEntries(),
                            fn(new Runnable() {
                                @Override
                                public void run() {
                                    page = PAGE_RESTRICT_I;
                                    refresh();
                                }
                            }),
                            fn(new Runnable() {
                                @Override
                                public void run() {
                                    syncGuard();
                                    refresh();
                                }
                            }));
                }
            });
        } else {
            Modifier m = SizeKt.fillMaxSize$default(Modifier.Companion, 0f, 1, null);
            m = ComposeBridge.bg(m, ComposeBridge.paper());
            m = ComposeBridge.pad(m, 18f, 30f, 18f, 30f);
            ScrollState ss = ScrollKt.rememberScrollState(0, c, 0, 0);
            m = ScrollKt.verticalScroll$default(m, ss, false, null, false, 14, null);
            ColumnKt.Column(m, Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(),
                    new Function3<ColumnScope, Composer, Integer, Unit>() {
                        @Override
                        public Unit invoke(ColumnScope scope, Composer cc, Integer x) {
                            tick.getValue();
                            composeColumn(cc);
                            return Unit.INSTANCE;
                        }
                    }, c, 0, 0);
        }
    }

    private void composeColumn(Composer c) {
        switch (page) {
            case PAGE_FOCUS_I:
                focusPage(c);
                break;
            case PAGE_HABIT_I:
                habitPage(c);
                break;
            case PAGE_RESTRICT_I:
                restrictPage(c);
                break;
            case PAGE_GATE_EDIT_I:
                gateEditPage(c);
                break;
            default:
                hub(c);
                break;
        }
    }

    /** Replace-group wrapper with a positional key. Only used for static
     *  structure under the page-keyed root group (see composePage), where
     *  the sequence is fixed for a given page state. Rows built from user
     *  data use {@link #gk} with data-derived keys instead: a positional
     *  key shifts whenever an item above it is added or removed, and the
     *  row would inherit another row's slot table. */
    private void g(Composer c, Runnable body) {
        ComposeBridge.group(c, 0x300000 + (seq++), body);
    }

    /** Replace-group wrapper with an explicit, data-derived key. */
    private void gk(Composer c, final int key, Runnable body) {
        ComposeBridge.group(c, key, body);
    }

    /** SettingsRow in a data-keyed group (for rows built from user data). */
    private void rowK(Composer c, final int key, final String label, final String value,
                      final boolean alert, final Runnable r) {
        gk(c, key, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.row(c, label, value, alert, fn(r));
            }
        });
    }

    private void refresh() {
        todayUsageMs = null;
        entriesCache = null;
        if (tick != null) tick.setValue(tick.getValue() + 1);
    }

    // ------------------------------------------------------------ primitives

    private static Function0<Unit> fn(final Runnable r) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                r.run();
                return Unit.INSTANCE;
            }
        };
    }

    private Runnable noop() {
        return new Runnable() {
            @Override
            public void run() {
            }
        };
    }

    private void backLink(Composer c, final String label, final Runnable r) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.textButton(c, label, ComposeBridge.accent(), fn(r));
            }
        });
    }

    private void title(Composer c, final String t) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.text(c, t, 20f, ComposeBridge.ink(), true);
            }
        });
    }

    private void caption(Composer c, final String s) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.text(c, s, 12f, ComposeBridge.muted(), false);
            }
        });
    }

    private void section(Composer c, final String s) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.section(c, s);
            }
        });
    }

    private void row(Composer c, final String label, final String value, final boolean alert,
                     final Runnable r) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.row(c, label, value, alert, fn(r));
            }
        });
    }

    private void menuRow(Composer c, final String kind, final String title, final String sub,
                         final Runnable r) {
        g(c, new Runnable() {
            @Override
            public void run() {
                ComposeBridge.menuRow(c, kind, title, sub, fn(r));
            }
        });
    }

    // ------------------------------------------------------------- utilities

    private static String join(List<String> parts, String sep) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) sb.append(sep);
            sb.append(parts.get(i));
        }
        return sb.toString();
    }

    private static int nowMin() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE);
    }

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    /** Start the guard service when any restriction/gate is active, so edits
     *  take effect immediately (same pattern as the old restriction screen). */
    private void syncGuard() {
        try {
            boolean needed = GateRules.anyEnabled(this)
                    || FocusPrefs.nightOn(this)
                    || !FocusPrefs.caps(this).isEmpty()
                    || !FocusPrefs.catCaps(this).isEmpty()
                    || (HabitPrefs.gateOn(this) && !HabitPrefs.rules(this).isEmpty());
            if (!needed) return;
            Intent svc = new Intent();
            svc.setComponent(new ComponentName(getPackageName(),
                    "com.qnaiv.folddesktop.FocusGuardService"));
            if (android.os.Build.VERSION.SDK_INT >= 26) startForegroundService(svc);
            else startService(svc);
        } catch (Throwable ignored) {
        }
    }

    private Map<String, Long> todayUsage() {
        if (todayUsageMs != null) return todayUsageMs;
        Map<String, Long> out = new HashMap<>();
        try {
            if (UsageData.hasAccess(this)) {
                long start = UsageData.dayStartMs(System.currentTimeMillis());
                List<UsageData.Session> sessions =
                        UsageData.loadSessions(this, start, System.currentTimeMillis());
                for (UsageData.AppAgg a : UsageData.aggregate(sessions)) {
                    out.put(a.pkg, a.totalMs);
                }
            }
        } catch (Throwable ignored) {
        }
        todayUsageMs = out;
        return out;
    }

    private String todayUsageText(String pkg) {
        Long ms = todayUsage().get(pkg);
        if (ms == null || ms <= 0) return null;
        return "今日 " + Math.max(1, ms / 60_000L) + "分 使用";
    }

    /** Launchable apps (deduped by package, sorted by label), excluding self. */
    private List<String[]> launchableApps() {
        PackageManager pm = getPackageManager();
        Intent intent = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> infos = pm.queryIntentActivities(intent, 0);
        Map<String, String> byPkg = new HashMap<>();
        for (ResolveInfo ri : infos) {
            String pkg = ri.activityInfo.packageName;
            if (pkg == null || pkg.equals(getPackageName()) || byPkg.containsKey(pkg)) continue;
            byPkg.put(pkg, SleepUi.appLabel(this, pkg));
        }
        List<String[]> out = new ArrayList<>();
        for (Map.Entry<String, String> e : byPkg.entrySet()) {
            out.add(new String[]{e.getKey(), e.getValue()});
        }
        Collections.sort(out, new Comparator<String[]>() {
            @Override
            public int compare(String[] a, String[] b) {
                return a[1].compareTo(b[1]);
            }
        });
        return out;
    }

    /** Base AppEntry objects (real icon bitmaps) for the FocusUiKt dialogs
     *  and CategoryDetailScreen, built reflectively. */
    private List<Object> appEntries() {
        if (entriesCache != null) return entriesCache;
        List<Object> out = new ArrayList<>();
        try {
            Constructor<?> ctor = Class.forName("com.qnaiv.folddesktop.AppEntry")
                    .getConstructor(String.class, String.class, Bitmap.class, int.class);
            PackageManager pm = getPackageManager();
            for (String[] a : launchableApps()) {
                int cat = -1;
                try {
                    ApplicationInfo ai = pm.getApplicationInfo(a[0], 0);
                    cat = ai.category;
                } catch (Throwable ignored) {
                }
                out.add(ctor.newInstance(a[0], a[1], iconBitmap(pm, a[0]), cat));
            }
        } catch (Throwable ignored) {
        }
        entriesCache = out;
        return out;
    }

    private Bitmap iconBitmap(PackageManager pm, String pkg) {
        try {
            Drawable d = pm.getApplicationIcon(pkg);
            Bitmap b = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(b);
            d.setBounds(0, 0, 96, 96);
            d.draw(canvas);
            return b;
        } catch (Throwable t) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
    }

    // -------------------------------------------------- base object helpers

    private static Class<?> exerciseCls;
    private static Class<?> habitRuleCls;

    private static Class<?> exerciseCls() {
        if (exerciseCls == null) {
            try {
                exerciseCls = Class.forName("com.qnaiv.folddesktop.Exercise");
            } catch (Throwable t) {
                throw new RuntimeException(t);
            }
        }
        return exerciseCls;
    }

    private static Class<?> habitRuleCls() {
        if (habitRuleCls == null) {
            try {
                habitRuleCls = Class.forName("com.qnaiv.folddesktop.HabitRule");
            } catch (Throwable t) {
                throw new RuntimeException(t);
        }
        }
        return habitRuleCls;
    }

    private static Object newExercise(String id, String name) {
        try {
            return exerciseCls().getConstructor(String.class, String.class)
                    .newInstance(id, name);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    private static Object newHabitRule(String id, String exerciseId, int startMin, int endMin) {
        try {
            return habitRuleCls()
                    .getConstructor(String.class, String.class, int.class, int.class)
                    .newInstance(id, exerciseId, startMin, endMin);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    private static Object get(Object target, String getter) {
        try {
            Method m = target.getClass().getMethod(getter);
            return m.invoke(target);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    // -------------------------------------------------------- dialog control

    private void openPreset(String title, List<Integer> options, int current, String unit,
                            Function1<Integer, Unit> cb) {
        dlg = DLG_PRESET;
        dlgTitle = title;
        dlgOptions = options;
        dlgValue = current;
        dlgUnit = unit;
        dlgOnInt = cb;
        refresh();
    }

    private void openStepper(String title, int current, String unit, int min, int max,
                             Function1<Integer, Unit> cb) {
        dlg = DLG_STEPPER;
        dlgTitle = title;
        dlgValue = current;
        dlgUnit = unit;
        dlgMin = min;
        dlgMax = max;
        dlgOnInt = cb;
        refresh();
    }

    private void openTime(String title, int current, Function1<Integer, Unit> cb) {
        dlg = DLG_TIME;
        dlgTitle = title;
        dlgValue = current;
        dlgOnInt = cb;
        refresh();
    }

    private void openAppPick(Function1<String, Unit> cb) {
        dlg = DLG_APP_PICK;
        dlgOnStr = cb;
        refresh();
    }

    private void composeDialogs(Composer c) {
        if (dlg == DLG_NONE) return;
        // Keyed by dialog kind, with the positional sequence restarted, so
        // a dialog never inherits the slot table of a different dialog or
        // of the page rows beneath it.
        seq = 0;
        final int kind = dlg;
        ComposeBridge.group(c, 0x3E0000 + kind * 0x1000, new Runnable() {
            @Override
            public void run() {
                composeDialog(c);
            }
        });
    }

    private void composeDialog(Composer c) {
        final Function0<Unit> dismiss = fn(new Runnable() {
            @Override
            public void run() {
                Runnable a = dlgOnDismissAction;
                dlgOnDismissAction = null;
                dlg = DLG_NONE;
                if (a != null) a.run();
                refresh();
            }
        });
        switch (dlg) {
            case DLG_PRESET:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "PresetDialog",
                                new Class<?>[]{String.class, List.class, int.class, String.class,
                                        Function1.class, Function0.class},
                                dlgTitle, dlgOptions, dlgValue, dlgUnit,
                                new Function1<Integer, Unit>() {
                                    @Override
                                    public Unit invoke(Integer v) {
                                        Function1<Integer, Unit> cb = dlgOnInt;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(v);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_STEPPER:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "StepperDialog",
                                new Class<?>[]{String.class, int.class, String.class, int.class,
                                        int.class, Function1.class, Function0.class},
                                dlgTitle, dlgValue, dlgUnit, dlgMin, dlgMax,
                                new Function1<Integer, Unit>() {
                                    @Override
                                    public Unit invoke(Integer v) {
                                        Function1<Integer, Unit> cb = dlgOnInt;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(v);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_TIME:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "TimePickDialog",
                                new Class<?>[]{String.class, int.class,
                                        Function1.class, Function0.class},
                                dlgTitle, dlgValue,
                                new Function1<Integer, Unit>() {
                                    @Override
                                    public Unit invoke(Integer v) {
                                        Function1<Integer, Unit> cb = dlgOnInt;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(v);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_EXERCISE:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "ExerciseEditDialog",
                                new Class<?>[]{exerciseCls(), Function1.class,
                                        Function0.class, Function0.class},
                                dlgObj,
                                new Function1<Object, Unit>() {
                                    @Override
                                    public Unit invoke(Object saved) {
                                        Function1<Object, Unit> cb = dlgOnObj;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(saved);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                },
                                dlgOnDelete == null ? null : new Function0<Unit>() {
                                    @Override
                                    public Unit invoke() {
                                        Function0<Unit> d = dlgOnDelete;
                                        dlg = DLG_NONE;
                                        if (d != null) d.invoke();
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_HABIT_RULE:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "RuleEditDialog",
                                new Class<?>[]{List.class, habitRuleCls(), Function1.class,
                                        Function0.class, Function0.class},
                                dlgList, dlgObj,
                                new Function1<Object, Unit>() {
                                    @Override
                                    public Unit invoke(Object saved) {
                                        Function1<Object, Unit> cb = dlgOnObj;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(saved);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                },
                                dlgOnDelete == null ? null : new Function0<Unit>() {
                                    @Override
                                    public Unit invoke() {
                                        Function0<Unit> d = dlgOnDelete;
                                        dlg = DLG_NONE;
                                        if (d != null) d.invoke();
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_CAP:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "CapPresetDialog",
                                new Class<?>[]{String.class, Integer.class,
                                        Function1.class, Function0.class},
                                dlgTitle, dlgBoxed,
                                new Function1<Integer, Unit>() {
                                    @Override
                                    public Unit invoke(Integer v) {
                                        Function1<Integer, Unit> cb = dlgOnInt;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(v);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_ALLOWED:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "AllowedAppsDialog",
                                new Class<?>[]{List.class, List.class,
                                        Function1.class, Function0.class},
                                appEntries(), dlgStrList,
                                new Function1<String, Unit>() {
                                    @Override
                                    public Unit invoke(String pkg) {
                                        if (dlgStrList.contains(pkg)) dlgStrList.remove(pkg);
                                        else dlgStrList.add(pkg);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            case DLG_APP_PICK:
                g(c, new Runnable() {
                    @Override
                    public void run() {
                        ComposeBridge.dialog(c, "CapAppPickDialog",
                                new Class<?>[]{List.class, Function1.class, Function0.class},
                                appEntries(),
                                new Function1<String, Unit>() {
                                    @Override
                                    public Unit invoke(String pkg) {
                                        Function1<String, Unit> cb = dlgOnStr;
                                        dlg = DLG_NONE;
                                        if (cb != null) cb.invoke(pkg);
                                        refresh();
                                        return Unit.INSTANCE;
                                    }
                                }, dismiss);
                    }
                });
                break;
            default:
                break;
        }
    }

    // ------------------------------------------------------------------- hub

    private void hub(Composer c) {
        backLink(c, "‹ 設定", new Runnable() {
            @Override
            public void run() {
                finish();
            }
        });
        title(c, "集中と習慣");

        section(c, "いまの状態");
        int[] totals = FocusPrefs.todayFocusTotals(this);
        row(c, "集中", "今日 " + totals[0] + "分（" + totals[1] + " / "
                        + FocusPrefs.goalSets(this) + "セット）", false,
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_FOCUS_I;
                        refresh();
                    }
                });
        boolean gateOn = HabitPrefs.gateOn(this);
        row(c, "習慣（習慣ゲート）", gateOn ? "入" : "切", gateOn,
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_HABIT_I;
                        refresh();
                    }
                });
        row(c, "制限", hubRestrictionValue(), hubRestrictionAlert(),
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_RESTRICT_I;
                        refresh();
                    }
                });

        section(c, "設定");
        menuRow(c, "focus", "集中",
                "ポモドーロ（" + FocusPrefs.pomoFocus(this) + "分）と、ポモドーロで貯めた時間",
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_FOCUS_I;
                        refresh();
                    }
                });
        menuRow(c, "display", "習慣", "習慣の行動をすると開ける制限（習慣ゲート）",
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_HABIT_I;
                        refresh();
                    }
                });
        menuRow(c, "display", "制限", "時間帯 ・ チェックで解除 ・ 1日の上限",
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_RESTRICT_I;
                        refresh();
                    }
                });

        section(c, "制限を外すとき");
        caption(c, "制限はこの画面から外せます（ワンタップでは外れません）。"
                + "制限中の画面では、大きな時刻を長押しするとここを開けます。");
    }

    private boolean hubRestrictionAlert() {
        if (FocusPrefs.nightOn(this) && FocusPrefs.nightActiveNow(this, nowMin())) return true;
        long now = System.currentTimeMillis();
        for (GateRules.Rule r : GateRules.load(this)) {
            if (!r.enabled) continue;
            long ws = GateRules.activeWindowStart(r, now);
            if (ws > 0 && !GateRules.isReleased(this, r.id, ws)) return true;
        }
        return false;
    }

    private String hubRestrictionValue() {
        List<String> parts = new ArrayList<>();
        if (FocusPrefs.nightOn(this)) {
            List<int[]> wins = FocusPrefs.nightWindows(this);
            if (!wins.isEmpty()) {
                parts.add(GateRules.formatMin(wins.get(0)[0]) + "〜"
                        + GateRules.formatMin(wins.get(0)[1]));
            } else {
                parts.add("時間帯 入");
            }
            if (FocusPrefs.nightActiveNow(this, nowMin())) parts.add("いま制限中");
        }
        long now = System.currentTimeMillis();
        int gateN = 0;
        boolean gateActive = false;
        for (GateRules.Rule r : GateRules.load(this)) {
            if (!r.enabled) continue;
            gateN++;
            long ws = GateRules.activeWindowStart(r, now);
            if (ws > 0 && !GateRules.isReleased(this, r.id, ws)) gateActive = true;
        }
        if (gateActive) parts.add("チェック待ち");
        else if (gateN > 0) parts.add("チェックで解除 " + gateN + "件");
        int caps = FocusPrefs.caps(this).size() + FocusPrefs.catCaps(this).size();
        if (caps > 0) parts.add("ほか上限 " + caps + "件");
        return parts.isEmpty() ? "なし" : join(parts, " ・ ");
    }

    // ------------------------------------------------------------- focus page

    private void focusPage(Composer c) {
        backLink(c, "‹ 集中と習慣", new Runnable() {
            @Override
            public void run() {
                page = PAGE_HUB;
                refresh();
            }
        });
        title(c, "集中");

        section(c, "ポモドーロ");
        final int pf = FocusPrefs.pomoFocus(this);
        final int pb = FocusPrefs.pomoBreak(this);
        final int pr = FocusPrefs.pomoRound(this);
        final int pg = FocusPrefs.goalSets(this);
        row(c, "集中の長さ", pf + "分", false, new Runnable() {
            @Override
            public void run() {
                openPreset("集中の長さ", Arrays.asList(15, 25, 35, 45, 60), pf, "分",
                        new Function1<Integer, Unit>() {
                            @Override
                            public Unit invoke(Integer v) {
                                FocusPrefs.setPomo(FocusHabitActivity.this, v, pb, pr, pg);
                                return Unit.INSTANCE;
                            }
                        });
            }
        });
        row(c, "休憩", pb + "分", false, new Runnable() {
            @Override
            public void run() {
                openPreset("休憩", Arrays.asList(5, 10, 15), pb, "分",
                        new Function1<Integer, Unit>() {
                            @Override
                            public Unit invoke(Integer v) {
                                FocusPrefs.setPomo(FocusHabitActivity.this, pf, v, pr, pg);
                                return Unit.INSTANCE;
                            }
                        });
            }
        });
        row(c, "1ラウンドのセット数", pr + "セット", false, new Runnable() {
            @Override
            public void run() {
                openPreset("1ラウンドのセット数", Arrays.asList(2, 3, 4, 5, 6), pr, "セット",
                        new Function1<Integer, Unit>() {
                            @Override
                            public Unit invoke(Integer v) {
                                FocusPrefs.setPomo(FocusHabitActivity.this, pf, pb, v, pg);
                                return Unit.INSTANCE;
                            }
                        });
            }
        });
        row(c, "1日の目標", pg + "セット", false, new Runnable() {
            @Override
            public void run() {
                openStepper("1日の目標", pg, "セット", 1, 16,
                        new Function1<Integer, Unit>() {
                            @Override
                            public Unit invoke(Integer v) {
                                FocusPrefs.setPomo(FocusHabitActivity.this, pf, pb, pr, v);
                                return Unit.INSTANCE;
                            }
                        });
            }
        });

        section(c, "ポモドーロで貯めた時間");
        caption(c, "上限を超えた分はここから引かれます（その日限り）");
        final boolean earnOn = FocusPrefs.earnOn(this);
        row(c, "ポモドーロで貯めた時間を使う", earnOn ? "入" : "切", earnOn, new Runnable() {
            @Override
            public void run() {
                FocusPrefs.setEarnOn(FocusHabitActivity.this, !earnOn);
                refresh();
            }
        });
        if (earnOn) {
            row(c, "1セットでもらえる時間", "+" + FocusPrefs.earnRate(this) + "分", false,
                    new Runnable() {
                        @Override
                        public void run() {
                            openPreset("1セットでもらえる時間",
                                    Arrays.asList(5, 10, 15, 20, 25),
                                    FocusPrefs.earnRate(FocusHabitActivity.this), "分",
                                    new Function1<Integer, Unit>() {
                                        @Override
                                        public Unit invoke(Integer v) {
                                            FocusPrefs.setEarnRate(FocusHabitActivity.this, v);
                                            return Unit.INSTANCE;
                                        }
                                    });
                        }
                    });
            row(c, "今日の残り", FocusPrefs.poolRemainingMin(this) + "分", false, noop());
            caption(c, "獲得 " + FocusPrefs.earnedTodayMin(this) + "分 ・ 使った分 "
                    + FocusPrefs.poolUsedMinToday(this) + "分");
        }

        section(c, "開く前のひと呼吸");
        caption(c, "上限のあるアプリを開く前に、数秒の画面をはさみます");
        final boolean breathOn = FocusPrefs.breathOn(this);
        row(c, "開く前のひと呼吸を使う", breathOn ? "入" : "切", breathOn, new Runnable() {
            @Override
            public void run() {
                FocusPrefs.setBreathOn(FocusHabitActivity.this, !breathOn);
                refresh();
            }
        });
        if (breathOn) {
            row(c, "長さ", FocusPrefs.breathSec(this) + "秒", false, new Runnable() {
                @Override
                public void run() {
                    openPreset("ひと呼吸の長さ", Arrays.asList(3, 6, 10),
                            FocusPrefs.breathSec(FocusHabitActivity.this), "秒",
                            new Function1<Integer, Unit>() {
                                @Override
                                public Unit invoke(Integer v) {
                                    FocusPrefs.setBreathSec(FocusHabitActivity.this, v);
                                    return Unit.INSTANCE;
                                }
                            });
                }
            });
        }
    }

    // ------------------------------------------------------------- habit page

    private void habitPage(Composer c) {
        backLink(c, "‹ 集中と習慣", new Runnable() {
            @Override
            public void run() {
                page = PAGE_HUB;
                refresh();
            }
        });
        title(c, "習慣");

        section(c, "習慣ゲート");
        caption(c, "時間帯のあいだ、習慣の行動を1つやらないと対象アプリが開けません。"
                + "やった分は習慣として記録されます");
        final boolean gateOn = HabitPrefs.gateOn(this);
        row(c, "習慣ゲートを使う", gateOn ? "入" : "切", gateOn, new Runnable() {
            @Override
            public void run() {
                HabitPrefs.setGateOn(FocusHabitActivity.this, !gateOn);
                syncGuard();
                refresh();
            }
        });

        section(c, "運動");
        final List<HabitPrefs.ExerciseItem> exercises = HabitPrefs.exercises(this);
        for (final HabitPrefs.ExerciseItem e : exercises) {
            rowK(c, 0x110000 + (e.id.hashCode() & 0xFFFF), e.name, "編集", false, new Runnable() {
                @Override
                public void run() {
                    openExerciseDialog(e);
                }
            });
        }
        row(c, "＋ 運動を追加", "", false, new Runnable() {
            @Override
            public void run() {
                openExerciseDialog(null);
            }
        });

        section(c, "時間帯ごとの運動");
        caption(c, "この時間帯に必要な行動です。開始60分前から、"
                + "その時間帯の中でやった分だけが効きます");
        final List<HabitPrefs.RuleItem> rules = HabitPrefs.rules(this);
        if (exercises.isEmpty()) {
            caption(c, "時間帯ごとの運動には、先に運動の登録が必要です");
        }
        for (final HabitPrefs.RuleItem r : rules) {
            rowK(c, 0x120000 + (r.id.hashCode() & 0xFFFF),
                    HabitPrefs.exerciseName(this, r.exerciseId),
                    GateRules.formatMin(r.startMin) + "〜" + GateRules.formatMin(r.endMin),
                    false, new Runnable() {
                        @Override
                        public void run() {
                            openRuleDialog(r);
                        }
                    });
        }
        if (!exercises.isEmpty()) {
            row(c, "＋ 時間帯ごとの運動を追加", "", false, new Runnable() {
                @Override
                public void run() {
                    openRuleDialog(null);
                }
            });
        }

        section(c, "習慣ゲートの対象カテゴリ");
        final Set<Integer> cats = HabitPrefs.targetCats(this);
        for (final int cat : CAT_ORDER) {
            final boolean in = cats.contains(cat);
            row(c, GateRules.categoryName(cat), in ? "対象" : "対象外", in, new Runnable() {
                @Override
                public void run() {
                    Set<Integer> s = new HashSet<>(HabitPrefs.targetCats(FocusHabitActivity.this));
                    if (s.contains(cat)) s.remove(cat);
                    else s.add(cat);
                    HabitPrefs.setTargetCats(FocusHabitActivity.this, s);
                    syncGuard();
                    refresh();
                }
            });
        }

        section(c, "例外にするアプリ");
        caption(c, "タップで 自動 → 対象 → 対象外 と切り替わります");
        Map<String, Boolean> overrides = HabitPrefs.appOverrides(this);
        List<String> ovPkgs = new ArrayList<>(overrides.keySet());
        Collections.sort(ovPkgs, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return SleepUi.appLabel(FocusHabitActivity.this, a)
                        .compareTo(SleepUi.appLabel(FocusHabitActivity.this, b));
            }
        });
        for (final String pkg : ovPkgs) {
            final boolean in = overrides.get(pkg);
            rowK(c, 0x130000 + (pkg.hashCode() & 0xFFFF),
                    SleepUi.appLabel(this, pkg), in ? "対象" : "対象外", in, new Runnable() {
                @Override
                public void run() {
                    // 対象 → 対象外 → 自動(削除)
                    if (in) HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, Boolean.FALSE);
                    else HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, null);
                    syncGuard();
                    refresh();
                }
            });
        }
        row(c, "＋ アプリを選ぶ", "", false, new Runnable() {
            @Override
            public void run() {
                openAppPick(new Function1<String, Unit>() {
                    @Override
                    public Unit invoke(String pkg) {
                        HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, Boolean.TRUE);
                        syncGuard();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    private void openExerciseDialog(final HabitPrefs.ExerciseItem item) {
        dlg = DLG_EXERCISE;
        dlgObj = item == null ? null : newExercise(item.id, item.name);
        dlgOnObj = new Function1<Object, Unit>() {
            @Override
            public Unit invoke(Object saved) {
                String id = (String) get(saved, "getId");
                String name = (String) get(saved, "getName");
                List<HabitPrefs.ExerciseItem> list = HabitPrefs.exercises(FocusHabitActivity.this);
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id.equals(id)) {
                        list.get(i).name = name;
                        found = true;
                    }
                }
                if (!found) list.add(new HabitPrefs.ExerciseItem(id, name));
                HabitPrefs.saveExercises(FocusHabitActivity.this, list);
                return Unit.INSTANCE;
            }
        };
        dlgOnDelete = item == null ? null : fn(new Runnable() {
            @Override
            public void run() {
                HabitPrefs.deleteExercise(FocusHabitActivity.this, item.id);
                syncGuard();
            }
        });
        refresh();
    }

    private void openRuleDialog(final HabitPrefs.RuleItem item) {
        dlg = DLG_HABIT_RULE;
        List<Object> exs = new ArrayList<>();
        for (HabitPrefs.ExerciseItem e : HabitPrefs.exercises(this)) {
            exs.add(newExercise(e.id, e.name));
        }
        dlgList = exs;
        dlgObj = item == null ? null
                : newHabitRule(item.id, item.exerciseId, item.startMin, item.endMin);
        dlgOnObj = new Function1<Object, Unit>() {
            @Override
            public Unit invoke(Object saved) {
                String id = (String) get(saved, "getId");
                String exId = (String) get(saved, "getExerciseId");
                int s = (Integer) get(saved, "getStartMin");
                int e = (Integer) get(saved, "getEndMin");
                List<HabitPrefs.RuleItem> list = HabitPrefs.rules(FocusHabitActivity.this);
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id.equals(id)) {
                        HabitPrefs.RuleItem r = list.get(i);
                        r.exerciseId = exId;
                        r.startMin = s;
                        r.endMin = e;
                        found = true;
                    }
                }
                if (!found) list.add(new HabitPrefs.RuleItem(id, exId, s, e));
                HabitPrefs.saveRules(FocusHabitActivity.this, list);
                syncGuard();
                return Unit.INSTANCE;
            }
        };
        dlgOnDelete = item == null ? null : fn(new Runnable() {
            @Override
            public void run() {
                HabitPrefs.deleteRule(FocusHabitActivity.this, item.id);
                syncGuard();
            }
        });
        refresh();
    }

    // ---------------------------------------------------------- restrict page

    private void restrictPage(Composer c) {
        backLink(c, "‹ 集中と習慣", new Runnable() {
            @Override
            public void run() {
                page = PAGE_HUB;
                refresh();
            }
        });
        title(c, "制限");
        sectionNight(c);
        sectionGates(c);
        sectionCaps(c);
        row(c, "使用状況の分析を開く", "", false, new Runnable() {
            @Override
            public void run() {
                startActivity(new Intent(FocusHabitActivity.this, UsageAnalysisActivity.class));
            }
        });
    }

    // ---------------------------------------------------------- 1. time band

    private final Handler holdHandler = new Handler();
    private Runnable holdTick;
    private long holdStartMs;
    private TextView holdView;

    private void cancelHold() {
        if (holdTick != null) {
            holdHandler.removeCallbacks(holdTick);
            holdTick = null;
        }
        if (holdView != null) holdView.setText("切る（5秒長押し）");
    }

    private void sectionNight(Composer c) {
        section(c, "時間帯の制限");
        caption(c, "この時間帯は、選んだアプリ以外使えません");
        final boolean on = FocusPrefs.nightOn(this);
        final int now = nowMin();
        final int[] containing = on ? FocusPrefs.containingWindow(this, now) : null;
        final boolean locked = containing != null;
        final List<int[]> windows = FocusPrefs.nightWindows(this);

        if (locked) {
            caption(c, "制限中は変更できません（" + GateRules.formatMin(containing[1]) + "まで）");
        }

        if (!on) {
            row(c, "時間帯の制限", "切", false, new Runnable() {
                @Override
                public void run() {
                    FocusPrefs.setNightOn(FocusHabitActivity.this, true);
                    syncGuard();
                    refresh();
                }
            });
        } else {
            row(c, "時間帯の制限", "入", true, noop());
            if (!locked) holdRow(c);
        }

        if (windows.isEmpty()) {
            caption(c, "時間帯が登録されていません。制限はかかりません");
        }
        for (int i = 0; i < windows.size(); i++) {
            final int idx = i;
            final int[] w = windows.get(i);
            rowK(c, 0x210000 + (((w[0] * 31 + w[1]) * 31 + idx) & 0xFFFF),
                    GateRules.formatMin(w[0]) + " 〜 " + GateRules.formatMin(w[1]),
                    locked ? "" : "変更", false,
                    locked ? noop() : new Runnable() {
                        @Override
                        public void run() {
                            windowMenu(idx, w, windows);
                        }
                    });
        }
        if (!locked) {
            row(c, "＋ 時間帯を追加", "", false, new Runnable() {
                @Override
                public void run() {
                    startWindowEdit(-1, new int[]{1410, 390}, windows);
                }
            });
        }
        caption(c, "終了が開始より前なら、日をまたぐ時間帯になります");

        final List<String> allowed = FocusPrefs.allowedList(this);
        row(c, "制限中も使えるアプリ", allowed.isEmpty() ? "なし" : allowed.size() + "件",
                false, locked ? noop() : new Runnable() {
                    @Override
                    public void run() {
                        dlg = DLG_ALLOWED;
                        dlgStrList = new ArrayList<>(allowed);
                        dlgOnDismissAction = new Runnable() {
                            @Override
                            public void run() {
                                FocusPrefs.setAllowedList(FocusHabitActivity.this,
                                        new ArrayList<>(dlgStrList));
                                syncGuard();
                            }
                        };
                        refresh();
                    }
                });
        caption(c, "電話・設定は常に使えます");
        if (allowed.isEmpty()) {
            caption(c, "使えるアプリが選ばれていません。"
                    + "制限中は電話・設定・このアプリだけが使えます");
        }
    }

    /**
     * The 5-second press-and-hold OFF row. Compose rows only expose clicks,
     * so — like the 「昨夜」 card — this one row is a native view embedded via
     * AndroidView, styled to look like the surrounding SettingsRow cards
     * (Ledger surface colour, 12dp corners). The hold logic is identical to
     * the previous native implementation.
     */
    private void holdRow(Composer c) {
        g(c, new Runnable() {
            @Override
            public void run() {
                Modifier m = ComposeBridge.pad(Modifier.Companion, 0f, 0f, 0f, 8f);
                AndroidView_androidKt.AndroidView(
                        new Function1<Context, View>() {
                            @Override
                            public View invoke(Context ctx) {
                                return buildHoldView(ctx);
                            }
                        },
                        m,
                        new Function1<View, Unit>() {
                            @Override
                            public Unit invoke(View v) {
                                if (holdTick == null && v instanceof TextView) {
                                    ((TextView) v).setText("切る（5秒長押し）");
                                }
                                return Unit.INSTANCE;
                            }
                        },
                        c, 0, 0);
            }
        });
    }

    private View buildHoldView(Context ctx) {
        final TextView tv = new TextView(ctx);
        holdView = tv;
        tv.setText("切る（5秒長押し）");
        tv.setTextSize(13.5f);
        tv.setTextColor(ComposeBridge.ink());
        tv.setGravity(Gravity.CENTER_VERTICAL);
        tv.setPadding(dp(14), dp(13), dp(14), dp(13));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(ComposeBridge.areaSurface());
        bg.setCornerRadius(dp(12));
        tv.setBackground(bg);
        tv.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        tv.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent ev) {
                if (ev.getAction() == MotionEvent.ACTION_DOWN) {
                    holdStartMs = System.currentTimeMillis();
                    holdTick = new Runnable() {
                        @Override
                        public void run() {
                            long elapsed = System.currentTimeMillis() - holdStartMs;
                            if (elapsed >= 5000) {
                                holdTick = null;
                                FocusPrefs.setNightOn(FocusHabitActivity.this, false);
                                syncGuard();
                                Toast.makeText(FocusHabitActivity.this,
                                        "時間帯の制限を切りました", Toast.LENGTH_SHORT).show();
                                refresh();
                                return;
                            }
                            tv.setText("切るまで あと "
                                    + (5 - (int) (elapsed / 1000)) + "秒…");
                            holdHandler.postDelayed(this, 200);
                        }
                    };
                    holdHandler.post(holdTick);
                    return true;
                }
                if (ev.getAction() == MotionEvent.ACTION_UP
                        || ev.getAction() == MotionEvent.ACTION_CANCEL) {
                    cancelHold();
                    return true;
                }
                return false;
            }
        });
        return tv;
    }

    private void windowMenu(final int idx, final int[] w, final List<int[]> windows) {
        new AlertDialog.Builder(this)
                .setItems(new String[]{"開始・終了を編集", "この時間帯を削除"},
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface d, int which) {
                                if (which == 0) {
                                    startWindowEdit(idx, new int[]{w[0], w[1]}, windows);
                                } else {
                                    List<int[]> list = new ArrayList<>(windows);
                                    if (idx >= 0 && idx < list.size()) list.remove(idx);
                                    FocusPrefs.setNightWindows(FocusHabitActivity.this, list);
                                    syncGuard();
                                    refresh();
                                }
                            }
                        })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private void startWindowEdit(int idx, int[] work, List<int[]> base) {
        winEditIdx = idx;
        winWork = work;
        winBase = base;
        openTime("制限の開始", work[0], new Function1<Integer, Unit>() {
            @Override
            public Unit invoke(Integer v) {
                winWork[0] = v;
                openTime("制限の終了", winWork[1], new Function1<Integer, Unit>() {
                    @Override
                    public Unit invoke(Integer v2) {
                        winWork[1] = v2;
                        List<int[]> list = new ArrayList<>(winBase);
                        if (winEditIdx >= 0 && winEditIdx < list.size()) {
                            list.set(winEditIdx, winWork);
                        } else {
                            list.add(winWork);
                        }
                        FocusPrefs.setNightWindows(FocusHabitActivity.this, list);
                        syncGuard();
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    // ------------------------------------------------------------- 2. gates

    private void sectionGates(Composer c) {
        section(c, "チェックで解除する制限");
        caption(c, "「やった」とチェックするまで、対象のアプリは開けません。"
                + "チェックは習慣の記録には残りません。");
        List<GateRules.Rule> rules = GateRules.load(this);
        for (final GateRules.Rule r : rules) {
            String label = (r.title.isEmpty() ? "(無題)" : r.title) + "\n"
                    + GateRules.formatMin(GateRules.effectiveStartMin(r, System.currentTimeMillis()))
                    + "〜" + GateRules.formatMin(r.endMin)
                    + " ・ チェック「" + r.actionLabel + "」"
                    + " ・ 対象: " + gateTargetsText(r)
                    + (r.autoAdvance ? " ・ 毎週15分前倒し" : "");
            rowK(c, 0x220000 + ((int) (r.id ^ (r.id >>> 16)) & 0xFFFF),
                    label, r.enabled ? "入" : "切", r.enabled, new Runnable() {
                @Override
                public void run() {
                    openGateEditor(r, false);
                }
            });
        }
        row(c, "＋ 制限を追加", "", false, new Runnable() {
            @Override
            public void run() {
                GateRules.Rule r = new GateRules.Rule();
                r.id = System.currentTimeMillis();
                r.title = "";
                r.actionLabel = "";
                r.startMin = 90;
                r.baseStartMin = 90;
                r.endMin = 300;
                r.anchorMs = System.currentTimeMillis();
                openGateEditor(r, true);
            }
        });
    }

    private String gateTargetsText(GateRules.Rule r) {
        List<String> targets = new ArrayList<>();
        for (Integer cat : r.cats) targets.add(GateRules.categoryName(cat));
        for (String p : r.pkgs) targets.add(SleepUi.appLabel(this, p));
        return targets.isEmpty() ? "なし" : join(targets, "、");
    }

    private static GateRules.Rule copyRule(GateRules.Rule r) {
        GateRules.Rule d = new GateRules.Rule();
        d.id = r.id;
        d.title = r.title;
        d.actionLabel = r.actionLabel;
        d.startMin = r.startMin;
        d.endMin = r.endMin;
        d.enabled = r.enabled;
        d.autoAdvance = r.autoAdvance;
        d.baseStartMin = r.baseStartMin;
        d.anchorMs = r.anchorMs;
        d.pkgs = new ArrayList<>(r.pkgs);
        d.cats = new ArrayList<>(r.cats);
        return d;
    }

    private void openGateEditor(GateRules.Rule r, boolean isNew) {
        gateDraft = copyRule(r);
        gateIsNew = isNew;
        page = PAGE_GATE_EDIT_I;
        refresh();
    }

    private void gateEditPage(Composer c) {
        backLink(c, "‹ 制限", new Runnable() {
            @Override
            public void run() {
                page = PAGE_RESTRICT_I;
                refresh();
            }
        });
        title(c, gateIsNew ? "チェックで解除する制限を追加" : "チェックで解除する制限を編集");
        final GateRules.Rule d = gateDraft;
        if (d == null) return;

        section(c, "基本");
        row(c, "名前", d.title.isEmpty() ? "（未設定）" : d.title, false, new Runnable() {
            @Override
            public void run() {
                textInput("名前", d.title, "例: 風呂", new Function1<String, Unit>() {
                    @Override
                    public Unit invoke(String v) {
                        d.title = v;
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        row(c, "チェックの文言", d.actionLabel.isEmpty() ? "（未設定）" : d.actionLabel,
                false, new Runnable() {
                    @Override
                    public void run() {
                        textInput("チェックの文言", d.actionLabel, "例: 風呂に入った",
                                new Function1<String, Unit>() {
                                    @Override
                                    public Unit invoke(String v) {
                                        d.actionLabel = v;
                                        return Unit.INSTANCE;
                                    }
                                });
                    }
                });
        row(c, "開始", GateRules.formatMin(d.startMin), false, new Runnable() {
            @Override
            public void run() {
                openTime("開始", d.startMin, new Function1<Integer, Unit>() {
                    @Override
                    public Unit invoke(Integer v) {
                        d.startMin = v;
                        d.baseStartMin = v;
                        d.anchorMs = System.currentTimeMillis();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        row(c, "終了", GateRules.formatMin(d.endMin), false, new Runnable() {
            @Override
            public void run() {
                openTime("終了", d.endMin, new Function1<Integer, Unit>() {
                    @Override
                    public Unit invoke(Integer v) {
                        d.endMin = v;
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        row(c, "使う", d.enabled ? "入" : "切", d.enabled, new Runnable() {
            @Override
            public void run() {
                d.enabled = !d.enabled;
                refresh();
            }
        });
        row(c, "毎週15分ずつ前倒し", d.autoAdvance ? "入" : "切", d.autoAdvance, new Runnable() {
            @Override
            public void run() {
                d.autoAdvance = !d.autoAdvance;
                refresh();
            }
        });

        section(c, "対象カテゴリ");
        for (final int cat : CAT_ORDER) gateCatRow(c, d, cat);
        gateCatRow(c, d, -1);

        section(c, "対象アプリ");
        for (final String pkg : new ArrayList<>(d.pkgs)) {
            rowK(c, 0x240000 + (pkg.hashCode() & 0xFFFF),
                    SleepUi.appLabel(this, pkg), "外す", false, new Runnable() {
                @Override
                public void run() {
                    d.pkgs.remove(pkg);
                    refresh();
                }
            });
        }
        row(c, "＋ アプリを選ぶ", "", false, new Runnable() {
            @Override
            public void run() {
                openAppPick(new Function1<String, Unit>() {
                    @Override
                    public Unit invoke(String pkg) {
                        if (!d.pkgs.contains(pkg)) d.pkgs.add(pkg);
                        return Unit.INSTANCE;
                    }
                });
            }
        });

        section(c, "保存と削除");
        row(c, "保存", "", false, new Runnable() {
            @Override
            public void run() {
                saveGateDraft();
            }
        });
        if (!gateIsNew) {
            row(c, "この制限を削除", "", true, new Runnable() {
                @Override
                public void run() {
                    confirmDeleteGate();
                }
            });
        }
    }

    private void gateCatRow(Composer c, final GateRules.Rule d, final int cat) {
        final boolean in = d.cats.contains(cat);
        row(c, GateRules.categoryName(cat), in ? "対象" : "対象外", in, new Runnable() {
            @Override
            public void run() {
                if (d.cats.contains(cat)) d.cats.remove(Integer.valueOf(cat));
                else d.cats.add(cat);
                refresh();
            }
        });
    }

    /** Free-text fields (rule name / check wording) keep a simple native
     *  input dialog — the base dialogs only cover numbers, presets and times. */
    private void textInput(String title, String current, String hint,
                           final Function1<String, Unit> cb) {
        final EditText in = new EditText(this);
        in.setHint(hint);
        in.setText(current);
        if (current != null) in.setSelection(current.length());
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setView(in)
                .setPositiveButton("保存", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int w) {
                        cb.invoke(in.getText().toString().trim());
                        refresh();
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private void saveGateDraft() {
        GateRules.Rule d = gateDraft;
        if (d == null) return;
        if (d.title.trim().isEmpty()) d.title = "制限";
        if (d.actionLabel.trim().isEmpty()) d.actionLabel = "やった";
        List<GateRules.Rule> rules = GateRules.load(this);
        boolean found = false;
        for (int i = 0; i < rules.size(); i++) {
            if (rules.get(i).id == d.id) {
                rules.set(i, d);
                found = true;
            }
        }
        if (!found) rules.add(d);
        GateRules.save(this, rules);
        syncGuard();
        Toast.makeText(this, "保存しました", Toast.LENGTH_SHORT).show();
        gateDraft = null;
        page = PAGE_RESTRICT_I;
        refresh();
    }

    private void confirmDeleteGate() {
        final GateRules.Rule d = gateDraft;
        if (d == null) return;
        new AlertDialog.Builder(this)
                .setMessage("「" + (d.title.isEmpty() ? "制限" : d.title) + "」を削除します")
                .setPositiveButton("削除", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int w) {
                        List<GateRules.Rule> rules = GateRules.load(FocusHabitActivity.this);
                        List<GateRules.Rule> kept = new ArrayList<>();
                        for (GateRules.Rule x : rules) if (x.id != d.id) kept.add(x);
                        GateRules.save(FocusHabitActivity.this, kept);
                        syncGuard();
                        gateDraft = null;
                        page = PAGE_RESTRICT_I;
                        refresh();
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    // --------------------------------------------------------------- 3. caps

    private void sectionCaps(Composer c) {
        section(c, "アプリごとの1日の上限");
        Map<String, Integer> caps = FocusPrefs.caps(this);
        if (caps.isEmpty()) {
            caption(c, "設定されている上限はありません。使用状況の分析画面からも追加できます。");
        }
        List<String> pkgs = new ArrayList<>(caps.keySet());
        Collections.sort(pkgs, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return SleepUi.appLabel(FocusHabitActivity.this, a)
                        .compareTo(SleepUi.appLabel(FocusHabitActivity.this, b));
            }
        });
        for (final String pkg : pkgs) {
            final int min = caps.get(pkg);
            String usage = todayUsageText(pkg);
            Long ms = todayUsage().get(pkg);
            boolean reached = ms != null && ms >= min * 60_000L;
            String label = SleepUi.appLabel(this, pkg)
                    + (usage != null ? "\n" + usage + (reached ? " ・ 上限に到達" : "") : "");
            rowK(c, 0x230000 + (pkg.hashCode() & 0xFFFF),
                    label, min + "分まで", reached, new Runnable() {
                @Override
                public void run() {
                    openCap(pkg, min);
                }
            });
        }
        row(c, "＋ 上限をつけるアプリ", "", false, new Runnable() {
            @Override
            public void run() {
                openAppPick(new Function1<String, Unit>() {
                    @Override
                    public Unit invoke(String pkg) {
                        openCap(pkg, FocusPrefs.getCap(FocusHabitActivity.this, pkg));
                        return Unit.INSTANCE;
                    }
                });
            }
        });

        section(c, "カテゴリごとの1日の上限");
        final Map<Integer, Integer> catCaps = FocusPrefs.catCaps(this);
        for (final int cat : CAT_ORDER) {
            Integer cap = catCaps.get(cat);
            row(c, GateRules.categoryName(cat), cap != null ? cap + "分まで" : "上限なし",
                    false, new Runnable() {
                        @Override
                        public void run() {
                            catDetail = cat;
                            page = PAGE_CAT_I;
                            refresh();
                        }
                    });
        }
        row(c, "カテゴリ未設定のアプリ", unclassifiedApps().size() + "個", false,
                new Runnable() {
                    @Override
                    public void run() {
                        page = PAGE_UNCLASSIFIED_I;
                        refresh();
                    }
                });
    }

    private void openCap(final String pkg, Integer current) {
        dlg = DLG_CAP;
        dlgTitle = SleepUi.appLabel(this, pkg);
        dlgBoxed = current;
        dlgOnInt = new Function1<Integer, Unit>() {
            @Override
            public Unit invoke(Integer v) {
                // null result = remove the cap (CapPresetDialog contract)
                FocusPrefs.setCap(FocusHabitActivity.this, pkg, v);
                syncGuard();
                return Unit.INSTANCE;
            }
        };
        refresh();
    }

    // ----------------------------------------------------------- categories

    /** Packages the base CategoryResolver treats as EXCLUDED (own + settings). */
    private Set<String> excludedPkgs() {
        if (settingsPkgsCache != null) return settingsPkgsCache;
        Set<String> out = new HashSet<>();
        out.add(getPackageName());
        out.add("com.android.settings");
        try {
            Intent intent = new Intent("android.settings.SETTINGS");
            for (ResolveInfo ri : getPackageManager().queryIntentActivities(intent, 0)) {
                out.add(ri.activityInfo.packageName);
            }
        } catch (Throwable ignored) {
        }
        settingsPkgsCache = out;
        return out;
    }

    /** Base CategoryResolver semantics: override wins, else declared category;
     *  -3 for excluded packages. */
    private int resolveCat(String pkg) {
        if (excludedPkgs().contains(pkg)) return -3;
        Integer ov = FocusPrefs.catOverrides(this).get(pkg);
        if (ov != null) return ov;
        try {
            ApplicationInfo ai = getPackageManager().getApplicationInfo(pkg, 0);
            return ai.category;
        } catch (Throwable ignored) {
            return -1;
        }
    }

    private List<String> membersOf(int cat) {
        List<String> out = new ArrayList<>();
        for (String[] a : launchableApps()) {
            if (resolveCat(a[0]) == cat) out.add(a[0]);
        }
        return out;
    }

    private List<String> unclassifiedApps() {
        return membersOf(-1);
    }
}
