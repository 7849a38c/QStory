package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7125;
import p087.InterfaceC7075;
import p088.C7146;
import p088.C7148;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6690 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6690 f18111;

    static {
        C6690 c6690 = new C6690();
        f18111 = c6690;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.CompleteRequest", c6690, 4);
        c7125.m12383("ref", false);
        c7125.m12383("argument", false);
        c7125.m12383("_meta", true);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C6839.f18285, C6687.f18105, C7146.f19116, C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        InterfaceC6823 interfaceC6823 = null;
        C6624 c6624 = null;
        C7148 c7148 = null;
        InterfaceC6812 interfaceC6812 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                interfaceC6823 = (InterfaceC6823) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, C6839.f18285, interfaceC6823);
                i |= 1;
            } else if (iMo10672 == 1) {
                c6624 = (C6624) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, C6687.f18105, c6624);
                i |= 2;
            } else if (iMo10672 == 2) {
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7146.f19116, c7148);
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
        return new C6622(i, interfaceC6823, c6624, c7148, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6622 c6622 = (C6622) obj;
        c6622.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        C6839 c6839 = C6839.f18285;
        InterfaceC6823 interfaceC6823 = c6622.f18017;
        InterfaceC6812 interfaceC6812 = c6622.f18014;
        C7148 c7148 = c6622.f18015;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, c6839, interfaceC6823);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, C6687.f18105, c6622.f18016);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.CompletionComplete) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
