package p383;

import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.InterfaceC5183;
import p035.C6335;
import p087.C7079;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;
import p347.C8853;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9032 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9032 f25329;

    static {
        C9032 c9032 = new C9032();
        f25329 = c9032;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540644166627511987L), c9032, 4);
        c7125.m12383(AbstractC3056.m6668(-3540642006258962099L), true);
        int i = 2;
        c7125.m12382(new C8853(3, i));
        c7125.m12383(AbstractC3056.m6668(-3540641950424387251L), true);
        c7125.m12382(new C8853(4, i));
        c7125.m12383(AbstractC3056.m6668(-3540641911769681587L), true);
        c7125.m12382(new C8853(5, i));
        c7125.m12383(AbstractC3056.m6668(-3540644484455091891L), true);
        c7125.m12382(new C8853(6, i));
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC5183[] interfaceC5183Arr = C9034.f25331;
        C9035 c9035 = C9035.f25336;
        return new InterfaceC7180[]{C8672.m14353(c9035), C8672.m14353((InterfaceC7180) interfaceC5183Arr[1].getValue()), C8672.m14353(c9035), C7079.f19001};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C9034.f25331;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        int iMo6872 = 0;
        C9033 c9033 = null;
        List list = null;
        C9033 c90332 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                c9033 = (C9033) interfaceC7185Mo6876.mo6875(interfaceC7187, 0, C9035.f25336, c9033);
                i |= 1;
            } else if (iMo10672 == 1) {
                list = (List) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), list);
                i |= 2;
            } else if (iMo10672 == 2) {
                c90332 = (C9033) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C9035.f25336, c90332);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 3);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9034(i, c9033, list, c90332, iMo6872);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9034 c9034 = (C9034) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9034.getClass();
        int i = c9034.f25332;
        C9033 c9033 = c9034.f25333;
        List list = c9034.f25334;
        C9033 c90332 = c9034.f25335;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C9034.f25331;
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c90332 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 0, C9035.f25336, c90332);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || list != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 1, (InterfaceC7180) interfaceC5183Arr[1].getValue(), list);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c9033 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C9035.f25336, c9033);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(3, i, interfaceC7187);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
