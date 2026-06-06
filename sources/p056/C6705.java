package p056;

import java.util.List;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6705 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6705 f18133;

    static {
        C6705 c6705 = new C6705();
        f18133 = c6705;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.GetPromptResult", c6705, 3);
        c7125.m12383("description", false);
        c7125.m12383("messages", false);
        c7125.m12383("_meta", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C8672.m14353(C7131.f19093), C6703.f18129[1].getValue(), C7146.f19116};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6703.f18129;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        C7148 c7148 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 0, C7131.f19093, str);
                i |= 1;
            } else if (iMo10672 == 1) {
                list = (List) interfaceC7185Mo6876.mo6874(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7146.f19116, c7148);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6703(i, str, list, c7148);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6703 c6703 = (C6703) obj;
        c6703.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6703.f18129;
        C7131 c7131 = C7131.f19093;
        String str = c6703.f18132;
        C7148 c7148 = c6703.f18130;
        interfaceC7184Mo6800.mo6807(interfaceC7187, 0, c7131, str);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), c6703.f18131);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C7146.f19116, c7148);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
