package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Habit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001gB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0016\u0010 \u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001aJ\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0005J\u0018\u0010$\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0005J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010'\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020&0\u0019H\u0002J\u0016\u0010(\u001a\u00020&2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020&J\u0016\u0010*\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0005J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0,2\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010-\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0,J\u001a\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012002\u0006\u0010\r\u001a\u00020\u000eJ%\u00101\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u00104J\u0016\u00105\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0005J$\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u0001072\u0006\u0010)\u001a\u00020&2\u0006\u00108\u001a\u00020\u0007J\u0018\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u0007J\u0018\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u0007J \u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020:2\u0006\u00108\u001a\u00020\u0007J\"\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u0019002\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u0005J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010D\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005J \u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020=070\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010H\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050,2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u0005J\u0016\u0010J\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u0005J\u001a\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t002\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t002\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u0005H\u0002J\u0016\u0010O\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0005J\u001e\u0010P\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0007J\u000e\u0010Q\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010R\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0007J\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020:J(\u0010T\u001a\u0004\u0018\u00010=2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020:2\u0006\u0010E\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0007J\u000e\u0010^\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010_\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010b\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dJ \u0010d\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u0019002\u0006\u0010\r\u001a\u00020\u000eJ(\u0010e\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0018\u0010f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001900R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R+\u0010V\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u000e\u0010]\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/qnaiv/folddesktop/HabitStore;", "", "<init>", "()V", "PREFS", "", "GRACE_MS", "", "KEEP_DAYS", "", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "newId", "gateEnabled", "", "setGateEnabled", "", DebugKt.DEBUG_PROPERTY_VALUE_ON, "cardHintDone", "setCardHintDone", "exercises", "", "Lcom/qnaiv/folddesktop/Exercise;", "legacyText", "o", "Lorg/json/JSONObject;", "saveExercises", "list", "upsertExercise", "ex", "deleteExercise", "id", "exercise", "rules", "Lcom/qnaiv/folddesktop/HabitRule;", "saveRules", "upsertRule", "rule", "deleteRule", "targetCats", "", "setTargetCats", "cats", "appOverrides", "", "setAppOverride", "pkg", "v", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;)V", "isTargetApp", "ruleWindow", "Lkotlin/Pair;", "now", "activeBand", "Lcom/qnaiv/folddesktop/HabitBand;", "nextBand", "bandPass", "Lcom/qnaiv/folddesktop/HabitDone;", "band", "doneMap", "allDone", "doneOn", "date", "doneToday", "recordDone", "exerciseId", "via", "doneRecords", "removeDone", "doneDates", "streakDays", "doneCountsByDate", "habitStageByDate", "escapesOn", "Lcom/qnaiv/folddesktop/HabitStore$Escape;", "recordEscape", "escapeUntil", "escapesToday", "shouldGate", "bandExercises", "bandDoneFor", "<set-?>", "homeFaceState", "getHomeFaceState", "()Ljava/lang/String;", "setHomeFaceState", "(Ljava/lang/String;)V", "homeFaceState$delegate", "Landroidx/compose/runtime/MutableState;", "homeFaceLoaded", "homeFace", "setHomeFace", "face", "reloadHomeFace", "exportRuleState", "importRuleState", "doneSnapshot", "saveDoneMap", "map", "Escape", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HabitStore {
    private static final long GRACE_MS = 3600000;
    private static final int KEEP_DAYS = 120;
    private static final String PREFS = "habit";
    private static boolean homeFaceLoaded;
    public static final HabitStore INSTANCE = new HabitStore();

    /* JADX INFO: renamed from: homeFaceState$delegate, reason: from kotlin metadata */
    private static final MutableState homeFaceState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(HomeBlocks.FOCUS, null, 2, null);
    public static final int $stable = 8;

    private HabitStore() {
    }

    private final SharedPreferences sp(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }

    private final String newId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.take(string, 12);
    }

    public final boolean gateEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("gateOn", false);
    }

    public final void setGateEnabled(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean("gateOn", on).apply();
    }

    public final boolean cardHintDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("habitCardHintDone", false);
    }

    public final void setCardHintDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean("habitCardHintDone", true).apply();
    }

    public final List<Exercise> exercises(Context context) {
        List<Exercise> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("exercises", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        boolean legacy = false;
        try {
            JSONArray arr = new JSONArray(raw);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(item$iv$iv);
                if (o.has("type")) {
                    legacy = true;
                }
                String string2 = o.getString("id");
                JSONArray arr2 = arr;
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                HabitStore habitStore = INSTANCE;
                Intrinsics.checkNotNull(o);
                destination$iv$iv.add(new Exercise(string2, habitStore.legacyText(o)));
                arr = arr2;
            }
            listEmptyList = (List) destination$iv$iv;
        } catch (Throwable th) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (legacy) {
            saveExercises(context, listEmptyList);
        }
        return listEmptyList;
    }

    private final String legacyText(JSONObject o) throws JSONException {
        String name = o.getString(HintConstants.AUTOFILL_HINT_NAME);
        if (!o.has("type")) {
            Intrinsics.checkNotNull(name);
            return name;
        }
        int target = o.optInt("target", 0);
        if (target <= 0) {
            Intrinsics.checkNotNull(name);
            return name;
        }
        if (!Intrinsics.areEqual(o.getString("type"), "walk")) {
            return name + " " + target + "回";
        }
        if (Intrinsics.areEqual(o.optString("unit", "min"), "km")) {
            return name + " " + target + "km";
        }
        return name + " " + target + "分";
    }

    private final void saveExercises(Context context, List<Exercise> list) {
        JSONArray arr = new JSONArray();
        List<Exercise> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            Exercise it = (Exercise) element$iv;
            arr.put(new JSONObject().put("id", it.getId()).put(HintConstants.AUTOFILL_HINT_NAME, it.getName()));
        }
        sp(context).edit().putString("exercises", arr.toString()).apply();
    }

    public final Exercise upsertExercise(Context context, Exercise ex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ex, "ex");
        Exercise withId = StringsKt.isBlank(ex.getId()) ? Exercise.copy$default(ex, newId(), null, 2, null) : ex;
        List<Exercise> mutableList = CollectionsKt.toMutableList((Collection) exercises(context));
        int index$iv = 0;
        Iterator<Exercise> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                Exercise it2 = (Exercise) item$iv;
                if (Intrinsics.areEqual(it2.getId(), withId.getId())) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        if (idx >= 0) {
            mutableList.set(idx, withId);
        } else {
            mutableList.add(withId);
        }
        saveExercises(context, mutableList);
        return withId;
    }

    public final void deleteExercise(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filter$iv = exercises(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Exercise it = (Exercise) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        saveExercises(context, (List) destination$iv$iv);
        Iterable $this$filter$iv2 = rules(context);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            HabitRule it2 = (HabitRule) element$iv$iv2;
            if (!Intrinsics.areEqual(it2.getExerciseId(), id)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        saveRules(context, (List) destination$iv$iv2);
    }

    public final Exercise exercise(Context context, String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = exercises(context);
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Exercise it2 = (Exercise) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (Exercise) element$iv;
            }
        }
        element$iv = null;
        return (Exercise) element$iv;
    }

    public final List<HabitRule> rules(Context context) {
        String str = "getString(...)";
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("rules", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray arr = new JSONArray(raw);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = arr.getJSONObject(item$iv$iv);
                String string2 = o.getString("id");
                Intrinsics.checkNotNullExpressionValue(string2, str);
                String raw2 = raw;
                try {
                    String string3 = o.getString("ex");
                    Intrinsics.checkNotNullExpressionValue(string3, str);
                    destination$iv$iv.add(new HabitRule(string2, string3, o.getInt("s"), o.getInt("e")));
                    raw = raw2;
                    str = str;
                } catch (Throwable th) {
                    return CollectionsKt.emptyList();
                }
            }
            return (List) destination$iv$iv;
        } catch (Throwable th2) {
        }
    }

    private final void saveRules(Context context, List<HabitRule> list) {
        JSONArray arr = new JSONArray();
        List<HabitRule> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            HabitRule it = (HabitRule) element$iv;
            arr.put(new JSONObject().put("id", it.getId()).put("ex", it.getExerciseId()).put("s", it.getStartMin()).put("e", it.getEndMin()));
        }
        sp(context).edit().putString("rules", arr.toString()).apply();
    }

    public final HabitRule upsertRule(Context context, HabitRule rule) {
        HabitRule withId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (StringsKt.isBlank(rule.getId())) {
            withId = HabitRule.copy$default(rule, newId(), null, 0, 0, 14, null);
        } else {
            withId = rule;
        }
        List<HabitRule> mutableList = CollectionsKt.toMutableList((Collection) rules(context));
        int index$iv = 0;
        Iterator<HabitRule> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                HabitRule it2 = (HabitRule) item$iv;
                if (Intrinsics.areEqual(it2.getId(), withId.getId())) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        if (idx >= 0) {
            mutableList.set(idx, withId);
        } else {
            mutableList.add(withId);
        }
        saveRules(context, mutableList);
        return withId;
    }

    public final void deleteRule(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filter$iv = rules(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            HabitRule it = (HabitRule) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        saveRules(context, (List) destination$iv$iv);
    }

    public final Set<Integer> targetCats(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String raw = sp(context).getString("targetCats", null);
        if (raw == null) {
            return SetsKt.setOf((Object[]) new Integer[]{0, 2, 4});
        }
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(it);
            if (intOrNull != null) {
                destination$iv$iv.add(intOrNull);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public final void setTargetCats(Context context, Set<Integer> cats) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cats, "cats");
        sp(context).edit().putString("targetCats", CollectionsKt.joinToString$default(cats, ",", null, null, 0, null, null, 62, null)).apply();
    }

    public final Map<String, Boolean> appOverrides(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString("appOverride", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return MapsKt.emptyMap();
        }
        try {
            JSONObject o = new JSONObject(raw);
            Map out = new LinkedHashMap();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                out.put(k, Boolean.valueOf(Intrinsics.areEqual(o.getString(k), "in")));
            }
            return out;
        } catch (Throwable th) {
            return MapsKt.emptyMap();
        }
    }

    public final void setAppOverride(Context context, String pkg, Boolean v) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Map m = MapsKt.toMutableMap(appOverrides(context));
        if (v == null) {
            m.remove(pkg);
        } else {
            m.put(pkg, v);
        }
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : m.entrySet()) {
            String k = (String) element$iv.getKey();
            boolean on = ((Boolean) element$iv.getValue()).booleanValue();
            o.put(k, on ? "in" : "out");
        }
        sp(context).edit().putString("appOverride", o.toString()).apply();
    }

    public final boolean isTargetApp(Context context, String pkg) {
        int declared;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (Intrinsics.areEqual(pkg, context.getPackageName()) || FocusKt.focusSettingsPkgs(context).contains(pkg)) {
            return false;
        }
        Boolean bool = appOverrides(context).get(pkg);
        if (bool != null) {
            boolean it = bool.booleanValue();
            return it;
        }
        try {
            declared = context.getPackageManager().getApplicationInfo(pkg, 0).category;
        } catch (Throwable th) {
            declared = -1;
        }
        int resolved = CategoryResolver.INSTANCE.resolve(context, pkg, declared, FocusStore.INSTANCE.catOverrides(context));
        switch (resolved) {
            case -3:
            case -1:
                return false;
            case -2:
            default:
                return targetCats(context).contains(Integer.valueOf(resolved));
        }
    }

    public final Pair<Long, Long> ruleWindow(HabitRule rule, long now) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (rule.getStartMin() == rule.getEndMin()) {
            return null;
        }
        Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{0, -1}).iterator();
        while (it.hasNext()) {
            int dayOff = ((Number) it.next()).intValue();
            long start = NowHomeKt.dayStartMs(dayOff) + (((long) rule.getStartMin()) * 60000);
            long end = NowHomeKt.dayStartMs(dayOff) + (((long) rule.getEndMin()) * 60000);
            if (end <= start) {
                end += CalendarModelKt.MillisecondsIn24Hours;
            }
            if (start <= now && now < end) {
                return TuplesKt.to(Long.valueOf(start), Long.valueOf(end));
            }
        }
        return null;
    }

    public final HabitBand activeBand(Context context, long now) {
        Intrinsics.checkNotNullParameter(context, "context");
        List active = new ArrayList();
        long start = Long.MAX_VALUE;
        long end = Long.MIN_VALUE;
        for (HabitRule rule : rules(context)) {
            Pair<Long, Long> pairRuleWindow = ruleWindow(rule, now);
            if (pairRuleWindow != null) {
                active.add(rule);
                if (pairRuleWindow.getFirst().longValue() < start) {
                    start = pairRuleWindow.getFirst().longValue();
                }
                if (pairRuleWindow.getSecond().longValue() > end) {
                    end = pairRuleWindow.getSecond().longValue();
                }
            }
        }
        if (active.isEmpty()) {
            return null;
        }
        return new HabitBand(active, start, end);
    }

    public final HabitBand nextBand(Context context, long now) {
        Intrinsics.checkNotNullParameter(context, "context");
        HabitBand best = null;
        Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{0, 1}).iterator();
        while (it.hasNext()) {
            int dayOff = ((Number) it.next()).intValue();
            for (HabitRule rule : rules(context)) {
                long start = NowHomeKt.dayStartMs(dayOff) + (((long) rule.getStartMin()) * 60000);
                long end = NowHomeKt.dayStartMs(dayOff) + (((long) rule.getEndMin()) * 60000);
                if (end <= start) {
                    end += CalendarModelKt.MillisecondsIn24Hours;
                }
                if (start > now) {
                    HabitBand cur = best;
                    if (cur == null || start < cur.getStartMs()) {
                        best = new HabitBand(CollectionsKt.listOf(rule), start, end);
                    } else if (start == cur.getStartMs()) {
                        best = new HabitBand(CollectionsKt.plus((Collection<? extends HabitRule>) cur.getRules(), rule), cur.getStartMs(), Math.max(cur.getEndMs(), end));
                    }
                }
                best = best;
            }
        }
        return best;
    }

    public final HabitDone bandPass(Context context, HabitBand band, long now) {
        List all;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(band, "band");
        List all2 = allDone(context);
        for (HabitRule rule : band.getRules()) {
            Pair<Long, Long> pairRuleWindow = ruleWindow(rule, now);
            if (pairRuleWindow != null) {
                long from = pairRuleWindow.getFirst().longValue() - GRACE_MS;
                List $this$firstOrNull$iv = all2;
                Iterator it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        HabitDone it2 = (HabitDone) element$iv;
                        all = all2;
                        boolean z = false;
                        if (Intrinsics.areEqual(it2.getExerciseId(), rule.getExerciseId())) {
                            long jLongValue = pairRuleWindow.getSecond().longValue();
                            long at = it2.getAt();
                            if (from <= at && at < jLongValue) {
                                z = true;
                            }
                        }
                        if (z) {
                            obj = element$iv;
                            break;
                        }
                        all2 = all;
                    } else {
                        all = all2;
                        obj = null;
                        break;
                    }
                }
                HabitDone hit = (HabitDone) obj;
                if (hit != null) {
                    return hit;
                }
                all2 = all;
            }
        }
        return null;
    }

    private final Map<String, List<HabitDone>> doneMap(Context context) {
        String string = sp(context).getString("done", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return MapsKt.emptyMap();
        }
        try {
            JSONObject o = new JSONObject(raw);
            Map out = new LinkedHashMap();
            Iterator<String> itKeys = o.keys();
            while (itKeys.hasNext()) {
                String date = itKeys.next();
                JSONArray arr = o.getJSONArray(date);
                Iterable $this$map$iv = RangesKt.until(0, arr.length());
                int $i$f$map = 0;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    int item$iv$iv = ((IntIterator) it).nextInt();
                    JSONObject d = arr.getJSONObject(item$iv$iv);
                    JSONObject o2 = o;
                    String raw2 = raw;
                    try {
                        String string2 = d.getString("e");
                        Iterator<String> it2 = itKeys;
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        JSONArray arr2 = arr;
                        long j = d.getLong("at");
                        String strOptString = d.optString("via", "check");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        destination$iv$iv.add(new HabitDone(string2, j, strOptString));
                        o = o2;
                        raw = raw2;
                        itKeys = it2;
                        arr = arr2;
                        $this$map$iv = $this$map$iv;
                        $i$f$map = $i$f$map;
                    } catch (Throwable th) {
                        return MapsKt.emptyMap();
                    }
                }
                JSONObject o3 = o;
                String raw3 = raw;
                Iterator<String> it3 = itKeys;
                out.put(date, (List) destination$iv$iv);
                o = o3;
                raw = raw3;
                itKeys = it3;
            }
            return out;
        } catch (Throwable th2) {
        }
    }

    public final List<HabitDone> allDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$sortedBy$iv = CollectionsKt.flatten(doneMap(context).values());
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.HabitStore$allDone$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                HabitDone it = (HabitDone) t;
                HabitDone it2 = (HabitDone) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getAt()), Long.valueOf(it2.getAt()));
            }
        });
    }

    public final List<HabitDone> doneOn(Context context, String date) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        List<HabitDone> list = doneMap(context).get(date);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final List<HabitDone> doneToday(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return doneOn(context, FocusKt.focusTodayStr());
    }

    public final void recordDone(Context context, final String exerciseId, String via) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Intrinsics.checkNotNullParameter(via, "via");
        long now = System.currentTimeMillis();
        String today = FocusKt.focusTodayStr();
        Map map = MapsKt.toMutableMap(doneMap(context));
        List listEmptyList = (List) map.get(today);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = CollectionsKt.toMutableList((Collection) listEmptyList);
        CollectionsKt.removeAll(list, new Function1() { // from class: com.qnaiv.folddesktop.HabitStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HabitStore.recordDone$lambda$16(exerciseId, (HabitDone) obj));
            }
        });
        list.add(new HabitDone(exerciseId, now, via));
        map.put(today, list);
        String cutoff = FocusKt.focusDateStr(now - 10368000000L);
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : map.entrySet()) {
            if (((String) entry$iv.getKey()).compareTo(cutoff) >= 0) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap pruned = result$iv;
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : pruned.entrySet()) {
            Map pruned2 = pruned;
            String date = (String) element$iv.getKey();
            Iterable dones = (List) element$iv.getValue();
            JSONArray arr = new JSONArray();
            Iterable<HabitDone> $this$forEach$iv = dones;
            for (HabitDone it : $this$forEach$iv) {
                arr.put(new JSONObject().put("e", it.getExerciseId()).put("at", it.getAt()).put("via", it.getVia()));
                now = now;
            }
            o.put(date, arr);
            pruned = pruned2;
        }
        sp(context).edit().putString("done", o.toString()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recordDone$lambda$16(String $exerciseId, HabitDone it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getExerciseId(), $exerciseId);
    }

    public final List<Pair<String, HabitDone>> doneRecords(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, List<HabitDone>> mapDoneMap = doneMap(context);
        Collection destination$iv$iv = new ArrayList();
        for (Map.Entry<String, List<HabitDone>> entry : mapDoneMap.entrySet()) {
            String date = entry.getKey();
            Iterable $this$map$iv = (List) entry.getValue();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Map<String, List<HabitDone>> map = mapDoneMap;
                HabitDone it = (HabitDone) item$iv$iv;
                destination$iv$iv2.add(TuplesKt.to(date, it));
                mapDoneMap = map;
            }
            Map<String, List<HabitDone>> map2 = mapDoneMap;
            Iterable list$iv$iv = (List) destination$iv$iv2;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            mapDoneMap = map2;
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.qnaiv.folddesktop.HabitStore$doneRecords$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t2;
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(Long.valueOf(((HabitDone) it2.getSecond()).getAt()), Long.valueOf(((HabitDone) it3.getSecond()).getAt()));
            }
        });
    }

    public final void removeDone(Context context, String date, String exerciseId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Map map = MapsKt.toMutableMap(doneMap(context));
        Iterable iterable = (List) map.get(date);
        if (iterable == null) {
            return;
        }
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!Intrinsics.areEqual(((HabitDone) element$iv$iv).getExerciseId(), exerciseId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv;
        if (arrayList.isEmpty()) {
            map.remove(date);
        } else {
            map.put(date, arrayList);
        }
        JSONObject o = new JSONObject();
        for (Map.Entry element$iv : map.entrySet()) {
            String d = (String) element$iv.getKey();
            Iterable dones = (List) element$iv.getValue();
            JSONArray arr = new JSONArray();
            Iterable<HabitDone> $this$forEach$iv = dones;
            for (HabitDone it : $this$forEach$iv) {
                arr.put(new JSONObject().put("e", it.getExerciseId()).put("at", it.getAt()).put("via", it.getVia()));
                map = map;
            }
            o.put(d, arr);
        }
        sp(context).edit().putString("done", o.toString()).apply();
    }

    public final Set<String> doneDates(Context context, String exerciseId) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Map<String, List<HabitDone>> mapDoneMap = doneMap(context);
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, List<HabitDone>> entry : mapDoneMap.entrySet()) {
            Iterable $this$any$iv = (List) entry.getValue();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        HabitDone it2 = (HabitDone) element$iv;
                        if (Intrinsics.areEqual(it2.getExerciseId(), exerciseId)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        return $this$filterValues$iv.keySet();
    }

    public final int streakDays(Context context, String exerciseId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Set<String> setDoneDates = doneDates(context, exerciseId);
        int count = 0;
        long day = NowHomeKt.dayStartMs$default(0, 1, null);
        if (!setDoneDates.contains(FocusKt.focusDateStr(day))) {
            day -= CalendarModelKt.MillisecondsIn24Hours;
        }
        while (setDoneDates.contains(FocusKt.focusDateStr(day))) {
            count++;
            day -= CalendarModelKt.MillisecondsIn24Hours;
        }
        return count;
    }

    public final Map<String, Integer> doneCountsByDate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, List<HabitDone>> mapDoneMap = doneMap(context);
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(mapDoneMap.size()));
        Iterable $this$associateByTo$iv$iv$iv = mapDoneMap.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Iterable dones = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            Iterable $this$map$iv = dones;
            Map<String, List<HabitDone>> map = mapDoneMap;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                HabitDone it = (HabitDone) item$iv$iv;
                destination$iv$iv2.add(it.getExerciseId());
            }
            destination$iv$iv.put(key, Integer.valueOf(CollectionsKt.distinct((List) destination$iv$iv2).size()));
            mapDoneMap = map;
        }
        return destination$iv$iv;
    }

    public final Map<String, Integer> habitStageByDate(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        int total = exercises(context).size();
        if (total == 0) {
            return MapsKt.emptyMap();
        }
        Map<String, List<HabitDone>> mapDoneMap = doneMap(context);
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(mapDoneMap.size()));
        Iterable $this$associateByTo$iv$iv$iv = mapDoneMap.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Iterable dones = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            Iterable $this$map$iv = dones;
            Map<String, List<HabitDone>> map = mapDoneMap;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                HabitDone it = (HabitDone) item$iv$iv;
                destination$iv$iv2.add(it.getExerciseId());
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            int done = CollectionsKt.distinct((List) destination$iv$iv2).size();
            if (done <= 0) {
                i = 0;
            } else {
                i = done >= total ? 2 : 1;
            }
            destination$iv$iv.put(key, Integer.valueOf(i));
            mapDoneMap = map;
        }
        return destination$iv$iv;
    }

    /* JADX INFO: compiled from: Habit.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/qnaiv/folddesktop/HabitStore$Escape;", "", "pkg", "", "at", "", "until", "<init>", "(Ljava/lang/String;JJ)V", "getPkg", "()Ljava/lang/String;", "getAt", "()J", "getUntil", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class Escape {
        private final long at;
        private final String pkg;
        private final long until;

        public static /* synthetic */ Escape copy$default(Escape escape, String str, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = escape.pkg;
            }
            if ((i & 2) != 0) {
                j = escape.at;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = escape.until;
            }
            return escape.copy(str, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getUntil() {
            return this.until;
        }

        public final Escape copy(String pkg, long at, long until) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            return new Escape(pkg, at, until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Escape)) {
                return false;
            }
            Escape escape = (Escape) other;
            return Intrinsics.areEqual(this.pkg, escape.pkg) && this.at == escape.at && this.until == escape.until;
        }

        public int hashCode() {
            return (((this.pkg.hashCode() * 31) + Long.hashCode(this.at)) * 31) + Long.hashCode(this.until);
        }

        public String toString() {
            return "Escape(pkg=" + this.pkg + ", at=" + this.at + ", until=" + this.until + ")";
        }

        public Escape(String pkg, long at, long until) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            this.pkg = pkg;
            this.at = at;
            this.until = until;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final long getUntil() {
            return this.until;
        }
    }

    private final List<Escape> escapesOn(Context context, String date) {
        String string = sp(context).getString("escape", "");
        String raw = string != null ? string : "";
        if (StringsKt.isBlank(raw)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONObject o = new JSONObject(raw);
            if (!o.has(date)) {
                return CollectionsKt.emptyList();
            }
            JSONArray arr = o.getJSONArray(date);
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject e = arr.getJSONObject(item$iv$iv);
                String string2 = e.getString("p");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                destination$iv$iv.add(new Escape(string2, e.getLong("at"), e.getLong("until")));
                o = o;
            }
            return (List) destination$iv$iv;
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    public final void recordEscape(Context context, String pkg) throws JSONException {
        JSONObject o;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        long now = System.currentTimeMillis();
        String today = FocusKt.focusTodayStr();
        String string = sp(context).getString("escape", "");
        String raw = string != null ? string : "";
        try {
            o = StringsKt.isBlank(raw) ? new JSONObject() : new JSONObject(raw);
        } catch (Throwable th) {
            o = new JSONObject();
        }
        JSONArray arr = o.has(today) ? o.getJSONArray(today) : new JSONArray();
        arr.put(new JSONObject().put("p", pkg).put("at", now).put("until", 900000 + now));
        o.put(today, arr);
        Iterator<String> itKeys = o.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Iterable keys = SequencesKt.toList(SequencesKt.asSequence(itKeys));
        Iterable $this$filter$iv = keys;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it, today)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            String it2 = (String) element$iv;
            o.remove(it2);
        }
        sp(context).edit().putString("escape", o.toString()).apply();
    }

    public final long escapeUntil(Context context, String pkg, long now) {
        Long l;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Iterable $this$filter$iv = escapesOn(context, FocusKt.focusTodayStr());
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Escape it = (Escape) element$iv$iv;
            if (Intrinsics.areEqual(it.getPkg(), pkg) && it.getUntil() > now) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterator it2 = ((List) destination$iv$iv).iterator();
        if (it2.hasNext()) {
            Escape it3 = (Escape) it2.next();
            Long lValueOf = Long.valueOf(it3.getUntil());
            while (it2.hasNext()) {
                Escape it4 = (Escape) it2.next();
                Long lValueOf2 = Long.valueOf(it4.getUntil());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        Long l2 = l;
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    public final int escapesToday(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return escapesOn(context, FocusKt.focusTodayStr()).size();
    }

    public final boolean shouldGate(Context context, String pkg, long now) {
        HabitBand band;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return gateEnabled(context) && escapeUntil(context, pkg, now) <= now && (band = activeBand(context, now)) != null && isTargetApp(context, pkg) && bandPass(context, band, now) == null;
    }

    public final List<Exercise> bandExercises(Context context, HabitBand band) {
        Exercise it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(band, "band");
        Set seen = new LinkedHashSet();
        List out = new ArrayList();
        for (HabitRule rule : band.getRules()) {
            if (seen.add(rule.getExerciseId()) && (it = exercise(context, rule.getExerciseId())) != null) {
                out.add(it);
            }
        }
        return out;
    }

    public final HabitDone bandDoneFor(Context context, HabitBand band, String exerciseId, long now) {
        Object element$iv;
        Pair<Long, Long> pairRuleWindow;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(band, "band");
        Intrinsics.checkNotNullParameter(exerciseId, "exerciseId");
        Iterable $this$firstOrNull$iv = band.getRules();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(((HabitRule) element$iv).getExerciseId(), exerciseId));
        HabitRule rule = (HabitRule) element$iv;
        if (rule == null || (pairRuleWindow = ruleWindow(rule, now)) == null) {
            return null;
        }
        long from = pairRuleWindow.getFirst().longValue() - GRACE_MS;
        Iterable $this$firstOrNull$iv2 = allDone(context);
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            HabitDone it2 = (HabitDone) element$iv2;
            boolean z = false;
            if (Intrinsics.areEqual(it2.getExerciseId(), exerciseId)) {
                long jLongValue = pairRuleWindow.getSecond().longValue();
                long at = it2.getAt();
                if (from <= at && at < jLongValue) {
                    z = true;
                }
            }
            if (z) {
                obj = element$iv2;
                return (HabitDone) obj;
            }
        }
        obj = null;
        return (HabitDone) obj;
    }

    private final void setHomeFaceState(String str) {
        MutableState $this$setValue$iv = homeFaceState;
        $this$setValue$iv.setValue(str);
    }

    public final String getHomeFaceState() {
        State $this$getValue$iv = homeFaceState;
        return (String) $this$getValue$iv.getValue();
    }

    public final String homeFace(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!homeFaceLoaded) {
            Prefs prefs = new Prefs(context);
            String str = HomeBlocks.FOCUS;
            String string = prefs.getString("home_face", HomeBlocks.FOCUS);
            if (string != null) {
                str = string;
            }
            setHomeFaceState(str);
            homeFaceLoaded = true;
        }
        return getHomeFaceState();
    }

    public final void setHomeFace(Context context, String face) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(face, "face");
        setHomeFaceState(face);
        homeFaceLoaded = true;
        new Prefs(context).putString("home_face", face);
    }

    public final void reloadHomeFace(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        homeFaceLoaded = false;
        homeFace(context);
    }

    public final JSONObject exportRuleState(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences s = sp(context);
        JSONObject o = new JSONObject();
        o.put("gateOn", s.getBoolean("gateOn", false));
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"exercises", "rules", "targetCats", "appOverride"})) {
            if (s.contains(k)) {
                String string = s.getString(k, "");
                o.put(k, string != null ? string : "");
            } else {
                o.put(k, JSONObject.NULL);
            }
        }
        return o;
    }

    public final void importRuleState(Context context, JSONObject o) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(o, "o");
        SharedPreferences.Editor e = sp(context).edit();
        e.putBoolean("gateOn", o.optBoolean("gateOn", false));
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"exercises", "rules", "targetCats", "appOverride"})) {
            if (o.isNull(k)) {
                e.remove(k);
            } else {
                e.putString(k, o.getString(k));
            }
        }
        e.apply();
    }

    public final Map<String, List<HabitDone>> doneSnapshot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return doneMap(context);
    }

    public final void saveDoneMap(Context context, Map<String, ? extends List<HabitDone>> map) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject o = new JSONObject();
        Map<String, ? extends List<HabitDone>> map2 = map;
        int $i$f$forEach = 0;
        for (Map.Entry<String, ? extends List<HabitDone>> entry : map2.entrySet()) {
            String date = entry.getKey();
            Iterable iterable = (List) entry.getValue();
            JSONArray arr = new JSONArray();
            Iterable $this$forEach$iv = iterable;
            for (Object element$iv : $this$forEach$iv) {
                HabitDone it = (HabitDone) element$iv;
                arr.put(new JSONObject().put("e", it.getExerciseId()).put("at", it.getAt()).put("via", it.getVia()));
                map2 = map2;
                $i$f$forEach = $i$f$forEach;
            }
            o.put(date, arr);
        }
        sp(context).edit().putString("done", o.toString()).apply();
    }
}
