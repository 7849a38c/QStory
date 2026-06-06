package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7114 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7114 f19058 = new C7114(C7118.f19063);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7115 c7115 = (C7115) obj;
        c7115.getClass();
        byte bMo6862 = interfaceC7185.mo6862(this.f19068, i);
        c7115.mo12369(c7115.mo12368() + 1);
        byte[] bArr = c7115.f19060;
        int i2 = c7115.f19059;
        c7115.f19059 = i2 + 1;
        bArr[i2] = bMo6862;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        C7115 c7115 = new C7115();
        c7115.f19060 = bArr;
        c7115.f19059 = bArr.length;
        c7115.mo12369(10);
        return c7115;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        interfaceC7184.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6793(this.f19068, i2, bArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new byte[0];
    }
}
