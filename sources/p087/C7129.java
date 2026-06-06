package p087;

import kotlin.C5176;
import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7129 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7129 f19089 = new C7129(C7128.f19088);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7126 c7126 = (C7126) obj;
        c7126.getClass();
        byte bMo6887 = interfaceC7185.mo6863(this.f19068, i).mo6887();
        c7126.mo12369(c7126.mo12368() + 1);
        byte[] bArr = c7126.f19082;
        int i2 = c7126.f19081;
        c7126.f19081 = i2 + 1;
        bArr[i2] = bMo6887;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        return ((C5176) obj).f14740.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        byte[] bArr = ((C5176) obj).f14740;
        C7126 c7126 = new C7126();
        c7126.f19082 = bArr;
        c7126.f19081 = bArr.length;
        c7126.mo12369(10);
        return c7126;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        byte[] bArr = ((C5176) obj).f14740;
        interfaceC7184.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6809(this.f19068, i2).mo6810(bArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new C5176(new byte[0]);
    }
}
