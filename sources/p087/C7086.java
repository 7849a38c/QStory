package p087;

import kotlin.C5174;
import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子哲世楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7086 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7086 f19011 = new C7086(C7089.f19017);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7087 c7087 = (C7087) obj;
        c7087.getClass();
        short sMo6885 = interfaceC7185.mo6863(this.f19068, i).mo6885();
        c7087.mo12369(c7087.mo12368() + 1);
        short[] sArr = c7087.f19013;
        int i2 = c7087.f19012;
        c7087.f19012 = i2 + 1;
        sArr[i2] = sMo6885;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        return ((C5174) obj).f14738.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        short[] sArr = ((C5174) obj).f14738;
        C7087 c7087 = new C7087();
        c7087.f19013 = sArr;
        c7087.f19012 = sArr.length;
        c7087.mo12369(10);
        return c7087;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        short[] sArr = ((C5174) obj).f14738;
        interfaceC7184.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6809(this.f19068, i2).mo6812(sArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new C5174(new short[0]);
    }
}
