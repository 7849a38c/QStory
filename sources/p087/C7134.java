package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7134 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7134 f19094 = new C7134(C7130.f19091);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7135 c7135 = (C7135) obj;
        c7135.getClass();
        short sMo6870 = interfaceC7185.mo6870(this.f19068, i);
        c7135.mo12369(c7135.mo12368() + 1);
        short[] sArr = c7135.f19096;
        int i2 = c7135.f19095;
        c7135.f19095 = i2 + 1;
        sArr[i2] = sMo6870;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        C7135 c7135 = new C7135();
        c7135.f19096 = sArr;
        c7135.f19095 = sArr.length;
        c7135.mo12369(10);
        return c7135;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        short[] sArr = (short[]) obj;
        interfaceC7184.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6802(this.f19068, i2, sArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new short[0];
    }
}
