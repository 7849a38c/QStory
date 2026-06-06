package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7097 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7097 f19030 = new C7097(C7096.f19029);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7098 c7098 = (C7098) obj;
        c7098.getClass();
        boolean zMo6861 = interfaceC7185.mo6861(this.f19068, i);
        c7098.mo12369(c7098.mo12368() + 1);
        boolean[] zArr = c7098.f19032;
        int i2 = c7098.f19031;
        c7098.f19031 = i2 + 1;
        zArr[i2] = zMo6861;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        C7098 c7098 = new C7098();
        c7098.f19032 = zArr;
        c7098.f19031 = zArr.length;
        c7098.mo12369(10);
        return c7098;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        interfaceC7184.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6816(this.f19068, i2, zArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new boolean[0];
    }
}
