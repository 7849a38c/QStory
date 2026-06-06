package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7103 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7103 f19038 = new C7103(C7102.f19037);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7111 c7111 = (C7111) obj;
        c7111.getClass();
        double dMo6864 = interfaceC7185.mo6864(this.f19068, i);
        c7111.mo12369(c7111.mo12368() + 1);
        double[] dArr = c7111.f19055;
        int i2 = c7111.f19054;
        c7111.f19054 = i2 + 1;
        dArr[i2] = dMo6864;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        C7111 c7111 = new C7111();
        c7111.f19055 = dArr;
        c7111.f19054 = dArr.length;
        c7111.mo12369(10);
        return c7111;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        double[] dArr = (double[]) obj;
        interfaceC7184.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6815(this.f19068, i2, dArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new double[0];
    }
}
