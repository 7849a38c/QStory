package p347;

import com.bumptech.glide.AbstractC3056;
import p035.C6335;
import p087.C7068;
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

/* JADX INFO: renamed from: 飘花落叶言苏哲子世楪兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8849 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8849 f24957;

    static {
        C8849 c8849 = new C8849();
        f24957 = c8849;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540779621306093235L), c8849, 6);
        c7125.m12383(AbstractC3056.m6668(-3540582284738711219L), false);
        int i = 1;
        c7125.m12382(new C8853(2, i));
        c7125.m12383(AbstractC3056.m6668(-3540494194959470259L), false);
        c7125.m12382(new C8853(3, i));
        c7125.m12383(AbstractC3056.m6668(-3540779934838705843L), false);
        c7125.m12382(new C8853(4, i));
        c7125.m12383(AbstractC3056.m6668(-3540433554316218035L), false);
        c7125.m12382(new C8853(5, i));
        c7125.m12383(AbstractC3056.m6668(-3540779900478967475L), false);
        c7125.m12382(new C8853(6, i));
        c7125.m12383(AbstractC3056.m6668(-3540779870414196403L), false);
        c7125.m12382(new C8853(7, i));
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7068 c7068 = C7068.f18980;
        C7079 c7079 = C7079.f19001;
        return new InterfaceC7180[]{c7068, c7068, C7131.f19093, c7079, c7079, c7079};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        int i = 0;
        int iMo6872 = 0;
        int iMo68722 = 0;
        int iMo68723 = 0;
        long jMo6886 = 0;
        long jMo68862 = 0;
        String strMo6878 = null;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    break;
                case 0:
                    jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 0);
                    i |= 1;
                    break;
                case 1:
                    jMo68862 = interfaceC7185Mo6876.mo6886(interfaceC7187, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 2);
                    i |= 4;
                    break;
                case 3:
                    iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 3);
                    i |= 8;
                    break;
                case 4:
                    iMo68722 = interfaceC7185Mo6876.mo6872(interfaceC7187, 4);
                    i |= 16;
                    break;
                case 5:
                    iMo68723 = interfaceC7185Mo6876.mo6872(interfaceC7187, 5);
                    i |= 32;
                    break;
                default:
                    C6335.m11893(iMo10672);
                    return null;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C8854(i, jMo6886, jMo68862, strMo6878, iMo6872, iMo68722, iMo68723);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C8854 c8854 = (C8854) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c8854.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6796(interfaceC7187, 0, c8854.f24971);
        interfaceC7184Mo6800.mo6796(interfaceC7187, 1, c8854.f24970);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 2, c8854.f24969);
        interfaceC7184Mo6800.mo6805(3, c8854.f24968, interfaceC7187);
        interfaceC7184Mo6800.mo6805(4, c8854.f24967, interfaceC7187);
        interfaceC7184Mo6800.mo6805(5, c8854.f24966, interfaceC7187);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
