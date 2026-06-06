package p383;

import com.bumptech.glide.AbstractC3056;
import p035.C6335;
import p087.C7079;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9021 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9021 f25316;

    static {
        C9021 c9021 = new C9021();
        f25316 = c9021;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540426231396978355L), c9021, 3);
        c7125.m12383(AbstractC3056.m6668(-3540639884545117875L), false);
        c7125.m12383(AbstractC3056.m6668(-3540639845890412211L), false);
        c7125.m12383(AbstractC3056.m6668(-3540494194959470259L), false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{c7131, c7131, C7079.f19001};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        int iMo6872 = 0;
        String strMo6878 = null;
        String strMo68782 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo68782 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 2);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9019(i, iMo6872, strMo6878, strMo68782);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9019 c9019 = (C9019) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9019.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, c9019.f25315);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 1, c9019.f25314);
        interfaceC7184Mo6800.mo6805(2, c9019.f25313, interfaceC7187);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
