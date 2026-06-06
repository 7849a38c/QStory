package p390;

import java.util.List;
import kotlin.InterfaceC5183;
import p035.C6335;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲世子兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9106 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9106 f25475;

    static {
        C9106 c9106 = new C9106();
        f25475 = c9106;
        C7125 c7125 = new C7125("top.sacz.xphelper.dexkit.cache.DexKitCacheJson.MethodInfo", c9106, 4);
        c7125.m12383("DeclareClass", false);
        c7125.m12383("MethodName", false);
        c7125.m12383("Params", false);
        c7125.m12383("ReturnType", false);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC5183[] interfaceC5183Arr = C9104.f25470;
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{c7131, c7131, interfaceC5183Arr[2].getValue(), c7131};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C9104.f25470;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        String strMo6878 = null;
        String strMo68782 = null;
        List list = null;
        String strMo68783 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo68782 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                list = (List) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), list);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                strMo68783 = interfaceC7185Mo6876.mo6878(interfaceC7187, 3);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9104(i, strMo6878, strMo68782, list, strMo68783);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9104 c9104 = (C9104) obj;
        c9104.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C9104.f25470;
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, c9104.f25474);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 1, c9104.f25473);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), c9104.f25472);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 3, c9104.f25471);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
