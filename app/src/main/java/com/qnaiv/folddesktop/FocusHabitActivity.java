package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 「集中と習慣」 — the restructured focus settings (plan A: hub + sub-pages).
 *
 * Replaces the base app's flat FocusSettingsScreen and the standalone
 * RestrictionSettingsActivity. The hub shows an "いまの状態" card and three
 * group rows; each group opens a sub-page:
 *   集中 — pomodoro / earned time / breath
 *   習慣 — the habit gate (exercises, combos, target categories, app exceptions)
 *   制限 — night time-band restriction (editing lives here now) /
 *          prerequisite-action gate rules (GateRules) /
 *          per-app and per-category daily caps (+ unclassified assignment)
 * All values are read/written through the same SharedPreferences keys the
 * base app uses (focus / habit / gate_rules), so existing settings and the
 * guard service keep working unchanged.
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

    /** Category display order, same as the base CategoryResolver. */
    private static final int[] CAT_ORDER = {2, 1, 0, 3, 4, 5, 6, 7};

    private int page = PAGE_HUB;
    private int catDetail = 0;
    private LinearLayout root;
    private Map<String, Long> todayUsageMs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GateRules.ensurePreset(this);
        String p = getIntent() != null ? getIntent().getStringExtra(EXTRA_PAGE) : null;
        if (PAGE_FOCUS.equals(p)) page = PAGE_FOCUS_I;
        else if (PAGE_HABIT.equals(p)) page = PAGE_HABIT_I;
        else if (PAGE_RESTRICT.equals(p)) page = PAGE_RESTRICT_I;
        rebuild();
    }

    @Override
    protected void onResume() {
        super.onResume();
        rebuild();
    }

    @Override
    public void onBackPressed() {
        if (page == PAGE_CAT_I || page == PAGE_UNCLASSIFIED_I) {
            page = PAGE_RESTRICT_I;
            rebuild();
        } else if (page != PAGE_HUB) {
            page = PAGE_HUB;
            rebuild();
        } else {
            super.onBackPressed();
        }
    }

    // ------------------------------------------------------------ scaffolding

    private void rebuild() {
        todayUsageMs = null;
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(SleepUi.BG);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root);
        setContentView(scroll);
        switch (page) {
            case PAGE_FOCUS_I: buildFocusPage(); break;
            case PAGE_HABIT_I: buildHabitPage(); break;
            case PAGE_RESTRICT_I: buildRestrictPage(); break;
            case PAGE_CAT_I: buildCategoryPage(catDetail); break;
            case PAGE_UNCLASSIFIED_I: buildUnclassifiedPage(); break;
            default: buildHub(); break;
        }
    }

    private void header(String title, boolean subPage) {
        if (subPage) {
            TextView back = SleepUi.tv(this, "‹ 集中と習慣", 14, false, SleepUi.ACCENT);
            back.setPadding(0, 0, 0, SleepUi.dp(this, 6));
            back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    page = (page == PAGE_CAT_I || page == PAGE_UNCLASSIFIED_I)
                            ? PAGE_RESTRICT_I : PAGE_HUB;
                    rebuild();
                }
            });
            root.addView(back);
        }
        root.addView(SleepUi.tv(this, title, 24, true));
    }

    private void sectionTitle(String text) {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, text, 18, true));
    }

    private void note(String text) {
        TextView t = SleepUi.tv(this, text, 12, false, SleepUi.MUTED);
        t.setPadding(0, SleepUi.dp(this, 4), 0, 0);
        root.addView(t);
    }

    /** Label left, value right, whole row clickable. */
    private TextView[] row(String label, String value, View.OnClickListener onClick) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setPadding(0, SleepUi.dp(this, 10), 0, SleepUi.dp(this, 10));
        TextView l = SleepUi.tv(this, label, 15, false);
        l.setLayoutParams(new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        r.addView(l);
        TextView v = SleepUi.tv(this, value, 14, false, SleepUi.MUTED);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        r.addView(v);
        if (onClick != null) r.setOnClickListener(onClick);
        root.addView(r);
        return new TextView[]{l, v};
    }

    private Switch switchRow(String label, boolean checked,
                             android.widget.CompoundButton.OnCheckedChangeListener listener) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setPadding(0, SleepUi.dp(this, 8), 0, SleepUi.dp(this, 8));
        TextView l = SleepUi.tv(this, label, 15, false);
        l.setLayoutParams(new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        r.addView(l);
        Switch sw = new Switch(this);
        sw.setChecked(checked);
        if (listener != null) sw.setOnCheckedChangeListener(listener);
        r.addView(sw);
        root.addView(r);
        return sw;
    }

    private Button addButton(String label, View.OnClickListener onClick) {
        Button b = SleepUi.button(this, label);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = SleepUi.dp(this, 12);
        b.setLayoutParams(lp);
        b.setOnClickListener(onClick);
        root.addView(b);
        return b;
    }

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

    // ------------------------------------------------------------------- hub

    private void buildHub() {
        header("集中と習慣", false);

        // いまの状態
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(0xFFF3EEE2);
        int cp = SleepUi.dp(this, 14);
        card.setPadding(cp, cp, cp, cp);
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        clp.topMargin = SleepUi.dp(this, 14);
        clp.bottomMargin = SleepUi.dp(this, 6);
        card.setLayoutParams(clp);
        card.addView(SleepUi.tv(this, "いまの状態", 13, true, SleepUi.MUTED));

        int[] totals = FocusPrefs.todayFocusTotals(this);
        String focusLine = "今日の集中 " + totals[0] + "分（" + totals[1] + "セット / 目標 "
                + FocusPrefs.goalSets(this) + "セット）";
        card.addView(SleepUi.tv(this, focusLine, 14, false));

        boolean gateOn = HabitPrefs.gateOn(this);
        String habitLine = "習慣ゲート " + (gateOn ? "ON" : "OFF")
                + "（組み合わせ " + HabitPrefs.rules(this).size() + "件）";
        card.addView(SleepUi.tv(this, habitLine, 14, false));

        List<String> active = new ArrayList<>();
        if (FocusPrefs.nightOn(this)) {
            List<int[]> wins = FocusPrefs.nightWindows(this);
            List<String> ws = new ArrayList<>();
            for (int[] w : wins) ws.add(GateRules.formatMin(w[0]) + "〜" + GateRules.formatMin(w[1]));
            active.add("時間帯 " + join(ws, "、")
                    + (FocusPrefs.nightActiveNow(this, nowMin()) ? "（いま制限中）" : ""));
        }
        int gateRules = 0;
        for (GateRules.Rule r : GateRules.load(this)) if (r.enabled) gateRules++;
        if (gateRules > 0) active.add("前提行動 " + gateRules + "件");
        int capCount = FocusPrefs.caps(this).size();
        int catCapCount = FocusPrefs.catCaps(this).size();
        if (capCount + catCapCount > 0) {
            active.add("上限 アプリ" + capCount + "件・カテゴリ" + catCapCount + "件");
        }
        card.addView(SleepUi.tv(this,
                "効いている制限: " + (active.isEmpty() ? "なし" : join(active, " ・ ")), 14, false));
        root.addView(card);

        // group rows
        row("集中", "ポモドーロ " + FocusPrefs.pomoFocus(this) + "分 ／ 稼いだ時間 "
                        + (FocusPrefs.earnOn(this) ? "ON" : "OFF") + " ›",
                new View.OnClickListener() {
                    @Override public void onClick(View v) { page = PAGE_FOCUS_I; rebuild(); }
                });
        row("習慣", "ゲート " + (gateOn ? "ON" : "OFF") + " ・ 運動 "
                        + HabitPrefs.exercises(this).size() + "件 ›",
                new View.OnClickListener() {
                    @Override public void onClick(View v) { page = PAGE_HABIT_I; rebuild(); }
                });
        row("制限", restrictionSummary() + " ›",
                new View.OnClickListener() {
                    @Override public void onClick(View v) { page = PAGE_RESTRICT_I; rebuild(); }
                });

        // footer
        root.addView(SleepUi.divider(this));
        TextView ft = SleepUi.tv(this, "制限を外すとき", 12, true, SleepUi.MUTED);
        root.addView(ft);
        note("制限はこの画面から外せます（ワンタップでは外れません）。"
                + "制限中の画面では、大きな時刻を長押しするとここを開けます。");
    }

    private String restrictionSummary() {
        List<String> parts = new ArrayList<>();
        if (FocusPrefs.nightOn(this)) {
            List<int[]> wins = FocusPrefs.nightWindows(this);
            if (!wins.isEmpty()) {
                parts.add("時間帯 " + GateRules.formatMin(wins.get(0)[0])
                        + "〜" + GateRules.formatMin(wins.get(0)[1]));
            } else {
                parts.add("時間帯 ON");
            }
        } else {
            parts.add("時間帯 OFF");
        }
        int n = 0;
        for (GateRules.Rule r : GateRules.load(this)) if (r.enabled) n++;
        parts.add("前提行動 " + n + "件");
        parts.add("上限 " + (FocusPrefs.caps(this).size() + FocusPrefs.catCaps(this).size()) + "件");
        return join(parts, " ・ ");
    }

    // ------------------------------------------------------------- focus page

    private void buildFocusPage() {
        header("集中", true);

        sectionTitle("ポモドーロ");
        final int pf = FocusPrefs.pomoFocus(this);
        final int pb = FocusPrefs.pomoBreak(this);
        final int pr = FocusPrefs.pomoRound(this);
        final int pg = FocusPrefs.goalSets(this);
        row("集中の長さ", pf + "分", new View.OnClickListener() {
            @Override public void onClick(View v) {
                numberDialog("集中の長さ（分）", pf, 1, 999, new NumberPicked() {
                    @Override public void picked(int v) {
                        FocusPrefs.setPomo(FocusHabitActivity.this, v, pb, pr, pg);
                        rebuild();
                    }
                });
            }
        });
        row("休憩", pb + "分", new View.OnClickListener() {
            @Override public void onClick(View v) {
                numberDialog("休憩（分）", pb, 1, 999, new NumberPicked() {
                    @Override public void picked(int v) {
                        FocusPrefs.setPomo(FocusHabitActivity.this, pf, v, pr, pg);
                        rebuild();
                    }
                });
            }
        });
        row("ラウンドのセット数", pr + "セット", new View.OnClickListener() {
            @Override public void onClick(View v) {
                numberDialog("ラウンドのセット数", pr, 1, 99, new NumberPicked() {
                    @Override public void picked(int v) {
                        FocusPrefs.setPomo(FocusHabitActivity.this, pf, pb, v, pg);
                        rebuild();
                    }
                });
            }
        });
        row("1日の目標", pg + "セット", new View.OnClickListener() {
            @Override public void onClick(View v) {
                numberDialog("1日の目標（セット）", pg, 1, 99, new NumberPicked() {
                    @Override public void picked(int v) {
                        FocusPrefs.setPomo(FocusHabitActivity.this, pf, pb, pr, v);
                        rebuild();
                    }
                });
            }
        });

        sectionTitle("稼いだ時間");
        switchRow("使う", FocusPrefs.earnOn(this),
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton b, boolean isChecked) {
                        FocusPrefs.setEarnOn(FocusHabitActivity.this, isChecked);
                        rebuild();
                    }
                });
        if (FocusPrefs.earnOn(this)) {
            row("獲得レート", "ポモドーロ 1セット +" + FocusPrefs.earnRate(this) + "分",
                    new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            numberDialog("獲得レート（分）", FocusPrefs.earnRate(
                                    FocusHabitActivity.this), 5, 25, new NumberPicked() {
                                @Override public void picked(int v) {
                                    FocusPrefs.setEarnRate(FocusHabitActivity.this, v);
                                    rebuild();
                                }
                            });
                        }
                    });
            note("今日の獲得 " + FocusPrefs.earnedTodayMin(this) + "分 ・ 使った分 "
                    + FocusPrefs.poolUsedMinToday(this) + "分 ・ 残高 "
                    + FocusPrefs.poolRemainingMin(this) + "分");
        }
        note("レートは 5〜25分 で変えられます。アプリやカテゴリの上限を超えた分は、"
                + "稼いだ時間から引かれます。稼いだ時間は その日限りです。");

        sectionTitle("開く前の一呼吸");
        switchRow("使う", FocusPrefs.breathOn(this),
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton b, boolean isChecked) {
                        FocusPrefs.setBreathOn(FocusHabitActivity.this, isChecked);
                        rebuild();
                    }
                });
        if (FocusPrefs.breathOn(this)) {
            row("長さ", FocusPrefs.breathSec(this) + "秒", new View.OnClickListener() {
                @Override public void onClick(View v) {
                    numberDialog("長さ（秒）", FocusPrefs.breathSec(FocusHabitActivity.this),
                            1, 120, new NumberPicked() {
                                @Override public void picked(int v) {
                                    FocusPrefs.setBreathSec(FocusHabitActivity.this, v);
                                    rebuild();
                                }
                            });
                }
            });
        }
        note("上限のあるアプリを開くとき、数秒の画面をはさんでから開きます");
    }

    private interface NumberPicked {
        void picked(int v);
    }

    private void numberDialog(String title, int current, final int min, final int max,
                              final NumberPicked cb) {
        final EditText in = new EditText(this);
        in.setInputType(InputType.TYPE_CLASS_NUMBER);
        in.setText(String.valueOf(current));
        in.setSelection(in.getText().length());
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setView(in)
                .setPositiveButton("保存", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        try {
                            int v = Integer.parseInt(in.getText().toString().trim());
                            v = Math.max(min, Math.min(max, v));
                            cb.picked(v);
                        } catch (NumberFormatException ignored) {
                            Toast.makeText(FocusHabitActivity.this,
                                    "数字を入力してください", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    // ------------------------------------------------------------- habit page

    private void buildHabitPage() {
        header("習慣", true);
        note("時間帯の中では、対象のアプリを開く前に、その時間帯の運動がどれか1つ必要です。"
                + "完了はその時間帯の中（開始60分前から）でやった分だけが効きます。");

        sectionTitle("習慣ゲート");
        switchRow("ゲートを使う", HabitPrefs.gateOn(this),
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton b, boolean isChecked) {
                        HabitPrefs.setGateOn(FocusHabitActivity.this, isChecked);
                        syncGuard();
                        rebuild();
                    }
                });

        sectionTitle("運動");
        final List<HabitPrefs.ExerciseItem> exercises = HabitPrefs.exercises(this);
        for (final HabitPrefs.ExerciseItem e : exercises) {
            row(e.name, "編集 ›", new View.OnClickListener() {
                @Override public void onClick(View v) { editExercise(e, exercises); }
            });
        }
        addButton("＋ 運動を追加", new View.OnClickListener() {
            @Override public void onClick(View v) {
                HabitPrefs.ExerciseItem e = new HabitPrefs.ExerciseItem(
                        String.valueOf(System.currentTimeMillis()), "");
                editExercise(e, exercises);
            }
        });

        sectionTitle("組み合わせ（運動 × 時間帯）");
        final List<HabitPrefs.RuleItem> rules = HabitPrefs.rules(this);
        if (exercises.isEmpty()) {
            note("組み合わせには、先に運動の登録が必要です");
        }
        for (final HabitPrefs.RuleItem r : rules) {
            row(HabitPrefs.exerciseName(this, r.exerciseId),
                    GateRules.formatMin(r.startMin) + "〜" + GateRules.formatMin(r.endMin) + " ›",
                    new View.OnClickListener() {
                        @Override public void onClick(View v) { editHabitRule(r, rules, exercises); }
                    });
        }
        if (!exercises.isEmpty()) {
            addButton("＋ 組み合わせを追加", new View.OnClickListener() {
                @Override public void onClick(View v) {
                    HabitPrefs.RuleItem r = new HabitPrefs.RuleItem(
                            String.valueOf(System.currentTimeMillis()),
                            exercises.get(0).id, 7 * 60, 9 * 60);
                    editHabitRule(r, rules, exercises);
                }
            });
        }

        sectionTitle("対象カテゴリ");
        final Set<Integer> cats = HabitPrefs.targetCats(this);
        List<String> catNames = new ArrayList<>();
        for (int c : CAT_ORDER) if (cats.contains(c)) catNames.add(GateRules.categoryName(c));
        row("対象カテゴリ", cats.isEmpty() ? "なし" : join(catNames, "、") + " ›",
                new View.OnClickListener() {
                    @Override public void onClick(View v) { pickTargetCats(cats); }
                });

        sectionTitle("アプリ単位の例外");
        note("タップで 自動 → 対象 → 対象外 と切り替わります");
        final Map<String, Boolean> overrides = HabitPrefs.appOverrides(this);
        List<String> ovPkgs = new ArrayList<>(overrides.keySet());
        Collections.sort(ovPkgs, new Comparator<String>() {
            @Override public int compare(String a, String b) {
                return SleepUi.appLabel(FocusHabitActivity.this, a)
                        .compareTo(SleepUi.appLabel(FocusHabitActivity.this, b));
            }
        });
        for (final String pkg : ovPkgs) {
            final boolean in = overrides.get(pkg);
            row(SleepUi.appLabel(this, pkg), in ? "対象" : "対象外",
                    new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            // 対象 → 対象外 → 自動(削除)
                            if (in) HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, Boolean.FALSE);
                            else HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, null);
                            syncGuard();
                            rebuild();
                        }
                    });
        }
        addButton("＋ アプリを選ぶ", new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickApp("例外に加えるアプリ", new AppPicked() {
                    @Override public void picked(String pkg) {
                        HabitPrefs.setAppOverride(FocusHabitActivity.this, pkg, Boolean.TRUE);
                        syncGuard();
                        rebuild();
                    }
                });
            }
        });
    }

    private void editExercise(final HabitPrefs.ExerciseItem e,
                              final List<HabitPrefs.ExerciseItem> exercises) {
        final boolean isNew = e.name.isEmpty() && !containsExercise(exercises, e.id);
        final EditText in = new EditText(this);
        in.setHint("運動の名前（例: 風呂）");
        in.setText(e.name);
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(isNew ? "運動を追加" : "運動を編集");
        b.setView(in);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface d, int w) {
                String name = in.getText().toString().trim();
                if (name.isEmpty()) {
                    Toast.makeText(FocusHabitActivity.this,
                            "名前を入力してください", Toast.LENGTH_SHORT).show();
                    return;
                }
                e.name = name;
                List<HabitPrefs.ExerciseItem> list = HabitPrefs.exercises(FocusHabitActivity.this);
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id.equals(e.id)) { list.set(i, e); found = true; }
                }
                if (!found) list.add(e);
                HabitPrefs.saveExercises(FocusHabitActivity.this, list);
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        if (!isNew) {
            b.setNeutralButton("削除", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface d, int w) {
                    new AlertDialog.Builder(FocusHabitActivity.this)
                            .setMessage("「" + e.name + "」を削除します。"
                                    + "この運動を使う組み合わせも削除されます。")
                            .setPositiveButton("削除", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface d2, int w2) {
                                    HabitPrefs.deleteExercise(FocusHabitActivity.this, e.id);
                                    syncGuard();
                                    rebuild();
                                }
                            })
                            .setNegativeButton("キャンセル", null)
                            .show();
                }
            });
        }
        b.show();
    }

    private static boolean containsExercise(List<HabitPrefs.ExerciseItem> list, String id) {
        for (HabitPrefs.ExerciseItem e : list) if (e.id.equals(id)) return true;
        return false;
    }

    private void editHabitRule(final HabitPrefs.RuleItem r,
                               final List<HabitPrefs.RuleItem> rules,
                               final List<HabitPrefs.ExerciseItem> exercises) {
        final boolean isNew = !containsRule(rules, r.id);
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        form.setPadding(pad, pad, pad, 0);

        final Button exBtn = new Button(this);
        exBtn.setText("運動: " + HabitPrefs.exerciseName(this, r.exerciseId));
        exBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String[] names = new String[exercises.size()];
                int cur = 0;
                for (int i = 0; i < exercises.size(); i++) {
                    names[i] = exercises.get(i).name;
                    if (exercises.get(i).id.equals(r.exerciseId)) cur = i;
                }
                new AlertDialog.Builder(FocusHabitActivity.this)
                        .setTitle("運動を選ぶ")
                        .setSingleChoiceItems(names, cur, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface d, int w) {
                                r.exerciseId = exercises.get(w).id;
                                exBtn.setText("運動: " + exercises.get(w).name);
                                d.dismiss();
                            }
                        })
                        .show();
            }
        });
        form.addView(exBtn);

        final Button startBtn = new Button(this);
        startBtn.setText("開始時刻: " + GateRules.formatMin(r.startMin));
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int h, int m) {
                                r.startMin = h * 60 + m;
                                startBtn.setText("開始時刻: " + GateRules.formatMin(r.startMin));
                            }
                        }, r.startMin / 60, r.startMin % 60, true).show();
            }
        });
        form.addView(startBtn);

        final Button endBtn = new Button(this);
        endBtn.setText("終了時刻: " + GateRules.formatMin(r.endMin));
        endBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int h, int m) {
                                r.endMin = h * 60 + m;
                                endBtn.setText("終了時刻: " + GateRules.formatMin(r.endMin));
                            }
                        }, r.endMin / 60, r.endMin % 60, true).show();
            }
        });
        form.addView(endBtn);

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(isNew ? "組み合わせを追加" : "組み合わせを編集");
        b.setView(form);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface d, int w) {
                List<HabitPrefs.RuleItem> list = HabitPrefs.rules(FocusHabitActivity.this);
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id.equals(r.id)) { list.set(i, r); found = true; }
                }
                if (!found) list.add(r);
                HabitPrefs.saveRules(FocusHabitActivity.this, list);
                syncGuard();
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        if (!isNew) {
            b.setNeutralButton("削除", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface d, int w) {
                    HabitPrefs.deleteRule(FocusHabitActivity.this, r.id);
                    syncGuard();
                    rebuild();
                }
            });
        }
        b.show();
    }

    private static boolean containsRule(List<HabitPrefs.RuleItem> list, String id) {
        for (HabitPrefs.RuleItem r : list) if (r.id.equals(id)) return true;
        return false;
    }

    private void pickTargetCats(final Set<Integer> current) {
        String[] names = new String[CAT_ORDER.length];
        boolean[] checked = new boolean[CAT_ORDER.length];
        for (int i = 0; i < CAT_ORDER.length; i++) {
            names[i] = GateRules.categoryName(CAT_ORDER[i]);
            checked[i] = current.contains(CAT_ORDER[i]);
        }
        final Set<Integer> work = new HashSet<>(current);
        new AlertDialog.Builder(this)
                .setTitle("対象カテゴリ")
                .setMultiChoiceItems(names, checked, new DialogInterface.OnMultiChoiceClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which, boolean isChecked) {
                        if (isChecked) work.add(CAT_ORDER[which]);
                        else work.remove(CAT_ORDER[which]);
                    }
                })
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        HabitPrefs.setTargetCats(FocusHabitActivity.this, work);
                        syncGuard();
                        rebuild();
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    // ------------------------------------------------------------ app picking

    private interface AppPicked {
        void picked(String pkg);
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
            @Override public int compare(String[] a, String[] b) { return a[1].compareTo(b[1]); }
        });
        return out;
    }

    private void pickApp(String title, final AppPicked cb) {
        final List<String[]> apps = launchableApps();
        String[] labels = new String[apps.size()];
        for (int i = 0; i < apps.size(); i++) labels[i] = apps.get(i)[1];
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(labels, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        cb.picked(apps.get(w)[0]);
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private void pickAppsMulti(String title, final Set<String> selected,
                               final AppPicked onDone) {
        final List<String[]> apps = launchableApps();
        String[] labels = new String[apps.size()];
        boolean[] checked = new boolean[apps.size()];
        for (int i = 0; i < apps.size(); i++) {
            labels[i] = apps.get(i)[1];
            checked[i] = selected.contains(apps.get(i)[0]);
        }
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMultiChoiceItems(labels, checked, new DialogInterface.OnMultiChoiceClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which, boolean isChecked) {
                        String pkg = apps.get(which)[0];
                        if (isChecked) selected.add(pkg);
                        else selected.remove(pkg);
                    }
                })
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int w) {
                        onDone.picked(null);
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    // ---------------------------------------------------------- restrict page

    private void buildRestrictPage() {
        header("制限", true);
        sectionNight();
        sectionGates();
        sectionCaps();
        addButton("使用状況の分析を開く", new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(FocusHabitActivity.this, UsageAnalysisActivity.class));
            }
        });
    }

    // ---------------------------------------------------------- 1. time band

    private final Handler holdHandler = new Handler();
    private Runnable holdTick;
    private long holdStartMs;

    private void sectionNight() {
        sectionTitle("時間帯の制限");
        final boolean on = FocusPrefs.nightOn(this);
        final int now = nowMin();
        final int[] containing = on ? FocusPrefs.containingWindow(this, now) : null;
        final boolean locked = containing != null;
        final List<int[]> windows = FocusPrefs.nightWindows(this);

        if (locked) {
            note("制限中は変更できません（" + GateRules.formatMin(containing[1]) + "まで）");
        }

        if (!on) {
            Button b = SleepUi.button(this, "時間帯の制限を有効にする");
            b.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    FocusPrefs.setNightOn(FocusHabitActivity.this, true);
                    syncGuard();
                    rebuild();
                }
            });
            root.addView(b);
        } else {
            final Button hold = SleepUi.button(this, "有効（切るときは5秒間長押し）");
            if (locked) {
                hold.setEnabled(false);
            } else {
                hold.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent ev) {
                        if (ev.getAction() == MotionEvent.ACTION_DOWN) {
                            holdStartMs = System.currentTimeMillis();
                            holdTick = new Runnable() {
                                @Override public void run() {
                                    long elapsed = System.currentTimeMillis() - holdStartMs;
                                    if (elapsed >= 5000) {
                                        FocusPrefs.setNightOn(FocusHabitActivity.this, false);
                                        syncGuard();
                                        Toast.makeText(FocusHabitActivity.this,
                                                "時間帯の制限を切りました", Toast.LENGTH_SHORT).show();
                                        rebuild();
                                        return;
                                    }
                                    hold.setText("切るまで あと "
                                            + (5 - (int) (elapsed / 1000)) + "秒…");
                                    holdHandler.postDelayed(this, 200);
                                }
                            };
                            holdHandler.post(holdTick);
                            return true;
                        }
                        if (ev.getAction() == MotionEvent.ACTION_UP
                                || ev.getAction() == MotionEvent.ACTION_CANCEL) {
                            if (holdTick != null) holdHandler.removeCallbacks(holdTick);
                            holdTick = null;
                            hold.setText("有効（切るときは5秒間長押し）");
                            return true;
                        }
                        return false;
                    }
                });
            }
            root.addView(hold);
        }

        if (windows.isEmpty()) {
            note("時間帯が登録されていません。制限はかかりません");
        }
        for (int i = 0; i < windows.size(); i++) {
            final int idx = i;
            final int[] w = windows.get(i);
            row(GateRules.formatMin(w[0]) + " 〜 " + GateRules.formatMin(w[1]),
                    locked ? "" : "編集 ›",
                    locked ? null : new View.OnClickListener() {
                        @Override public void onClick(View v) { editWindow(idx, w, windows); }
                    });
        }
        if (!locked) {
            addButton("＋ 時間帯を追加", new View.OnClickListener() {
                @Override public void onClick(View v) {
                    List<int[]> list = new ArrayList<>(windows);
                    list.add(new int[]{1410, 390});
                    editWindow(list.size() - 1, list.get(list.size() - 1), list);
                }
            });
        }
        note("終了が開始より前なら、日をまたぐ時間帯になります");

        final List<String> allowed = FocusPrefs.allowedList(this);
        List<String> names = new ArrayList<>();
        for (String p : allowed) names.add(SleepUi.appLabel(this, p));
        row("制限中も使えるアプリ", allowed.isEmpty() ? "なし" : join(names, "、"),
                locked ? null : new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        final Set<String> sel = new HashSet<>(allowed);
                        pickAppsMulti("制限中も使えるアプリ", sel, new AppPicked() {
                            @Override public void picked(String ignored) {
                                List<String> list = new ArrayList<>(sel);
                                FocusPrefs.setAllowedList(FocusHabitActivity.this, list);
                                syncGuard();
                                rebuild();
                            }
                        });
                    }
                });
        if (allowed.isEmpty()) {
            note("使えるアプリが選ばれていません。制限中は電話・設定・このアプリだけが使えます");
        }
    }

    private void editWindow(final int idx, final int[] w, final List<int[]> windows) {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        form.setPadding(pad, pad, pad, 0);
        final int[] work = new int[]{w[0], w[1]};

        final Button startBtn = new Button(this);
        startBtn.setText("開始時刻: " + GateRules.formatMin(work[0]));
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override public void onTimeSet(TimePicker view, int h, int m) {
                                work[0] = h * 60 + m;
                                startBtn.setText("開始時刻: " + GateRules.formatMin(work[0]));
                            }
                        }, work[0] / 60, work[0] % 60, true).show();
            }
        });
        form.addView(startBtn);

        final Button endBtn = new Button(this);
        endBtn.setText("終了時刻: " + GateRules.formatMin(work[1]));
        endBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override public void onTimeSet(TimePicker view, int h, int m) {
                                work[1] = h * 60 + m;
                                endBtn.setText("終了時刻: " + GateRules.formatMin(work[1]));
                            }
                        }, work[1] / 60, work[1] % 60, true).show();
            }
        });
        form.addView(endBtn);

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("時間帯を編集");
        b.setView(form);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int which) {
                List<int[]> list = new ArrayList<>(windows);
                if (idx >= 0 && idx < list.size()) list.set(idx, work);
                else list.add(work);
                FocusPrefs.setNightWindows(FocusHabitActivity.this, list);
                syncGuard();
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        b.setNeutralButton("削除", new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int which) {
                List<int[]> list = new ArrayList<>(windows);
                if (idx >= 0 && idx < list.size()) list.remove(idx);
                FocusPrefs.setNightWindows(FocusHabitActivity.this, list);
                syncGuard();
                rebuild();
            }
        });
        b.show();
    }

    // ------------------------------------------------------------- 2. gates
    // (Moved from the old RestrictionSettingsActivity.)

    private void sectionGates() {
        sectionTitle("前提行動の制限");
        note("時間帯になると、チェック（自己申告）を済ませるまで対象アプリが使えなくなります。"
                + "チェックは習慣の記録には残りません。");

        final List<GateRules.Rule> rules = GateRules.load(this);
        for (final GateRules.Rule r : rules) {
            TextView row = SleepUi.tv(this, gateSummary(r), 15, false);
            row.setPadding(0, SleepUi.dp(this, 10), 0, SleepUi.dp(this, 4));
            row.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { editGateRule(r, false); }
            });
            root.addView(row);
            TextView edit = SleepUi.tv(this, "編集する", 13, false, SleepUi.ACCENT);
            edit.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { editGateRule(r, false); }
            });
            root.addView(edit);
        }

        addButton("＋ 制限を追加", new View.OnClickListener() {
            @Override public void onClick(View v) {
                GateRules.Rule r = new GateRules.Rule();
                r.id = System.currentTimeMillis();
                r.title = "";
                r.actionLabel = "";
                r.startMin = 90;
                r.baseStartMin = 90;
                r.endMin = 300;
                r.anchorMs = System.currentTimeMillis();
                editGateRule(r, true);
            }
        });
    }

    private String gateSummary(GateRules.Rule r) {
        StringBuilder sb = new StringBuilder();
        sb.append(r.title.isEmpty() ? "(無題)" : r.title);
        sb.append("　").append(GateRules.formatMin(GateRules.effectiveStartMin(r, System.currentTimeMillis())));
        sb.append("〜").append(GateRules.formatMin(r.endMin));
        sb.append("　チェック: ").append(r.actionLabel);
        if (!r.enabled) sb.append("　[無効]");
        if (r.autoAdvance) sb.append("　[毎週15分前倒し]");
        sb.append("\n対象: ");
        List<String> targets = new ArrayList<>();
        for (Integer c : r.cats) targets.add(GateRules.categoryName(c));
        for (String p : r.pkgs) targets.add(SleepUi.appLabel(this, p));
        sb.append(targets.isEmpty() ? "なし" : join(targets, "、"));
        return sb.toString();
    }

    private void editGateRule(final GateRules.Rule r, final boolean isNew) {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        form.setPadding(pad, pad, pad, 0);

        final EditText titleIn = new EditText(this);
        titleIn.setHint("名前（例: 風呂）");
        titleIn.setText(r.title);
        form.addView(titleIn);

        final EditText actionIn = new EditText(this);
        actionIn.setHint("チェックの文言（例: 風呂に入った）");
        actionIn.setText(r.actionLabel);
        form.addView(actionIn);

        final Button startBtn = new Button(this);
        startBtn.setText("開始時刻: " + GateRules.formatMin(r.startMin));
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override public void onTimeSet(TimePicker view, int h, int m) {
                                r.startMin = h * 60 + m;
                                r.baseStartMin = r.startMin;
                                r.anchorMs = System.currentTimeMillis();
                                startBtn.setText("開始時刻: " + GateRules.formatMin(r.startMin));
                            }
                        }, r.startMin / 60, r.startMin % 60, true).show();
            }
        });
        form.addView(startBtn);

        final Button endBtn = new Button(this);
        endBtn.setText("終了時刻: " + GateRules.formatMin(r.endMin));
        endBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                new TimePickerDialog(FocusHabitActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override public void onTimeSet(TimePicker view, int h, int m) {
                                r.endMin = h * 60 + m;
                                endBtn.setText("終了時刻: " + GateRules.formatMin(r.endMin));
                            }
                        }, r.endMin / 60, r.endMin % 60, true).show();
            }
        });
        form.addView(endBtn);

        final Switch advSw = new Switch(this);
        advSw.setText("毎週15分ずつ開始を前倒しする");
        advSw.setChecked(r.autoAdvance);
        form.addView(advSw);

        final Switch enSw = new Switch(this);
        enSw.setText("有効");
        enSw.setChecked(r.enabled);
        form.addView(enSw);

        Button catBtn = new Button(this);
        catBtn.setText("対象カテゴリを選ぶ");
        catBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { pickGateCategories(r); }
        });
        form.addView(catBtn);

        Button appBtn = new Button(this);
        appBtn.setText("対象アプリを選ぶ");
        appBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { pickGateApps(r); }
        });
        form.addView(appBtn);

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(isNew ? "制限を追加" : "制限を編集");
        b.setView(form);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface dialog, int which) {
                r.title = titleIn.getText().toString().trim();
                r.actionLabel = actionIn.getText().toString().trim();
                if (r.title.isEmpty()) r.title = "制限";
                if (r.actionLabel.isEmpty()) r.actionLabel = "やった";
                r.autoAdvance = advSw.isChecked();
                r.enabled = enSw.isChecked();
                List<GateRules.Rule> rules = GateRules.load(FocusHabitActivity.this);
                boolean found = false;
                for (int i = 0; i < rules.size(); i++) {
                    if (rules.get(i).id == r.id) { rules.set(i, r); found = true; }
                }
                if (!found) rules.add(r);
                GateRules.save(FocusHabitActivity.this, rules);
                syncGuard();
                Toast.makeText(FocusHabitActivity.this, "保存しました", Toast.LENGTH_SHORT).show();
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        if (!isNew) {
            b.setNeutralButton("削除", new DialogInterface.OnClickListener() {
                @Override public void onClick(DialogInterface dialog, int which) {
                    List<GateRules.Rule> rules = GateRules.load(FocusHabitActivity.this);
                    List<GateRules.Rule> kept = new ArrayList<>();
                    for (GateRules.Rule x : rules) if (x.id != r.id) kept.add(x);
                    GateRules.save(FocusHabitActivity.this, kept);
                    syncGuard();
                    rebuild();
                }
            });
        }
        b.show();
    }

    private void pickGateCategories(final GateRules.Rule r) {
        final int[] cats = {0, 1, 2, 3, 4, 5, 6, 7, -1};
        String[] names = new String[cats.length];
        boolean[] checked = new boolean[cats.length];
        for (int i = 0; i < cats.length; i++) {
            names[i] = GateRules.categoryName(cats[i]);
            checked[i] = r.cats.contains(cats[i]);
        }
        new AlertDialog.Builder(this)
                .setTitle("対象カテゴリ")
                .setMultiChoiceItems(names, checked, new DialogInterface.OnMultiChoiceClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                        int c = cats[which];
                        if (isChecked) {
                            if (!r.cats.contains(c)) r.cats.add(c);
                        } else {
                            r.cats.remove(Integer.valueOf(c));
                        }
                    }
                })
                .setPositiveButton("OK", null)
                .show();
    }

    private void pickGateApps(final GateRules.Rule r) {
        final Set<String> sel = new HashSet<>(r.pkgs);
        pickAppsMulti("対象アプリ", sel, new AppPicked() {
            @Override public void picked(String ignored) {
                r.pkgs.clear();
                r.pkgs.addAll(sel);
            }
        });
    }

    // --------------------------------------------------------------- 3. caps

    private void sectionCaps() {
        sectionTitle("アプリ別上限");
        Map<String, Integer> caps = FocusPrefs.caps(this);
        if (caps.isEmpty()) {
            note("設定されている上限はありません。使用状況の分析画面からも追加できます。");
        } else {
            List<String> pkgs = new ArrayList<>(caps.keySet());
            Collections.sort(pkgs, new Comparator<String>() {
                @Override public int compare(String a, String b) {
                    return SleepUi.appLabel(FocusHabitActivity.this, a)
                            .compareTo(SleepUi.appLabel(FocusHabitActivity.this, b));
                }
            });
            for (final String pkg : pkgs) {
                final int min = caps.get(pkg);
                String usage = todayUsageText(pkg);
                row(SleepUi.appLabel(this, pkg) + (usage != null ? "\n" + usage : ""),
                        "1日 " + min + "分まで ›",
                        new View.OnClickListener() {
                            @Override public void onClick(View v) { capDialog(pkg, min); }
                        });
            }
        }
        addButton("＋ 上限をつけるアプリ", new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickApp("上限をつけるアプリ", new AppPicked() {
                    @Override public void picked(String pkg) {
                        Integer cur = FocusPrefs.getCap(FocusHabitActivity.this, pkg);
                        capDialog(pkg, cur != null ? cur : 60);
                    }
                });
            }
        });

        sectionTitle("カテゴリの上限");
        final Map<Integer, Integer> catCaps = FocusPrefs.catCaps(this);
        for (final int cat : CAT_ORDER) {
            Integer cap = catCaps.get(cat);
            row(GateRules.categoryName(cat), (cap != null ? cap + "分まで" : "上限なし") + " ›",
                    new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            catDetail = cat;
                            page = PAGE_CAT_I;
                            rebuild();
                        }
                    });
        }
        final int unclassified = unclassifiedApps().size();
        row("未分類のアプリ", unclassified + "個 ›", new View.OnClickListener() {
            @Override public void onClick(View v) {
                page = PAGE_UNCLASSIFIED_I;
                rebuild();
            }
        });
    }

    /** Minutes input for a per-app cap, with a remove option when one exists. */
    private void capDialog(final String pkg, int current) {
        final Integer existing = FocusPrefs.getCap(this, pkg);
        final EditText in = new EditText(this);
        in.setInputType(InputType.TYPE_CLASS_NUMBER);
        in.setText(String.valueOf(current));
        in.setSelection(in.getText().length());
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(SleepUi.appLabel(this, pkg) + " の1日の上限（分）");
        b.setView(in);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                try {
                    int v = Integer.parseInt(in.getText().toString().trim());
                    if (v > 0) {
                        FocusPrefs.setCap(FocusHabitActivity.this, pkg, v);
                        syncGuard();
                    }
                } catch (NumberFormatException ignored) {
                    Toast.makeText(FocusHabitActivity.this,
                            "数字を入力してください", Toast.LENGTH_SHORT).show();
                }
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        if (existing != null) {
            b.setNeutralButton("上限を外す", new DialogInterface.OnClickListener() {
                @Override public void onClick(DialogInterface d, int w) {
                    FocusPrefs.setCap(FocusHabitActivity.this, pkg, null);
                    rebuild();
                }
            });
        }
        b.show();
    }

    // ----------------------------------------------------------- categories

    private Set<String> settingsPkgsCache;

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

    private void buildCategoryPage(final int cat) {
        header(GateRules.categoryName(cat), true);
        final Map<Integer, Integer> catCaps = FocusPrefs.catCaps(this);
        final Integer cap = catCaps.get(cat);
        row("1日の上限", cap != null ? cap + "分まで" : "上限なし",
                new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        final EditText in = new EditText(FocusHabitActivity.this);
                        in.setInputType(InputType.TYPE_CLASS_NUMBER);
                        in.setText(cap != null ? String.valueOf(cap) : "");
                        in.setHint("分");
                        AlertDialog.Builder b = new AlertDialog.Builder(FocusHabitActivity.this);
                        b.setTitle(GateRules.categoryName(cat) + " の1日の上限（分）");
                        b.setView(in);
                        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
                            @Override public void onClick(DialogInterface d, int w) {
                                try {
                                    int v = Integer.parseInt(in.getText().toString().trim());
                                    if (v > 0) {
                                        FocusPrefs.setCatCap(FocusHabitActivity.this, cat, v);
                                        syncGuard();
                                    }
                                } catch (NumberFormatException ignored) {
                                    Toast.makeText(FocusHabitActivity.this,
                                            "数字を入力してください", Toast.LENGTH_SHORT).show();
                                }
                                rebuild();
                            }
                        });
                        b.setNegativeButton("キャンセル", null);
                        if (cap != null) {
                            b.setNeutralButton("上限を外す", new DialogInterface.OnClickListener() {
                                @Override public void onClick(DialogInterface d, int w) {
                                    FocusPrefs.setCatCap(FocusHabitActivity.this, cat, null);
                                    rebuild();
                                }
                            });
                        }
                        b.show();
                    }
                });
        note("所属はアプリの申告をもとに自動で決まります。違うと思ったらアプリごとに変更できます。"
                + "変更すると今日の使用時間もそのカテゴリに数え直します。");

        final List<String> members = membersOf(cat);
        sectionTitle("所属アプリ（" + members.size() + "個）");
        final Map<String, Integer> caps = FocusPrefs.caps(this);
        final Map<String, Integer> overrides = FocusPrefs.catOverrides(this);
        for (final String pkg : members) {
            Integer appCap = caps.get(pkg);
            String usage = todayUsageText(pkg);
            row(SleepUi.appLabel(this, pkg) + (usage != null ? "\n" + usage : ""),
                    (appCap != null ? "上限 " + appCap + "分" : "")
                            + (overrides.containsKey(pkg) ? " ・ 手動" : "") + " ›",
                    new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            memberActions(pkg, cat, caps.get(pkg), overrides.containsKey(pkg));
                        }
                    });
        }
        addButton("＋ このカテゴリに入れるアプリ", new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickApp("このカテゴリに入れるアプリ", new AppPicked() {
                    @Override public void picked(String pkg) {
                        FocusPrefs.setCatOverride(FocusHabitActivity.this, pkg, cat);
                        rebuild();
                    }
                });
            }
        });
        note("未分類やほかのカテゴリから移せます");
    }

    private void memberActions(final String pkg, final int cat,
                               final Integer appCap, final boolean hasOverride) {
        List<String> items = new ArrayList<>();
        items.add("個別の上限を設定・変更");
        if (appCap != null) items.add("個別の上限を外す");
        items.add("所属を変更");
        if (hasOverride) items.add("所属を自動に戻す");
        final List<String> menu = items;
        new AlertDialog.Builder(this)
                .setTitle(SleepUi.appLabel(this, pkg))
                .setItems(menu.toArray(new String[0]), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        String picked = menu.get(which);
                        if (picked.startsWith("個別の上限を設定")) {
                            capDialog(pkg, appCap != null ? appCap : 60);
                        } else if (picked.startsWith("個別の上限を外す")) {
                            FocusPrefs.setCap(FocusHabitActivity.this, pkg, null);
                            rebuild();
                        } else if (picked.startsWith("所属を変更")) {
                            chooseCategory(new CategoryPicked() {
                                @Override public void picked(int c) {
                                    FocusPrefs.setCatOverride(FocusHabitActivity.this, pkg, c);
                                    rebuild();
                                }
                            });
                        } else if (picked.startsWith("所属を自動")) {
                            FocusPrefs.setCatOverride(FocusHabitActivity.this, pkg, null);
                            rebuild();
                        }
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private interface CategoryPicked {
        void picked(int cat);
    }

    private void chooseCategory(final CategoryPicked cb) {
        final int[] cats = {2, 1, 0, 3, 4, 5, 6, 7, -1};
        String[] names = new String[cats.length];
        for (int i = 0; i < cats.length; i++) names[i] = GateRules.categoryName(cats[i]);
        new AlertDialog.Builder(this)
                .setTitle("所属カテゴリ")
                .setItems(names, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        cb.picked(cats[which]);
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private void buildUnclassifiedPage() {
        header("未分類のアプリ", true);
        note("カテゴリが決まっていないアプリです。アプリごとにカテゴリを選ぶと、"
                + "カテゴリの上限の対象になります。");
        List<String> apps = unclassifiedApps();
        if (apps.isEmpty()) {
            note("未分類のアプリはありません");
        }
        for (final String pkg : apps) {
            row(SleepUi.appLabel(this, pkg), "割り当てる ›", new View.OnClickListener() {
                @Override public void onClick(View v) {
                    chooseCategory(new CategoryPicked() {
                        @Override public void picked(int c) {
                            if (c != -1) {
                                FocusPrefs.setCatOverride(FocusHabitActivity.this, pkg, c);
                            }
                            rebuild();
                        }
                    });
                }
            });
        }
    }
}
