package p005;

import java.io.IOException;
import java.io.InputStream;
import okio.internal.AbstractC5566;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6114 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6096 f16698;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InputStream f16699;

    public C6114(InputStream inputStream, C6096 c6096) {
        this.f16699 = inputStream;
        this.f16698 = c6096;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f16699.close();
    }

    public final String toString() {
        return "source(" + this.f16699 + ')';
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f16698;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        c6098.getClass();
        try {
            this.f16698.mo11456();
            C6104 c6104M11469 = c6098.m11469(1);
            int i = this.f16699.read(c6104M11469.f16678, c6104M11469.f16676, (int) Math.min(8192L, 8192 - c6104M11469.f16676));
            if (i != -1) {
                c6104M11469.f16676 += i;
                long j2 = i;
                c6098.f16656 += j2;
                return j2;
            }
            if (c6104M11469.f16677 != c6104M11469.f16676) {
                return -1L;
            }
            c6098.f16657 = c6104M11469.m11507();
            AbstractC6108.m11512(c6104M11469);
            return -1L;
        } catch (AssertionError e) {
            if (AbstractC5566.m10871(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }
}
