package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7108 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7108 f19050 = new C7108(C7112.f19057);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7109 c7109 = (C7109) obj;
        c7109.getClass();
        char cMo6866 = interfaceC7185.mo6866(this.f19068, i);
        c7109.mo12369(c7109.mo12368() + 1);
        char[] cArr = c7109.f19052;
        int i2 = c7109.f19051;
        c7109.f19051 = i2 + 1;
        cArr[i2] = cMo6866;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        C7109 c7109 = new C7109();
        c7109.f19052 = cArr;
        c7109.f19051 = cArr.length;
        c7109.mo12369(10);
        return c7109;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        char[] cArr = (char[]) obj;
        interfaceC7184.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6792(this.f19068, i2, cArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new char[0];
    }
}
