package p056;

import io.modelcontextprotocol.kotlin.sdk.Role;
import kotlin.InterfaceC5183;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰世子苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6754 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6754 f18194;

    static {
        C6754 c6754 = new C6754();
        f18194 = c6754;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.SamplingMessage", c6754, 2);
        c7125.m12383("role", false);
        c7125.m12383("content", false);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C6756.f18196[0].getValue(), C6842.f18288};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6756.f18196;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        Role role = null;
        InterfaceC6728 interfaceC6728 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                role = (Role) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), role);
                i |= 1;
            } else {
                if (iMo10672 != 1) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                interfaceC6728 = (InterfaceC6728) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C6842.f18288, interfaceC6728);
                i |= 2;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6756(i, role, interfaceC6728);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6756 c6756 = (C6756) obj;
        c6756.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, (InterfaceC7180) C6756.f18196[0].getValue(), c6756.f18198);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C6842.f18288, c6756.f18197);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
