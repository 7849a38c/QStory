package p020;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import p005.C6098;
import p015.C6219;
import p015.C6221;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6245 extends AbstractC6248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f17206;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ C6249 f17207;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6245(C6249 c6249, C6219 c6219, long j) {
        super(c6249, c6219);
        c6219.getClass();
        this.f17207 = c6249;
        this.f17206 = j;
        if (j == 0) {
            m11726(C6221.f17130);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM11708;
        if (this.f17216) {
            return;
        }
        if (this.f17206 != 0) {
            TimeZone timeZone = AbstractC6235.f17189;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zM11708 = AbstractC6235.m11708(this, 100);
            } catch (IOException unused) {
                zM11708 = false;
            }
            if (!zM11708) {
                this.f17207.f17222.mo11602();
                m11726(C6249.f17218);
            }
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
        long j2 = this.f17206;
        if (j2 == 0) {
            return -1L;
        }
        long jMo10875 = super.mo10875(c6098, Math.min(j2, 8192L));
        if (jMo10875 == -1) {
            this.f17207.f17222.mo11602();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m11726(C6249.f17218);
            throw protocolException;
        }
        long j3 = this.f17206 - jMo10875;
        this.f17206 = j3;
        if (j3 == 0) {
            m11726(C6221.f17130);
        }
        return jMo10875;
    }
}
