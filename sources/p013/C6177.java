package p013;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6177 implements InterfaceC6171 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6178 f16899;

    public C6177(C6178 c6178) {
        c6178.getClass();
        this.f16899 = c6178;
    }

    @Override // p013.InterfaceC6171, p021.InterfaceC6251
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // p013.InterfaceC6171
    public final boolean isReady() {
        return true;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final C6172 mo11600() {
        throw new IllegalStateException("already connected");
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final C6172 mo11603() {
        throw new IllegalStateException("already connected");
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6178 mo11604() {
        return this.f16899;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC6171 mo11605() {
        throw new IllegalStateException("unexpected retry");
    }
}
