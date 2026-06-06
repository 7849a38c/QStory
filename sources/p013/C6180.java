package p013;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6180 implements InterfaceC6171 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6172 f16920;

    public C6180(Throwable th) {
        this.f16920 = new C6172(this, th, 2);
    }

    @Override // p013.InterfaceC6171, p021.InterfaceC6251
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // p013.InterfaceC6171
    public final boolean isReady() {
        return false;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final C6172 mo11600() {
        return this.f16920;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final C6172 mo11603() {
        return this.f16920;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6178 mo11604() {
        throw new IllegalStateException("unexpected call");
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC6171 mo11605() {
        throw new IllegalStateException("unexpected retry");
    }
}
