package p087;

import p090.InterfaceC7184;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7067 extends AbstractC7122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7067 f18978 = new C7067(C7068.f18980);

    @Override // p087.AbstractC7110, p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        C7071 c7071 = (C7071) obj;
        c7071.getClass();
        long jMo6886 = interfaceC7185.mo6886(this.f19068, i);
        c7071.mo12369(c7071.mo12368() + 1);
        long[] jArr = c7071.f18986;
        int i2 = c7071.f18985;
        c7071.f18985 = i2 + 1;
        jArr[i2] = jMo6886;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int mo12364(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Object mo12365(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        C7071 c7071 = new C7071();
        c7071.f18986 = jArr;
        c7071.f18985 = jArr.length;
        c7071.mo12369(10);
        return c7071;
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i) {
        long[] jArr = (long[]) obj;
        interfaceC7184.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7184.mo6796(this.f19068, i2, jArr[i2]);
        }
    }

    @Override // p087.AbstractC7122
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Object mo12367() {
        return new long[0];
    }
}
