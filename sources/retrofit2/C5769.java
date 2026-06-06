package retrofit2;

import java.io.IOException;
import p005.C6105;
import p005.InterfaceC6116;
import p015.AbstractC6198;
import p015.C6214;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5769 extends AbstractC6198 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public IOException f15839;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C6105 f15840;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final AbstractC6198 f15841;

    public C5769(AbstractC6198 abstractC6198) {
        this.f15841 = abstractC6198;
        this.f15840 = new C6105(new C5785(this, abstractC6198.mo11109()));
    }

    @Override // p015.AbstractC6198, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15841.close();
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final C6214 mo11107() {
        return this.f15841.mo11107();
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final long mo11108() {
        return this.f15841.mo11108();
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final InterfaceC6116 mo11109() {
        return this.f15840;
    }
}
