package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.C7068;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9046 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9046 f25341;

    static {
        C9046 c9046 = new C9046();
        f25341 = c9046;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540651382172569267L), c9046, 5);
        AbstractC9029.m14587(-3540642667683925683L, c7125, true, 1);
        AbstractC9029.m14587(-3540645760060378803L, c7125, true, 2);
        AbstractC9029.m14587(-3540651201783942835L, c7125, true, 5);
        AbstractC9029.m14587(-3540646687773314739L, c7125, true, 6);
        AbstractC9029.m14587(-3540651687115247283L, c7125, true, 8);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC7180 interfaceC7180M14353 = C8672.m14353(C9044.f25340);
        C7068 c7068 = C7068.f18980;
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{c7068, c7131, c7068, c7131, interfaceC7180M14353};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        int i = 0;
        long jMo6886 = 0;
        long jMo68862 = 0;
        String strMo6878 = null;
        String strMo68782 = null;
        C9050 c9050 = null;
        boolean z = true;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                jMo68862 = interfaceC7185Mo6876.mo6886(interfaceC7187, 2);
                i |= 4;
            } else if (iMo10672 == 3) {
                strMo68782 = interfaceC7185Mo6876.mo6878(interfaceC7187, 3);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                c9050 = (C9050) interfaceC7185Mo6876.mo6875(interfaceC7187, 4, C9044.f25340, c9050);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9051(i, jMo6886, strMo6878, jMo68862, strMo68782, c9050);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9051 c9051 = (C9051) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9051.getClass();
        C9050 c9050 = c9051.f25353;
        String str = c9051.f25354;
        long j = c9051.f25355;
        String str2 = c9051.f25356;
        long j2 = c9051.f25357;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j2 != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 0, j2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str2, AbstractC3056.m6668(-3540498958078201523L))) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 1, str2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || j != 0) {
            interfaceC7184Mo6800.mo6796(interfaceC7187, 2, j);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(str, AbstractC3056.m6668(-3540498958078201523L))) {
            interfaceC7184Mo6800.mo6814(interfaceC7187, 3, str);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c9050 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 4, C9044.f25340, c9050);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
