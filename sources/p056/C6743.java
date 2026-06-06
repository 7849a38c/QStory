package p056;

import p035.C6335;
import p087.AbstractC7140;
import p087.C7079;
import p087.C7102;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世子苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6743 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6743 f18178;

    static {
        C6743 c6743 = new C6743();
        f18178 = c6743;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.Progress", c6743, 3);
        c7125.m12383("progress", false);
        c7125.m12383("total", false);
        c7125.m12383("message", false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7079.f19001, C8672.m14353(C7102.f19037), C8672.m14353(C7131.f19093)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        int iMo6872 = 0;
        Double d = null;
        String str = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                d = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7102.f19037, d);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7131.f19093, str);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6741(i, iMo6872, d, str);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6741 c6741 = (C6741) obj;
        c6741.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6805(0, c6741.f18177, interfaceC7187);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7102.f19037, c6741.f18176);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C7131.f19093, c6741.f18175);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
