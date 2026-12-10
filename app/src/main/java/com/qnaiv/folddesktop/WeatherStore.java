package com.qnaiv.folddesktop;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.compose.material3.internal.CalendarModelKt;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/qnaiv/folddesktop/WeatherStore;", "", "<init>", "()V", "KEY_JSON", "", "KEY_AT", "FRESH_MS", "", "load", "Lcom/qnaiv/folddesktop/WeatherNow;", "context", "Landroid/content/Context;", "isFresh", "", "parseCache", "o", "Lorg/json/JSONObject;", "latestLatLng", "Lkotlin/Pair;", "", "refresh", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeatherStore {
    public static final int $stable = 0;
    private static final long FRESH_MS = 3600000;
    public static final WeatherStore INSTANCE = new WeatherStore();
    private static final String KEY_AT = "weather_fetched_at";
    private static final String KEY_JSON = "weather_json";

    private WeatherStore() {
    }

    public final WeatherNow load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String raw = Prefs.getString$default(new Prefs(context), KEY_JSON, null, 2, null);
        if (raw == null) {
            return null;
        }
        try {
            return parseCache(new JSONObject(raw));
        } catch (Throwable th) {
            return null;
        }
    }

    public final boolean isFresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return System.currentTimeMillis() - Prefs.getLong$default(new Prefs(context), KEY_AT, 0L, 2, null) < FRESH_MS;
    }

    private final WeatherNow parseCache(JSONObject o) throws JSONException {
        JSONArray arr = o.optJSONArray("days");
        Integer num = null;
        if (arr == null) {
            return null;
        }
        ArrayList days = new ArrayList();
        int i = 0;
        int length = arr.length();
        while (i < length) {
            JSONObject d = arr.getJSONObject(i);
            int p = d.optInt("p", -1);
            days.add(new WeatherDay(d.getLong("d"), d.getInt("c"), d.getDouble("max"), d.getDouble("min"), p < 0 ? num : Integer.valueOf(p)));
            i++;
            num = null;
        }
        if (days.isEmpty()) {
            return null;
        }
        Integer num2 = null;
        ArrayList hours = new ArrayList();
        JSONArray hArr = o.optJSONArray("hours");
        if (hArr != null) {
            int i2 = 0;
            int length2 = hArr.length();
            while (i2 < length2) {
                JSONObject h = hArr.getJSONObject(i2);
                int hp = h.optInt("p", -1);
                hours.add(new HourPoint(h.getLong("t"), h.getInt("c"), h.getDouble("e"), hp < 0 ? num2 : Integer.valueOf(hp)));
                i2++;
                num2 = null;
            }
        }
        double d2 = o.getDouble("cur");
        int i3 = o.getInt("code");
        String strOptString = o.optString("label", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return new WeatherNow(d2, i3, strOptString, days, hours);
    }

    public final Pair<Double, Double> latestLatLng(Context context) {
        Location l;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LocEntry it = (LocEntry) CollectionsKt.lastOrNull((List) LocationLog.INSTANCE.entries(context));
            if (it != null) {
                return TuplesKt.to(Double.valueOf(it.getLat()), Double.valueOf(it.getLng()));
            }
        } catch (Throwable th) {
        }
        if (LocationLog.INSTANCE.hasPermission(context)) {
            try {
                Object systemService = context.getSystemService("location");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                LocationManager lm = (LocationManager) systemService;
                Location best = null;
                for (String p : CollectionsKt.listOf((Object[]) new String[]{"gps", "network", "passive"})) {
                    try {
                        l = lm.getLastKnownLocation(p);
                    } catch (Throwable th2) {
                        l = null;
                    }
                    Location b = best;
                    if (l != null && (b == null || l.getTime() > b.getTime())) {
                        best = l;
                    }
                }
                if (best != null) {
                    Location it2 = best;
                    return TuplesKt.to(Double.valueOf(it2.getLatitude()), Double.valueOf(it2.getLongitude()));
                }
            } catch (Throwable th3) {
            }
        }
        String raw = Prefs.getString$default(new Prefs(context), KEY_JSON, null, 2, null);
        if (raw == null) {
            return null;
        }
        try {
            JSONObject o = new JSONObject(raw);
            return TuplesKt.to(Double.valueOf(o.getDouble("lat")), Double.valueOf(o.getDouble("lng")));
        } catch (Throwable th4) {
            return null;
        }
    }

    public final WeatherNow refresh(Context context) {
        BufferedReader bufferedReader;
        JSONArray mins;
        Context context2;
        String label;
        String str;
        String str2;
        long ms;
        JSONArray hTemps;
        JSONArray hPops;
        long dateMs;
        String str3 = "time";
        String str4 = "weather_code";
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<Double, Double> pairLatestLatLng = latestLatLng(context);
        if (pairLatestLatLng == null) {
            return null;
        }
        double lat = pairLatestLatLng.component1().doubleValue();
        double lng = pairLatestLatLng.component2().doubleValue();
        HttpURLConnection conn = null;
        try {
            String url = "https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lng + "&current=temperature_2m,weather_code&daily=weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max&hourly=temperature_2m,weather_code,precipitation_probability&timezone=auto&forecast_days=7";
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection $this$refresh_u24lambda_u242 = (HttpURLConnection) uRLConnectionOpenConnection;
            $this$refresh_u24lambda_u242.setConnectTimeout(8000);
            $this$refresh_u24lambda_u242.setReadTimeout(8000);
            $this$refresh_u24lambda_u242.setRequestProperty("User-Agent", "FoldDesktop");
            conn = $this$refresh_u24lambda_u242;
            if (conn.getResponseCode() != 200) {
                conn.disconnect();
                return null;
            }
            InputStream inputStream = conn.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            if (inputStreamReader instanceof BufferedReader) {
                try {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } catch (Throwable th) {
                }
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            BufferedReader bufferedReader2 = bufferedReader;
            try {
                try {
                    BufferedReader it = bufferedReader2;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader2, null);
                    JSONObject root = new JSONObject(text);
                    JSONObject cur = root.getJSONObject("current");
                    JSONObject daily = root.getJSONObject("daily");
                    JSONArray times = daily.getJSONArray("time");
                    JSONArray jSONArrayOptJSONArray = daily.optJSONArray("weather_code");
                    String str5 = "weathercode";
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = daily.getJSONArray("weathercode");
                    }
                    JSONArray codes = jSONArrayOptJSONArray;
                    JSONArray maxs = daily.getJSONArray("temperature_2m_max");
                    JSONArray mins2 = daily.getJSONArray("temperature_2m_min");
                    JSONArray pops = daily.optJSONArray("precipitation_probability_max");
                    try {
                        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        ArrayList days = new ArrayList();
                        int iMin = Math.min(times.length(), 7);
                        int i = 0;
                        while (true) {
                            if (i >= iMin) {
                                break;
                            }
                            try {
                                Date date = fmt.parse(times.getString(i));
                                dateMs = date != null ? date.getTime() : 0L;
                            } catch (Throwable th2) {
                                dateMs = 0;
                            }
                            JSONArray pops2 = pops;
                            int p = (pops2 == null || pops2.isNull(i)) ? -1 : pops2.optInt(i, -1);
                            try {
                                String str6 = str5;
                                String str7 = str4;
                                JSONArray codes2 = codes;
                                String str8 = str3;
                                JSONArray maxs2 = maxs;
                                JSONArray mins3 = mins2;
                                days.add(new WeatherDay(dateMs, codes2.getInt(i), maxs2.getDouble(i), mins3.getDouble(i), p < 0 ? null : Integer.valueOf(p)));
                                i++;
                                mins2 = mins3;
                                maxs = maxs2;
                                str3 = str8;
                                iMin = iMin;
                                str5 = str6;
                                codes = codes2;
                                pops = pops2;
                                str4 = str7;
                            } catch (Throwable th3) {
                            }
                        }
                        String str9 = str5;
                        String str10 = str4;
                        JSONArray mins4 = mins2;
                        String str11 = str3;
                        if (days.isEmpty()) {
                            conn.disconnect();
                            return null;
                        }
                        try {
                            mins = mins4;
                            context2 = context;
                            try {
                                LocEntry locEntry = (LocEntry) CollectionsKt.lastOrNull((List) LocationLog.INSTANCE.entries(context2));
                                if (locEntry == null || (label = locEntry.getLabel()) == null) {
                                    label = "";
                                }
                            } catch (Throwable th4) {
                                label = "";
                            }
                        } catch (Throwable th5) {
                            mins = mins4;
                            context2 = context;
                        }
                        String label2 = label;
                        ArrayList hours = new ArrayList();
                        JSONObject hourly = root.optJSONObject("hourly");
                        if (hourly != null) {
                            JSONArray hTimes = hourly.getJSONArray(str11);
                            JSONArray hTemps2 = hourly.getJSONArray("temperature_2m");
                            str2 = str10;
                            JSONArray jSONArrayOptJSONArray2 = hourly.optJSONArray(str2);
                            if (jSONArrayOptJSONArray2 == null) {
                                str = str9;
                                jSONArrayOptJSONArray2 = hourly.getJSONArray(str);
                            } else {
                                str = str9;
                            }
                            JSONArray hCodes = jSONArrayOptJSONArray2;
                            JSONArray hPops2 = hourly.optJSONArray("precipitation_probability");
                            SimpleDateFormat hFmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.US);
                            long day0 = NowHomeKt.dayStartMs$default(0, 1, null);
                            long day1 = day0 + CalendarModelKt.MillisecondsIn24Hours;
                            int length = hTimes.length();
                            int i2 = 0;
                            while (i2 < length) {
                                try {
                                    Date date2 = hFmt.parse(hTimes.getString(i2));
                                    ms = date2 != null ? date2.getTime() : 0L;
                                } catch (Throwable th6) {
                                    ms = 0;
                                }
                                if (ms < day0) {
                                    hTemps = hTemps2;
                                    hPops = hPops2;
                                    hFmt = hFmt;
                                } else if (ms >= day1) {
                                    hTemps = hTemps2;
                                    hPops = hPops2;
                                    hFmt = hFmt;
                                } else {
                                    JSONArray hPops3 = hPops2;
                                    int hp = (hPops3 == null || hPops3.isNull(i2)) ? -1 : hPops3.optInt(i2, -1);
                                    ArrayList arrayList = hours;
                                    hPops = hPops3;
                                    JSONArray hPops4 = hCodes;
                                    int i3 = hPops4.getInt(i2);
                                    hCodes = hPops4;
                                    hTemps = hTemps2;
                                    arrayList.add(new HourPoint(ms, i3, hTemps.getDouble(i2), hp < 0 ? null : Integer.valueOf(hp)));
                                }
                                i2++;
                                hTemps2 = hTemps;
                                hFmt = hFmt;
                                hTimes = hTimes;
                                hPops2 = hPops;
                            }
                            ArrayList $this$sortBy$iv = hours;
                            if ($this$sortBy$iv.size() > 1) {
                                CollectionsKt.sortWith($this$sortBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.WeatherStore$refresh$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        HourPoint it2 = (HourPoint) t;
                                        HourPoint it3 = (HourPoint) t2;
                                        return ComparisonsKt.compareValues(Long.valueOf(it2.getMs()), Long.valueOf(it3.getMs()));
                                    }
                                });
                            }
                        } else {
                            str = str9;
                            str2 = str10;
                        }
                        WeatherNow now = new WeatherNow(cur.getDouble("temperature_2m"), cur.optInt(str2, cur.optInt(str, 0)), label2, days, hours);
                        try {
                            try {
                                JSONObject cache = new JSONObject().put("lat", lat).put("lng", lng).put("label", label2).put("cur", now.getCurTempC()).put("code", now.getCurCode());
                                JSONArray arr = new JSONArray();
                                Iterator it2 = days.iterator();
                                String str12 = "iterator(...)";
                                Intrinsics.checkNotNullExpressionValue(it2, str12);
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    WeatherDay dv = (WeatherDay) next;
                                    WeatherNow now2 = now;
                                    Iterator it3 = it2;
                                    String str13 = str12;
                                    JSONObject cur2 = cur;
                                    JSONObject jSONObjectPut = new JSONObject().put("d", dv.getDateMs()).put("c", dv.getCode()).put("max", dv.getMaxC()).put("min", dv.getMinC());
                                    Integer precipPct = dv.getPrecipPct();
                                    arr.put(jSONObjectPut.put("p", precipPct != null ? precipPct.intValue() : -1));
                                    cur = cur2;
                                    now = now2;
                                    it2 = it3;
                                    str12 = str13;
                                }
                                WeatherNow now3 = now;
                                String str14 = str12;
                                JSONObject cur3 = cur;
                                cache.put("days", arr);
                                JSONArray hArr = new JSONArray();
                                Iterator it4 = hours.iterator();
                                Intrinsics.checkNotNullExpressionValue(it4, str14);
                                while (it4.hasNext()) {
                                    Object next2 = it4.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    HourPoint hp2 = (HourPoint) next2;
                                    JSONArray arr2 = arr;
                                    Iterator it5 = it4;
                                    JSONObject cur4 = cur3;
                                    ArrayList days2 = days;
                                    ArrayList hours2 = hours;
                                    JSONObject jSONObjectPut2 = new JSONObject().put("t", hp2.getMs()).put("c", hp2.getCode()).put("e", hp2.getTempC());
                                    Integer precipPct2 = hp2.getPrecipPct();
                                    hArr.put(jSONObjectPut2.put("p", precipPct2 != null ? precipPct2.intValue() : -1));
                                    days = days2;
                                    hours = hours2;
                                    arr = arr2;
                                    cur3 = cur4;
                                    it4 = it5;
                                }
                                cache.put("hours", hArr);
                                Prefs prefs = new Prefs(context2);
                                String string = cache.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                prefs.putString(KEY_JSON, string);
                                prefs.putLong(KEY_AT, System.currentTimeMillis());
                                conn.disconnect();
                                return now3;
                            } catch (Throwable th7) {
                            }
                        } catch (Throwable th8) {
                        }
                    } catch (Throwable th9) {
                    }
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        CloseableKt.closeFinally(bufferedReader2, th10);
                        throw th11;
                    }
                }
            } catch (Throwable th12) {
            }
        } catch (Throwable th13) {
        }
        if (conn != null) {
            conn.disconnect();
        }
        return null;
    }
}
