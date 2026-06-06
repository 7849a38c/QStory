package p087;

import kotlin.C5181;
import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子哲楪世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7090 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7090 f19018 = new C7090(C7094.f19025);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7091 c7091 = (C7091) obj;
        c7091.getClass();
        int iMo6868 = interfaceC7185.mo6863(this.f19068, i).mo6868();
        c7091.mo12369(c7091.mo12368() + 1);
        int[] iArr = c7091.f19020;
        int i2 = c7091.f19019;
        c7091.f19019 = i2 + 1;
        iArr[i2] = iMo6868;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12364(Object obj) {
        return ((C5181) obj).f14745.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo12365(Object obj) {
        int[] iArr = ((C5181) obj).f14745;
        C7091 c7091 = new C7091();
        c7091.f19020 = iArr;
        c7091.f19019 = iArr.length;
        c7091.mo12369(10);
        return c7091;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        int[] iArr = ((C5181) obj).f14745;
        interfaceC7184.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6809(this.f19068, i2).mo6790(iArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Object mo12367() {
        return new C5181(new int[0]);
    }
}
