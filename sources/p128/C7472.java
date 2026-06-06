package p128;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7472 extends AbstractC7471 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public AbstractC7479 f20232;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f20233 = 1;

    public C7472(AbstractC7479 abstractC7479) {
        this.f20232 = abstractC7479;
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo12640(AbstractC7479 abstractC7479) {
        switch (this.f20233) {
            case 0:
                this.f20232.mo12647();
                abstractC7479.mo12649(this);
                break;
            default:
                C7463 c7463 = (C7463) this.f20232;
                int i = c7463.f20205 - 1;
                c7463.f20205 = i;
                if (i == 0) {
                    c7463.f20208 = false;
                    c7463.m12686();
                }
                abstractC7479.mo12649(this);
                break;
        }
    }

    @Override // p128.AbstractC7471, p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public void mo12661(AbstractC7479 abstractC7479) {
        switch (this.f20233) {
            case 1:
                C7463 c7463 = (C7463) this.f20232;
                if (!c7463.f20208) {
                    c7463.m12680();
                    c7463.f20208 = true;
                }
                break;
        }
    }

    public /* synthetic */ C7472() {
    }
}
