package com.qnaiv.folddesktop;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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
 * Usage analysis screen (standalone Activity, same pattern as the base app's
 * News/Schedule activities). Everything is computed from foreground sessions
 * reconstructed out of UsageEvents (UsageData; sessions merge across gaps of
 * 30 seconds or less):
 *  - per-app usage time (daily / weekly) and launch counts
 *  - the morning's first app
 *  - "swamp" apps ranked by longest / average single session
 *  - a time-band view (presets, custom band, the night-restriction band, and
 *    the "hour before bedtime" preset anchored to Health Connect sleep)
 *  - a weekly review pairing post-midnight usage with bedtime
 * Every app row links directly into the restriction settings for that app.
 */
public class UsageAnalysisActivity extends Activity {

    private static final int REQ_SLEEP = 42;
    private static final String PREFS = "usage_analysis";

    private static final int BAND_WORK = 0;
    private static final int BAND_NIGHT = 1;
    private static final int BAND_LATE = 2;
    private static final int BAND_RESTRICTION = 3;
    private static final int BAND_BEDTIME = 4;
    private static final int BAND_CUSTOM = 5;

    private LinearLayout root;
    private List<UsageData.Session> sessions = new ArrayList<>();
    private long loadFrom = 0;
    private boolean loaded = false;

    private int dayOffset = 0;          // 0 = today
    private boolean weekly = false;
    private int band = BAND_NIGHT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildShell("読み込み中…");
        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (loaded) rebuild();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_SLEEP) {
            if (SleepData.hasPermission(this)) {
                Toast.makeText(this, "睡眠データの読み取りが許可されました", Toast.LENGTH_SHORT).show();
                SleepData.refreshAsync(this);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        rebuild();
                    }
                }, 1800);
            } else {
                Toast.makeText(this, "睡眠データの許可がありません", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // ------------------------------------------------------------------ load

    private void loadData() {
        final long todayStart = UsageData.dayStartMs(System.currentTimeMillis());
        loadFrom = todayStart - 7L * 24 * 3600_000L;
        final long to = System.currentTimeMillis();
        new Thread(new Runnable() {
            @Override
            public void run() {
                final List<UsageData.Session> s = UsageData.loadSessions(
                        UsageAnalysisActivity.this, loadFrom, to);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        sessions = s;
                        loaded = true;
                        rebuild();
                    }
                });
            }
        }).start();
        SleepData.refreshIfStale(this);
    }

    private long selectedDayStart() {
        return UsageData.dayStartMs(System.currentTimeMillis()) - (long) dayOffset * 24 * 3600_000L;
    }

    // ------------------------------------------------------------------- UI

    private void buildShell(String msg) {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(SleepUi.BG);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = SleepUi.dp(this, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root);
        setContentView(scroll);
        root.addView(SleepUi.tv(this, "使用状況の分析", 24, true));
        if (msg != null) root.addView(SleepUi.tv(this, msg, 14, false, SleepUi.MUTED));
    }

    private void rebuild() {
        buildShell(null);

        // permission rows
        if (!UsageData.hasAccess(this)) {
            root.addView(SleepUi.tv(this, "使用状況へのアクセスが許可されていません。"
                    + "分析にはこの許可が必要です。", 14, false, SleepUi.MUTED));
            Button b = SleepUi.button(this, "使用状況アクセスの設定を開く");
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS));
                    } catch (Throwable ignored) {
                    }
                }
            });
            root.addView(b);
        }
        if (!SleepData.hasPermission(this)) {
            root.addView(SleepUi.tv(this, "睡眠データ（ヘルスコネクト）の読み取りは未許可です。"
                    + "許可すると「昨夜」カードと就寝アンカーが有効になります。", 13, false, SleepUi.MUTED));
            Button b = SleepUi.button(this, "睡眠データの読み取りを許可");
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SleepData.requestPermission(UsageAnalysisActivity.this, REQ_SLEEP);
                }
            });
            root.addView(b);
        } else {
            SleepData.refreshIfStale(this);
        }

        Button settingsBtn = SleepUi.button(this, "制限の設定を開く");
        settingsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(UsageAnalysisActivity.this, FocusHabitActivity.class);
                i.putExtra(FocusHabitActivity.EXTRA_PAGE, FocusHabitActivity.PAGE_RESTRICT);
                startActivity(i);
            }
        });
        root.addView(settingsBtn);

        if (!loaded) {
            root.addView(SleepUi.tv(this, "読み込み中…", 14, false, SleepUi.MUTED));
            return;
        }
        if (!UsageData.hasAccess(this)) return;

        buildDayChips();
        sectionPerApp();
        sectionMorning();
        sectionSwamp();
        sectionBand();
        sectionWeeklyReview();
    }

    private void buildDayChips() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        String[] labels = {"今日", "昨日"};
        for (int i = 0; i < 7; i++) {
            final int off = i;
            String label;
            if (i == 0) label = labels[0];
            else if (i == 1) label = labels[1];
            else {
                java.util.Calendar c = java.util.Calendar.getInstance();
                c.setTimeInMillis(UsageData.dayStartMs(System.currentTimeMillis()) - (long) i * 24 * 3600_000L);
                label = (c.get(java.util.Calendar.MONTH) + 1) + "/" + c.get(java.util.Calendar.DAY_OF_MONTH);
            }
            TextView chip = SleepUi.tv(this, " " + label + " ", 14, dayOffset == i && !weekly,
                    dayOffset == i && !weekly ? SleepUi.ACCENT : SleepUi.INK);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dayOffset = off;
                    weekly = false;
                    rebuild();
                }
            });
            row.addView(chip);
        }
        TextView wk = SleepUi.tv(this, " 週間 ", 14, weekly, weekly ? SleepUi.ACCENT : SleepUi.INK);
        wk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                weekly = true;
                rebuild();
            }
        });
        row.addView(wk);
        root.addView(row);
    }

    private List<UsageData.Session> rangeSessions() {
        long now = System.currentTimeMillis();
        if (weekly) {
            long from = UsageData.dayStartMs(now) - 6L * 24 * 3600_000L;
            return UsageData.inRange(sessions, from, now);
        }
        long ds = selectedDayStart();
        return UsageData.inRange(sessions, ds, ds + 24L * 3600_000L);
    }

    // -------------------------------------------------------------- sections

    private void sectionPerApp() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, weekly ? "アプリ別（週間）" : "アプリ別（1日）", 18, true));
        root.addView(SleepUi.tv(this, "行をタップすると、そのアプリの制限を直接設定できます。",
                12, false, SleepUi.MUTED));
        List<UsageData.AppAgg> aggs = UsageData.aggregate(rangeSessions());
        Collections.sort(aggs, new Comparator<UsageData.AppAgg>() {
            @Override
            public int compare(UsageData.AppAgg a, UsageData.AppAgg b) {
                return Long.compare(b.totalMs, a.totalMs);
            }
        });
        if (aggs.isEmpty()) {
            root.addView(SleepUi.tv(this, "データがありません", 14, false, SleepUi.MUTED));
            return;
        }
        int shown = 0;
        for (final UsageData.AppAgg a : aggs) {
            if (shown++ >= 20) break;
            String line = SleepUi.appLabel(this, a.pkg)
                    + "　" + SleepUi.formatDuration(a.totalMs)
                    + "　起動" + a.launches + "回"
                    + (a.avgMs > 0 ? "　1回平均 " + SleepUi.formatDuration(a.avgMs) : "");
            TextView row = SleepUi.tv(this, line, 14, false);
            row.setPadding(0, SleepUi.dp(this, 7), 0, SleepUi.dp(this, 7));
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showRestrictionActions(a.pkg);
                }
            });
            root.addView(row);
        }
    }

    private void sectionMorning() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "朝イチ", 18, true));
        long ds = selectedDayStart();
        UsageData.Session first = UsageData.firstOfMorning(rangeSessions(), ds);
        if (first == null) {
            root.addView(SleepUi.tv(this, "データがありません", 14, false, SleepUi.MUTED));
        } else {
            root.addView(SleepUi.tv(this, "最初に開いたのは "
                    + SleepUi.formatTimeOfDay(first.startMs) + " の "
                    + SleepUi.appLabel(this, first.pkg), 14, false));
        }
    }

    private void sectionSwamp() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "沼アプリ（1回の長さ）", 18, true));
        root.addView(SleepUi.tv(this, "合計時間ではなく、連続セッションの長さで見ます"
                + "（30秒以内の離脱は同じセッションとして数えます）。", 12, false, SleepUi.MUTED));
        List<UsageData.AppAgg> aggs = UsageData.aggregate(rangeSessions());
        List<UsageData.AppAgg> longOnes = new ArrayList<>();
        for (UsageData.AppAgg a : aggs) if (a.longestMs >= 10L * 60_000L) longOnes.add(a);
        Collections.sort(longOnes, new Comparator<UsageData.AppAgg>() {
            @Override
            public int compare(UsageData.AppAgg a, UsageData.AppAgg b) {
                return Long.compare(b.longestMs, a.longestMs);
            }
        });
        if (longOnes.isEmpty()) {
            root.addView(SleepUi.tv(this, "10分以上の連続セッションはありません", 14, false, SleepUi.MUTED));
            return;
        }
        int shown = 0;
        for (final UsageData.AppAgg a : longOnes) {
            if (shown++ >= 10) break;
            String line = SleepUi.appLabel(this, a.pkg)
                    + "　最長 " + SleepUi.formatDuration(a.longestMs)
                    + (a.avgMs > 0 ? "　平均 " + SleepUi.formatDuration(a.avgMs) : "");
            TextView row = SleepUi.tv(this, line, 14, false);
            row.setPadding(0, SleepUi.dp(this, 7), 0, SleepUi.dp(this, 7));
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showRestrictionActions(a.pkg);
                }
            });
            root.addView(row);
        }
    }

    // ------------------------------------------------------------ band view

    private void sectionBand() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "時間帯ビュー", 18, true));
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        String[] names = {"仕事", "夜", "深夜", "制限帯", "就寝前1時間", "カスタム"};
        for (int i = 0; i < names.length; i++) {
            final int which = i;
            TextView chip = SleepUi.tv(this, " " + names[i] + " ", 14, band == i,
                    band == i ? SleepUi.ACCENT : SleepUi.INK);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    band = which;
                    rebuild();
                }
            });
            row.addView(chip);
        }
        root.addView(row);

        long ds = selectedDayStart();
        long from;
        long to;
        String caption;
        switch (band) {
            case BAND_WORK:
                from = ds + 9L * 3600_000L;
                to = ds + 17L * 3600_000L;
                caption = "9:00〜17:00";
                break;
            case BAND_NIGHT:
                from = ds + 22L * 3600_000L;
                to = ds + 24L * 3600_000L;
                caption = "22:00〜24:00";
                break;
            case BAND_LATE:
                from = ds;
                to = ds + 5L * 3600_000L;
                caption = "0:00〜5:00";
                break;
            case BAND_RESTRICTION: {
                int[] w = nightWindow();
                from = ds + (long) w[0] * 60_000L;
                to = ds + (long) w[1] * 60_000L;
                if (to <= from) to += 24L * 3600_000L;
                caption = "夜の制限の時間帯 " + GateRules.formatMin(w[0]) + "〜" + GateRules.formatMin(w[1]);
                break;
            }
            case BAND_BEDTIME: {
                long[] anchor = bedtimeAnchor(ds);
                if (anchor == null) {
                    root.addView(SleepUi.tv(this, "この日の就寝時刻が分かりません", 14, false, SleepUi.MUTED));
                    return;
                }
                to = anchor[0];
                from = to - 3600_000L;
                caption = (anchor[1] == 1 ? "就寝 " : "就寝（推定） ") + SleepUi.formatTimeOfDay(to) + " の1時間前から";
                break;
            }
            default: { // custom
                SharedPreferences p = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
                int cs = p.getInt("band_start", 22 * 60);
                int ce = p.getInt("band_end", 24 * 60);
                from = ds + (long) cs * 60_000L;
                to = ds + (long) ce * 60_000L;
                if (to <= from) to += 24L * 3600_000L;
                caption = "カスタム " + GateRules.formatMin(cs) + "〜" + GateRules.formatMin(ce);
                Button pick = SleepUi.button(this, "カスタム帯を変更");
                pick.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        pickCustomBand();
                    }
                });
                root.addView(pick);
                break;
            }
        }
        root.addView(SleepUi.tv(this, caption, 13, false, SleepUi.MUTED));
        List<UsageData.AppAgg> aggs = UsageData.aggregate(UsageData.inRange(sessions, from, to));
        Collections.sort(aggs, new Comparator<UsageData.AppAgg>() {
            @Override
            public int compare(UsageData.AppAgg a, UsageData.AppAgg b) {
                return Long.compare(b.totalMs, a.totalMs);
            }
        });
        if (aggs.isEmpty()) {
            root.addView(SleepUi.tv(this, "この時間帯の使用はありません", 14, false, SleepUi.MUTED));
            return;
        }
        int shown = 0;
        for (final UsageData.AppAgg a : aggs) {
            if (shown++ >= 10) break;
            TextView r = SleepUi.tv(this, SleepUi.appLabel(this, a.pkg) + "　"
                    + SleepUi.formatDuration(a.totalMs) + "　起動" + a.launches + "回", 14, false);
            r.setPadding(0, SleepUi.dp(this, 6), 0, SleepUi.dp(this, 6));
            r.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showRestrictionActions(a.pkg);
                }
            });
            root.addView(r);
        }
    }

    /** [startMin, endMin] of the first night-restriction window (read-only). */
    private int[] nightWindow() {
        try {
            SharedPreferences f = getSharedPreferences("focus", MODE_PRIVATE);
            String raw = f.getString("nightWindows", null);
            if (raw != null) {
                JSONArray arr = new JSONArray(raw);
                if (arr.length() > 0) {
                    JSONObject o = arr.getJSONObject(0);
                    return new int[]{o.getInt("s"), o.getInt("e")};
                }
            }
            return new int[]{f.getInt("nightStart", 1410), f.getInt("nightEnd", 390)};
        } catch (Throwable ignored) {
            return new int[]{1410, 390};
        }
    }

    /**
     * Bedtime anchor for the night of the given evening day:
     * [anchorMs, 1] from Health Connect, [anchorMs, 0] estimated from the
     * last foreground session of the night, or null.
     */
    private long[] bedtimeAnchor(long eveningDayStart) {
        SleepData.Night night = SleepData.nightOfEvening(this, eveningDayStart);
        if (night != null) return new long[]{night.startMs, 1};
        // Estimate: last session end between 21:00 that evening and 06:00 next morning.
        List<UsageData.Session> win = UsageData.inRange(sessions,
                eveningDayStart + 21L * 3600_000L, eveningDayStart + 30L * 3600_000L);
        long best = -1;
        for (UsageData.Session s : win) if (s.endMs > best) best = s.endMs;
        if (best > 0) return new long[]{best, 0};
        return null;
    }

    private void pickCustomBand() {
        final SharedPreferences p = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        final int cs = p.getInt("band_start", 22 * 60);
        new TimePickerDialog(this, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                final int start = hourOfDay * 60 + minute;
                int ce = p.getInt("band_end", 24 * 60);
                new TimePickerDialog(UsageAnalysisActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view2, int h2, int m2) {
                        int end = h2 * 60 + m2;
                        if (end == 0) end = 24 * 60;
                        p.edit().putInt("band_start", start).putInt("band_end", end).apply();
                        rebuild();
                    }
                }, ce >= 1440 ? 0 : ce / 60, ce >= 1440 ? 0 : ce % 60, true).show();
            }
        }, cs / 60, cs % 60, true).show();
    }

    // --------------------------------------------------------- weekly review

    private void sectionWeeklyReview() {
        root.addView(SleepUi.divider(this));
        root.addView(SleepUi.tv(this, "週次振り返り（0時以降の使用 × 就寝時刻）", 18, true));
        long todayStart = UsageData.dayStartMs(System.currentTimeMillis());
        for (int i = 1; i <= 7; i++) {
            long evening = todayStart - (long) i * 24 * 3600_000L;
            long[] anchor = bedtimeAnchor(evening);
            java.util.Calendar c = java.util.Calendar.getInstance();
            c.setTimeInMillis(evening);
            String dateLabel = (c.get(java.util.Calendar.MONTH) + 1) + "/"
                    + c.get(java.util.Calendar.DAY_OF_MONTH);
            if (anchor == null) {
                root.addView(SleepUi.tv(this, dateLabel + "の夜　就寝 —", 14, false, SleepUi.MUTED));
                continue;
            }
            long midnight = evening + 24L * 3600_000L;
            long postMs = 0;
            for (UsageData.AppAgg a : UsageData.aggregate(UsageData.inRange(sessions, midnight, anchor[0]))) {
                postMs += a.totalMs;
            }
            String bed = SleepUi.formatTimeOfDay(anchor[0]) + (anchor[1] == 1 ? "" : "（推定）");
            root.addView(SleepUi.tv(this, dateLabel + "の夜　就寝 " + bed
                    + "　0時以降の使用 " + SleepUi.formatDuration(postMs), 14, false));
        }
    }

    // ------------------------------------------------- restriction shortcuts

    private void showRestrictionActions(final String pkg) {
        final String label = SleepUi.appLabel(this, pkg);
        final boolean allowedNow = FocusPrefs.isAllowedAtNight(this, pkg);
        final Integer cap = FocusPrefs.getCap(this, pkg);
        List<String> items = new ArrayList<>();
        items.add(allowedNow ? "夜間制限の対象にする" : "夜間制限でも使えるようにする");
        items.add(cap == null ? "アプリ別上限を設定…" : "アプリ別上限を変更…（現在 " + cap + "分）");
        if (cap != null) items.add("アプリ別上限を解除");
        items.add("前提行動の制限に追加…");
        new AlertDialog.Builder(this)
                .setTitle(label)
                .setItems(items.toArray(new String[0]), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            FocusPrefs.setAllowedAtNight(UsageAnalysisActivity.this, pkg, !allowedNow);
                            Toast.makeText(UsageAnalysisActivity.this,
                                    allowedNow ? "夜間制限の対象にしました" : "夜間制限でも使えるようにしました",
                                    Toast.LENGTH_SHORT).show();
                            rebuild();
                        } else if (which == 1) {
                            askCapMinutes(pkg, cap);
                        } else if (which == 2 && cap != null) {
                            FocusPrefs.setCap(UsageAnalysisActivity.this, pkg, null);
                            Toast.makeText(UsageAnalysisActivity.this, "上限を解除しました",
                                    Toast.LENGTH_SHORT).show();
                            rebuild();
                        } else {
                            askGateRule(pkg);
                        }
                    }
                })
                .show();
    }

    private void askCapMinutes(final String pkg, Integer current) {
        final EditText in = new EditText(this);
        in.setInputType(InputType.TYPE_CLASS_NUMBER);
        in.setHint("1日の上限（分）");
        if (current != null) in.setText(String.valueOf(current));
        new AlertDialog.Builder(this)
                .setTitle(SleepUi.appLabel(this, pkg) + " の上限")
                .setView(in)
                .setPositiveButton("設定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        try {
                            int min = Integer.parseInt(in.getText().toString().trim());
                            if (min > 0) {
                                FocusPrefs.setCap(UsageAnalysisActivity.this, pkg, min);
                                Toast.makeText(UsageAnalysisActivity.this,
                                        "1日 " + min + "分の上限を設定しました", Toast.LENGTH_SHORT).show();
                                rebuild();
                            }
                        } catch (NumberFormatException ignored) {
                        }
                    }
                })
                .setNegativeButton("キャンセル", null)
                .show();
    }

    private void askGateRule(final String pkg) {
        final List<GateRules.Rule> rules = GateRules.load(this);
        if (rules.isEmpty()) {
            Toast.makeText(this, "制限ルールがありません。制限の設定で追加してください",
                    Toast.LENGTH_LONG).show();
            return;
        }
        String[] names = new String[rules.size()];
        for (int i = 0; i < rules.size(); i++) names[i] = rules.get(i).title;
        new AlertDialog.Builder(this)
                .setTitle("どの制限に追加しますか")
                .setItems(names, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        GateRules.Rule r = rules.get(which);
                        if (!r.pkgs.contains(pkg)) {
                            r.pkgs.add(pkg);
                            GateRules.save(UsageAnalysisActivity.this, rules);
                        }
                        Toast.makeText(UsageAnalysisActivity.this,
                                "「" + r.title + "」の対象に追加しました", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }
}
