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

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9055 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9055 f25361;

    static {
        C9055 c9055 = new C9055();
        f25361 = c9055;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540650862481526451L), c9055, 5);
        AbstractC9029.m14587(-3540651184604073651L, c7125, true, 1);
        AbstractC9029.m14587(-3540651150244335283L, c7125, true, 2);
        AbstractC9029.m14587(-3540651102999695027L, c7125, true, 3);
        AbstractC9029.m14587(-3540494194959470259L, c7125, true, 5);
        AbstractC9029.m14587(-3540491828432490163L, c7125, true, 6);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7079 c7079 = C7079.f19001;
        return new InterfaceC7180[]{c7079, c7079, c7079, c7079, C7068.f18980};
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
        int iMo68724 = 0;
        long jMo6886 = 0;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                iMo68722 = interfaceC7185Mo6876.mo6872(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                iMo68723 = interfaceC7185Mo6876.mo6872(interfaceC7187, 2);
                i |= 4;
            } else if (iMo10672 == 3) {
                iMo68724 = interfaceC7185Mo6876.mo6872(interfaceC7187, 3);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 4);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9047(i, iMo6872, iMo68722, iMo68723, iMo68724, jMo6886);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9047 c9047 = (C9047) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9047.getClass();
        long j = c9047.f25342;
        int i = c9047.f25343;
        int i2 = c9047.f25344;
        int i3 = c9047.f25345;
        int i4 = c9047.f25346;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i4 != 0) {
            interfaceC7184Mo6800.mo6805(0, i4, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i3 != 0) {
            interfaceC7184Mo6800.mo6805(1, i3, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i2 != 0) {
            interfaceC7184Mo6800.mo6805(2, i2, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(3, i, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 4, j);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
