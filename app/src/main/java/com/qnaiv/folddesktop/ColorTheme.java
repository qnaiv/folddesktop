package com.qnaiv.folddesktop;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0003\b¦\u0001\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bó\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\u0006\u0010\u001f\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u0006\u0012\u0006\u0010!\u001a\u00020\u0006\u0012\u0006\u0010\"\u001a\u00020\u0006\u0012\u0006\u0010#\u001a\u00020\u0006\u0012\u0006\u0010$\u001a\u00020\u0006\u0012\u0006\u0010%\u001a\u00020\u0006\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\u0006\u0010'\u001a\u00020\u0006\u0012\u0006\u0010(\u001a\u00020\u0006\u0012\u0006\u0010)\u001a\u00020\u0006\u0012\u0006\u0010*\u001a\u00020\u0006\u0012\u0006\u0010+\u001a\u00020\u0006\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\b\b\u0002\u0010/\u001a\u00020\u0006\u0012\b\b\u0002\u00100\u001a\u00020\u0006\u0012\b\b\u0002\u00101\u001a\u00020\u0006\u0012\b\b\u0002\u00102\u001a\u00020\u0006\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\b\b\u0002\u00104\u001a\u00020\u0006\u0012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060-\u0012\b\b\u0002\u00108\u001a\u00020\u0006\u0012\b\b\u0002\u00109\u001a\u00020:\u0012\b\b\u0002\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\u0010\u0010{\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b|\u0010BJ\u0010\u0010}\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b~\u0010BJ\u0011\u0010\u007f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010BJ\u0012\u0010\u0081\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010BJ\u0012\u0010\u0083\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010BJ\u0012\u0010\u0085\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010BJ\u0012\u0010\u0087\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010BJ\u0012\u0010\u0089\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u008a\u0001\u0010BJ\u0012\u0010\u008b\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u008c\u0001\u0010BJ\u0012\u0010\u008d\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u008e\u0001\u0010BJ\u0012\u0010\u008f\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0090\u0001\u0010BJ\u0012\u0010\u0091\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010BJ\u0012\u0010\u0093\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0094\u0001\u0010BJ\u0012\u0010\u0095\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0096\u0001\u0010BJ\u0012\u0010\u0097\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u0098\u0001\u0010BJ\u0012\u0010\u0099\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u009a\u0001\u0010BJ\u0012\u0010\u009b\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u009c\u0001\u0010BJ\u0012\u0010\u009d\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b\u009e\u0001\u0010BJ\u0012\u0010\u009f\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b \u0001\u0010BJ\u0012\u0010¡\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¢\u0001\u0010BJ\u0012\u0010£\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¤\u0001\u0010BJ\u0012\u0010¥\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¦\u0001\u0010BJ\u0012\u0010§\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¨\u0001\u0010BJ\u0012\u0010©\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bª\u0001\u0010BJ\u0012\u0010«\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¬\u0001\u0010BJ\u0012\u0010\u00ad\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b®\u0001\u0010BJ\u0012\u0010¯\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b°\u0001\u0010BJ\u0012\u0010±\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b²\u0001\u0010BJ\u0012\u0010³\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b´\u0001\u0010BJ\u0012\u0010µ\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¶\u0001\u0010BJ\u0012\u0010·\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¸\u0001\u0010BJ\u0012\u0010¹\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bº\u0001\u0010BJ\u0012\u0010»\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¼\u0001\u0010BJ\u0012\u0010½\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\b¾\u0001\u0010BJ\u0012\u0010¿\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÀ\u0001\u0010BJ\u0012\u0010Á\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÂ\u0001\u0010BJ\u0012\u0010Ã\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÄ\u0001\u0010BJ\u0012\u0010Å\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÆ\u0001\u0010BJ\u0010\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0010\u0010È\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0012\u0010É\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÊ\u0001\u0010BJ\u0012\u0010Ë\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÌ\u0001\u0010BJ\u0012\u0010Í\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÎ\u0001\u0010BJ\u0012\u0010Ï\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÐ\u0001\u0010BJ\u0010\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0012\u0010Ò\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bÓ\u0001\u0010BJ\u0010\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0010\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0010\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060-HÆ\u0003J\u0012\u0010×\u0001\u001a\u00020\u0006HÆ\u0003¢\u0006\u0005\bØ\u0001\u0010BJ\n\u0010Ù\u0001\u001a\u00020:HÆ\u0003J\n\u0010Ú\u0001\u001a\u00020:HÆ\u0003JÓ\u0004\u0010Û\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020\u00062\b\b\u0002\u0010*\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u00062\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060-2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020\u00062\b\b\u0002\u00101\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u00062\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u00104\u001a\u00020\u00062\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060-2\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060-2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u00108\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020:HÇ\u0001¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u0015\u0010Þ\u0001\u001a\u00020:2\t\u0010ß\u0001\u001a\u0004\u0018\u00010\u0001H×\u0003J\u000b\u0010à\u0001\u001a\u00030á\u0001H×\u0001J\n\u0010â\u0001\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u0013\u0010\u0007\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bD\u0010BR\u0013\u0010\b\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bE\u0010BR\u0013\u0010\t\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bF\u0010BR\u0013\u0010\n\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bG\u0010BR\u0013\u0010\u000b\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bH\u0010BR\u0013\u0010\f\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bI\u0010BR\u0013\u0010\r\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bJ\u0010BR\u0013\u0010\u000e\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bK\u0010BR\u0013\u0010\u000f\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bL\u0010BR\u0013\u0010\u0010\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bM\u0010BR\u0013\u0010\u0011\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bN\u0010BR\u0013\u0010\u0012\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bO\u0010BR\u0013\u0010\u0013\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bP\u0010BR\u0013\u0010\u0014\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bQ\u0010BR\u0013\u0010\u0015\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bR\u0010BR\u0013\u0010\u0016\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bS\u0010BR\u0013\u0010\u0017\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bT\u0010BR\u0013\u0010\u0018\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bU\u0010BR\u0013\u0010\u0019\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bV\u0010BR\u0013\u0010\u001a\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bW\u0010BR\u0013\u0010\u001b\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bX\u0010BR\u0013\u0010\u001c\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bY\u0010BR\u0013\u0010\u001d\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bZ\u0010BR\u0013\u0010\u001e\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b[\u0010BR\u0013\u0010\u001f\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b\\\u0010BR\u0013\u0010 \u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b]\u0010BR\u0013\u0010!\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b^\u0010BR\u0013\u0010\"\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b_\u0010BR\u0013\u0010#\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\b`\u0010BR\u0013\u0010$\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\ba\u0010BR\u0013\u0010%\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bb\u0010BR\u0013\u0010&\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bc\u0010BR\u0013\u0010'\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bd\u0010BR\u0013\u0010(\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\be\u0010BR\u0013\u0010)\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bf\u0010BR\u0013\u0010*\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bg\u0010BR\u0013\u0010+\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bh\u0010BR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\bi\u0010jR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\bk\u0010jR\u0013\u0010/\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bl\u0010BR\u0013\u00100\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bm\u0010BR\u0013\u00101\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bn\u0010BR\u0013\u00102\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bo\u0010BR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\bp\u0010jR\u0013\u00104\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bq\u0010BR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\br\u0010jR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\bs\u0010jR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\b\n\u0000\u001a\u0004\bt\u0010jR\u0013\u00108\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010C\u001a\u0004\bu\u0010BR\u0011\u00109\u001a\u00020:¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0011\u0010;\u001a\u00020:¢\u0006\b\n\u0000\u001a\u0004\bx\u0010w¨\u0006ã\u0001"}, d2 = {"Lcom/qnaiv/folddesktop/ColorTheme;", "", "id", "", "label", "paper", "Landroidx/compose/ui/graphics/Color;", "surface", "deep", "ink", "sub", "muted", "accent", "dark", "hair", "hairOnSurface", "past", "tick", "barFill", "barTrack", "rail", "subBar", "panelTint", "nightSpanBg", "iconFrame", "folderFrame", "timeText", "bodyText", "chipNotifBg", "chipNotifLine", "chipPhotoBg", "chipPhotoLine", "chipEventBg", "chipEventLine", "chipUseBg", "chipUseLine", "chipMoveBg", "chipMoveLine", "chipNightBg", "chipNightLine", "setChipDisplayBg", "setChipFocusBg", "setChipPermBg", "setChipUpdateBg", "heatHome", "", "heatDetail", "zoneSurface", "panelSurface", "cardBg", "focusBand", "grassHome", "habitGreen", "habitGrass", "grassFocus", "grassHabit", "grassTodayRing", "epaper", "", "eink2", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLjava/util/List;Ljava/util/List;JJJJLjava/util/List;JLjava/util/List;Ljava/util/List;Ljava/util/List;JZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "getPaper-0d7_KjU", "()J", "J", "getSurface-0d7_KjU", "getDeep-0d7_KjU", "getInk-0d7_KjU", "getSub-0d7_KjU", "getMuted-0d7_KjU", "getAccent-0d7_KjU", "getDark-0d7_KjU", "getHair-0d7_KjU", "getHairOnSurface-0d7_KjU", "getPast-0d7_KjU", "getTick-0d7_KjU", "getBarFill-0d7_KjU", "getBarTrack-0d7_KjU", "getRail-0d7_KjU", "getSubBar-0d7_KjU", "getPanelTint-0d7_KjU", "getNightSpanBg-0d7_KjU", "getIconFrame-0d7_KjU", "getFolderFrame-0d7_KjU", "getTimeText-0d7_KjU", "getBodyText-0d7_KjU", "getChipNotifBg-0d7_KjU", "getChipNotifLine-0d7_KjU", "getChipPhotoBg-0d7_KjU", "getChipPhotoLine-0d7_KjU", "getChipEventBg-0d7_KjU", "getChipEventLine-0d7_KjU", "getChipUseBg-0d7_KjU", "getChipUseLine-0d7_KjU", "getChipMoveBg-0d7_KjU", "getChipMoveLine-0d7_KjU", "getChipNightBg-0d7_KjU", "getChipNightLine-0d7_KjU", "getSetChipDisplayBg-0d7_KjU", "getSetChipFocusBg-0d7_KjU", "getSetChipPermBg-0d7_KjU", "getSetChipUpdateBg-0d7_KjU", "getHeatHome", "()Ljava/util/List;", "getHeatDetail", "getZoneSurface-0d7_KjU", "getPanelSurface-0d7_KjU", "getCardBg-0d7_KjU", "getFocusBand-0d7_KjU", "getGrassHome", "getHabitGreen-0d7_KjU", "getHabitGrass", "getGrassFocus", "getGrassHabit", "getGrassTodayRing-0d7_KjU", "getEpaper", "()Z", "getEink2", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "component11", "component11-0d7_KjU", "component12", "component12-0d7_KjU", "component13", "component13-0d7_KjU", "component14", "component14-0d7_KjU", "component15", "component15-0d7_KjU", "component16", "component16-0d7_KjU", "component17", "component17-0d7_KjU", "component18", "component18-0d7_KjU", "component19", "component19-0d7_KjU", "component20", "component20-0d7_KjU", "component21", "component21-0d7_KjU", "component22", "component22-0d7_KjU", "component23", "component23-0d7_KjU", "component24", "component24-0d7_KjU", "component25", "component25-0d7_KjU", "component26", "component26-0d7_KjU", "component27", "component27-0d7_KjU", "component28", "component28-0d7_KjU", "component29", "component29-0d7_KjU", "component30", "component30-0d7_KjU", "component31", "component31-0d7_KjU", "component32", "component32-0d7_KjU", "component33", "component33-0d7_KjU", "component34", "component34-0d7_KjU", "component35", "component35-0d7_KjU", "component36", "component36-0d7_KjU", "component37", "component37-0d7_KjU", "component38", "component38-0d7_KjU", "component39", "component39-0d7_KjU", "component40", "component40-0d7_KjU", "component41", "component42", "component43", "component43-0d7_KjU", "component44", "component44-0d7_KjU", "component45", "component45-0d7_KjU", "component46", "component46-0d7_KjU", "component47", "component48", "component48-0d7_KjU", "component49", "component50", "component51", "component52", "component52-0d7_KjU", "component53", "component54", "copy", "copy-GZkVbuQ", "(Ljava/lang/String;Ljava/lang/String;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLjava/util/List;Ljava/util/List;JJJJLjava/util/List;JLjava/util/List;Ljava/util/List;Ljava/util/List;JZZ)Lcom/qnaiv/folddesktop/ColorTheme;", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ColorTheme {
    public static final int $stable = 8;
    private final long accent;
    private final long barFill;
    private final long barTrack;
    private final long bodyText;
    private final long cardBg;
    private final long chipEventBg;
    private final long chipEventLine;
    private final long chipMoveBg;
    private final long chipMoveLine;
    private final long chipNightBg;
    private final long chipNightLine;
    private final long chipNotifBg;
    private final long chipNotifLine;
    private final long chipPhotoBg;
    private final long chipPhotoLine;
    private final long chipUseBg;
    private final long chipUseLine;
    private final long dark;
    private final long deep;
    private final boolean eink2;
    private final boolean epaper;
    private final long focusBand;
    private final long folderFrame;
    private final List<Color> grassFocus;
    private final List<Color> grassHabit;
    private final List<Color> grassHome;
    private final long grassTodayRing;
    private final List<Color> habitGrass;
    private final long habitGreen;
    private final long hair;
    private final long hairOnSurface;
    private final List<Color> heatDetail;
    private final List<Color> heatHome;
    private final long iconFrame;
    private final String id;
    private final long ink;
    private final String label;
    private final long muted;
    private final long nightSpanBg;
    private final long panelSurface;
    private final long panelTint;
    private final long paper;
    private final long past;
    private final long rail;
    private final long setChipDisplayBg;
    private final long setChipFocusBg;
    private final long setChipPermBg;
    private final long setChipUpdateBg;
    private final long sub;
    private final long subBar;
    private final long surface;
    private final long tick;
    private final long timeText;
    private final long zoneSurface;

    public /* synthetic */ ColorTheme(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, List list, List list2, long j39, long j40, long j41, long j42, List list3, long j43, List list4, List list5, List list6, long j44, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, list, list2, j39, j40, j41, j42, list3, j43, list4, list5, list6, j44, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-GZkVbuQ$default, reason: not valid java name */
    public static /* synthetic */ ColorTheme m6607copyGZkVbuQ$default(ColorTheme colorTheme, String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, List list, List list2, long j39, long j40, long j41, long j42, List list3, long j43, List list4, List list5, List list6, long j44, boolean z, boolean z2, int i, int i2, Object obj) {
        String str3 = (i & 1) != 0 ? colorTheme.id : str;
        String str4 = (i & 2) != 0 ? colorTheme.label : str2;
        long j45 = (i & 4) != 0 ? colorTheme.paper : j;
        long j46 = (i & 8) != 0 ? colorTheme.surface : j2;
        long j47 = (i & 16) != 0 ? colorTheme.deep : j3;
        long j48 = (i & 32) != 0 ? colorTheme.ink : j4;
        long j49 = (i & 64) != 0 ? colorTheme.sub : j5;
        long j50 = (i & 128) != 0 ? colorTheme.muted : j6;
        long j51 = (i & 256) != 0 ? colorTheme.accent : j7;
        long j52 = (i & 512) != 0 ? colorTheme.dark : j8;
        long j53 = (i & 1024) != 0 ? colorTheme.hair : j9;
        long j54 = (i & 2048) != 0 ? colorTheme.hairOnSurface : j10;
        long j55 = (i & 4096) != 0 ? colorTheme.past : j11;
        long j56 = (i & 8192) != 0 ? colorTheme.tick : j12;
        long j57 = (i & 16384) != 0 ? colorTheme.barFill : j13;
        long j58 = (i & 32768) != 0 ? colorTheme.barTrack : j14;
        long j59 = (i & 65536) != 0 ? colorTheme.rail : j15;
        long j60 = (i & 131072) != 0 ? colorTheme.subBar : j16;
        long j61 = (i & 262144) != 0 ? colorTheme.panelTint : j17;
        long j62 = (i & 524288) != 0 ? colorTheme.nightSpanBg : j18;
        long j63 = (i & 1048576) != 0 ? colorTheme.iconFrame : j19;
        long j64 = (i & 2097152) != 0 ? colorTheme.folderFrame : j20;
        long j65 = (i & 4194304) != 0 ? colorTheme.timeText : j21;
        long j66 = (i & 8388608) != 0 ? colorTheme.bodyText : j22;
        long j67 = (i & 16777216) != 0 ? colorTheme.chipNotifBg : j23;
        long j68 = (i & 33554432) != 0 ? colorTheme.chipNotifLine : j24;
        long j69 = (i & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? colorTheme.chipPhotoBg : j25;
        long j70 = (i & 134217728) != 0 ? colorTheme.chipPhotoLine : j26;
        long j71 = (i & 268435456) != 0 ? colorTheme.chipEventBg : j27;
        long j72 = (i & 536870912) != 0 ? colorTheme.chipEventLine : j28;
        long j73 = (i & 1073741824) != 0 ? colorTheme.chipUseBg : j29;
        long j74 = (i & Integer.MIN_VALUE) != 0 ? colorTheme.chipUseLine : j30;
        long j75 = (i2 & 1) != 0 ? colorTheme.chipMoveBg : j31;
        long j76 = (i2 & 2) != 0 ? colorTheme.chipMoveLine : j32;
        long j77 = (i2 & 4) != 0 ? colorTheme.chipNightBg : j33;
        long j78 = (i2 & 8) != 0 ? colorTheme.chipNightLine : j34;
        long j79 = (i2 & 16) != 0 ? colorTheme.setChipDisplayBg : j35;
        long j80 = (i2 & 32) != 0 ? colorTheme.setChipFocusBg : j36;
        long j81 = (i2 & 64) != 0 ? colorTheme.setChipPermBg : j37;
        long j82 = (i2 & 128) != 0 ? colorTheme.setChipUpdateBg : j38;
        List list7 = (i2 & 256) != 0 ? colorTheme.heatHome : list;
        List list8 = (i2 & 512) != 0 ? colorTheme.heatDetail : list2;
        long j83 = j82;
        long j84 = (i2 & 1024) != 0 ? colorTheme.zoneSurface : j39;
        long j85 = (i2 & 2048) != 0 ? colorTheme.panelSurface : j40;
        long j86 = (i2 & 4096) != 0 ? colorTheme.cardBg : j41;
        long j87 = (i2 & 8192) != 0 ? colorTheme.focusBand : j42;
        return colorTheme.m6652copyGZkVbuQ(str3, str4, j45, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, j58, j59, j60, j61, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j83, list7, list8, j84, j85, j86, j87, (i2 & 16384) != 0 ? colorTheme.grassHome : list3, (i2 & 32768) != 0 ? colorTheme.habitGreen : j43, (i2 & 65536) != 0 ? colorTheme.habitGrass : list4, (i2 & 131072) != 0 ? colorTheme.grassFocus : list5, (i2 & 262144) != 0 ? colorTheme.grassHabit : list6, (i2 & 524288) != 0 ? colorTheme.grassTodayRing : j44, (i2 & 1048576) != 0 ? colorTheme.epaper : z, (i2 & 2097152) != 0 ? colorTheme.eink2 : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
    public final long getHair() {
        return this.hair;
    }

    /* JADX INFO: renamed from: component12-0d7_KjU, reason: not valid java name and from getter */
    public final long getHairOnSurface() {
        return this.hairOnSurface;
    }

    /* JADX INFO: renamed from: component13-0d7_KjU, reason: not valid java name and from getter */
    public final long getPast() {
        return this.past;
    }

    /* JADX INFO: renamed from: component14-0d7_KjU, reason: not valid java name and from getter */
    public final long getTick() {
        return this.tick;
    }

    /* JADX INFO: renamed from: component15-0d7_KjU, reason: not valid java name and from getter */
    public final long getBarFill() {
        return this.barFill;
    }

    /* JADX INFO: renamed from: component16-0d7_KjU, reason: not valid java name and from getter */
    public final long getBarTrack() {
        return this.barTrack;
    }

    /* JADX INFO: renamed from: component17-0d7_KjU, reason: not valid java name and from getter */
    public final long getRail() {
        return this.rail;
    }

    /* JADX INFO: renamed from: component18-0d7_KjU, reason: not valid java name and from getter */
    public final long getSubBar() {
        return this.subBar;
    }

    /* JADX INFO: renamed from: component19-0d7_KjU, reason: not valid java name and from getter */
    public final long getPanelTint() {
        return this.panelTint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component20-0d7_KjU, reason: not valid java name and from getter */
    public final long getNightSpanBg() {
        return this.nightSpanBg;
    }

    /* JADX INFO: renamed from: component21-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconFrame() {
        return this.iconFrame;
    }

    /* JADX INFO: renamed from: component22-0d7_KjU, reason: not valid java name and from getter */
    public final long getFolderFrame() {
        return this.folderFrame;
    }

    /* JADX INFO: renamed from: component23-0d7_KjU, reason: not valid java name and from getter */
    public final long getTimeText() {
        return this.timeText;
    }

    /* JADX INFO: renamed from: component24-0d7_KjU, reason: not valid java name and from getter */
    public final long getBodyText() {
        return this.bodyText;
    }

    /* JADX INFO: renamed from: component25-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipNotifBg() {
        return this.chipNotifBg;
    }

    /* JADX INFO: renamed from: component26-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipNotifLine() {
        return this.chipNotifLine;
    }

    /* JADX INFO: renamed from: component27-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipPhotoBg() {
        return this.chipPhotoBg;
    }

    /* JADX INFO: renamed from: component28-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipPhotoLine() {
        return this.chipPhotoLine;
    }

    /* JADX INFO: renamed from: component29-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipEventBg() {
        return this.chipEventBg;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getPaper() {
        return this.paper;
    }

    /* JADX INFO: renamed from: component30-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipEventLine() {
        return this.chipEventLine;
    }

    /* JADX INFO: renamed from: component31-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipUseBg() {
        return this.chipUseBg;
    }

    /* JADX INFO: renamed from: component32-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipUseLine() {
        return this.chipUseLine;
    }

    /* JADX INFO: renamed from: component33-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipMoveBg() {
        return this.chipMoveBg;
    }

    /* JADX INFO: renamed from: component34-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipMoveLine() {
        return this.chipMoveLine;
    }

    /* JADX INFO: renamed from: component35-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipNightBg() {
        return this.chipNightBg;
    }

    /* JADX INFO: renamed from: component36-0d7_KjU, reason: not valid java name and from getter */
    public final long getChipNightLine() {
        return this.chipNightLine;
    }

    /* JADX INFO: renamed from: component37-0d7_KjU, reason: not valid java name and from getter */
    public final long getSetChipDisplayBg() {
        return this.setChipDisplayBg;
    }

    /* JADX INFO: renamed from: component38-0d7_KjU, reason: not valid java name and from getter */
    public final long getSetChipFocusBg() {
        return this.setChipFocusBg;
    }

    /* JADX INFO: renamed from: component39-0d7_KjU, reason: not valid java name and from getter */
    public final long getSetChipPermBg() {
        return this.setChipPermBg;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: component40-0d7_KjU, reason: not valid java name and from getter */
    public final long getSetChipUpdateBg() {
        return this.setChipUpdateBg;
    }

    public final List<Color> component41() {
        return this.heatHome;
    }

    public final List<Color> component42() {
        return this.heatDetail;
    }

    /* JADX INFO: renamed from: component43-0d7_KjU, reason: not valid java name and from getter */
    public final long getZoneSurface() {
        return this.zoneSurface;
    }

    /* JADX INFO: renamed from: component44-0d7_KjU, reason: not valid java name and from getter */
    public final long getPanelSurface() {
        return this.panelSurface;
    }

    /* JADX INFO: renamed from: component45-0d7_KjU, reason: not valid java name and from getter */
    public final long getCardBg() {
        return this.cardBg;
    }

    /* JADX INFO: renamed from: component46-0d7_KjU, reason: not valid java name and from getter */
    public final long getFocusBand() {
        return this.focusBand;
    }

    public final List<Color> component47() {
        return this.grassHome;
    }

    /* JADX INFO: renamed from: component48-0d7_KjU, reason: not valid java name and from getter */
    public final long getHabitGreen() {
        return this.habitGreen;
    }

    public final List<Color> component49() {
        return this.habitGrass;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getDeep() {
        return this.deep;
    }

    public final List<Color> component50() {
        return this.grassFocus;
    }

    public final List<Color> component51() {
        return this.grassHabit;
    }

    /* JADX INFO: renamed from: component52-0d7_KjU, reason: not valid java name and from getter */
    public final long getGrassTodayRing() {
        return this.grassTodayRing;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final boolean getEpaper() {
        return this.epaper;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final boolean getEink2() {
        return this.eink2;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk() {
        return this.ink;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: copy-GZkVbuQ, reason: not valid java name */
    public final ColorTheme m6652copyGZkVbuQ(String id, String label, long paper, long surface, long deep, long ink, long sub, long muted, long accent, long dark, long hair, long hairOnSurface, long past, long tick, long barFill, long barTrack, long rail, long subBar, long panelTint, long nightSpanBg, long iconFrame, long folderFrame, long timeText, long bodyText, long chipNotifBg, long chipNotifLine, long chipPhotoBg, long chipPhotoLine, long chipEventBg, long chipEventLine, long chipUseBg, long chipUseLine, long chipMoveBg, long chipMoveLine, long chipNightBg, long chipNightLine, long setChipDisplayBg, long setChipFocusBg, long setChipPermBg, long setChipUpdateBg, List<Color> heatHome, List<Color> heatDetail, long zoneSurface, long panelSurface, long cardBg, long focusBand, List<Color> grassHome, long habitGreen, List<Color> habitGrass, List<Color> grassFocus, List<Color> grassHabit, long grassTodayRing, boolean epaper, boolean eink2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(heatHome, "heatHome");
        Intrinsics.checkNotNullParameter(heatDetail, "heatDetail");
        Intrinsics.checkNotNullParameter(grassHome, "grassHome");
        Intrinsics.checkNotNullParameter(habitGrass, "habitGrass");
        Intrinsics.checkNotNullParameter(grassFocus, "grassFocus");
        Intrinsics.checkNotNullParameter(grassHabit, "grassHabit");
        return new ColorTheme(id, label, paper, surface, deep, ink, sub, muted, accent, dark, hair, hairOnSurface, past, tick, barFill, barTrack, rail, subBar, panelTint, nightSpanBg, iconFrame, folderFrame, timeText, bodyText, chipNotifBg, chipNotifLine, chipPhotoBg, chipPhotoLine, chipEventBg, chipEventLine, chipUseBg, chipUseLine, chipMoveBg, chipMoveLine, chipNightBg, chipNightLine, setChipDisplayBg, setChipFocusBg, setChipPermBg, setChipUpdateBg, heatHome, heatDetail, zoneSurface, panelSurface, cardBg, focusBand, grassHome, habitGreen, habitGrass, grassFocus, grassHabit, grassTodayRing, epaper, eink2, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorTheme)) {
            return false;
        }
        ColorTheme colorTheme = (ColorTheme) other;
        return Intrinsics.areEqual(this.id, colorTheme.id) && Intrinsics.areEqual(this.label, colorTheme.label) && Color.m3841equalsimpl0(this.paper, colorTheme.paper) && Color.m3841equalsimpl0(this.surface, colorTheme.surface) && Color.m3841equalsimpl0(this.deep, colorTheme.deep) && Color.m3841equalsimpl0(this.ink, colorTheme.ink) && Color.m3841equalsimpl0(this.sub, colorTheme.sub) && Color.m3841equalsimpl0(this.muted, colorTheme.muted) && Color.m3841equalsimpl0(this.accent, colorTheme.accent) && Color.m3841equalsimpl0(this.dark, colorTheme.dark) && Color.m3841equalsimpl0(this.hair, colorTheme.hair) && Color.m3841equalsimpl0(this.hairOnSurface, colorTheme.hairOnSurface) && Color.m3841equalsimpl0(this.past, colorTheme.past) && Color.m3841equalsimpl0(this.tick, colorTheme.tick) && Color.m3841equalsimpl0(this.barFill, colorTheme.barFill) && Color.m3841equalsimpl0(this.barTrack, colorTheme.barTrack) && Color.m3841equalsimpl0(this.rail, colorTheme.rail) && Color.m3841equalsimpl0(this.subBar, colorTheme.subBar) && Color.m3841equalsimpl0(this.panelTint, colorTheme.panelTint) && Color.m3841equalsimpl0(this.nightSpanBg, colorTheme.nightSpanBg) && Color.m3841equalsimpl0(this.iconFrame, colorTheme.iconFrame) && Color.m3841equalsimpl0(this.folderFrame, colorTheme.folderFrame) && Color.m3841equalsimpl0(this.timeText, colorTheme.timeText) && Color.m3841equalsimpl0(this.bodyText, colorTheme.bodyText) && Color.m3841equalsimpl0(this.chipNotifBg, colorTheme.chipNotifBg) && Color.m3841equalsimpl0(this.chipNotifLine, colorTheme.chipNotifLine) && Color.m3841equalsimpl0(this.chipPhotoBg, colorTheme.chipPhotoBg) && Color.m3841equalsimpl0(this.chipPhotoLine, colorTheme.chipPhotoLine) && Color.m3841equalsimpl0(this.chipEventBg, colorTheme.chipEventBg) && Color.m3841equalsimpl0(this.chipEventLine, colorTheme.chipEventLine) && Color.m3841equalsimpl0(this.chipUseBg, colorTheme.chipUseBg) && Color.m3841equalsimpl0(this.chipUseLine, colorTheme.chipUseLine) && Color.m3841equalsimpl0(this.chipMoveBg, colorTheme.chipMoveBg) && Color.m3841equalsimpl0(this.chipMoveLine, colorTheme.chipMoveLine) && Color.m3841equalsimpl0(this.chipNightBg, colorTheme.chipNightBg) && Color.m3841equalsimpl0(this.chipNightLine, colorTheme.chipNightLine) && Color.m3841equalsimpl0(this.setChipDisplayBg, colorTheme.setChipDisplayBg) && Color.m3841equalsimpl0(this.setChipFocusBg, colorTheme.setChipFocusBg) && Color.m3841equalsimpl0(this.setChipPermBg, colorTheme.setChipPermBg) && Color.m3841equalsimpl0(this.setChipUpdateBg, colorTheme.setChipUpdateBg) && Intrinsics.areEqual(this.heatHome, colorTheme.heatHome) && Intrinsics.areEqual(this.heatDetail, colorTheme.heatDetail) && Color.m3841equalsimpl0(this.zoneSurface, colorTheme.zoneSurface) && Color.m3841equalsimpl0(this.panelSurface, colorTheme.panelSurface) && Color.m3841equalsimpl0(this.cardBg, colorTheme.cardBg) && Color.m3841equalsimpl0(this.focusBand, colorTheme.focusBand) && Intrinsics.areEqual(this.grassHome, colorTheme.grassHome) && Color.m3841equalsimpl0(this.habitGreen, colorTheme.habitGreen) && Intrinsics.areEqual(this.habitGrass, colorTheme.habitGrass) && Intrinsics.areEqual(this.grassFocus, colorTheme.grassFocus) && Intrinsics.areEqual(this.grassHabit, colorTheme.grassHabit) && Color.m3841equalsimpl0(this.grassTodayRing, colorTheme.grassTodayRing) && this.epaper == colorTheme.epaper && this.eink2 == colorTheme.eink2;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Color.m3847hashCodeimpl(this.paper)) * 31) + Color.m3847hashCodeimpl(this.surface)) * 31) + Color.m3847hashCodeimpl(this.deep)) * 31) + Color.m3847hashCodeimpl(this.ink)) * 31) + Color.m3847hashCodeimpl(this.sub)) * 31) + Color.m3847hashCodeimpl(this.muted)) * 31) + Color.m3847hashCodeimpl(this.accent)) * 31) + Color.m3847hashCodeimpl(this.dark)) * 31) + Color.m3847hashCodeimpl(this.hair)) * 31) + Color.m3847hashCodeimpl(this.hairOnSurface)) * 31) + Color.m3847hashCodeimpl(this.past)) * 31) + Color.m3847hashCodeimpl(this.tick)) * 31) + Color.m3847hashCodeimpl(this.barFill)) * 31) + Color.m3847hashCodeimpl(this.barTrack)) * 31) + Color.m3847hashCodeimpl(this.rail)) * 31) + Color.m3847hashCodeimpl(this.subBar)) * 31) + Color.m3847hashCodeimpl(this.panelTint)) * 31) + Color.m3847hashCodeimpl(this.nightSpanBg)) * 31) + Color.m3847hashCodeimpl(this.iconFrame)) * 31) + Color.m3847hashCodeimpl(this.folderFrame)) * 31) + Color.m3847hashCodeimpl(this.timeText)) * 31) + Color.m3847hashCodeimpl(this.bodyText)) * 31) + Color.m3847hashCodeimpl(this.chipNotifBg)) * 31) + Color.m3847hashCodeimpl(this.chipNotifLine)) * 31) + Color.m3847hashCodeimpl(this.chipPhotoBg)) * 31) + Color.m3847hashCodeimpl(this.chipPhotoLine)) * 31) + Color.m3847hashCodeimpl(this.chipEventBg)) * 31) + Color.m3847hashCodeimpl(this.chipEventLine)) * 31) + Color.m3847hashCodeimpl(this.chipUseBg)) * 31) + Color.m3847hashCodeimpl(this.chipUseLine)) * 31) + Color.m3847hashCodeimpl(this.chipMoveBg)) * 31) + Color.m3847hashCodeimpl(this.chipMoveLine)) * 31) + Color.m3847hashCodeimpl(this.chipNightBg)) * 31) + Color.m3847hashCodeimpl(this.chipNightLine)) * 31) + Color.m3847hashCodeimpl(this.setChipDisplayBg)) * 31) + Color.m3847hashCodeimpl(this.setChipFocusBg)) * 31) + Color.m3847hashCodeimpl(this.setChipPermBg)) * 31) + Color.m3847hashCodeimpl(this.setChipUpdateBg)) * 31) + this.heatHome.hashCode()) * 31) + this.heatDetail.hashCode()) * 31) + Color.m3847hashCodeimpl(this.zoneSurface)) * 31) + Color.m3847hashCodeimpl(this.panelSurface)) * 31) + Color.m3847hashCodeimpl(this.cardBg)) * 31) + Color.m3847hashCodeimpl(this.focusBand)) * 31) + this.grassHome.hashCode()) * 31) + Color.m3847hashCodeimpl(this.habitGreen)) * 31) + this.habitGrass.hashCode()) * 31) + this.grassFocus.hashCode()) * 31) + this.grassHabit.hashCode()) * 31) + Color.m3847hashCodeimpl(this.grassTodayRing)) * 31) + Boolean.hashCode(this.epaper)) * 31) + Boolean.hashCode(this.eink2);
    }

    public String toString() {
        return "ColorTheme(id=" + this.id + ", label=" + this.label + ", paper=" + Color.m3848toStringimpl(this.paper) + ", surface=" + Color.m3848toStringimpl(this.surface) + ", deep=" + Color.m3848toStringimpl(this.deep) + ", ink=" + Color.m3848toStringimpl(this.ink) + ", sub=" + Color.m3848toStringimpl(this.sub) + ", muted=" + Color.m3848toStringimpl(this.muted) + ", accent=" + Color.m3848toStringimpl(this.accent) + ", dark=" + Color.m3848toStringimpl(this.dark) + ", hair=" + Color.m3848toStringimpl(this.hair) + ", hairOnSurface=" + Color.m3848toStringimpl(this.hairOnSurface) + ", past=" + Color.m3848toStringimpl(this.past) + ", tick=" + Color.m3848toStringimpl(this.tick) + ", barFill=" + Color.m3848toStringimpl(this.barFill) + ", barTrack=" + Color.m3848toStringimpl(this.barTrack) + ", rail=" + Color.m3848toStringimpl(this.rail) + ", subBar=" + Color.m3848toStringimpl(this.subBar) + ", panelTint=" + Color.m3848toStringimpl(this.panelTint) + ", nightSpanBg=" + Color.m3848toStringimpl(this.nightSpanBg) + ", iconFrame=" + Color.m3848toStringimpl(this.iconFrame) + ", folderFrame=" + Color.m3848toStringimpl(this.folderFrame) + ", timeText=" + Color.m3848toStringimpl(this.timeText) + ", bodyText=" + Color.m3848toStringimpl(this.bodyText) + ", chipNotifBg=" + Color.m3848toStringimpl(this.chipNotifBg) + ", chipNotifLine=" + Color.m3848toStringimpl(this.chipNotifLine) + ", chipPhotoBg=" + Color.m3848toStringimpl(this.chipPhotoBg) + ", chipPhotoLine=" + Color.m3848toStringimpl(this.chipPhotoLine) + ", chipEventBg=" + Color.m3848toStringimpl(this.chipEventBg) + ", chipEventLine=" + Color.m3848toStringimpl(this.chipEventLine) + ", chipUseBg=" + Color.m3848toStringimpl(this.chipUseBg) + ", chipUseLine=" + Color.m3848toStringimpl(this.chipUseLine) + ", chipMoveBg=" + Color.m3848toStringimpl(this.chipMoveBg) + ", chipMoveLine=" + Color.m3848toStringimpl(this.chipMoveLine) + ", chipNightBg=" + Color.m3848toStringimpl(this.chipNightBg) + ", chipNightLine=" + Color.m3848toStringimpl(this.chipNightLine) + ", setChipDisplayBg=" + Color.m3848toStringimpl(this.setChipDisplayBg) + ", setChipFocusBg=" + Color.m3848toStringimpl(this.setChipFocusBg) + ", setChipPermBg=" + Color.m3848toStringimpl(this.setChipPermBg) + ", setChipUpdateBg=" + Color.m3848toStringimpl(this.setChipUpdateBg) + ", heatHome=" + this.heatHome + ", heatDetail=" + this.heatDetail + ", zoneSurface=" + Color.m3848toStringimpl(this.zoneSurface) + ", panelSurface=" + Color.m3848toStringimpl(this.panelSurface) + ", cardBg=" + Color.m3848toStringimpl(this.cardBg) + ", focusBand=" + Color.m3848toStringimpl(this.focusBand) + ", grassHome=" + this.grassHome + ", habitGreen=" + Color.m3848toStringimpl(this.habitGreen) + ", habitGrass=" + this.habitGrass + ", grassFocus=" + this.grassFocus + ", grassHabit=" + this.grassHabit + ", grassTodayRing=" + Color.m3848toStringimpl(this.grassTodayRing) + ", epaper=" + this.epaper + ", eink2=" + this.eink2 + ")";
    }

    private ColorTheme(String id, String label, long paper, long surface, long deep, long ink, long sub, long muted, long accent, long dark, long hair, long hairOnSurface, long past, long tick, long barFill, long barTrack, long rail, long subBar, long panelTint, long nightSpanBg, long iconFrame, long folderFrame, long timeText, long bodyText, long chipNotifBg, long chipNotifLine, long chipPhotoBg, long chipPhotoLine, long chipEventBg, long chipEventLine, long chipUseBg, long chipUseLine, long chipMoveBg, long chipMoveLine, long chipNightBg, long chipNightLine, long setChipDisplayBg, long setChipFocusBg, long setChipPermBg, long setChipUpdateBg, List<Color> heatHome, List<Color> heatDetail, long zoneSurface, long panelSurface, long cardBg, long focusBand, List<Color> grassHome, long habitGreen, List<Color> habitGrass, List<Color> grassFocus, List<Color> grassHabit, long grassTodayRing, boolean epaper, boolean eink2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(heatHome, "heatHome");
        Intrinsics.checkNotNullParameter(heatDetail, "heatDetail");
        Intrinsics.checkNotNullParameter(grassHome, "grassHome");
        Intrinsics.checkNotNullParameter(habitGrass, "habitGrass");
        Intrinsics.checkNotNullParameter(grassFocus, "grassFocus");
        Intrinsics.checkNotNullParameter(grassHabit, "grassHabit");
        this.id = id;
        this.label = label;
        this.paper = paper;
        this.surface = surface;
        this.deep = deep;
        this.ink = ink;
        this.sub = sub;
        this.muted = muted;
        this.accent = accent;
        this.dark = dark;
        this.hair = hair;
        this.hairOnSurface = hairOnSurface;
        this.past = past;
        this.tick = tick;
        this.barFill = barFill;
        this.barTrack = barTrack;
        this.rail = rail;
        this.subBar = subBar;
        this.panelTint = panelTint;
        this.nightSpanBg = nightSpanBg;
        this.iconFrame = iconFrame;
        this.folderFrame = folderFrame;
        this.timeText = timeText;
        this.bodyText = bodyText;
        this.chipNotifBg = chipNotifBg;
        this.chipNotifLine = chipNotifLine;
        this.chipPhotoBg = chipPhotoBg;
        this.chipPhotoLine = chipPhotoLine;
        this.chipEventBg = chipEventBg;
        this.chipEventLine = chipEventLine;
        this.chipUseBg = chipUseBg;
        this.chipUseLine = chipUseLine;
        this.chipMoveBg = chipMoveBg;
        this.chipMoveLine = chipMoveLine;
        this.chipNightBg = chipNightBg;
        this.chipNightLine = chipNightLine;
        this.setChipDisplayBg = setChipDisplayBg;
        this.setChipFocusBg = setChipFocusBg;
        this.setChipPermBg = setChipPermBg;
        this.setChipUpdateBg = setChipUpdateBg;
        this.heatHome = heatHome;
        this.heatDetail = heatDetail;
        this.zoneSurface = zoneSurface;
        this.panelSurface = panelSurface;
        this.cardBg = cardBg;
        this.focusBand = focusBand;
        this.grassHome = grassHome;
        this.habitGreen = habitGreen;
        this.habitGrass = habitGrass;
        this.grassFocus = grassFocus;
        this.grassHabit = grassHabit;
        this.grassTodayRing = grassTodayRing;
        this.epaper = epaper;
        this.eink2 = eink2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ColorTheme(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, List list, List list2, long j39, long j40, long j41, long j42, List list3, long j43, List list4, List list5, List list6, long j44, boolean z, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        long j45 = (i2 & 1024) != 0 ? j17 : j39;
        long j46 = (i2 & 2048) != 0 ? j2 : j40;
        long jM3877getWhite0d7_KjU = (i2 & 4096) != 0 ? Color.INSTANCE.m3877getWhite0d7_KjU() : j41;
        long j47 = (i2 & 8192) != 0 ? j7 : j42;
        List list7 = (i2 & 16384) != 0 ? list : list3;
        this(str, str2, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, list, list2, j45, j46, jM3877getWhite0d7_KjU, j47, list7, (32768 & i2) != 0 ? ColorKt.Color(4284448572L) : j43, (65536 & i2) != 0 ? CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(ColorKt.Color(4293583826L)), Color.m3830boximpl(ColorKt.Color(4292732358L)), Color.m3830boximpl(ColorKt.Color(4290562966L)), Color.m3830boximpl(ColorKt.Color(4287605086L)), Color.m3830boximpl(ColorKt.Color(4284448572L))}) : list4, (131072 & i2) != 0 ? list7 : list5, (262144 & i2) != 0 ? CollectionsKt.listOf((Object[]) new Color[]{list.get(0), list.get(2), list.get(4)}) : list6, (524288 & i2) != 0 ? j7 : j44, (1048576 & i2) != 0 ? false : z, (i2 & 2097152) != 0 ? false : z2, null);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: getPaper-0d7_KjU, reason: not valid java name */
    public final long m6684getPaper0d7_KjU() {
        return this.paper;
    }

    /* JADX INFO: renamed from: getSurface-0d7_KjU, reason: not valid java name */
    public final long m6693getSurface0d7_KjU() {
        return this.surface;
    }

    /* JADX INFO: renamed from: getDeep-0d7_KjU, reason: not valid java name */
    public final long m6671getDeep0d7_KjU() {
        return this.deep;
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m6679getInk0d7_KjU() {
        return this.ink;
    }

    /* JADX INFO: renamed from: getSub-0d7_KjU, reason: not valid java name */
    public final long m6691getSub0d7_KjU() {
        return this.sub;
    }

    /* JADX INFO: renamed from: getMuted-0d7_KjU, reason: not valid java name */
    public final long m6680getMuted0d7_KjU() {
        return this.muted;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m6653getAccent0d7_KjU() {
        return this.accent;
    }

    /* JADX INFO: renamed from: getDark-0d7_KjU, reason: not valid java name */
    public final long m6670getDark0d7_KjU() {
        return this.dark;
    }

    /* JADX INFO: renamed from: getHair-0d7_KjU, reason: not valid java name */
    public final long m6676getHair0d7_KjU() {
        return this.hair;
    }

    /* JADX INFO: renamed from: getHairOnSurface-0d7_KjU, reason: not valid java name */
    public final long m6677getHairOnSurface0d7_KjU() {
        return this.hairOnSurface;
    }

    /* JADX INFO: renamed from: getPast-0d7_KjU, reason: not valid java name */
    public final long m6685getPast0d7_KjU() {
        return this.past;
    }

    /* JADX INFO: renamed from: getTick-0d7_KjU, reason: not valid java name */
    public final long m6694getTick0d7_KjU() {
        return this.tick;
    }

    /* JADX INFO: renamed from: getBarFill-0d7_KjU, reason: not valid java name */
    public final long m6654getBarFill0d7_KjU() {
        return this.barFill;
    }

    /* JADX INFO: renamed from: getBarTrack-0d7_KjU, reason: not valid java name */
    public final long m6655getBarTrack0d7_KjU() {
        return this.barTrack;
    }

    /* JADX INFO: renamed from: getRail-0d7_KjU, reason: not valid java name */
    public final long m6686getRail0d7_KjU() {
        return this.rail;
    }

    /* JADX INFO: renamed from: getSubBar-0d7_KjU, reason: not valid java name */
    public final long m6692getSubBar0d7_KjU() {
        return this.subBar;
    }

    /* JADX INFO: renamed from: getPanelTint-0d7_KjU, reason: not valid java name */
    public final long m6683getPanelTint0d7_KjU() {
        return this.panelTint;
    }

    /* JADX INFO: renamed from: getNightSpanBg-0d7_KjU, reason: not valid java name */
    public final long m6681getNightSpanBg0d7_KjU() {
        return this.nightSpanBg;
    }

    /* JADX INFO: renamed from: getIconFrame-0d7_KjU, reason: not valid java name */
    public final long m6678getIconFrame0d7_KjU() {
        return this.iconFrame;
    }

    /* JADX INFO: renamed from: getFolderFrame-0d7_KjU, reason: not valid java name */
    public final long m6673getFolderFrame0d7_KjU() {
        return this.folderFrame;
    }

    /* JADX INFO: renamed from: getTimeText-0d7_KjU, reason: not valid java name */
    public final long m6695getTimeText0d7_KjU() {
        return this.timeText;
    }

    /* JADX INFO: renamed from: getBodyText-0d7_KjU, reason: not valid java name */
    public final long m6656getBodyText0d7_KjU() {
        return this.bodyText;
    }

    /* JADX INFO: renamed from: getChipNotifBg-0d7_KjU, reason: not valid java name */
    public final long m6664getChipNotifBg0d7_KjU() {
        return this.chipNotifBg;
    }

    /* JADX INFO: renamed from: getChipNotifLine-0d7_KjU, reason: not valid java name */
    public final long m6665getChipNotifLine0d7_KjU() {
        return this.chipNotifLine;
    }

    /* JADX INFO: renamed from: getChipPhotoBg-0d7_KjU, reason: not valid java name */
    public final long m6666getChipPhotoBg0d7_KjU() {
        return this.chipPhotoBg;
    }

    /* JADX INFO: renamed from: getChipPhotoLine-0d7_KjU, reason: not valid java name */
    public final long m6667getChipPhotoLine0d7_KjU() {
        return this.chipPhotoLine;
    }

    /* JADX INFO: renamed from: getChipEventBg-0d7_KjU, reason: not valid java name */
    public final long m6658getChipEventBg0d7_KjU() {
        return this.chipEventBg;
    }

    /* JADX INFO: renamed from: getChipEventLine-0d7_KjU, reason: not valid java name */
    public final long m6659getChipEventLine0d7_KjU() {
        return this.chipEventLine;
    }

    /* JADX INFO: renamed from: getChipUseBg-0d7_KjU, reason: not valid java name */
    public final long m6668getChipUseBg0d7_KjU() {
        return this.chipUseBg;
    }

    /* JADX INFO: renamed from: getChipUseLine-0d7_KjU, reason: not valid java name */
    public final long m6669getChipUseLine0d7_KjU() {
        return this.chipUseLine;
    }

    /* JADX INFO: renamed from: getChipMoveBg-0d7_KjU, reason: not valid java name */
    public final long m6660getChipMoveBg0d7_KjU() {
        return this.chipMoveBg;
    }

    /* JADX INFO: renamed from: getChipMoveLine-0d7_KjU, reason: not valid java name */
    public final long m6661getChipMoveLine0d7_KjU() {
        return this.chipMoveLine;
    }

    /* JADX INFO: renamed from: getChipNightBg-0d7_KjU, reason: not valid java name */
    public final long m6662getChipNightBg0d7_KjU() {
        return this.chipNightBg;
    }

    /* JADX INFO: renamed from: getChipNightLine-0d7_KjU, reason: not valid java name */
    public final long m6663getChipNightLine0d7_KjU() {
        return this.chipNightLine;
    }

    /* JADX INFO: renamed from: getSetChipDisplayBg-0d7_KjU, reason: not valid java name */
    public final long m6687getSetChipDisplayBg0d7_KjU() {
        return this.setChipDisplayBg;
    }

    /* JADX INFO: renamed from: getSetChipFocusBg-0d7_KjU, reason: not valid java name */
    public final long m6688getSetChipFocusBg0d7_KjU() {
        return this.setChipFocusBg;
    }

    /* JADX INFO: renamed from: getSetChipPermBg-0d7_KjU, reason: not valid java name */
    public final long m6689getSetChipPermBg0d7_KjU() {
        return this.setChipPermBg;
    }

    /* JADX INFO: renamed from: getSetChipUpdateBg-0d7_KjU, reason: not valid java name */
    public final long m6690getSetChipUpdateBg0d7_KjU() {
        return this.setChipUpdateBg;
    }

    public final List<Color> getHeatHome() {
        return this.heatHome;
    }

    public final List<Color> getHeatDetail() {
        return this.heatDetail;
    }

    /* JADX INFO: renamed from: getZoneSurface-0d7_KjU, reason: not valid java name */
    public final long m6696getZoneSurface0d7_KjU() {
        return this.zoneSurface;
    }

    /* JADX INFO: renamed from: getPanelSurface-0d7_KjU, reason: not valid java name */
    public final long m6682getPanelSurface0d7_KjU() {
        return this.panelSurface;
    }

    /* JADX INFO: renamed from: getCardBg-0d7_KjU, reason: not valid java name */
    public final long m6657getCardBg0d7_KjU() {
        return this.cardBg;
    }

    /* JADX INFO: renamed from: getFocusBand-0d7_KjU, reason: not valid java name */
    public final long m6672getFocusBand0d7_KjU() {
        return this.focusBand;
    }

    public final List<Color> getGrassHome() {
        return this.grassHome;
    }

    /* JADX INFO: renamed from: getHabitGreen-0d7_KjU, reason: not valid java name */
    public final long m6675getHabitGreen0d7_KjU() {
        return this.habitGreen;
    }

    public final List<Color> getHabitGrass() {
        return this.habitGrass;
    }

    public final List<Color> getGrassFocus() {
        return this.grassFocus;
    }

    public final List<Color> getGrassHabit() {
        return this.grassHabit;
    }

    /* JADX INFO: renamed from: getGrassTodayRing-0d7_KjU, reason: not valid java name */
    public final long m6674getGrassTodayRing0d7_KjU() {
        return this.grassTodayRing;
    }

    public final boolean getEpaper() {
        return this.epaper;
    }

    public final boolean getEink2() {
        return this.eink2;
    }
}
