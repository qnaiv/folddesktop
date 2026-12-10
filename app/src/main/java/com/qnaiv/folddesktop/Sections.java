package com.qnaiv.folddesktop;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Sync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010\u0013R\u001a\u0010/\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R,\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u001a0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\n¨\u00066"}, d2 = {"Lcom/qnaiv/folddesktop/Sections;", "", "<init>", "()V", "settingsLauncher", "", "", "getSettingsLauncher", "()Ljava/util/Map;", "setSettingsLauncher", "(Ljava/util/Map;)V", "settingsFocus", "getSettingsFocus", "setSettingsFocus", "settingsUpd", "", "getSettingsUpd", "()J", "setSettingsUpd", "(J)V", "settingsBy", "getSettingsBy", "()Ljava/lang/String;", "setSettingsBy", "(Ljava/lang/String;)V", "sessions", "", "Lcom/qnaiv/folddesktop/FocusSession;", "getSessions", "()Ljava/util/List;", "setSessions", "(Ljava/util/List;)V", "pomo", "Lcom/qnaiv/folddesktop/PomoState;", "getPomo", "()Lcom/qnaiv/folddesktop/PomoState;", "setPomo", "(Lcom/qnaiv/folddesktop/PomoState;)V", "habitRules", "Lorg/json/JSONObject;", "getHabitRules", "()Lorg/json/JSONObject;", "setHabitRules", "(Lorg/json/JSONObject;)V", "habitUpd", "getHabitUpd", "setHabitUpd", "habitBy", "getHabitBy", "setHabitBy", "habitDone", "Lcom/qnaiv/folddesktop/HabitDone;", "getHabitDone", "setHabitDone", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Sections {
    private long habitUpd;
    private long settingsUpd;
    private Map<String, ? extends Object> settingsLauncher = MapsKt.emptyMap();
    private Map<String, ? extends Object> settingsFocus = MapsKt.emptyMap();
    private String settingsBy = "";
    private List<FocusSession> sessions = CollectionsKt.emptyList();
    private PomoState pomo = new PomoState("idle", 0, 0, 0, 0, 0, "", 0);
    private JSONObject habitRules = new JSONObject();
    private String habitBy = "";
    private Map<String, ? extends List<HabitDone>> habitDone = MapsKt.emptyMap();

    public final Map<String, Object> getSettingsLauncher() {
        return this.settingsLauncher;
    }

    public final void setSettingsLauncher(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.settingsLauncher = map;
    }

    public final Map<String, Object> getSettingsFocus() {
        return this.settingsFocus;
    }

    public final void setSettingsFocus(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.settingsFocus = map;
    }

    public final long getSettingsUpd() {
        return this.settingsUpd;
    }

    public final void setSettingsUpd(long j) {
        this.settingsUpd = j;
    }

    public final String getSettingsBy() {
        return this.settingsBy;
    }

    public final void setSettingsBy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.settingsBy = str;
    }

    public final List<FocusSession> getSessions() {
        return this.sessions;
    }

    public final void setSessions(List<FocusSession> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sessions = list;
    }

    public final PomoState getPomo() {
        return this.pomo;
    }

    public final void setPomo(PomoState pomoState) {
        Intrinsics.checkNotNullParameter(pomoState, "<set-?>");
        this.pomo = pomoState;
    }

    public final JSONObject getHabitRules() {
        return this.habitRules;
    }

    public final void setHabitRules(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.habitRules = jSONObject;
    }

    public final long getHabitUpd() {
        return this.habitUpd;
    }

    public final void setHabitUpd(long j) {
        this.habitUpd = j;
    }

    public final String getHabitBy() {
        return this.habitBy;
    }

    public final void setHabitBy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.habitBy = str;
    }

    public final Map<String, List<HabitDone>> getHabitDone() {
        return this.habitDone;
    }

    public final void setHabitDone(Map<String, ? extends List<HabitDone>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.habitDone = map;
    }
}
