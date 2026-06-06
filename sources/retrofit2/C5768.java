package retrofit2;

import p005.InterfaceC6116;
import p015.AbstractC6198;
import p015.C6214;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5768 extends AbstractC6198 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final long f15837;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6214 f15838;

    public C5768(C6214 c6214, long j) {
        this.f15838 = c6214;
        this.f15837 = j;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6214 mo11107() {
        return this.f15838;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long mo11108() {
        return this.f15837;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC6116 mo11109() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
