package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7077 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7077 f18997 = new C7077(C7076.f18996);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7078 c7078 = (C7078) obj;
        c7078.getClass();
        float fMo6871 = interfaceC7185.mo6871(this.f19068, i);
        c7078.mo12369(c7078.mo12368() + 1);
        float[] fArr = c7078.f18999;
        int i2 = c7078.f18998;
        c7078.f18998 = i2 + 1;
        fArr[i2] = fMo6871;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        C7078 c7078 = new C7078();
        c7078.f18999 = fArr;
        c7078.f18998 = fArr.length;
        c7078.mo12369(10);
        return c7078;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        float[] fArr = (float[]) obj;
        interfaceC7184.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6803(this.f19068, i2, fArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new float[0];
    }
}
