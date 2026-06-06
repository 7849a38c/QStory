package p022;

import java.io.InterruptedIOException;
import java.util.TimeZone;
import p005.C6096;
import p005.C6098;
import p005.InterfaceC6109;
import p017.AbstractC6235;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6268 implements InterfaceC6109 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ C6272 f17276;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6098 f17277 = new C6098();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f17278;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final boolean f17279;

    public C6268(C6272 c6272, boolean z) {
        this.f17276 = c6272;
        this.f17279 = z;
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C6272 c6272 = this.f17276;
        TimeZone timeZone = AbstractC6235.f17189;
        synchronized (c6272) {
            if (this.f17278) {
                return;
            }
            boolean z = c6272.m11775() == null;
            C6272 c62722 = this.f17276;
            if (!c62722.f17297.f17279) {
                if (this.f17277.f16656 > 0) {
                    while (this.f17277.f16656 > 0) {
                        m11759(true);
                    }
                } else if (z) {
                    c62722.f17300.m11785(c62722.f17302, true, null, 0L);
                }
            }
            C6272 c62723 = this.f17276;
            synchronized (c62723) {
                this.f17278 = true;
                c62723.notifyAll();
            }
            this.f17276.f17300.flush();
            this.f17276.m11773();
        }
    }

    @Override // p005.InterfaceC6109, java.io.Flushable
    public final void flush() {
        C6272 c6272 = this.f17276;
        TimeZone timeZone = AbstractC6235.f17189;
        synchronized (c6272) {
            c6272.m11772();
        }
        while (this.f17277.f16656 > 0) {
            m11759(false);
            this.f17276.f17300.flush();
        }
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) {
        TimeZone timeZone = AbstractC6235.f17189;
        C6098 c60982 = this.f17277;
        c60982.mo10876(c6098, j);
        while (c60982.f16656 >= 16384) {
            m11759(false);
        }
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10877() {
        return this.f17276.f17292;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11759(boolean z) {
        long jMin;
        boolean z2;
        C6272 c6272 = this.f17276;
        synchronized (c6272) {
            c6272.f17292.m11501();
            while (c6272.f17295 >= c6272.f17294 && !this.f17279 && !this.f17278 && c6272.m11775() == null) {
                try {
                    try {
                        c6272.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    c6272.f17292.m11768();
                    throw th;
                }
            }
            c6272.f17292.m11768();
            c6272.m11772();
            jMin = Math.min(c6272.f17294 - c6272.f17295, this.f17277.f16656);
            c6272.f17295 += jMin;
            z2 = z && jMin == this.f17277.f16656;
        }
        this.f17276.f17292.m11501();
        try {
            C6272 c62722 = this.f17276;
            c62722.f17300.m11785(c62722.f17302, z2, this.f17277, jMin);
        } finally {
            this.f17276.f17292.m11768();
        }
    }
}
