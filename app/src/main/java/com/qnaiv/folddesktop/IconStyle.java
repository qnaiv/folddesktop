package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: NowHome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\t\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\rJ\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/qnaiv/folddesktop/IconStyle;", "", "<init>", "()V", "<set-?>", "Lcom/qnaiv/folddesktop/IconShape;", "shape", "getShape", "()Lcom/qnaiv/folddesktop/IconShape;", "setShape", "(Lcom/qnaiv/folddesktop/IconShape;)V", "shape$delegate", "Landroidx/compose/runtime/MutableState;", "", "frame", "getFrame", "()Z", "setFrame", "(Z)V", "frame$delegate", "loaded", "load", "", "context", "Landroid/content/Context;", "reload", "s", DebugKt.DEBUG_PROPERTY_VALUE_ON, "shapeFor", "Landroidx/compose/ui/graphics/Shape;", "size", "Landroidx/compose/ui/unit/Dp;", "shapeFor-0680j_4", "(F)Landroidx/compose/ui/graphics/Shape;", "shapeOf", "kind", "shapeOf-3ABfNKs", "(Lcom/qnaiv/folddesktop/IconShape;F)Landroidx/compose/ui/graphics/Shape;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IconStyle {
    private static boolean loaded;
    public static final IconStyle INSTANCE = new IconStyle();

    /* JADX INFO: renamed from: shape$delegate, reason: from kotlin metadata */
    private static final MutableState shape = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IconShape.ROUNDED, null, 2, null);

    /* JADX INFO: renamed from: frame$delegate, reason: from kotlin metadata */
    private static final MutableState frame = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: NowHome.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IconShape.values().length];
            try {
                iArr[IconShape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[IconShape.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[IconShape.ROUNDED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private IconStyle() {
    }

    public final IconShape getShape() {
        State $this$getValue$iv = shape;
        return (IconShape) $this$getValue$iv.getValue();
    }

    public final void setShape(IconShape iconShape) {
        Intrinsics.checkNotNullParameter(iconShape, "<set-?>");
        MutableState $this$setValue$iv = shape;
        $this$setValue$iv.setValue(iconShape);
    }

    public final boolean getFrame() {
        State $this$getValue$iv = frame;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setFrame(boolean z) {
        MutableState $this$setValue$iv = frame;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final void load(Context context) {
        IconShape iconShape;
        Intrinsics.checkNotNullParameter(context, "context");
        if (loaded) {
            return;
        }
        loaded = true;
        Prefs p = new Prefs(context);
        String string = p.getString("icon_shape", "rounded");
        if (Intrinsics.areEqual(string, "circle")) {
            iconShape = IconShape.CIRCLE;
        } else {
            iconShape = Intrinsics.areEqual(string, "square") ? IconShape.SQUARE : IconShape.ROUNDED;
        }
        setShape(iconShape);
        setFrame(p.getBool("icon_frame", false));
    }

    public final void reload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        loaded = false;
        load(context);
    }

    public final void setShape(Context context, IconShape s) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        setShape(s);
        Prefs prefs = new Prefs(context);
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                str = "circle";
                break;
            case 2:
                str = "square";
                break;
            case 3:
                str = "rounded";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        prefs.putString("icon_shape", str);
    }

    public final void setFrame(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        setFrame(on);
        new Prefs(context).putBool("icon_frame", on);
    }

    /* JADX INFO: renamed from: shapeFor-0680j_4, reason: not valid java name */
    public final Shape m7081shapeFor0680j_4(float size) {
        switch (WhenMappings.$EnumSwitchMapping$0[getShape().ordinal()]) {
            case 1:
                return RoundedCornerShapeKt.getCircleShape();
            case 2:
                return RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(2));
            case 3:
                float arg0$iv = UiSpec.INSTANCE.m7475getRadiusTileD9Ej5fM();
                float other$iv = Dp.m6299constructorimpl(46);
                return RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(size * (arg0$iv / other$iv)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: shapeOf-3ABfNKs, reason: not valid java name */
    public final Shape m7082shapeOf3ABfNKs(IconShape kind, float size) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return RoundedCornerShapeKt.getCircleShape();
            case 2:
                return RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(2));
            case 3:
                float arg0$iv = UiSpec.INSTANCE.m7475getRadiusTileD9Ej5fM();
                float other$iv = Dp.m6299constructorimpl(46);
                return RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6299constructorimpl(size * (arg0$iv / other$iv)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
