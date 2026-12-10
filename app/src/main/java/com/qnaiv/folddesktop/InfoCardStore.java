package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Redesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/qnaiv/folddesktop/InfoCardStore;", "", "<init>", "()V", "DEFAULT_WEB_URL", "", "KEY_JSON", "load", "", "Lcom/qnaiv/folddesktop/InfoCardSpec;", "context", "Landroid/content/Context;", "save", "", "cards", "parse", "raw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoCardStore {
    public static final int $stable = 0;
    public static final String DEFAULT_WEB_URL = "https://tsumi-cm-feed.pages.dev/playerk-8ef3760b71139e802b14df61";
    public static final InfoCardStore INSTANCE = new InfoCardStore();
    private static final String KEY_JSON = "info_cards_json";

    /* JADX INFO: compiled from: Redesign.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InfoCardKind.values().length];
            try {
                iArr[InfoCardKind.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InfoCardKind.NEWS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InfoCardKind.WEB.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private InfoCardStore() {
    }

    public final List<InfoCardSpec> load(Context context) {
        List<InfoCardSpec> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Prefs prefs = new Prefs(context);
        String raw = prefs.getString(KEY_JSON, null);
        if (raw != null && (list = parse(raw)) != null) {
            return list;
        }
        HomeDisplay.INSTANCE.load(context);
        List list2 = new ArrayList();
        list2.add(new InfoCardSpec(InfoCardKind.WEEK, null, null, HomeDisplay.INSTANCE.getShowWeek(), false, 22, null));
        list2.add(new InfoCardSpec(InfoCardKind.NEWS, null, null, HomeDisplay.INSTANCE.getShowNews(), false, 22, null));
        String string = prefs.getString("info_web_url", null);
        if (string == null) {
            string = DEFAULT_WEB_URL;
        }
        String url = StringsKt.trim((CharSequence) string).toString();
        if (url.length() > 0) {
            String string2 = prefs.getString("info_web_name", "");
            String string3 = string2 != null ? StringsKt.trim((CharSequence) string2).toString() : null;
            String name = string3 == null ? "" : string3;
            list2.add(new InfoCardSpec(InfoCardKind.WEB, url, name, false, false, 24, null));
        }
        save(context, list2);
        return list2;
    }

    public final void save(Context context, List<InfoCardSpec> cards) {
        Object obj;
        Object element$iv;
        InfoCardSpec it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cards, "cards");
        JSONArray arr = new JSONArray();
        for (InfoCardSpec c : cards) {
            arr.put(new JSONObject().put("kind", c.getKind().name()).put("url", c.getUrl()).put(HintConstants.AUTOFILL_HINT_NAME, c.getName()).put("visible", c.getVisible()).put("half", c.getHalfWidth()));
        }
        Prefs prefs = new Prefs(context);
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        prefs.putString(KEY_JSON, string);
        HomeDisplay homeDisplay = HomeDisplay.INSTANCE;
        List<InfoCardSpec> $this$firstOrNull$iv = cards;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (InfoCardSpec) element$iv;
            }
        } while (!(it.getKind() == InfoCardKind.WEEK));
        InfoCardSpec infoCardSpec = (InfoCardSpec) element$iv;
        homeDisplay.set(context, "home_show_week", infoCardSpec != null && infoCardSpec.getVisible());
        HomeDisplay homeDisplay2 = HomeDisplay.INSTANCE;
        List<InfoCardSpec> $this$firstOrNull$iv2 = cards;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            InfoCardSpec it3 = (InfoCardSpec) element$iv2;
            if (it3.getKind() == InfoCardKind.NEWS) {
                obj = element$iv2;
                break;
            }
        }
        InfoCardSpec infoCardSpec2 = (InfoCardSpec) obj;
        homeDisplay2.set(context, "home_show_news", infoCardSpec2 != null && infoCardSpec2.getVisible());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:5:0x0008, B:7:0x001b, B:8:0x0034, B:9:0x0037, B:22:0x0087, B:23:0x008a, B:15:0x0042, B:17:0x0071, B:21:0x0084, B:20:0x007e), top: B:31:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x007e A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:5:0x0008, B:7:0x001b, B:8:0x0034, B:9:0x0037, B:22:0x0087, B:23:0x008a, B:15:0x0042, B:17:0x0071, B:21:0x0084, B:20:0x007e), top: B:31:0x0008 }] */
    private final List<InfoCardSpec> parse(String raw) {
        InfoCardSpec spec;
        try {
            try {
                JSONArray arr = new JSONArray(raw);
                List out = new ArrayList();
                boolean hasWeek = false;
                boolean hasNews = false;
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    JSONObject o = arr.getJSONObject(i);
                    String strOptString = o.optString("kind");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    InfoCardKind kind = InfoCardKind.valueOf(strOptString);
                    switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                        case 1:
                            if (!hasWeek) {
                                hasWeek = true;
                                String strOptString2 = o.optString("url", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String strOptString3 = o.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                spec = new InfoCardSpec(kind, strOptString2, strOptString3, o.optBoolean("visible", true), o.optBoolean("half", false));
                                if (kind == InfoCardKind.WEB || !StringsKt.isBlank(spec.getUrl())) {
                                    out.add(spec);
                                }
                            }
                            break;
                        case 2:
                            if (!hasNews) {
                                hasNews = true;
                                String strOptString4 = o.optString("url", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                String strOptString5 = o.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                spec = new InfoCardSpec(kind, strOptString4, strOptString5, o.optBoolean("visible", true), o.optBoolean("half", false));
                                if (kind == InfoCardKind.WEB) {
                                    out.add(spec);
                                } else {
                                    out.add(spec);
                                }
                            }
                            break;
                        case 3:
                            String strOptString6 = o.optString("url", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                            String strOptString7 = o.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                            spec = new InfoCardSpec(kind, strOptString6, strOptString7, o.optBoolean("visible", true), o.optBoolean("half", false));
                            if (kind == InfoCardKind.WEB) {
                                out.add(spec);
                            } else {
                                out.add(spec);
                            }
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return out;
            } catch (Throwable th) {
                return null;
            }
        } catch (Throwable th2) {
        }
    }
}
