package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6713 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6713 f18150;

    static {
        C6713 c6713 = new C6713();
        f18150 = c6713;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.InitializeRequest", c6713, 5);
        c7125.m12383("protocolVersion", false);
        c7125.m12383("capabilities", false);
        c7125.m12383("clientInfo", false);
        c7125.m12383("_meta", true);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7131.f19093, C6692.f18112, C6715.f18151, C7146.f19116, C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        C6694 c6694 = null;
        C6717 c6717 = null;
        C7148 c7148 = null;
        InterfaceC6812 interfaceC6812 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                c6694 = (C6694) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C6692.f18112, c6694);
                i |= 2;
            } else if (iMo10672 == 2) {
                c6717 = (C6717) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C6715.f18151, c6717);
                i |= 4;
            } else if (iMo10672 == 3) {
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C7146.f19116, c7148);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                interfaceC6812 = (InterfaceC6812) interfaceC7185Mo6876.mo6874(interfaceC7187, 4, C6788.f18236, interfaceC6812);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6710(i, strMo6878, c6694, c6717, c7148, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6710 c6710 = (C6710) obj;
        c6710.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        String str = c6710.f18145;
        InterfaceC6812 interfaceC6812 = c6710.f18141;
        C7148 c7148 = c6710.f18142;
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C6692.f18112, c6710.f18144);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C6715.f18151, c6710.f18143);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.Initialize) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 4, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
