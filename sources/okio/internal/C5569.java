package okio.internal;

import androidx.compose.animation.core.C0325;
import com.bumptech.glide.AbstractC3055;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import p005.AbstractC6108;
import p005.C6096;
import p005.C6098;
import p005.C6104;
import p005.InterfaceC6109;

/* JADX INFO: renamed from: okio.internal.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5569 implements InterfaceC6109 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C5567 f15349;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C0325 f15350;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final OutputStream f15351;

    public C5569(C0325 c0325) {
        this.f15350 = c0325;
        Socket socket = (Socket) c0325.f1095;
        this.f15351 = socket.getOutputStream();
        this.f15349 = new C5567(socket);
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.f15351;
        C0325 c0325 = this.f15350;
        C5567 c5567 = this.f15349;
        c5567.m11501();
        try {
            AtomicInteger atomicInteger = (AtomicInteger) c0325.f1096;
            Socket socket = (Socket) c0325.f1095;
            atomicInteger.getClass();
            while (true) {
                int i2 = atomicInteger.get();
                if ((i2 & 1) != 0) {
                    i = 0;
                    break;
                }
                int i3 = i2 | 1;
                if (atomicInteger.compareAndSet(i2, i3)) {
                    i = i3;
                    break;
                }
            }
            if (i != 0) {
                if (i != 3) {
                    if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    return;
                }
                socket.close();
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

    @Override // p005.InterfaceC6109, java.io.Flushable
    public final void flush() throws IOException {
        C5567 c5567 = this.f15349;
        c5567.m11501();
        try {
            this.f15351.flush();
            if (c5567.m11502()) {
                throw c5567.mo10873(null);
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
        return "sink(" + ((Socket) this.f15350.f1095) + ')';
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void mo10876(C6098 c6098, long j) throws IOException {
        AbstractC3055.m6628(c6098.f16656, 0L, j);
        while (j > 0) {
            C5567 c5567 = this.f15349;
            c5567.mo11456();
            C6104 c6104 = c6098.f16657;
            c6104.getClass();
            int iMin = (int) Math.min(j, c6104.f16676 - c6104.f16677);
            c5567.m11501();
            try {
                try {
                    this.f15351.write(c6104.f16678, c6104.f16677, iMin);
                    if (c5567.m11502()) {
                        throw c5567.mo10873(null);
                    }
                    int i = c6104.f16677 + iMin;
                    c6104.f16677 = i;
                    long j2 = iMin;
                    j -= j2;
                    c6098.f16656 -= j2;
                    if (i == c6104.f16676) {
                        c6098.f16657 = c6104.m11507();
                        AbstractC6108.m11512(c6104);
                    }
                } catch (IOException e) {
                    if (!c5567.m11502()) {
                        throw e;
                    }
                    throw c5567.mo10873(e);
                }
            } catch (Throwable th) {
                c5567.m11502();
                throw th;
            }
        }
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6096 mo10877() {
        return this.f15349;
    }
}
