package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7080 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7080 f19002 = new C7080(C7079.f19001);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7081 c7081 = (C7081) obj;
        c7081.getClass();
        int iMo6872 = interfaceC7185.mo6872(this.f19068, i);
        c7081.mo12369(c7081.mo12368() + 1);
        int[] iArr = c7081.f19004;
        int i2 = c7081.f19003;
        c7081.f19003 = i2 + 1;
        iArr[i2] = iMo6872;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        C7081 c7081 = new C7081();
        c7081.f19004 = iArr;
        c7081.f19003 = iArr.length;
        c7081.mo12369(10);
        return c7081;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        int[] iArr = (int[]) obj;
        interfaceC7184.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6805(i2, iArr[i2], this.f19068);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new int[0];
    }
}
