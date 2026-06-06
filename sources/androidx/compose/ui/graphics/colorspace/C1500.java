package androidx.compose.ui.graphics.colorspace;

import p000.AbstractC6084;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.colorspace.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1500 implements InterfaceC1497 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C1495 f4272;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f4273;

    public /* synthetic */ C1500(C1495 c1495, int i) {
        this.f4273 = i;
        this.f4272 = c1495;
    }

    @Override // androidx.compose.ui.graphics.colorspace.InterfaceC1497
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final double mo852(double d) {
        int i = this.f4273;
        C1495 c1495 = this.f4272;
        switch (i) {
            case 0:
                return AbstractC6084.m11415(c1495.f4256.mo852(d), c1495.f4247, c1495.f4246);
            default:
                return c1495.f4249.mo852(AbstractC6084.m11415(d, c1495.f4247, c1495.f4246));
        }
    }
}
