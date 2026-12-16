package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * "制限" category screen. The category has three kinds, shown as sections:
 *  1. 時間帯の制限 — the base app's night restriction (read-only summary here;
 *     editing stays in the base focus settings).
 *  2. 前提行動の制限 — gate rules with a self-reported release check
 *     (GateRules). Fully managed here.
 *  3. アプリ別上限 — per-app daily caps in the base "focus" prefs
 *     (listed here, removable; new caps are added from the usage analysis).
 * Habits are a different concept and are not touched here.
 */
public class RestrictionSettingsActivity extends Activity {

    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GateRules.ensurePreset(this);
        rebuild();
    }

    @Override
    protected void onResume() {
        super.onResume();
        rebuild();
    }

    private void rebuild() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(SleepUi.BG);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root);
        setContentView(scroll);

        TextView h = SleepUi.tv(this, "制限", 24, true);
        root.addView(h);
        TextView sub = SleepUi.tv(this, "制限には3つの種類があります", 13, false, SleepUi.MUTED);
        root.addView(sub);

        sectionNight();
        sectionGates();
        sectionCaps();
    }

    // ---------------------------------------------------------- 1. time band

    private void sectionNight() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "時間帯の制限（夜間制限）", 18, true));
        StringBuilder sb = new StringBuilder();
        try {
            SharedPreferences f = getSharedPreferences("focus", Context.MODE_PRIVATE);
            boolean on = f.getBoolean("nightOn", false);
            sb.append(on ? "有効" : "無効");
            String raw = f.getString("nightWindows", null);
            List<String> wins = new ArrayList<>();
            if (raw != null) {
                JSONArray arr = new JSONArray(raw);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.getJSONObject(i);
                    wins.add(GateRules.formatMin(o.getInt("s")) + "〜" + GateRules.formatMin(o.getInt("e")));
                }
            } else {
                wins.add(GateRules.formatMin(f.getInt("nightStart", 1410)) + "〜"
                        + GateRules.formatMin(f.getInt("nightEnd", 390)));
            }
            sb.append("：").append(join(wins, "、"));
            String allowed = f.getString("allowed", "");
            if (allowed != null && !allowed.isEmpty()) {
                sb.append("\n許可アプリ: ");
                String[] parts = allowed.split(",");
                List<String> names = new ArrayList<>();
                for (String p : parts) if (!p.trim().isEmpty()) names.add(SleepUi.appLabel(this, p.trim()));
                sb.append(join(names, "、"));
            }
        } catch (Throwable ignored) {
            sb.append("読み取れませんでした");
        }
        TextView body = SleepUi.tv(this, sb.toString(), 14, false, SleepUi.MUTED);
        root.addView(body);
        TextView note = SleepUi.tv(this, "時間帯と許可アプリの変更は、本体の集中設定で行います。", 12, false, SleepUi.MUTED);
        root.addView(note);
    }

    // ------------------------------------------------------------- 2. gates

    private void sectionGates() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "前提行動の制限", 18, true));
        TextView note = SleepUi.tv(this,
                "時間帯になると、チェック（自己申告）を済ませるまで対象アプリが使えなくなります。"
                        + "チェックは習慣の実績には記録されません。", 12, false, SleepUi.MUTED);
        root.addView(note);

        final List<GateRules.Rule> rules = GateRules.load(this);
        for (final GateRules.Rule r : rules) {
            TextView row = SleepUi.tv(this, gateSummary(r), 15, false);
            row.setPadding(0, SleepUi.dp(this, 10), 0, SleepUi.dp(this, 4));
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    editRule(r, false);
                }
            });
            root.addView(row);
            TextView edit = SleepUi.tv(this, "編集する", 13, false, SleepUi.ACCENT);
            edit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    editRule(r, false);
                }
            });
            root.addView(edit);
        }

        Button add = SleepUi.button(this, "＋ 制限を追加");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = SleepUi.dp(this, 12);
        add.setLayoutParams(lp);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                GateRules.Rule r = new GateRules.Rule();
                r.id = System.currentTimeMillis();
                r.title = "";
                r.actionLabel = "";
                r.startMin = 90;
                r.baseStartMin = 90;
                r.endMin = 300;
                r.anchorMs = System.currentTimeMillis();
                editRule(r, true);
            }
        });
        root.addView(add);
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

    private void editRule(final GateRules.Rule r, final boolean isNew) {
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
            @Override
            public void onClick(View v) {
                new TimePickerDialog(RestrictionSettingsActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                                r.startMin = hourOfDay * 60 + minute;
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
            @Override
            public void onClick(View v) {
                new TimePickerDialog(RestrictionSettingsActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                                r.endMin = hourOfDay * 60 + minute;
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
            @Override
            public void onClick(View v) {
                pickCategories(r);
            }
        });
        form.addView(catBtn);

        Button appBtn = new Button(this);
        appBtn.setText("対象アプリを選ぶ");
        appBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickApps(r);
            }
        });
        form.addView(appBtn);

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(isNew ? "制限を追加" : "制限を編集");
        b.setView(form);
        b.setPositiveButton("保存", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                r.title = titleIn.getText().toString().trim();
                r.actionLabel = actionIn.getText().toString().trim();
                if (r.title.isEmpty()) r.title = "制限";
                if (r.actionLabel.isEmpty()) r.actionLabel = "やった";
                r.autoAdvance = advSw.isChecked();
                r.enabled = enSw.isChecked();
                List<GateRules.Rule> rules = GateRules.load(RestrictionSettingsActivity.this);
                boolean found = false;
                for (int i = 0; i < rules.size(); i++) {
                    if (rules.get(i).id == r.id) { rules.set(i, r); found = true; }
                }
                if (!found) rules.add(r);
                GateRules.save(RestrictionSettingsActivity.this, rules);
                syncGuard();
                rebuild();
            }
        });
        b.setNegativeButton("キャンセル", null);
        if (!isNew) {
            b.setNeutralButton("削除", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    List<GateRules.Rule> rules = GateRules.load(RestrictionSettingsActivity.this);
                    List<GateRules.Rule> kept = new ArrayList<>();
                    for (GateRules.Rule x : rules) if (x.id != r.id) kept.add(x);
                    GateRules.save(RestrictionSettingsActivity.this, kept);
                    syncGuard();
                    rebuild();
                }
            });
        }
        b.show();
    }

    private void pickCategories(final GateRules.Rule r) {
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

    private void pickApps(final GateRules.Rule r) {
        PackageManager pm = getPackageManager();
        List<ApplicationInfo> apps = pm.getInstalledApplications(0);
        final List<String> pkgs = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        for (ApplicationInfo ai : apps) {
            if (ai.packageName.equals(getPackageName())) continue;
            if (pm.getLaunchIntentForPackage(ai.packageName) == null) continue;
            pkgs.add(ai.packageName);
            labels.add(SleepUi.appLabel(this, ai.packageName));
        }
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < pkgs.size(); i++) order.add(i);
        Collections.sort(order, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return labels.get(a).compareTo(labels.get(b));
            }
        });
        final List<String> sPkgs = new ArrayList<>();
        List<String> sLabels = new ArrayList<>();
        for (int i : order) { sPkgs.add(pkgs.get(i)); sLabels.add(labels.get(i)); }
        boolean[] checked = new boolean[sPkgs.size()];
        for (int i = 0; i < sPkgs.size(); i++) checked[i] = r.pkgs.contains(sPkgs.get(i));
        new AlertDialog.Builder(this)
                .setTitle("対象アプリ")
                .setMultiChoiceItems(sLabels.toArray(new String[0]), checked,
                        new DialogInterface.OnMultiChoiceClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                                String p = sPkgs.get(which);
                                if (isChecked) {
                                    if (!r.pkgs.contains(p)) r.pkgs.add(p);
                                } else {
                                    r.pkgs.remove(p);
                                }
                            }
                        })
                .setPositiveButton("OK", null)
                .show();
    }

    // ----------------------------------------------------------------- caps

    private void sectionCaps() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "アプリ別上限", 18, true));
        try {
            SharedPreferences f = getSharedPreferences("focus", Context.MODE_PRIVATE);
            String raw = f.getString("caps", "");
            JSONObject caps = (raw == null || raw.isEmpty()) ? new JSONObject() : new JSONObject(raw);
            if (caps.length() == 0) {
                root.addView(SleepUi.tv(this, "設定されている上限はありません。"
                        + "使用状況の分析画面からアプリごとに上限を追加できます。", 13, false, SleepUi.MUTED));
            } else {
                JSONArray names = caps.names();
                List<String> keys = new ArrayList<>();
                if (names != null) for (int i = 0; i < names.length(); i++) keys.add(names.getString(i));
                Collections.sort(keys);
                for (final String pkg : keys) {
                    final int min = caps.optInt(pkg, 0);
                    TextView row = SleepUi.tv(this,
                            SleepUi.appLabel(this, pkg) + "　1日 " + min + "分まで", 14, false);
                    row.setPadding(0, SleepUi.dp(this, 8), 0, 0);
                    root.addView(row);
                    TextView del = SleepUi.tv(this, "上限を解除", 13, false, SleepUi.ACCENT);
                    del.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            FocusPrefs.setCap(RestrictionSettingsActivity.this, pkg, null);
                            rebuild();
                        }
                    });
                    root.addView(del);
                }
            }
            String craw = f.getString("catCaps", "");
            JSONObject ccaps = (craw == null || craw.isEmpty()) ? new JSONObject() : new JSONObject(craw);
            if (ccaps.length() > 0) {
                JSONArray names = ccaps.names();
                if (names != null) {
                    List<String> parts = new ArrayList<>();
                    for (int i = 0; i < names.length(); i++) {
                        String k = names.getString(i);
                        try {
                            parts.add(GateRules.categoryName(Integer.parseInt(k)) + " " + ccaps.optInt(k, 0) + "分");
                        } catch (NumberFormatException ignored) {
                        }
                    }
                    root.addView(SleepUi.tv(this, "カテゴリ別上限: " + join(parts, "、")
                            + "（変更は本体の集中設定で）", 13, false, SleepUi.MUTED));
                }
            }
        } catch (Throwable ignored) {
            root.addView(SleepUi.tv(this, "読み取れませんでした", 13, false, SleepUi.MUTED));
        }

        Button analysis = SleepUi.button(this, "使用状況の分析を開く");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = SleepUi.dp(this, 16);
        analysis.setLayoutParams(lp);
        analysis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RestrictionSettingsActivity.this, UsageAnalysisActivity.class));
            }
        });
        root.addView(analysis);
    }

    // -------------------------------------------------------------- helpers

    /** Start/stop the base guard service so rule changes take effect at once. */
    private void syncGuard() {
        try {
            Intent svc = new Intent();
            svc.setComponent(new ComponentName(getPackageName(),
                    "com.qnaiv.folddesktop.FocusGuardService"));
            if (GateRules.anyEnabled(this)) {
                if (android.os.Build.VERSION.SDK_INT >= 26) startForegroundService(svc);
                else startService(svc);
            }
        } catch (Throwable ignored) {
        }
        Toast.makeText(this, "保存しました", Toast.LENGTH_SHORT).show();
    }

    private static String join(List<String> parts, String sep) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) sb.append(sep);
            sb.append(parts.get(i));
        }
        return sb.toString();
    }
}
