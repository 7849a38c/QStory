package p017;

import p005.C6096;
import p005.C6098;
import p005.C6105;
import p005.InterfaceC6107;
import p005.InterfaceC6116;
import p015.AbstractC6198;
import p015.C6214;

/* JADX INFO: renamed from: 飘花落叶言世兰楪苏子哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6232 extends AbstractC6198 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final long f17182;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6214 f17183;

    public C6232(C6214 c6214, long j) {
        this.f17183 = c6214;
        this.f17182 = j;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final C6214 mo11107() {
        return this.f17183;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return C6096.f16652;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final long mo11108() {
        return this.f17182;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) {
        c6098.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final InterfaceC6116 mo11109() {
        return new C6105(this);
    }

    @Override // p015.AbstractC6198, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
