package p020;

import java.io.IOException;
import p005.C6098;
import p015.C6221;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6243 extends AbstractC6248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f17202;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17216) {
            return;
        }
        if (!this.f17202) {
            m11726(C6249.f17218);
        }
        this.f17216 = true;
    }

    @Override // p020.AbstractC6248, p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        c6098.getClass();
        if (this.f17216) {
            C5880.m11233("closed");
            return 0L;
        }
        if (this.f17202) {
            return -1L;
        }
        long jMo10875 = super.mo10875(c6098, 8192L);
        if (jMo10875 != -1) {
            return jMo10875;
        }
        this.f17202 = true;
        m11726(C6221.f17130);
        return -1L;
    }
}
