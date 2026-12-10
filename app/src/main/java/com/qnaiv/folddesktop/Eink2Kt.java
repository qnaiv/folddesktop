package com.qnaiv.folddesktop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import androidx.activity.compose.BackHandlerKt;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Eink2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\r\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\b\u001a]\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a*\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0002\b\u001fH\u0007¢\u0006\u0002\u0010 \u001a\u0017\u0010!\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\"\u001ae\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020&2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\b\b\u0002\u0010(\u001a\u00020)2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\n0*¢\u0006\u0002\b,¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0004\b-\u0010.\u001a\u0089\u0001\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\u00142\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\f042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\b\b\u0002\u00109\u001a\u00020)H\u0007¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010<\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010=\u001a=\u0010>\u001a\u00020\n2\u0018\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0@042\b\b\u0002\u0010A\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020)H\u0007¢\u0006\u0004\bB\u0010C\u001a+\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\f2\u0006\u0010F\u001a\u00020&2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0003¢\u0006\u0002\u0010H\u001a\u001d\u0010I\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010F\u001a\u00020&H\u0003¢\u0006\u0002\u0010J\u001a\u0017\u0010K\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\"\u001a\u001f\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u00142\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010N\u001a\u0014\u0010O\u001a\u00020\n*\u00020P2\u0006\u0010M\u001a\u00020\u0014H\u0002\u001a(\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140R2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T04H\u0002\u001a/\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020\u00142\u0006\u0010X\u001a\u00020&2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010Y\u001aK\u0010Z\u001a\u00020\n2\u0018\u0010[\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140R2\u0006\u0010\\\u001a\u00020\u00142\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001eH\u0003¢\u0006\u0002\u0010^\u001a*\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140i\u001a5\u0010j\u001a\u00020\n2\u0006\u0010k\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010l\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010F\u001a\u00020&H\u0007¢\u0006\u0002\u0010m\u001a¸\u0002\u0010n\u001a\u00020\n2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020g042\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\f042\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r042\u000e\b\u0002\u0010s\u001a\b\u0012\u0004\u0012\u00020t042\u0006\u0010u\u001a\u00020&2\u0006\u0010v\u001a\u00020\u00142\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0018\u0010y\u001a\u0014\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0R2\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\n0*2\u0014\b\u0002\u0010{\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\n0*2\u001a\b\u0002\u0010|\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f04\u0012\u0004\u0012\u00020\n0*2\u000e\b\u0002\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\u000e\b\u0002\u0010~\u001a\b\u0012\u0004\u0012\u00020\f042\u000e\b\u0002\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\f042\u0015\b\u0002\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0015\b\u0002\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\n0*H\u0007¢\u0006\u0003\u0010\u0082\u0001\u001a©\u0002\u0010\u0083\u0001\u001a\u00020\n2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020g042\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\f042\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r042\f\u0010s\u001a\b\u0012\u0004\u0012\u00020t042\u0006\u0010u\u001a\u00020&2\u0006\u0010v\u001a\u00020\u00142\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0018\u0010y\u001a\u0014\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0R2\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\n0*2\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\n0*2\u0018\u0010|\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f04\u0012\u0004\u0012\u00020\n0*2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\f042\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\f042\u0013\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0013\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\n0*H\u0003¢\u0006\u0003\u0010\u0084\u0001\u001a¥\u0001\u0010\u0085\u0001\u001a\u00020\n2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u0001042\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\f042\t\b\u0002\u0010\u0088\u0001\u001a\u00020)2\t\b\u0002\u0010\u0089\u0001\u001a\u00020)2\t\b\u0002\u0010\u008a\u0001\u001a\u00020\u000e2\u0013\u0010\u008b\u0001\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020\n0*2\u0014\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008d\u0001\u0012\u0004\u0012\u00020\n0*2\u0013\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\n0*H\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a`\u0010\u0091\u0001\u001a\u00020\n2\u0006\u0010k\u001a\u00020\f2\u0006\u0010E\u001a\u00020\f2\t\b\u0002\u0010\u0088\u0001\u001a\u00020)2\t\b\u0002\u0010\u0089\u0001\u001a\u00020)2\t\b\u0002\u0010\u008a\u0001\u001a\u00020\u000e2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0003¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a1\u0010\u0095\u0001\u001a\u00020\n2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020&2\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0003¢\u0006\u0003\u0010\u009a\u0001\u001a+\u0010\u009b\u0001\u001a\u00020\n2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00142\u0007\u0010\u0098\u0001\u001a\u00020&H\u0003¢\u0006\u0003\u0010\u009d\u0001\u001a/\u0010\u009e\u0001\u001a\u00020\n2\b\u0010\u009f\u0001\u001a\u00030 \u00012\u0007\u0010¡\u0001\u001a\u00020&2\b\b\u0002\u00109\u001a\u00020)H\u0003¢\u0006\u0006\b¢\u0001\u0010£\u0001\u001a1\u0010¤\u0001\u001a\u00020\n2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020&2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0003¢\u0006\u0003\u0010\u009a\u0001\u001a\u001e\u0010¦\u0001\u001a\u00020\n2\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0007¢\u0006\u0003\u0010¨\u0001\u001a\u001e\u0010©\u0001\u001a\u00020\n2\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0003¢\u0006\u0003\u0010¨\u0001\u001a3\u0010ª\u0001\u001a\u00020\n2\u0007\u0010«\u0001\u001a\u00020\u00142\u0007\u0010¬\u0001\u001a\u00020\u00142\u0007\u0010\u00ad\u0001\u001a\u00020&2\u0007\u0010®\u0001\u001a\u00020&H\u0003¢\u0006\u0003\u0010¯\u0001\u001a\u001d\u0010°\u0001\u001a\u00020\n2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T04H\u0003¢\u0006\u0003\u0010±\u0001\u001a!\u0010²\u0001\u001a\u00020\n2\u0007\u0010³\u0001\u001a\u00020\u00142\u0007\u0010´\u0001\u001a\u00020\u0014H\u0003¢\u0006\u0003\u0010µ\u0001\u001a+\u0010¶\u0001\u001a\u00020\n2\u0006\u0010E\u001a\u00020\f2\u0012\u0010·\u0001\u001a\r\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0003\u0010¸\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020\f0`X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020\f0`X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020\f0`X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¹\u0001²\u0006\u0012\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030»\u000104X\u008a\u008e\u0002²\u0006\u0011\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\f04X\u008a\u008e\u0002²\u0006\u000b\u0010½\u0001\u001a\u00020&X\u008a\u008e\u0002²\u0006\u000e\u0010¾\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u008a\u008e\u0002²\u0006\r\u0010¿\u0001\u001a\u0004\u0018\u00010rX\u008a\u008e\u0002²\u0006\u000b\u0010À\u0001\u001a\u00020)X\u008a\u008e\u0002²\u0006\u000b\u0010Á\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010Â\u0001\u001a\u00020&X\u008a\u008e\u0002²\u0006\u000b\u0010Ã\u0001\u001a\u00020&X\u008a\u008e\u0002²\u0006\u000b\u0010Ä\u0001\u001a\u00020&X\u008a\u008e\u0002²\u0006\u000b\u0010Å\u0001\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u000b\u0010Æ\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010Ç\u0001\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010È\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010É\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010Ê\u0001\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"E2_DAY_MS", "", "LocalEink2Font", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/text/font/FontFamily;", "getLocalEink2Font", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "rememberEink2Font", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/font/FontFamily;", "E2Text", "", "text", "", "size", "Landroidx/compose/ui/unit/TextUnit;", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "maxLines", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "letterSpacing", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "E2Text-ZKdV_dI", "(Ljava/lang/String;JLandroidx/compose/ui/Modifier;JIIJLandroidx/compose/ui/text/style/TextAlign;Landroidx/compose/runtime/Composer;II)V", "E2Desktop", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "E2Stripes", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "E2Window", "title", "filledSq", "", "onSqClick", "barPadV", "Landroidx/compose/ui/unit/Dp;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "E2Window-WH-ejsw", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "E2MenuBar", "active", "clockText", "battery", "labels", "", "onHome", "onSchedule", "onFocus", "onSettings", "padV", "E2MenuBar-eKw1uXw", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/Composer;II)V", "E2BatteryIcon", "(ILandroidx/compose/runtime/Composer;I)V", "E2HintBar", "items", "Lkotlin/Pair;", "right", "E2HintBar-6a0pyJM", "(Ljava/util/List;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "E2Button", "label", "inverted", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "E2Chip", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "E2DottedLine", "E2Pattern", "level", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "drawE2PatternFill", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "e2FocusLevels", "Lkotlin/Function2;", "sessions", "Lcom/qnaiv/folddesktop/FocusSession;", "E2GrassCell", "focusLevel", "habitStage", "isToday", "(IIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "E2Grass", "levelOf", "weeks", "onTap", "(Lkotlin/jvm/functions/Function2;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "E2_BROWSER_PKGS", "", "E2_CHAT_PKGS", "E2_SNS_PKGS", "eink2IconIdFor", "context", "Landroid/content/Context;", "app", "Lcom/qnaiv/folddesktop/AppEntry;", "overrides", "", "E2CategoryIcon", "iconId", "filled", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;ZLandroidx/compose/runtime/Composer;II)V", "Eink2HomeNew", HomeBlocks.APPS, "pinned", "folders", "Lcom/qnaiv/folddesktop/QuickFolder;", "shortcuts", "Lcom/qnaiv/folddesktop/WebShortcut;", "usageAccess", "resumeTick", "onOpenDrawer", "onAppMenu", "onFolderRename", "onFolderDissolve", "onScUnpin", "onPinnedReorder", "onOpenSettings", "dockPinned", "recentPkgs", "onDockAppLongClick", "onScLongClick", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Eink2HomeContent", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "E2IconRow", "entries", "Lcom/qnaiv/folddesktop/QuickEntry;", "iconSize", "cellW", "labelSize", "onAppTap", "onFolderTap", "Lcom/qnaiv/folddesktop/QuickEntry$FolderE;", "onFolderMenu", "E2IconRow-bx_4aIg", "(Ljava/util/List;Ljava/util/List;FFJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "E2AppCell", "onLongClick", "E2AppCell-1GbgZ-Q", "(Ljava/lang/String;Ljava/lang/String;FFJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "E2FlowWindow", "d", "Lcom/qnaiv/folddesktop/HomeData;", "roomy", "onOpen", "(Lcom/qnaiv/folddesktop/HomeData;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "E2TodayWindow", "eventCap", "(Lcom/qnaiv/folddesktop/HomeData;IZLandroidx/compose/runtime/Composer;I)V", "E2EventRow", "e", "Lcom/qnaiv/folddesktop/CalEvent;", "tomorrow", "E2EventRow-6a0pyJM", "(Lcom/qnaiv/folddesktop/CalEvent;ZFLandroidx/compose/runtime/Composer;II)V", "E2FocusWindow", "onSessionsChanged", "Eink2PomodoroScreen", "onClose", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Eink2PomodoroContent", "E2MinuteGrid", "totalMin", "elapsedMin", "running", "isBreak", "(IIZZLandroidx/compose/runtime/Composer;I)V", "E2RecordsWindow", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "E2ControlPanel", "focusMinSet", "breakMinSet", "(IILandroidx/compose/runtime/Composer;I)V", "E2PanelRow", "value", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_debug", "sets", "Lcom/qnaiv/folddesktop/SplitSet;", "order", "sheetOpen", "openFolder", "folderMenu", "chipW", "refresh", "showRecords", "showHabitRecords", "showPlanAdd", "phase", "endMs", "pausedMs", "phaseMin", "pendingMin", "nowMs"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Eink2Kt {
    private static final long E2_DAY_MS = 86400000;
    private static final ProvidableCompositionLocal<FontFamily> LocalEink2Font = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda55
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Eink2Kt.LocalEink2Font$lambda$0();
        }
    }, 1, null);
    private static final Set<String> E2_BROWSER_PKGS = SetsKt.setOf((Object[]) new String[]{"com.android.chrome", "org.mozilla.firefox", "org.mozilla.focus", "com.brave.browser", "com.microsoft.emmx", "com.opera.browser", "com.sec.android.app.sbrowser", "com.duckduckgo.mobile.android"});
    private static final Set<String> E2_CHAT_PKGS = SetsKt.setOf((Object[]) new String[]{"jp.naver.line.android", "com.whatsapp", "org.telegram.messenger", "com.facebook.orca", "com.discord", "com.slack"});
    private static final Set<String> E2_SNS_PKGS = SetsKt.setOf((Object[]) new String[]{"com.twitter.android", "com.instagram.android", "com.facebook.katana", "com.zhiliaoapp.musically"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2AppCell_1GbgZ_Q$lambda$114(String str, String str2, float f, float f2, long j, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        m6918E2AppCell1GbgZQ(str, str2, f, f2, j, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2BatteryIcon$lambda$26(int i, int i2, Composer composer, int i3) {
        E2BatteryIcon(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Button$lambda$35(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        E2Button(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2CategoryIcon$lambda$60(String str, Modifier modifier, Boolean bool, boolean z, int i, int i2, Composer composer, int i3) {
        E2CategoryIcon(str, modifier, bool, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Chip$lambda$37(String str, boolean z, int i, Composer composer, int i2) {
        E2Chip(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2ControlPanel$lambda$224(int i, int i2, int i3, Composer composer, int i4) {
        E2ControlPanel(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Desktop$lambda$7(Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        E2Desktop(modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DottedLine$lambda$40(Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2DottedLine(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2EventRow_6a0pyJM$lambda$137(CalEvent calEvent, boolean z, float f, int i, int i2, Composer composer, int i3) {
        m6919E2EventRow6a0pyJM(calEvent, z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2FlowWindow$lambda$124(HomeData homeData, boolean z, Function0 function0, int i, Composer composer, int i2) {
        E2FlowWindow(homeData, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2FocusWindow$lambda$179(HomeData homeData, boolean z, Function0 function0, int i, Composer composer, int i2) {
        E2FocusWindow(homeData, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Grass$lambda$58(Function2 function2, int i, Modifier modifier, Function0 function0, int i2, int i3, Composer composer, int i4) {
        E2Grass(function2, i, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2GrassCell$lambda$56(int i, int i2, boolean z, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        E2GrassCell(i, i2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2HintBar_6a0pyJM$lambda$30(List list, String str, float f, int i, int i2, Composer composer, int i3) {
        m6920E2HintBar6a0pyJM(list, str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2IconRow_bx_4aIg$lambda$112(List list, List list2, float f, float f2, long j, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i, int i2, Composer composer, int i3) {
        m6921E2IconRowbx_4aIg(list, list2, f, f2, j, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2MenuBar_eKw1uXw$lambda$23(String str, String str2, int i, List list, Function0 function0, Function0 function1, Function0 function2, Function0 function3, float f, int i2, int i3, Composer composer, int i4) {
        m6922E2MenuBareKw1uXw(str, str2, i, list, function0, function1, function2, function3, f, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2MinuteGrid$lambda$212(int i, int i2, boolean z, boolean z2, int i3, Composer composer, int i4) {
        E2MinuteGrid(i, i2, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2PanelRow$lambda$226(String str, Function2 function2, int i, Composer composer, int i2) {
        E2PanelRow(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Pattern$lambda$41(int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        E2Pattern(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Pattern$lambda$44(int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        E2Pattern(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2RecordsWindow$lambda$222(List list, int i, Composer composer, int i2) {
        E2RecordsWindow(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Stripes$lambda$10(Modifier modifier, int i, int i2, Composer composer, int i3) {
        E2Stripes(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Text_ZKdV_dI$lambda$2(String str, long j, Modifier modifier, long j2, int i, int i2, long j3, TextAlign textAlign, int i3, int i4, Composer composer, int i5) {
        m6923E2TextZKdV_dI(str, j, modifier, j2, i, i2, j3, textAlign, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2TodayWindow$lambda$133(HomeData homeData, int i, boolean z, int i2, Composer composer, int i3) {
        E2TodayWindow(homeData, i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Window_WH_ejsw$lambda$16(String str, Modifier modifier, boolean z, Function0 function0, float f, Function3 function3, int i, int i2, Composer composer, int i3) {
        m6924E2WindowWHejsw(str, modifier, z, function0, f, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeContent$lambda$109(List list, List list2, List list3, List list4, boolean z, int i, Function0 function0, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function6, List list5, List list6, Function1 function7, Function1 function8, int i2, int i3, Composer composer, int i4) throws Throwable {
        Eink2HomeContent(list, list2, list3, list4, z, i, function0, function1, function2, function3, function4, function5, function6, list5, list6, function7, function8, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeNew$lambda$71(List list, List list2, List list3, List list4, boolean z, int i, Function0 function0, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function6, List list5, List list6, Function1 function7, Function1 function8, int i2, int i3, int i4, Composer composer, int i5) {
        Eink2HomeNew(list, list2, list3, list4, z, i, function0, function1, function2, function3, function4, function5, function6, list5, list6, function7, function8, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2PomodoroContent$lambda$208(Function0 function0, int i, Composer composer, int i2) {
        Eink2PomodoroContent(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2PomodoroScreen$lambda$180(Function0 function0, int i, Composer composer, int i2) {
        Eink2PomodoroScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<FontFamily> getLocalEink2Font() {
        return LocalEink2Font;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontFamily LocalEink2Font$lambda$0() {
        return FontFamily.INSTANCE.getDefault();
    }

    public static final FontFamily rememberEink2Font(Composer $composer, int $changed) {
        Object value$iv;
        FontFamily FontFamily;
        $composer.startReplaceGroup(-865396190);
        ComposerKt.sourceInformation($composer, "C(rememberEink2Font)115@4760L7,116@4779L290:Eink2.kt#xib241");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-865396190, $changed, -1, "com.qnaiv.folddesktop.rememberEink2Font (Eink2.kt:114)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(1750415512);
        ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/DotGothic16-Regular.ttf");
                Intrinsics.checkNotNullExpressionValue(typefaceCreateFromAsset, "createFromAsset(...)");
                FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreateFromAsset);
            } catch (Throwable th) {
                FontFamily = FontFamily.INSTANCE.getDefault();
            }
            value$iv = FontFamily;
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        FontFamily fontFamily = (FontFamily) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return fontFamily;
    }

    /* JADX INFO: renamed from: E2Text-ZKdV_dI, reason: not valid java name */
    public static final void m6923E2TextZKdV_dI(final String text, final long size, Modifier modifier, long color, int maxLines, int overflow, long letterSpacing, TextAlign textAlign, Composer $composer, final int $changed, final int i) {
        long j;
        int i2;
        Modifier modifier2;
        long color2;
        int maxLines2;
        int overflow2;
        long letterSpacing2;
        TextAlign textAlign2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-1200535401);
        ComposerKt.sourceInformation($composer3, "C(E2Text)P(6,5:c#ui.unit.TextUnit,3,0:c#ui.graphics.Color,2,4:c#ui.text.style.TextOverflow,1:c#ui.unit.TextUnit,7:c#ui.text.style.TextAlign)146@5515L7,141@5375L306:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(size) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(modifier) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            j = color;
        } else if (($changed & 3072) == 0) {
            j = color;
            $dirty |= $composer3.changed(j) ? 2048 : 1024;
        } else {
            j = color;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            i2 = maxLines;
        } else if (($changed & 24576) == 0) {
            i2 = maxLines;
            $dirty |= $composer3.changed(i2) ? 16384 : 8192;
        } else {
            i2 = maxLines;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changed(overflow) ? 131072 : 65536;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changed(letterSpacing) ? 1048576 : 524288;
        }
        int i8 = i & 128;
        if (i8 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(textAlign) ? 8388608 : 4194304;
        }
        if (($dirty & 4793491) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier2 = modifier;
            overflow2 = overflow;
            letterSpacing2 = letterSpacing;
            textAlign2 = textAlign;
            $composer2 = $composer3;
            color2 = j;
            maxLines2 = i2;
        } else {
            modifier2 = i3 != 0 ? Modifier.INSTANCE : modifier;
            color2 = i4 != 0 ? Eink2Palette.INSTANCE.m6943getInk0d7_KjU() : j;
            maxLines2 = i5 != 0 ? 1 : i2;
            overflow2 = i6 != 0 ? TextOverflow.INSTANCE.m6238getEllipsisgIe3tQ8() : overflow;
            letterSpacing2 = i7 != 0 ? TextUnit.INSTANCE.m6503getUnspecifiedXSAIIZE() : letterSpacing;
            textAlign2 = i8 != 0 ? null : textAlign;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200535401, $dirty, -1, "com.qnaiv.folddesktop.E2Text (Eink2.kt:140)");
            }
            ProvidableCompositionLocal<FontFamily> providableCompositionLocal = LocalEink2Font;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            TextKt.m2373Text4IGK_g(text, modifier2, color2, size, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, letterSpacing2, (TextDecoration) null, TextAlign.m6181boximpl(textAlign2 != null ? textAlign2.getValue() : TextAlign.INSTANCE.m6194getUnspecifiede0LSkKk()), 0L, overflow2, false, maxLines2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty & 14) | (($dirty >> 3) & 112) | (($dirty >> 3) & 896) | (($dirty << 6) & 7168) | (($dirty << 3) & 29360128), (($dirty >> 12) & 112) | (($dirty >> 3) & 7168), 120112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier3 = modifier2;
            final long j2 = color2;
            final int i9 = maxLines2;
            final int i10 = overflow2;
            final long j3 = letterSpacing2;
            final TextAlign textAlign3 = textAlign2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Text_ZKdV_dI$lambda$2(text, size, modifier3, j2, i9, i10, j3, textAlign3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void E2Desktop(Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(624654681);
        ComposerKt.sourceInformation($composer2, "C(E2Desktop)P(1)197@6802L7,198@6814L47,199@6866L1467:Eink2.kt#xib241");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(624654681, $dirty, -1, "com.qnaiv.folddesktop.E2Desktop (Eink2.kt:196)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1414274561);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            if ($composer2.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                Eink2Wallpaper.INSTANCE.load(context);
                Object value$iv2 = Unit.INSTANCE;
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(modifier3, Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier4 = modifier3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 454037044, "C237@8318L9:Eink2.kt#xib241");
            $composer2.startReplaceGroup(-1232279651);
            ComposerKt.sourceInformation($composer2, "201@6999L1300,201@6968L1331");
            if (Eink2Wallpaper.INSTANCE.getPattern() != 2) {
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(-1232277243);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.E2Desktop$lambda$6$lambda$5$lambda$4((DrawScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) value$iv, $composer2, 54);
            }
            $composer2.endReplaceGroup();
            content.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Desktop$lambda$7(modifier2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Desktop$lambda$6$lambda$5$lambda$4(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long ink = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
        int i = 2;
        if (Eink2Wallpaper.INSTANCE.getPattern() == 1) {
            float s = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(4));
            float y = 0.0f;
            int row = 0;
            while (y < Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc())) {
                float x = row % 2 == 0 ? 0.0f : s;
                while (x < Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc())) {
                    long j = ink;
                    float s2 = s;
                    long ink2 = ink;
                    int i2 = i;
                    DrawScope.m4390drawRectnJ9OG0$default(Canvas, Color.m3838copywmQWz5c(j, (14 & 1) != 0 ? Color.m3842getAlphaimpl(j) : 0.1f, (14 & 2) != 0 ? Color.m3846getRedimpl(j) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(j) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(j) : 0.0f), OffsetKt.Offset(x, y), androidx.compose.ui.geometry.SizeKt.Size(s, s), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    x += i2 * s2;
                    i = i2;
                    y = y;
                    s = s2;
                    ink = ink2;
                }
                y += s;
                row++;
                ink = ink;
            }
        } else {
            float step = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(6));
            float r = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 0.8d));
            float f = 2;
            float y2 = step / f;
            while (y2 < Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) + r) {
                float x2 = step / f;
                while (x2 < Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) + r) {
                    DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, Color.m3838copywmQWz5c(ink, (14 & 1) != 0 ? Color.m3842getAlphaimpl(ink) : 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(ink) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(ink) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(ink) : 0.0f), r, OffsetKt.Offset(x2, y2), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    x2 += step;
                    y2 = y2;
                }
                y2 += step;
            }
        }
        return Unit.INSTANCE;
    }

    public static final void E2Stripes(final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(80994082);
        ComposerKt.sourceInformation($composer2, "C(E2Stripes)245@8528L278,245@8498L308:Eink2.kt#xib241");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(80994082, $dirty, -1, "com.qnaiv.folddesktop.E2Stripes (Eink2.kt:244)");
            }
            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(modifier, Dp.m6299constructorimpl(8));
            $composer2.startReplaceGroup(-504083374);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2Kt.E2Stripes$lambda$9$lambda$8((DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM712height3ABfNKs, (Function1) value$iv, $composer2, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Stripes$lambda$10(modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Stripes$lambda$9$lambda$8(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float lh = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 1.6d));
        float step = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 3.6d));
        for (float y = 0.0f; y < Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()); y += step) {
            DrawScope.m4390drawRectnJ9OG0$default(Canvas, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), OffsetKt.Offset(0.0f, y), androidx.compose.ui.geometry.SizeKt.Size(Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()), lh), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:108:0x02de  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:112:0x0317  */
    /* JADX WARN: Code duplicated, block: B:115:0x032a  */
    /* JADX WARN: Code duplicated, block: B:116:0x032d  */
    /* JADX WARN: Code duplicated, block: B:120:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:123:0x040b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0411  */
    /* JADX WARN: Code duplicated, block: B:127:0x0442  */
    /* JADX WARN: Code duplicated, block: B:130:0x0455  */
    /* JADX WARN: Code duplicated, block: B:131:0x0458  */
    /* JADX WARN: Code duplicated, block: B:135:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:136:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:139:0x0503  */
    /* JADX WARN: Code duplicated, block: B:141:0x051a  */
    /* JADX WARN: Code duplicated, block: B:142:0x051c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0529  */
    /* JADX WARN: Code duplicated, block: B:149:0x0536 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x055d  */
    /* JADX WARN: Code duplicated, block: B:155:0x06a2  */
    /* JADX INFO: renamed from: E2Window-WH-ejsw, reason: not valid java name */
    public static final void m6924E2WindowWHejsw(final String title, Modifier modifier, boolean filledSq, Function0<Unit> function0, float barPadV, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        Function0<Unit> function1;
        float f;
        boolean filledSq2;
        Modifier modifier3;
        Function0<ComposeUiNode> function2;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2;
        MeasurePolicy measurePolicy$iv2;
        float barPadV2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer3;
        Modifier modifierM248borderxT4_qwU$default;
        Modifier.Companion companionM269clickableXHw0xAI$default;
        boolean invalid$iv;
        Object value$iv;
        Composer $composer4 = $composer.startRestartGroup(1952653595);
        ComposerKt.sourceInformation($composer4, "C(E2Window)P(5,3,2,4,0:c#ui.unit.Dp)275@9364L1655:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer4.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            z = filledSq;
        } else if (($changed & 384) == 0) {
            z = filledSq;
            $dirty |= $composer4.changed(z) ? 256 : 128;
        } else {
            z = filledSq;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer4.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            f = barPadV;
        } else if (($changed & 24576) == 0) {
            f = barPadV;
            $dirty |= $composer4.changed(f) ? 16384 : 8192;
        } else {
            f = barPadV;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer4.changedInstance(function3) ? 131072 : 65536;
        }
        if (($dirty & 74899) == 74898 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            modifier3 = modifier2;
            filledSq2 = z;
            $composer2 = $composer4;
            barPadV2 = f;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            filledSq2 = i3 != 0 ? false : z;
            final Function0<Unit> function6 = i4 != 0 ? null : function1;
            float barPadV3 = i5 != 0 ? Dp.m6299constructorimpl(4) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1952653595, $dirty, -1, "com.qnaiv.folddesktop.E2Window (Eink2.kt:274)");
            }
            int $changed$iv = ($dirty >> 3) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            modifier3 = modifier4;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function2 = constructor3;
                $composer4.createNode(function2);
            } else {
                function2 = constructor3;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i7 = (($changed$iv >> 6) & 112) | 6;
                BoxScope $this$E2Window_WH_ejsw_u24lambda_u2415 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -79842511, "C276@9388L143,281@9540L1473:Eink2.kt#xib241");
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4($this$E2Window_WH_ejsw_u24lambda_u2415.matchParentSize(Modifier.INSTANCE), Dp.m6299constructorimpl(5), Dp.m6299constructorimpl(5)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 0);
                Modifier modifier$iv = BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function4 = constructor;
                    $composer4.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
                $composer2 = $composer4;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    int $changed2 = ((6 >> 6) & 112) | 6;
                    ColumnScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -199805064, "C285@9672L1175,314@10860L121,318@10994L9:Eink2.kt#xib241");
                    Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(9), barPadV3);
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    barPadV2 = barPadV3;
                    ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function5 = constructor2;
                        $composer4.createNode(function5);
                    } else {
                        function5 = constructor2;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        $composer3 = $composer4;
                    } else {
                        $composer3 = $composer4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i10 = ((384 >> 6) & 112) | 6;
                        RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                        Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                        if (filledSq2) {
                            modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                        } else {
                            modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                        }
                        Modifier modifierThen = modifierM726size3ABfNKs.then(modifierM248borderxT4_qwU$default);
                        $composer4.startReplaceGroup(-1623374338);
                        ComposerKt.sourceInformation($composer4, "303@10442L15");
                        if (function6 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            $composer4.startReplaceGroup(-1623372026);
                            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                            if (($dirty & 7168) == 2048) {
                                invalid$iv = true;
                            } else {
                                invalid$iv = false;
                            }
                            Object it$iv = $composer4.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer4.endReplaceGroup();
                            companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv, 7, null);
                        } else {
                            companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                        }
                        $composer4.endReplaceGroup();
                        BoxKt.Box(modifierThen.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                        E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                        Composer $composer5 = $composer3;
                        m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                        E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                        function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414, $composer4, Integer.valueOf(($changed2 & 14) | (($dirty >> 12) & 112)));
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function6;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i12 = ((384 >> 6) & 112) | 6;
                    RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2414 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                    Modifier modifierM726size3ABfNKs2 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                    if (filledSq2) {
                        modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                    } else {
                        modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                    }
                    Modifier modifierThen2 = modifierM726size3ABfNKs2.then(modifierM248borderxT4_qwU$default);
                    $composer4.startReplaceGroup(-1623374338);
                    ComposerKt.sourceInformation($composer4, "303@10442L15");
                    if (function6 != null) {
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        $composer4.startReplaceGroup(-1623372026);
                        ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                        if (($dirty & 7168) == 2048) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        Object it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv) {
                        }
                        value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion2, false, null, null, (Function0) value$iv, 7, null);
                    } else {
                        companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                    }
                    $composer4.endReplaceGroup();
                    BoxKt.Box(modifierThen2.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2414, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    Composer $composer6 = $composer3;
                    m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2414, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                    function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414, $composer4, Integer.valueOf(($changed2 & 14) | (($dirty >> 12) & 112)));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function6;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int $changed3 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -199805064, "C285@9672L1175,314@10860L121,318@10994L9:Eink2.kt#xib241");
                Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(9), barPadV3);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                barPadV2 = barPadV3;
                ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function5 = constructor2;
                    $composer4.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    $composer3 = $composer4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i15 = ((384 >> 6) & 112) | 6;
                    RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                    Modifier modifierM726size3ABfNKs3 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                    if (filledSq2) {
                        modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                    } else {
                        modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                    }
                    Modifier modifierThen3 = modifierM726size3ABfNKs3.then(modifierM248borderxT4_qwU$default);
                    $composer4.startReplaceGroup(-1623374338);
                    ComposerKt.sourceInformation($composer4, "303@10442L15");
                    if (function6 != null) {
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        $composer4.startReplaceGroup(-1623372026);
                        ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                        if (($dirty & 7168) == 2048) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        Object it$iv3 = $composer4.rememberedValue();
                        if (invalid$iv) {
                        }
                        value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion3, false, null, null, (Function0) value$iv, 7, null);
                    } else {
                        companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                    }
                    $composer4.endReplaceGroup();
                    BoxKt.Box(modifierThen3.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    Composer $composer7 = $composer3;
                    m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                    function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2415, $composer4, Integer.valueOf(($changed3 & 14) | (($dirty >> 12) & 112)));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function6;
                } else {
                    $composer3 = $composer4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i17 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2416 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                Modifier modifierM726size3ABfNKs4 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                if (filledSq2) {
                    modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                } else {
                    modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                }
                Modifier modifierThen4 = modifierM726size3ABfNKs4.then(modifierM248borderxT4_qwU$default);
                $composer4.startReplaceGroup(-1623374338);
                ComposerKt.sourceInformation($composer4, "303@10442L15");
                if (function6 != null) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    $composer4.startReplaceGroup(-1623372026);
                    ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                    if (($dirty & 7168) == 2048) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    Object it$iv4 = $composer4.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion4, false, null, null, (Function0) value$iv, 7, null);
                } else {
                    companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                $composer4.endReplaceGroup();
                BoxKt.Box(modifierThen4.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2416, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                Composer $composer8 = $composer3;
                m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2416, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2415, $composer4, Integer.valueOf(($changed3 & 14) | (($dirty >> 12) & 112)));
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function6;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i19 = (($changed$iv >> 6) & 112) | 6;
            BoxScope $this$E2Window_WH_ejsw_u24lambda_u2416 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -79842511, "C276@9388L143,281@9540L1473:Eink2.kt#xib241");
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4($this$E2Window_WH_ejsw_u24lambda_u2416.matchParentSize(Modifier.INSTANCE), Dp.m6299constructorimpl(5), Dp.m6299constructorimpl(5)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 0);
            Modifier modifier$iv4 = BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv5 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function4 = constructor;
                $composer4.createNode(function4);
            } else {
                function4 = constructor;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
            $composer2 = $composer4;
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int $changed4 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2416 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -199805064, "C285@9672L1175,314@10860L121,318@10994L9:Eink2.kt#xib241");
                Modifier modifier$iv5 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(9), barPadV3);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                barPadV2 = barPadV3;
                ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                CompositionLocalMap localMap$iv$iv7 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function5 = constructor2;
                    $composer4.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    $composer3 = $composer4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i112 = ((384 >> 6) & 112) | 6;
                    RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                    Modifier modifierM726size3ABfNKs5 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                    if (filledSq2) {
                        modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                    } else {
                        modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                    }
                    Modifier modifierThen5 = modifierM726size3ABfNKs5.then(modifierM248borderxT4_qwU$default);
                    $composer4.startReplaceGroup(-1623374338);
                    ComposerKt.sourceInformation($composer4, "303@10442L15");
                    if (function6 != null) {
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        $composer4.startReplaceGroup(-1623372026);
                        ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                        if (($dirty & 7168) == 2048) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        Object it$iv5 = $composer4.rememberedValue();
                        if (invalid$iv) {
                        }
                        value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv);
                        $composer4.endReplaceGroup();
                        companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion5, false, null, null, (Function0) value$iv, 7, null);
                    } else {
                        companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                    }
                    $composer4.endReplaceGroup();
                    BoxKt.Box(modifierThen5.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    Composer $composer9 = $composer3;
                    m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                    E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                    function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2416, $composer4, Integer.valueOf(($changed4 & 14) | (($dirty >> 12) & 112)));
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer9.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function6;
                } else {
                    $composer3 = $composer4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i113 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i114 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                Modifier modifierM726size3ABfNKs6 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                if (filledSq2) {
                    modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                } else {
                    modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                }
                Modifier modifierThen6 = modifierM726size3ABfNKs6.then(modifierM248borderxT4_qwU$default);
                $composer4.startReplaceGroup(-1623374338);
                ComposerKt.sourceInformation($composer4, "303@10442L15");
                if (function6 != null) {
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    $composer4.startReplaceGroup(-1623372026);
                    ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                    if (($dirty & 7168) == 2048) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    Object it$iv6 = $composer4.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion6, false, null, null, (Function0) value$iv, 7, null);
                } else {
                    companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                $composer4.endReplaceGroup();
                BoxKt.Box(modifierThen6.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                Composer $composer10 = $composer3;
                m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2416, $composer4, Integer.valueOf(($changed4 & 14) | (($dirty >> 12) & 112)));
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer10.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer10);
                ComposerKt.sourceInformationMarkerEnd($composer10);
                ComposerKt.sourceInformationMarkerEnd($composer10);
                ComposerKt.sourceInformationMarkerEnd($composer10);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function6;
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i115 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int $changed5 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2417 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -199805064, "C285@9672L1175,314@10860L121,318@10994L9:Eink2.kt#xib241");
            Modifier modifier$iv6 = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(9), barPadV3);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            barPadV2 = barPadV3;
            ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function5 = constructor2;
                $composer4.createNode(function5);
            } else {
                function5 = constructor2;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                $composer3 = $composer4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i117 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2419 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
                Modifier modifierM726size3ABfNKs7 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
                if (filledSq2) {
                    modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                } else {
                    modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                }
                Modifier modifierThen7 = modifierM726size3ABfNKs7.then(modifierM248borderxT4_qwU$default);
                $composer4.startReplaceGroup(-1623374338);
                ComposerKt.sourceInformation($composer4, "303@10442L15");
                if (function6 != null) {
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    $composer4.startReplaceGroup(-1623372026);
                    ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                    if (($dirty & 7168) == 2048) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    Object it$iv7 = $composer4.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceGroup();
                    companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion7, false, null, null, (Function0) value$iv, 7, null);
                } else {
                    companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                $composer4.endReplaceGroup();
                BoxKt.Box(modifierThen7.then(companionM269clickableXHw0xAI$default), $composer4, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2419, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                Composer $composer11 = $composer3;
                m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
                E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u2419, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
                function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2417, $composer4, Integer.valueOf(($changed5 & 14) | (($dirty >> 12) & 112)));
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer11.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function6;
            } else {
                $composer3 = $composer4;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i118 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i119 = ((384 >> 6) & 112) | 6;
            RowScope $this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u24110 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 1214547284, "C290@9881L664,307@10562L28,308@10607L30,309@10654L28,310@10699L42,311@10758L28,312@10803L30:Eink2.kt#xib241");
            Modifier modifierM726size3ABfNKs8 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(11));
            if (filledSq2) {
                modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
            } else {
                modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            }
            Modifier modifierThen8 = modifierM726size3ABfNKs8.then(modifierM248borderxT4_qwU$default);
            $composer4.startReplaceGroup(-1623374338);
            ComposerKt.sourceInformation($composer4, "303@10442L15");
            if (function6 != null) {
                Modifier.Companion companion8 = Modifier.INSTANCE;
                $composer4.startReplaceGroup(-1623372026);
                ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                if (($dirty & 7168) == 2048) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                Object it$iv8 = $composer4.rememberedValue();
                if (invalid$iv) {
                }
                value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Eink2Kt.E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(function6);
                    }
                };
                $composer4.updateRememberedValue(value$iv);
                $composer4.endReplaceGroup();
                companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion8, false, null, null, (Function0) value$iv, 7, null);
            } else {
                companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            $composer4.endReplaceGroup();
            BoxKt.Box(modifierThen8.then(companionM269clickableXHw0xAI$default), $composer4, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
            E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u24110, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
            Composer $composer12 = $composer3;
            m6923E2TextZKdV_dI(title, TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, $composer4, ($dirty & 14) | 1572912, 188);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer4, 6);
            E2Stripes(RowScope.weight$default($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2414_u24lambda_u24110, Modifier.INSTANCE, 1.0f, false, 2, null), $composer4, 0, 0);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer4, 6);
            function3.invoke($this$E2Window_WH_ejsw_u24lambda_u2415_u24lambda_u2417, $composer4, Integer.valueOf(($changed5 & 14) | (($dirty >> 12) & 112)));
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer12.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = filledSq2;
            final Function0<Unit> function7 = function1;
            final float f2 = barPadV2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Window_WH_ejsw$lambda$16(title, modifier5, z2, function7, f2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Window_WH_ejsw$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(Function0 $onSqClick) {
        $onSqClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:143:0x0353  */
    /* JADX WARN: Code duplicated, block: B:146:0x035f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0365  */
    /* JADX WARN: Code duplicated, block: B:158:0x047b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0487  */
    /* JADX WARN: Code duplicated, block: B:162:0x048d  */
    /* JADX WARN: Code duplicated, block: B:174:0x058b  */
    /* JADX WARN: Code duplicated, block: B:177:0x059b  */
    /* JADX WARN: Code duplicated, block: B:180:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:181:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:184:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:188:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:189:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:192:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:193:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:196:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:197:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:200:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:201:0x0610  */
    /* JADX WARN: Code duplicated, block: B:204:0x0629  */
    /* JADX WARN: Code duplicated, block: B:213:0x0688  */
    /* JADX WARN: Code duplicated, block: B:217:0x07b7  */
    /* JADX INFO: renamed from: E2MenuBar-eKw1uXw, reason: not valid java name */
    public static final void m6922E2MenuBareKw1uXw(final String active, final String clockText, final int battery, List<String> list, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, float padV, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function4;
        Function0<Unit> function5;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Function0<ComposeUiNode> function8;
        Modifier modifier$iv;
        float padV2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function9;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function10;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        Iterator it;
        List<String> list2;
        Function0<Unit> function11;
        String label;
        final Function0<Unit> function12;
        boolean isActive;
        long jM6943getInk0d7_KjU;
        Modifier modifierM236backgroundbw27NRU$default;
        Modifier.Companion companionM269clickableXHw0xAI$default;
        boolean invalid$iv;
        Object value$iv;
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(clockText, "clockText");
        Composer $composer2 = $composer.startRestartGroup(1616608216);
        ComposerKt.sourceInformation($composer2, "C(E2MenuBar)P(!1,2!2,5,6!,8:c#ui.unit.Dp)338@11461L2103:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(active) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(clockText) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(battery) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            function4 = function0;
        } else if (($changed & 24576) == 0) {
            function4 = function0;
            $dirty |= $composer2.changedInstance(function4) ? 16384 : 8192;
        } else {
            function4 = function0;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function1;
        } else if ((196608 & $changed) == 0) {
            function5 = function1;
            $dirty |= $composer2.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function1;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changed(padV) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (($dirty & 38347923) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            list2 = list;
            function7 = function2;
            function11 = function3;
            padV2 = padV;
            function6 = function5;
        } else {
            List<String> listListOf = i2 != 0 ? CollectionsKt.listOf((Object[]) new String[]{"ホーム", "予定", "集中", "設定"}) : list;
            Function0<Unit> function13 = i3 != 0 ? null : function4;
            function6 = i4 != 0 ? null : function5;
            function7 = i5 != 0 ? null : function2;
            Function0<Unit> function14 = i6 != 0 ? null : function3;
            float padV3 = i7 != 0 ? Dp.m6299constructorimpl(6) : padV;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616608216, $dirty, -1, "com.qnaiv.folddesktop.E2MenuBar (Eink2.kt:337)");
            }
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            Function0<Unit> function15 = function14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Function0<Unit> function16 = function13;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function8 = constructor3;
                $composer2.createNode(function8);
            } else {
                function8 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv = modifier$iv2;
            } else {
                modifier$iv = modifier$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1306744563, "C339@11503L1937,391@13449L109:Eink2.kt#xib241");
                Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(12), padV3);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                padV2 = padV3;
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function9 = constructor;
                    $composer2.createNode(function9);
                } else {
                    function9 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i11 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2MenuBar_eKw1uXw_u24lambda_u2422_u24lambda_u2421 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -701858561, "C345@11738L296,355@12047L29,386@13268L27,387@13308L46,388@13367L28,389@13408L22:Eink2.kt#xib241");
                Modifier modifier$iv4 = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(19)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function10 = constructor2;
                    $composer2.createNode(function10);
                } else {
                    function10 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i13 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1065952403, "C350@11915L105:Eink2.kt#xib241");
                m6923E2TextZKdV_dI("FD", TextUnitKt.getSp(10), null, Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer2, 3126, 244);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(15)), $composer2, 6);
                $composer2.startReplaceGroup(-1269555665);
                ComposerKt.sourceInformation($composer2, "*365@12423L772,384@13212L29");
                $this$forEach$iv = listListOf;
                $i$f$forEach = 0;
                it = $this$forEach$iv.iterator();
                while (it.hasNext()) {
                    Object element$iv = it.next();
                    label = (String) element$iv;
                    switch (label) {
                        case "予定":
                            function12 = function6;
                            break;
                        case "設定":
                            function12 = function15;
                            break;
                        case "集中":
                            function12 = function7;
                            break;
                        case "ホーム":
                            function12 = function16;
                            break;
                        default:
                            function12 = null;
                            break;
                    }
                    isActive = Intrinsics.areEqual(active, label);
                    long sp = TextUnitKt.getSp(14);
                    if (isActive) {
                        jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6944getPaper0d7_KjU();
                    } else {
                        jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
                    }
                    long sp2 = TextUnitKt.getSp(1);
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (isActive) {
                        modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                    } else {
                        modifierM236backgroundbw27NRU$default = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = companion.then(modifierM236backgroundbw27NRU$default);
                    $composer2.startReplaceGroup(-1269529271);
                    ComposerKt.sourceInformation($composer2, "379@13026L12");
                    if (function12 != null) {
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        $composer2.startReplaceGroup(-1351052301);
                        ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                        invalid$iv = $composer2.changed(function12);
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.E2MenuBar_eKw1uXw$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(function12);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer2.endReplaceGroup();
                        companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion2, false, null, null, (Function0) value$iv, 7, null);
                    } else {
                        companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    m6923E2TextZKdV_dI(label, sp, PaddingKt.m682paddingVpY3zN4(modifierThen.then(companionM269clickableXHw0xAI$default), Dp.m6299constructorimpl(5), Dp.m6299constructorimpl(1)), jM6943getInk0d7_KjU, 0, 0, sp2, null, $composer2, 1572912, 176);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                    $this$forEach$iv = $this$forEach$iv2;
                    it = it;
                    $i$f$forEach = $i$f$forEach;
                    listListOf = listListOf;
                }
                list2 = listListOf;
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(RowScope.weight$default($this$E2MenuBar_eKw1uXw_u24lambda_u2422_u24lambda_u2421, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
                m6923E2TextZKdV_dI(clockText, TextUnitKt.getSp(14), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, (($dirty >> 3) & 14) | 1572912, 188);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(4)), $composer2, 6);
                E2BatteryIcon(battery, $composer2, ($dirty >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function11 = function15;
                function4 = function16;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i15 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1306744563, "C339@11503L1937,391@13449L109:Eink2.kt#xib241");
            Modifier modifier$iv5 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(12), padV3);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            padV2 = padV3;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv4 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function9 = constructor;
                $composer2.createNode(function9);
            } else {
                function9 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i17 = ((384 >> 6) & 112) | 6;
            RowScope $this$E2MenuBar_eKw1uXw_u24lambda_u2422_u24lambda_u2422 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -701858561, "C345@11738L296,355@12047L29,386@13268L27,387@13308L46,388@13367L28,389@13408L22:Eink2.kt#xib241");
            Modifier modifier$iv6 = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(19)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function10 = constructor2;
                $composer2.createNode(function10);
            } else {
                function10 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i19 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1065952403, "C350@11915L105:Eink2.kt#xib241");
            m6923E2TextZKdV_dI("FD", TextUnitKt.getSp(10), null, Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer2, 3126, 244);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(15)), $composer2, 6);
            $composer2.startReplaceGroup(-1269555665);
            ComposerKt.sourceInformation($composer2, "*365@12423L772,384@13212L29");
            $this$forEach$iv = listListOf;
            $i$f$forEach = 0;
            it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                Object element$iv2 = it.next();
                label = (String) element$iv2;
                switch (label) {
                    case 646674:
                        if (label.equals("予定")) {
                            function12 = function6;
                        } else {
                            function12 = null;
                        }
                        break;
                    case 1120013:
                        if (label.equals("設定")) {
                            function12 = function15;
                        } else {
                            function12 = null;
                        }
                        break;
                    case 1216551:
                        if (label.equals("集中")) {
                            function12 = function7;
                        } else {
                            function12 = null;
                        }
                        break;
                    case 12420479:
                        if (label.equals("ホーム")) {
                            function12 = function16;
                        } else {
                            function12 = null;
                        }
                        break;
                    default:
                        function12 = null;
                        break;
                }
                isActive = Intrinsics.areEqual(active, label);
                long sp3 = TextUnitKt.getSp(14);
                if (isActive) {
                    jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6944getPaper0d7_KjU();
                } else {
                    jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
                }
                long sp4 = TextUnitKt.getSp(1);
                Iterable $this$forEach$iv3 = $this$forEach$iv;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                if (isActive) {
                    modifierM236backgroundbw27NRU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
                } else {
                    modifierM236backgroundbw27NRU$default = Modifier.INSTANCE;
                }
                Modifier modifierThen2 = companion3.then(modifierM236backgroundbw27NRU$default);
                $composer2.startReplaceGroup(-1269529271);
                ComposerKt.sourceInformation($composer2, "379@13026L12");
                if (function12 != null) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    $composer2.startReplaceGroup(-1351052301);
                    ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                    invalid$iv = $composer2.changed(function12);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2MenuBar_eKw1uXw$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(function12);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    $composer2.endReplaceGroup();
                    companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion4, false, null, null, (Function0) value$iv, 7, null);
                } else {
                    companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                $composer2.endReplaceGroup();
                m6923E2TextZKdV_dI(label, sp3, PaddingKt.m682paddingVpY3zN4(modifierThen2.then(companionM269clickableXHw0xAI$default), Dp.m6299constructorimpl(5), Dp.m6299constructorimpl(1)), jM6943getInk0d7_KjU, 0, 0, sp4, null, $composer2, 1572912, 176);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                $this$forEach$iv = $this$forEach$iv3;
                it = it;
                $i$f$forEach = $i$f$forEach;
                listListOf = listListOf;
            }
            list2 = listListOf;
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(RowScope.weight$default($this$E2MenuBar_eKw1uXw_u24lambda_u2422_u24lambda_u2422, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            m6923E2TextZKdV_dI(clockText, TextUnitKt.getSp(14), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, (($dirty >> 3) & 14) | 1572912, 188);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(4)), $composer2, 6);
            E2BatteryIcon(battery, $composer2, ($dirty >> 6) & 14);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function11 = function15;
            function4 = function16;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<String> list3 = list2;
            final Function0<Unit> function17 = function4;
            final Function0<Unit> function18 = function6;
            final Function0<Unit> function19 = function7;
            final Function0<Unit> function20 = function11;
            final float f = padV2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2MenuBar_eKw1uXw$lambda$23(active, clockText, battery, list3, function17, function18, function19, function20, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2MenuBar_eKw1uXw$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(Function0 $action) {
        $action.invoke();
        return Unit.INSTANCE;
    }

    private static final void E2BatteryIcon(final int battery, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-961542396);
        ComposerKt.sourceInformation($composer2, "C(E2BatteryIcon)400@13679L728,400@13626L781:Eink2.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(battery) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-961542396, $dirty, -1, "com.qnaiv.folddesktop.E2BatteryIcon (Eink2.kt:399)");
            }
            Modifier modifierM728sizeVpY3zN4 = SizeKt.m728sizeVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(24), Dp.m6299constructorimpl(12));
            $composer2.startReplaceGroup(628569428);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2Kt.E2BatteryIcon$lambda$25$lambda$24(battery, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM728sizeVpY3zN4, (Function1) value$iv, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2BatteryIcon$lambda$26(battery, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2BatteryIcon$lambda$25$lambda$24(int $battery, DrawScope Canvas) {
        float bodyW;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long ink = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
        float nubW = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(3));
        float bodyW2 = (Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) - nubW) - Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(1));
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, 0L, androidx.compose.ui.geometry.SizeKt.Size(bodyW2, Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc())), 0.0f, new Stroke(Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 1.5d)), 0.0f, 0, 0, null, 30, null), null, 0, 106, null);
        if ($battery >= 0) {
            float inner = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(2));
            float f = 2;
            float fillW = (bodyW2 - (inner * f)) * (RangesKt.coerceIn($battery, 0, 100) / 100.0f);
            bodyW = bodyW2;
            DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, OffsetKt.Offset(inner, inner), androidx.compose.ui.geometry.SizeKt.Size(fillW, Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) - (f * inner)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        } else {
            bodyW = bodyW2;
        }
        DrawScope.m4390drawRectnJ9OG0$default(Canvas, ink, OffsetKt.Offset(bodyW, (Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) / ((float) 2)) - Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(2))), androidx.compose.ui.geometry.SizeKt.Size(nubW, Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(4))), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0324 A[LOOP:0: B:80:0x031c->B:82:0x0324, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0408  */
    /* JADX WARN: Code duplicated, block: B:86:0x040a  */
    /* JADX WARN: Code duplicated, block: B:88:0x040d  */
    /* JADX WARN: Code duplicated, block: B:89:0x044d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0495  */
    /* JADX INFO: renamed from: E2HintBar-6a0pyJM, reason: not valid java name */
    public static final void m6920E2HintBar6a0pyJM(final List<Pair<String, String>> items, String right, float padV, Composer $composer, final int $changed, final int i) {
        String str;
        float f;
        float padV2;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        int i2;
        List<Pair<String, String>> $this$forEach$iv;
        boolean z;
        String right2;
        Intrinsics.checkNotNullParameter(items, "items");
        Composer $composer2 = $composer.startRestartGroup(1015782342);
        ComposerKt.sourceInformation($composer2, "C(E2HintBar)P(!1,2,1:c#ui.unit.Dp)433@14614L1046:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(items) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            str = right;
        } else if (($changed & 48) == 0) {
            str = right;
            $dirty |= $composer2.changed(str) ? 32 : 16;
        } else {
            str = right;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            f = padV;
        } else if (($changed & 384) == 0) {
            f = padV;
            $dirty |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = padV;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            right2 = str;
            padV2 = f;
        } else {
            String right3 = i3 != 0 ? "" : str;
            float padV3 = i4 != 0 ? Dp.m6299constructorimpl(6) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1015782342, $dirty2, -1, "com.qnaiv.folddesktop.E2HintBar (Eink2.kt:432)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 305094652, "C434@14656L109,438@14774L880:Eink2.kt#xib241");
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 6);
            Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(12), padV3);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            int $changed$iv = 384;
            padV2 = padV3;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor2;
                $composer2.createNode(function0);
            } else {
                function0 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                i2 = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2HintBar_6a0pyJM_u24lambda_u2429_u24lambda_u2428 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -2026712248, "C456@15504L27:Eink2.kt#xib241");
                $composer2.startReplaceGroup(1597190204);
                ComposerKt.sourceInformation($composer2, "*445@15057L268,452@15342L28,453@15387L44,454@15448L29");
                $this$forEach$iv = items;
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    String key = (String) pair.component1();
                    String label = (String) pair.component2();
                    m6923E2TextZKdV_dI(key, TextUnitKt.getSp(12), PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(6), Dp.m6299constructorimpl(1)), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer2, 3504, 240);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(5)), $composer2, 6);
                    m6923E2TextZKdV_dI(label, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, 1572912, 188);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(16)), $composer2, 6);
                    $this$forEach$iv = $this$forEach$iv;
                    i2 = i2;
                    $changed$iv = $changed$iv;
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(RowScope.weight$default($this$E2HintBar_6a0pyJM_u24lambda_u2429_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
                $composer2.startReplaceGroup(1597206756);
                ComposerKt.sourceInformation($composer2, "458@15586L44");
                if (right3.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    m6923E2TextZKdV_dI(right3, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, (($dirty2 >> 3) & 14) | 1572912, 188);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                r10.endNode();
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                right2 = right3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
            i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i10 = ((384 >> 6) & 112) | 6;
            RowScope $this$E2HintBar_6a0pyJM_u24lambda_u2429_u24lambda_u2429 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2026712248, "C456@15504L27:Eink2.kt#xib241");
            $composer2.startReplaceGroup(1597190204);
            ComposerKt.sourceInformation($composer2, "*445@15057L268,452@15342L28,453@15387L44,454@15448L29");
            $this$forEach$iv = items;
            while (r16.hasNext()) {
                Pair pair2 = (Pair) element$iv;
                String key2 = (String) pair2.component1();
                String label2 = (String) pair2.component2();
                m6923E2TextZKdV_dI(key2, TextUnitKt.getSp(12), PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(6), Dp.m6299constructorimpl(1)), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer2, 3504, 240);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(5)), $composer2, 6);
                m6923E2TextZKdV_dI(label2, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, 1572912, 188);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(16)), $composer2, 6);
                $this$forEach$iv = $this$forEach$iv;
                i2 = i2;
                $changed$iv = $changed$iv;
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(RowScope.weight$default($this$E2HintBar_6a0pyJM_u24lambda_u2429_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            $composer2.startReplaceGroup(1597206756);
            ComposerKt.sourceInformation($composer2, "458@15586L44");
            if (right3.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                m6923E2TextZKdV_dI(right3, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, TextUnitKt.getSp(1), null, $composer2, (($dirty2 >> 3) & 14) | 1572912, 188);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            r10.endNode();
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            right2 = right3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = right2;
            final float f2 = padV2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2HintBar_6a0pyJM$lambda$30(items, str2, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0298  */
    /* JADX WARN: Code duplicated, block: B:68:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:69:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x0347  */
    /* JADX WARN: Code duplicated, block: B:81:0x034e  */
    /* JADX WARN: Code duplicated, block: B:84:0x03c6  */
    public static final void E2Button(final String label, final boolean inverted, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        long jM6945getWinBg0d7_KjU;
        boolean invalid$iv;
        Object value$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        long jM6943getInk0d7_KjU;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-358948606);
        ComposerKt.sourceInformation($composer3, "C(E2Button)P(1)472@15870L664:Eink2.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(inverted) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-358948606, $dirty2, -1, "com.qnaiv.folddesktop.E2Button (Eink2.kt:471)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                BoxScope $this$E2Button_u24lambda_u2434 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -73066268, "C473@15884L143,484@16250L13,478@16036L492:Eink2.kt#xib241");
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4($this$E2Button_u24lambda_u2434.matchParentSize(Modifier.INSTANCE), Dp.m6299constructorimpl(3), Dp.m6299constructorimpl(3)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer3, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                if (inverted) {
                    jM6945getWinBg0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
                } else {
                    jM6945getWinBg0d7_KjU = Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU();
                }
                Modifier modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(companion, jM6945getWinBg0d7_KjU, null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                $composer3.startReplaceGroup(-556535224);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                if (($dirty2 & 896) == 256) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                Object it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2Button$lambda$34$lambda$32$lambda$31(function0);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierM248borderxT4_qwU$default, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(13), Dp.m6299constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 351435617, "C487@16350L168:Eink2.kt#xib241");
                long sp = TextUnitKt.getSp(14);
                long sp2 = TextUnitKt.getSp(1);
                if (inverted) {
                    jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6944getPaper0d7_KjU();
                } else {
                    jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
                }
                $composer2 = $composer3;
                m6923E2TextZKdV_dI(label, sp, null, jM6943getInk0d7_KjU, 0, 0, sp2, null, $composer3, ($dirty2 & 14) | 1572912, 180);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i6 = ((0 >> 6) & 112) | 6;
            BoxScope $this$E2Button_u24lambda_u2435 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -73066268, "C473@15884L143,484@16250L13,478@16036L492:Eink2.kt#xib241");
            BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4($this$E2Button_u24lambda_u2435.matchParentSize(Modifier.INSTANCE), Dp.m6299constructorimpl(3), Dp.m6299constructorimpl(3)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer3, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (inverted) {
                jM6945getWinBg0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
            } else {
                jM6945getWinBg0d7_KjU = Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU();
            }
            Modifier modifierM248borderxT4_qwU$default2 = BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(companion2, jM6945getWinBg0d7_KjU, null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            $composer3.startReplaceGroup(-556535224);
            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
            if (($dirty2 & 896) == 256) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            Object it$iv2 = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Eink2Kt.E2Button$lambda$34$lambda$32$lambda$31(function0);
                }
            };
            $composer3.updateRememberedValue(value$iv);
            $composer3.endReplaceGroup();
            Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierM248borderxT4_qwU$default2, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(13), Dp.m6299constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 351435617, "C487@16350L168:Eink2.kt#xib241");
            long sp3 = TextUnitKt.getSp(14);
            long sp4 = TextUnitKt.getSp(1);
            if (inverted) {
                jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6944getPaper0d7_KjU();
            } else {
                jM6943getInk0d7_KjU = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
            }
            $composer2 = $composer3;
            m6923E2TextZKdV_dI(label, sp3, null, jM6943getInk0d7_KjU, 0, 0, sp4, null, $composer3, ($dirty2 & 14) | 1572912, 180);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Button$lambda$35(label, inverted, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Button$lambda$34$lambda$32$lambda$31(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2Chip(final String text, final boolean inverted, Composer $composer, final int $changed) {
        Modifier modifierM248borderxT4_qwU$default;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(375120104);
        ComposerKt.sourceInformation($composer3, "C(E2Chip)P(1)499@16657L406:Eink2.kt#xib241");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(inverted) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(375120104, $dirty2, -1, "com.qnaiv.folddesktop.E2Chip (Eink2.kt:498)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (inverted) {
                modifierM248borderxT4_qwU$default = BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null);
            } else {
                modifierM248borderxT4_qwU$default = BorderKt.m248borderxT4_qwU$default(Modifier.INSTANCE, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            }
            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(companion.then(modifierM248borderxT4_qwU$default), Dp.m6299constructorimpl(7), Dp.m6299constructorimpl(1));
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1593792211, "C508@16928L129:Eink2.kt#xib241");
            $composer2 = $composer3;
            m6923E2TextZKdV_dI(text, TextUnitKt.getSp(12), null, inverted ? Eink2Palette.INSTANCE.m6944getPaper0d7_KjU() : Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), 0, 0, 0L, null, $composer3, ($dirty2 & 14) | 48, 244);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Chip$lambda$37(text, inverted, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2DottedLine(final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(933558832);
        ComposerKt.sourceInformation($composer2, "C(E2DottedLine)519@17229L276,519@17184L321:Eink2.kt#xib241");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(933558832, $dirty, -1, "com.qnaiv.folddesktop.E2DottedLine (Eink2.kt:518)");
            }
            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m6299constructorimpl(2));
            $composer2.startReplaceGroup(-1431150660);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2Kt.E2DottedLine$lambda$39$lambda$38((DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM712height3ABfNKs, (Function1) value$iv, $composer2, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2DottedLine$lambda$40(modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2DottedLine$lambda$39$lambda$38(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float step = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(4));
        float r = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl((float) 0.7d));
        float f = 2;
        for (float x = step / f; x < Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()); x += step) {
            DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), r, OffsetKt.Offset(x, Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) / f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        }
        return Unit.INSTANCE;
    }

    public static final void E2Pattern(final int level, final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(-3069745);
        ComposerKt.sourceInformation($composer2, "C(E2Pattern)542@17836L40,542@17804L72:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(level) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3069745, $dirty, -1, "com.qnaiv.folddesktop.E2Pattern (Eink2.kt:537)");
            }
            $composer2.startReplaceGroup(-344866270);
            ComposerKt.sourceInformation($composer2, "539@17765L13");
            if (level <= 0) {
                BoxKt.Box(modifier, $composer2, ($dirty >> 3) & 14);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2Kt.E2Pattern$lambda$41(level, modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            Modifier modifierClipToBounds = ClipKt.clipToBounds(modifier);
            $composer2.startReplaceGroup(-344863186);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2Kt.E2Pattern$lambda$43$lambda$42(level, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierClipToBounds, (Function1) value$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Pattern$lambda$44(level, modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2Pattern$lambda$43$lambda$42(int $level, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        drawE2PatternFill(Canvas, $level);
        return Unit.INSTANCE;
    }

    private static final void drawE2PatternFill(DrawScope $this$drawE2PatternFill, int level) {
        if (level <= 0) {
        }
        long ink = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
        int i = 2;
        switch (level) {
            case 2:
                float s = $this$drawE2PatternFill.mo373toPx0680j_4(Dp.m6299constructorimpl(2));
                float y = 0.0f;
                int row = 0;
                while (y < Size.m3665getHeightimpl($this$drawE2PatternFill.mo4396getSizeNHjbRc())) {
                    float x = row % 2 == 0 ? 0.0f : s;
                    while (x < Size.m3668getWidthimpl($this$drawE2PatternFill.mo4396getSizeNHjbRc())) {
                        long j = ink;
                        float s2 = s;
                        long ink2 = ink;
                        int i2 = i;
                        DrawScope.m4390drawRectnJ9OG0$default($this$drawE2PatternFill, j, OffsetKt.Offset(x, y), androidx.compose.ui.geometry.SizeKt.Size(s, s), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        x += i2 * s2;
                        i = i2;
                        y = y;
                        s = s2;
                        ink = ink2;
                    }
                    y += s;
                    row++;
                    ink = ink;
                }
                break;
            case 3:
            default:
                float step = $this$drawE2PatternFill.mo373toPx0680j_4(Dp.m6299constructorimpl(3));
                float r = $this$drawE2PatternFill.mo373toPx0680j_4(level == 1 ? Dp.m6299constructorimpl((float) 0.8d) : Dp.m6299constructorimpl((float) 1.15d));
                float f = 2;
                float y2 = step / f;
                while (y2 < Size.m3665getHeightimpl($this$drawE2PatternFill.mo4396getSizeNHjbRc()) + r) {
                    float x2 = step / f;
                    while (x2 < Size.m3668getWidthimpl($this$drawE2PatternFill.mo4396getSizeNHjbRc()) + r) {
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawE2PatternFill, ink, r, OffsetKt.Offset(x2, y2), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        x2 += step;
                        y2 = y2;
                    }
                    y2 += step;
                }
                break;
            case 4:
                DrawScope.m4390drawRectnJ9OG0$default($this$drawE2PatternFill, ink, 0L, 0L, 0.0f, null, null, 0, 126, null);
                break;
        }
    }

    private static final Function2<Long, Long, Integer> e2FocusLevels(List<FocusSession> list) {
        Object answer$iv$iv$iv;
        List<FocusSession> $this$groupBy$iv = list;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            FocusSession it = (FocusSession) element$iv$iv;
            Long lValueOf = Long.valueOf(FocusUiKt.dayStartOf(it.getStartMs()));
            Object value$iv$iv$iv = destination$iv$iv.get(lValueOf);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(lValueOf, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        final Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(destination$iv$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = destination$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry e = (Map.Entry) element$iv$iv$iv;
            int sets = 0;
            for (FocusSession it2 : (Iterable) e.getValue()) {
                sets += it2.getSets();
            }
            destination$iv$iv2.put(key, Integer.valueOf(sets));
        }
        return new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(Eink2Kt.e2FocusLevels$lambda$48(destination$iv$iv2, ((Long) obj).longValue(), ((Long) obj2).longValue()));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e2FocusLevels$lambda$48(Map $setsByDay, long day, long today) {
        Integer num = (Integer) $setsByDay.get(Long.valueOf(day));
        int sets = num != null ? num.intValue() : 0;
        if (day > today || sets <= 0) {
            return 0;
        }
        if (sets == 1) {
            return 1;
        }
        if (sets == 2) {
            return 2;
        }
        return sets <= 4 ? 3 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2GrassCell(final int focusLevel, final int habitStage, final boolean isToday, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(2100586102);
        ComposerKt.sourceInformation($composer2, "C(E2GrassCell)627@20461L2217:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(focusLevel) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(habitStage) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isToday) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2100586102, $dirty2, -1, "com.qnaiv.folddesktop.E2GrassCell (Eink2.kt:626)");
            }
            Modifier modifier$iv = BorderKt.m248borderxT4_qwU$default(modifier4, isToday ? Dp.m6299constructorimpl(2) : Dp.m6299constructorimpl((float) 1.5d), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier3 = modifier4;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 108075411, "C633@20620L2052,633@20589L2083:Eink2.kt#xib241");
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(557676593);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Eink2Kt.E2GrassCell$lambda$55$lambda$54$lambda$53(focusLevel, habitStage, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) value$iv, $composer2, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2GrassCell$lambda$56(focusLevel, habitStage, isToday, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2GrassCell$lambda$55$lambda$54$lambda$53(int $focusLevel, int $habitStage, DrawScope Canvas) throws Throwable {
        Path triHabit;
        Path triFocus;
        int level;
        float w;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float w2 = Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc());
        float h = Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc());
        long ink = Eink2Palette.INSTANCE.m6943getInk0d7_KjU();
        Path $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449 = AndroidPath_androidKt.Path();
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449.moveTo(0.0f, 0.0f);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449.lineTo(w2, 0.0f);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449.lineTo(0.0f, h);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449.close();
        Path $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450 = AndroidPath_androidKt.Path();
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450.moveTo(w2, 0.0f);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450.lineTo(w2, h);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450.lineTo(0.0f, h);
        $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450.close();
        int level2 = RangesKt.coerceIn($focusLevel, 0, 4);
        if (level2 >= 4) {
            triHabit = $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450;
            triFocus = $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449;
            DrawScope.m4386drawPathLG529CI$default(Canvas, $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449, ink, 0.0f, null, null, 0, 60, null);
            w = w2;
            level = level2;
        } else {
            triHabit = $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2450;
            triFocus = $this$E2GrassCell_u24lambda_u2455_u24lambda_u2454_u24lambda_u2453_u24lambda_u2449;
            level = level2;
            if (level <= 0) {
                w = w2;
            } else {
                float barH = h * 0.17f;
                float gap = h * 0.1f;
                DrawScope $this$clipPath_u2dKD09W0M_u24default$iv = Canvas;
                int clipOp$iv = ClipOp.INSTANCE.m3829getIntersectrtfAjoo();
                DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$clipPath_u2dKD09W0M_u24default$iv.getDrawContext();
                float w3 = w2;
                long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.mo4317getSizeNHjbRc();
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
                try {
                    DrawTransform $this$clipPath_KD09W0M_u24lambda_u245$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                    $this$clipPath_KD09W0M_u24lambda_u245$iv.mo4319clipPathmtrdDE(triFocus, clipOp$iv);
                    int i = 0;
                    while (i < level) {
                        DrawScope $this$clipPath_u2dKD09W0M_u24default$iv2 = $this$clipPath_u2dKD09W0M_u24default$iv;
                        float gap2 = gap;
                        try {
                            float w4 = w3;
                            try {
                                DrawScope.m4390drawRectnJ9OG0$default($this$clipPath_u2dKD09W0M_u24default$iv, ink, OffsetKt.Offset(0.0f, i * (barH + gap)), androidx.compose.ui.geometry.SizeKt.Size(w4, barH), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                                i++;
                                w3 = w4;
                                $this$clipPath_u2dKD09W0M_u24default$iv = $this$clipPath_u2dKD09W0M_u24default$iv2;
                                gap = gap2;
                            } catch (Throwable th) {
                                th = th;
                                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    w = w3;
                    $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        if ($habitStage >= 2) {
            DrawScope.m4386drawPathLG529CI$default(Canvas, triHabit, ink, 0.0f, null, null, 0, 60, null);
        } else {
            float w5 = w;
            if ($habitStage == 1) {
                float step = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(6));
                float sw = Canvas.mo373toPx0680j_4(Dp.m6299constructorimpl(2));
                DrawScope $this$clipPath_u2dKD09W0M_u24default$iv3 = Canvas;
                int clipOp$iv2 = ClipOp.INSTANCE.m3829getIntersectrtfAjoo();
                DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$clipPath_u2dKD09W0M_u24default$iv3.getDrawContext();
                long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.mo4317getSizeNHjbRc();
                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                try {
                    DrawTransform $this$clipPath_KD09W0M_u24lambda_u245$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                    try {
                        $this$clipPath_KD09W0M_u24lambda_u245$iv2.mo4319clipPathmtrdDE(triHabit, clipOp$iv2);
                        float c = -h;
                        while (c < w5) {
                            DrawScope $this$clipPath_u2dKD09W0M_u24default$iv4 = $this$clipPath_u2dKD09W0M_u24default$iv3;
                            try {
                                DrawScope.m4382drawLineNGM6Ib0$default($this$clipPath_u2dKD09W0M_u24default$iv3, ink, OffsetKt.Offset(c, 0.0f), OffsetKt.Offset(c + h, h), sw, 0, null, 0.0f, null, 0, 496, null);
                                c += step;
                                $this$clipPath_u2dKD09W0M_u24default$iv3 = $this$clipPath_u2dKD09W0M_u24default$iv4;
                            } catch (Throwable th4) {
                                th = th4;
                                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                                throw th;
                            }
                        }
                        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2Grass(final Function2<? super Long, ? super Long, Integer> function2, final int weeks, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Modifier modifier3;
        Function0<Unit> function3;
        Composer $composer2 = $composer.startRestartGroup(1209698231);
        ComposerKt.sourceInformation($composer2, "C(E2Grass)P(!1,3)706@22992L7,714@23351L1051,714@23322L1080:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(weeks) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function3 = function1;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            function3 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1209698231, $dirty2, -1, "com.qnaiv.folddesktop.E2Grass (Eink2.kt:705)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            Map<String, Integer> mapHabitStageByDate = HabitStore.INSTANCE.habitStageByDate(context);
            long today = NowHomeKt.dayStartMs$default(0, 1, null);
            Calendar $this$E2Grass_u24lambda_u2457 = Calendar.getInstance();
            $this$E2Grass_u24lambda_u2457.setTimeInMillis(today);
            int dow = $this$E2Grass_u24lambda_u2457.get(7);
            long sunday = today - (((long) (dow - 1)) * 86400000);
            long gridStart = sunday - (((long) ((weeks - 1) * 7)) * 86400000);
            BoxWithConstraintsKt.BoxWithConstraints(modifier3, null, false, ComposableLambdaKt.rememberComposableLambda(-1250633971, true, new AnonymousClass1(weeks, function3, gridStart, function2, today, mapHabitStageByDate), $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final Function0<Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2Grass$lambda$58(function2, weeks, modifier4, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2Grass$1, reason: invalid class name */
    /* JADX INFO: compiled from: Eink2.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ long $gridStart;
        final /* synthetic */ Map<String, Integer> $habitStages;
        final /* synthetic */ Function2<Long, Long, Integer> $levelOf;
        final /* synthetic */ Function0<Unit> $onTap;
        final /* synthetic */ long $today;
        final /* synthetic */ int $weeks;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(int i, Function0<Unit> function0, long j, Function2<? super Long, ? super Long, Integer> function2, long j2, Map<String, Integer> map) {
            this.$weeks = i;
            this.$onTap = function0;
            this.$gridStart = j;
            this.$levelOf = function2;
            this.$today = j2;
            this.$habitStages = map;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Modifier.Companion companionM269clickableXHw0xAI$default;
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            String str;
            Object value$iv;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C717@23442L954:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250633971, $dirty, -1, "com.qnaiv.folddesktop.E2Grass.<anonymous> (Eink2.kt:715)");
            }
            float gap = Dp.m6299constructorimpl(2);
            float arg0$iv = BoxWithConstraints.mo590getMaxWidthD9Ej5fM();
            int other$iv = this.$weeks - 1;
            float arg0$iv2 = Dp.m6299constructorimpl(arg0$iv - Dp.m6299constructorimpl(other$iv * gap));
            int other$iv2 = this.$weeks;
            float arg0$iv3 = Dp.m6299constructorimpl(arg0$iv2 / other$iv2);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(gap);
            $composer.startReplaceGroup(269082794);
            ComposerKt.sourceInformation($composer, "720@23589L11");
            if (this.$onTap != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(269084502);
                ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onTap);
                final Function0<Unit> function2 = this.$onTap;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2Grass$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.AnonymousClass1.invoke$lambda$1$lambda$0(function2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                companionM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv, 7, null);
            } else {
                companionM269clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            $composer.endReplaceGroup();
            int i = this.$weeks;
            long j = this.$gridStart;
            Function2<Long, Long, Integer> function3 = this.$levelOf;
            long j2 = this.$today;
            Map<String, Integer> map = this.$habitStages;
            int $changed$iv = 48;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_4, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, companionM269clickableXHw0xAI$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Map<String, Integer> map2 = map;
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            String str4 = "C:Eink2.kt#xib241";
            ComposerKt.sourceInformationMarkerStart($composer, 2075912508, "C:Eink2.kt#xib241");
            $composer.startReplaceGroup(-487224409);
            ComposerKt.sourceInformation($composer, "*724@23696L676");
            int w = 0;
            while (w < i) {
                int $changed3 = $changed2;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(gap);
                float gap2 = gap;
                Modifier materialized$iv$iv2 = materialized$iv$iv;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                int i3 = i;
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str2);
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                String str5 = str2;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, str3);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                String str6 = str3;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int $changed$iv2 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int $changed4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1724210892, str4);
                $composer.startReplaceGroup(1329853615);
                ComposerKt.sourceInformation($composer, "*731@23981L351");
                int r = 0;
                while (true) {
                    str = str4;
                    if (r < 7) {
                        int $changed5 = $changed4;
                        int $changed$iv3 = $changed$iv;
                        long day = (((long) ((w * 7) + r)) * 86400000) + j;
                        int $changed$iv4 = $changed$iv2;
                        int iIntValue = function3.invoke(Long.valueOf(day), Long.valueOf(j2)).intValue();
                        Map<String, Integer> map3 = map2;
                        Integer num = map3.get(FocusKt.focusDateStr(day));
                        map2 = map3;
                        Eink2Kt.E2GrassCell(iIntValue, num != null ? num.intValue() : 0, day == j2, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, arg0$iv3), $composer, 0, 0);
                        r++;
                        str4 = str;
                        $changed$iv = $changed$iv3;
                        $changed4 = $changed5;
                        $changed$iv2 = $changed$iv4;
                    }
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                w++;
                $changed2 = $changed3;
                gap = gap2;
                materialized$iv$iv = materialized$iv$iv2;
                i = i3;
                str2 = str5;
                str4 = str;
                str3 = str6;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onTap) {
            $onTap.invoke();
            return Unit.INSTANCE;
        }
    }

    public static final String eink2IconIdFor(Context context, AppEntry app, Map<String, Integer> overrides) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        String pkg = app.getPkg();
        if (Intrinsics.areEqual(pkg, context.getPackageName()) || FocusKt.focusSettingsPkgs(context).contains(pkg)) {
            return "settings";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "dialer", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "telecom", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "incallui", false, 2, (Object) null)) {
            return HintConstants.AUTOFILL_HINT_PHONE;
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "camera", false, 2, (Object) null)) {
            return "camera";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "deskclock", false, 2, (Object) null) || StringsKt.endsWith$default(pkg, ".clock", false, 2, (Object) null)) {
            return "clock";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "calendar", false, 2, (Object) null)) {
            return "calendar";
        }
        if (E2_BROWSER_PKGS.contains(pkg) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "browser", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "firefox", false, 2, (Object) null)) {
            return "browser";
        }
        if (Intrinsics.areEqual(pkg, "com.google.android.gm") || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "gmail", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) NotificationCompat.CATEGORY_EMAIL, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "mail", false, 2, (Object) null)) {
            return "mail";
        }
        if (E2_CHAT_PKGS.contains(pkg)) {
            return "chat";
        }
        if (E2_SNS_PKGS.contains(pkg)) {
            return "sns";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "weather", false, 2, (Object) null)) {
            return "weather";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "kindle", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "book", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "reader", false, 2, (Object) null)) {
            return "book";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "amazon", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "shopping", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "shop", false, 2, (Object) null)) {
            return "shopping";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "bank", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "paypay", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) pkg, (CharSequence) "wallet", false, 2, (Object) null)) {
            return "money";
        }
        if (StringsKt.contains$default((CharSequence) pkg, (CharSequence) "maps", false, 2, (Object) null)) {
            return "map";
        }
        switch (CategoryResolver.INSTANCE.resolve(context, app, overrides)) {
            case 0:
                return "game";
            case 1:
                return "music";
            case 2:
                return "video";
            case 3:
                return "photo";
            case 4:
                return "sns";
            case 5:
                return "memo";
            case 6:
                return "map";
            case 7:
                return "memo";
            default:
                return "memo";
        }
    }

    public static final void E2CategoryIcon(final String iconId, Modifier modifier, Boolean filled, boolean inverted, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Boolean bool;
        boolean inverted2;
        Object value$iv;
        Modifier modifier3;
        Boolean filled2;
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        Composer $composer2 = $composer.startRestartGroup(207807874);
        ComposerKt.sourceInformation($composer2, "C(E2CategoryIcon)P(1,3)952@31786L7,956@31945L109:Eink2.kt#xib241");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(iconId) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            bool = filled;
        } else if (($changed & 384) == 0) {
            bool = filled;
            $dirty |= $composer2.changed(bool) ? 256 : 128;
        } else {
            bool = filled;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            inverted2 = inverted;
        } else if (($changed & 3072) == 0) {
            inverted2 = inverted;
            $dirty |= $composer2.changed(inverted2) ? 2048 : 1024;
        } else {
            inverted2 = inverted;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            filled2 = bool;
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            Boolean filled3 = i3 != 0 ? null : bool;
            boolean inverted3 = i4 != 0 ? false : inverted2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(207807874, $dirty, -1, "com.qnaiv.folddesktop.E2CategoryIcon (Eink2.kt:951)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            boolean useFilled = filled3 != null ? filled3.booleanValue() : Eink2Icons.INSTANCE.favoriteFilled(context, iconId);
            $composer2.startReplaceGroup(-1008048338);
            ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | $composer2.changed(useFilled) | (($dirty & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = Eink2Icons.INSTANCE.bitmap(context, iconId, useFilled, inverted3);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Bitmap bmp = (Bitmap) value$iv;
            $composer2.endReplaceGroup();
            if (bmp != null) {
                $composer2.startReplaceGroup(-1184595127);
                ComposerKt.sourceInformation($composer2, "960@32086L168");
                ImageKt.m292Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), null, modifier4, null, null, 0.0f, null, FilterQuality.INSTANCE.m3942getNonefv9h1I(), $composer2, (($dirty << 3) & 896) | 48, MenuKt.InTransitionDuration);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1184410491);
                ComposerKt.sourceInformation($composer2, "967@32276L44");
                BoxKt.Box(BorderKt.m248borderxT4_qwU$default(modifier4, Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            filled2 = filled3;
            inverted2 = inverted3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Boolean bool2 = filled2;
            final boolean z = inverted2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.E2CategoryIcon$lambda$60(iconId, modifier5, bool2, z, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeNew$lambda$62$lambda$61(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeNew$lambda$64$lambda$63(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeNew$lambda$68$lambda$67(AppEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Eink2HomeNew$lambda$70$lambda$69(WebShortcut it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x0164  */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0170  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0181  */
    /* JADX WARN: Code duplicated, block: B:117:0x0187  */
    /* JADX WARN: Code duplicated, block: B:118:0x018c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x0199  */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:162:0x0203  */
    /* JADX WARN: Code duplicated, block: B:164:0x0207  */
    /* JADX WARN: Code duplicated, block: B:167:0x0210  */
    /* JADX WARN: Code duplicated, block: B:169:0x0215  */
    /* JADX WARN: Code duplicated, block: B:172:0x021b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0220  */
    /* JADX WARN: Code duplicated, block: B:175:0x0224  */
    /* JADX WARN: Code duplicated, block: B:177:0x022c  */
    /* JADX WARN: Code duplicated, block: B:178:0x022f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0234  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:189:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x026c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0273  */
    /* JADX WARN: Code duplicated, block: B:194:0x0279  */
    /* JADX WARN: Code duplicated, block: B:196:0x0297  */
    /* JADX WARN: Code duplicated, block: B:197:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:199:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:203:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:204:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:210:0x0307  */
    /* JADX WARN: Code duplicated, block: B:211:0x0314  */
    /* JADX WARN: Code duplicated, block: B:213:0x031f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0323  */
    /* JADX WARN: Code duplicated, block: B:216:0x032a  */
    /* JADX WARN: Code duplicated, block: B:218:0x032e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0335  */
    /* JADX WARN: Code duplicated, block: B:221:0x0339  */
    /* JADX WARN: Code duplicated, block: B:223:0x0352  */
    /* JADX WARN: Code duplicated, block: B:224:0x035e  */
    /* JADX WARN: Code duplicated, block: B:226:0x036a  */
    /* JADX WARN: Code duplicated, block: B:228:0x036e  */
    /* JADX WARN: Code duplicated, block: B:230:0x0387  */
    /* JADX WARN: Code duplicated, block: B:231:0x0393  */
    /* JADX WARN: Code duplicated, block: B:233:0x039f  */
    /* JADX WARN: Code duplicated, block: B:236:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:239:0x040f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0428  */
    /* JADX WARN: Code duplicated, block: B:244:0x0464  */
    /* JADX WARN: Code duplicated, block: B:87:0x0139  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0156  */
    public static final void Eink2HomeNew(final List<AppEntry> apps, final List<String> pinned, final List<QuickFolder> folders, List<WebShortcut> list, final boolean usageAccess, final int resumeTick, final Function0<Unit> onOpenDrawer, final Function1<? super AppEntry, Unit> onAppMenu, final Function2<? super QuickFolder, ? super String, Unit> onFolderRename, final Function1<? super QuickFolder, Unit> onFolderDissolve, Function1<? super WebShortcut, Unit> function1, Function1<? super List<String>, Unit> function2, Function0<Unit> function0, List<String> list2, List<String> list3, Function1<? super AppEntry, Unit> function3, Function1<? super WebShortcut, Unit> function4, Composer $composer, final int $changed, final int $changed1, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Function1<? super AppEntry, Unit> function5;
        int i11;
        int i12;
        List<WebShortcut> listEmptyList;
        Function1<? super WebShortcut, Unit> function6;
        Function1<? super List<String>, Unit> function7;
        Function0<Unit> function8;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        Function1<? super AppEntry, Unit> function9;
        Function1<? super WebShortcut, Unit> function10;
        Composer $composer2;
        List<String> list4;
        Function1<? super AppEntry, Unit> function11;
        Function1<? super WebShortcut, Unit> function12;
        Function1<? super List<String>, Unit> function13;
        Function0<Unit> function14;
        List<String> list5;
        List<WebShortcut> list6;
        Function1<? super WebShortcut, Unit> function15;
        Object it$iv;
        Object value$iv;
        Object it$iv2;
        Object value$iv2;
        Object it$iv3;
        Object value$iv3;
        Object it$iv4;
        Object value$iv4;
        Object it$iv5;
        Object value$iv5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(onOpenDrawer, "onOpenDrawer");
        Intrinsics.checkNotNullParameter(onAppMenu, "onAppMenu");
        Intrinsics.checkNotNullParameter(onFolderRename, "onFolderRename");
        Intrinsics.checkNotNullParameter(onFolderDissolve, "onFolderDissolve");
        Composer $composer3 = $composer.startRestartGroup(325673249);
        ComposerKt.sourceInformation($composer3, "C(Eink2HomeNew)P(!1,12,2,15,16,14,7,3,6,5,11,9,8!1,13)986@32832L2,987@32882L2,988@32919L2,991@33056L2,992@33103L2,994@33125L19,995@33204L633,995@33149L688:Eink2.kt#xib241");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(apps) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(pinned) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(folders) ? 256 : 128;
        }
        int i13 = i & 8;
        if (i13 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(usageAccess) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changed(resumeTick) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(onOpenDrawer) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if ((12582912 & $changed) == 0) {
                i2 = $composer3.changedInstance(onAppMenu) ? 8388608 : 4194304;
            }
            if ((i & 256) != 0) {
                if ((100663296 & $changed) == 0) {
                    if ($composer3.changedInstance(onFolderRename)) {
                        i3 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i3 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if ((805306368 & $changed) == 0) {
                        if ($composer3.changedInstance(onFolderDissolve)) {
                            i4 = 536870912;
                        } else {
                            i4 = 268435456;
                        }
                    }
                    i5 = i & 1024;
                    if (i5 != 0) {
                        $dirty1 |= 6;
                    } else if (($changed1 & 6) != 0) {
                        $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
                    }
                    i6 = i & 2048;
                    if (i6 != 0) {
                        $dirty1 |= 48;
                    } else if (($changed1 & 48) != 0) {
                        $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
                    }
                    i7 = i & 4096;
                    if (i7 != 0) {
                        $dirty1 |= 384;
                    } else if (($changed1 & 384) != 0) {
                        $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
                    }
                    i8 = i & 8192;
                    if (i8 != 0) {
                        $dirty1 |= 3072;
                    } else if (($changed1 & 3072) != 0) {
                        $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
                    }
                    i9 = i & 16384;
                    if (i9 != 0) {
                        $dirty1 |= 24576;
                    } else if (($changed1 & 24576) != 0) {
                        $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
                    }
                    i10 = i & 32768;
                    if (i10 != 0) {
                        $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function5 = function3;
                    } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        function5 = function3;
                        $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
                    } else {
                        function5 = function3;
                    }
                    i11 = i & 65536;
                    if (i11 != 0) {
                        $dirty1 |= 1572864;
                    } else if (($changed1 & 1572864) != 0) {
                        if ($composer3.changedInstance(function4)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        $dirty1 |= i12;
                    }
                    if (($dirty & 306783379) != 306783378 && (599187 & $dirty1) == 599186 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        list6 = list;
                        function15 = function1;
                        function13 = function2;
                        function14 = function0;
                        list5 = list2;
                        list4 = list3;
                        function12 = function4;
                        $composer2 = $composer3;
                        function11 = function5;
                    } else {
                        if (i13 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list;
                        }
                        if (i5 != 0) {
                            $composer3.startReplaceGroup(1976379983);
                            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                            it$iv5 = $composer3.rememberedValue();
                            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv5);
                            } else {
                                value$iv5 = it$iv5;
                            }
                            $composer3.endReplaceGroup();
                            function6 = (Function1) value$iv5;
                        } else {
                            function6 = function1;
                        }
                        if (i6 != 0) {
                            $composer3.startReplaceGroup(1976381583);
                            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                            it$iv4 = $composer3.rememberedValue();
                            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv4);
                            } else {
                                value$iv4 = it$iv4;
                            }
                            $composer3.endReplaceGroup();
                            function7 = (Function1) value$iv4;
                        } else {
                            function7 = function2;
                        }
                        if (i7 != 0) {
                            $composer3.startReplaceGroup(1976382767);
                            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                            it$iv3 = $composer3.rememberedValue();
                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv3);
                            } else {
                                value$iv3 = it$iv3;
                            }
                            $composer3.endReplaceGroup();
                            function8 = (Function0) value$iv3;
                        } else {
                            function8 = function0;
                        }
                        if (i8 != 0) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        } else {
                            listEmptyList2 = list2;
                        }
                        if (i9 != 0) {
                            listEmptyList3 = CollectionsKt.emptyList();
                        } else {
                            listEmptyList3 = list3;
                        }
                        if (i10 != 0) {
                            $composer3.startReplaceGroup(1976387151);
                            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                            it$iv2 = $composer3.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv2;
                            }
                            $composer3.endReplaceGroup();
                            function9 = (Function1) value$iv2;
                        } else {
                            function9 = function5;
                        }
                        if (i11 != 0) {
                            $composer3.startReplaceGroup(1976388655);
                            ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                            it$iv = $composer3.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer3.endReplaceGroup();
                            function10 = (Function1) value$iv;
                        } else {
                            function10 = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                        }
                        FontFamily font = rememberEink2Font($composer3, 0);
                        ProvidedValue<FontFamily> providedValueProvides = LocalEink2Font.provides(font);
                        final List<WebShortcut> list7 = listEmptyList;
                        final Function1<? super WebShortcut, Unit> function16 = function6;
                        final Function1<? super List<String>, Unit> function17 = function7;
                        final Function0<Unit> function18 = function8;
                        final List<String> list8 = listEmptyList2;
                        final List<String> list9 = listEmptyList3;
                        final Function1<? super AppEntry, Unit> function19 = function9;
                        final Function1<? super WebShortcut, Unit> function20 = function10;
                        Function2<Composer, Integer, Unit> function21 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                                ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                    }
                                    Eink2Kt.Eink2HomeContent(apps, pinned, folders, list7, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function16, function17, function18, list8, list9, function19, function20, $composer4, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        };
                        $composer2 = $composer3;
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(565417441, true, function21, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list4 = listEmptyList3;
                        function11 = function9;
                        function12 = function10;
                        function13 = function7;
                        function14 = function8;
                        list5 = listEmptyList2;
                        list6 = listEmptyList;
                        function15 = function6;
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final List<WebShortcut> list10 = list6;
                        final Function1<? super WebShortcut, Unit> function22 = function15;
                        final Function1<? super List<String>, Unit> function23 = function13;
                        final Function0<Unit> function24 = function14;
                        final List<String> list11 = list5;
                        final List<String> list12 = list4;
                        final Function1<? super AppEntry, Unit> function25 = function11;
                        final Function1<? super WebShortcut, Unit> function26 = function12;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list10, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function22, function23, function24, list11, list12, function25, function26, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 = 805306368;
                $dirty |= i4;
                i5 = i & 1024;
                if (i5 != 0) {
                    $dirty1 |= 6;
                } else if (($changed1 & 6) != 0) {
                    $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
                }
                i6 = i & 2048;
                if (i6 != 0) {
                    $dirty1 |= 48;
                } else if (($changed1 & 48) != 0) {
                    $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
                }
                i7 = i & 4096;
                if (i7 != 0) {
                    $dirty1 |= 384;
                } else if (($changed1 & 384) != 0) {
                    $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
                }
                i8 = i & 8192;
                if (i8 != 0) {
                    $dirty1 |= 3072;
                } else if (($changed1 & 3072) != 0) {
                    $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
                }
                i9 = i & 16384;
                if (i9 != 0) {
                    $dirty1 |= 24576;
                } else if (($changed1 & 24576) != 0) {
                    $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
                }
                i10 = i & 32768;
                if (i10 != 0) {
                    $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function5 = function3;
                } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    function5 = function3;
                    $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
                } else {
                    function5 = function3;
                }
                i11 = i & 65536;
                if (i11 != 0) {
                    $dirty1 |= 1572864;
                } else if (($changed1 & 1572864) != 0) {
                    if ($composer3.changedInstance(function4)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    $dirty1 |= i12;
                }
                if (($dirty & 306783379) != 306783378) {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font2 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides2 = LocalEink2Font.provides(font2);
                    final List<WebShortcut> list13 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function110 = function6;
                    final Function1<? super List<String>, Unit> function111 = function7;
                    final Function0<Unit> function112 = function8;
                    final List<String> list14 = listEmptyList2;
                    final List<String> list15 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function113 = function9;
                    final Function1<? super WebShortcut, Unit> function27 = function10;
                    Function2<Composer, Integer, Unit> function28 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list13, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function110, function111, function112, list14, list15, function113, function27, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(565417441, true, function28, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                } else {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font3 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides3 = LocalEink2Font.provides(font3);
                    final List<WebShortcut> list16 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function114 = function6;
                    final Function1<? super List<String>, Unit> function115 = function7;
                    final Function0<Unit> function116 = function8;
                    final List<String> list17 = listEmptyList2;
                    final List<String> list18 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function117 = function9;
                    final Function1<? super WebShortcut, Unit> function29 = function10;
                    Function2<Composer, Integer, Unit> function210 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list16, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function114, function115, function116, list17, list18, function117, function29, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides3, ComposableLambdaKt.rememberComposableLambda(565417441, true, function210, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list19 = list6;
                    final Function1 function211 = function15;
                    final Function1 function212 = function13;
                    final Function0 function213 = function14;
                    final List list110 = list5;
                    final List list111 = list4;
                    final Function1 function214 = function11;
                    final Function1 function215 = function12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list19, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function211, function212, function213, list110, list111, function214, function215, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 = 100663296;
            $dirty |= i3;
            if ((i & 512) != 0) {
                if ((805306368 & $changed) == 0) {
                    if ($composer3.changedInstance(onFolderDissolve)) {
                        i4 = 536870912;
                    } else {
                        i4 = 268435456;
                    }
                }
                i5 = i & 1024;
                if (i5 != 0) {
                    $dirty1 |= 6;
                } else if (($changed1 & 6) != 0) {
                    $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
                }
                i6 = i & 2048;
                if (i6 != 0) {
                    $dirty1 |= 48;
                } else if (($changed1 & 48) != 0) {
                    $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
                }
                i7 = i & 4096;
                if (i7 != 0) {
                    $dirty1 |= 384;
                } else if (($changed1 & 384) != 0) {
                    $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
                }
                i8 = i & 8192;
                if (i8 != 0) {
                    $dirty1 |= 3072;
                } else if (($changed1 & 3072) != 0) {
                    $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
                }
                i9 = i & 16384;
                if (i9 != 0) {
                    $dirty1 |= 24576;
                } else if (($changed1 & 24576) != 0) {
                    $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
                }
                i10 = i & 32768;
                if (i10 != 0) {
                    $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function5 = function3;
                } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    function5 = function3;
                    $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
                } else {
                    function5 = function3;
                }
                i11 = i & 65536;
                if (i11 != 0) {
                    $dirty1 |= 1572864;
                } else if (($changed1 & 1572864) != 0) {
                    if ($composer3.changedInstance(function4)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    $dirty1 |= i12;
                }
                if (($dirty & 306783379) != 306783378) {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font4 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides4 = LocalEink2Font.provides(font4);
                    final List<WebShortcut> list112 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function118 = function6;
                    final Function1<? super List<String>, Unit> function119 = function7;
                    final Function0<Unit> function1110 = function8;
                    final List<String> list113 = listEmptyList2;
                    final List<String> list114 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function1111 = function9;
                    final Function1<? super WebShortcut, Unit> function216 = function10;
                    Function2<Composer, Integer, Unit> function217 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list112, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function118, function119, function1110, list113, list114, function1111, function216, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides4, ComposableLambdaKt.rememberComposableLambda(565417441, true, function217, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                } else {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font5 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides5 = LocalEink2Font.provides(font5);
                    final List<WebShortcut> list115 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function1112 = function6;
                    final Function1<? super List<String>, Unit> function1113 = function7;
                    final Function0<Unit> function1114 = function8;
                    final List<String> list116 = listEmptyList2;
                    final List<String> list117 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function1115 = function9;
                    final Function1<? super WebShortcut, Unit> function218 = function10;
                    Function2<Composer, Integer, Unit> function219 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list115, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function1112, function1113, function1114, list116, list117, function1115, function218, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides5, ComposableLambdaKt.rememberComposableLambda(565417441, true, function219, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list118 = list6;
                    final Function1 function2110 = function15;
                    final Function1 function2111 = function13;
                    final Function0 function2112 = function14;
                    final List list119 = list5;
                    final List list1110 = list4;
                    final Function1 function2113 = function11;
                    final Function1 function2114 = function12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list118, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function2110, function2111, function2112, list119, list1110, function2113, function2114, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 = 805306368;
            $dirty |= i4;
            i5 = i & 1024;
            if (i5 != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
            }
            i6 = i & 2048;
            if (i6 != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
            }
            i7 = i & 4096;
            if (i7 != 0) {
                $dirty1 |= 384;
            } else if (($changed1 & 384) != 0) {
                $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
            }
            i8 = i & 8192;
            if (i8 != 0) {
                $dirty1 |= 3072;
            } else if (($changed1 & 3072) != 0) {
                $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
            }
            i9 = i & 16384;
            if (i9 != 0) {
                $dirty1 |= 24576;
            } else if (($changed1 & 24576) != 0) {
                $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
            }
            i10 = i & 32768;
            if (i10 != 0) {
                $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function3;
            } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                function5 = function3;
                $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
            } else {
                function5 = function3;
            }
            i11 = i & 65536;
            if (i11 != 0) {
                $dirty1 |= 1572864;
            } else if (($changed1 & 1572864) != 0) {
                if ($composer3.changedInstance(function4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                $dirty1 |= i12;
            }
            if (($dirty & 306783379) != 306783378) {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font6 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides6 = LocalEink2Font.provides(font6);
                final List<WebShortcut> list1111 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function1116 = function6;
                final Function1<? super List<String>, Unit> function1117 = function7;
                final Function0<Unit> function1118 = function8;
                final List<String> list1112 = listEmptyList2;
                final List<String> list1113 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function1119 = function9;
                final Function1<? super WebShortcut, Unit> function2115 = function10;
                Function2<Composer, Integer, Unit> function2116 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list1111, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function1116, function1117, function1118, list1112, list1113, function1119, function2115, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides6, ComposableLambdaKt.rememberComposableLambda(565417441, true, function2116, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            } else {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font7 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides7 = LocalEink2Font.provides(font7);
                final List<WebShortcut> list1114 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function11110 = function6;
                final Function1<? super List<String>, Unit> function11111 = function7;
                final Function0<Unit> function11112 = function8;
                final List<String> list1115 = listEmptyList2;
                final List<String> list1116 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function11113 = function9;
                final Function1<? super WebShortcut, Unit> function2117 = function10;
                Function2<Composer, Integer, Unit> function2118 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list1114, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function11110, function11111, function11112, list1115, list1116, function11113, function2117, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides7, ComposableLambdaKt.rememberComposableLambda(565417441, true, function2118, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list1117 = list6;
                final Function1 function2119 = function15;
                final Function1 function21110 = function13;
                final Function0 function21111 = function14;
                final List list1118 = list5;
                final List list1119 = list4;
                final Function1 function21112 = function11;
                final Function1 function21113 = function12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list1117, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function2119, function21110, function21111, list1118, list1119, function21112, function21113, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = 12582912;
        $dirty |= i2;
        if ((i & 256) != 0) {
            if ((100663296 & $changed) == 0) {
                if ($composer3.changedInstance(onFolderRename)) {
                    i3 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i3 = 33554432;
                }
            }
            if ((i & 512) != 0) {
                if ((805306368 & $changed) == 0) {
                    if ($composer3.changedInstance(onFolderDissolve)) {
                        i4 = 536870912;
                    } else {
                        i4 = 268435456;
                    }
                }
                i5 = i & 1024;
                if (i5 != 0) {
                    $dirty1 |= 6;
                } else if (($changed1 & 6) != 0) {
                    $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
                }
                i6 = i & 2048;
                if (i6 != 0) {
                    $dirty1 |= 48;
                } else if (($changed1 & 48) != 0) {
                    $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
                }
                i7 = i & 4096;
                if (i7 != 0) {
                    $dirty1 |= 384;
                } else if (($changed1 & 384) != 0) {
                    $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
                }
                i8 = i & 8192;
                if (i8 != 0) {
                    $dirty1 |= 3072;
                } else if (($changed1 & 3072) != 0) {
                    $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
                }
                i9 = i & 16384;
                if (i9 != 0) {
                    $dirty1 |= 24576;
                } else if (($changed1 & 24576) != 0) {
                    $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
                }
                i10 = i & 32768;
                if (i10 != 0) {
                    $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function5 = function3;
                } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    function5 = function3;
                    $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
                } else {
                    function5 = function3;
                }
                i11 = i & 65536;
                if (i11 != 0) {
                    $dirty1 |= 1572864;
                } else if (($changed1 & 1572864) != 0) {
                    if ($composer3.changedInstance(function4)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    $dirty1 |= i12;
                }
                if (($dirty & 306783379) != 306783378) {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font8 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides8 = LocalEink2Font.provides(font8);
                    final List<WebShortcut> list11110 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function11114 = function6;
                    final Function1<? super List<String>, Unit> function11115 = function7;
                    final Function0<Unit> function11116 = function8;
                    final List<String> list11111 = listEmptyList2;
                    final List<String> list11112 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function11117 = function9;
                    final Function1<? super WebShortcut, Unit> function21114 = function10;
                    Function2<Composer, Integer, Unit> function21115 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list11110, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function11114, function11115, function11116, list11111, list11112, function11117, function21114, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides8, ComposableLambdaKt.rememberComposableLambda(565417441, true, function21115, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                } else {
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i5 != 0) {
                        $composer3.startReplaceGroup(1976379983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv5 = $composer3.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        function6 = (Function1) value$iv5;
                    } else {
                        function6 = function1;
                    }
                    if (i6 != 0) {
                        $composer3.startReplaceGroup(1976381583);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv4 = $composer3.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv4;
                        }
                        $composer3.endReplaceGroup();
                        function7 = (Function1) value$iv4;
                    } else {
                        function7 = function2;
                    }
                    if (i7 != 0) {
                        $composer3.startReplaceGroup(1976382767);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        function8 = (Function0) value$iv3;
                    } else {
                        function8 = function0;
                    }
                    if (i8 != 0) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    if (i9 != 0) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList3 = list3;
                    }
                    if (i10 != 0) {
                        $composer3.startReplaceGroup(1976387151);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer3.endReplaceGroup();
                        function9 = (Function1) value$iv2;
                    } else {
                        function9 = function5;
                    }
                    if (i11 != 0) {
                        $composer3.startReplaceGroup(1976388655);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function10 = (Function1) value$iv;
                    } else {
                        function10 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                    }
                    FontFamily font9 = rememberEink2Font($composer3, 0);
                    ProvidedValue<FontFamily> providedValueProvides9 = LocalEink2Font.provides(font9);
                    final List<WebShortcut> list11113 = listEmptyList;
                    final Function1<? super WebShortcut, Unit> function11118 = function6;
                    final Function1<? super List<String>, Unit> function11119 = function7;
                    final Function0<Unit> function111110 = function8;
                    final List<String> list11114 = listEmptyList2;
                    final List<String> list11115 = listEmptyList3;
                    final Function1<? super AppEntry, Unit> function111111 = function9;
                    final Function1<? super WebShortcut, Unit> function21116 = function10;
                    Function2<Composer, Integer, Unit> function21117 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                            ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                                }
                                Eink2Kt.Eink2HomeContent(apps, pinned, folders, list11113, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function11118, function11119, function111110, list11114, list11115, function111111, function21116, $composer4, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    $composer2 = $composer3;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides9, ComposableLambdaKt.rememberComposableLambda(565417441, true, function21117, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = listEmptyList3;
                    function11 = function9;
                    function12 = function10;
                    function13 = function7;
                    function14 = function8;
                    list5 = listEmptyList2;
                    list6 = listEmptyList;
                    function15 = function6;
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list11116 = list6;
                    final Function1 function21118 = function15;
                    final Function1 function21119 = function13;
                    final Function0 function211110 = function14;
                    final List list11117 = list5;
                    final List list11118 = list4;
                    final Function1 function211111 = function11;
                    final Function1 function211112 = function12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list11116, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function21118, function21119, function211110, list11117, list11118, function211111, function211112, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 = 805306368;
            $dirty |= i4;
            i5 = i & 1024;
            if (i5 != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
            }
            i6 = i & 2048;
            if (i6 != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
            }
            i7 = i & 4096;
            if (i7 != 0) {
                $dirty1 |= 384;
            } else if (($changed1 & 384) != 0) {
                $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
            }
            i8 = i & 8192;
            if (i8 != 0) {
                $dirty1 |= 3072;
            } else if (($changed1 & 3072) != 0) {
                $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
            }
            i9 = i & 16384;
            if (i9 != 0) {
                $dirty1 |= 24576;
            } else if (($changed1 & 24576) != 0) {
                $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
            }
            i10 = i & 32768;
            if (i10 != 0) {
                $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function3;
            } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                function5 = function3;
                $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
            } else {
                function5 = function3;
            }
            i11 = i & 65536;
            if (i11 != 0) {
                $dirty1 |= 1572864;
            } else if (($changed1 & 1572864) != 0) {
                if ($composer3.changedInstance(function4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                $dirty1 |= i12;
            }
            if (($dirty & 306783379) != 306783378) {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font10 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides10 = LocalEink2Font.provides(font10);
                final List<WebShortcut> list11119 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function111112 = function6;
                final Function1<? super List<String>, Unit> function111113 = function7;
                final Function0<Unit> function111114 = function8;
                final List<String> list111110 = listEmptyList2;
                final List<String> list111111 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function111115 = function9;
                final Function1<? super WebShortcut, Unit> function211113 = function10;
                Function2<Composer, Integer, Unit> function211114 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list11119, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function111112, function111113, function111114, list111110, list111111, function111115, function211113, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides10, ComposableLambdaKt.rememberComposableLambda(565417441, true, function211114, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            } else {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font11 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides11 = LocalEink2Font.provides(font11);
                final List<WebShortcut> list111112 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function111116 = function6;
                final Function1<? super List<String>, Unit> function111117 = function7;
                final Function0<Unit> function111118 = function8;
                final List<String> list111113 = listEmptyList2;
                final List<String> list111114 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function111119 = function9;
                final Function1<? super WebShortcut, Unit> function211115 = function10;
                Function2<Composer, Integer, Unit> function211116 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list111112, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function111116, function111117, function111118, list111113, list111114, function111119, function211115, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides11, ComposableLambdaKt.rememberComposableLambda(565417441, true, function211116, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list111115 = list6;
                final Function1 function211117 = function15;
                final Function1 function211118 = function13;
                final Function0 function211119 = function14;
                final List list111116 = list5;
                final List list111117 = list4;
                final Function1 function2111110 = function11;
                final Function1 function2111111 = function12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list111115, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function211117, function211118, function211119, list111116, list111117, function2111110, function2111111, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 = 100663296;
        $dirty |= i3;
        if ((i & 512) != 0) {
            if ((805306368 & $changed) == 0) {
                if ($composer3.changedInstance(onFolderDissolve)) {
                    i4 = 536870912;
                } else {
                    i4 = 268435456;
                }
            }
            i5 = i & 1024;
            if (i5 != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
            }
            i6 = i & 2048;
            if (i6 != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
            }
            i7 = i & 4096;
            if (i7 != 0) {
                $dirty1 |= 384;
            } else if (($changed1 & 384) != 0) {
                $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
            }
            i8 = i & 8192;
            if (i8 != 0) {
                $dirty1 |= 3072;
            } else if (($changed1 & 3072) != 0) {
                $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
            }
            i9 = i & 16384;
            if (i9 != 0) {
                $dirty1 |= 24576;
            } else if (($changed1 & 24576) != 0) {
                $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
            }
            i10 = i & 32768;
            if (i10 != 0) {
                $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function3;
            } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                function5 = function3;
                $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
            } else {
                function5 = function3;
            }
            i11 = i & 65536;
            if (i11 != 0) {
                $dirty1 |= 1572864;
            } else if (($changed1 & 1572864) != 0) {
                if ($composer3.changedInstance(function4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                $dirty1 |= i12;
            }
            if (($dirty & 306783379) != 306783378) {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font12 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides12 = LocalEink2Font.provides(font12);
                final List<WebShortcut> list111118 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function1111110 = function6;
                final Function1<? super List<String>, Unit> function1111111 = function7;
                final Function0<Unit> function1111112 = function8;
                final List<String> list111119 = listEmptyList2;
                final List<String> list1111110 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function1111113 = function9;
                final Function1<? super WebShortcut, Unit> function2111112 = function10;
                Function2<Composer, Integer, Unit> function2111113 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list111118, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function1111110, function1111111, function1111112, list111119, list1111110, function1111113, function2111112, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides12, ComposableLambdaKt.rememberComposableLambda(565417441, true, function2111113, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            } else {
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i5 != 0) {
                    $composer3.startReplaceGroup(1976379983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv5 = $composer3.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    $composer3.endReplaceGroup();
                    function6 = (Function1) value$iv5;
                } else {
                    function6 = function1;
                }
                if (i6 != 0) {
                    $composer3.startReplaceGroup(1976381583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv4 = $composer3.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    $composer3.endReplaceGroup();
                    function7 = (Function1) value$iv4;
                } else {
                    function7 = function2;
                }
                if (i7 != 0) {
                    $composer3.startReplaceGroup(1976382767);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    function8 = (Function0) value$iv3;
                } else {
                    function8 = function0;
                }
                if (i8 != 0) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = list2;
                }
                if (i9 != 0) {
                    listEmptyList3 = CollectionsKt.emptyList();
                } else {
                    listEmptyList3 = list3;
                }
                if (i10 != 0) {
                    $composer3.startReplaceGroup(1976387151);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer3.endReplaceGroup();
                    function9 = (Function1) value$iv2;
                } else {
                    function9 = function5;
                }
                if (i11 != 0) {
                    $composer3.startReplaceGroup(1976388655);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function10 = (Function1) value$iv;
                } else {
                    function10 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
                }
                FontFamily font13 = rememberEink2Font($composer3, 0);
                ProvidedValue<FontFamily> providedValueProvides13 = LocalEink2Font.provides(font13);
                final List<WebShortcut> list1111111 = listEmptyList;
                final Function1<? super WebShortcut, Unit> function1111114 = function6;
                final Function1<? super List<String>, Unit> function1111115 = function7;
                final Function0<Unit> function1111116 = function8;
                final List<String> list1111112 = listEmptyList2;
                final List<String> list1111113 = listEmptyList3;
                final Function1<? super AppEntry, Unit> function1111117 = function9;
                final Function1<? super WebShortcut, Unit> function2111114 = function10;
                Function2<Composer, Integer, Unit> function2111115 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                        ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                            }
                            Eink2Kt.Eink2HomeContent(apps, pinned, folders, list1111111, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function1111114, function1111115, function1111116, list1111112, list1111113, function1111117, function2111114, $composer4, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                };
                $composer2 = $composer3;
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides13, ComposableLambdaKt.rememberComposableLambda(565417441, true, function2111115, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = listEmptyList3;
                function11 = function9;
                function12 = function10;
                function13 = function7;
                function14 = function8;
                list5 = listEmptyList2;
                list6 = listEmptyList;
                function15 = function6;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list1111114 = list6;
                final Function1 function2111116 = function15;
                final Function1 function2111117 = function13;
                final Function0 function2111118 = function14;
                final List list1111115 = list5;
                final List list1111116 = list4;
                final Function1 function2111119 = function11;
                final Function1 function21111110 = function12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list1111114, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function2111116, function2111117, function2111118, list1111115, list1111116, function2111119, function21111110, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 = 805306368;
        $dirty |= i4;
        i5 = i & 1024;
        if (i5 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) != 0) {
            $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
        }
        i6 = i & 2048;
        if (i6 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) != 0) {
            $dirty1 |= $composer3.changedInstance(function2) ? 32 : 16;
        }
        i7 = i & 4096;
        if (i7 != 0) {
            $dirty1 |= 384;
        } else if (($changed1 & 384) != 0) {
            $dirty1 |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        i8 = i & 8192;
        if (i8 != 0) {
            $dirty1 |= 3072;
        } else if (($changed1 & 3072) != 0) {
            $dirty1 |= $composer3.changedInstance(list2) ? 2048 : 1024;
        }
        i9 = i & 16384;
        if (i9 != 0) {
            $dirty1 |= 24576;
        } else if (($changed1 & 24576) != 0) {
            $dirty1 |= $composer3.changedInstance(list3) ? 16384 : 8192;
        }
        i10 = i & 32768;
        if (i10 != 0) {
            $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function5 = function3;
            $dirty1 |= $composer3.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function3;
        }
        i11 = i & 65536;
        if (i11 != 0) {
            $dirty1 |= 1572864;
        } else if (($changed1 & 1572864) != 0) {
            if ($composer3.changedInstance(function4)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            $dirty1 |= i12;
        }
        if (($dirty & 306783379) != 306783378) {
            if (i13 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (i5 != 0) {
                $composer3.startReplaceGroup(1976379983);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv5 = $composer3.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) value$iv5;
            } else {
                function6 = function1;
            }
            if (i6 != 0) {
                $composer3.startReplaceGroup(1976381583);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                $composer3.endReplaceGroup();
                function7 = (Function1) value$iv4;
            } else {
                function7 = function2;
            }
            if (i7 != 0) {
                $composer3.startReplaceGroup(1976382767);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer3.endReplaceGroup();
                function8 = (Function0) value$iv3;
            } else {
                function8 = function0;
            }
            if (i8 != 0) {
                listEmptyList2 = CollectionsKt.emptyList();
            } else {
                listEmptyList2 = list2;
            }
            if (i9 != 0) {
                listEmptyList3 = CollectionsKt.emptyList();
            } else {
                listEmptyList3 = list3;
            }
            if (i10 != 0) {
                $composer3.startReplaceGroup(1976387151);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer3.endReplaceGroup();
                function9 = (Function1) value$iv2;
            } else {
                function9 = function5;
            }
            if (i11 != 0) {
                $composer3.startReplaceGroup(1976388655);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer3.endReplaceGroup();
                function10 = (Function1) value$iv;
            } else {
                function10 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
            }
            FontFamily font14 = rememberEink2Font($composer3, 0);
            ProvidedValue<FontFamily> providedValueProvides14 = LocalEink2Font.provides(font14);
            final List<WebShortcut> list1111117 = listEmptyList;
            final Function1<? super WebShortcut, Unit> function1111118 = function6;
            final Function1<? super List<String>, Unit> function1111119 = function7;
            final Function0<Unit> function11111110 = function8;
            final List<String> list1111118 = listEmptyList2;
            final List<String> list1111119 = listEmptyList3;
            final Function1<? super AppEntry, Unit> function11111111 = function9;
            final Function1<? super WebShortcut, Unit> function21111111 = function10;
            Function2<Composer, Integer, Unit> function21111112 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                    ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                        }
                        Eink2Kt.Eink2HomeContent(apps, pinned, folders, list1111117, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function1111118, function1111119, function11111110, list1111118, list1111119, function11111111, function21111111, $composer4, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            };
            $composer2 = $composer3;
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides14, ComposableLambdaKt.rememberComposableLambda(565417441, true, function21111112, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list4 = listEmptyList3;
            function11 = function9;
            function12 = function10;
            function13 = function7;
            function14 = function8;
            list5 = listEmptyList2;
            list6 = listEmptyList;
            function15 = function6;
        } else {
            if (i13 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (i5 != 0) {
                $composer3.startReplaceGroup(1976379983);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv5 = $composer3.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$62$lambda$61((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) value$iv5;
            } else {
                function6 = function1;
            }
            if (i6 != 0) {
                $composer3.startReplaceGroup(1976381583);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$64$lambda$63((List) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                $composer3.endReplaceGroup();
                function7 = (Function1) value$iv4;
            } else {
                function7 = function2;
            }
            if (i7 != 0) {
                $composer3.startReplaceGroup(1976382767);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer3.endReplaceGroup();
                function8 = (Function0) value$iv3;
            } else {
                function8 = function0;
            }
            if (i8 != 0) {
                listEmptyList2 = CollectionsKt.emptyList();
            } else {
                listEmptyList2 = list2;
            }
            if (i9 != 0) {
                listEmptyList3 = CollectionsKt.emptyList();
            } else {
                listEmptyList3 = list3;
            }
            if (i10 != 0) {
                $composer3.startReplaceGroup(1976387151);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$68$lambda$67((AppEntry) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer3.endReplaceGroup();
                function9 = (Function1) value$iv2;
            } else {
                function9 = function5;
            }
            if (i11 != 0) {
                $composer3.startReplaceGroup(1976388655);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeNew$lambda$70$lambda$69((WebShortcut) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer3.endReplaceGroup();
                function10 = (Function1) value$iv;
            } else {
                function10 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325673249, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeNew (Eink2.kt:993)");
            }
            FontFamily font15 = rememberEink2Font($composer3, 0);
            ProvidedValue<FontFamily> providedValueProvides15 = LocalEink2Font.provides(font15);
            final List<WebShortcut> list11111110 = listEmptyList;
            final Function1<? super WebShortcut, Unit> function11111112 = function6;
            final Function1<? super List<String>, Unit> function11111113 = function7;
            final Function0<Unit> function11111114 = function8;
            final List<String> list11111111 = listEmptyList2;
            final List<String> list11111112 = listEmptyList3;
            final Function1<? super AppEntry, Unit> function11111115 = function9;
            final Function1<? super WebShortcut, Unit> function21111113 = function10;
            Function2<Composer, Integer, Unit> function21111114 = new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2HomeNew.6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws Throwable {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) throws Throwable {
                    ComposerKt.sourceInformation($composer4, "C996@33214L617:Eink2.kt#xib241");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(565417441, $changed2, -1, "com.qnaiv.folddesktop.Eink2HomeNew.<anonymous> (Eink2.kt:996)");
                        }
                        Eink2Kt.Eink2HomeContent(apps, pinned, folders, list11111110, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function11111112, function11111113, function11111114, list11111111, list11111112, function11111115, function21111113, $composer4, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            };
            $composer2 = $composer3;
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides15, ComposableLambdaKt.rememberComposableLambda(565417441, true, function21111114, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list4 = listEmptyList3;
            function11 = function9;
            function12 = function10;
            function13 = function7;
            function14 = function8;
            list5 = listEmptyList2;
            list6 = listEmptyList;
            function15 = function6;
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List list11111113 = list6;
            final Function1 function21111115 = function15;
            final Function1 function21111116 = function13;
            final Function0 function21111117 = function14;
            final List list11111114 = list5;
            final List list11111115 = list4;
            final Function1 function21111118 = function11;
            final Function1 function21111119 = function12;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Eink2Kt.Eink2HomeNew$lambda$71(apps, pinned, folders, list11111113, usageAccess, resumeTick, onOpenDrawer, onAppMenu, onFolderRename, onFolderDissolve, function21111115, function21111116, function21111117, list11111114, list11111115, function21111118, function21111119, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:176:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:178:0x0610  */
    /* JADX WARN: Code duplicated, block: B:179:0x061e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0658  */
    /* JADX WARN: Code duplicated, block: B:185:0x0683  */
    /* JADX WARN: Code duplicated, block: B:187:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:188:0x06af  */
    /* JADX WARN: Code duplicated, block: B:191:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:192:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:204:0x0717  */
    /* JADX WARN: Code duplicated, block: B:205:0x071f  */
    /* JADX WARN: Code duplicated, block: B:207:0x073d  */
    /* JADX WARN: Code duplicated, block: B:208:0x074b  */
    /* JADX WARN: Code duplicated, block: B:211:0x0766  */
    /* JADX WARN: Code duplicated, block: B:212:0x0768  */
    /* JADX WARN: Code duplicated, block: B:223:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:224:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:236:0x0823  */
    /* JADX WARN: Not found block with instruction: 0x0568: MOVE (r3v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] */
    public static final void Eink2HomeContent(final List<AppEntry> list, final List<String> list2, final List<QuickFolder> list3, final List<WebShortcut> list4, final boolean usageAccess, final int resumeTick, final Function0<Unit> function0, final Function1<? super AppEntry, Unit> function1, final Function2<? super QuickFolder, ? super String, Unit> function2, final Function1<? super QuickFolder, Unit> function3, final Function1<? super WebShortcut, Unit> function4, final Function1<? super List<String>, Unit> function5, final Function0<Unit> function6, final List<String> list5, final List<String> list6, final Function1<? super AppEntry, Unit> function7, final Function1<? super WebShortcut, Unit> function8, Composer $composer, final int $changed, final int $changed1) throws Throwable {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        int count$iv;
        Object value$iv4;
        Function0<ComposeUiNode> function9;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        boolean z;
        QuickEntry.FolderE ef;
        Composer $composer3;
        final QuickFolder f;
        Object it$iv;
        Object value$iv5;
        boolean z2;
        boolean invalid$iv;
        Object value$iv6;
        boolean z3;
        boolean invalid$iv2;
        Object value$iv7;
        Object it$iv2;
        Object value$iv8;
        boolean invalid$iv3;
        Object value$iv9;
        Object it$iv3;
        Object value$iv10;
        Composer $composer4 = $composer.startRestartGroup(-1998399896);
        ComposerKt.sourceInformation($composer4, "C(Eink2HomeContent)P(!1,12,2,15,16,14,7,3,6,5,11,9,8!1,13)1033@34545L7,1034@34565L47,1035@34629L27,1036@34661L250,1044@34928L44,1045@34990L100,1051@35215L34,1052@35272L66,1055@35361L47,1056@35424L92,1056@35413L103,1060@35537L126,1064@35685L110,1075@36105L6241:Eink2.kt#xib241");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(list2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(list3) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(list4) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer4.changed(usageAccess) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer4.changed(resumeTick) ? 131072 : 65536;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer4.changedInstance(function6) ? 256 : 128;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer4.changedInstance(list6) ? 16384 : 8192;
        }
        if (($dirty & 306259091) != 306259090 || ($dirty1 & 8321) != 8320 || !$composer4.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1998399896, $dirty, $dirty1, "com.qnaiv.folddesktop.Eink2HomeContent (Eink2.kt:1032)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Context context = (Context) objConsume;
            final HomeData d = NowHomeKt.rememberHomeData(list, usageAccess, resumeTick, $composer4, ($dirty & 14) | (($dirty >> 9) & 112) | (($dirty >> 9) & 896));
            $composer4.startReplaceGroup(-769514207);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object value$iv11 = $composer4.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new Prefs(context);
                $composer4.updateRememberedValue(value$iv11);
            }
            Prefs prefs = (Prefs) value$iv11;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-769512960);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            if ($composer4.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                HomeDisplay.INSTANCE.load(context);
                HomeBlocks.INSTANCE.load(context);
                $composer4.updateRememberedValue(Unit.INSTANCE);
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-769504622);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object value$iv12 = $composer4.rememberedValue();
            if (value$iv12 == Composer.INSTANCE.getEmpty()) {
                value$iv12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(NowHomeKt.loadSets(prefs), null, 2, null);
                $composer4.updateRememberedValue(value$iv12);
            }
            MutableState sets$delegate = (MutableState) value$iv12;
            $composer4.endReplaceGroup();
            int size = Eink2HomeContent$lambda$75(sets$delegate).size();
            $composer4.startReplaceGroup(-769502582);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv4 = $composer4.changed(size) | $composer4.changed(list2);
            Object it$iv4 = $composer4.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(FoldersKt.loadQuickOrder(prefs, list2, Eink2HomeContent$lambda$75(sets$delegate).size()), null, 2, null);
                $composer4.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv4;
            }
            MutableState order$delegate = (MutableState) value$iv;
            $composer4.endReplaceGroup();
            final List<QuickEntry> listBuildQuickEntriesFromOrder = FoldersKt.buildQuickEntriesFromOrder(Eink2HomeContent$lambda$78(order$delegate), list, list3, list4, Eink2HomeContent$lambda$75(sets$delegate));
            $composer4.startReplaceGroup(-769495448);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv5;
            }
            final MutableState sheetOpen$delegate = (MutableState) value$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-769493592);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object value$iv13 = $composer4.rememberedValue();
            if (value$iv13 == Composer.INSTANCE.getEmpty()) {
                value$iv13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv13);
            }
            final MutableState openFolder$delegate = (MutableState) value$iv13;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-769490763);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object value$iv14 = $composer4.rememberedValue();
            if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv14);
            }
            final MutableState folderMenu$delegate = (MutableState) value$iv14;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-769488702);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            Object value$iv15 = $composer4.rememberedValue();
            if (value$iv15 == Composer.INSTANCE.getEmpty()) {
                value$iv15 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Eink2Kt.Eink2HomeContent$lambda$90$lambda$89(sheetOpen$delegate);
                    }
                };
                $composer4.updateRememberedValue(value$iv15);
            }
            $composer4.endReplaceGroup();
            EffectsKt.SideEffect((Function0) value$iv15, $composer4, 6);
            int $dirty2 = $dirty;
            long nowMinute = d.getNowMinute();
            $composer4.startReplaceGroup(-769485052);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv5 = $composer4.changed(nowMinute);
            Object it$iv6 = $composer4.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date(d.getNowMinute() * 60000));
                $composer4.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv6;
            }
            final String clockText = (String) value$iv3;
            $composer4.endReplaceGroup();
            List<CalEvent> events = d.getEvents();
            $composer4.startReplaceGroup(-769480332);
            ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
            boolean invalid$iv6 = $composer4.changed(events);
            Object it$iv7 = $composer4.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                long t = NowHomeKt.dayStartMs$default(0, 1, null);
                Iterable $this$count$iv = d.getEvents();
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        CalEvent it = (CalEvent) element$iv;
                        if ((FocusUiKt.dayStartOf(it.getStartMs()) == t) && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                value$iv4 = Integer.valueOf(count$iv);
                $composer4.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv7;
            }
            final int todayCount = ((Number) value$iv4).intValue();
            $composer4.endReplaceGroup();
            Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function9 = constructor;
                $composer4.createNode(function9);
            } else {
                function9 = constructor;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer4);
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int $changed2 = ((6 >> 6) & 112) | 6;
                BoxScope $this$Eink2HomeContent_u24lambda_u24108 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 613683240, "C1076@36208L5009,1076@36174L5043,1188@41226L136,1193@41371L33,1194@41413L17:Eink2.kt#xib241");
                E2Desktop(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-331335791, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1

                    /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Eink2.kt */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $clockText;
                        final /* synthetic */ Context $context;
                        final /* synthetic */ HomeData $d;
                        final /* synthetic */ MutableState<QuickFolder> $folderMenu$delegate;
                        final /* synthetic */ Function1<AppEntry, Unit> $onAppMenu;
                        final /* synthetic */ Function0<Unit> $onOpenSettings;
                        final /* synthetic */ MutableState<QuickEntry.FolderE> $openFolder$delegate;
                        final /* synthetic */ List<QuickEntry> $quickEntries;
                        final /* synthetic */ List<String> $recentPkgs;
                        final /* synthetic */ MutableState<Boolean> $sheetOpen$delegate;
                        final /* synthetic */ int $todayCount;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(int i, String str, HomeData homeData, Function0<Unit> function0, List<? extends QuickEntry> list, List<String> list2, Context context, Function1<? super AppEntry, Unit> function1, MutableState<Boolean> mutableState, MutableState<QuickEntry.FolderE> mutableState2, MutableState<QuickFolder> mutableState3) {
                            this.$todayCount = i;
                            this.$clockText = str;
                            this.$d = homeData;
                            this.$onOpenSettings = function0;
                            this.$quickEntries = list;
                            this.$recentPkgs = list2;
                            this.$context = context;
                            this.$onAppMenu = function1;
                            this.$sheetOpen$delegate = mutableState;
                            this.$openFolder$delegate = mutableState2;
                            this.$folderMenu$delegate = mutableState3;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                            invoke(boxWithConstraintsScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Object value$iv;
                            Object value$iv2;
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            Object value$iv3;
                            Object value$iv4;
                            Object value$iv5;
                            Object value$iv6;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            ComposerKt.sourceInformation($composer, "C1104@37569L3624:Eink2.kt#xib241");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
                            }
                            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1090052613, $dirty, -1, "com.qnaiv.folddesktop.Eink2HomeContent.<anonymous>.<anonymous>.<anonymous> (Eink2.kt:1078)");
                            }
                            float totalH = BoxWithConstraints.mo589getMaxHeightD9Ej5fM();
                            int $this$dp$iv = Dp.m6298compareTo0680j_4(totalH, Dp.m6299constructorimpl(549));
                            boolean roomy = $this$dp$iv >= 0;
                            float other$iv = roomy ? Dp.m6299constructorimpl(119) : Dp.m6299constructorimpl(111);
                            float other$iv2 = Dp.m6299constructorimpl(totalH - other$iv);
                            float fixedH = roomy ? Dp.m6299constructorimpl(346) : Dp.m6299constructorimpl(310);
                            float rowH = roomy ? Dp.m6299constructorimpl(28) : Dp.m6299constructorimpl(27);
                            float arg0$iv = Dp.m6299constructorimpl(other$iv2 - fixedH);
                            int rawCap = RangesKt.coerceIn((int) (arg0$iv / rowH), 0, 3);
                            int eventCap = (rawCap != 0 || this.$todayCount <= 0) ? rawCap : 1;
                            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            String str = this.$clockText;
                            final HomeData homeData = this.$d;
                            Function0<Unit> function3 = this.$onOpenSettings;
                            List<QuickEntry> list = this.$quickEntries;
                            final List<String> list2 = this.$recentPkgs;
                            final Context context = this.$context;
                            Function1<AppEntry, Unit> function4 = this.$onAppMenu;
                            final MutableState<Boolean> mutableState = this.$sheetOpen$delegate;
                            final MutableState<QuickEntry.FolderE> mutableState2 = this.$openFolder$delegate;
                            final MutableState<QuickFolder> mutableState3 = this.$folderMenu$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            int i2 = ((6 >> 6) & 112) | 6;
                            ColumnScope $this$invoke_u24lambda_u2416 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 2138430048, "C1110@37860L20,1111@37916L25,1105@37622L394,1114@38037L1995,1166@40416L169,1172@40672L19,1173@40732L19,1159@40053L720,1175@40794L381:Eink2.kt#xib241");
                            Intrinsics.checkNotNull(str);
                            int battery = homeData.getBattery();
                            float fM6299constructorimpl = roomy ? Dp.m6299constructorimpl(5) : Dp.m6299constructorimpl(4);
                            $composer.startReplaceGroup(761722358);
                            ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0252: CONSTRUCTOR (r2v63 'value$iv' java.lang.Object) = (r9v4 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] call: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1.1.invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):void, file: classes3.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 25 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 1961
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$1$lambda$0(MutableState $sheetOpen$delegate) {
                                Eink2Kt.Eink2HomeContent$lambda$82($sheetOpen$delegate, true);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$3$lambda$2() {
                                FocusNav.INSTANCE.openPomo(-1);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$9$lambda$8$lambda$5$lambda$4(MutableState $sheetOpen$delegate) {
                                Eink2Kt.Eink2HomeContent$lambda$82($sheetOpen$delegate, true);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$9$lambda$8$lambda$7$lambda$6(HomeData $d, Context $context) {
                                $d.setFocusSessions(FocusStore.INSTANCE.loadSessions($context));
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$11$lambda$10(Context $context, List $recentPkgs, AppEntry app) {
                                Intrinsics.checkNotNullParameter(app, "app");
                                NowHomeKt.onBarAppTap($context, app, false, $recentPkgs);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$13$lambda$12(MutableState $openFolder$delegate, QuickEntry.FolderE it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                $openFolder$delegate.setValue(it);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$16$lambda$15$lambda$14(MutableState $folderMenu$delegate, QuickFolder it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                $folderMenu$delegate.setValue(it);
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer5, int $changed3) {
                            ComposerKt.sourceInformation($composer5, "C1077@36265L4942,1077@36222L4985:Eink2.kt#xib241");
                            if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-331335791, $changed3, -1, "com.qnaiv.folddesktop.Eink2HomeContent.<anonymous>.<anonymous> (Eink2.kt:1077)");
                                }
                                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1090052613, true, new AnonymousClass1(todayCount, clockText, d, function6, listBuildQuickEntriesFromOrder, list6, context, function1, sheetOpen$delegate, openFolder$delegate, folderMenu$delegate), $composer5, 54), $composer5, 3078, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer5.skipToGroupEnd();
                        }
                    }, $composer4, 54), $composer4, 54, 0);
                    NowHomeKt.HabitPendingCard(PaddingKt.m685paddingqDBjuR0$default($this$Eink2HomeContent_u24lambda_u24108.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(96), 7, null), $composer4, 0, 0);
                    NowHomeKt.HomeLongPressMenu($this$Eink2HomeContent_u24lambda_u24108, function6, $composer4, ($changed2 & 14) | (($dirty1 >> 3) & 112));
                    NowHomeKt.HomeEditOverlay($this$Eink2HomeContent_u24lambda_u24108, $composer4, $changed2 & 14);
                    $composer4.startReplaceGroup(1682526717);
                    ComposerKt.sourceInformation($composer4, "1198@41578L21,1196@41468L145");
                    if (Eink2HomeContent$lambda$81(sheetOpen$delegate)) {
                        $composer4.startReplaceGroup(1682531002);
                        ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                        it$iv3 = $composer4.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv10 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$95$lambda$94(sheetOpen$delegate);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = it$iv3;
                        }
                        $composer4.endReplaceGroup();
                        int i2 = (($dirty2 >> 9) & 112) | 3072 | (($dirty2 << 6) & 896);
                        $composer2 = $composer4;
                        z = false;
                        EpaperRedesignKt.EpaperTimelineSheet(d, usageAccess, list, (Function0) value$iv10, $composer2, i2);
                    } else {
                        $composer2 = $composer4;
                        z = false;
                    }
                    $composer2.endReplaceGroup();
                    ef = Eink2HomeContent$lambda$84(openFolder$delegate);
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(1682533360);
                    ComposerKt.sourceInformation($composer3, "*1204@41737L21,1205@41788L99,1202@41668L233");
                    if (ef != null) {
                        $composer3.startReplaceGroup(-68368103);
                        ComposerKt.sourceInformation($composer3, r5);
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv8 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$100$lambda$97$lambda$96(openFolder$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv8);
                        } else {
                            value$iv8 = it$iv2;
                        }
                        Function0 function10 = (Function0) value$iv8;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-68366393);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                        if (($dirty2 & 29360128) == 8388608) {
                            invalid$iv3 = true;
                        } else {
                            invalid$iv3 = z;
                        }
                        Object it$iv8 = $composer3.rememberedValue();
                        if (!invalid$iv3 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                            value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda38
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$100$lambda$99$lambda$98(function1, openFolder$delegate, (AppEntry) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv9);
                        } else {
                            value$iv9 = it$iv8;
                        }
                        $composer3.endReplaceGroup();
                        NowHomeKt.FolderPopup(ef, function10, (Function1) value$iv9, $composer3, 48);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    f = Eink2HomeContent$lambda$87(folderMenu$delegate);
                    $composer3.startReplaceGroup(1682542717);
                    ComposerKt.sourceInformation($composer3, "*1214@42029L21,1215@42079L109,1219@42219L97,1212@41955L375");
                    if (f == null) {
                        $composer3.startReplaceGroup(-68358759);
                        ComposerKt.sourceInformation($composer3, r5);
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda39
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$102$lambda$101(folderMenu$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv;
                        }
                        Function0 function11 = (Function0) value$iv5;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-68357071);
                        ComposerKt.sourceInformation($composer3, r5);
                        if (($dirty2 & 234881024) == 67108864) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        invalid$iv = r51.changedInstance(f) | z2;
                        Object it$iv9 = $composer3.rememberedValue();
                        if (!invalid$iv || it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv6 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$104$lambda$103(function2, f, folderMenu$delegate, (String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv6);
                        } else {
                            value$iv6 = it$iv9;
                        }
                        Function1 function12 = (Function1) value$iv6;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-68352603);
                        ComposerKt.sourceInformation($composer3, r5);
                        if (($dirty2 & 1879048192) == 536870912) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        invalid$iv2 = r51.changedInstance(f) | z3;
                        Object it$iv10 = $composer3.rememberedValue();
                        if (!invalid$iv2 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                            value$iv7 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda41
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$106$lambda$105(function3, f, folderMenu$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = it$iv10;
                        }
                        $composer3.endReplaceGroup();
                        NowHomeKt.FolderMenuDialog(f, function11, function12, (Function0) value$iv7, $composer3, 48);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    r51.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r51);
                    ComposerKt.sourceInformationMarkerEnd(r51);
                    ComposerKt.sourceInformationMarkerEnd(r51);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int $changed3 = ((6 >> 6) & 112) | 6;
                BoxScope $this$Eink2HomeContent_u24lambda_u24109 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 613683240, "C1076@36208L5009,1076@36174L5043,1188@41226L136,1193@41371L33,1194@41413L17:Eink2.kt#xib241");
                E2Desktop(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-331335791, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1

                    /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Eink2.kt */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $clockText;
                        final /* synthetic */ Context $context;
                        final /* synthetic */ HomeData $d;
                        final /* synthetic */ MutableState<QuickFolder> $folderMenu$delegate;
                        final /* synthetic */ Function1<AppEntry, Unit> $onAppMenu;
                        final /* synthetic */ Function0<Unit> $onOpenSettings;
                        final /* synthetic */ MutableState<QuickEntry.FolderE> $openFolder$delegate;
                        final /* synthetic */ List<QuickEntry> $quickEntries;
                        final /* synthetic */ List<String> $recentPkgs;
                        final /* synthetic */ MutableState<Boolean> $sheetOpen$delegate;
                        final /* synthetic */ int $todayCount;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(int i, String str, HomeData homeData, Function0<Unit> function0, List<? extends QuickEntry> list, List<String> list2, Context context, Function1<? super AppEntry, Unit> function1, MutableState<Boolean> mutableState, MutableState<QuickEntry.FolderE> mutableState2, MutableState<QuickFolder> mutableState3) {
                            this.$todayCount = i;
                            this.$clockText = str;
                            this.$d = homeData;
                            this.$onOpenSettings = function0;
                            this.$quickEntries = list;
                            this.$recentPkgs = list2;
                            this.$context = context;
                            this.$onAppMenu = function1;
                            this.$sheetOpen$delegate = mutableState;
                            this.$openFolder$delegate = mutableState2;
                            this.$folderMenu$delegate = mutableState3;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                            invoke(boxWithConstraintsScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0252: CONSTRUCTOR (r2v63 'value$iv' java.lang.Object) = (r9v4 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] call: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1.1.invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 20 more
                            */
                        public final void invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope r91, androidx.compose.runtime.Composer r92, int r93) {
                            /*
                                Method dump skipped, instruction units count: 1961
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.qnaiv.folddesktop.Eink2Kt$Eink2HomeContent$3$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$1$lambda$0(MutableState $sheetOpen$delegate) {
                            Eink2Kt.Eink2HomeContent$lambda$82($sheetOpen$delegate, true);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$3$lambda$2() {
                            FocusNav.INSTANCE.openPomo(-1);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$9$lambda$8$lambda$5$lambda$4(MutableState $sheetOpen$delegate) {
                            Eink2Kt.Eink2HomeContent$lambda$82($sheetOpen$delegate, true);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$9$lambda$8$lambda$7$lambda$6(HomeData $d, Context $context) {
                            $d.setFocusSessions(FocusStore.INSTANCE.loadSessions($context));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$11$lambda$10(Context $context, List $recentPkgs, AppEntry app) {
                            Intrinsics.checkNotNullParameter(app, "app");
                            NowHomeKt.onBarAppTap($context, app, false, $recentPkgs);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$13$lambda$12(MutableState $openFolder$delegate, QuickEntry.FolderE it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            $openFolder$delegate.setValue(it);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$16$lambda$15$lambda$14(MutableState $folderMenu$delegate, QuickFolder it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            $folderMenu$delegate.setValue(it);
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer5, int $changed4) {
                        ComposerKt.sourceInformation($composer5, "C1077@36265L4942,1077@36222L4985:Eink2.kt#xib241");
                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-331335791, $changed4, -1, "com.qnaiv.folddesktop.Eink2HomeContent.<anonymous>.<anonymous> (Eink2.kt:1077)");
                            }
                            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1090052613, true, new AnonymousClass1(todayCount, clockText, d, function6, listBuildQuickEntriesFromOrder, list6, context, function1, sheetOpen$delegate, openFolder$delegate, folderMenu$delegate), $composer5, 54), $composer5, 3078, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer5.skipToGroupEnd();
                    }
                }, $composer4, 54), $composer4, 54, 0);
                NowHomeKt.HabitPendingCard(PaddingKt.m685paddingqDBjuR0$default($this$Eink2HomeContent_u24lambda_u24109.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6299constructorimpl(96), 7, null), $composer4, 0, 0);
                NowHomeKt.HomeLongPressMenu($this$Eink2HomeContent_u24lambda_u24109, function6, $composer4, ($changed3 & 14) | (($dirty1 >> 3) & 112));
                NowHomeKt.HomeEditOverlay($this$Eink2HomeContent_u24lambda_u24109, $composer4, $changed3 & 14);
                $composer4.startReplaceGroup(1682526717);
                ComposerKt.sourceInformation($composer4, "1198@41578L21,1196@41468L145");
                if (Eink2HomeContent$lambda$81(sheetOpen$delegate)) {
                    $composer4.startReplaceGroup(1682531002);
                    ComposerKt.sourceInformation($composer4, "CC(remember):Eink2.kt#9igjgp");
                    it$iv3 = $composer4.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv10 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.Eink2HomeContent$lambda$108$lambda$95$lambda$94(sheetOpen$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = it$iv3;
                    }
                    $composer4.endReplaceGroup();
                    int i4 = (($dirty2 >> 9) & 112) | 3072 | (($dirty2 << 6) & 896);
                    $composer2 = $composer4;
                    z = false;
                    EpaperRedesignKt.EpaperTimelineSheet(d, usageAccess, list, (Function0) value$iv10, $composer2, i4);
                } else {
                    $composer2 = $composer4;
                    z = false;
                }
                $composer2.endReplaceGroup();
                ef = Eink2HomeContent$lambda$84(openFolder$delegate);
                $composer3 = $composer2;
                $composer3.startReplaceGroup(1682533360);
                ComposerKt.sourceInformation($composer3, "*1204@41737L21,1205@41788L99,1202@41668L233");
                if (ef != null) {
                    $composer3.startReplaceGroup(-68368103);
                    ComposerKt.sourceInformation($composer3, r5);
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.Eink2HomeContent$lambda$108$lambda$100$lambda$97$lambda$96(openFolder$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv2;
                    }
                    Function0 function13 = (Function0) value$iv8;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-68366393);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                    if (($dirty2 & 29360128) == 8388608) {
                        invalid$iv3 = true;
                    } else {
                        invalid$iv3 = z;
                    }
                    Object it$iv11 = $composer3.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    value$iv9 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeContent$lambda$108$lambda$100$lambda$99$lambda$98(function1, openFolder$delegate, (AppEntry) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                    $composer3.endReplaceGroup();
                    NowHomeKt.FolderPopup(ef, function13, (Function1) value$iv9, $composer3, 48);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                f = Eink2HomeContent$lambda$87(folderMenu$delegate);
                $composer3.startReplaceGroup(1682542717);
                ComposerKt.sourceInformation($composer3, "*1214@42029L21,1215@42079L109,1219@42219L97,1212@41955L375");
                if (f == null) {
                    $composer3.startReplaceGroup(-68358759);
                    ComposerKt.sourceInformation($composer3, r5);
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda39
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$102$lambda$101(folderMenu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv;
                    }
                    Function0 function14 = (Function0) value$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-68357071);
                    ComposerKt.sourceInformation($composer3, r5);
                    if (($dirty2 & 234881024) == 67108864) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    invalid$iv = r51.changedInstance(f) | z2;
                    Object it$iv12 = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv6 = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$104$lambda$103(function2, f, folderMenu$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    Function1 function15 = (Function1) value$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-68352603);
                    ComposerKt.sourceInformation($composer3, r5);
                    if (($dirty2 & 1879048192) == 536870912) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    invalid$iv2 = r51.changedInstance(f) | z3;
                    Object it$iv13 = $composer3.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    value$iv7 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.Eink2HomeContent$lambda$108$lambda$107$lambda$106$lambda$105(function3, f, folderMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    $composer3.endReplaceGroup();
                    NowHomeKt.FolderMenuDialog(f, function14, function15, (Function0) value$iv7, $composer3, 48);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                r51.endNode();
                ComposerKt.sourceInformationMarkerEnd(r51);
                ComposerKt.sourceInformationMarkerEnd(r51);
                ComposerKt.sourceInformationMarkerEnd(r51);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer4.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2HomeContent$lambda$109(list, list2, list3, list4, usageAccess, resumeTick, function0, function1, function2, function3, function4, function5, function6, list5, list6, function7, function8, $changed, $changed1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        private static final List<SplitSet> Eink2HomeContent$lambda$75(MutableState<List<SplitSet>> mutableState) {
            MutableState<List<SplitSet>> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        private static final List<String> Eink2HomeContent$lambda$78(MutableState<List<String>> mutableState) {
            MutableState<List<String>> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        private static final boolean Eink2HomeContent$lambda$81(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Eink2HomeContent$lambda$82(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final QuickEntry.FolderE Eink2HomeContent$lambda$84(MutableState<QuickEntry.FolderE> mutableState) {
            MutableState<QuickEntry.FolderE> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        private static final QuickFolder Eink2HomeContent$lambda$87(MutableState<QuickFolder> mutableState) {
            MutableState<QuickFolder> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$90$lambda$89(MutableState $sheetOpen$delegate) {
            HomeUiState.INSTANCE.setTimelineSheetOpen(Eink2HomeContent$lambda$81($sheetOpen$delegate));
            HomeUiState.INSTANCE.setFoldedPage(1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$95$lambda$94(MutableState $sheetOpen$delegate) {
            Eink2HomeContent$lambda$82($sheetOpen$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$100$lambda$97$lambda$96(MutableState $openFolder$delegate) {
            $openFolder$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$100$lambda$99$lambda$98(Function1 $onAppMenu, MutableState $openFolder$delegate, AppEntry app) {
            Intrinsics.checkNotNullParameter(app, "app");
            $openFolder$delegate.setValue(null);
            $onAppMenu.invoke(app);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$107$lambda$102$lambda$101(MutableState $folderMenu$delegate) {
            $folderMenu$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$107$lambda$104$lambda$103(Function2 $onFolderRename, QuickFolder $f, MutableState $folderMenu$delegate, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            $onFolderRename.invoke($f, name);
            $folderMenu$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2HomeContent$lambda$108$lambda$107$lambda$106$lambda$105(Function1 $onFolderDissolve, QuickFolder $f, MutableState $folderMenu$delegate) {
            $onFolderDissolve.invoke($f);
            $folderMenu$delegate.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E2IconRow-bx_4aIg, reason: not valid java name */
        public static final void m6921E2IconRowbx_4aIg(final List<? extends QuickEntry> list, final List<String> list2, float iconSize, float cellW, long labelSize, final Function1<? super AppEntry, Unit> function1, final Function1<? super AppEntry, Unit> function2, final Function1<? super QuickEntry.FolderE, Unit> function3, final Function1<? super QuickFolder, Unit> function4, Composer $composer, final int $changed, final int i) {
            float cellW2;
            long labelSize2;
            Function0<ComposeUiNode> function0;
            float iconSize2;
            float cellW3;
            long labelSize3;
            Composer $composer2 = $composer.startRestartGroup(-98459505);
            ComposerKt.sourceInformation($composer2, "C(E2IconRow)P(1,8,2:c#ui.unit.Dp,0:c#ui.unit.Dp,3:c#ui.unit.TextUnit,5!1,7)1252@43279L7,1253@43307L57,1256@43387L21,1257@43413L2641:Eink2.kt#xib241");
            int $dirty = $changed;
            if ((i & 1) != 0) {
                $dirty |= 6;
            } else if (($changed & 6) == 0) {
                $dirty |= $composer2.changedInstance(list) ? 4 : 2;
            }
            int i2 = i & 4;
            if (i2 != 0) {
                $dirty |= 384;
            } else if (($changed & 384) == 0) {
                $dirty |= $composer2.changed(iconSize) ? 256 : 128;
            }
            int i3 = i & 8;
            if (i3 != 0) {
                $dirty |= 3072;
                cellW2 = cellW;
            } else if (($changed & 3072) == 0) {
                cellW2 = cellW;
                $dirty |= $composer2.changed(cellW2) ? 2048 : 1024;
            } else {
                cellW2 = cellW;
            }
            int i4 = i & 16;
            if (i4 != 0) {
                $dirty |= 24576;
                labelSize2 = labelSize;
            } else if (($changed & 24576) == 0) {
                labelSize2 = labelSize;
                $dirty |= $composer2.changed(labelSize2) ? 16384 : 8192;
            } else {
                labelSize2 = labelSize;
            }
            if ((i & 32) != 0) {
                $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                $dirty |= 1572864;
            } else if (($changed & 1572864) == 0) {
                $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
            }
            if ((i & 128) != 0) {
                $dirty |= 12582912;
            } else if (($changed & 12582912) == 0) {
                $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
            }
            if ((i & 256) != 0) {
                $dirty |= 100663296;
            } else if (($changed & 100663296) == 0) {
                $dirty |= $composer2.changedInstance(function4) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if (($dirty & 38347907) == 38347906 && $composer2.getSkipping()) {
                $composer2.skipToGroupEnd();
                iconSize2 = iconSize;
                cellW3 = cellW2;
                labelSize3 = labelSize2;
            } else {
                float iconSize3 = i2 != 0 ? Dp.m6299constructorimpl(40) : iconSize;
                if (i3 != 0) {
                    cellW2 = Dp.m6299constructorimpl(74);
                }
                if (i4 != 0) {
                    labelSize2 = TextUnitKt.getSp(12.5d);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-98459505, $dirty, -1, "com.qnaiv.folddesktop.E2IconRow (Eink2.kt:1251)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Context context = (Context) objConsume;
                $composer2.startReplaceGroup(-1718069008);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                Object value$iv = $composer2.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = FocusStore.INSTANCE.catOverrides(context);
                    $composer2.updateRememberedValue(value$iv);
                }
                Map overrides = (Map) value$iv;
                $composer2.endReplaceGroup();
                ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
                Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2126120902, "C1261@43513L109,1265@43675L2373,1265@43631L2417:Eink2.kt#xib241");
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 6);
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(971122523, true, new Eink2Kt$E2IconRow$1$1(list, cellW2, scrollState, context, overrides, iconSize3, labelSize2, function1, function2, function3, function4), $composer2, 54), $composer2, 3078, 6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                iconSize2 = iconSize3;
                cellW3 = cellW2;
                labelSize3 = labelSize2;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final float f = iconSize2;
                final float f2 = cellW3;
                final long j = labelSize3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2IconRow_bx_4aIg$lambda$112(list, list2, f, f2, j, function1, function2, function3, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:114:0x0318  */
        /* JADX INFO: renamed from: E2AppCell-1GbgZ-Q, reason: not valid java name */
        public static final void m6918E2AppCell1GbgZQ(final String iconId, final String label, float iconSize, float cellW, long labelSize, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
            float f;
            float f2;
            long j;
            long labelSize2;
            float cellW2;
            CompositionLocalMap localMap$iv$iv;
            MeasurePolicy measurePolicy$iv;
            float iconSize2;
            Composer $composer2 = $composer.startRestartGroup(-1106931379);
            ComposerKt.sourceInformation($composer2, "C(E2AppCell)P(1,3,2:c#ui.unit.Dp,0:c#ui.unit.Dp,4:c#ui.unit.TextUnit)1340@46318L880:Eink2.kt#xib241");
            int $dirty = $changed;
            if ((i & 1) != 0) {
                $dirty |= 6;
            } else if (($changed & 6) == 0) {
                $dirty |= $composer2.changed(iconId) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                $dirty |= 48;
            } else if (($changed & 48) == 0) {
                $dirty |= $composer2.changed(label) ? 32 : 16;
            }
            int i2 = i & 4;
            if (i2 != 0) {
                $dirty |= 384;
                f = iconSize;
            } else if (($changed & 384) == 0) {
                f = iconSize;
                $dirty |= $composer2.changed(f) ? 256 : 128;
            } else {
                f = iconSize;
            }
            int i3 = i & 8;
            if (i3 != 0) {
                $dirty |= 3072;
                f2 = cellW;
            } else if (($changed & 3072) == 0) {
                f2 = cellW;
                $dirty |= $composer2.changed(f2) ? 2048 : 1024;
            } else {
                f2 = cellW;
            }
            int i4 = i & 16;
            if (i4 != 0) {
                $dirty |= 24576;
                j = labelSize;
            } else if (($changed & 24576) == 0) {
                j = labelSize;
                $dirty |= $composer2.changed(j) ? 16384 : 8192;
            } else {
                j = labelSize;
            }
            if ((i & 32) != 0) {
                $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                $dirty |= 1572864;
            } else if (($changed & 1572864) == 0) {
                $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
            }
            if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
                $composer2.skipToGroupEnd();
                iconSize2 = f;
                cellW2 = f2;
                labelSize2 = j;
            } else {
                float iconSize3 = i2 != 0 ? Dp.m6299constructorimpl(40) : f;
                float cellW3 = i3 != 0 ? Dp.m6299constructorimpl(74) : f2;
                labelSize2 = i4 != 0 ? TextUnitKt.getSp(12.5d) : j;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1106931379, $dirty, -1, "com.qnaiv.folddesktop.E2AppCell (Eink2.kt:1339)");
                }
                Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m272combinedClickablecJG_KMw(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, cellW3), (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function1, (47 & 32) != 0 ? null : null, function0), 0.0f, Dp.m6299constructorimpl(2), 1, null);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                cellW2 = cellW3;
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv = localMap$iv$iv2;
                    measurePolicy$iv = measurePolicy$iv2;
                } else {
                    localMap$iv$iv = localMap$iv$iv2;
                    measurePolicy$iv = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1041461140, "C1349@46593L47,1350@46649L29,1357@46990L202:Eink2.kt#xib241");
                    float iconSize4 = iconSize3;
                    E2CategoryIcon(iconId, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, iconSize3), null, false, $composer2, $dirty & 14, 12);
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(3)), $composer2, 6);
                    m6923E2TextZKdV_dI(label, labelSize2, PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2), 0.0f, 2, null), 0L, 0, 0, TextUnitKt.getSp(0), TextAlign.m6181boximpl(TextAlign.INSTANCE.m6188getCentere0LSkKk()), $composer2, (($dirty >> 3) & 14) | 1573248 | (($dirty >> 9) & 112), 56);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    iconSize2 = iconSize4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1041461140, "C1349@46593L47,1350@46649L29,1357@46990L202:Eink2.kt#xib241");
                float iconSize5 = iconSize3;
                E2CategoryIcon(iconId, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, iconSize3), null, false, $composer2, $dirty & 14, 12);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(3)), $composer2, 6);
                m6923E2TextZKdV_dI(label, labelSize2, PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2), 0.0f, 2, null), 0L, 0, 0, TextUnitKt.getSp(0), TextAlign.m6181boximpl(TextAlign.INSTANCE.m6188getCentere0LSkKk()), $composer2, (($dirty >> 3) & 14) | 1573248 | (($dirty >> 9) & 112), 56);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                iconSize2 = iconSize5;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final float f3 = iconSize2;
                final float f4 = cellW2;
                final long j2 = labelSize2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2AppCell_1GbgZ_Q$lambda$114(iconId, label, f3, f4, j2, function0, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2FlowWindow(final HomeData d, final boolean roomy, final Function0<Unit> function0, Composer $composer, final int $changed) {
            Object value$iv;
            Object value$iv2;
            Composer $composer2;
            Composer $composer3 = $composer.startRestartGroup(796196278);
            ComposerKt.sourceInformation($composer3, "C(E2FlowWindow)P(!1,2)1386@47957L157,1391@48132L185,1404@48561L12,1405@48580L5158,1400@48413L5325:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer3.changedInstance(d) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                $dirty |= $composer3.changed(roomy) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(796196278, $dirty2, -1, "com.qnaiv.folddesktop.E2FlowWindow (Eink2.kt:1378)");
                }
                long today = NowHomeKt.dayStartMs$default(0, 1, null);
                long now = d.getNowMinute() * 60000;
                long axisStart = today + 21600000;
                long axisEnd = today + 86400000;
                float span = axisEnd - axisStart;
                List<FocusSession> focusSessions = d.getFocusSessions();
                $composer3.startReplaceGroup(-2034080315);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer3.changed(focusSessions) | $composer3.changed(today);
                Object value$iv3 = $composer3.rememberedValue();
                if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
                    Iterable $this$filter$iv = d.getFocusSessions();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Object it$iv = value$iv3;
                        if (FocusUiKt.dayStartOf(((FocusSession) element$iv$iv).getStartMs()) == today) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        value$iv3 = it$iv;
                    }
                    Iterable $this$sortedBy$iv = (List) destination$iv$iv;
                    value$iv3 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$lambda$117$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            FocusSession it = (FocusSession) t;
                            FocusSession it2 = (FocusSession) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv3);
                }
                List sessions = (List) value$iv3;
                $composer3.endReplaceGroup();
                List<CalEvent> events = d.getEvents();
                $composer3.startReplaceGroup(-2034074687);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changed(events) | $composer3.changed(today);
                int $i$f$cache = 0;
                Object it$iv2 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Iterable $this$filter$iv2 = d.getEvents();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv2) {
                        boolean invalid$iv3 = invalid$iv2;
                        CalEvent it = (CalEvent) element$iv$iv2;
                        if (!it.getAllDay() && FocusUiKt.dayStartOf(it.getStartMs()) == today) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        invalid$iv2 = invalid$iv3;
                        $i$f$cache = $i$f$cache;
                    }
                    Iterable $this$sortedBy$iv2 = (List) destination$iv$iv2;
                    value$iv = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$lambda$120$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            CalEvent it2 = (CalEvent) t;
                            CalEvent it3 = (CalEvent) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(it2.getStartMs()), Long.valueOf(it3.getStartMs()));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                }
                List events2 = (List) value$iv;
                $composer3.endReplaceGroup();
                Iterator it2 = sessions.iterator();
                int setsDone = 0;
                while (it2.hasNext()) {
                    setsDone += ((FocusSession) it2.next()).getSets();
                }
                float trackH = roomy ? Dp.m6299constructorimpl(16) : Dp.m6299constructorimpl(15);
                float fM6299constructorimpl = roomy ? Dp.m6299constructorimpl((float) 3.5d) : Dp.m6299constructorimpl(3);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(-2034061132);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv4 = ($dirty2 & 896) == 256;
                Object it$iv3 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda44
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2FlowWindow$lambda$123$lambda$122(function0);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv3;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                m6924E2WindowWHejsw("今日の流れ", ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv2, 7, null), false, null, fM6299constructorimpl, ComposableLambdaKt.rememberComposableLambda(821208439, true, new C05962(roomy, trackH, axisStart, now, axisEnd, span, sessions, events2, setsDone), $composer2, 54), $composer2, 196614, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2FlowWindow$lambda$124(d, roomy, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float E2FlowWindow$frac(long axisStart, float span, long ms) {
            return RangesKt.coerceIn((ms - axisStart) / span, 0.0f, 1.0f);
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$2, reason: invalid class name and case insensitive filesystem */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C05962 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ long $axisEnd;
            final /* synthetic */ long $axisStart;
            final /* synthetic */ List<CalEvent> $events;
            final /* synthetic */ long $now;
            final /* synthetic */ boolean $roomy;
            final /* synthetic */ List<FocusSession> $sessions;
            final /* synthetic */ int $setsDone;
            final /* synthetic */ float $span;
            final /* synthetic */ float $trackH;

            C05962(boolean z, float f, long j, long j2, long j3, float f2, List<FocusSession> list, List<CalEvent> list2, int i) {
                this.$roomy = z;
                this.$trackH = f;
                this.$axisStart = j;
                this.$now = j2;
                this.$axisEnd = j3;
                this.$span = f2;
                this.$sessions = list;
                this.$events = list2;
                this.$setsDone = i;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0193  */
            /* JADX WARN: Code duplicated, block: B:33:0x019d  */
            /* JADX WARN: Code duplicated, block: B:36:0x024a  */
            /* JADX WARN: Code duplicated, block: B:37:0x0252  */
            /* JADX WARN: Code duplicated, block: B:40:0x02ce  */
            /* JADX WARN: Code duplicated, block: B:43:0x02da  */
            /* JADX WARN: Code duplicated, block: B:44:0x02de  */
            /* JADX WARN: Code duplicated, block: B:55:0x0374  */
            /* JADX WARN: Code duplicated, block: B:56:0x0392  */
            /* JADX WARN: Code duplicated, block: B:60:0x03e3  */
            /* JADX WARN: Code duplicated, block: B:62:0x03fc  */
            /* JADX WARN: Code duplicated, block: B:63:0x03ff  */
            /* JADX WARN: Code duplicated, block: B:65:0x0403  */
            /* JADX WARN: Code duplicated, block: B:69:0x0442  */
            /* JADX WARN: Code duplicated, block: B:70:0x044f  */
            /* JADX WARN: Code duplicated, block: B:73:0x04bf  */
            /* JADX WARN: Code duplicated, block: B:77:0x0406 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
            public final void invoke(ColumnScope E2Window, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                MeasurePolicy measurePolicy$iv;
                float fM6299constructorimpl;
                float fM6299constructorimpl2;
                int compositeKeyHash$iv$iv;
                Function0<ComposeUiNode> constructor;
                Composer $this$Layout_u24lambda_u240$iv$iv;
                String str;
                Iterable $this$filter$iv;
                Collection destination$iv$iv;
                Object it$iv;
                Object value$iv;
                CalEvent it;
                boolean z;
                Intrinsics.checkNotNullParameter(E2Window, "$this$E2Window");
                ComposerKt.sourceInformation($composer, "C1406@48590L5142:Eink2.kt#xib241");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(821208439, $changed, -1, "com.qnaiv.folddesktop.E2FlowWindow.<anonymous> (Eink2.kt:1406)");
                    }
                    Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(11), this.$roomy ? Dp.m6299constructorimpl(8) : Dp.m6299constructorimpl(6));
                    boolean z2 = this.$roomy;
                    final float f = this.$trackH;
                    final long j = this.$axisStart;
                    final long j2 = this.$now;
                    final long j3 = this.$axisEnd;
                    final float f2 = this.$span;
                    final List<FocusSession> list = this.$sessions;
                    final List<CalEvent> list2 = this.$events;
                    int i = this.$setsDone;
                    ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor2;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor2;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i3 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -2043509876, "C1421@49196L1362,1418@49065L1493,1460@50790L2142,1456@50597L2335,1512@52945L80,1515@53038L684:Eink2.kt#xib241");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        if (z2) {
                            fM6299constructorimpl = Dp.m6299constructorimpl(20);
                        } else {
                            fM6299constructorimpl = Dp.m6299constructorimpl(19);
                        }
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.m712height3ABfNKs(modifierFillMaxWidth$default, fM6299constructorimpl), null, false, ComposableLambdaKt.rememberComposableLambda(-1537264853, true, new Eink2Kt$E2FlowWindow$2$1$1(j, j2, j3, f2), $composer, 54), $composer, 3072, 6);
                        BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m236backgroundbw27NRU$default(BorderKt.m248borderxT4_qwU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null), Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(131539412, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$2$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                                invoke(boxWithConstraintsScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer2, int $changed2) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                ComposerKt.sourceInformation($composer2, "C1503@52618L282:Eink2.kt#xib241");
                                int $dirty = $changed2;
                                if (($changed2 & 6) == 0) {
                                    $dirty |= $composer2.changed(BoxWithConstraints) ? 4 : 2;
                                }
                                if (($dirty & 19) == 18 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(131539412, $dirty, -1, "com.qnaiv.folddesktop.E2FlowWindow.<anonymous>.<anonymous>.<anonymous> (Eink2.kt:1461)");
                                }
                                float w = BoxWithConstraints.mo590getMaxWidthD9Ej5fM();
                                $composer2.startReplaceGroup(-913924033);
                                ComposerKt.sourceInformation($composer2, "");
                                Iterable $this$forEach$iv = list;
                                long j4 = j;
                                long j5 = j3;
                                float f3 = f2;
                                float f4 = f;
                                int $i$f$forEach = 0;
                                Iterator it2 = $this$forEach$iv.iterator();
                                while (it2.hasNext()) {
                                    Object element$iv = it2.next();
                                    FocusSession s = (FocusSession) element$iv;
                                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                                    long start = Math.max(s.getStartMs(), j4);
                                    int $i$f$forEach2 = $i$f$forEach;
                                    Iterator it3 = it2;
                                    long end = Math.min(s.getStartMs() + (((long) s.getMinutes()) * 60000), j5);
                                    $composer2.startReplaceGroup(-913917262);
                                    ComposerKt.sourceInformation($composer2, "1468@51135L437");
                                    if (end > j4 && start < j5) {
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        float other$iv = Eink2Kt.E2FlowWindow$frac(j4, f3, start);
                                        float other$iv2 = (end - start) / f3;
                                        Modifier modifierM731width3ABfNKs = SizeKt.m731width3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m642offsetVpY3zN4$default(companion, Dp.m6299constructorimpl(w * other$iv), 0.0f, 2, null), ((Dp) RangesKt.coerceAtLeast(Dp.m6297boximpl(Dp.m6299constructorimpl(w * other$iv2)), Dp.m6297boximpl(Dp.m6299constructorimpl(6)))).m6313unboximpl());
                                        float other$iv3 = Dp.m6299constructorimpl(4);
                                        Eink2Kt.E2Pattern(2, androidx.compose.foundation.layout.OffsetKt.m642offsetVpY3zN4$default(SizeKt.m712height3ABfNKs(modifierM731width3ABfNKs, Dp.m6299constructorimpl(f4 - other$iv3)), 0.0f, Dp.m6299constructorimpl(2), 1, null), $composer2, 6, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    $this$forEach$iv = $this$forEach$iv2;
                                    j4 = j4;
                                    $i$f$forEach = $i$f$forEach2;
                                    it2 = it3;
                                    $dirty = $dirty;
                                    j5 = j5;
                                }
                                $composer2.endReplaceGroup();
                                $composer2.startReplaceGroup(-913898731);
                                ComposerKt.sourceInformation($composer2, "*1482@51720L810");
                                Iterable $this$forEach$iv3 = list2;
                                float f5 = f;
                                long j6 = j2;
                                long j7 = j;
                                float f6 = f2;
                                float cx = 0.0f;
                                Iterator it4 = $this$forEach$iv3.iterator();
                                while (it4.hasNext()) {
                                    Object element$iv2 = it4.next();
                                    CalEvent e = (CalEvent) element$iv2;
                                    float $i$f$forEach3 = cx;
                                    Iterator it5 = it4;
                                    float other$iv4 = Eink2Kt.E2FlowWindow$frac(j7, f6, e.getStartMs());
                                    float other$iv5 = Dp.m6299constructorimpl(w * other$iv4);
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                                    float other$iv6 = Dp.m6299constructorimpl(4);
                                    float other$iv7 = Dp.m6299constructorimpl(other$iv5 - other$iv6);
                                    long j8 = j7;
                                    float other$iv8 = Dp.m6299constructorimpl(8);
                                    float f7 = f5;
                                    BoxKt.Box(SizeKt.m726size3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4(companion2, other$iv7, Dp.m6299constructorimpl(Dp.m6299constructorimpl(f5 - other$iv8) / 2)), Dp.m6299constructorimpl(8)).then(e.getStartMs() >= j6 ? BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null) : BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null)), $composer2, 0);
                                    cx = $i$f$forEach3;
                                    it4 = it5;
                                    f5 = f7;
                                    $this$forEach$iv3 = $this$forEach$iv4;
                                    j7 = j8;
                                }
                                $composer2.endReplaceGroup();
                                if (j <= j2 && j2 <= j3) {
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    float other$iv9 = Eink2Kt.E2FlowWindow$frac(j, f2, j2);
                                    float other$iv10 = Dp.m6299constructorimpl(w * other$iv9);
                                    float other$iv11 = Dp.m6299constructorimpl((float) 1.5d);
                                    float arg0$iv = Dp.m6299constructorimpl(other$iv10 - other$iv11);
                                    Modifier modifierM731width3ABfNKs2 = SizeKt.m731width3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4(companion3, arg0$iv, Dp.m6299constructorimpl(-5)), Dp.m6299constructorimpl(3));
                                    float arg0$iv2 = f;
                                    float other$iv12 = Dp.m6299constructorimpl(10);
                                    BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(modifierM731width3ABfNKs2, Dp.m6299constructorimpl(arg0$iv2 + other$iv12)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 0);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, 3072, 6);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        if (z2) {
                            fM6299constructorimpl2 = Dp.m6299constructorimpl(6);
                        } else {
                            fM6299constructorimpl2 = Dp.m6299constructorimpl(5);
                        }
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(companion, fM6299constructorimpl2), $composer, 0);
                        Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv2 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(constructor);
                        } else {
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                        }
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i5 = ((6 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 1735338863, "C1516@53085L177,1522@53279L27,1527@53510L85,1526@53455L253:Eink2.kt#xib241");
                        if (i > 0) {
                            str = "集中 まだなし";
                        } else {
                            str = "集中 " + i + "セット済み";
                        }
                        Eink2Kt.m6923E2TextZKdV_dI(str, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, 0L, null, $composer, 48, 252);
                        SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                        $this$filter$iv = list2;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            Iterable $this$filter$iv2 = $this$filter$iv;
                            it = (CalEvent) element$iv$iv;
                            if (it.getStartMs() + 1800000 >= j2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv2;
                        }
                        List upcoming = CollectionsKt.take((List) destination$iv$iv, 3);
                        List list3 = upcoming;
                        $composer.startReplaceGroup(-913839590);
                        ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                        it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Eink2Kt.C05962.invoke$lambda$4$lambda$3$lambda$2$lambda$1((CalEvent) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer.endReplaceGroup();
                        Eink2Kt.m6923E2TextZKdV_dI(CollectionsKt.joinToString$default(list3, str, null, null, 0, null, (Function1) value$iv, 30, null), TextUnitKt.getSp(12.5d), $this$invoke_u24lambda_u244_u24lambda_u243.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0, 0, 0L, null, $composer, 48, 248);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    measurePolicy$iv = measurePolicy$iv2;
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i7 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -2043509876, "C1421@49196L1362,1418@49065L1493,1460@50790L2142,1456@50597L2335,1512@52945L80,1515@53038L684:Eink2.kt#xib241");
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    if (z2) {
                        fM6299constructorimpl = Dp.m6299constructorimpl(20);
                    } else {
                        fM6299constructorimpl = Dp.m6299constructorimpl(19);
                    }
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.m712height3ABfNKs(modifierFillMaxWidth$default2, fM6299constructorimpl), null, false, ComposableLambdaKt.rememberComposableLambda(-1537264853, true, new Eink2Kt$E2FlowWindow$2$1$1(j, j2, j3, f2), $composer, 54), $composer, 3072, 6);
                    BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m236backgroundbw27NRU$default(BorderKt.m248borderxT4_qwU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null), Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(131539412, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$2$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                            invoke(boxWithConstraintsScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            ComposerKt.sourceInformation($composer2, "C1503@52618L282:Eink2.kt#xib241");
                            int $dirty = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty |= $composer2.changed(BoxWithConstraints) ? 4 : 2;
                            }
                            if (($dirty & 19) == 18 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(131539412, $dirty, -1, "com.qnaiv.folddesktop.E2FlowWindow.<anonymous>.<anonymous>.<anonymous> (Eink2.kt:1461)");
                            }
                            float w = BoxWithConstraints.mo590getMaxWidthD9Ej5fM();
                            $composer2.startReplaceGroup(-913924033);
                            ComposerKt.sourceInformation($composer2, "");
                            Iterable $this$forEach$iv = list;
                            long j4 = j;
                            long j5 = j3;
                            float f3 = f2;
                            float f4 = f;
                            int $i$f$forEach = 0;
                            Iterator it2 = $this$forEach$iv.iterator();
                            while (it2.hasNext()) {
                                Object element$iv = it2.next();
                                FocusSession s = (FocusSession) element$iv;
                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                long start = Math.max(s.getStartMs(), j4);
                                int $i$f$forEach2 = $i$f$forEach;
                                Iterator it3 = it2;
                                long end = Math.min(s.getStartMs() + (((long) s.getMinutes()) * 60000), j5);
                                $composer2.startReplaceGroup(-913917262);
                                ComposerKt.sourceInformation($composer2, "1468@51135L437");
                                if (end > j4 && start < j5) {
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    float other$iv = Eink2Kt.E2FlowWindow$frac(j4, f3, start);
                                    float other$iv2 = (end - start) / f3;
                                    Modifier modifierM731width3ABfNKs = SizeKt.m731width3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m642offsetVpY3zN4$default(companion2, Dp.m6299constructorimpl(w * other$iv), 0.0f, 2, null), ((Dp) RangesKt.coerceAtLeast(Dp.m6297boximpl(Dp.m6299constructorimpl(w * other$iv2)), Dp.m6297boximpl(Dp.m6299constructorimpl(6)))).m6313unboximpl());
                                    float other$iv3 = Dp.m6299constructorimpl(4);
                                    Eink2Kt.E2Pattern(2, androidx.compose.foundation.layout.OffsetKt.m642offsetVpY3zN4$default(SizeKt.m712height3ABfNKs(modifierM731width3ABfNKs, Dp.m6299constructorimpl(f4 - other$iv3)), 0.0f, Dp.m6299constructorimpl(2), 1, null), $composer2, 6, 0);
                                }
                                $composer2.endReplaceGroup();
                                $this$forEach$iv = $this$forEach$iv2;
                                j4 = j4;
                                $i$f$forEach = $i$f$forEach2;
                                it2 = it3;
                                $dirty = $dirty;
                                j5 = j5;
                            }
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(-913898731);
                            ComposerKt.sourceInformation($composer2, "*1482@51720L810");
                            Iterable $this$forEach$iv3 = list2;
                            float f5 = f;
                            long j6 = j2;
                            long j7 = j;
                            float f6 = f2;
                            float cx = 0.0f;
                            Iterator it4 = $this$forEach$iv3.iterator();
                            while (it4.hasNext()) {
                                Object element$iv2 = it4.next();
                                CalEvent e = (CalEvent) element$iv2;
                                float $i$f$forEach3 = cx;
                                Iterator it5 = it4;
                                float other$iv4 = Eink2Kt.E2FlowWindow$frac(j7, f6, e.getStartMs());
                                float other$iv5 = Dp.m6299constructorimpl(w * other$iv4);
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                Iterable $this$forEach$iv4 = $this$forEach$iv3;
                                float other$iv6 = Dp.m6299constructorimpl(4);
                                float other$iv7 = Dp.m6299constructorimpl(other$iv5 - other$iv6);
                                long j8 = j7;
                                float other$iv8 = Dp.m6299constructorimpl(8);
                                float f7 = f5;
                                BoxKt.Box(SizeKt.m726size3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4(companion3, other$iv7, Dp.m6299constructorimpl(Dp.m6299constructorimpl(f5 - other$iv8) / 2)), Dp.m6299constructorimpl(8)).then(e.getStartMs() >= j6 ? BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null) : BorderKt.m248borderxT4_qwU$default(BackgroundKt.m236backgroundbw27NRU$default(Modifier.INSTANCE, Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(2), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null)), $composer2, 0);
                                cx = $i$f$forEach3;
                                it4 = it5;
                                f5 = f7;
                                $this$forEach$iv3 = $this$forEach$iv4;
                                j7 = j8;
                            }
                            $composer2.endReplaceGroup();
                            if (j <= j2 && j2 <= j3) {
                                Modifier.Companion companion4 = Modifier.INSTANCE;
                                float other$iv9 = Eink2Kt.E2FlowWindow$frac(j, f2, j2);
                                float other$iv10 = Dp.m6299constructorimpl(w * other$iv9);
                                float other$iv11 = Dp.m6299constructorimpl((float) 1.5d);
                                float arg0$iv = Dp.m6299constructorimpl(other$iv10 - other$iv11);
                                Modifier modifierM731width3ABfNKs2 = SizeKt.m731width3ABfNKs(androidx.compose.foundation.layout.OffsetKt.m641offsetVpY3zN4(companion4, arg0$iv, Dp.m6299constructorimpl(-5)), Dp.m6299constructorimpl(3));
                                float arg0$iv2 = f;
                                float other$iv12 = Dp.m6299constructorimpl(10);
                                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(modifierM731width3ABfNKs2, Dp.m6299constructorimpl(arg0$iv2 + other$iv12)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer2, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 3072, 6);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    if (z2) {
                        fM6299constructorimpl2 = Dp.m6299constructorimpl(6);
                    } else {
                        fM6299constructorimpl2 = Dp.m6299constructorimpl(5);
                    }
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(companion2, fM6299constructorimpl2), $composer, 0);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv3 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i9 = ((6 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u244_u24lambda_u244 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1735338863, "C1516@53085L177,1522@53279L27,1527@53510L85,1526@53455L253:Eink2.kt#xib241");
                    if (i > 0) {
                        str = "集中 まだなし";
                    } else {
                        str = "集中 " + i + "セット済み";
                    }
                    Eink2Kt.m6923E2TextZKdV_dI(str, TextUnitKt.getSp(12.5d), null, 0L, 0, 0, 0L, null, $composer, 48, 252);
                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                    $this$filter$iv = list2;
                    destination$iv$iv = new ArrayList();
                    while (r44.hasNext()) {
                        Iterable $this$filter$iv3 = $this$filter$iv;
                        it = (CalEvent) element$iv$iv;
                        if (it.getStartMs() + 1800000 >= j2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv3;
                    }
                    List upcoming2 = CollectionsKt.take((List) destination$iv$iv, 3);
                    List list4 = upcoming2;
                    $composer.startReplaceGroup(-913839590);
                    ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                    it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FlowWindow$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Eink2Kt.C05962.invoke$lambda$4$lambda$3$lambda$2$lambda$1((CalEvent) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    Eink2Kt.m6923E2TextZKdV_dI(CollectionsKt.joinToString$default(list4, str, null, null, 0, null, (Function1) value$iv, 30, null), TextUnitKt.getSp(12.5d), $this$invoke_u24lambda_u244_u24lambda_u244.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0, 0, 0L, null, $composer, 48, 248);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CharSequence invoke$lambda$4$lambda$3$lambda$2$lambda$1(CalEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return FocusUiKt.fmtClock(it.getStartMs()) + " " + it.getTitle();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2FlowWindow$lambda$123$lambda$122(Function0 $onOpen) {
            $onOpen.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2TodayWindow(final HomeData homeData, final int i, final boolean z, Composer composer, final int i2) {
            Object objSortedWith;
            Object objSortedWith2;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1330577028);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(E2TodayWindow)1552@54202L238,1559@54463L143,1564@54632L149,1581@55196L1463,1577@55067L1592:Eink2.kt#xib241");
            int i3 = i2;
            if ((i2 & 6) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(homeData) ? 4 : 2;
            }
            if ((i2 & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
            }
            int i4 = i3;
            if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1330577028, i4, -1, "com.qnaiv.folddesktop.E2TodayWindow (Eink2.kt:1549)");
                }
                long jDayStartMs$default = NowHomeKt.dayStartMs$default(0, 1, null);
                long jDayStartMs = NowHomeKt.dayStartMs(1);
                composerStartRestartGroup.startReplaceGroup(2015408245);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Eink2.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(jDayStartMs$default);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(jDayStartMs$default);
                    objRememberedValue = "今日 — " + (calendar.get(2) + 1) + "月" + calendar.get(5) + "日（" + NowHomeKt.weekdayJp(jDayStartMs$default) + "）";
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                String str = (String) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                List<CalEvent> events = homeData.getEvents();
                composerStartRestartGroup.startReplaceGroup(2015416502);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Eink2.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(events) | composerStartRestartGroup.changed(jDayStartMs$default);
                int i5 = 0;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    List<CalEvent> events2 = homeData.getEvents();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : events2) {
                        int i6 = i5;
                        if (FocusUiKt.dayStartOf(((CalEvent) obj).getStartMs()) == jDayStartMs$default) {
                            arrayList.add(obj);
                        }
                        i5 = i6;
                    }
                    objSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2TodayWindow$lambda$129$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            CalEvent it = (CalEvent) t;
                            CalEvent it2 = (CalEvent) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objSortedWith);
                } else {
                    objSortedWith = objRememberedValue2;
                }
                List list = (List) objSortedWith;
                composerStartRestartGroup.endReplaceGroup();
                List<CalEvent> events3 = homeData.getEvents();
                composerStartRestartGroup.startReplaceGroup(2015421916);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Eink2.kt#9igjgp");
                boolean zChanged3 = composerStartRestartGroup.changed(events3) | composerStartRestartGroup.changed(jDayStartMs);
                int i7 = 0;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    List<CalEvent> events4 = homeData.getEvents();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : events4) {
                        int i8 = i7;
                        if (FocusUiKt.dayStartOf(((CalEvent) obj2).getStartMs()) == jDayStartMs) {
                            arrayList2.add(obj2);
                        }
                        i7 = i8;
                    }
                    objSortedWith2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2TodayWindow$lambda$132$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            CalEvent it = (CalEvent) t;
                            CalEvent it2 = (CalEvent) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(it.getStartMs()), Long.valueOf(it2.getStartMs()));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objSortedWith2);
                } else {
                    objSortedWith2 = objRememberedValue3;
                }
                List list2 = (List) objSortedWith2;
                composerStartRestartGroup.endReplaceGroup();
                int iCoerceAtLeast = RangesKt.coerceAtLeast(i, !list.isEmpty() ? 1 : 0);
                List listTake = CollectionsKt.take(list, iCoerceAtLeast);
                composer2 = composerStartRestartGroup;
                m6924E2WindowWHejsw(str, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, z ? Dp.m6299constructorimpl((float) 3.5d) : Dp.m6299constructorimpl(3), ComposableLambdaKt.rememberComposableLambda(-314063589, true, new C05991(z, homeData, listTake, listTake.size() < iCoerceAtLeast ? CollectionsKt.take(list2, iCoerceAtLeast - listTake.size()) : CollectionsKt.emptyList(), list, z ? Dp.m6299constructorimpl(4) : Dp.m6299constructorimpl(3)), composerStartRestartGroup, 54), composer2, 196656, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return Eink2Kt.E2TodayWindow$lambda$133(homeData, i, z, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2TodayWindow$1, reason: invalid class name and case insensitive filesystem */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C05991 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ HomeData $d;
            final /* synthetic */ List<CalEvent> $fill;
            final /* synthetic */ boolean $roomy;
            final /* synthetic */ float $rowPadV;
            final /* synthetic */ List<CalEvent> $shown;
            final /* synthetic */ List<CalEvent> $todayEvents;

            C05991(boolean z, HomeData homeData, List<CalEvent> list, List<CalEvent> list2, List<CalEvent> list3, float f) {
                this.$roomy = z;
                this.$d = homeData;
                this.$shown = list;
                this.$fill = list2;
                this.$todayEvents = list3;
                this.$rowPadV = f;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope E2Window, Composer composer, int i) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Composer composer2;
                boolean z;
                boolean z2;
                Arrangement.Vertical vertical;
                Object obj;
                Intrinsics.checkNotNullParameter(E2Window, "$this$E2Window");
                ComposerKt.sourceInformation(composer, "C1582@55206L1447:Eink2.kt#xib241");
                if ((i & 17) != 16 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-314063589, i, -1, "com.qnaiv.folddesktop.E2TodayWindow.<anonymous> (Eink2.kt:1582)");
                    }
                    Modifier modifierM682paddingVpY3zN4 = PaddingKt.m682paddingVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(11), this.$roomy ? Dp.m6299constructorimpl(8) : Dp.m6299constructorimpl(6));
                    boolean z3 = this.$roomy;
                    final HomeData homeData = this.$d;
                    List<CalEvent> list = this.$shown;
                    List<CalEvent> list2 = this.$fill;
                    List<CalEvent> list3 = this.$todayEvents;
                    float f = this.$rowPadV;
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, start, composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    Arrangement.Vertical vertical2 = top;
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM682paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        function0 = constructor;
                        composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        composer.useNode();
                    }
                    Composer composerM3333constructorimpl = androidx.compose.runtime.Updater.m3333constructorimpl(composer);
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3333constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3333constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3333constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3333constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = (i2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    Composer composer3 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1804125318, "C1588@55371L213,1593@55597L80:Eink2.kt#xib241");
                    Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
                    Modifier modifier = modifierMaterializeModifier;
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Alignment.Horizontal horizontal = start;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companion);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    CompositionLocalMap compositionLocalMap = currentCompositionLocalMap;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function1 = constructor2;
                        composer3.createNode(function1);
                    } else {
                        function1 = constructor2;
                        composer3.useNode();
                    }
                    Composer composerM3333constructorimpl2 = androidx.compose.runtime.Updater.m3333constructorimpl(composer3);
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3333constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3333constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3333constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3333constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl(composerM3333constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i7 = ((384 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 252457268, "C1589@55431L41,1590@55489L27,1591@55533L37:Eink2.kt#xib241");
                    Eink2Kt.m6923E2TextZKdV_dI("予定", TextUnitKt.getSp(15), null, 0L, 0, 0, TextUnitKt.getSp(2), null, composer3, 1572918, 188);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0);
                    Eink2Kt.m6923E2TextZKdV_dI(list3.size() + "件", TextUnitKt.getSp(12), null, 0L, 0, 0, 0L, null, composer3, 48, 252);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Arrangement.Vertical vertical3 = null;
                    SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, z3 ? Dp.m6299constructorimpl(4) : Dp.m6299constructorimpl(3)), composer3, 0);
                    int i8 = 1;
                    if (!homeData.getCalGranted()) {
                        composer3.startReplaceGroup(1804429024);
                        ComposerKt.sourceInformation(composer3, "1600@55857L23,1597@55727L221");
                        long sp = TextUnitKt.getSp(14.5d);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        composer3.startReplaceGroup(-1881450756);
                        ComposerKt.sourceInformation(composer3, "CC(remember):Eink2.kt#9igjgp");
                        boolean zChangedInstance = composer3.changedInstance(homeData);
                        Object objRememberedValue = composer3.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            obj = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2TodayWindow$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.C05991.invoke$lambda$5$lambda$2$lambda$1(homeData);
                                }
                            };
                            composer3.updateRememberedValue(obj);
                        } else {
                            obj = objRememberedValue;
                        }
                        composer3.endReplaceGroup();
                        Eink2Kt.m6923E2TextZKdV_dI("カレンダーを許可すると出ます", sp, PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(companion2, false, null, null, (Function0) obj, 7, null), 0.0f, Dp.m6299constructorimpl(4), 1, null), 0L, 0, 0, 0L, null, composer3, 54, 248);
                        composer3.endReplaceGroup();
                        composer2 = composer3;
                    } else if (list.isEmpty() && list2.isEmpty()) {
                        composer3.startReplaceGroup(1804721850);
                        ComposerKt.sourceInformation(composer3, "1604@56025L131");
                        Eink2Kt.m6923E2TextZKdV_dI("予定はありません", TextUnitKt.getSp(14.5d), PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(4), 1, null), 0L, 0, 0, 0L, null, composer3, 438, 248);
                        composer3.endReplaceGroup();
                        composer2 = composer3;
                    } else {
                        composer3.startReplaceGroup(1804898922);
                        ComposerKt.sourceInformation(composer3, "*1616@56506L46");
                        composer3.startReplaceGroup(-1881439564);
                        ComposerKt.sourceInformation(composer3, "*1610@56245L47");
                        int i9 = 0;
                        for (Object obj2 : list) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Modifier modifier2 = modifier;
                            Composer composer4 = composer3;
                            Alignment.Horizontal horizontal2 = horizontal;
                            int i11 = i8;
                            Arrangement.Vertical vertical4 = vertical2;
                            CompositionLocalMap compositionLocalMap2 = compositionLocalMap;
                            float f2 = f;
                            Eink2Kt.m6919E2EventRow6a0pyJM((CalEvent) obj2, false, f, composer4, 48, 0);
                            composer4.startReplaceGroup(-1881436079);
                            ComposerKt.sourceInformation(composer4, "1612@56385L14");
                            if (i9 < CollectionsKt.getLastIndex(list) || ((list2.isEmpty() ? 1 : 0) ^ i11) != 0) {
                                vertical = null;
                                Eink2Kt.E2DottedLine(null, composer4, 0, i11);
                            } else {
                                vertical = null;
                            }
                            composer4.endReplaceGroup();
                            composer3 = composer4;
                            compositionLocalMap = compositionLocalMap2;
                            i9 = i10;
                            f = f2;
                            modifier = modifier2;
                            horizontal = horizontal2;
                            vertical2 = vertical4;
                            vertical3 = vertical;
                            i8 = i11;
                        }
                        float f3 = f;
                        Composer composer5 = composer3;
                        composer5.endReplaceGroup();
                        int i12 = 0;
                        for (Object obj3 : list2) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Composer composer6 = composer5;
                            Eink2Kt.m6919E2EventRow6a0pyJM((CalEvent) obj3, true, f3, composer5, 48, 0);
                            composer6.startReplaceGroup(-1881427829);
                            ComposerKt.sourceInformation(composer6, "1617@56597L14");
                            if (i12 < CollectionsKt.getLastIndex(list2)) {
                                z = false;
                                z2 = true;
                                Eink2Kt.E2DottedLine(null, composer6, 0, 1);
                            } else {
                                z = false;
                                z2 = true;
                            }
                            composer6.endReplaceGroup();
                            i12 = i13;
                            composer5 = composer6;
                        }
                        composer2 = composer5;
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$2$lambda$1(HomeData $d) {
                $d.getRequestCalendar().invoke();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E2EventRow-6a0pyJM, reason: not valid java name */
        public static final void m6919E2EventRow6a0pyJM(final CalEvent e, final boolean tomorrow, float padV, Composer $composer, final int $changed, final int i) {
            float f;
            Object value$iv;
            float padV2;
            Function0<ComposeUiNode> function0;
            Composer $composer2 = $composer.startRestartGroup(-343178893);
            ComposerKt.sourceInformation($composer2, "C(E2EventRow)P(!1,2,1:c#ui.unit.Dp)1629@56827L7,1633@56934L33,1630@56839L804:Eink2.kt#xib241");
            int $dirty = $changed;
            if ((i & 1) != 0) {
                $dirty |= 6;
            } else if (($changed & 6) == 0) {
                $dirty |= $composer2.changed(e) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                $dirty |= 48;
            } else if (($changed & 48) == 0) {
                $dirty |= $composer2.changed(tomorrow) ? 32 : 16;
            }
            int i2 = i & 4;
            if (i2 != 0) {
                $dirty |= 384;
                f = padV;
            } else if (($changed & 384) == 0) {
                f = padV;
                $dirty |= $composer2.changed(f) ? 256 : 128;
            } else {
                f = padV;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
                $composer2.skipToGroupEnd();
                padV2 = f;
            } else {
                float padV3 = i2 != 0 ? Dp.m6299constructorimpl(4) : f;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-343178893, $dirty2, -1, "com.qnaiv.folddesktop.E2EventRow (Eink2.kt:1628)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final Context context = (Context) objConsume;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(-259263605);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(context) | (($dirty2 & 14) == 4);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.E2EventRow_6a0pyJM$lambda$135$lambda$134(context, e);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(ClickableKt.m272combinedClickablecJG_KMw(modifierFillMaxWidth$default, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : null, (47 & 32) != 0 ? null : null, (Function0) value$iv), Dp.m6299constructorimpl(6), padV3);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                padV2 = padV3;
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$E2EventRow_6a0pyJM_u24lambda_u24136 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1989856180, "C1638@57111L140,1643@57260L29,1644@57298L90:Eink2.kt#xib241");
                m6923E2TextZKdV_dI(e.getAllDay() ? "終日" : FocusUiKt.fmtClock(e.getStartMs()), TextUnitKt.getSp(13.5d), SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(52)), 0L, 0, 0, 0L, null, $composer2, 432, 248);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer2, 6);
                m6923E2TextZKdV_dI(e.getTitle(), TextUnitKt.getSp(14.5d), RowScope.weight$default($this$E2EventRow_6a0pyJM_u24lambda_u24136, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0, 0, 0L, null, $composer2, 48, 248);
                if (tomorrow) {
                    $composer2.startReplaceGroup(-1989571942);
                    ComposerKt.sourceInformation($composer2, "1649@57425L28,1650@57466L30");
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
                    E2Chip("明日", false, $composer2, 54);
                    $composer2.endReplaceGroup();
                } else {
                    String location = e.getLocation();
                    if (location == null || StringsKt.isBlank(location)) {
                        $composer2.startReplaceGroup(-1989350695);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1989439107);
                        ComposerKt.sourceInformation($composer2, "1652@57559L28,1653@57600L27");
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer2, 6);
                        String location2 = e.getLocation();
                        Intrinsics.checkNotNull(location2);
                        m6923E2TextZKdV_dI(location2, TextUnitKt.getSp(13), null, 0L, 0, 0, 0L, null, $composer2, 48, 252);
                        $composer2.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final float f2 = padV2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2EventRow_6a0pyJM$lambda$137(e, tomorrow, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2EventRow_6a0pyJM$lambda$135$lambda$134(Context $context, CalEvent $e) {
            NowHomeKt.openCalendarEvent($context, $e);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:210:0x07d6  */
        /* JADX WARN: Code duplicated, block: B:229:0x07d9 A[SYNTHETIC] */
        public static final void E2FocusWindow(final HomeData d, final boolean roomy, Function0<Unit> function0, Composer $composer, final int $changed) {
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Object value$iv4;
            Object value$iv5;
            Object value$iv6;
            Object value$iv7;
            Object value$iv8;
            Object value$iv9;
            Object value$iv10;
            Object value$iv11;
            Object value$iv12;
            Object value$iv13;
            final Function0<Unit> function1;
            final MutableState showRecords$delegate;
            String str;
            int i;
            final MutableState showHabitRecords$delegate;
            Composer $composer2;
            final MutableState showPlanAdd$delegate;
            Object value$iv14;
            List plans;
            boolean z;
            Object value$iv15;
            Object value$iv16;
            Object value$iv17;
            Composer $composer3 = $composer.startRestartGroup(-1051031222);
            ComposerKt.sourceInformation($composer3, "C(E2FocusWindow)P(!1,2)1666@57832L7,1667@57859L30,1668@57913L34,1669@57976L34,1670@58034L34,1671@58094L57,1671@58073L78,1676@58240L143,1681@58402L46,1687@58687L71,1690@58782L74,1693@58876L354,1704@59253L70,1707@59344L63,1710@59428L93,1713@59538L63,1716@59624L66,1724@59851L4758,1719@59695L4914,1885@65442L23,1931@67296L236,1892@65666L1568,1884@65398L2193:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer3.changedInstance(d) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                $dirty |= $composer3.changed(roomy) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
                function1 = function0;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1051031222, $dirty2, -1, "com.qnaiv.folddesktop.E2FocusWindow (Eink2.kt:1665)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer3.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Context context = (Context) objConsume;
                $composer3.startReplaceGroup(1949673308);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                MutableState refresh$delegate = (MutableState) value$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949675040);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                MutableState showRecords$delegate2 = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949677056);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                MutableState showHabitRecords$delegate2 = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949678912);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                MutableState showPlanAdd$delegate2 = (MutableState) value$iv4;
                $composer3.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(1949680855);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Eink2Kt$E2FocusWindow$1$1 value$iv18 = $composer3.rememberedValue();
                if (value$iv18 == Composer.INSTANCE.getEmpty()) {
                    value$iv18 = new Eink2Kt$E2FocusWindow$1$1(refresh$delegate, null);
                    $composer3.updateRememberedValue(value$iv18);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv18, $composer3, 6);
                List<FocusSession> focusSessions = d.getFocusSessions();
                long today = NowHomeKt.dayStartMs$default(0, 1, null);
                $composer3.startReplaceGroup(1949685613);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer3.changed(focusSessions) | $composer3.changed(today);
                Object value$iv19 = $composer3.rememberedValue();
                if (invalid$iv || value$iv19 == Composer.INSTANCE.getEmpty()) {
                    int i2 = 0;
                    List<FocusSession> $this$filter$iv = focusSessions;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        int i3 = i2;
                        FocusSession it = (FocusSession) element$iv$iv;
                        if (FocusUiKt.dayStartOf(it.getStartMs()) == today) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i2 = i3;
                    }
                    Iterable $this$sortedBy$iv = (List) destination$iv$iv;
                    value$iv19 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$lambda$153$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            FocusSession it2 = (FocusSession) t;
                            FocusSession it3 = (FocusSession) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(it2.getStartMs()), Long.valueOf(it3.getStartMs()));
                        }
                    });
                    $composer3.updateRememberedValue(value$iv19);
                }
                List<FocusSession> todaySessions = (List) value$iv19;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949690700);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changed(focusSessions);
                Object it$iv5 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = e2FocusLevels(focusSessions);
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                Function2 levelOf = (Function2) value$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949699845);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv3 = $composer3.changed(todaySessions);
                Object it$iv6 = $composer3.rememberedValue();
                if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    int sets = 0;
                    for (FocusSession it2 : todaySessions) {
                        sets += it2.getSets();
                    }
                    value$iv6 = Integer.valueOf(sets);
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv6;
                }
                int todaySets = ((Number) value$iv6).intValue();
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949702888);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv4 = $composer3.changed(todaySessions);
                Object it$iv7 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                    int iIntValue = 0;
                    for (FocusSession it3 : todaySessions) {
                        iIntValue += Integer.valueOf(it3.getMinutes()).intValue();
                    }
                    value$iv7 = Integer.valueOf(iIntValue);
                    $composer3.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = it$iv7;
                }
                int todayMinutes = ((Number) value$iv7).intValue();
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949706176);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv5 = $composer3.changed(focusSessions) | $composer3.changed(today);
                Object it$iv8 = $composer3.rememberedValue();
                if (invalid$iv5 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Calendar $this$E2FocusWindow_u24lambda_u24162_u24lambda_u24159 = Calendar.getInstance();
                    $this$E2FocusWindow_u24lambda_u24162_u24lambda_u24159.setTimeInMillis(today);
                    int dow = $this$E2FocusWindow_u24lambda_u24162_u24lambda_u24159.get(7);
                    long weekStart = today - (((long) (dow - 1)) * 86400000);
                    List<FocusSession> $this$filter$iv2 = focusSessions;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv2) {
                        int dow2 = dow;
                        FocusSession it4 = (FocusSession) element$iv$iv2;
                        long jDayStartOf = FocusUiKt.dayStartOf(it4.getStartMs());
                        if (weekStart <= jDayStartOf && jDayStartOf <= today) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        dow = dow2;
                        focusSessions = focusSessions;
                    }
                    int sets2 = 0;
                    for (FocusSession it5 : (List) destination$iv$iv2) {
                        sets2 += it5.getSets();
                    }
                    value$iv8 = Integer.valueOf(sets2);
                    $composer3.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv8;
                }
                int weekSets = ((Number) value$iv8).intValue();
                $composer3.endReplaceGroup();
                int iE2FocusWindow$lambda$139 = E2FocusWindow$lambda$139(refresh$delegate);
                $composer3.startReplaceGroup(1949717956);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv6 = $composer3.changed(iE2FocusWindow$lambda$139);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv6 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    value$iv9 = HabitStore.INSTANCE.habitStageByDate(context);
                    $composer3.updateRememberedValue(value$iv9);
                } else {
                    value$iv9 = it$iv9;
                }
                Map habitStages = (Map) value$iv9;
                $composer3.endReplaceGroup();
                int iE2FocusWindow$lambda$1310 = E2FocusWindow$lambda$139(refresh$delegate);
                $composer3.startReplaceGroup(1949720861);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv7 = $composer3.changed(iE2FocusWindow$lambda$1310);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv7 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    value$iv10 = HabitStore.INSTANCE.exercises(context);
                    $composer3.updateRememberedValue(value$iv10);
                } else {
                    value$iv10 = it$iv10;
                }
                List exercises = (List) value$iv10;
                $composer3.endReplaceGroup();
                int iE2FocusWindow$lambda$1311 = E2FocusWindow$lambda$139(refresh$delegate);
                $composer3.startReplaceGroup(1949723579);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv8 = $composer3.changed(iE2FocusWindow$lambda$1311);
                Object it$iv11 = $composer3.rememberedValue();
                if (invalid$iv8 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Iterable $this$associateBy$iv = HabitStore.INSTANCE.doneToday(context);
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                    Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv3 : $this$associateBy$iv) {
                        HabitDone it6 = (HabitDone) element$iv$iv3;
                        destination$iv$iv3.put(it6.getExerciseId(), element$iv$iv3);
                        $this$associateBy$iv = $this$associateBy$iv;
                        capacity$iv = capacity$iv;
                    }
                    value$iv11 = destination$iv$iv3;
                    $composer3.updateRememberedValue(value$iv11);
                } else {
                    value$iv11 = it$iv11;
                }
                Map doneToday = (Map) value$iv11;
                $composer3.endReplaceGroup();
                int iE2FocusWindow$lambda$1312 = E2FocusWindow$lambda$139(refresh$delegate);
                $composer3.startReplaceGroup(1949727069);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv9 = $composer3.changed(iE2FocusWindow$lambda$1312);
                Object it$iv12 = $composer3.rememberedValue();
                if (invalid$iv9 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = FocusStore.INSTANCE.pomoPlans(context);
                    $composer3.updateRememberedValue(value$iv12);
                } else {
                    value$iv12 = it$iv12;
                }
                List plans2 = (List) value$iv12;
                $composer3.endReplaceGroup();
                int iE2FocusWindow$lambda$1313 = E2FocusWindow$lambda$139(refresh$delegate);
                $composer3.startReplaceGroup(1949729824);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv10 = $composer3.changed(iE2FocusWindow$lambda$1313);
                Object it$iv13 = $composer3.rememberedValue();
                if (invalid$iv10 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                    value$iv13 = Integer.valueOf(FocusStore.INSTANCE.pomoFocusMin(context));
                    $composer3.updateRememberedValue(value$iv13);
                } else {
                    value$iv13 = it$iv13;
                }
                int focusMinSet = ((Number) value$iv13).intValue();
                $composer3.endReplaceGroup();
                List plans3 = plans2;
                final MutableState showHabitRecords$delegate3 = showHabitRecords$delegate2;
                function1 = function0;
                m6924E2WindowWHejsw("集中と習慣", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, null, roomy ? Dp.m6299constructorimpl((float) 3.5d) : Dp.m6299constructorimpl(3), ComposableLambdaKt.rememberComposableLambda(-275654231, true, new C05972(roomy, todaySets, todayMinutes, weekSets, showRecords$delegate2, today, levelOf, habitStages, exercises, showHabitRecords$delegate3, doneToday, context, refresh$delegate, plans3, focusMinSet, showPlanAdd$delegate2), $composer3, 54), $composer3, 197046, 8);
                $composer3.startReplaceGroup(1949889593);
                ComposerKt.sourceInformation($composer3, "1863@64687L23,1862@64641L122");
                if (E2FocusWindow$lambda$142(showRecords$delegate2)) {
                    $composer3.startReplaceGroup(1949891797);
                    str = "CC(remember):Eink2.kt#9igjgp";
                    ComposerKt.sourceInformation($composer3, str);
                    Object it$iv14 = $composer3.rememberedValue();
                    if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                        showRecords$delegate = showRecords$delegate2;
                        value$iv17 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2FocusWindow$lambda$170$lambda$169(showRecords$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv17);
                    } else {
                        showRecords$delegate = showRecords$delegate2;
                        value$iv17 = it$iv14;
                    }
                    $composer3.endReplaceGroup();
                    i = 6;
                    FocusUiKt.SessionRecordsDialog((Function0) value$iv17, function1, $composer3, (($dirty2 >> 3) & 112) | 6);
                } else {
                    showRecords$delegate = showRecords$delegate2;
                    str = "CC(remember):Eink2.kt#9igjgp";
                    i = 6;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1949894717);
                ComposerKt.sourceInformation($composer3, "1869@64850L28,1870@64904L13,1868@64806L121");
                if (E2FocusWindow$lambda$145(showHabitRecords$delegate3)) {
                    $composer3.startReplaceGroup(1949897018);
                    ComposerKt.sourceInformation($composer3, str);
                    Object it$iv15 = $composer3.rememberedValue();
                    if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                        showHabitRecords$delegate3 = showHabitRecords$delegate3;
                        value$iv15 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2FocusWindow$lambda$172$lambda$171(showHabitRecords$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv15);
                    } else {
                        showHabitRecords$delegate3 = showHabitRecords$delegate3;
                        value$iv15 = it$iv15;
                    }
                    Function0 function2 = (Function0) value$iv15;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1949898731);
                    ComposerKt.sourceInformation($composer3, str);
                    Object it$iv16 = $composer3.rememberedValue();
                    if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                        showHabitRecords$delegate = refresh$delegate;
                        value$iv16 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2FocusWindow$lambda$174$lambda$173(showHabitRecords$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv16);
                    } else {
                        showHabitRecords$delegate = refresh$delegate;
                        value$iv16 = it$iv16;
                    }
                    $composer3.endReplaceGroup();
                    FocusUiKt.HabitRecordsDialog(function2, (Function0) value$iv16, $composer3, 54);
                } else {
                    showHabitRecords$delegate = refresh$delegate;
                }
                $composer3.endReplaceGroup();
                if (E2FocusWindow$lambda$148(showPlanAdd$delegate2)) {
                    int nowMinOfDay = (int) ((System.currentTimeMillis() - today) / 60000);
                    int firstSlot = ((nowMinOfDay / 30) + 1) * 30;
                    Iterable $this$map$iv = RangesKt.until(0, i);
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        int it7 = ((Number) item$iv$iv).intValue();
                        destination$iv$iv4.add(Integer.valueOf(firstSlot + (it7 * 30)));
                    }
                    Iterable $this$filter$iv3 = (List) destination$iv$iv4;
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filter$iv3) {
                        int it8 = ((Number) element$iv$iv4).intValue();
                        if (it8 < 1440) {
                            Integer numValueOf = Integer.valueOf(it8);
                            plans = plans3;
                            z = plans.contains(numValueOf) ? false : true;
                            if (z) {
                                destination$iv$iv5.add(element$iv$iv4);
                            }
                            plans3 = plans;
                        } else {
                            plans = plans3;
                        }
                        if (z) {
                            destination$iv$iv5.add(element$iv$iv4);
                        }
                        plans3 = plans;
                    }
                    List candidates = (List) destination$iv$iv5;
                    long jM6945getWinBg0d7_KjU = Eink2Palette.INSTANCE.m6945getWinBg0d7_KjU();
                    $composer3.startReplaceGroup(1949915957);
                    ComposerKt.sourceInformation($composer3, str);
                    Object it$iv17 = $composer3.rememberedValue();
                    if (it$iv17 == Composer.INSTANCE.getEmpty()) {
                        showPlanAdd$delegate = showPlanAdd$delegate2;
                        value$iv14 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.E2FocusWindow$lambda$178$lambda$177(showPlanAdd$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv14);
                    } else {
                        showPlanAdd$delegate = showPlanAdd$delegate2;
                        value$iv14 = it$iv17;
                    }
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0((Function0) value$iv14, ComposableSingletons$Eink2Kt.INSTANCE.m6702getLambda1$app_debug(), null, ComposableLambdaKt.rememberComposableLambda(-770648749, true, new AnonymousClass7(showPlanAdd$delegate), $composer3, 54), null, ComposableSingletons$Eink2Kt.INSTANCE.m6704getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-262117904, true, new AnonymousClass8(candidates, context, showHabitRecords$delegate, showPlanAdd$delegate, focusMinSet), $composer3, 54), null, jM6945getWinBg0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 102435894, 0, 16020);
                } else {
                    $composer2 = $composer3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2FocusWindow$lambda$179(d, roomy, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int E2FocusWindow$lambda$139(MutableState<Integer> mutableState) {
            MutableState<Integer> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2FocusWindow$lambda$140(MutableState<Integer> mutableState, int i) {
            mutableState.setValue(Integer.valueOf(i));
        }

        private static final boolean E2FocusWindow$lambda$142(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2FocusWindow$lambda$143(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final boolean E2FocusWindow$lambda$145(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2FocusWindow$lambda$146(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final boolean E2FocusWindow$lambda$148(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2FocusWindow$lambda$149(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2, reason: invalid class name and case insensitive filesystem */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C05972 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ Map<String, HabitDone> $doneToday;
            final /* synthetic */ List<Exercise> $exercises;
            final /* synthetic */ int $focusMinSet;
            final /* synthetic */ Map<String, Integer> $habitStages;
            final /* synthetic */ Function2<Long, Long, Integer> $levelOf;
            final /* synthetic */ List<Integer> $plans;
            final /* synthetic */ MutableState<Integer> $refresh$delegate;
            final /* synthetic */ boolean $roomy;
            final /* synthetic */ MutableState<Boolean> $showHabitRecords$delegate;
            final /* synthetic */ MutableState<Boolean> $showPlanAdd$delegate;
            final /* synthetic */ MutableState<Boolean> $showRecords$delegate;
            final /* synthetic */ long $today;
            final /* synthetic */ int $todayMinutes;
            final /* synthetic */ int $todaySets;
            final /* synthetic */ int $weekSets;

            /* JADX WARN: Multi-variable type inference failed */
            C05972(boolean z, int i, int i2, int i3, MutableState<Boolean> mutableState, long j, Function2<? super Long, ? super Long, Integer> function2, Map<String, Integer> map, List<Exercise> list, MutableState<Boolean> mutableState2, Map<String, HabitDone> map2, Context context, MutableState<Integer> mutableState3, List<Integer> list2, int i4, MutableState<Boolean> mutableState4) {
                this.$roomy = z;
                this.$todaySets = i;
                this.$todayMinutes = i2;
                this.$weekSets = i3;
                this.$showRecords$delegate = mutableState;
                this.$today = j;
                this.$levelOf = function2;
                this.$habitStages = map;
                this.$exercises = list;
                this.$showHabitRecords$delegate = mutableState2;
                this.$doneToday = map2;
                this.$context = context;
                this.$refresh$delegate = mutableState3;
                this.$plans = list2;
                this.$focusMinSet = i4;
                this.$showPlanAdd$delegate = mutableState4;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope E2Window, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Object value$iv;
                Function0<ComposeUiNode> function2;
                Function0<ComposeUiNode> function3;
                Object value$iv2;
                Function0<ComposeUiNode> function4;
                String str;
                Object value$iv3;
                Object value$iv4;
                Object value$iv5;
                Function0<ComposeUiNode> function5;
                Object value$iv6;
                Intrinsics.checkNotNullParameter(E2Window, "$this$E2Window");
                ComposerKt.sourceInformation($composer, "C1729@60066L1422,1772@61497L109,1781@61828L21,1779@61753L1886,1835@63778L825:Eink2.kt#xib241");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-275654231, $changed, -1, "com.qnaiv.folddesktop.E2FocusWindow.<anonymous> (Eink2.kt:1729)");
                }
                Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(11), this.$roomy ? Dp.m6299constructorimpl(7) : Dp.m6299constructorimpl(5));
                boolean z = this.$roomy;
                int i = this.$todaySets;
                int i2 = this.$todayMinutes;
                int i3 = this.$weekSets;
                final MutableState<Boolean> mutableState = this.$showRecords$delegate;
                long j = this.$today;
                Function2<Long, Long, Integer> function6 = this.$levelOf;
                Map<String, Integer> map = this.$habitStages;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Map<String, Integer> map2 = map;
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                Function2<Long, Long, Integer> function7 = function6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                Composer $composer2 = $composer;
                ComposerKt.sourceInformationMarkerStart($composer2, 1061088072, "C1735@60231L389,1747@60633L80,1753@60865L58,1750@60726L752:Eink2.kt#xib241");
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getBottom();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor2;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i7 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u244_u24lambda_u240 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1929565524, "C1739@60362L147,1744@60526L27,1745@60570L36:Eink2.kt#xib241");
                Eink2Kt.m6923E2TextZKdV_dI("今日 " + i + "セット ・ " + FocusUiKt.fmtMinutes(i2), TextUnitKt.getSp(13), null, 0L, 0, 0, 0L, null, $composer2, 48, 252);
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
                Eink2Kt.m6923E2TextZKdV_dI("今週 " + i3 + "セット", TextUnitKt.getSp(12.5d), null, 0L, 0, 0, 0L, null, $composer2, 48, 252);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, z ? Dp.m6299constructorimpl(5) : Dp.m6299constructorimpl(4)), $composer2, 0);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(2));
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceGroup(-381394250);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.C05972.invoke$lambda$4$lambda$2$lambda$1(mutableState);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifierM269clickableXHw0xAI$default = ClickableKt.m269clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv, 7, null);
                int $changed$iv = 48;
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_4, verticalAlignment$iv2, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifierM269clickableXHw0xAI$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer2);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                int i9 = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i10 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1930162956, "C:Eink2.kt#xib241");
                $composer2.startReplaceGroup(2140473303);
                ComposerKt.sourceInformation($composer2, "*1759@61053L393");
                int i11 = 13;
                while (-1 < i11) {
                    Composer $composer3 = $composer2;
                    long day = j - (((long) i11) * 86400000);
                    int $changed$iv2 = $changed$iv;
                    int i12 = i9;
                    RowScope $this$invoke_u24lambda_u244_u24lambda_u244 = $this$invoke_u24lambda_u244_u24lambda_u243;
                    Function2<Long, Long, Integer> function8 = function7;
                    int iIntValue = function8.invoke(Long.valueOf(day), Long.valueOf(j)).intValue();
                    Map<String, Integer> map3 = map2;
                    Integer num = map3.get(FocusKt.focusDateStr(day));
                    Eink2Kt.E2GrassCell(iIntValue, num != null ? num.intValue() : 0, i11 == 0, SizeKt.m726size3ABfNKs(Modifier.INSTANCE, z ? Dp.m6299constructorimpl(11) : Dp.m6299constructorimpl(9)), $composer2, 0, 0);
                    i11--;
                    map2 = map3;
                    function7 = function8;
                    $composer2 = $composer3;
                    $changed$iv = $changed$iv2;
                    i9 = i12;
                    $this$invoke_u24lambda_u244_u24lambda_u243 = $this$invoke_u24lambda_u244_u24lambda_u244;
                }
                Composer $composer4 = $composer2;
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                BoxKt.Box(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.m712height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(2)), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), $composer, 6);
                Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m6299constructorimpl(12), this.$roomy ? Dp.m6299constructorimpl(6) : Dp.m6299constructorimpl(5));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                final List<Exercise> list = this.$exercises;
                final MutableState<Boolean> mutableState2 = this.$showHabitRecords$delegate;
                Map<String, HabitDone> map4 = this.$doneToday;
                Context context = this.$context;
                MutableState<Integer> mutableState3 = this.$refresh$delegate;
                int $changed$iv3 = 384;
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                String str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor4;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i14 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1062927798, "C1790@62161L213,1788@62076L312:Eink2.kt#xib241");
                long sp = TextUnitKt.getSp(13.5d);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                $composer.startReplaceGroup(-381352623);
                ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(list);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.C05972.invoke$lambda$13$lambda$6$lambda$5(list, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                Eink2Kt.m6923E2TextZKdV_dI("習慣", sp, ClickableKt.m269clickableXHw0xAI$default(companion2, false, null, null, (Function0) value$iv2, 7, null), 0L, 0, 0, 0L, null, $composer, 54, 248);
                $composer.startReplaceGroup(-381344870);
                ComposerKt.sourceInformation($composer, "1799@62444L29,1802@62584L71,1800@62490L183");
                if (list.isEmpty()) {
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                    long sp2 = TextUnitKt.getSp(13);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    $composer.startReplaceGroup(-381339229);
                    ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                    Object it$iv3 = $composer.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.C05972.invoke$lambda$13$lambda$8$lambda$7();
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv3;
                    }
                    $composer.endReplaceGroup();
                    Eink2Kt.m6923E2TextZKdV_dI("未登録です", sp2, ClickableKt.m269clickableXHw0xAI$default(companion3, false, null, null, (Function0) value$iv6, 7, null), 0L, 0, 0, 0L, null, $composer, 54, 248);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-381334101);
                ComposerKt.sourceInformation($composer, "*1808@62750L29,1811@62884L352,1810@62840L775");
                Iterable $this$forEach$iv = CollectionsKt.take(list, 5);
                int $i$f$forEach = 0;
                Iterator it = $this$forEach$iv.iterator();
                while (it.hasNext()) {
                    Object element$iv = it.next();
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final Exercise ex = (Exercise) element$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    Iterator it2 = it;
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(13)), $composer, 6);
                    final HabitDone done = map4.get(ex.getId());
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    $composer.startReplaceGroup(2140534843);
                    ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(done) | $composer.changedInstance(context) | $composer.changed(ex);
                    Map<String, HabitDone> map5 = map4;
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        final Context context2 = context;
                        final MutableState<Boolean> mutableState4 = mutableState2;
                        final MutableState<Integer> mutableState5 = mutableState3;
                        value$iv5 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.C05972.invoke$lambda$13$lambda$12$lambda$10$lambda$9(done, context2, ex, mutableState4, mutableState5);
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv4;
                    }
                    $composer.endReplaceGroup();
                    MutableState<Boolean> mutableState6 = mutableState2;
                    Context context3 = context;
                    Modifier modifier$iv4 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(companion4, false, null, null, (Function0) value$iv5, 7, null), 0.0f, Dp.m6299constructorimpl(2), 1, null);
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                    int $i$f$Row = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv4, $composer, $i$f$Row);
                    int $changed$iv$iv5 = (384 << 3) & 112;
                    String str3 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str3);
                    int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                    MutableState<Integer> mutableState7 = mutableState3;
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    int $changed$iv4 = $changed$iv3;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function5 = constructor5;
                        $composer.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    Modifier materialized$iv$iv6 = materialized$iv$iv4;
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i16 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1824061862, "C1823@63370L24,1824@63415L28,1825@63464L133:Eink2.kt#xib241");
                    Eink2Kt.m6923E2TextZKdV_dI(ex.getName(), TextUnitKt.getSp(13.5d), null, 0L, 0, 0, 0L, null, $composer, 48, 252);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(5)), $composer, 6);
                    Eink2Kt.E2Chip(done != null ? "済" : "未", done != null, $composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    str2 = str3;
                    $this$forEach$iv = $this$forEach$iv2;
                    mutableState2 = mutableState6;
                    context = context3;
                    $i$f$forEach = $i$f$forEach2;
                    it = it2;
                    mutableState3 = mutableState7;
                    $changed$iv3 = $changed$iv4;
                    map4 = map5;
                    materialized$iv$iv4 = materialized$iv$iv6;
                }
                String str4 = str2;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifier$iv5 = PaddingKt.m684paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(12), Dp.m6299constructorimpl(2), Dp.m6299constructorimpl(12), this.$roomy ? Dp.m6299constructorimpl(9) : Dp.m6299constructorimpl(6));
                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                List<Integer> list2 = this.$plans;
                final int i17 = this.$focusMinSet;
                final MutableState<Boolean> mutableState8 = this.$showPlanAdd$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv5, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str4);
                int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor6;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor6;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i19 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1064885448, "C1844@64082L22,1845@64117L29,1846@64159L130,1851@64302L27,1854@64419L34,1852@64342L111,1855@64466L29,1856@64543L50,1856@64508L85:Eink2.kt#xib241");
                Eink2Kt.m6923E2TextZKdV_dI("今日のポモ", TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer, 54, 252);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                if (list2.isEmpty()) {
                    str = "予定なし";
                } else {
                    str = list2.size() + "セット予定";
                }
                Eink2Kt.m6923E2TextZKdV_dI(str, TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer, 48, 252);
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                String str5 = "▶ " + i17 + "分";
                $composer.startReplaceGroup(-381280546);
                ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(i17);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.C05972.invoke$lambda$18$lambda$15$lambda$14(i17);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv5;
                }
                $composer.endReplaceGroup();
                Eink2Kt.E2Button(str5, true, (Function0) value$iv3, $composer, 48);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(10)), $composer, 6);
                $composer.startReplaceGroup(-381276562);
                ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv6 = $composer.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$2$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.C05972.invoke$lambda$18$lambda$17$lambda$16(mutableState8);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv6;
                }
                $composer.endReplaceGroup();
                Eink2Kt.E2Button("＋ 置く", false, (Function0) value$iv4, $composer, 438);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$2$lambda$1(MutableState $showRecords$delegate) {
                Eink2Kt.E2FocusWindow$lambda$143($showRecords$delegate, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$6$lambda$5(List $exercises, MutableState $showHabitRecords$delegate) {
                if (!$exercises.isEmpty()) {
                    Eink2Kt.E2FocusWindow$lambda$146($showHabitRecords$delegate, true);
                } else {
                    FocusNav.INSTANCE.openSettings();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$8$lambda$7() {
                FocusNav.INSTANCE.openSettings();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$12$lambda$10$lambda$9(HabitDone $done, Context $context, Exercise $ex, MutableState $showHabitRecords$delegate, MutableState $refresh$delegate) {
                if ($done != null) {
                    Eink2Kt.E2FocusWindow$lambda$146($showHabitRecords$delegate, true);
                } else {
                    HabitStore.INSTANCE.recordDone($context, $ex.getId(), "home");
                    Eink2Kt.E2FocusWindow$lambda$140($refresh$delegate, Eink2Kt.E2FocusWindow$lambda$139($refresh$delegate) + 1);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$15$lambda$14(int $focusMinSet) {
                FocusNav.INSTANCE.openPomo($focusMinSet);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$17$lambda$16(MutableState $showPlanAdd$delegate) {
                Eink2Kt.E2FocusWindow$lambda$149($showPlanAdd$delegate, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2FocusWindow$lambda$170$lambda$169(MutableState $showRecords$delegate) {
            E2FocusWindow$lambda$143($showRecords$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2FocusWindow$lambda$172$lambda$171(MutableState $showHabitRecords$delegate) {
            E2FocusWindow$lambda$146($showHabitRecords$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2FocusWindow$lambda$174$lambda$173(MutableState $refresh$delegate) {
            E2FocusWindow$lambda$140($refresh$delegate, E2FocusWindow$lambda$139($refresh$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E2FocusWindow$lambda$178$lambda$177(MutableState $showPlanAdd$delegate) {
            E2FocusWindow$lambda$149($showPlanAdd$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$8, reason: invalid class name */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ List<Integer> $candidates;
            final /* synthetic */ Context $context;
            final /* synthetic */ int $focusMinSet;
            final /* synthetic */ MutableState<Integer> $refresh$delegate;
            final /* synthetic */ MutableState<Boolean> $showPlanAdd$delegate;

            AnonymousClass8(List<Integer> list, Context context, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, int i) {
                this.$candidates = list;
                this.$context = context;
                this.$refresh$delegate = mutableState;
                this.$showPlanAdd$delegate = mutableState2;
                this.$focusMinSet = i;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Object value$iv;
                Function0<ComposeUiNode> function1;
                String str;
                ComposerKt.sourceInformation($composer, "C1893@65684L1536:Eink2.kt#xib241");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-262117904, $changed, -1, "com.qnaiv.folddesktop.E2FocusWindow.<anonymous> (Eink2.kt:1893)");
                    }
                    List<Integer> list = this.$candidates;
                    final Context context = this.$context;
                    final MutableState<Integer> mutableState = this.$refresh$delegate;
                    final MutableState<Boolean> mutableState2 = this.$showPlanAdd$delegate;
                    int i = this.$focusMinSet;
                    ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    String str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Column = $changed$iv$iv << 6;
                    int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
                    String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    int i3 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int $changed2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1066533718, "C:Eink2.kt#xib241");
                    $composer.startReplaceGroup(-381238912);
                    ComposerKt.sourceInformation($composer, "1898@65918L7,1895@65765L186");
                    if (list.isEmpty()) {
                        long sp = TextUnitKt.getSp(13);
                        ProvidableCompositionLocal<FontFamily> localEink2Font = Eink2Kt.getLocalEink2Font();
                        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer.consume(localEink2Font);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        TextKt.m2373Text4IGK_g("今日はもう候補がありません", (Modifier) null, 0L, sp, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 130998);
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-381228631);
                    ComposerKt.sourceInformation($composer, "*1904@66147L289,1902@66047L1133");
                    List<Integer> $this$forEach$iv = list;
                    int $i$f$forEach = 0;
                    for (Object element$iv : $this$forEach$iv) {
                        final int cand = ((Number) element$iv).intValue();
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        int $i$f$forEach2 = $i$f$forEach;
                        int i4 = i3;
                        int $changed3 = $changed2;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(2140639196);
                        ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(cand);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$8$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Eink2Kt.AnonymousClass8.invoke$lambda$4$lambda$3$lambda$1$lambda$0(context, cand, mutableState, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer.endReplaceGroup();
                        Context context2 = context;
                        Modifier modifier$iv2 = PaddingKt.m683paddingVpY3zN4$default(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), 0.0f, Dp.m6299constructorimpl(10), 1, null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        MutableState<Integer> mutableState3 = mutableState;
                        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str2);
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        String str4 = str2;
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -692256719, str3);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor2;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                        MutableState<Boolean> mutableState4 = mutableState2;
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            str = str3;
                        } else {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i6 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1827333819, "C1918@66827L7,1915@66660L204,1920@66893L28,1924@67117L7,1921@66950L204:Eink2.kt#xib241");
                            String strFmtMinOfDay = FocusUiKt.fmtMinOfDay(cand);
                            long sp2 = TextUnitKt.getSp(14);
                            ProvidableCompositionLocal<FontFamily> localEink2Font2 = Eink2Kt.getLocalEink2Font();
                            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume2 = $composer.consume(localEink2Font2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            TextKt.m2373Text4IGK_g(strFmtMinOfDay, (Modifier) null, 0L, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130998);
                            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer, 6);
                            long sp3 = TextUnitKt.getSp(12);
                            ProvidableCompositionLocal<FontFamily> localEink2Font3 = Eink2Kt.getLocalEink2Font();
                            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume3 = $composer.consume(localEink2Font3);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            TextKt.m2373Text4IGK_g(i + "分", (Modifier) null, 0L, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130998);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $i$f$forEach = $i$f$forEach2;
                            $this$forEach$iv = $this$forEach$iv2;
                            i3 = i4;
                            $changed2 = $changed3;
                            context = context2;
                            mutableState = mutableState3;
                            str2 = str4;
                            mutableState2 = mutableState4;
                            str3 = str;
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i8 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1827333819, "C1918@66827L7,1915@66660L204,1920@66893L28,1924@67117L7,1921@66950L204:Eink2.kt#xib241");
                        String strFmtMinOfDay2 = FocusUiKt.fmtMinOfDay(cand);
                        long sp4 = TextUnitKt.getSp(14);
                        ProvidableCompositionLocal<FontFamily> localEink2Font4 = Eink2Kt.getLocalEink2Font();
                        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume4 = $composer.consume(localEink2Font4);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        TextKt.m2373Text4IGK_g(strFmtMinOfDay2, (Modifier) null, 0L, sp4, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130998);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(8)), $composer, 6);
                        long sp5 = TextUnitKt.getSp(12);
                        ProvidableCompositionLocal<FontFamily> localEink2Font5 = Eink2Kt.getLocalEink2Font();
                        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume5 = $composer.consume(localEink2Font5);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        TextKt.m2373Text4IGK_g(i + "分", (Modifier) null, 0L, sp5, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130998);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $i$f$forEach = $i$f$forEach2;
                        $this$forEach$iv = $this$forEach$iv2;
                        i3 = i4;
                        $changed2 = $changed3;
                        context = context2;
                        mutableState = mutableState3;
                        str2 = str4;
                        mutableState2 = mutableState4;
                        str3 = str;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$1$lambda$0(Context $context, int $cand, MutableState $refresh$delegate, MutableState $showPlanAdd$delegate) {
                FocusStore.INSTANCE.addPomoPlan($context, $cand);
                Eink2Kt.E2FocusWindow$lambda$140($refresh$delegate, Eink2Kt.E2FocusWindow$lambda$139($refresh$delegate) + 1);
                Eink2Kt.E2FocusWindow$lambda$149($showPlanAdd$delegate, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$7, reason: invalid class name */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $showPlanAdd$delegate;

            AnonymousClass7(MutableState<Boolean> mutableState) {
                this.$showPlanAdd$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $showPlanAdd$delegate) {
                Eink2Kt.E2FocusWindow$lambda$149($showPlanAdd$delegate, false);
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                Object value$iv;
                ComposerKt.sourceInformation($composer, "C1932@67335L23,1932@67314L204:Eink2.kt#xib241");
                if (($changed & 3) == 2 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-770648749, $changed, -1, "com.qnaiv.folddesktop.E2FocusWindow.<anonymous> (Eink2.kt:1932)");
                }
                $composer.startReplaceGroup(-2032522028);
                ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showPlanAdd$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2FocusWindow$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$Eink2Kt.INSTANCE.m6703getLambda2$app_debug(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public static final void Eink2PomodoroScreen(final Function0<Unit> onClose, Composer $composer, final int $changed) {
            Intrinsics.checkNotNullParameter(onClose, "onClose");
            Composer $composer2 = $composer.startRestartGroup(-1999414706);
            ComposerKt.sourceInformation($composer2, "C(Eink2PomodoroScreen)1955@68065L19,1956@68144L45,1956@68089L100:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer2.changedInstance(onClose) ? 4 : 2;
            }
            if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1999414706, $dirty, -1, "com.qnaiv.folddesktop.Eink2PomodoroScreen (Eink2.kt:1954)");
                }
                FontFamily font = rememberEink2Font($composer2, 0);
                CompositionLocalKt.CompositionLocalProvider(LocalEink2Font.provides(font), ComposableLambdaKt.rememberComposableLambda(-1584865906, true, new Function2<Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.Eink2PomodoroScreen.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C1957@68154L29:Eink2.kt#xib241");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1584865906, $changed2, -1, "com.qnaiv.folddesktop.Eink2PomodoroScreen.<anonymous> (Eink2.kt:1957)");
                            }
                            Eink2Kt.Eink2PomodoroContent(onClose, $composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2PomodoroScreen$lambda$180(onClose, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Eink2PomodoroContent(final Function0<Unit> function0, Composer $composer, final int $changed) {
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Object value$iv4;
            Object value$iv5;
            Object value$iv6;
            Object value$iv7;
            Object value$iv8;
            Object value$iv9;
            Eink2Kt$Eink2PomodoroContent$4$1 value$iv10;
            int iEink2PomodoroContent$lambda$193;
            Object value$iv11;
            Object value$iv12;
            Object value$iv13;
            Composer $composer2;
            Composer $composer3 = $composer.startRestartGroup(-718714247);
            ComposerKt.sourceInformation($composer3, "C(Eink2PomodoroContent)1963@68292L7,1964@68332L13,1964@68304L41,1965@68363L58,1966@68439L61,1967@68521L61,1968@68603L61,1969@68687L73,1972@68778L55,1983@69212L336,1983@69191L357,1994@69574L131,1994@69553L152,2004@69878L860,2004@69857L881,2049@71594L64,2052@71679L104,2056@71802L39,2058@71847L10939:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-718714247, $dirty2, -1, "com.qnaiv.folddesktop.Eink2PomodoroContent (Eink2.kt:1962)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer3.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Context context = (Context) objConsume;
                $composer3.startReplaceGroup(-1628675927);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 14) == 4;
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Eink2Kt.Eink2PomodoroContent$lambda$182$lambda$181(function0);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer3.endReplaceGroup();
                BackHandlerKt.BackHandler(true, (Function0) value$iv, $composer3, 6, 0);
                $composer3.startReplaceGroup(-1628674890);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(FocusStore.INSTANCE.pomoPhase(context), null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                MutableState phase$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1628672455);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(FocusStore.INSTANCE.pomoPhaseEnd(context)), null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                MutableState endMs$delegate = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1628669831);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(FocusStore.INSTANCE.pomoPausedMs(context)), null, 2, null);
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                MutableState pausedMs$delegate = (MutableState) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1628667207);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv5 = $composer3.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(FocusStore.INSTANCE.pomoPhaseMin(context)), null, 2, null);
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                MutableState phaseMin$delegate = (MutableState) value$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1628664507);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(FocusStore.INSTANCE.pomoFocusMin(context)), null, 2, null);
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv6;
                }
                MutableState pendingMin$delegate = (MutableState) value$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1628661613);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), null, 2, null);
                    $composer3.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = it$iv7;
                }
                MutableState nowMs$delegate = (MutableState) value$iv7;
                $composer3.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1628647444);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changedInstance(context);
                Object it$iv8 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Eink2Kt$Eink2PomodoroContent$2$1(context, pendingMin$delegate, phase$delegate, endMs$delegate, pausedMs$delegate, phaseMin$delegate, nowMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv8;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv8, $composer3, 6);
                Unit unit2 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1628636065);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv3 = $composer3.changedInstance(context);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv3 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    value$iv9 = new Eink2Kt$Eink2PomodoroContent$3$1(context, phase$delegate, endMs$delegate, pausedMs$delegate, phaseMin$delegate, nowMs$delegate, null);
                    $composer3.updateRememberedValue(value$iv9);
                } else {
                    value$iv9 = it$iv9;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 6);
                Unit unit3 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1628625608);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv4 = $composer3.changedInstance(context);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    value$iv10 = new Eink2Kt$Eink2PomodoroContent$4$1(context, null);
                    $composer3.updateRememberedValue(value$iv10);
                } else {
                    value$iv10 = it$iv10;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv10, $composer3, 6);
                boolean running = Intrinsics.areEqual(Eink2PomodoroContent$lambda$184(phase$delegate), HomeBlocks.FOCUS) || Intrinsics.areEqual(Eink2PomodoroContent$lambda$184(phase$delegate), "break");
                String strEink2PomodoroContent$lambda$184 = Eink2PomodoroContent$lambda$184(phase$delegate);
                if (Intrinsics.areEqual(strEink2PomodoroContent$lambda$184, HomeBlocks.FOCUS) || Intrinsics.areEqual(strEink2PomodoroContent$lambda$184, "break")) {
                    iEink2PomodoroContent$lambda$193 = Eink2PomodoroContent$lambda$193(phaseMin$delegate);
                } else {
                    iEink2PomodoroContent$lambda$193 = Eink2PomodoroContent$lambda$196(pendingMin$delegate);
                }
                int totalMin = iEink2PomodoroContent$lambda$193;
                long jCoerceAtLeast = 0;
                if (Eink2PomodoroContent$lambda$190(pausedMs$delegate) > 0) {
                    jCoerceAtLeast = Eink2PomodoroContent$lambda$190(pausedMs$delegate);
                } else if (running && Eink2PomodoroContent$lambda$187(endMs$delegate) > 0) {
                    jCoerceAtLeast = RangesKt.coerceAtLeast(Eink2PomodoroContent$lambda$187(endMs$delegate) - Eink2PomodoroContent$lambda$199(nowMs$delegate), 0L);
                } else if (!Intrinsics.areEqual(Eink2PomodoroContent$lambda$184(phase$delegate), "ready")) {
                    jCoerceAtLeast = 60000 * ((long) totalMin);
                }
                long remainMs = jCoerceAtLeast;
                long j = 59999;
                long j2 = 60000;
                int elapsedMin = RangesKt.coerceIn((int) (((long) totalMin) - ((remainMs + j) / j2)), 0, totalMin);
                long j3 = 1000;
                long j4 = 60;
                String remainText = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((remainMs / j3) / j4), Long.valueOf((remainMs / j3) % j4)}, 2));
                Intrinsics.checkNotNullExpressionValue(remainText, "format(...)");
                int i = (int) ((remainMs + j) / j2);
                int focusMinSet = FocusStore.INSTANCE.pomoFocusMin(context);
                int breakMinSet = FocusStore.INSTANCE.pomoBreakMin(context);
                int roundIdx = FocusStore.INSTANCE.pomoRoundIdx(context);
                int roundSets = FocusStore.INSTANCE.pomoRoundSets(context);
                String strEink2PomodoroContent$lambda$185 = Eink2PomodoroContent$lambda$184(phase$delegate);
                $composer3.startReplaceGroup(-1628571492);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv5 = $composer3.changed(strEink2PomodoroContent$lambda$185);
                Object it$iv11 = $composer3.rememberedValue();
                if (invalid$iv5 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                    value$iv11 = FocusStore.INSTANCE.loadSessions(context);
                    $composer3.updateRememberedValue(value$iv11);
                } else {
                    value$iv11 = it$iv11;
                }
                List sessions = (List) value$iv11;
                $composer3.endReplaceGroup();
                long jEink2PomodoroContent$lambda$199 = Eink2PomodoroContent$lambda$199(nowMs$delegate);
                $composer3.startReplaceGroup(-1628568732);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv6 = $composer3.changed(jEink2PomodoroContent$lambda$199);
                Object it$iv12 = $composer3.rememberedValue();
                if (invalid$iv6 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date(Eink2PomodoroContent$lambda$199(nowMs$delegate)));
                    $composer3.updateRememberedValue(value$iv12);
                } else {
                    value$iv12 = it$iv12;
                }
                String clockText = (String) value$iv12;
                $composer3.endReplaceGroup();
                long jEink2PomodoroContent$lambda$1910 = Eink2PomodoroContent$lambda$199(nowMs$delegate);
                $composer3.startReplaceGroup(-1628564861);
                ComposerKt.sourceInformation($composer3, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv7 = $composer3.changed(jEink2PomodoroContent$lambda$1910);
                Object it$iv13 = $composer3.rememberedValue();
                if (invalid$iv7 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                    value$iv13 = Integer.valueOf(NowHomeKt.batteryPct(context));
                    $composer3.updateRememberedValue(value$iv13);
                } else {
                    value$iv13 = it$iv13;
                }
                int battery = ((Number) value$iv13).intValue();
                $composer3.endReplaceGroup();
                Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i3 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1405575592, "C2059@71950L10830,2059@71916L10864:Eink2.kt#xib241");
                $composer2 = $composer3;
                E2Desktop(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(904502370, true, new Eink2Kt$Eink2PomodoroContent$5$1(clockText, battery, function0, sessions, focusMinSet, breakMinSet, roundIdx, roundSets, i, running, remainText, phase$delegate, totalMin, elapsedMin, phaseMin$delegate, pendingMin$delegate, pausedMs$delegate, context, endMs$delegate, nowMs$delegate), $composer3, 54), $composer3, 54, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.Eink2PomodoroContent$lambda$208(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Eink2PomodoroContent$lambda$182$lambda$181(Function0 $onClose) {
            $onClose.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String Eink2PomodoroContent$lambda$184(MutableState<String> mutableState) {
            MutableState<String> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        private static final long Eink2PomodoroContent$lambda$187(MutableState<Long> mutableState) {
            MutableState<Long> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().longValue();
        }

        private static final void Eink2PomodoroContent$lambda$188(MutableState<Long> mutableState, long j) {
            mutableState.setValue(Long.valueOf(j));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long Eink2PomodoroContent$lambda$190(MutableState<Long> mutableState) {
            MutableState<Long> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().longValue();
        }

        private static final void Eink2PomodoroContent$lambda$191(MutableState<Long> mutableState, long j) {
            mutableState.setValue(Long.valueOf(j));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int Eink2PomodoroContent$lambda$193(MutableState<Integer> mutableState) {
            MutableState<Integer> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().intValue();
        }

        private static final void Eink2PomodoroContent$lambda$194(MutableState<Integer> mutableState, int i) {
            mutableState.setValue(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int Eink2PomodoroContent$lambda$196(MutableState<Integer> mutableState) {
            MutableState<Integer> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Eink2PomodoroContent$lambda$197(MutableState<Integer> mutableState, int i) {
            mutableState.setValue(Integer.valueOf(i));
        }

        private static final long Eink2PomodoroContent$lambda$199(MutableState<Long> mutableState) {
            MutableState<Long> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().longValue();
        }

        private static final void Eink2PomodoroContent$lambda$200(MutableState<Long> mutableState, long j) {
            mutableState.setValue(Long.valueOf(j));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Eink2PomodoroContent$reread(Context context, MutableState<String> mutableState, MutableState<Long> mutableState2, MutableState<Long> mutableState3, MutableState<Integer> mutableState4, MutableState<Long> mutableState5) {
            mutableState.setValue(FocusStore.INSTANCE.pomoPhase(context));
            Eink2PomodoroContent$lambda$188(mutableState2, FocusStore.INSTANCE.pomoPhaseEnd(context));
            Eink2PomodoroContent$lambda$191(mutableState3, FocusStore.INSTANCE.pomoPausedMs(context));
            Eink2PomodoroContent$lambda$194(mutableState4, FocusStore.INSTANCE.pomoPhaseMin(context));
            Eink2PomodoroContent$lambda$200(mutableState5, System.currentTimeMillis());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2MinuteGrid(final int totalMin, final int elapsedMin, final boolean running, final boolean isBreak, Composer $composer, final int $changed) {
            Function0<ComposeUiNode> function0;
            Composer $composer2;
            Function0<ComposeUiNode> function1;
            int level;
            Function0<ComposeUiNode> function2;
            String str;
            int i = totalMin;
            int i2 = elapsedMin;
            boolean z = running;
            boolean z2 = isBreak;
            Composer $composer3 = $composer.startRestartGroup(1109140319);
            ComposerKt.sourceInformation($composer3, "C(E2MinuteGrid)P(3!1,2)2290@83155L948:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer3.changed(i) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                $dirty |= $composer3.changed(i2) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                $dirty |= $composer3.changed(z) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                $dirty |= $composer3.changed(z2) ? 2048 : 1024;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1109140319, $dirty2, -1, "com.qnaiv.folddesktop.E2MinuteGrid (Eink2.kt:2287)");
                }
                int cols = 5;
                int rows = ((i + 5) - 1) / 5;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(3));
                int $changed$iv = 48;
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                String str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                Composer $composer$iv = $composer3;
                int i4 = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int $changed2 = ((48 >> 6) & 112) | 6;
                String str4 = "C:Eink2.kt#xib241";
                ComposerKt.sourceInformationMarkerStart($composer$iv, -124968107, "C:Eink2.kt#xib241");
                $composer$iv.startReplaceGroup(-696767890);
                ComposerKt.sourceInformation($composer$iv, "*2292@83260L827");
                int r = 0;
                while (r < rows) {
                    int rows2 = rows;
                    int i5 = i4;
                    int $changed$iv2 = $changed$iv;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6299constructorimpl(3));
                    int $changed$iv3 = 48;
                    int $changed3 = $changed2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    Composer $composer4 = $composer3;
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, str2);
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    Composer $composer$iv2 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str3);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function1 = constructor2;
                        $composer$iv.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer$iv);
                    String str5 = str3;
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i7 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -146833602, str4);
                    $composer$iv.startReplaceGroup(965094757);
                    ComposerKt.sourceInformation($composer$iv, "");
                    int c = 0;
                    while (c < cols) {
                        String str6 = str4;
                        $composer$iv.startReplaceGroup(-146810539);
                        ComposerKt.sourceInformation($composer$iv, "2305@83833L222");
                        int i8 = (r * cols) + c;
                        int cols2 = cols;
                        $composer$iv.startReplaceGroup(965096930);
                        ComposerKt.sourceInformation($composer$iv, "2296@83466L28");
                        if (i8 >= i) {
                            SpacerKt.Spacer(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(16)), $composer$iv, 6);
                            $composer$iv.endReplaceGroup();
                            $composer$iv.endReplaceGroup();
                            str = str5;
                        } else {
                            $composer$iv.endReplaceGroup();
                            if (i8 < i2) {
                                level = z2 ? 2 : 4;
                            } else if (i8 == i2 && z) {
                                level = z2 ? 4 : 2;
                            } else {
                                level = 0;
                            }
                            Modifier modifier$iv3 = BorderKt.m248borderxT4_qwU$default(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(16)), Dp.m6299constructorimpl((float) 1.5d), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 4, null);
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv3 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, str2);
                            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                            CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            String str7 = str5;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str7);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                function2 = constructor3;
                                $composer$iv.createNode(function2);
                            } else {
                                function2 = constructor3;
                                $composer$iv.useNode();
                            }
                            str = str7;
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer$iv);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i10 = ((6 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 5788954, "C2309@83993L40:Eink2.kt#xib241");
                            E2Pattern(level, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv, 48, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endReplaceGroup();
                        }
                        c++;
                        i = totalMin;
                        i2 = elapsedMin;
                        z = running;
                        z2 = isBreak;
                        str4 = str6;
                        cols = cols2;
                        $changed$iv3 = $changed$iv3;
                        str2 = str2;
                        str5 = str;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    r++;
                    i = totalMin;
                    i2 = elapsedMin;
                    z = running;
                    z2 = isBreak;
                    rows = rows2;
                    i4 = i5;
                    $changed$iv = $changed$iv2;
                    $changed2 = $changed3;
                    $composer3 = $composer4;
                    $composer$iv = $composer$iv2;
                    str3 = str5;
                }
                $composer2 = $composer3;
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2MinuteGrid$lambda$212(totalMin, elapsedMin, running, isBreak, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2RecordsWindow(final List<FocusSession> list, Composer $composer, final int $changed) {
            Object value$iv;
            Object value$iv2;
            Composer $composer2 = $composer.startRestartGroup(-2029663609);
            ComposerKt.sourceInformation($composer2, "C(E2RecordsWindow)2323@84358L46,2324@84421L1025,2358@85535L1071,2355@85451L1155:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer2.changedInstance(list) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
                $composer2.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2029663609, $dirty2, -1, "com.qnaiv.folddesktop.E2RecordsWindow (Eink2.kt:2321)");
                }
                long today = NowHomeKt.dayStartMs$default(0, 1, null);
                $composer2.startReplaceGroup(1463005622);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(list);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = e2FocusLevels(list);
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                final Function2 levelOf = (Function2) value$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1463008617);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(list) | $composer2.changed(today);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Calendar $this$E2RecordsWindow_u24lambda_u24221_u24lambda_u24214 = Calendar.getInstance();
                    $this$E2RecordsWindow_u24lambda_u24221_u24lambda_u24214.setTimeInMillis(today);
                    int dow = $this$E2RecordsWindow_u24lambda_u24221_u24lambda_u24214.get(7);
                    long sunday = today - (((long) (dow - 1)) * 86400000);
                    List<FocusSession> $this$filter$iv = list;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        FocusSession it = (FocusSession) element$iv$iv;
                        long j = sunday + 604800000;
                        long startMs = it.getStartMs();
                        if (sunday <= startMs && startMs < j) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv2;
                    }
                    int minutes = 0;
                    for (FocusSession it2 : (List) destination$iv$iv) {
                        minutes += it2.getMinutes();
                    }
                    int weekMin = minutes;
                    List<FocusSession> $this$filter$iv3 = list;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv3) {
                        Iterable $this$filter$iv4 = $this$filter$iv3;
                        FocusSession it3 = (FocusSession) element$iv$iv2;
                        if (FocusUiKt.dayStartOf(it3.getStartMs()) == today) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        $this$filter$iv3 = $this$filter$iv4;
                    }
                    int sets = 0;
                    for (FocusSession it4 : (List) destination$iv$iv2) {
                        sets += it4.getSets();
                    }
                    int todaySets = sets;
                    List<FocusSession> $this$map$iv = list;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        FocusSession it5 = (FocusSession) item$iv$iv;
                        destination$iv$iv3.add(Long.valueOf(FocusUiKt.dayStartOf(it5.getStartMs())));
                        $this$map$iv = $this$map$iv;
                    }
                    Set daysWith = CollectionsKt.toSet((List) destination$iv$iv3);
                    int streak = 0;
                    for (long cursor = daysWith.contains(Long.valueOf(today)) ? today : today - 86400000; daysWith.contains(Long.valueOf(cursor)); cursor -= 86400000) {
                        streak++;
                    }
                    int sets2 = 0;
                    for (FocusSession it6 : list) {
                        sets2 += it6.getSets();
                    }
                    int totalSets = sets2;
                    value$iv2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("今週", FocusUiKt.fmtMinutes(weekMin)), TuplesKt.to("今日", todaySets + "セット"), TuplesKt.to("連続", streak + "日"), TuplesKt.to("合計", totalSets + "セット")});
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                final List stats = (List) value$iv2;
                $composer2.endReplaceGroup();
                m6924E2WindowWHejsw("集中の記録", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-846479258, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.qnaiv.folddesktop.Eink2Kt.E2RecordsWindow.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:43:0x03b0  */
                    /* JADX WARN: Code duplicated, block: B:46:0x03bc  */
                    /* JADX WARN: Code duplicated, block: B:47:0x03c2  */
                    /* JADX WARN: Code duplicated, block: B:59:0x0478  */
                    /* JADX WARN: Code duplicated, block: B:61:0x0480  */
                    /* JADX WARN: Code duplicated, block: B:64:0x0521  */
                    /* JADX WARN: Code duplicated, block: B:67:0x052d  */
                    /* JADX WARN: Code duplicated, block: B:68:0x0533  */
                    /* JADX WARN: Code duplicated, block: B:79:0x0630  */
                    /* JADX WARN: Code duplicated, block: B:80:0x0637  */
                    /* JADX WARN: Code duplicated, block: B:84:0x0693  */
                    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
                    public final void invoke(ColumnScope E2Window, Composer $composer3, int $changed2) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        CompositionLocalMap localMap$iv$iv;
                        String str;
                        String str2;
                        int compositeKeyHash$iv$iv;
                        Modifier materialized$iv$iv;
                        Function0<ComposeUiNode> constructor;
                        Function0<ComposeUiNode> function2;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        int i;
                        int $changed3;
                        List<Pair<String, String>> $this$forEachIndexed$iv;
                        int $i$f$forEachIndexed;
                        int index$iv;
                        int compositeKeyHash$iv$iv2;
                        Function0<ComposeUiNode> constructor2;
                        Function0<ComposeUiNode> function3;
                        Composer $this$Layout_u24lambda_u240$iv$iv2;
                        int i2;
                        Intrinsics.checkNotNullParameter(E2Window, "$this$E2Window");
                        ComposerKt.sourceInformation($composer3, "C2359@85545L1055:Eink2.kt#xib241");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-846479258, $changed2, -1, "com.qnaiv.folddesktop.E2RecordsWindow.<anonymous> (Eink2.kt:2359)");
                            }
                            Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(Modifier.INSTANCE, Dp.m6299constructorimpl(12), Dp.m6299constructorimpl(9));
                            Function2<Long, Long, Integer> function4 = levelOf;
                            List<Pair<String, String>> list2 = stats;
                            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function0 = constructor3;
                                $composer3.createNode(function0);
                            } else {
                                function0 = constructor3;
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
                            }
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            int i4 = ((6 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer3, -927832953, "C2362@85640L299,2371@85952L29,2372@85994L596:Eink2.kt#xib241");
                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.2f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function1 = constructor4;
                                $composer3.createNode(function1);
                            } else {
                                function1 = constructor4;
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                localMap$iv$iv = localMap$iv$iv3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                }
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i6 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1258282769, "C2363@85688L152,2368@85857L29,2369@85903L22:Eink2.kt#xib241");
                                str = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo";
                                Eink2Kt.E2Grass(function4, 10, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, $composer3, 432, 8);
                                SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(7)), $composer3, 6);
                                Eink2Kt.m6923E2TextZKdV_dI("過去10週", TextUnitKt.getSp(12), null, 0L, 0, 0, 0L, null, $composer3, 54, 252);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(14)), $composer3, 6);
                                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv3 = (0 << 3) & 112;
                                str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str2);
                                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    function2 = constructor;
                                    $composer3.createNode(function2);
                                } else {
                                    function2 = constructor;
                                    $composer3.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                }
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                                i = 0;
                                ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                $changed3 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1258641222, "C:Eink2.kt#xib241");
                                $composer3.startReplaceGroup(-652135145);
                                ComposerKt.sourceInformation($composer3, "*2374@86104L394");
                                $this$forEachIndexed$iv = list2;
                                $i$f$forEachIndexed = 0;
                                index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Pair pair = (Pair) item$iv;
                                    String label = (String) pair.component1();
                                    String value = (String) pair.component2();
                                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    Modifier materialized$iv$iv4 = materialized$iv$iv;
                                    int i8 = i;
                                    int $changed4 = $changed3;
                                    Modifier modifier$iv4 = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6299constructorimpl(5), 1, null);
                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, str);
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv4 = (390 << 3) & 112;
                                    String str4 = str;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str2);
                                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                    String str5 = str2;
                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function3 = constructor2;
                                        $composer3.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer3.useNode();
                                    }
                                    String str6 = str3;
                                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                    }
                                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                                    int i10 = ((390 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1511159317, "C2380@86359L20,2381@86404L27,2382@86456L20:Eink2.kt#xib241");
                                    Eink2Kt.m6923E2TextZKdV_dI(label, TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer3, 48, 252);
                                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                                    Eink2Kt.m6923E2TextZKdV_dI(value, TextUnitKt.getSp(15), null, 0L, 0, 0, 0L, null, $composer3, 48, 252);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.startReplaceGroup(-652120500);
                                    ComposerKt.sourceInformation($composer3, "2384@86544L14");
                                    i2 = index$iv;
                                    if (i2 < CollectionsKt.getLastIndex(list2)) {
                                        Eink2Kt.E2DottedLine(null, $composer3, 0, 1);
                                    }
                                    $composer3.endReplaceGroup();
                                    index$iv = index$iv2;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    materialized$iv$iv = materialized$iv$iv4;
                                    i = i8;
                                    $changed3 = $changed4;
                                    str = str4;
                                    str2 = str5;
                                    str3 = str6;
                                }
                                $composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            localMap$iv$iv = localMap$iv$iv3;
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i12 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1258282769, "C2363@85688L152,2368@85857L29,2369@85903L22:Eink2.kt#xib241");
                            str = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo";
                            Eink2Kt.E2Grass(function4, 10, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, $composer3, 432, 8);
                            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(7)), $composer3, 6);
                            Eink2Kt.m6923E2TextZKdV_dI("過去10週", TextUnitKt.getSp(12), null, 0L, 0, 0, 0L, null, $composer3, 54, 252);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6299constructorimpl(14)), $composer3, 6);
                            Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv5 = (0 << 3) & 112;
                            str2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str2);
                            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function2 = constructor;
                                $composer3.createNode(function2);
                            } else {
                                function2 = constructor;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                            androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                            i = 0;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            $changed3 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1258641222, "C:Eink2.kt#xib241");
                            $composer3.startReplaceGroup(-652135145);
                            ComposerKt.sourceInformation($composer3, "*2374@86104L394");
                            $this$forEachIndexed$iv = list2;
                            $i$f$forEachIndexed = 0;
                            index$iv = 0;
                            while (r53.hasNext()) {
                                int index$iv3 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Pair pair2 = (Pair) item$iv;
                                String label2 = (String) pair2.component1();
                                String value2 = (String) pair2.component2();
                                Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                                int $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                                Modifier materialized$iv$iv6 = materialized$iv$iv;
                                int i14 = i;
                                int $changed5 = $changed3;
                                Modifier modifier$iv6 = PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6299constructorimpl(5), 1, null);
                                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, str);
                                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv6 = (390 << 3) & 112;
                                String str7 = str;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str2);
                                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                String str8 = str2;
                                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    function3 = constructor2;
                                    $composer3.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer3.useNode();
                                }
                                String str9 = str3;
                                $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                                int i16 = ((390 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1511159317, "C2380@86359L20,2381@86404L27,2382@86456L20:Eink2.kt#xib241");
                                Eink2Kt.m6923E2TextZKdV_dI(label2, TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer3, 48, 252);
                                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                                Eink2Kt.m6923E2TextZKdV_dI(value2, TextUnitKt.getSp(15), null, 0L, 0, 0, 0L, null, $composer3, 48, 252);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.startReplaceGroup(-652120500);
                                ComposerKt.sourceInformation($composer3, "2384@86544L14");
                                i2 = index$iv;
                                if (i2 < CollectionsKt.getLastIndex(list2)) {
                                    Eink2Kt.E2DottedLine(null, $composer3, 0, 1);
                                }
                                $composer3.endReplaceGroup();
                                index$iv = index$iv3;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                                $i$f$forEachIndexed = $i$f$forEachIndexed3;
                                materialized$iv$iv = materialized$iv$iv6;
                                i = i14;
                                $changed3 = $changed5;
                                str = str7;
                                str2 = str8;
                                str3 = str9;
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 196662, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2RecordsWindow$lambda$222(list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2ControlPanel(final int focusMinSet, final int breakMinSet, Composer $composer, final int $changed) {
            Composer $composer2 = $composer.startRestartGroup(1865843914);
            ComposerKt.sourceInformation($composer2, "C(E2ControlPanel)P(1)2398@86948L7,2399@86960L47,2403@87100L3143,2400@87012L3231:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer2.changed(focusMinSet) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                $dirty |= $composer2.changed(breakMinSet) ? 32 : 16;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1865843914, $dirty2, -1, "com.qnaiv.folddesktop.E2ControlPanel (Eink2.kt:2397)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Context context = (Context) objConsume;
                $composer2.startReplaceGroup(452478944);
                ComposerKt.sourceInformation($composer2, "CC(remember):Eink2.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Eink2Wallpaper.INSTANCE.load(context);
                    Object value$iv = Unit.INSTANCE;
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                m6924E2WindowWHejsw("コントロールパネル", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(739671785, true, new AnonymousClass2(context, focusMinSet, breakMinSet), $composer2, 54), $composer2, 196662, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2ControlPanel$lambda$224(focusMinSet, breakMinSet, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: renamed from: com.qnaiv.folddesktop.Eink2Kt$E2ControlPanel$2, reason: invalid class name */
        /* JADX INFO: compiled from: Eink2.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ int $breakMinSet;
            final /* synthetic */ Context $context;
            final /* synthetic */ int $focusMinSet;

            AnonymousClass2(Context context, int i, int i2) {
                this.$context = context;
                this.$focusMinSet = i;
                this.$breakMinSet = i2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope E2Window, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Object value$iv;
                Function0<ComposeUiNode> function2;
                Intrinsics.checkNotNullParameter(E2Window, "$this$E2Window");
                ComposerKt.sourceInformation($composer, "C2404@87110L3127:Eink2.kt#xib241");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(739671785, $changed, -1, "com.qnaiv.folddesktop.E2ControlPanel.<anonymous> (Eink2.kt:2404)");
                    }
                    Modifier modifier$iv = PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6299constructorimpl(9), 1, null);
                    Context context = this.$context;
                    int i = this.$focusMinSet;
                    int i2 = this.$breakMinSet;
                    ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1328403615, "C2405@87166L605,2422@87805L1650,2422@87784L1671,2460@89468L75,2463@89556L77,2466@89646L69,2471@89804L27,2469@89728L499:Eink2.kt#xib241");
                    Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m236backgroundbw27NRU$default(PaddingKt.m683paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(12), 0.0f, 2, null), Eink2Palette.INSTANCE.m6943getInk0d7_KjU(), null, 2, null), Dp.m6299constructorimpl(8), Dp.m6299constructorimpl(6));
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    int $i$f$Column = ((390 >> 3) & 14) | ((390 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Column);
                    int $changed$iv$iv2 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i6 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u244_u24lambda_u240 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 442113751, "C2412@87471L106,2416@87594L27,2417@87638L119:Eink2.kt#xib241");
                    Eink2Kt.m6923E2TextZKdV_dI("テーマ", TextUnitKt.getSp(14), null, Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer, 3126, 244);
                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                    Eink2Kt.m6923E2TextZKdV_dI("eink テーマ2 (1bit)", TextUnitKt.getSp(14), null, Eink2Palette.INSTANCE.m6944getPaper0d7_KjU(), 0, 0, 0L, null, $composer, 3126, 244);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Eink2Kt.E2PanelRow("壁紙パターン", ComposableLambdaKt.rememberComposableLambda(-1355350416, true, new Eink2Kt$E2ControlPanel$2$1$2(context), $composer, 54), $composer, 54);
                    Eink2Kt.E2PanelRow("終了の合図", ComposableSingletons$Eink2Kt.INSTANCE.m6705getLambda4$app_debug(), $composer, 54);
                    Eink2Kt.E2PanelRow("アイコンの名前", ComposableSingletons$Eink2Kt.INSTANCE.m6706getLambda5$app_debug(), $composer, 54);
                    Eink2Kt.E2PanelRow("終了音", ComposableSingletons$Eink2Kt.INSTANCE.m6707getLambda6$app_debug(), $composer, 54);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(-1481087542);
                    ComposerKt.sourceInformation($composer, "CC(remember):Eink2.kt#9igjgp");
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.qnaiv.folddesktop.Eink2Kt$E2ControlPanel$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Eink2Kt.AnonymousClass2.invoke$lambda$4$lambda$2$lambda$1();
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(ClickableKt.m269clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), Dp.m6299constructorimpl(12), Dp.m6299constructorimpl(6));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor3;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3333constructorimpl($composer);
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i8 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 444658696, "C2477@90040L24,2478@90081L27,2479@90125L88:Eink2.kt#xib241");
                    Eink2Kt.m6923E2TextZKdV_dI("集中 / 休憩", TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer, 54, 252);
                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                    Eink2Kt.m6923E2TextZKdV_dI(i + "分 / " + i2 + "分", TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer, 48, 252);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$2$lambda$1() {
                FocusNav.INSTANCE.openSettings();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E2PanelRow(final String label, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
            Composer $composer2;
            Composer $composer3 = $composer.startRestartGroup(-1248584817);
            ComposerKt.sourceInformation($composer3, "C(E2PanelRow)2492@90344L245,2501@90594L64:Eink2.kt#xib241");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer3.changed(label) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                $dirty |= $composer3.changedInstance(function2) ? 32 : 16;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1248584817, $dirty2, -1, "com.qnaiv.folddesktop.E2PanelRow (Eink2.kt:2491)");
                }
                Modifier modifier$iv = PaddingKt.m682paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6299constructorimpl(12), Dp.m6299constructorimpl(6));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3333constructorimpl($composer3);
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$E2PanelRow_u24lambda_u24225 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1847271620, "C2497@90511L20,2498@90540L27,2499@90576L7:Eink2.kt#xib241");
                m6923E2TextZKdV_dI(label, TextUnitKt.getSp(14), null, 0L, 0, 0, 0L, null, $composer3, ($dirty2 & 14) | 48, 252);
                SpacerKt.Spacer(RowScope.weight$default($this$E2PanelRow_u24lambda_u24225, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                function2.invoke($composer3, Integer.valueOf(($dirty2 >> 3) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                E2DottedLine(PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6299constructorimpl(12), 0.0f, 2, null), $composer2, 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.qnaiv.folddesktop.Eink2Kt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Eink2Kt.E2PanelRow$lambda$226(label, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }
