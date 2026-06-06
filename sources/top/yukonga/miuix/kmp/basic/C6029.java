package top.yukonga.miuix.kmp.basic;

import androidx.compose.ui.layout.AbstractC1670;
import androidx.compose.ui.layout.AbstractC1708;
import androidx.compose.ui.layout.AbstractC1724;
import androidx.compose.ui.layout.InterfaceC1653;
import androidx.compose.ui.layout.InterfaceC1655;
import androidx.compose.ui.layout.InterfaceC1657;
import androidx.compose.ui.layout.InterfaceC1658;
import io.ktor.util.C4210;
import java.util.List;
import kotlin.C5175;
import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4394;
import p000.AbstractC6084;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p205.C7893;
import p207.AbstractC7909;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6029 implements InterfaceC1658 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C6026 f16497;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ float f16498;

    public C6029(float f, C6026 c6026) {
        this.f16498 = f;
        this.f16497 = c6026;
    }

    @Override // androidx.compose.ui.layout.InterfaceC1658
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC1657 mo1105(InterfaceC1653 interfaceC1653, List list, final long j) {
        C6025 c6025;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC1655 interfaceC1655 = (InterfaceC1655) list.get(i);
            if (AbstractC4394.m8917(AbstractC1670.m3104(interfaceC1655), "navigationIcon")) {
                final AbstractC1724 abstractC1724Mo3045 = interfaceC1655.mo3045(C7893.m13295(0, 0, 0, 0, 10, j));
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    InterfaceC1655 interfaceC16552 = (InterfaceC1655) list.get(i2);
                    if (AbstractC4394.m8917(AbstractC1670.m3104(interfaceC16552), "actionIcons")) {
                        final AbstractC1724 abstractC1724Mo30452 = interfaceC16552.mo3045(C7893.m13295(0, 0, 0, 0, 10, j));
                        int iM13296 = (C7893.m13296(j) - abstractC1724Mo3045.f4998) - abstractC1724Mo30452.f4998;
                        int size3 = list.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            InterfaceC1655 interfaceC16553 = (InterfaceC1655) list.get(i3);
                            if (AbstractC4394.m8917(AbstractC1670.m3104(interfaceC16553), "title")) {
                                double d = ((double) iM13296) * 0.9d;
                                if (Double.isNaN(d)) {
                                    C5880.m11230("Cannot round NaN value.");
                                    return null;
                                }
                                final AbstractC1724 abstractC1724Mo30453 = interfaceC16553.mo3045(C7893.m13295(0, d > 2.147483647E9d ? Integer.MAX_VALUE : d < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(d), 0, 0, 8, j));
                                int size4 = list.size();
                                for (int i4 = 0; i4 < size4; i4++) {
                                    InterfaceC1655 interfaceC16554 = (InterfaceC1655) list.get(i4);
                                    if (AbstractC4394.m8917(AbstractC1670.m3104(interfaceC16554), "largeTitle")) {
                                        final AbstractC1724 abstractC1724Mo30454 = interfaceC16554.mo3045(C7893.m13295(0, 0, 0, Integer.MAX_VALUE, 2, j));
                                        final int iMo1333 = interfaceC1653.mo1333(56.0f);
                                        int iMax = Math.max(iMo1333, abstractC1724Mo30454.f4996);
                                        float f = this.f16498;
                                        float fM11419 = 1.0f;
                                        if (f > 0.0f) {
                                            C6017 c6017 = this.f16497.f16475;
                                            float fM11335 = (c6017 == null || (c6025 = c6017.f16447) == null) ? 0.0f : c6025.m11335();
                                            if (!Float.isNaN(fM11335)) {
                                                fM11419 = 1.0f - AbstractC6084.m11419(Math.abs(fM11335) / f, 0.0f, 1.0f);
                                            }
                                        }
                                        return interfaceC1653.mo1485(C7893.m13296(j), AbstractC6557.m12007(((int) Math.round(((double) (iMax - iMo1333)) * ((double) fM11419))) + iMo1333), AbstractC4338.m8781(), new InterfaceC6554() { // from class: top.yukonga.miuix.kmp.basic.飘花落叶言子苏楪兰世哲
                                            @Override // p052.InterfaceC6554
                                            public final Object invoke(Object obj) {
                                                int iM132962;
                                                AbstractC1708 abstractC1708 = (AbstractC1708) obj;
                                                abstractC1708.getClass();
                                                int i5 = iMo1333 / 2;
                                                AbstractC1724 abstractC1724 = abstractC1724Mo3045;
                                                AbstractC1708.m3122(abstractC1708, abstractC1724, 0, i5 - (abstractC1724.f4996 / 2));
                                                long j2 = j;
                                                int iM132963 = C7893.m13296(j2);
                                                AbstractC1724 abstractC17242 = abstractC1724Mo30453;
                                                int i6 = abstractC17242.f4998;
                                                int i7 = (iM132963 - i6) / 2;
                                                int i8 = abstractC1724.f4998;
                                                AbstractC1724 abstractC17243 = abstractC1724Mo30452;
                                                if (i7 >= i8) {
                                                    if (i6 + i7 > C7893.m13296(j2) - abstractC17243.f4998) {
                                                        iM132962 = (C7893.m13296(j2) - abstractC17243.f4998) - (abstractC17242.f4998 + i7);
                                                    }
                                                    AbstractC1708.m3122(abstractC1708, abstractC17242, i7, i5 - (abstractC17242.f4996 / 2));
                                                    AbstractC1708.m3122(abstractC1708, abstractC17243, C7893.m13296(j2) - abstractC17243.f4998, i5 - (abstractC17243.f4996 / 2));
                                                    AbstractC1708.m3122(abstractC1708, abstractC1724Mo30454, 0, 0);
                                                    return C5175.f14739;
                                                }
                                                iM132962 = i8 - i7;
                                                i7 += iM132962;
                                                AbstractC1708.m3122(abstractC1708, abstractC17242, i7, i5 - (abstractC17242.f4996 / 2));
                                                AbstractC1708.m3122(abstractC1708, abstractC17243, C7893.m13296(j2) - abstractC17243.f4998, i5 - (abstractC17243.f4996 / 2));
                                                AbstractC1708.m3122(abstractC1708, abstractC1724Mo30454, 0, 0);
                                                return C5175.f14739;
                                            }
                                        });
                                    }
                                }
                                AbstractC7909.m13369("Collection contains no element matching the predicate.");
                                C4210.m8612();
                                return null;
                            }
                        }
                        AbstractC7909.m13369("Collection contains no element matching the predicate.");
                        C4210.m8612();
                        return null;
                    }
                }
                AbstractC7909.m13369("Collection contains no element matching the predicate.");
                C4210.m8612();
                return null;
            }
        }
        AbstractC7909.m13369("Collection contains no element matching the predicate.");
        C4210.m8612();
        return null;
    }
}
