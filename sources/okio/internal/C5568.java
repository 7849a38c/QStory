package okio.internal;

import androidx.compose.animation.core.C0325;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import p005.AbstractC6108;
import p005.C6096;
import p005.C6098;
import p005.C6104;
import p005.InterfaceC6107;

/* JADX INFO: renamed from: okio.internal.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5568 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C5567 f15346;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C0325 f15347;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InputStream f15348;

    public C5568(C0325 c0325) {
        this.f15347 = c0325;
        Socket socket = (Socket) c0325.f1095;
        this.f15348 = socket.getInputStream();
        this.f15346 = new C5567(socket);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        C0325 c0325 = this.f15347;
        C5567 c5567 = this.f15346;
        c5567.m11501();
        try {
            AtomicInteger atomicInteger = (AtomicInteger) c0325.f1096;
            Socket socket = (Socket) c0325.f1095;
            atomicInteger.getClass();
            while (true) {
                int i2 = atomicInteger.get();
                if ((i2 & 2) != 0) {
                    i = 0;
                    break;
                }
                int i3 = i2 | 2;
                if (atomicInteger.compareAndSet(i2, i3)) {
                    i = i3;
                    break;
                }
            }
            if (i != 0) {
                if (i == 3) {
                    socket.close();
                } else {
                    if (socket.isClosed() || socket.isInputShutdown()) {
                        return;
                    }
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.f15348.close();
                    }
                }
                if (c5567.m11502()) {
                    throw c5567.mo10873(null);
                }
            }
        } catch (IOException e) {
            if (!c5567.m11502()) {
                throw e;
            }
            throw c5567.mo10873(e);
        } finally {
            c5567.m11502();
        }
    }

    public final String toString() {
        return "source(" + ((Socket) this.f15347.f1095) + ')';
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6096 mo10874() {
        return this.f15346;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        c6098.getClass();
        C5567 c5567 = this.f15346;
        c5567.mo11456();
        C6104 c6104M11469 = c6098.m11469(1);
        int iMin = (int) Math.min(8192L, 8192 - c6104M11469.f16676);
        try {
            c5567.m11501();
            try {
                int i = this.f15348.read(c6104M11469.f16678, c6104M11469.f16676, iMin);
                if (c5567.m11502()) {
                    throw c5567.mo10873(null);
                }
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
            } catch (IOException e) {
                if (c5567.m11502()) {
                    throw c5567.mo10873(e);
                }
                throw e;
            } finally {
                c5567.m11502();
            }
        } catch (AssertionError e2) {
            if (AbstractC5566.m10871(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }
}
