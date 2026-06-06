package p056;

import java.util.List;
import kotlin.InterfaceC5183;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7102;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6813 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6813 f18260;

    static {
        C6813 c6813 = new C6813();
        f18260 = c6813;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.ModelPreferences", c6813, 4);
        c7125.m12383("hints", false);
        c7125.m12383("costPriority", false);
        c7125.m12383("speedPriority", false);
        c7125.m12383("intelligencePriority", false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC7180 interfaceC7180M14353 = C8672.m14353((InterfaceC7180) C6806.f18252[0].getValue());
        C7102 c7102 = C7102.f19037;
        return new InterfaceC7180[]{interfaceC7180M14353, C8672.m14353(c7102), C8672.m14353(c7102), C8672.m14353(c7102)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6806.f18252;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        List list = null;
        Double d = null;
        Double d2 = null;
        Double d3 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                list = (List) interfaceC7185Mo6876.mo6875(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), list);
                i |= 1;
            } else if (iMo10672 == 1) {
                d = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7102.f19037, d);
                i |= 2;
            } else if (iMo10672 == 2) {
                d2 = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7102.f19037, d2);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                d3 = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C7102.f19037, d3);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6806(i, list, d, d2, d3);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6806 c6806 = (C6806) obj;
        c6806.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 0, (InterfaceC7180) C6806.f18252[0].getValue(), c6806.f18256);
        C7102 c7102 = C7102.f19037;
        interfaceC7184Mo6800.mo6807(interfaceC7187, 1, c7102, c6806.f18255);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 2, c7102, c6806.f18254);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 3, c7102, c6806.f18253);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
