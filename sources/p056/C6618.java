package p056;

import io.modelcontextprotocol.kotlin.sdk.Role;
import kotlin.InterfaceC5183;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p088.C7146;
import p088.C7148;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6618 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6618 f18011;

    static {
        C6618 c6618 = new C6618();
        f18011 = c6618;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.CreateMessageResult", c6618, 5);
        c7125.m12383("model", false);
        c7125.m12383("stopReason", true);
        c7125.m12383("role", false);
        c7125.m12383("content", false);
        c7125.m12383("_meta", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7131.f19093, C8672.m14353(C6577.f17960), C6613.f17993[2].getValue(), C6842.f18288, C7146.f19116};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6613.f17993;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        InterfaceC6578 interfaceC6578 = null;
        Role role = null;
        InterfaceC6728 interfaceC6728 = null;
        C7148 c7148 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                interfaceC6578 = (InterfaceC6578) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C6577.f17960, interfaceC6578);
                i |= 2;
            } else if (iMo10672 == 2) {
                role = (Role) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), role);
                i |= 4;
            } else if (iMo10672 == 3) {
                interfaceC6728 = (InterfaceC6728) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C6842.f18288, interfaceC6728);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 4, C7146.f19116, c7148);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6613(i, strMo6878, interfaceC6578, role, interfaceC6728, c7148);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6613 c6613 = (C6613) obj;
        c6613.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6613.f17993;
        String str = c6613.f17998;
        C7148 c7148 = c6613.f17994;
        InterfaceC6578 interfaceC6578 = c6613.f17997;
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6578 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C6577.f17960, interfaceC6578);
        }
        interfaceC7184Mo6800.mo6791(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), c6613.f17996);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C6842.f18288, c6613.f17995);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 4, C7146.f19116, c7148);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
