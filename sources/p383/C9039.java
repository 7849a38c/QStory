package p383;

import com.bumptech.glide.AbstractC3056;
import p035.C6335;
import p087.C7079;
import p087.C7114;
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

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9039 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9039 f25338;

    static {
        C9039 c9039 = new C9039();
        f25338 = c9039;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540641649776676531L), c9039, 5);
        c7125.m12383(AbstractC3056.m6668(-3540433554316218035L), true);
        int i = 2;
        c7125.m12382(new C8853(3, i));
        c7125.m12383(AbstractC3056.m6668(-3540639961854529203L), true);
        c7125.m12382(new C8853(4, i));
        c7125.m12383(AbstractC3056.m6668(-3540639948969627315L), true);
        c7125.m12382(new C8853(7, i));
        c7125.m12383(AbstractC3056.m6668(-3540640447185833651L), true);
        c7125.m12382(new C8853(8, i));
        c7125.m12383(AbstractC3056.m6668(-3540644243936923315L), true);
        c7125.m12382(new C8853(9, i));
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7114 c7114 = C7114.f19058;
        InterfaceC7180 interfaceC7180M14353 = C8672.m14353(c7114);
        InterfaceC7180 interfaceC7180M143532 = C8672.m14353(C9032.f25329);
        InterfaceC7180 interfaceC7180M143533 = C8672.m14353(c7114);
        C7079 c7079 = C7079.f19001;
        return new InterfaceC7180[]{c7079, c7079, interfaceC7180M14353, interfaceC7180M143532, interfaceC7180M143533};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC3056.m6668(-3540425539907243699L);
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        int iMo6872 = 0;
        int iMo68722 = 0;
        byte[] bArr = null;
        C9034 c9034 = null;
        byte[] bArr2 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                i |= 1;
            } else if (iMo10672 == 1) {
                iMo68722 = interfaceC7185Mo6876.mo6872(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                bArr = (byte[]) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, C7114.f19058, bArr);
                i |= 4;
            } else if (iMo10672 == 3) {
                c9034 = (C9034) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C9032.f25329, c9034);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                bArr2 = (byte[]) interfaceC7185Mo6876.mo6875(interfaceC7187, 4, C7114.f19058, bArr2);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C9026(i, iMo6872, iMo68722, bArr, c9034, bArr2);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C9026 c9026 = (C9026) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c9026.getClass();
        byte[] bArr = c9026.f25322;
        C9034 c9034 = c9026.f25323;
        byte[] bArr2 = c9026.f25324;
        int i = c9026.f25325;
        int i2 = c9026.f25326;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i2 != 0) {
            interfaceC7184Mo6800.mo6805(0, i2, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(1, i, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || bArr2 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 2, C7114.f19058, bArr2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c9034 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C9032.f25329, c9034);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || bArr != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 4, C7114.f19058, bArr);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
