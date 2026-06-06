package p056;

import p035.C6335;
import p087.AbstractC7140;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6575 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6575 f17955;

    static {
        C6575 c6575 = new C6575();
        f17955 = c6575;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.Tool", c6575, 3);
        c7125.m12383("name", false);
        c7125.m12383("description", false);
        c7125.m12383("inputSchema", false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{c7131, C8672.m14353(c7131), C6572.f17953};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        String str = null;
        C6567 c6567 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7131.f19093, str);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c6567 = (C6567) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C6572.f17953, c6567);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6570(i, strMo6878, str, c6567);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6570 c6570 = (C6570) obj;
        c6570.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, c6570.f17952);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7131.f19093, c6570.f17951);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C6572.f17953, c6570.f17950);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
