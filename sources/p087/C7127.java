package p087;

import kotlin.Triple;
import kotlin.collections.AbstractC4346;
import kotlin.text.AbstractC5143;
import kotlinx.serialization.SerializationException;
import p007.AbstractC6133;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.C7186;
import p091.C7191;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7127 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7186 f19083;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC7180 f19084;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7180 f19085;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7180 f19086;

    public C7127(InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802, InterfaceC7180 interfaceC71803) {
        C7186 c7186;
        interfaceC7180.getClass();
        interfaceC71802.getClass();
        interfaceC71803.getClass();
        this.f19086 = interfaceC7180;
        this.f19085 = interfaceC71802;
        this.f19084 = interfaceC71803;
        InterfaceC7187[] interfaceC7187Arr = new InterfaceC7187[0];
        C6048 c6048 = new C6048(this, 3);
        if (AbstractC5143.m10164("kotlin.Triple")) {
            C5880.m11230("Blank serial names are prohibited");
            c7186 = null;
        } else {
            C7191 c7191 = new C7191("kotlin.Triple");
            c6048.invoke(c7191);
            c7186 = new C7186("kotlin.Triple", C7194.f19212, c7191.f19205.size(), AbstractC4346.m8850(interfaceC7187Arr), c7191);
        }
        this.f19083 = c7186;
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        C7186 c7186 = this.f19083;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(c7186);
        interfaceC7185Mo6876.getClass();
        Object obj = AbstractC7140.f19106;
        Object objMo6874 = obj;
        Object objMo68742 = objMo6874;
        Object objMo68743 = objMo68742;
        while (true) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(c7186);
            if (iMo10672 == -1) {
                interfaceC7185Mo6876.mo6877(c7186);
                if (objMo6874 == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objMo68742 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objMo68743 != obj) {
                    return new Triple(objMo6874, objMo68742, objMo68743);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iMo10672 == 0) {
                objMo6874 = interfaceC7185Mo6876.mo6874(c7186, 0, this.f19086, null);
            } else if (iMo10672 == 1) {
                objMo68742 = interfaceC7185Mo6876.mo6874(c7186, 1, this.f19085, null);
            } else {
                if (iMo10672 != 2) {
                    throw new SerializationException(AbstractC6133.m11556(iMo10672, "Unexpected index "));
                }
                objMo68743 = interfaceC7185Mo6876.mo6874(c7186, 2, this.f19084, null);
            }
        }
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return this.f19083;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        Triple triple = (Triple) obj;
        triple.getClass();
        C7186 c7186 = this.f19083;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(c7186);
        interfaceC7184Mo6800.mo6791(c7186, 0, this.f19086, triple.getFirst());
        interfaceC7184Mo6800.mo6791(c7186, 1, this.f19085, triple.getSecond());
        interfaceC7184Mo6800.mo6791(c7186, 2, this.f19084, triple.getThird());
        interfaceC7184Mo6800.mo6801(c7186);
    }
}
