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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6681 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6681 f18099;

    static {
        C6681 c6681 = new C6681();
        f18099 = c6681;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.CallToolRequest", c6681, 4);
        c7125.m12383("name", false);
        c7125.m12383("arguments", true);
        c7125.m12383("_meta", true);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7146 c7146 = C7146.f19116;
        return new InterfaceC7180[]{C7131.f19093, c7146, c7146, C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        C7148 c7148 = null;
        C7148 c71482 = null;
        InterfaceC6812 interfaceC6812 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C7146.f19116, c7148);
                i |= 2;
            } else if (iMo10672 == 2) {
                c71482 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7146.f19116, c71482);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                interfaceC6812 = (InterfaceC6812) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C6788.f18236, interfaceC6812);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6679(i, strMo6878, c7148, c71482, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6679 c6679 = (C6679) obj;
        c6679.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        String str = c6679.f18098;
        InterfaceC6812 interfaceC6812 = c6679.f18095;
        C7148 c7148 = c6679.f18096;
        C7148 c71482 = c6679.f18097;
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c71482, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C7146.f19116, c71482);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.ToolsCall) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
