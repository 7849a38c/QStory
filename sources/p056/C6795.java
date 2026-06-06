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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲苏兰世子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6795 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6795 f18241;

    static {
        C6795 c6795 = new C6795();
        f18241 = c6795;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.ResourceTemplate", c6795, 4);
        c7125.m12383("uriTemplate", false);
        c7125.m12383("name", false);
        c7125.m12383("description", false);
        c7125.m12383("mimeType", false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{c7131, c7131, C8672.m14353(c7131), C8672.m14353(c7131)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        String strMo68782 = null;
        String str = null;
        String str2 = null;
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
            } else if (iMo10672 == 2) {
                str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7131.f19093, str);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                str2 = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C7131.f19093, str2);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6784(strMo6878, strMo68782, str, i, str2);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6784 c6784 = (C6784) obj;
        c6784.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, c6784.f18230);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 1, c6784.f18229);
        C7131 c7131 = C7131.f19093;
        interfaceC7184Mo6800.mo6807(interfaceC7187, 2, c7131, c6784.f18228);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 3, c7131, c6784.f18227);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
