package p056;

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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏兰世哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6709 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6709 f18140;

    static {
        C6709 c6709 = new C6709();
        f18140 = c6709;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.InitializeResult", c6709, 4);
        c7125.m12383("protocolVersion", true);
        c7125.m12383("capabilities", true);
        c7125.m12383("serverInfo", false);
        c7125.m12383("_meta", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7131.f19093, C6755.f18195, C6715.f18151, C7146.f19116};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        C6757 c6757 = null;
        C6717 c6717 = null;
        C7148 c7148 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                c6757 = (C6757) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C6755.f18195, c6757);
                i |= 2;
            } else if (iMo10672 == 2) {
                c6717 = (C6717) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C6715.f18151, c6717);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C7146.f19116, c7148);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6711(i, strMo6878, c6757, c6717, c7148);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6711 c6711 = (C6711) obj;
        c6711.getClass();
        C6757 c6757 = c6711.f18148;
        String str = c6711.f18149;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, "2024-11-05")) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c6757, new C6757(null, null, null, 63))) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C6755.f18195, c6757);
        }
        C6715 c6715 = C6715.f18151;
        C6717 c6717 = c6711.f18147;
        C7148 c7148 = c6711.f18146;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 2, c6715, c6717);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C7146.f19116, c7148);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
