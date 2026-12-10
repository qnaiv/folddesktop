package com.qnaiv.folddesktop;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import androidx.autofill.HintConstants;
import java.io.InputStream;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: IconPack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0019\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\nJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u001e\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J,\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 J\"\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\"\u0010%\u001a\u0004\u0018\u00010\u001c2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a¨\u0006("}, d2 = {"Lcom/qnaiv/folddesktop/IconPack;", "", "<init>", "()V", "PREF_KEY", "", "ICON_SIZE", "", "selectedPack", "context", "Landroid/content/Context;", "findPacks", "", "Lcom/qnaiv/folddesktop/IconPackInfo;", "parsedFor", "parsed", "Lcom/qnaiv/folddesktop/IconPack$PackData;", "parseLock", "dataFor", "packPkg", "parseAppFilter", "parseComponent", "Lkotlin/Pair;", "comp", "bitmapCache", "com/qnaiv/folddesktop/IconPack$bitmapCache$1", "Lcom/qnaiv/folddesktop/IconPack$bitmapCache$1;", "resolveIcon", "Landroid/graphics/Bitmap;", "targetPkg", "activityClass", "stock", "Landroid/graphics/drawable/Drawable;", "packDrawable", "res", "Landroid/content/res/Resources;", HintConstants.AUTOFILL_HINT_NAME, "composeIcon", "data", "PackData", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IconPack {
    private static final int ICON_SIZE = 96;
    public static final String PREF_KEY = "icon_pack";
    private static volatile PackData parsed;
    private static volatile String parsedFor;
    public static final IconPack INSTANCE = new IconPack();
    private static final Object parseLock = new Object();
    private static final IconPack$bitmapCache$1 bitmapCache = new LruCache<String, Bitmap>() { // from class: com.qnaiv.folddesktop.IconPack$bitmapCache$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(String key, Bitmap value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return RangesKt.coerceAtLeast(value.getByteCount() / 1024, 1);
        }
    };
    public static final int $stable = 8;

    private IconPack() {
    }

    public final String selectedPack(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = new Prefs(context).getString(PREF_KEY, "");
        return string == null ? "" : string;
    }

    public final List<IconPackInfo> findPacks(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        String string;
        Bitmap icon;
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager pm = context.getPackageManager();
        LinkedHashMap found = new LinkedHashMap();
        List<Intent> intents = CollectionsKt.listOf((Object[]) new Intent[]{new Intent("org.adw.launcher.THEMES"), new Intent("android.intent.action.MAIN").addCategory("com.anddoes.launcher.THEME")});
        for (Intent intent : intents) {
            try {
                listQueryIntentActivities = pm.queryIntentActivities(intent, 0);
            } catch (Throwable th) {
                listQueryIntentActivities = null;
            }
            if (listQueryIntentActivities != null) {
                for (ResolveInfo ri : listQueryIntentActivities) {
                    String pkg = ri.activityInfo.packageName;
                    if (!Intrinsics.areEqual(pkg, context.getPackageName()) && !found.containsKey(pkg)) {
                        try {
                            string = pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString();
                        } catch (Throwable th2) {
                            string = pkg;
                        }
                        String label = string;
                        try {
                            Drawable applicationIcon = pm.getApplicationIcon(pkg);
                            Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                            icon = MainActivityKt.drawableToBitmap(applicationIcon, ICON_SIZE);
                        } catch (Throwable th3) {
                            icon = null;
                        }
                        Intrinsics.checkNotNull(pkg);
                        Intrinsics.checkNotNull(label);
                        found.put(pkg, new IconPackInfo(pkg, label, icon));
                    }
                }
            }
        }
        Iterable iterableValues = found.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$sortedBy$iv = iterableValues;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.IconPack$findPacks$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                IconPackInfo it = (IconPackInfo) t;
                String lowerCase = it.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                IconPackInfo it2 = (IconPackInfo) t2;
                String lowerCase2 = it2.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    /* JADX INFO: compiled from: IconPack.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/qnaiv/folddesktop/IconPack$PackData;", "", "res", "Landroid/content/res/Resources;", "exact", "", "", "byPackage", "iconBack", "iconUpon", "iconMask", "scale", "", "<init>", "(Landroid/content/res/Resources;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;F)V", "getRes", "()Landroid/content/res/Resources;", "getExact", "()Ljava/util/Map;", "getByPackage", "getIconBack", "()Ljava/lang/String;", "getIconUpon", "getIconMask", "getScale", "()F", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class PackData {
        private final Map<String, String> byPackage;
        private final Map<String, String> exact;
        private final String iconBack;
        private final String iconMask;
        private final String iconUpon;
        private final Resources res;
        private final float scale;

        public PackData(Resources res, Map<String, String> exact, Map<String, String> byPackage, String iconBack, String iconUpon, String iconMask, float scale) {
            Intrinsics.checkNotNullParameter(res, "res");
            Intrinsics.checkNotNullParameter(exact, "exact");
            Intrinsics.checkNotNullParameter(byPackage, "byPackage");
            this.res = res;
            this.exact = exact;
            this.byPackage = byPackage;
            this.iconBack = iconBack;
            this.iconUpon = iconUpon;
            this.iconMask = iconMask;
            this.scale = scale;
        }

        public final Resources getRes() {
            return this.res;
        }

        public final Map<String, String> getExact() {
            return this.exact;
        }

        public final Map<String, String> getByPackage() {
            return this.byPackage;
        }

        public final String getIconBack() {
            return this.iconBack;
        }

        public final String getIconUpon() {
            return this.iconUpon;
        }

        public final String getIconMask() {
            return this.iconMask;
        }

        public final float getScale() {
            return this.scale;
        }
    }

    private final PackData dataFor(Context context, String packPkg) {
        if (Intrinsics.areEqual(parsedFor, packPkg)) {
            return parsed;
        }
        synchronized (parseLock) {
            if (Intrinsics.areEqual(parsedFor, packPkg)) {
                return parsed;
            }
            PackData data = INSTANCE.parseAppFilter(context, packPkg);
            parsed = data;
            parsedFor = packPkg;
            return data;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x018b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x008c. Please report as an issue. */
    private final PackData parseAppFilter(Context context, String packPkg) {
        int identifier;
        XmlPullParser xml;
        XmlPullParser parser;
        float scale;
        String iconMask;
        String iconUpon;
        String iconBack;
        PackageManager pm;
        String name;
        Float floatOrNull;
        Pair<String, String> component;
        XmlPullParser $this$parseAppFilter_u24lambda_u242;
        PackageManager pm2 = context.getPackageManager();
        String str = null;
        try {
            Resources res = pm2.getResourcesForApplication(packPkg);
            Intrinsics.checkNotNull(res);
            XmlPullParser parser2 = null;
            try {
                identifier = res.getIdentifier("appfilter", "xml", packPkg);
            } catch (Throwable th) {
                identifier = 0;
            }
            int xmlId = identifier;
            if (xmlId != 0) {
                try {
                    xml = res.getXml(xmlId);
                } catch (Throwable th2) {
                    xml = null;
                }
                parser2 = xml;
            }
            if (parser2 == null) {
                try {
                    Context packCtx = context.createPackageContext(packPkg, 0);
                    InputStream input = packCtx.getAssets().open("appfilter.xml");
                    Intrinsics.checkNotNullExpressionValue(input, "open(...)");
                    $this$parseAppFilter_u24lambda_u242 = XmlPullParserFactory.newInstance().newPullParser();
                    $this$parseAppFilter_u24lambda_u242.setInput(input, "UTF-8");
                } catch (Throwable th3) {
                    $this$parseAppFilter_u24lambda_u242 = null;
                }
                XmlPullParser parser3 = $this$parseAppFilter_u24lambda_u242;
                parser = parser3;
            } else {
                parser = parser2;
            }
            if (parser == null) {
                return null;
            }
            XmlPullParser p = parser;
            HashMap exact = new HashMap();
            HashMap byPackage = new HashMap();
            String iconBack2 = null;
            String iconUpon2 = null;
            String iconMask2 = null;
            float scale2 = 1.0f;
            try {
                int type = p.getEventType();
                while (type != 1) {
                    if (type == 2 && (name = p.getName()) != null) {
                        switch (name.hashCode()) {
                            case -737518368:
                                pm = pm2;
                                if (name.equals("iconback")) {
                                    if (iconBack2 == null) {
                                        iconBack2 = p.getAttributeValue(null, "img");
                                    }
                                }
                                type = p.next();
                                pm2 = pm;
                                str = null;
                                break;
                            case -737190171:
                                pm = pm2;
                                if (name.equals("iconmask")) {
                                    if (iconMask2 == null) {
                                        iconMask2 = p.getAttributeValue(null, "img");
                                    }
                                }
                                type = p.next();
                                pm2 = pm;
                                str = null;
                                break;
                            case -736937549:
                                pm = pm2;
                                if (name.equals("iconupon")) {
                                    if (iconUpon2 == null) {
                                        iconUpon2 = p.getAttributeValue(null, "img");
                                    }
                                }
                                type = p.next();
                                pm2 = pm;
                                str = null;
                                break;
                            case 3242771:
                                try {
                                    if (name.equals("item")) {
                                        String comp = p.getAttributeValue(str, "component");
                                        String dr = p.getAttributeValue(str, "drawable");
                                        if (comp == null || dr == null || (component = parseComponent(comp)) == null) {
                                            pm = pm2;
                                        } else {
                                            String pkg = component.component1();
                                            String act = component.component2();
                                            pm = pm2;
                                            exact.put(pkg + "/" + act, dr);
                                            if (!byPackage.containsKey(pkg)) {
                                                byPackage.put(pkg, dr);
                                            }
                                        }
                                    } else {
                                        pm = pm2;
                                    }
                                    type = p.next();
                                    pm2 = pm;
                                    str = null;
                                } catch (Throwable th4) {
                                    iconBack = iconBack2;
                                    iconUpon = iconUpon2;
                                    iconMask = iconMask2;
                                    scale = scale2;
                                    if (!exact.isEmpty()) {
                                    }
                                    return new PackData(res, exact, byPackage, iconBack, iconUpon, iconMask, scale);
                                }
                                break;
                            case 109250890:
                                try {
                                    if (name.equals("scale")) {
                                        String attributeValue = p.getAttributeValue(str, "factor");
                                        if (attributeValue == null || (floatOrNull = StringsKt.toFloatOrNull(attributeValue)) == null) {
                                            pm = pm2;
                                        } else {
                                            float it = floatOrNull.floatValue();
                                            scale2 = it;
                                            pm = pm2;
                                        }
                                    } else {
                                        pm = pm2;
                                    }
                                    type = p.next();
                                    pm2 = pm;
                                    str = null;
                                } catch (Throwable th5) {
                                    iconBack = iconBack2;
                                    iconUpon = iconUpon2;
                                    iconMask = iconMask2;
                                    scale = scale2;
                                    if (!exact.isEmpty()) {
                                    }
                                    return new PackData(res, exact, byPackage, iconBack, iconUpon, iconMask, scale);
                                }
                                break;
                            default:
                                pm = pm2;
                                type = p.next();
                                pm2 = pm;
                                str = null;
                                break;
                        }
                    } else {
                        pm = pm2;
                        try {
                            type = p.next();
                            pm2 = pm;
                            str = null;
                        } catch (Throwable th6) {
                            iconBack = iconBack2;
                            iconUpon = iconUpon2;
                            iconMask = iconMask2;
                            scale = scale2;
                            if (!exact.isEmpty()) {
                            }
                            return new PackData(res, exact, byPackage, iconBack, iconUpon, iconMask, scale);
                        }
                    }
                    if (!exact.isEmpty() && iconBack == null && iconUpon == null && iconMask == null) {
                        return null;
                    }
                    return new PackData(res, exact, byPackage, iconBack, iconUpon, iconMask, scale);
                }
                iconBack = iconBack2;
                iconUpon = iconUpon2;
                iconMask = iconMask2;
                scale = scale2;
            } catch (Throwable th7) {
            }
            if (!exact.isEmpty()) {
            }
            return new PackData(res, exact, byPackage, iconBack, iconUpon, iconMask, scale);
        } catch (Throwable th8) {
            return null;
        }
    }

    private final Pair<String, String> parseComponent(String comp) {
        String act;
        String inner = StringsKt.substringBefore$default(StringsKt.substringAfter$default(comp, '{', (String) null, 2, (Object) null), '}', (String) null, 2, (Object) null);
        int slash = StringsKt.indexOf$default((CharSequence) inner, '/', 0, false, 6, (Object) null);
        if (slash <= 0) {
            return null;
        }
        String pkg = inner.substring(0, slash);
        Intrinsics.checkNotNullExpressionValue(pkg, "substring(...)");
        String raw = inner.substring(slash + 1);
        Intrinsics.checkNotNullExpressionValue(raw, "substring(...)");
        if (StringsKt.startsWith$default(raw, ".", false, 2, (Object) null)) {
            act = pkg + raw;
        } else {
            act = StringsKt.contains$default((CharSequence) raw, '.', false, 2, (Object) null) ? raw : pkg + "." + raw;
        }
        return TuplesKt.to(pkg, act);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    public final Bitmap resolveIcon(Context context, String targetPkg, String activityClass, Drawable stock) {
        Bitmap it;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        String pack = selectedPack(context);
        Bitmap result = null;
        if ((pack.length() == 0) || Intrinsics.areEqual(pack, context.getPackageName())) {
            return null;
        }
        String key = pack + "|" + targetPkg;
        synchronized (bitmapCache) {
            it = bitmapCache.get(key);
        }
        if (it != null) {
            return it;
        }
        PackData data = dataFor(context, pack);
        if (data == null) {
            return null;
        }
        if (activityClass == null || (str = data.getExact().get(targetPkg + "/" + activityClass)) == null) {
            str = data.getByPackage().get(targetPkg);
        }
        String name = str;
        try {
            if (name == null) {
                if (stock != null) {
                    result = composeIcon(data, pack, stock);
                }
                if (result != null) {
                    synchronized (bitmapCache) {
                        bitmapCache.put(key, result);
                    }
                }
                return result;
            }
            Drawable it2 = packDrawable(data.getRes(), pack, name);
            if (it2 != null) {
                result = MainActivityKt.drawableToBitmap(it2, ICON_SIZE);
            }
        } catch (Throwable th) {
        }
        if (result != null) {
            synchronized (bitmapCache) {
                bitmapCache.put(key, result);
            }
        }
        return result;
    }

    private final Drawable packDrawable(Resources res, String packPkg, String name) {
        int id;
        String clean = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfterLast$default(name, '/', (String) null, 2, (Object) null), '.', (String) null, 2, (Object) null)).toString();
        int identifier = 0;
        if (clean.length() == 0) {
            return null;
        }
        try {
            id = res.getIdentifier(clean, "drawable", packPkg);
        } catch (Throwable th) {
            id = 0;
        }
        if (id == 0) {
            try {
                identifier = res.getIdentifier(clean, "mipmap", packPkg);
            } catch (Throwable th2) {
            }
            id = identifier;
        }
        if (id == 0) {
            return null;
        }
        try {
            return res.getDrawable(id, null);
        } catch (Throwable th3) {
            return null;
        }
    }

    private final Bitmap composeIcon(PackData data, String packPkg, Drawable stock) {
        Bitmap inner;
        Drawable d;
        Drawable it;
        Drawable d2;
        if (data.getIconBack() == null && data.getIconUpon() == null && data.getIconMask() == null) {
            return null;
        }
        Bitmap out = Bitmap.createBitmap(ICON_SIZE, ICON_SIZE, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(out, "createBitmap(...)");
        Canvas canvas = new Canvas(out);
        String n = data.getIconBack();
        if (n != null && (d2 = INSTANCE.packDrawable(data.getRes(), packPkg, n)) != null) {
            d2.setBounds(0, 0, ICON_SIZE, ICON_SIZE);
            d2.draw(canvas);
        }
        Bitmap stockBmp = MainActivityKt.stockIconBitmap(stock, ICON_SIZE);
        float f = RangesKt.coerceIn(data.getScale(), 0.3f, 1.0f);
        if (f < 1.0f) {
            int s = RangesKt.coerceAtLeast((int) (ICON_SIZE * f), 1);
            inner = Bitmap.createScaledBitmap(stockBmp, s, s, true);
        } else {
            inner = stockBmp;
        }
        Intrinsics.checkNotNull(inner);
        float dx = (ICON_SIZE - inner.getWidth()) / 2.0f;
        float dy = (ICON_SIZE - inner.getHeight()) / 2.0f;
        String n2 = data.getIconMask();
        Bitmap mask = (n2 == null || (it = INSTANCE.packDrawable(data.getRes(), packPkg, n2)) == null) ? null : MainActivityKt.drawableToBitmap(it, ICON_SIZE);
        if (mask != null) {
            Bitmap tmp = Bitmap.createBitmap(inner.getWidth(), inner.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(tmp, "createBitmap(...)");
            Canvas tc = new Canvas(tmp);
            Bitmap maskScaled = Bitmap.createScaledBitmap(mask, inner.getWidth(), inner.getHeight(), true);
            Intrinsics.checkNotNullExpressionValue(maskScaled, "createScaledBitmap(...)");
            tc.drawBitmap(maskScaled, 0.0f, 0.0f, (Paint) null);
            Paint $this$composeIcon_u24lambda_u2414 = new Paint();
            $this$composeIcon_u24lambda_u2414.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            tc.drawBitmap(inner, 0.0f, 0.0f, $this$composeIcon_u24lambda_u2414);
            canvas.drawBitmap(tmp, dx, dy, (Paint) null);
        } else {
            canvas.drawBitmap(inner, dx, dy, (Paint) null);
        }
        String n3 = data.getIconUpon();
        if (n3 != null && (d = INSTANCE.packDrawable(data.getRes(), packPkg, n3)) != null) {
            d.setBounds(0, 0, ICON_SIZE, ICON_SIZE);
            d.draw(canvas);
        }
        return out;
    }
}
