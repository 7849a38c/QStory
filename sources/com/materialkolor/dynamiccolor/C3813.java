package com.materialkolor.dynamiccolor;

import com.materialkolor.scheme.DynamicScheme$Platform;
import com.materialkolor.scheme.Variant;
import io.ktor.client.plugins.api.C3885;
import p052.InterfaceC6554;
import p265.C8256;
import p265.C8257;
import p266.C8259;

/* JADX INFO: renamed from: com.materialkolor.dynamiccolor.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3813 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12002;

    public /* synthetic */ C3813(int i) {
        this.f12002 = i;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        double dM8280;
        double dM8281;
        int i = this.f12002;
        double d = 95.0d;
        C3811 c3811 = C3795.f11957;
        double dM82812 = 90.0d;
        switch (i) {
            case 0:
                C8256 c8256 = (C8256) obj;
                c8256.getClass();
                return Double.valueOf(c8256.f22865 ? 15.0d : c8256.f22869.f22875.m13799() ? 92.0d : c8256.f22866 == Variant.VIBRANT ? 88.0d : 90.0d);
            case 1:
                C8256 c82562 = (C8256) obj;
                c82562.getClass();
                Variant variant = c82562.f22866;
                return variant == Variant.NEUTRAL ? Double.valueOf(2.2d) : variant == Variant.TONAL_SPOT ? Double.valueOf(1.7d) : variant == Variant.EXPRESSIVE ? c82562.f22869.f22875.m13799() ? Double.valueOf(2.3d) : Double.valueOf(1.6d) : variant == Variant.VIBRANT ? Double.valueOf(1.29d) : Double.valueOf(1.0d);
            case 2:
                C8256 c82563 = (C8256) obj;
                c82563.getClass();
                C8259 c8259 = c82563.f22863;
                boolean z = c82563.f22865;
                DynamicScheme$Platform dynamicScheme$Platform = c82563.f22872;
                DynamicScheme$Platform dynamicScheme$Platform2 = DynamicScheme$Platform.WATCH;
                Variant variant2 = c82563.f22866;
                if (dynamicScheme$Platform == dynamicScheme$Platform2) {
                    if (variant2 != Variant.NEUTRAL) {
                        dM82812 = C3885.m8281(c8259, 0.0d, 90.0d);
                    }
                } else if (variant2 == Variant.NEUTRAL) {
                    dM82812 = z ? C3885.m8280(c8259, 0.0d, 98.0d) : C3885.m8281(c8259, 0.0d, 100.0d);
                } else if (variant2 == Variant.VIBRANT) {
                    dM82812 = C3885.m8281(c8259, 0.0d, z ? 90 : 98);
                } else {
                    dM82812 = z ? 80.0d : C3885.m8281(c8259, 0.0d, 100.0d);
                }
                return Double.valueOf(dM82812);
            case 3:
                C8256 c82564 = (C8256) obj;
                c82564.getClass();
                return c82564.f22864;
            case 4:
                ((C8256) obj).getClass();
                return c3811.mo8178();
            case 5:
                ((C8256) obj).getClass();
                return C3885.m8283(7.0d);
            case 6:
                C8256 c82565 = (C8256) obj;
                c82565.getClass();
                return c82565.f22869;
            case 7:
                C8256 c82566 = (C8256) obj;
                c82566.getClass();
                if (c82566.f22872 != DynamicScheme$Platform.PHONE) {
                    d = 15.0d;
                } else if (c82566.f22865) {
                    d = 6.0d;
                } else if (c82566.f22869.f22875.m13799()) {
                    d = 98.0d;
                } else if (c82566.f22866 != Variant.VIBRANT) {
                    d = 96.0d;
                }
                return Double.valueOf(d);
            case 8:
                C8256 c82567 = (C8256) obj;
                Double dValueOf = Double.valueOf(1.3d);
                c82567.getClass();
                if (c82567.f22872 == DynamicScheme$Platform.PHONE) {
                    Variant variant3 = c82567.f22866;
                    if (variant3 == Variant.NEUTRAL) {
                        return dValueOf;
                    }
                    if (variant3 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.25d);
                    }
                    if (variant3 == Variant.EXPRESSIVE) {
                        return c82567.f22869.f22875.m13799() ? dValueOf : Double.valueOf(1.15d);
                    }
                    if (variant3 == Variant.VIBRANT) {
                        return Double.valueOf(1.08d);
                    }
                }
                return Double.valueOf(1.0d);
            case 9:
                C8256 c82568 = (C8256) obj;
                c82568.getClass();
                return c82568.f22869;
            case 10:
                C8256 c82569 = (C8256) obj;
                c82569.getClass();
                return Double.valueOf(c82569.f22865 ? 98.0d : 4.0d);
            case 11:
                C8256 c825610 = (C8256) obj;
                c825610.getClass();
                return c825610.f22869;
            case 12:
                C8256 c825611 = (C8256) obj;
                c825611.getClass();
                return Double.valueOf(c825611.f22872 == DynamicScheme$Platform.PHONE ? c825611.f22865 ? 12.0d : c825611.f22869.f22875.m13799() ? 94.0d : c825611.f22866 == Variant.VIBRANT ? 90.0d : 92.0d : 25.0d);
            case 13:
                C8256 c825612 = (C8256) obj;
                c825612.getClass();
                if (c825612.f22872 == DynamicScheme$Platform.PHONE) {
                    Variant variant4 = c825612.f22866;
                    if (variant4 == Variant.NEUTRAL) {
                        return Double.valueOf(1.9d);
                    }
                    if (variant4 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.5d);
                    }
                    if (variant4 == Variant.EXPRESSIVE) {
                        return c825612.f22869.f22875.m13799() ? Double.valueOf(1.95d) : Double.valueOf(1.45d);
                    }
                    if (variant4 == Variant.VIBRANT) {
                        return Double.valueOf(1.22d);
                    }
                }
                return Double.valueOf(1.0d);
            case 14:
                C8256 c825613 = (C8256) obj;
                c825613.getClass();
                return c825613.f22863;
            case 15:
                ((C8256) obj).getClass();
                return c3811.mo8175();
            case 16:
                ((C8256) obj).getClass();
                return C3885.m8283(4.5d);
            case 17:
                C8256 c825614 = (C8256) obj;
                c825614.getClass();
                return c825614.f22873;
            case 18:
                ((C8256) obj).getClass();
                return c3811.mo8167();
            case 19:
                C8256 c825615 = (C8256) obj;
                c825615.getClass();
                return c825615.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(4.5d) : C3885.m8283(7.0d);
            case 20:
                C8256 c825616 = (C8256) obj;
                c825616.getClass();
                return c825616.f22863;
            case 21:
                C8256 c825617 = (C8256) obj;
                c825617.getClass();
                C8259 c82592 = c825617.f22863;
                boolean z2 = c825617.f22865;
                if (c825617.f22872 == DynamicScheme$Platform.WATCH) {
                    dM8280 = 30.0d;
                } else {
                    Variant variant5 = c825617.f22866;
                    dM8280 = variant5 == Variant.VIBRANT ? z2 ? C3885.m8280(c82592, 30.0d, 40.0d) : C3885.m8281(c82592, 84.0d, 90.0d) : variant5 == Variant.EXPRESSIVE ? z2 ? 15.0d : C3885.m8281(c82592, 90.0d, 95.0d) : z2 ? 25.0d : 90.0d;
                }
                return Double.valueOf(dM8280);
            case 22:
                C8256 c825618 = (C8256) obj;
                c825618.getClass();
                return c825618.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(4.5d) : C3885.m8283(7.0d);
            case 23:
                ((C8256) obj).getClass();
                C8257 c8257 = DynamicScheme$Platform.Companion;
                return null;
            case 24:
                C8256 c825619 = (C8256) obj;
                c825619.getClass();
                return c825619.f22869;
            case 25:
                C8256 c825620 = (C8256) obj;
                c825620.getClass();
                if (c825620.f22872 != DynamicScheme$Platform.PHONE) {
                    return Double.valueOf(1.0d);
                }
                Variant variant6 = c825620.f22866;
                return Double.valueOf(variant6 == Variant.NEUTRAL ? 2.2d : variant6 == Variant.TONAL_SPOT ? 1.7d : variant6 == Variant.EXPRESSIVE ? c825620.f22869.f22875.m13799() ? c825620.f22865 ? 3.0d : 2.3d : 1.6d : 1.0d);
            case 26:
                C8256 c825621 = (C8256) obj;
                c825621.getClass();
                return c825621.f22872 == DynamicScheme$Platform.PHONE ? c825621.f22865 ? c3811.mo8172() : c3811.mo8173() : c3811.m8158();
            case 27:
                C8256 c825622 = (C8256) obj;
                c825622.getClass();
                return c825622.f22872 == DynamicScheme$Platform.PHONE ? C3885.m8283(3.0d) : C3885.m8283(4.5d);
            case 28:
                C8256 c825623 = (C8256) obj;
                c825623.getClass();
                return c825623.f22862;
            default:
                C8256 c825624 = (C8256) obj;
                c825624.getClass();
                C8259 c82593 = c825624.f22862;
                boolean z3 = c825624.f22865;
                DynamicScheme$Platform dynamicScheme$Platform3 = c825624.f22872;
                DynamicScheme$Platform dynamicScheme$Platform4 = DynamicScheme$Platform.WATCH;
                Variant variant7 = c825624.f22866;
                if (dynamicScheme$Platform3 == dynamicScheme$Platform4) {
                    dM8281 = variant7 == Variant.TONAL_SPOT ? C3885.m8281(c82593, 0.0d, 90.0d) : C3885.m8281(c82593, 0.0d, 100.0d);
                } else if (variant7 == Variant.NEUTRAL) {
                    dM8281 = z3 ? C3885.m8281(c82593, 0.0d, 93.0d) : C3885.m8281(c82593, 0.0d, 96.0d);
                } else {
                    if (variant7 == Variant.TONAL_SPOT) {
                        dM8281 = C3885.m8281(c82593, 0.0d, z3 ? 93 : 100);
                    } else if (variant7 == Variant.EXPRESSIVE) {
                        if (c82593.f22875.m13800()) {
                            i = 88;
                        } else if (z3) {
                            i = 93;
                        }
                        dM8281 = C3885.m8281(c82593, 75.0d, i);
                    } else {
                        dM8281 = z3 ? C3885.m8281(c82593, 0.0d, 93.0d) : C3885.m8281(c82593, 72.0d, 100.0d);
                    }
                }
                return Double.valueOf(dM8281);
        }
    }
}
