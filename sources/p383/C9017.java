package p383;

import com.bumptech.glide.AbstractC3056;
import p035.C6335;
import p087.C7068;
import p087.C7079;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9017 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9017 f25312;

    static {
        C9017 c9017 = new C9017();
        f25312 = c9017;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540646799442464435L), c9017, 3);
        AbstractC9029.m14587(-3540645412168027827L, c7125, true, 4);
        AbstractC9029.m14587(-3540646477319917235L, c7125, false, 11);
        AbstractC9029.m14587(-3540494194959470259L, c7125, true, 37);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7068.f18980, C9015.f25311, C7079.f19001};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        int i = 0;
        int iMo6872 = 0;
        long jMo6886 = 0;
        C9006 c9006 = null;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                c9006 = (C9006) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C9015.f25311, c9006);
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
        return new C9005(i, jMo6886, c9006, iMo6872);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9005 c9005 = (C9005) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9005.getClass();
        long j = c9005.f25299;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 0, j);
        }
        C9015 c9015 = C9015.f25311;
        C9006 c9006 = c9005.f25298;
        int i = c9005.f25297;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, c9015, c9006);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(2, i, interfaceC7187);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
