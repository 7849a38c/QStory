package p056;

import kotlin.jvm.internal.AbstractC4394;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6614 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6614 f17999;

    static {
        C6614 c6614 = new C6614();
        f17999 = c6614;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.EmbeddedResource", c6614, 2);
        c7125.m12383("resource", false);
        c7125.m12383("type", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C6775.f18219, C7131.f19093};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        InterfaceC6779 interfaceC6779 = null;
        String strMo6878 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                interfaceC6779 = (InterfaceC6779) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, C6775.f18219, interfaceC6779);
                i |= 1;
            } else {
                if (iMo10672 != 1) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6609(i, interfaceC6779, strMo6878);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6609 c6609 = (C6609) obj;
        c6609.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        C6775 c6775 = C6775.f18219;
        InterfaceC6779 interfaceC6779 = c6609.f17991;
        String str = c6609.f17990;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, c6775, interfaceC6779);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, "resource")) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 1, str);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
