package com.qnaiv.folddesktop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Physical QWERTY Direct Keystroke Launcher & 1-Second Obsidian Memo / Sleep Sticky Note.
 * Triggered when typing directly on the Home screen (when enabled in Minimal / E-Ink options).
 */
public class QuickLauncherActivity extends Activity {

    private static final class AppItem implements Comparable<AppItem> {
        final String label;
        final String labelLower;
        final String pkg;

        AppItem(String label, String pkg) {
            this.label = label;
            this.labelLower = label.toLowerCase(Locale.ROOT);
            this.pkg = pkg;
        }

        @Override
        public int compareTo(AppItem o) {
            return this.label.compareToIgnoreCase(o.label);
        }
    }

    private static List<AppItem> cachedApps = null;

    private EditText inputEdit;
    private LinearLayout resultsContainer;
    private TextView modeHintView;
    private final List<AppItem> filteredApps = new ArrayList<>();
    private int selectedIndex = 0;

    /**
     * Hook called from MainActivity.dispatchKeyEvent(KeyEvent).
     * Intercepts printable physical key presses on the Home desktop only when enabled.
     */
    public static boolean handleHomeKeyEvent(Activity act, KeyEvent event) {
        try {
            if (act == null || event == null) return false;
            if (!MinimalOptionsActivity.isQuickLauncherEnabled(act)) return false;
            if (event.getAction() != KeyEvent.ACTION_DOWN) return false;
            if (event.getRepeatCount() > 0) return false;
            if (event.isCtrlPressed() || event.isAltPressed() || event.isMetaPressed()) return false;

            int code = event.getKeyCode();
            if (code == KeyEvent.KEYCODE_BACK
                    || code == KeyEvent.KEYCODE_HOME
                    || code == KeyEvent.KEYCODE_MENU
                    || code == KeyEvent.KEYCODE_VOLUME_UP
                    || code == KeyEvent.KEYCODE_VOLUME_DOWN
                    || code == KeyEvent.KEYCODE_POWER
                    || code == KeyEvent.KEYCODE_ENTER
                    || code == KeyEvent.KEYCODE_DEL
                    || code == KeyEvent.KEYCODE_SPACE
                    || (code >= KeyEvent.KEYCODE_DPAD_UP && code <= KeyEvent.KEYCODE_DPAD_CENTER)) {
                return false;
            }

            int uni = event.getUnicodeChar();
            if (uni <= 32) return false;
            char ch = (char) uni;
            boolean triggerChar = (ch >= 'a' && ch <= 'z')
                    || (ch >= 'A' && ch <= 'Z')
                    || ch == '.' || ch == '!' || ch == '/' || ch == ';';
            if (!triggerChar) return false;

            // Only trigger when on the Home desktop (not inside Settings or Pomodoro screen)
            try {
                Boolean showSettings = (Boolean) act.getClass().getMethod("getShowSettings").invoke(act);
                if (Boolean.TRUE.equals(showSettings)) return false;
                Boolean showFocus = (Boolean) act.getClass().getMethod("getShowFocusSettings").invoke(act);
                if (Boolean.TRUE.equals(showFocus)) return false;
                Class<?> fnCls = Class.forName("com.qnaiv.folddesktop.FocusNav");
                Object fnInst = fnCls.getField("INSTANCE").get(null);
                Boolean pomoOpen = (Boolean) fnCls.getMethod("getPomoOpen").invoke(fnInst);
                if (Boolean.TRUE.equals(pomoOpen)) return false;
            } catch (Throwable ignored) {
            }

            Intent intent = new Intent(act, QuickLauncherActivity.class);
            intent.putExtra("init_char", String.valueOf(ch));
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            act.startActivity(intent);
            act.overridePendingTransition(0, 0);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        int padH = dp(16);
        root.setPadding(padH, dp(16), padH, dp(12));

        // Header
        LinearLayout topRow = new LinearLayout(this);
        topRow.setOrientation(LinearLayout.HORIZONTAL);
        topRow.setGravity(Gravity.CENTER_VERTICAL);
        topRow.setPadding(0, 0, 0, dp(8));

        TextView title = new TextView(this);
        title.setText("QUICK COMMAND / LAUNCHER");
        title.setTextColor(Color.BLACK);
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setLetterSpacing(0.12f);
        topRow.addView(title, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView closeBtn = makeButton("閉じる", false);
        closeBtn.setOnClickListener(v -> closeInstant());
        topRow.addView(closeBtn);
        root.addView(topRow);

        // Search / Command EditText
        inputEdit = new EditText(this);
        inputEdit.setSingleLine(true);
        inputEdit.setTextColor(Color.BLACK);
        inputEdit.setHintTextColor(0xFF777777);
        inputEdit.setHint("アプリ名 / .メモ / !スリープ付箋 / Web検索");
        inputEdit.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        inputEdit.setTypeface(Typeface.DEFAULT_BOLD);
        inputEdit.setPadding(dp(12), dp(10), dp(12), dp(10));
        GradientDrawable inputBg = new GradientDrawable();
        inputBg.setColor(Color.WHITE);
        inputBg.setStroke(dp(2), Color.BLACK);
        inputEdit.setBackground(inputBg);
        root.addView(inputEdit, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // Quick action buttons row
        LinearLayout actionRow = new LinearLayout(this);
        actionRow.setOrientation(LinearLayout.HORIZONTAL);
        actionRow.setPadding(0, dp(8), 0, dp(6));

        TextView memoBtn = makeButton("Obsidianメモ保存", false);
        memoBtn.setOnClickListener(v -> saveCurrentAsObsidianMemo(false));
        LinearLayout.LayoutParams mLp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        mLp.rightMargin = dp(6);
        actionRow.addView(memoBtn, mLp);

        TextView pinBtn = makeButton("スリープ付箋ピン", false);
        pinBtn.setOnClickListener(v -> saveCurrentAsObsidianMemo(true));
        LinearLayout.LayoutParams pLp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        pLp.rightMargin = dp(6);
        actionRow.addView(pinBtn, pLp);

        TextView webBtn = makeButton("Web検索", false);
        webBtn.setOnClickListener(v -> searchWeb(getCleanQuery()));
        actionRow.addView(webBtn, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        root.addView(actionRow);

        modeHintView = new TextView(this);
        modeHintView.setTextColor(0xFF444444);
        modeHintView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        modeHintView.setPadding(0, dp(2), 0, dp(6));
        root.addView(modeHintView);

        View div = new View(this);
        div.setBackgroundColor(Color.BLACK);
        root.addView(div, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(1)));

        // Results ScrollView
        ScrollView scroll = new ScrollView(this);
        resultsContainer = new LinearLayout(this);
        resultsContainer.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(resultsContainer);
        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        // Footer hint
        TextView footer = new TextView(this);
        footer.setText("Enter: 実行  |  .文: Obsidian追記  |  !文: 付箋ピン (!のみで解除)  |  /p: 集中  /n: ニュース");
        footer.setTextColor(0xFF555555);
        footer.setTextSize(TypedValue.COMPLEX_UNIT_SP, 9.5f);
        footer.setPadding(0, dp(6), 0, 0);
        root.addView(footer);

        setContentView(root);

        ensureAppsLoaded();

        inputEdit.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                MinimalEinkHelper.pulseFastThenRestore(QuickLauncherActivity.this, 900L);
                selectedIndex = 0;
                updateResults(s != null ? s.toString() : "");
            }
        });

        inputEdit.setOnKeyListener((v, keyCode, event) -> {
            if (event.getAction() != KeyEvent.ACTION_DOWN) return false;
            if (keyCode == KeyEvent.KEYCODE_ESCAPE) {
                closeInstant();
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_DPAD_DOWN) {
                if (!filteredApps.isEmpty()) {
                    selectedIndex = (selectedIndex + 1) % filteredApps.size();
                    renderFilteredList();
                }
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_DPAD_UP) {
                if (!filteredApps.isEmpty()) {
                    selectedIndex = (selectedIndex - 1 + filteredApps.size()) % filteredApps.size();
                    renderFilteredList();
                }
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_ENTER || keyCode == KeyEvent.KEYCODE_NUMPAD_ENTER) {
                executePrimaryAction();
                return true;
            }
            return false;
        });

        applyInitialIntent(getIntent());
    }

    @Override
    protected void onResume() {
        super.onResume();
        MinimalEinkHelper.pulseFastThenRestore(this, 1000L);
    }

    @Override
    protected void onPause() {
        MinimalEinkHelper.setSlowModeNow(this);
        super.onPause();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        applyInitialIntent(intent);
    }

    private void applyInitialIntent(Intent intent) {
        String init = intent != null ? intent.getStringExtra("init_char") : "";
        if (init == null) init = "";
        inputEdit.setText(init);
        inputEdit.requestFocus();
        inputEdit.setSelection(init.length());
        updateResults(init);
    }

    private void ensureAppsLoaded() {
        if (cachedApps != null && !cachedApps.isEmpty()) return;
        List<AppItem> list = new ArrayList<>();
        try {
            PackageManager pm = getPackageManager();
            Intent main = new Intent(Intent.ACTION_MAIN);
            main.addCategory(Intent.CATEGORY_LAUNCHER);
            List<ResolveInfo> infos = pm.queryIntentActivities(main, 0);
            String myPkg = getPackageName();
            for (ResolveInfo ri : infos) {
                if (ri.activityInfo == null) continue;
                String pkg = ri.activityInfo.packageName;
                if (myPkg.equals(pkg)) continue;
                CharSequence lbl = ri.loadLabel(pm);
                String name = (lbl != null && lbl.length() > 0) ? lbl.toString() : pkg;
                list.add(new AppItem(name, pkg));
            }
            Collections.sort(list);
        } catch (Throwable ignored) {
        }
        cachedApps = list;
    }

    private void updateResults(String raw) {
        String q = raw.trim();
        filteredApps.clear();

        if (q.startsWith(".") || q.startsWith(";") || q.startsWith("/m ")) {
            modeHintView.setText("Obsidian 1秒メモモード — Enterで保存");
            resultsContainer.removeAllViews();
            return;
        }
        if (q.startsWith("!")) {
            String body = q.substring(1).trim();
            modeHintView.setText(body.isEmpty()
                    ? "スリープ付箋クリア — Enterで現在の付箋を消去"
                    : "スリープ付箋ピン＋Obsidian保存 — Enterで確定");
            resultsContainer.removeAllViews();
            return;
        }
        if (q.equalsIgnoreCase("/p")) {
            modeHintView.setText("コマンド: 集中（ポモドーロ）タブを開く — Enterで実行");
            resultsContainer.removeAllViews();
            return;
        }
        if (q.equalsIgnoreCase("/n")) {
            modeHintView.setText("コマンド: ニュースタブを開く — Enterで実行");
            resultsContainer.removeAllViews();
            return;
        }
        if (q.equalsIgnoreCase("/s")) {
            modeHintView.setText("コマンド: 予定タブを開く — Enterで実行");
            resultsContainer.removeAllViews();
            return;
        }

        String ql = q.toLowerCase(Locale.ROOT);
        List<AppItem> starts = new ArrayList<>();
        List<AppItem> contains = new ArrayList<>();
        if (cachedApps != null) {
            for (AppItem item : cachedApps) {
                if (ql.isEmpty()) {
                    starts.add(item);
                } else if (item.labelLower.startsWith(ql) || item.pkg.toLowerCase(Locale.ROOT).contains("." + ql)) {
                    starts.add(item);
                } else if (item.labelLower.contains(ql) || item.pkg.toLowerCase(Locale.ROOT).contains(ql)) {
                    contains.add(item);
                }
            }
        }
        filteredApps.addAll(starts);
        filteredApps.addAll(contains);

        if (filteredApps.isEmpty() && !ql.isEmpty()) {
            modeHintView.setText("該当アプリなし — Enterで「" + q + "」をEinkBro/ブラウザ検索");
        } else {
            modeHintView.setText("候補 " + filteredApps.size() + "件（↑↓で選択 / Enterで起動）");
        }
        renderFilteredList();
    }

    private void renderFilteredList() {
        resultsContainer.removeAllViews();
        int max = Math.min(filteredApps.size(), 14);
        for (int i = 0; i < max; i++) {
            final AppItem item = filteredApps.get(i);
            boolean sel = (i == selectedIndex);

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(10), dp(9), dp(10), dp(9));
            row.setBackgroundColor(sel ? Color.BLACK : Color.WHITE);
            row.setOnClickListener(v -> launchApp(item.pkg));

            TextView nameTv = new TextView(this);
            nameTv.setText(item.label);
            nameTv.setTextColor(sel ? Color.WHITE : Color.BLACK);
            nameTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
            nameTv.setTypeface(sel ? Typeface.DEFAULT_BOLD : Typeface.create("sans-serif-medium", Typeface.NORMAL));
            row.addView(nameTv, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            if (sel) {
                TextView enterTag = new TextView(this);
                enterTag.setText("ENTER ↵");
                enterTag.setTextColor(Color.WHITE);
                enterTag.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
                enterTag.setTypeface(Typeface.DEFAULT_BOLD);
                row.addView(enterTag);
            }

            resultsContainer.addView(row);
            View div = new View(this);
            div.setBackgroundColor(0xFFE5E5E5);
            resultsContainer.addView(div, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1));
        }
    }

    private void executePrimaryAction() {
        String raw = inputEdit.getText() != null ? inputEdit.getText().toString().trim() : "";
        if (raw.isEmpty()) {
            closeInstant();
            return;
        }
        if (raw.equalsIgnoreCase("/p")) {
            Eink2NavHelper.navigateTo(this, "集中");
            return;
        }
        if (raw.equalsIgnoreCase("/n")) {
            Eink2NavHelper.navigateTo(this, "ニュース");
            return;
        }
        if (raw.equalsIgnoreCase("/s")) {
            Eink2NavHelper.navigateTo(this, "予定");
            return;
        }
        if (raw.startsWith("!")) {
            saveCurrentAsObsidianMemo(true);
            return;
        }
        if (raw.startsWith(".") || raw.startsWith(";") || raw.startsWith("/m ")) {
            saveCurrentAsObsidianMemo(false);
            return;
        }
        if (!filteredApps.isEmpty() && selectedIndex >= 0 && selectedIndex < filteredApps.size()) {
            launchApp(filteredApps.get(selectedIndex).pkg);
            return;
        }
        searchWeb(raw);
    }

    private String getCleanQuery() {
        String raw = inputEdit.getText() != null ? inputEdit.getText().toString().trim() : "";
        if (raw.startsWith("/m ")) return raw.substring(3).trim();
        if (raw.startsWith(".") || raw.startsWith(";") || raw.startsWith("!")) {
            return raw.substring(1).trim();
        }
        return raw;
    }

    private void saveCurrentAsObsidianMemo(boolean alsoPinToSleep) {
        String raw = inputEdit.getText() != null ? inputEdit.getText().toString().trim() : "";
        String body = getCleanQuery();

        if (alsoPinToSleep && raw.equals("!")) {
            MinimalOptionsActivity.setPinnedMemo(this, "");
            Toast.makeText(this, "スリープ付箋をクリアしました", Toast.LENGTH_SHORT).show();
            closeInstant();
            return;
        }
        if (body.isEmpty()) {
            Toast.makeText(this, "メモ内容を入力してください", Toast.LENGTH_SHORT).show();
            return;
        }

        if (alsoPinToSleep) {
            MinimalOptionsActivity.setPinnedMemo(this, body);
        }

        boolean writtenToVault = appendToObsidianVaultFolder(this, body);
        if (writtenToVault) {
            Toast.makeText(this, alsoPinToSleep
                    ? "Obsidian追記 ＆ スリープ付箋にピン留めしました"
                    : "Obsidian Daily Note に追記しました", Toast.LENGTH_SHORT).show();
            closeInstant();
        } else if (alsoPinToSleep) {
            Toast.makeText(this, "スリープ付箋にピン留めしました（Obsidianフォルダ未設定）", Toast.LENGTH_SHORT).show();
            closeInstant();
        } else {
            // Fallback to obsidian:// URI if user hasn't picked a Vault folder yet
            try {
                String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                String time = new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
                String line = "\n- " + time + " " + body;
                Uri uri = Uri.parse("obsidian://new?name=" + Uri.encode(today)
                        + "&content=" + Uri.encode(line) + "&append=true");
                Intent i = new Intent(Intent.ACTION_VIEW, uri);
                startActivity(i);
                closeInstant();
            } catch (Throwable t) {
                MinimalOptionsActivity.setPinnedMemo(this, body);
                Toast.makeText(this, "付箋に保存しました（設定→Minimal/E-InkでObsidianフォルダを選択すると直接追記できます）", Toast.LENGTH_LONG).show();
                closeInstant();
            }
        }
    }

    /** Appends "- HH:mm <memo>" directly into YYYY-MM-DD.md inside the user-selected SAF folder. */
    public static boolean appendToObsidianVaultFolder(Context ctx, String memo) {
        String treeUriStr = MinimalOptionsActivity.getObsidianTreeUri(ctx);
        if (treeUriStr == null || treeUriStr.isEmpty()) return false;
        try {
            Uri treeUri = Uri.parse(treeUriStr);
            String treeDocId = DocumentsContract.getTreeDocumentId(treeUri);
            Uri parentDocUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, treeDocId);

            String fileName = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()) + ".md";
            String timeStr = new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
            String lineToAppend = "- " + timeStr + " " + memo + "\n";

            // Look for existing YYYY-MM-DD.md
            Uri targetFileUri = null;
            Uri childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, treeDocId);
            try (android.database.Cursor c = ctx.getContentResolver().query(
                    childrenUri,
                    new String[]{DocumentsContract.Document.COLUMN_DOCUMENT_ID, DocumentsContract.Document.COLUMN_DISPLAY_NAME},
                    null, null, null)) {
                if (c != null) {
                    while (c.moveToNext()) {
                        String id = c.getString(0);
                        String name = c.getString(1);
                        if (fileName.equalsIgnoreCase(name)) {
                            targetFileUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, id);
                            break;
                        }
                    }
                }
            }

            String existingContent = "";
            if (targetFileUri == null) {
                targetFileUri = DocumentsContract.createDocument(
                        ctx.getContentResolver(), parentDocUri, "text/markdown", fileName);
            } else {
                try (InputStream is = ctx.getContentResolver().openInputStream(targetFileUri)) {
                    if (is != null) {
                        ByteArrayOutputStream bos = new ByteArrayOutputStream();
                        byte[] buf = new byte[4096];
                        int n;
                        while ((n = is.read(buf)) != -1) bos.write(buf, 0, n);
                        existingContent = new String(bos.toByteArray(), StandardCharsets.UTF_8);
                    }
                } catch (Throwable ignored) {
                }
            }

            if (targetFileUri == null) return false;
            StringBuilder updated = new StringBuilder(existingContent);
            if (updated.length() > 0 && updated.charAt(updated.length() - 1) != '\n') {
                updated.append('\n');
            }
            updated.append(lineToAppend);

            try (OutputStream os = ctx.getContentResolver().openOutputStream(targetFileUri, "wt")) {
                if (os == null) return false;
                os.write(updated.toString().getBytes(StandardCharsets.UTF_8));
                os.flush();
            }
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void launchApp(String pkg) {
        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage(pkg);
            if (launch != null) {
                startActivity(launch);
                closeInstant();
            }
        } catch (Throwable ignored) {
        }
    }

    private void searchWeb(String query) {
        if (TextUtils.isEmpty(query)) return;
        try {
            Uri uri = query.startsWith("http://") || query.startsWith("https://")
                    ? Uri.parse(query)
                    : Uri.parse("https://duckduckgo.com/?q=" + Uri.encode(query));
            Intent view = new Intent(Intent.ACTION_VIEW, uri);
            if (isPackageInstalled("info.plateaukao.einkbro")) {
                view.setPackage("info.plateaukao.einkbro");
            }
            startActivity(view);
            closeInstant();
        } catch (Throwable ignored) {
        }
    }

    private boolean isPackageInstalled(String pkg) {
        try {
            getPackageManager().getPackageInfo(pkg, 0);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void closeInstant() {
        finish();
        overridePendingTransition(0, 0);
    }

    private TextView makeButton(String label, boolean solid) {
        TextView tv = new TextView(this);
        tv.setText(label);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(dp(10), dp(6), dp(10), dp(6));
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(4));
        if (solid) {
            bg.setColor(Color.BLACK);
            tv.setTextColor(Color.WHITE);
        } else {
            bg.setColor(Color.WHITE);
            bg.setStroke(dp(1) + 1, Color.BLACK);
            tv.setTextColor(Color.BLACK);
        }
        tv.setBackground(bg);
        return tv;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
