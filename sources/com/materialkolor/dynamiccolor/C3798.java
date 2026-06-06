package com.materialkolor.dynamiccolor;

import com.materialkolor.scheme.Variant;
import p052.InterfaceC6554;
import p265.C8256;

/* JADX INFO: renamed from: com.materialkolor.dynamiccolor.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3798 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f11960;

    public /* synthetic */ C3798(int i) {
        this.f11960 = i;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f11960;
        double dM8145 = 100.0d;
        C3811 c3811 = C3795.f11957;
        switch (i) {
            case 0:
                C8256 c8256 = (C8256) obj;
                c8256.getClass();
                return Double.valueOf(c8256.f22866 == Variant.MONOCHROME ? 90.0d : 30.0d);
            case 1:
                ((C8256) obj).getClass();
                return c3811.mo8178();
            case 2:
                ((C8256) obj).getClass();
                return c3811.mo8177();
            case 3:
                ((C8256) obj).getClass();
                return new C3802(3.0d, 4.5d, 7.0d, 11.0d);
            case 4:
                C8256 c82562 = (C8256) obj;
                c82562.getClass();
                return c82562.f22862;
            case 5:
                C8256 c82563 = (C8256) obj;
                c82563.getClass();
                return Double.valueOf(c82563.f22865 ? 6.0d : 98.0d);
            case 6:
                C8256 c82564 = (C8256) obj;
                c82564.getClass();
                return Double.valueOf(c82564.f22866 == Variant.MONOCHROME ? 40.0d : 90.0d);
            case 7:
                ((C8256) obj).getClass();
                return new C3802(1.0d, 1.0d, 3.0d, 4.5d);
            case 8:
                C8256 c82565 = (C8256) obj;
                c82565.getClass();
                return c82565.f22864;
            case 9:
                C8256 c82566 = (C8256) obj;
                c82566.getClass();
                boolean z = c82566.f22866 == Variant.MONOCHROME;
                boolean z2 = c82566.f22865;
                if (!z) {
                    dM8145 = z2 ? 80.0d : 40.0d;
                } else if (!z2) {
                    dM8145 = 0.0d;
                }
                return Double.valueOf(dM8145);
            case 10:
                ((C8256) obj).getClass();
                return new C3802(3.0d, 4.5d, 7.0d, 7.0d);
            case 11:
                C8256 c82567 = (C8256) obj;
                c82567.getClass();
                return c82567.f22869;
            case 12:
                C8256 c82568 = (C8256) obj;
                c82568.getClass();
                return Double.valueOf(c82568.f22865 ? 10.0d : 96.0d);
            case 13:
                C8256 c82569 = (C8256) obj;
                c82569.getClass();
                return c82569.f22869;
            case 14:
                C8256 c825610 = (C8256) obj;
                c825610.getClass();
                return c825610.f22868;
            case 15:
                C8256 c825611 = (C8256) obj;
                c825611.getClass();
                return Double.valueOf(c825611.f22865 ? 6.0d : 98.0d);
            case 16:
                C8256 c825612 = (C8256) obj;
                c825612.getClass();
                return c825612.f22864;
            case 17:
                C8256 c825613 = (C8256) obj;
                c825613.getClass();
                return Double.valueOf(c825613.f22866 == Variant.MONOCHROME ? 40.0d : 90.0d);
            case 18:
                ((C8256) obj).getClass();
                return new C3802(1.0d, 1.0d, 3.0d, 4.5d);
            case 19:
                C8256 c825614 = (C8256) obj;
                c825614.getClass();
                return c825614.f22862;
            case 20:
                C8256 c825615 = (C8256) obj;
                c825615.getClass();
                return Double.valueOf(c825615.f22866 == Variant.MONOCHROME ? 90.0d : 30.0d);
            case 21:
                ((C8256) obj).getClass();
                return c3811.mo8154();
            case 22:
                ((C8256) obj).getClass();
                return c3811.mo8155();
            case 23:
                ((C8256) obj).getClass();
                return new C3802(3.0d, 4.5d, 7.0d, 11.0d);
            case 24:
                C8256 c825616 = (C8256) obj;
                c825616.getClass();
                return Double.valueOf(c825616.f22865 ? 30.0d : 90.0d);
            case 25:
                C8256 c825617 = (C8256) obj;
                c825617.getClass();
                return c825617.f22862;
            case 26:
                C8256 c825618 = (C8256) obj;
                c825618.getClass();
                boolean z3 = c825618.f22865;
                if (c825618.f22866 != Variant.MONOCHROME) {
                    dM8145 = !C3816.m8186(c825618) ? z3 ? 90.0d : 30.0d : AbstractC3803.m8145(((Number) c3811.mo8156().f11983.invoke(c825618)).doubleValue(), 4.5d);
                } else if (z3) {
                    dM8145 = 0.0d;
                }
                return Double.valueOf(dM8145);
            case 27:
                ((C8256) obj).getClass();
                return c3811.mo8156();
            case 28:
                ((C8256) obj).getClass();
                return new C3802(3.0d, 4.5d, 7.0d, 11.0d);
            default:
                C8256 c825619 = (C8256) obj;
                c825619.getClass();
                return c825619.f22873;
        }
    }
}
