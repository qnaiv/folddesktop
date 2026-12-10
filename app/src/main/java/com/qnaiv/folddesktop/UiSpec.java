package com.qnaiv.folddesktop;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/qnaiv/folddesktop/UiSpec;", "", "<init>", "()V", "RadiusZone", "Landroidx/compose/ui/unit/Dp;", "getRadiusZone-D9Ej5fM", "()F", "F", "RadiusCard", "getRadiusCard-D9Ej5fM", "RadiusTile", "getRadiusTile-D9Ej5fM", "RadiusInner", "getRadiusInner-D9Ej5fM", "RadiusSheet", "getRadiusSheet-D9Ej5fM", "ImageOutline", "Landroidx/compose/ui/graphics/Color;", "getImageOutline-0d7_KjU", "()J", "J", "Tabular", "Landroidx/compose/ui/text/TextStyle;", "getTabular", "()Landroidx/compose/ui/text/TextStyle;", "HitMin", "getHitMin-D9Ej5fM", "Type", "Motion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UiSpec {
    public static final int $stable = 0;
    public static final UiSpec INSTANCE = new UiSpec();
    private static final float RadiusZone = Dp.m6299constructorimpl(24);
    private static final float RadiusCard = Dp.m6299constructorimpl(20);
    private static final float RadiusTile = Dp.m6299constructorimpl(12);
    private static final float RadiusInner = Dp.m6299constructorimpl(8);
    private static final float RadiusSheet = Dp.m6299constructorimpl(28);
    private static final long ImageOutline = ColorKt.Color(436207616);
    private static final TextStyle Tabular = new TextStyle(0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null);
    private static final float HitMin = Dp.m6299constructorimpl(44);

    private UiSpec() {
    }

    /* JADX INFO: renamed from: getRadiusZone-D9Ej5fM, reason: not valid java name */
    public final float m7476getRadiusZoneD9Ej5fM() {
        return RadiusZone;
    }

    /* JADX INFO: renamed from: getRadiusCard-D9Ej5fM, reason: not valid java name */
    public final float m7472getRadiusCardD9Ej5fM() {
        return RadiusCard;
    }

    /* JADX INFO: renamed from: getRadiusTile-D9Ej5fM, reason: not valid java name */
    public final float m7475getRadiusTileD9Ej5fM() {
        return RadiusTile;
    }

    /* JADX INFO: renamed from: getRadiusInner-D9Ej5fM, reason: not valid java name */
    public final float m7473getRadiusInnerD9Ej5fM() {
        return RadiusInner;
    }

    /* JADX INFO: renamed from: getRadiusSheet-D9Ej5fM, reason: not valid java name */
    public final float m7474getRadiusSheetD9Ej5fM() {
        return RadiusSheet;
    }

    /* JADX INFO: renamed from: getImageOutline-0d7_KjU, reason: not valid java name */
    public final long m7471getImageOutline0d7_KjU() {
        return ImageOutline;
    }

    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/qnaiv/folddesktop/UiSpec$Type;", "", "<init>", "()V", "Display", "Landroidx/compose/ui/unit/TextUnit;", "getDisplay-XSAIIZE", "()J", "J", "Heading", "getHeading-XSAIIZE", "Body", "getBody-XSAIIZE", "Small", "getSmall-XSAIIZE", "Caption", "getCaption-XSAIIZE", "Min", "getMin-XSAIIZE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Type {
        public static final int $stable = 0;
        public static final Type INSTANCE = new Type();
        private static final long Display = TextUnitKt.getSp(26);
        private static final long Heading = TextUnitKt.getSp(15);
        private static final long Body = TextUnitKt.getSp(14);
        private static final long Small = TextUnitKt.getSp(13);
        private static final long Caption = TextUnitKt.getSp(12);
        private static final long Min = TextUnitKt.getSp(11);

        private Type() {
        }

        /* JADX INFO: renamed from: getDisplay-XSAIIZE, reason: not valid java name */
        public final long m7479getDisplayXSAIIZE() {
            return Display;
        }

        /* JADX INFO: renamed from: getHeading-XSAIIZE, reason: not valid java name */
        public final long m7480getHeadingXSAIIZE() {
            return Heading;
        }

        /* JADX INFO: renamed from: getBody-XSAIIZE, reason: not valid java name */
        public final long m7477getBodyXSAIIZE() {
            return Body;
        }

        /* JADX INFO: renamed from: getSmall-XSAIIZE, reason: not valid java name */
        public final long m7482getSmallXSAIIZE() {
            return Small;
        }

        /* JADX INFO: renamed from: getCaption-XSAIIZE, reason: not valid java name */
        public final long m7478getCaptionXSAIIZE() {
            return Caption;
        }

        /* JADX INFO: renamed from: getMin-XSAIIZE, reason: not valid java name */
        public final long m7481getMinXSAIIZE() {
            return Min;
        }
    }

    public final TextStyle getTabular() {
        return Tabular;
    }

    /* JADX INFO: renamed from: getHitMin-D9Ej5fM, reason: not valid java name */
    public final float m7470getHitMinD9Ej5fM() {
        return HitMin;
    }

    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016J\u0012\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/qnaiv/folddesktop/UiSpec$Motion;", "", "<init>", "()V", "Emphasized", "Landroidx/compose/animation/core/Easing;", "getEmphasized", "()Landroidx/compose/animation/core/Easing;", "EaseOutCurve", "getEaseOutCurve", "LARGE_ENTER_MS", "", "LARGE_EXIT_MS", "MENU_ENTER_MS", "SMALL_ENTER_MS", "EXIT_MS", "PRESS_MS", "PRESS_SCALE", "", "EDGE_LAUNCH_MS", "largeEnter", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "T", "largeExit", "menuEnter", "smallEnter", "exitFast", "pressSpec", "pagerSpring", "iconSpring", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Motion {
        public static final int $stable = 0;
        public static final int EDGE_LAUNCH_MS = 300;
        public static final int EXIT_MS = 150;
        public static final int LARGE_ENTER_MS = 450;
        public static final int LARGE_EXIT_MS = 250;
        public static final int MENU_ENTER_MS = 250;
        public static final int PRESS_MS = 150;
        public static final float PRESS_SCALE = 0.96f;
        public static final int SMALL_ENTER_MS = 150;
        public static final Motion INSTANCE = new Motion();
        private static final Easing Emphasized = new CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f);
        private static final Easing EaseOutCurve = EasingFunctionsKt.getEaseOut();

        private Motion() {
        }

        public final Easing getEmphasized() {
            return Emphasized;
        }

        public final Easing getEaseOutCurve() {
            return EaseOutCurve;
        }

        public final <T> FiniteAnimationSpec<T> largeEnter() {
            return AnimationSpecKt.tween$default(LARGE_ENTER_MS, 0, Emphasized, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> largeExit() {
            return AnimationSpecKt.tween$default(250, 0, EaseOutCurve, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> menuEnter() {
            return AnimationSpecKt.tween$default(250, 0, EaseOutCurve, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> smallEnter() {
            return AnimationSpecKt.tween$default(150, 0, EaseOutCurve, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> exitFast() {
            return AnimationSpecKt.tween$default(150, 0, EaseOutCurve, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> pressSpec() {
            return AnimationSpecKt.tween$default(150, 0, EaseOutCurve, 2, null);
        }

        public final <T> FiniteAnimationSpec<T> pagerSpring() {
            return AnimationSpecKt.spring$default(1.0f, 200.0f, null, 4, null);
        }

        public final <T> FiniteAnimationSpec<T> iconSpring() {
            return AnimationSpecKt.spring$default(1.0f, 320.0f, null, 4, null);
        }
    }
}
