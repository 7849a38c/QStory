package com.materialkolor.dynamiccolor;

import com.materialkolor.scheme.DynamicScheme$Platform;
import p052.InterfaceC6554;
import p265.C8256;

/* JADX INFO: renamed from: com.materialkolor.dynamiccolor.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3812 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C3811 f12000;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12001;

    public /* synthetic */ C3812(C3811 c3811, int i) {
        this.f12001 = i;
        this.f12000 = c3811;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f12001;
        C3811 c3811 = this.f12000;
        C8256 c8256 = (C8256) obj;
        switch (i) {
            case 0:
                c8256.getClass();
                return c3811.mo8176();
            case 1:
                c8256.getClass();
                return Double.valueOf(c3811.mo8156().m8149(new C8256(c8256.f22867, c8256.f22866, false, c8256.f22864, c8256.f22863, c8256.f22862, c8256.f22869, c8256.f22868, c8256.f22872, c8256.f22870, c8256.f22873)));
            case 2:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.PHONE) {
                    return c8256.f22865 ? c3811.mo8172() : c3811.mo8173();
                }
                return null;
            case 3:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.PHONE) {
                    return c8256.f22865 ? c3811.mo8172() : c3811.mo8173();
                }
                return null;
            case 4:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.WATCH) {
                    return new C3794(c3811.mo8180(), c3811.m8161(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair$DeltaConstraint.FARTHER, 16);
                }
                return null;
            case 5:
                c8256.getClass();
                return c8256.f22872 == DynamicScheme$Platform.PHONE ? c8256.f22865 ? c3811.mo8172() : c3811.mo8173() : c3811.m8158();
            case 6:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.PHONE) {
                    return c8256.f22865 ? c3811.mo8172() : c3811.mo8173();
                }
                return null;
            case 7:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.WATCH) {
                    return new C3794(c3811.mo8170(), c3811.m8160(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair$DeltaConstraint.FARTHER, 16);
                }
                return null;
            case 8:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.PHONE) {
                    return c8256.f22865 ? c3811.mo8172() : c3811.mo8173();
                }
                return null;
            case 9:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.WATCH) {
                    return new C3794(c3811.mo8156(), c3811.m8150(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair$DeltaConstraint.FARTHER, 16);
                }
                return null;
            default:
                c8256.getClass();
                if (c8256.f22872 == DynamicScheme$Platform.PHONE) {
                    return new C3794(c3811.mo8170(), c3811.mo8171(), 5.0d, TonePolarity.RELATIVE_LIGHTER, false, ToneDeltaPair$DeltaConstraint.FARTHER, 16);
                }
                return null;
        }
    }
}
