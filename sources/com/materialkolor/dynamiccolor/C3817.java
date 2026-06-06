package com.materialkolor.dynamiccolor;

import com.materialkolor.scheme.DynamicScheme$Platform;
import com.materialkolor.scheme.Variant;
import io.ktor.client.plugins.api.C3885;
import p052.InterfaceC6554;
import p265.C8256;
import p265.C8257;
import p266.C8259;

/* JADX INFO: renamed from: com.materialkolor.dynamiccolor.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3817 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12005;

    public /* synthetic */ C3817(int i) {
        this.f12005 = i;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        double dM8281;
        int i = this.f12005;
        double d = 1.6d;
        double d2 = 98.0d;
        C3811 c3811 = C3795.f11957;
        switch (i) {
            case 0:
                C8256 c8256 = (C8256) obj;
                c8256.getClass();
                return c8256.f22869;
            case 1:
                C8256 c82562 = (C8256) obj;
                c82562.getClass();
                if (c82562.f22872 != DynamicScheme$Platform.PHONE) {
                    return Double.valueOf(1.0d);
                }
                Variant variant = c82562.f22866;
                if (variant == Variant.NEUTRAL) {
                    d = 2.2d;
                } else if (variant == Variant.TONAL_SPOT) {
                    d = 1.7d;
                } else if (variant != Variant.EXPRESSIVE) {
                    d = 1.0d;
                } else if (c82562.f22869.f22875.m13799()) {
                    d = c82562.f22865 ? 3.0d : 2.3d;
                }
                return Double.valueOf(d);
            case 2:
                C8256 c82563 = (C8256) obj;
                c82563.getClass();
                return c82563.f22872 == DynamicScheme$Platform.PHONE ? c82563.f22865 ? C3885.m8283(6.0d) : C3885.m8283(4.5d) : C3885.m8283(7.0d);
            case 3:
                C8256 c82564 = (C8256) obj;
                c82564.getClass();
                return c82564.f22862;
            case 4:
                C8256 c82565 = (C8256) obj;
                c82565.getClass();
                return c82565.f22864;
            case 5:
                C8256 c82566 = (C8256) obj;
                c82566.getClass();
                return c82566.f22872 == DynamicScheme$Platform.PHONE ? c3811.mo8179() : c3811.m8161();
            case 6:
                C8256 c82567 = (C8256) obj;
                c82567.getClass();
                return c82567.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(6.0d) : C3885.m8283(7.0d);
            case 7:
                ((C8256) obj).getClass();
                return c3811.mo8154();
            case 8:
                C8256 c82568 = (C8256) obj;
                c82568.getClass();
                return Double.valueOf(c82568.f22872 != DynamicScheme$Platform.WATCH ? c3811.m8163().m8149(c82568) : 100.0d);
            case 9:
                C8256 c82569 = (C8256) obj;
                c82569.getClass();
                return c82569.f22862;
            case 10:
                C8256 c825610 = (C8256) obj;
                c825610.getClass();
                C8259 c8259 = c825610.f22862;
                boolean z = c825610.f22865;
                DynamicScheme$Platform dynamicScheme$Platform = c825610.f22872;
                DynamicScheme$Platform dynamicScheme$Platform2 = DynamicScheme$Platform.WATCH;
                Variant variant2 = c825610.f22866;
                if (dynamicScheme$Platform == dynamicScheme$Platform2) {
                    dM8281 = variant2 == Variant.TONAL_SPOT ? C3885.m8281(c8259, 0.0d, 90.0d) : C3885.m8281(c8259, 0.0d, 100.0d);
                } else if (variant2 == Variant.EXPRESSIVE || variant2 == Variant.VIBRANT) {
                    dM8281 = C3885.m8281(c8259, 0.0d, c8259.f22875.m13800() ? 88 : z ? 98 : 100);
                } else {
                    dM8281 = z ? C3885.m8281(c8259, 0.0d, 98.0d) : C3885.m8281(c8259, 0.0d, 100.0d);
                }
                return Double.valueOf(dM8281);
            case 11:
                C8256 c825611 = (C8256) obj;
                c825611.getClass();
                return c825611.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(4.5d) : C3885.m8283(7.0d);
            case 12:
                C8256 c825612 = (C8256) obj;
                c825612.getClass();
                return c825612.f22863;
            case 13:
                C8256 c825613 = (C8256) obj;
                c825613.getClass();
                return c825613.f22864;
            case 14:
                ((C8256) obj).getClass();
                return C3885.m8283(7.0d);
            case 15:
                C8256 c825614 = (C8256) obj;
                c825614.getClass();
                return c825614.f22863;
            case 16:
                ((C8256) obj).getClass();
                C8257 c8257 = DynamicScheme$Platform.Companion;
                return null;
            case 17:
                C8256 c825615 = (C8256) obj;
                c825615.getClass();
                return c825615.f22873;
            case 18:
                C8256 c825616 = (C8256) obj;
                c825616.getClass();
                return c825616.f22872 == DynamicScheme$Platform.PHONE ? c3811.mo8168() : c3811.m8153();
            case 19:
                C8256 c825617 = (C8256) obj;
                c825617.getClass();
                return c825617.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(6.0d) : C3885.m8283(7.0d);
            case 20:
                C8256 c825618 = (C8256) obj;
                c825618.getClass();
                return c825618.f22869;
            case 21:
                C8256 c825619 = (C8256) obj;
                c825619.getClass();
                return c825619.f22863;
            case 22:
                C8256 c825620 = (C8256) obj;
                c825620.getClass();
                if (c825620.f22872 != DynamicScheme$Platform.PHONE) {
                    return Double.valueOf(1.0d);
                }
                Variant variant3 = c825620.f22866;
                if (variant3 == Variant.NEUTRAL) {
                    d = 2.2d;
                } else if (variant3 == Variant.TONAL_SPOT) {
                    d = 1.7d;
                } else if (variant3 != Variant.EXPRESSIVE) {
                    d = variant3 == Variant.VIBRANT ? 1.29d : 1.0d;
                } else if (c825620.f22869.f22875.m13799()) {
                    d = c825620.f22865 ? 3.0d : 2.3d;
                }
                return Double.valueOf(d);
            case 23:
                C8256 c825621 = (C8256) obj;
                c825621.getClass();
                return c825621.f22872 == DynamicScheme$Platform.PHONE ? c825621.f22865 ? c3811.mo8172() : c3811.mo8173() : c3811.m8158();
            case 24:
                C8256 c825622 = (C8256) obj;
                c825622.getClass();
                return c825622.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(1.5d) : C3885.m8283(3.0d);
            case 25:
                C8256 c825623 = (C8256) obj;
                c825623.getClass();
                return c825623.f22869;
            case 26:
                C8256 c825624 = (C8256) obj;
                c825624.getClass();
                if (c825624.f22865) {
                    d2 = 18.0d;
                } else if (c825624.f22869.f22875.m13799()) {
                    d2 = 99.0d;
                } else if (c825624.f22866 == Variant.VIBRANT) {
                    d2 = 97.0d;
                }
                return Double.valueOf(d2);
            case 27:
                C8256 c825625 = (C8256) obj;
                c825625.getClass();
                if (c825625.f22865) {
                    Variant variant4 = c825625.f22866;
                    if (variant4 == Variant.NEUTRAL) {
                        return Double.valueOf(2.5d);
                    }
                    if (variant4 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant4 == Variant.EXPRESSIVE) {
                        return c825625.f22869.f22875.m13799() ? Double.valueOf(2.7d) : Double.valueOf(1.75d);
                    }
                    if (variant4 == Variant.VIBRANT) {
                        return Double.valueOf(1.36d);
                    }
                }
                return Double.valueOf(1.0d);
            case 28:
                C8256 c825626 = (C8256) obj;
                c825626.getClass();
                return c825626.f22862;
            default:
                ((C8256) obj).getClass();
                return c3811.mo8154();
        }
    }
}
