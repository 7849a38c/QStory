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

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9037 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9037 f25337;

    static {
        C9037 c9037 = new C9037();
        f25337 = c9037;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540641301884325555L), c9037, 1);
        c7125.m12383(AbstractC3056.m6668(-3540638862342901427L), false);
        c7125.m12382(new C9038());
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C9030.f25328};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        C9049 c9049 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else {
                if (iMo10672 != 0) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c9049 = (C9049) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, C9030.f25328, c9049);
                i = 1;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9042(i, c9049);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9042 c9042 = (C9042) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9042.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, C9030.f25328, c9042.f25339);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
