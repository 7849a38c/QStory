package p383;

import com.bumptech.glide.AbstractC3056;
import p035.C6335;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9030 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9030 f25328;

    static {
        C9030 c9030 = new C9030();
        f25328 = c9030;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540642981216538291L), c9030, 3);
        AbstractC9029.m14587(-3540643402123333299L, c7125, false, 1);
        AbstractC9029.m14587(-3540643350583725747L, c7125, false, 2);
        AbstractC9029.m14587(-3540643268979347123L, c7125, true, 3);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C9046.f25341, C9055.f25361, C8672.m14353(C9028.f25327)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        C9051 c9051 = null;
        C9047 c9047 = null;
        C9054 c9054 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                c9051 = (C9051) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, C9046.f25341, c9051);
                i |= 1;
            } else if (iMo10672 == 1) {
                c9047 = (C9047) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C9055.f25361, c9047);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c9054 = (C9054) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C9028.f25327, c9054);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9049(i, c9051, c9047, c9054);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9049 c9049 = (C9049) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9049.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        C9046 c9046 = C9046.f25341;
        C9051 c9051 = c9049.f25349;
        C9054 c9054 = c9049.f25347;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, c9046, c9051);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C9055.f25361, c9049.f25348);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c9054 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C9028.f25327, c9054);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
