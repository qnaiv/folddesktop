package com.qnaiv.folddesktop;

import android.content.Context;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.text.font.FontWeight;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a\u0010\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u001a \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013\u001a\u0015\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001e\u001a\u0014\u0010\u001f\u001a\u00020 *\u00020 2\b\b\u0002\u0010!\u001a\u00020\u0016\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\"²\u0006\n\u0010#\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002"}, d2 = {"c", "Landroidx/compose/ui/graphics/Color;", "hex", "", "(J)J", "ColorThemes", "", "Lcom/qnaiv/folddesktop/ColorTheme;", "getColorThemes", "()Ljava/util/List;", "epaperWeight", "Landroidx/compose/ui/text/font/FontWeight;", "normal", "colorThemeById", "id", "", "applyColorTheme", "", "context", "Landroid/content/Context;", "theme", "persist", "", "loadColorTheme", "colorIsDark", "color", "colorIsDark-8_81llA", "(J)Z", "ledgerColorScheme", "Landroidx/compose/material3/ColorScheme;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;", "pressScale", "Landroidx/compose/ui/Modifier;", "enabled", "app_debug", "pressed", "scale", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ThemeKt {
    private static final List<ColorTheme> ColorThemes;

    private static final long c(long hex) {
        return ColorKt.Color(hex);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        long jC = c(4294703862L);
        long jC2 = c(4294243052L);
        long jC3 = c(4293583826L);
        long jC4 = c(4280098079L);
        long jC5 = c(4283782492L);
        long jC6 = c(4288322208L);
        long jC7 = c(4290922527L);
        long jC8 = c(4288690713L);
        long jC9 = c(4292664544L);
        long jC10 = c(4292664020L);
        long jC11 = c(4287269522L);
        long jC12 = c(4291857000L);
        long jC13 = c(4288319871L);
        long jC14 = c(4293518031L);
        long jC15 = c(4293122750L);
        long jC16 = c(4292649347L);
        long jC17 = c(4294242016L);
        long jC18 = c(4294373089L);
        long jC19 = c(4291412656L);
        long jC20 = c(4290359968L);
        long jC21 = c(4285426273L);
        long jC22 = c(4286346859L);
        long jC23 = c(4294237904L);
        long jC24 = c(4288690713L);
        long jC25 = c(4293322960L);
        long jC26 = c(4285494336L);
        long jC27 = c(4292863468L);
        long jC28 = c(4283721854L);
        long jC29 = c(4293518550L);
        long jC30 = c(4284110412L);
        long jC31 = c(4293912270L);
        long jC32 = c(4287263818L);
        long jC33 = c(4292863468L);
        long jC34 = c(4283721854L);
        long jC35 = c(4293912536L);
        long jC36 = c(4294173395L);
        long jC37 = c(4292995311L);
        long jC38 = c(4293454813L);
        List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293781206L)), Color.m3830boximpl(c(4293447599L)), Color.m3830boximpl(c(4292849550L)), Color.m3830boximpl(c(4291396447L)), Color.m3830boximpl(c(4288690713L))});
        List listListOf2 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293781206L)), Color.m3830boximpl(c(4293447599L)), Color.m3830boximpl(c(4292849550L)), Color.m3830boximpl(c(4291396447L)), Color.m3830boximpl(c(4288690713L))});
        long jC39 = c(4294111462L);
        long jC40 = c(4293716446L);
        long jC41 = c(4284385870L);
        List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293190358L)), Color.m3830boximpl(c(4290958002L)), Color.m3830boximpl(c(4287606396L)), Color.m3830boximpl(c(4284385870L)), Color.m3830boximpl(c(4282149681L))});
        Color[] colorArr = {Color.m3830boximpl(c(4293912530L)), Color.m3830boximpl(c(4292454735L)), Color.m3830boximpl(c(4290083358L))};
        long jC42 = c(4278979599L);
        long jC43 = c(4279900705L);
        long jC44 = c(4280690223L);
        long jC45 = c(4294243052L);
        long jC46 = c(4291808194L);
        long jC47 = c(4288387214L);
        long jC48 = c(4293440331L);
        long jC49 = c(4292452415L);
        long jC50 = c(4281545532L);
        long jC51 = c(4282006084L);
        long jC52 = c(4285426790L);
        long jC53 = c(4291271230L);
        long jC54 = c(4287531648L);
        long jC55 = c(4280690222L);
        long jC56 = c(4282335048L);
        long jC57 = c(4290349621L);
        long jC58 = c(4280163878L);
        long jC59 = c(4279834914L);
        long jC60 = c(4283190360L);
        long jC61 = c(4282400844L);
        long jC62 = c(4288387214L);
        long jC63 = c(4290361006L);
        long jC64 = c(4280951064L);
        long jC65 = c(4292452442L);
        long jC66 = c(4280494622L);
        long jC67 = c(4287869038L);
        long jC68 = c(4280165938L);
        long jC69 = c(4286486453L);
        long jC70 = c(4280689694L);
        long jC71 = c(4288913039L);
        long jC72 = c(4280952087L);
        long jC73 = c(4290945374L);
        long jC74 = c(4280165938L);
        long jC75 = c(4286486453L);
        long jC76 = c(4280689436L);
        long jC77 = c(4281082133L);
        long jC78 = c(4280231731L);
        long jC79 = c(4280429086L);
        List listListOf4 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4280427048L)), Color.m3830boximpl(c(4282594846L)), Color.m3830boximpl(c(4285486890L)), Color.m3830boximpl(c(4289102137L)), Color.m3830boximpl(c(4293440331L))});
        List listListOf5 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4280427048L)), Color.m3830boximpl(c(4282594846L)), Color.m3830boximpl(c(4285486890L)), Color.m3830boximpl(c(4289102137L)), Color.m3830boximpl(c(4293440331L))});
        long jC80 = c(4279966498L);
        long jC81 = c(4279505945L);
        long jC82 = c(4279637531L);
        long jC83 = c(4286558313L);
        List listListOf6 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4280427048L)), Color.m3830boximpl(c(4282594846L)), Color.m3830boximpl(c(4285486890L)), Color.m3830boximpl(c(4289102137L)), Color.m3830boximpl(c(4293440331L))});
        long jC84 = c(4286558313L);
        List listListOf7 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4280427048L)), Color.m3830boximpl(c(4282594846L)), Color.m3830boximpl(c(4285486890L)), Color.m3830boximpl(c(4289102137L)), Color.m3830boximpl(c(4293440331L))});
        List listListOf8 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4280560417L)), Color.m3830boximpl(c(4282012971L)), Color.m3830boximpl(c(4284055613L)), Color.m3830boximpl(c(4286558313L)), Color.m3830boximpl(c(4289318802L))});
        Color[] colorArr2 = {Color.m3830boximpl(c(4280492832L)), Color.m3830boximpl(c(4289102137L)), Color.m3830boximpl(c(4293440331L))};
        long jC85 = c(4294967295L);
        long jC86 = c(4294375153L);
        long jC87 = c(4293190878L);
        long jC88 = c(4279637526L);
        long jC89 = c(4282203450L);
        long jC90 = c(4287269508L);
        long jC91 = c(4290922527L);
        long jC92 = c(4288690713L);
        long jC93 = c(4292598740L);
        long jC94 = c(4292796120L);
        long jC95 = c(4287269508L);
        long jC96 = c(4291857000L);
        long jC97 = c(4287269508L);
        long jC98 = c(4293717224L);
        long jC99 = c(4292598740L);
        long jC100 = c(4292649347L);
        long jC101 = c(4294375153L);
        long jC102 = c(4294243567L);
        long jC103 = c(4291217087L);
        long jC104 = c(4289901226L);
        long jC105 = c(4285427304L);
        long jC106 = c(4283782479L);
        long jC107 = c(4294437088L);
        long jC108 = c(4288690713L);
        long jC109 = c(4293980394L);
        long jC110 = c(4283782479L);
        long jC111 = c(4293914602L);
        long jC112 = c(4282203450L);
        long jC113 = c(4293980396L);
        long jC114 = c(4283782479L);
        long jC115 = c(4293980394L);
        long jC116 = c(4283782479L);
        long jC117 = c(4293914602L);
        long jC118 = c(4282203450L);
        long jC119 = c(4293980136L);
        long jC120 = c(4294437088L);
        long jC121 = c(4293914602L);
        long jC122 = c(4293980394L);
        List listListOf9 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293717224L)), Color.m3830boximpl(c(4291217087L)), Color.m3830boximpl(c(4287532678L)), Color.m3830boximpl(c(4283190342L)), Color.m3830boximpl(c(4279637526L))});
        List listListOf10 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293717224L)), Color.m3830boximpl(c(4291217087L)), Color.m3830boximpl(c(4287532678L)), Color.m3830boximpl(c(4283190342L)), Color.m3830boximpl(c(4279637526L))});
        long jC123 = c(4294375153L);
        long jC124 = c(4293914601L);
        long jC125 = c(4294967295L);
        long jC126 = c(4279637526L);
        List listListOf11 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293717224L)), Color.m3830boximpl(c(4291217087L)), Color.m3830boximpl(c(4287532678L)), Color.m3830boximpl(c(4283190342L)), Color.m3830boximpl(c(4279637526L))});
        long jC127 = c(4279637526L);
        List listListOf12 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4293717224L)), Color.m3830boximpl(c(4291217087L)), Color.m3830boximpl(c(4287532678L)), Color.m3830boximpl(c(4283190342L)), Color.m3830boximpl(c(4279637526L))});
        Color[] colorArr3 = {Color.m3830boximpl(c(4294371809L)), Color.m3830boximpl(c(4292778614L)), Color.m3830boximpl(c(4290922527L))};
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        long jC128 = c(4293520867L);
        long jC129 = c(4292929488L);
        long jC130 = c(4291549362L);
        long jC131 = c(4280299551L);
        long jC132 = c(4282470973L);
        long jC133 = c(4286351986L);
        long jC134 = c(4290346790L);
        long jC135 = c(4288046620L);
        long jC136 = c(4291548606L);
        long jC137 = c(4290957232L);
        long jC138 = c(4286351986L);
        long jC139 = c(4292062306L);
        long jC140 = c(4287272568L);
        long jC141 = c(4292666572L);
        long jC142 = c(4291548606L);
        long jC143 = c(4291667036L);
        long jC144 = c(4293192402L);
        long jC145 = c(4293652703L);
        long jC146 = c(4289642135L);
        long jC147 = c(4288458371L);
        long jC148 = c(4284115794L);
        long jC149 = c(4285035870L);
        long jC150 = c(4294109134L);
        long jC151 = c(4289231679L);
        long jC152 = c(4293061330L);
        long jC153 = c(4284381756L);
        long jC154 = c(4292929756L);
        long jC155 = c(4284379747L);
        long jC156 = c(4293454552L);
        long jC157 = c(4284244556L);
        long jC158 = c(4293978316L);
        long jC159 = c(4287263818L);
        long jC160 = c(4292929756L);
        long jC161 = c(4284379747L);
        long jC162 = c(4293061330L);
        long jC163 = c(4294109134L);
        long jC164 = c(4292929756L);
        long jC165 = c(4293323988L);
        List listListOf13 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292798162L)), Color.m3830boximpl(c(4289971868L)), Color.m3830boximpl(c(4286358367L)), Color.m3830boximpl(c(4283333178L)), Color.m3830boximpl(c(4281225762L))});
        List listListOf14 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292798162L)), Color.m3830boximpl(c(4289971868L)), Color.m3830boximpl(c(4286358367L)), Color.m3830boximpl(c(4283333178L)), Color.m3830boximpl(c(4281225762L))});
        long jC166 = c(4292929488L);
        long jC167 = c(4292272322L);
        long jC168 = c(4294770168L);
        long jC169 = c(4283333178L);
        List listListOf15 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292798162L)), Color.m3830boximpl(c(4289971868L)), Color.m3830boximpl(c(4286358367L)), Color.m3830boximpl(c(4283333178L)), Color.m3830boximpl(c(4281225762L))});
        long jC170 = c(4283333178L);
        List listListOf16 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292798162L)), Color.m3830boximpl(c(4289971868L)), Color.m3830boximpl(c(4286358367L)), Color.m3830boximpl(c(4283333178L)), Color.m3830boximpl(c(4281225762L))});
        Color[] colorArr4 = {Color.m3830boximpl(c(4293584331L)), Color.m3830boximpl(c(4292062306L)), Color.m3830boximpl(c(4290346790L))};
        DefaultConstructorMarker defaultConstructorMarker = null;
        List list = null;
        boolean z = false;
        Object[] objArr4 = 0 == true ? 1 : 0;
        long jC171 = c(4293586162L);
        long jC172 = c(4292994545L);
        long jC173 = c(4291416808L);
        long jC174 = c(4280099906L);
        long jC175 = c(4282271591L);
        long jC176 = c(4286482339L);
        long jC177 = c(4281295544L);
        long jC178 = c(4280503956L);
        long jC179 = c(4291218653L);
        long jC180 = c(4290758618L);
        long jC181 = c(4286482339L);
        long jC182 = c(4287869148L);
        long jC183 = c(4287272108L);
        long jC184 = c(4292665838L);
        long jC185 = c(4291218653L);
        long jC186 = c(4289315044L);
        long jC187 = c(4293191923L);
        long jC188 = c(4293718006L);
        long jC189 = c(4289311950L);
        long jC190 = c(4288128452L);
        long jC191 = c(4284114052L);
        long jC192 = c(4285035407L);
        long jC193 = c(4294174680L);
        long jC194 = c(4289231703L);
        long jC195 = c(4293192668L);
        long jC196 = c(4285302112L);
        long jC197 = c(4292798450L);
        long jC198 = c(4283723919L);
        long jC199 = c(4293388514L);
        long jC200 = c(4284243541L);
        long jC201 = c(4293912786L);
        long jC202 = c(4287001676L);
        long jC203 = c(4292798450L);
        long jC204 = c(4283723919L);
        long jC205 = c(4293126896L);
        long jC206 = c(4294174168L);
        long jC207 = c(4292798450L);
        long jC208 = c(4293061596L);
        List listListOf17 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292402926L)), Color.m3830boximpl(c(4289904352L)), Color.m3830boximpl(c(4286354374L)), Color.m3830boximpl(c(4283066028L)), Color.m3830boximpl(c(4280957046L))});
        List listListOf18 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292402926L)), Color.m3830boximpl(c(4289904352L)), Color.m3830boximpl(c(4286354374L)), Color.m3830boximpl(c(4283066028L)), Color.m3830boximpl(c(4280957046L))});
        long jC209 = c(4292994545L);
        long jC210 = c(4292402926L);
        long jC211 = c(4294967295L);
        long jC212 = c(4285437886L);
        List listListOf19 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292863216L)), Color.m3830boximpl(c(4289904352L)), Color.m3830boximpl(c(4286354374L)), Color.m3830boximpl(c(4282998694L)), Color.m3830boximpl(c(4280957046L))});
        long jC213 = c(4285437886L);
        List listListOf20 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4292863216L)), Color.m3830boximpl(c(4289904352L)), Color.m3830boximpl(c(4286354374L)), Color.m3830boximpl(c(4282998694L)), Color.m3830boximpl(c(4280957046L))});
        Color[] colorArr5 = {Color.m3830boximpl(c(4293781717L)), Color.m3830boximpl(c(4291797326L)), Color.m3830boximpl(c(4288312362L))};
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        long jC214 = c(4294967295L);
        long jC215 = c(4294967295L);
        long jC216 = c(4294967295L);
        long jC217 = c(4278190080L);
        long jC218 = c(4278190080L);
        long jC219 = c(4278190080L);
        long jC220 = c(4278190080L);
        long jC221 = c(4278190080L);
        long jC222 = c(4278190080L);
        long jC223 = c(4278190080L);
        long jC224 = c(4278190080L);
        long jC225 = c(4278190080L);
        long jC226 = c(4278190080L);
        long jC227 = c(4294967295L);
        long jC228 = c(4278190080L);
        long jC229 = c(4278190080L);
        long jC230 = c(4294967295L);
        long jC231 = c(4294967295L);
        long jC232 = c(4278190080L);
        long jC233 = c(4278190080L);
        long jC234 = c(4278190080L);
        long jC235 = c(4278190080L);
        long jC236 = c(4294967295L);
        long jC237 = c(4278190080L);
        long jC238 = c(4294967295L);
        long jC239 = c(4278190080L);
        long jC240 = c(4294967295L);
        long jC241 = c(4278190080L);
        long jC242 = c(4294967295L);
        long jC243 = c(4278190080L);
        long jC244 = c(4294967295L);
        long jC245 = c(4278190080L);
        long jC246 = c(4294967295L);
        long jC247 = c(4278190080L);
        long jC248 = c(4294967295L);
        long jC249 = c(4294967295L);
        long jC250 = c(4294967295L);
        long jC251 = c(4294967295L);
        List listListOf21 = CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4294967295L)), Color.m3830boximpl(c(4292467161L)), Color.m3830boximpl(c(4288914339L)), Color.m3830boximpl(c(4284045657L)), Color.m3830boximpl(c(4278190080L))});
        Color[] colorArr6 = {Color.m3830boximpl(c(4294967295L)), Color.m3830boximpl(c(4292467161L)), Color.m3830boximpl(c(4288914339L)), Color.m3830boximpl(c(4284045657L)), Color.m3830boximpl(c(4278190080L))};
        boolean z2 = true;
        ColorThemes = CollectionsKt.listOf((Object[]) new ColorTheme[]{new ColorTheme("kinari", "生成り", jC, jC2, jC3, jC4, jC5, jC6, jC7, jC8, jC9, jC10, jC11, jC12, jC13, jC14, jC15, jC16, jC17, jC18, jC19, jC20, jC21, jC22, jC23, jC24, jC25, jC26, jC27, jC28, jC29, jC30, jC31, jC32, jC33, jC34, jC35, jC36, jC37, jC38, listListOf, listListOf2, jC39, jC40, 0L, jC41, listListOf3, 0L, null, null, CollectionsKt.listOf((Object[]) colorArr), 0L, false, false, 0, 3903488, null), new ColorTheme("dark", "ダーク琥珀", jC42, jC43, jC44, jC45, jC46, jC47, jC48, jC49, jC50, jC51, jC52, jC53, jC54, jC55, jC56, jC57, jC58, jC59, jC60, jC61, jC62, jC63, jC64, jC65, jC66, jC67, jC68, jC69, jC70, jC71, jC72, jC73, jC74, jC75, jC76, jC77, jC78, jC79, listListOf4, listListOf5, jC80, jC81, jC82, jC83, listListOf6, jC84, listListOf7, listListOf8, CollectionsKt.listOf((Object[]) colorArr2), c(4294243052L), false, false, 0, 3145728, null), new ColorTheme("paper", "純白＋墨", jC85, jC86, jC87, jC88, jC89, jC90, jC91, jC92, jC93, jC94, jC95, jC96, jC97, jC98, jC99, jC100, jC101, jC102, jC103, jC104, jC105, jC106, jC107, jC108, jC109, jC110, jC111, jC112, jC113, jC114, jC115, jC116, jC117, jC118, jC119, jC120, jC121, jC122, listListOf9, listListOf10, jC123, jC124, jC125, jC126, listListOf11, jC127, listListOf12, null, CollectionsKt.listOf((Object[]) colorArr3), c(4279637526L), false, objArr2, objArr3, 3276800, objArr), new ColorTheme("forest", "森", jC128, jC129, jC130, jC131, jC132, jC133, jC134, jC135, jC136, jC137, jC138, jC139, jC140, jC141, jC142, jC143, jC144, jC145, jC146, jC147, jC148, jC149, jC150, jC151, jC152, jC153, jC154, jC155, jC156, jC157, jC158, jC159, jC160, jC161, jC162, jC163, jC164, jC165, listListOf13, listListOf14, jC166, jC167, jC168, jC169, listListOf15, jC170, listListOf16, list, CollectionsKt.listOf((Object[]) colorArr4), c(4280299551L), false, z, objArr4, 3276800, defaultConstructorMarker), new ColorTheme("indigo", "藍", jC171, jC172, jC173, jC174, jC175, jC176, jC177, jC178, jC179, jC180, jC181, jC182, jC183, jC184, jC185, jC186, jC187, jC188, jC189, jC190, jC191, jC192, jC193, jC194, jC195, jC196, jC197, jC198, jC199, jC200, jC201, jC202, jC203, jC204, jC205, jC206, jC207, jC208, listListOf17, listListOf18, jC209, jC210, jC211, jC212, listListOf19, jC213, listListOf20, null, CollectionsKt.listOf((Object[]) colorArr5), 0L, false, objArr6, objArr7, 3801088, objArr5), new ColorTheme("epaper", "電子ペーパー", jC214, jC215, jC216, jC217, jC218, jC219, jC220, jC221, jC222, jC223, jC224, jC225, jC226, jC227, jC228, jC229, jC230, jC231, jC232, jC233, jC234, jC235, jC236, jC237, jC238, jC239, jC240, jC241, jC242, jC243, jC244, jC245, jC246, jC247, jC248, jC249, jC250, jC251, listListOf21, CollectionsKt.listOf((Object[]) colorArr6), 0L, 0L, 0L, 0L, null, 0L, null, list, null, 0L, true, z, 0 == true ? 1 : 0, 3144704, defaultConstructorMarker), new ColorTheme("eink2", "eink テーマ2", c(4294374378L), c(4294835189L), c(4294374378L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4294835189L), c(4279308561L), c(4279308561L), c(4294835189L), c(4294374378L), c(4279308561L), c(4279308561L), c(4279308561L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294835189L), c(4279308561L), c(4294374378L), c(4294374378L), c(4294374378L), c(4294374378L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4294835189L)), Color.m3830boximpl(c(4293453016L)), Color.m3830boximpl(c(4290360484L)), Color.m3830boximpl(c(4285426270L)), Color.m3830boximpl(c(4279308561L))}), CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4294835189L)), Color.m3830boximpl(c(4293453016L)), Color.m3830boximpl(c(4290360484L)), Color.m3830boximpl(c(4285426270L)), Color.m3830boximpl(c(4279308561L))}), c(4294835189L), c(4294374378L), c(4294835189L), c(4279308561L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4294835189L)), Color.m3830boximpl(c(4293453016L)), Color.m3830boximpl(c(4290360484L)), Color.m3830boximpl(c(4285426270L)), Color.m3830boximpl(c(4279308561L))}), c(4279308561L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(c(4294835189L)), Color.m3830boximpl(c(4293453016L)), Color.m3830boximpl(c(4290360484L)), Color.m3830boximpl(c(4285426270L)), Color.m3830boximpl(c(4279308561L))}), null, 0 == true ? 1 : 0, 0L, z2, z2, 0, 917504, 0 == true ? 1 : 0)});
    }

    public static final List<ColorTheme> getColorThemes() {
        return ColorThemes;
    }

    public static /* synthetic */ FontWeight epaperWeight$default(FontWeight fontWeight, int i, Object obj) {
        if ((i & 1) != 0) {
            fontWeight = FontWeight.INSTANCE.getNormal();
        }
        return epaperWeight(fontWeight);
    }

    public static final FontWeight epaperWeight(FontWeight normal) {
        Intrinsics.checkNotNullParameter(normal, "normal");
        return ThemeState.INSTANCE.getEpaper() ? FontWeight.INSTANCE.getBold() : normal;
    }

    public static final ColorTheme colorThemeById(String id) {
        Object element$iv;
        ColorTheme it;
        Iterable $this$firstOrNull$iv = ColorThemes;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ColorTheme) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        ColorTheme colorTheme = (ColorTheme) element$iv;
        return colorTheme == null ? ColorThemes.get(0) : colorTheme;
    }

    public static /* synthetic */ void applyColorTheme$default(Context context, ColorTheme colorTheme, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        applyColorTheme(context, colorTheme, z);
    }

    public static final void applyColorTheme(Context context, ColorTheme theme, boolean persist) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Ledger.INSTANCE.m7170setPaper8_81llA(theme.m6684getPaper0d7_KjU());
        Ledger.INSTANCE.m7165setInk8_81llA(theme.m6679getInk0d7_KjU());
        Ledger.INSTANCE.m7178setSub8_81llA(theme.m6691getSub0d7_KjU());
        Ledger.INSTANCE.m7166setMuted8_81llA(theme.m6680getMuted0d7_KjU());
        Ledger.INSTANCE.m7162setHair8_81llA(theme.m6676getHair0d7_KjU());
        Ledger.INSTANCE.m7141setAccent8_81llA(theme.m6653getAccent0d7_KjU());
        Ledger.INSTANCE.m7159setDark8_81llA(theme.m6670getDark0d7_KjU());
        Ledger.INSTANCE.m7171setPast8_81llA(theme.m6685getPast0d7_KjU());
        Ledger.INSTANCE.m7180setTick8_81llA(theme.m6694getTick0d7_KjU());
        Ledger.INSTANCE.m7143setBarFill8_81llA(theme.m6654getBarFill0d7_KjU());
        Ledger.INSTANCE.m7144setBarTrack8_81llA(theme.m6655getBarTrack0d7_KjU());
        Ledger.INSTANCE.m7172setRail8_81llA(theme.m6686getRail0d7_KjU());
        Ledger.INSTANCE.m7179setSubBar8_81llA(theme.m6692getSubBar0d7_KjU());
        Ledger.INSTANCE.m7153setChipNotifBg8_81llA(theme.m6664getChipNotifBg0d7_KjU());
        Ledger.INSTANCE.m7154setChipNotifLine8_81llA(theme.m6665getChipNotifLine0d7_KjU());
        Ledger.INSTANCE.m7155setChipPhotoBg8_81llA(theme.m6666getChipPhotoBg0d7_KjU());
        Ledger.INSTANCE.m7156setChipPhotoLine8_81llA(theme.m6667getChipPhotoLine0d7_KjU());
        Ledger.INSTANCE.m7147setChipEventBg8_81llA(theme.m6658getChipEventBg0d7_KjU());
        Ledger.INSTANCE.m7148setChipEventLine8_81llA(theme.m6659getChipEventLine0d7_KjU());
        Ledger.INSTANCE.m7157setChipUseBg8_81llA(theme.m6668getChipUseBg0d7_KjU());
        Ledger.INSTANCE.m7158setChipUseLine8_81llA(theme.m6669getChipUseLine0d7_KjU());
        Ledger.INSTANCE.m7149setChipMoveBg8_81llA(theme.m6660getChipMoveBg0d7_KjU());
        Ledger.INSTANCE.m7150setChipMoveLine8_81llA(theme.m6661getChipMoveLine0d7_KjU());
        Ledger.INSTANCE.m7151setChipNightBg8_81llA(theme.m6662getChipNightBg0d7_KjU());
        Ledger.INSTANCE.m7152setChipNightLine8_81llA(theme.m6663getChipNightLine0d7_KjU());
        Ledger.INSTANCE.m7174setSetChipDisplayBg8_81llA(theme.m6687getSetChipDisplayBg0d7_KjU());
        Ledger.INSTANCE.m7175setSetChipFocusBg8_81llA(theme.m6688getSetChipFocusBg0d7_KjU());
        Ledger.INSTANCE.m7176setSetChipPermBg8_81llA(theme.m6689getSetChipPermBg0d7_KjU());
        Ledger.INSTANCE.m7177setSetChipUpdateBg8_81llA(theme.m6690getSetChipUpdateBg0d7_KjU());
        Ledger.INSTANCE.m7142setAreaSurface8_81llA(theme.m6693getSurface0d7_KjU());
        Ledger.INSTANCE.m7163setHairOnSurface8_81llA(theme.m6677getHairOnSurface0d7_KjU());
        Ledger.INSTANCE.m7173setSandDeep8_81llA(theme.m6671getDeep0d7_KjU());
        Ledger.INSTANCE.m7161setFolderFrame8_81llA(theme.m6673getFolderFrame0d7_KjU());
        Ledger.INSTANCE.m7164setIconFrame8_81llA(theme.m6678getIconFrame0d7_KjU());
        Ledger.INSTANCE.m7181setTimeText8_81llA(theme.m6695getTimeText0d7_KjU());
        Ledger.INSTANCE.m7145setBodyText8_81llA(theme.m6656getBodyText0d7_KjU());
        Ledger.INSTANCE.m7169setPanelTint8_81llA(theme.m6683getPanelTint0d7_KjU());
        Ledger.INSTANCE.m7167setNightSpanBg8_81llA(theme.m6681getNightSpanBg0d7_KjU());
        Ledger.INSTANCE.m7182setZoneSurface8_81llA(theme.m6696getZoneSurface0d7_KjU());
        Ledger.INSTANCE.m7168setPanelSurface8_81llA(theme.m6682getPanelSurface0d7_KjU());
        Ledger.INSTANCE.m7146setCardBg8_81llA(theme.m6657getCardBg0d7_KjU());
        Ledger.INSTANCE.m7160setFocusBand8_81llA(theme.m6672getFocusBand0d7_KjU());
        FocusUiKt.setHeatColors(theme.getHeatDetail());
        FocusUiKt.setHomeHeatColors(theme.getHeatHome());
        FocusUiKt.setGrassHomeColors(theme.getGrassHome());
        FocusUiKt.m7055setHabitGreen8_81llA(theme.m6675getHabitGreen0d7_KjU());
        FocusUiKt.setHabitGrassColors(theme.getHabitGrass());
        FocusUiKt.setGrassFocusColors(theme.getGrassFocus());
        FocusUiKt.setGrassHabitColors(theme.getGrassHabit());
        FocusUiKt.m7054setGrassTodayRingColor8_81llA(theme.m6674getGrassTodayRing0d7_KjU());
        ThemeState.INSTANCE.setCurrentId(theme.getId());
        ThemeState.INSTANCE.setEpaper(theme.getEpaper());
        ThemeState.INSTANCE.setEink2(theme.getEink2());
        if (persist) {
            Prefs prefs = new Prefs(context);
            prefs.putString("color_theme", theme.getId());
            prefs.putLong("paper_argb", ((long) ColorKt.m3894toArgb8_81llA(theme.m6684getPaper0d7_KjU())) & 4294967295L);
        }
    }

    public static final void loadColorTheme(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Prefs prefs = new Prefs(context);
        String id = prefs.getString("color_theme", null);
        if (id != null) {
            Iterable $this$any$iv = ColorThemes;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        ColorTheme it2 = (ColorTheme) element$iv;
                        if (Intrinsics.areEqual(it2.getId(), id)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                applyColorTheme(context, colorThemeById(id), false);
                return;
            } else {
                applyColorTheme(context, ColorThemes.get(0), true);
                return;
            }
        }
        Ledger.INSTANCE.m7170setPaper8_81llA(ColorKt.Color(prefs.getLong("paper_argb", 4294703862L)));
        ThemeState.INSTANCE.setCurrentId("kinari");
        ThemeState.INSTANCE.setEpaper(false);
        ThemeState.INSTANCE.setEink2(false);
    }

    /* JADX INFO: renamed from: colorIsDark-8_81llA, reason: not valid java name */
    public static final boolean m7469colorIsDark8_81llA(long color) {
        return ((Color.m3846getRedimpl(color) * 0.299f) + (Color.m3845getGreenimpl(color) * 0.587f)) + (Color.m3843getBlueimpl(color) * 0.114f) < 0.5f;
    }

    public static final ColorScheme ledgerColorScheme(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1343590873);
        ComposerKt.sourceInformation($composer, "C(ledgerColorScheme):Theme.kt#xib241");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1343590873, $changed, -1, "com.qnaiv.folddesktop.ledgerColorScheme (Theme.kt:699)");
        }
        ColorScheme base = m7469colorIsDark8_81llA(Ledger.INSTANCE.m7128getPaper0d7_KjU()) ? ColorSchemeKt.m1611darkColorSchemeCXl9yA$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null) : ColorSchemeKt.m1615lightColorSchemeCXl9yA$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        long onAccent = m7469colorIsDark8_81llA(Ledger.INSTANCE.m7099getAccent0d7_KjU()) ? Color.INSTANCE.m3877getWhite0d7_KjU() : ColorKt.Color(4280097815L);
        long jM7099getAccent0d7_KjU = Ledger.INSTANCE.m7099getAccent0d7_KjU();
        long jM7117getDark0d7_KjU = Ledger.INSTANCE.m7117getDark0d7_KjU();
        long jM7118getFocusBand0d7_KjU = Ledger.INSTANCE.m7118getFocusBand0d7_KjU();
        long jM7128getPaper0d7_KjU = Ledger.INSTANCE.m7128getPaper0d7_KjU();
        long jM7123getInk0d7_KjU = Ledger.INSTANCE.m7123getInk0d7_KjU();
        long jM7128getPaper0d7_KjU2 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
        long jM7123getInk0d7_KjU2 = Ledger.INSTANCE.m7123getInk0d7_KjU();
        long jM7100getAreaSurface0d7_KjU = Ledger.INSTANCE.m7100getAreaSurface0d7_KjU();
        long jM7136getSub0d7_KjU = Ledger.INSTANCE.m7136getSub0d7_KjU();
        long jM7128getPaper0d7_KjU3 = Ledger.INSTANCE.m7128getPaper0d7_KjU();
        ColorScheme colorSchemeM1567copyCXl9yA$default = ColorScheme.m1567copyCXl9yA$default(base, jM7099getAccent0d7_KjU, onAccent, 0L, 0L, 0L, jM7117getDark0d7_KjU, onAccent, 0L, 0L, jM7118getFocusBand0d7_KjU, onAccent, 0L, 0L, jM7128getPaper0d7_KjU, jM7123getInk0d7_KjU, jM7128getPaper0d7_KjU2, jM7123getInk0d7_KjU2, jM7100getAreaSurface0d7_KjU, jM7136getSub0d7_KjU, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Ledger.INSTANCE.m7120getHair0d7_KjU(), Ledger.INSTANCE.m7121getHairOnSurface0d7_KjU(), Color.INSTANCE.m3866getBlack0d7_KjU(), 0L, 0L, Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), Ledger.INSTANCE.m7128getPaper0d7_KjU(), Ledger.INSTANCE.m7100getAreaSurface0d7_KjU(), Ledger.INSTANCE.m7128getPaper0d7_KjU(), jM7128getPaper0d7_KjU3, 1677203868, 0, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return colorSchemeM1567copyCXl9yA$default;
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.ThemeKt$pressScale$1, reason: invalid class name */
    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $enabled;

        AnonymousClass1(boolean z) {
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(-732617591);
            ComposerKt.sourceInformation($composer, "C851@38409L34,852@38465L256,862@38762L34,863@38829L254:Theme.kt#xib241");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-732617591, $changed, -1, "com.qnaiv.folddesktop.pressScale.<anonymous> (Theme.kt:850)");
            }
            if (!this.$enabled || ThemeState.INSTANCE.getEpaper()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return composed;
            }
            $composer.startReplaceGroup(1073583013);
            ComposerKt.sourceInformation($composer, "CC(remember):Theme.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState pressed$delegate = (MutableState) value$iv;
            $composer.endReplaceGroup();
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(invoke$lambda$1(pressed$delegate) ? 0.96f : 1.0f, UiSpec.Motion.INSTANCE.pressSpec(), 0.0f, "pressScale", null, $composer, 3072, 20);
            $composer.startReplaceGroup(1073594309);
            ComposerKt.sourceInformation($composer, "CC(remember):Theme.kt#9igjgp");
            boolean invalid$iv = $composer.changed(stateAnimateFloatAsState);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.ThemeKt$pressScale$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ThemeKt.AnonymousClass1.invoke$lambda$5$lambda$4(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) value$iv2);
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(1073596673);
            ComposerKt.sourceInformation($composer, "CC(remember):Theme.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new ThemeKt$pressScale$1$2$1(pressed$delegate, null);
                $composer.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierPointerInput;
        }

        private static final boolean invoke$lambda$1(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final float invoke$lambda$3(State<Float> state) {
            Object thisObj$iv = state.getValue();
            return ((Number) thisObj$iv).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(State $scale$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setScaleX(invoke$lambda$3($scale$delegate));
            graphicsLayer.setScaleY(invoke$lambda$3($scale$delegate));
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Modifier pressScale$default(Modifier modifier, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return pressScale(modifier, z);
    }

    public static final Modifier pressScale(Modifier $this$pressScale, boolean enabled) {
        Intrinsics.checkNotNullParameter($this$pressScale, "<this>");
        return ComposedModifierKt.composed$default($this$pressScale, null, new AnonymousClass1(enabled), 1, null);
    }
}
