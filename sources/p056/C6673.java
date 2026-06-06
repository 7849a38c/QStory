package p056;

import kotlin.InterfaceC5183;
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
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲苏世兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6673 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6673 f18083;

    static {
        C6673 c6673 = new C6673();
        f18083 = c6673;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.JSONRPCResponse", c6673, 4);
        c7125.m12383("id", false);
        c7125.m12383("jsonrpc", true);
        c7125.m12383("result", true);
        c7125.m12383("error", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C6675.f18089[0].getValue(), C7131.f19093, C8672.m14353(C6789.f18237), C8672.m14353(C6672.f18082)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6675.f18089;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        InterfaceC6832 interfaceC6832 = null;
        String strMo6878 = null;
        InterfaceC6792 interfaceC6792 = null;
        C6670 c6670 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                interfaceC6832 = (InterfaceC6832) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), interfaceC6832);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                interfaceC6792 = (InterfaceC6792) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C6789.f18237, interfaceC6792);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c6670 = (C6670) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C6672.f18082, c6670);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6675(i, interfaceC6832, strMo6878, interfaceC6792, c6670);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6675 c6675 = (C6675) obj;
        c6675.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC7180 interfaceC7180 = (InterfaceC7180) C6675.f18089[0].getValue();
        InterfaceC6832 interfaceC6832 = c6675.f18093;
        C6670 c6670 = c6675.f18090;
        InterfaceC6792 interfaceC6792 = c6675.f18091;
        String str = c6675.f18092;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, interfaceC7180, interfaceC6832);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, "2.0")) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 1, str);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6792 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C6789.f18237, interfaceC6792);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c6670 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C6672.f18082, c6670);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
