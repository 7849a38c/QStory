package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.InterfaceC5183;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7079;
import p087.C7102;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世子兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6740 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6740 f18174;

    static {
        C6740 c6740 = new C6740();
        f18174 = c6740;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.ProgressNotification", c6740, 6);
        c7125.m12383("progress", false);
        c7125.m12383("progressToken", false);
        c7125.m12383("_meta", true);
        c7125.m12383("total", false);
        c7125.m12383("message", false);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7079.f19001, C6750.f18186[1].getValue(), C7146.f19116, C8672.m14353(C7102.f19037), C8672.m14353(C7131.f19093), C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6750.f18186;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        int iMo6872 = 0;
        InterfaceC6832 interfaceC6832 = null;
        C7148 c7148 = null;
        Double d = null;
        String str = null;
        InterfaceC6812 interfaceC6812 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                    i |= 1;
                    break;
                case 1:
                    interfaceC6832 = (InterfaceC6832) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), interfaceC6832);
                    i |= 2;
                    break;
                case 2:
                    c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7146.f19116, c7148);
                    i |= 4;
                    break;
                case 3:
                    d = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C7102.f19037, d);
                    i |= 8;
                    break;
                case 4:
                    str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 4, C7131.f19093, str);
                    i |= 16;
                    break;
                case 5:
                    interfaceC6812 = (InterfaceC6812) interfaceC7185Mo6876.mo6874(interfaceC7187, 5, C6788.f18236, interfaceC6812);
                    i |= 32;
                    break;
                default:
                    C6335.m11893(iMo10672);
                    return null;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6750(i, iMo6872, interfaceC6832, c7148, d, str, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6750 c6750 = (C6750) obj;
        c6750.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6750.f18186;
        int i = c6750.f18192;
        InterfaceC6812 interfaceC6812 = c6750.f18187;
        C7148 c7148 = c6750.f18190;
        interfaceC7184Mo6800.mo6805(0, i, interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), c6750.f18191);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C7146.f19116, c7148);
        }
        interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C7102.f19037, c6750.f18189);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 4, C7131.f19093, c6750.f18188);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.NotificationsProgress) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 5, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
