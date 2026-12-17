package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Full-screen gate shown instead of a blocked app while a restriction rule
 * (前提行動の制限) is unreleased. Plain, factual wording: this is a
 * restriction, not a habit achievement, so nothing here celebrates or
 * records anything into the habit system / grass graph.
 */
public class GateBlockActivity extends Activity {

    private long ruleId = -1;
    private long windowStart = -1;
    private String pkg = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent in = getIntent();
        if (in != null) {
            ruleId = in.getLongExtra("ruleId", -1);
            windowStart = in.getLongExtra("windowStart", -1);
            String p = in.getStringExtra("pkg");
            if (p != null) pkg = p;
        }
        GateRules.Rule rule = GateRules.findById(this, ruleId);
        buildUi(rule);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            ruleId = intent.getLongExtra("ruleId", ruleId);
            windowStart = intent.getLongExtra("windowStart", windowStart);
            String p = intent.getStringExtra("pkg");
            if (p != null) pkg = p;
        }
        buildUi(GateRules.findById(this, ruleId));
    }

    private void buildUi(final GateRules.Rule rule) {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(SleepUi.BG);
        int pad = SleepUi.dp(this, 28);
        root.setPadding(pad, pad, pad, pad);
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        if (rule == null) {
            TextView t = SleepUi.tv(this, "このアプリは現在制限されています", 18, true);
            t.setGravity(Gravity.CENTER);
            root.addView(t);
            setContentView(root);
            return;
        }

        TextView title = SleepUi.tv(this, rule.title, 26, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        String appName = pkg.isEmpty() ? "このアプリ" : SleepUi.appLabel(this, pkg);
        TextView body = SleepUi.tv(this,
                GateRules.formatMin(GateRules.effectiveStartMin(rule, System.currentTimeMillis()))
                        + "から" + GateRules.formatMin(rule.endMin) + "までは、"
                        + "「" + rule.actionLabel + "」まで " + appName + " は使えません。",
                16, false, SleepUi.MUTED);
        body.setGravity(Gravity.CENTER);
        SleepUi.padTop(body, this, 16);
        root.addView(body);

        Button done = SleepUi.button(this, rule.actionLabel);
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        blp.topMargin = SleepUi.dp(this, 32);
        done.setLayoutParams(blp);
        done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                long ws = windowStart;
                if (ws < 0) ws = GateRules.activeWindowStart(rule, System.currentTimeMillis());
                if (ws >= 0) GateRules.markReleased(GateBlockActivity.this, rule.id, ws);
                finish();
            }
        });
        root.addView(done);

        TextView settings = SleepUi.tv(this, "制限の設定を開く", 14, false, SleepUi.ACCENT);
        settings.setGravity(Gravity.CENTER);
        SleepUi.padTop(settings, this, 24);
        settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(GateBlockActivity.this, FocusHabitActivity.class);
                i.putExtra(FocusHabitActivity.EXTRA_PAGE, FocusHabitActivity.PAGE_RESTRICT);
                startActivity(i);
            }
        });
        root.addView(settings);

        setContentView(root);
    }

    @Override
    public void onBackPressed() {
        // Do not reveal the blocked app behind us; go to the home screen
        // (FoldDesktop itself is the HOME app, so this lands on its home).
        try {
            Intent home = new Intent(Intent.ACTION_MAIN);
            home.addCategory(Intent.CATEGORY_HOME);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(home);
        } catch (Throwable ignored) {
        }
        finish();
    }
}
