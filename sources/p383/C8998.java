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

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8998 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8998 f25291;

    static {
        C8998 c8998 = new C8998();
        f25291 = c8998;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540648938336177843L), c8998, 2);
        AbstractC9029.m14587(-3540649208919117491L, c7125, true, 1);
        AbstractC9029.m14587(-3540649174559379123L, c7125, true, 16);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C8672.m14353(C8996.f25290), C8672.m14353(C9000.f25292)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        C9052 c9052 = null;
        C8995 c8995 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                c9052 = (C9052) interfaceC7185Mo6876.mo6875(interfaceC7187, 0, C8996.f25290, c9052);
                i |= 1;
            } else {
                if (iMo10672 != 1) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c8995 = (C8995) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C9000.f25292, c8995);
                i |= 2;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9056(i, c9052, c8995);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9056 c9056 = (C9056) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9056.getClass();
        C8995 c8995 = c9056.f25362;
        C9052 c9052 = c9056.f25363;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c9052 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 0, C8996.f25290, c9052);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c8995 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C9000.f25292, c8995);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
