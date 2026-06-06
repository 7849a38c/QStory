package p167;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7703 implements InterfaceC7702 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f20913 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f20914 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f20915;

    public C7703(int i) {
        this.f20915 = i;
    }

    @Override // p167.InterfaceC7702
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰 */
    public final boolean mo9054(CharSequence charSequence, int i, int i2, C7694 c7694) {
        int i3 = this.f20915;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.f20913 = i;
        this.f20914 = i2;
        return false;
    }

    @Override // p167.InterfaceC7702
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public final Object mo9053() {
        return this;
    }
}
