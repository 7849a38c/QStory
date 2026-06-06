package p056;

import java.util.List;
import kotlin.InterfaceC5183;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7079;
import p087.C7096;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6619 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6619 f18012;

    static {
        C6619 c6619 = new C6619();
        f18012 = c6619;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.CompleteResult.Completion", c6619, 3);
        c7125.m12383("values", false);
        c7125.m12383("total", false);
        c7125.m12383("hasMore", false);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C6629.f18024[0].getValue(), C8672.m14353(C7079.f19001), C8672.m14353(C7096.f19029)};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6629.f18024;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        List list = null;
        Integer num = null;
        Boolean bool = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                list = (List) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), list);
                i |= 1;
            } else if (iMo10672 == 1) {
                num = (Integer) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7079.f19001, num);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                bool = (Boolean) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7096.f19029, bool);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6629(i, list, num, bool);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6629 c6629 = (C6629) obj;
        c6629.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, (InterfaceC7180) C6629.f18024[0].getValue(), c6629.f18027);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7079.f19001, c6629.f18026);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C7096.f19029, c6629.f18025);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
