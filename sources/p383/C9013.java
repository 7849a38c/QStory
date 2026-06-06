package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.C7068;
import p087.C7079;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9013 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9013 f25310;

    static {
        C9013 c9013 = new C9013();
        f25310 = c9013;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540645571081817779L), c9013, 3);
        AbstractC9029.m14587(-3540494194959470259L, c7125, true, 1);
        AbstractC9029.m14587(-3540491828432490163L, c7125, true, 2);
        AbstractC9029.m14587(-3540645760060378803L, c7125, true, 6);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        return new InterfaceC7180[]{C7079.f19001, C7068.f18980, C7131.f19093};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        int i = 0;
        int iMo6872 = 0;
        long jMo6886 = 0;
        String strMo6878 = null;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 1);
                i |= 2;
            } else {
                if (iMo10672 != 2) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 2);
                i |= 4;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9003(i, iMo6872, jMo6886, strMo6878);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9003 c9003 = (C9003) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9003.getClass();
        String str = c9003.f25294;
        long j = c9003.f25295;
        int i = c9003.f25296;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(0, i, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 1, j);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, AbstractC3056.m6668(-3540498958078201523L))) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 2, str);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
