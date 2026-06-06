package p347;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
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

/* JADX INFO: renamed from: 飘花落叶言苏哲子世楪兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8852 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8852 f24963;

    static {
        C8852 c8852 = new C8852();
        f24963 = c8852;
        C7125 c7125 = new C7125(AbstractC3056.m6668(-3540780677868048051L), c8852, 5);
        c7125.m12383(AbstractC3056.m6668(-3540781030055366323L), true);
        int i = 0;
        c7125.m12382(new C8853(1, i));
        c7125.m12383(AbstractC3056.m6668(-3540780995695627955L), true);
        c7125.m12382(new C8853(2, i));
        c7125.m12383(AbstractC3056.m6668(-3540486378118991539L), true);
        c7125.m12382(new C8853(3, i));
        c7125.m12383(AbstractC3056.m6668(-3540780944156020403L), true);
        c7125.m12382(new C8853(4, i));
        c7125.m12383(AbstractC3056.m6668(-3540781446667194035L), true);
        c7125.m12382(new C8853(12, i));
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7079 c7079 = C7079.f19001;
        return new InterfaceC7180[]{c7079, c7079, c7079, C7114.f19058, c7079};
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
        int iMo68723 = 0;
        int iMo68724 = 0;
        byte[] bArr = null;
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
                iMo68723 = interfaceC7185Mo6876.mo6872(interfaceC7187, 2);
                i |= 4;
            } else if (iMo10672 == 3) {
                bArr = (byte[]) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C7114.f19058, bArr);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                iMo68724 = interfaceC7185Mo6876.mo6872(interfaceC7187, 4);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C8850(bArr, i, iMo6872, iMo68722, iMo68723, iMo68724);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C8850 c8850 = (C8850) obj;
        AbstractC3056.m6668(-3540425617216655027L);
        AbstractC3056.m6668(-3540425582856916659L);
        c8850.getClass();
        int i = c8850.f24958;
        byte[] bArr = c8850.f24959;
        int i2 = c8850.f24960;
        int i3 = c8850.f24961;
        int i4 = c8850.f24962;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i4 != 0) {
            interfaceC7184Mo6800.mo6805(0, i4, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i3 != 0) {
            interfaceC7184Mo6800.mo6805(1, i3, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i2 != 0) {
            interfaceC7184Mo6800.mo6805(2, i2, interfaceC7187);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(bArr, new byte[0])) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C7114.f19058, bArr);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || i != 0) {
            interfaceC7184Mo6800.mo6805(4, i, interfaceC7187);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }
}
