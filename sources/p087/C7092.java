package p087;

import kotlin.C5179;
import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子哲楪兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7092 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7092 f19021 = new C7092(C7093.f19023);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7095 c7095 = (C7095) obj;
        c7095.getClass();
        long jMo6869 = interfaceC7185.mo6863(this.f19068, i).mo6869();
        c7095.mo12369(c7095.mo12368() + 1);
        long[] jArr = c7095.f19027;
        int i2 = c7095.f19026;
        c7095.f19026 = i2 + 1;
        jArr[i2] = jMo6869;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        return ((C5179) obj).f14743.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        long[] jArr = ((C5179) obj).f14743;
        C7095 c7095 = new C7095();
        c7095.f19027 = jArr;
        c7095.f19026 = jArr.length;
        c7095.mo12369(10);
        return c7095;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        long[] jArr = ((C5179) obj).f14743;
        interfaceC7184.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6809(this.f19068, i2).mo6817(jArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new C5179(new long[0]);
    }
}
