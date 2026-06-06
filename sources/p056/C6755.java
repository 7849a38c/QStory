package p056;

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
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰世苏哲子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6755 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6755 f18195;

    static {
        C6755 c6755 = new C6755();
        f18195 = c6755;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.ServerCapabilities", c6755, 6);
        c7125.m12383("experimental", true);
        c7125.m12383("sampling", true);
        c7125.m12383("logging", true);
        c7125.m12383("prompts", true);
        c7125.m12383("resources", true);
        c7125.m12383("tools", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7146 c7146 = C7146.f19116;
        return new InterfaceC7180[]{C8672.m14353(c7146), C8672.m14353(c7146), C8672.m14353(c7146), C8672.m14353(C6752.f18193), C8672.m14353(C6770.f18214), C8672.m14353(C6771.f18215)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        C7148 c7148 = null;
        C7148 c71482 = null;
        C7148 c71483 = null;
        C6774 c6774 = null;
        C6772 c6772 = null;
        C6760 c6760 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    break;
                case 0:
                    c7148 = (C7148) interfaceC7185Mo6876.mo6875(interfaceC7187, 0, C7146.f19116, c7148);
                    i |= 1;
                    break;
                case 1:
                    c71482 = (C7148) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7146.f19116, c71482);
                    i |= 2;
                    break;
                case 2:
                    c71483 = (C7148) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7146.f19116, c71483);
                    i |= 4;
                    break;
                case 3:
                    c6774 = (C6774) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C6752.f18193, c6774);
                    i |= 8;
                    break;
                case 4:
                    c6772 = (C6772) interfaceC7185Mo6876.mo6875(interfaceC7187, 4, C6770.f18214, c6772);
                    i |= 16;
                    break;
                case 5:
                    c6760 = (C6760) interfaceC7185Mo6876.mo6875(interfaceC7187, 5, C6771.f18215, c6760);
                    i |= 32;
                    break;
                default:
                    C6335.m11893(iMo10672);
                    return null;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6757(i, c7148, c71482, c71483, c6774, c6772, c6760);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6757 c6757 = (C6757) obj;
        c6757.getClass();
        C6760 c6760 = c6757.f18199;
        C6772 c6772 = c6757.f18200;
        C6774 c6774 = c6757.f18201;
        C7148 c7148 = c6757.f18202;
        C7148 c71482 = c6757.f18203;
        C7148 c71483 = c6757.f18204;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c71483, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 0, C7146.f19116, c71483);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c71482, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7146.f19116, c71482);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c6774 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C6752.f18193, c6774);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c6772 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 4, C6770.f18214, c6772);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c6760 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 5, C6771.f18215, c6760);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
