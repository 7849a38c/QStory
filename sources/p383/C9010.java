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

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9010 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9010 f25308;

    static {
        C9010 c9010 = new C9010();
        f25308 = c9010;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540646438665211571L), c9010, 5);
        AbstractC9029.m14587(-3540639845890412211L, c7125, true, 1);
        AbstractC9029.m14587(-3540646687773314739L, c7125, true, 2);
        AbstractC9029.m14587(-3540491828432490163L, c7125, true, 5);
        AbstractC9029.m14587(-3540482912080383667L, c7125, true, 6);
        AbstractC9029.m14587(-3540494194959470259L, c7125, true, 20);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7131 c7131 = C7131.f19093;
        C7068 c7068 = C7068.f18980;
        return new InterfaceC7180[]{c7131, c7131, c7068, c7068, C7079.f19001};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        int i = 0;
        int iMo6872 = 0;
        String strMo6878 = null;
        String strMo68782 = null;
        long jMo6886 = 0;
        long jMo68862 = 0;
        boolean z = true;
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
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 2);
                i |= 4;
            } else if (iMo10672 == 3) {
                jMo68862 = interfaceC7185Mo6876.mo6886(interfaceC7187, 3);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 4);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9008(i, strMo6878, strMo68782, jMo6886, jMo68862, iMo6872);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9008 c9008 = (C9008) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9008.getClass();
        int i = c9008.f25303;
        long j = c9008.f25304;
        long j2 = c9008.f25305;
        String str = c9008.f25306;
        String str2 = c9008.f25307;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str2, AbstractC3056.m6668(-3540498958078201523L))) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, AbstractC3056.m6668(-3540498958078201523L))) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 1, str);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j2 != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 2, j2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 3, j);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(4, i, interfaceC7187);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
