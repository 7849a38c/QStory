package p013;

import androidx.compose.animation.core.C0325;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p015.InterfaceC6206;
import p019.AbstractC6238;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC6182 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public volatile AtomicInteger f16921 = new AtomicInteger(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6174 f16922;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6206 f16923;

    public RunnableC6182(C6174 c6174, InterfaceC6206 interfaceC6206) {
        this.f16922 = c6174;
        this.f16923 = interfaceC6206;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0325 c0325;
        String strConcat = "OkHttp ".concat(this.f16922.f16879.f16954.m11675());
        C6174 c6174 = this.f16922;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            c6174.f16874.m11501();
            boolean z = false;
            try {
                try {
                    try {
                        this.f16923.mo973(c6174, c6174.m11620());
                        c0325 = c6174.f16881.f16968;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            AbstractC6238 abstractC6238 = AbstractC6238.f17193;
                            AbstractC6238.f17193.mo11722("Callback failure for ".concat(C6174.m11613(c6174)), 4, e);
                        } else {
                            this.f16923.mo991(c6174, e);
                        }
                        c0325 = c6174.f16881.f16968;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        c6174.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.f16923.mo991(c6174, iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        c0325 = c6174.f16881.f16968;
                    }
                } catch (Throwable th2) {
                    C0325 c03252 = c6174.f16881.f16968;
                    c03252.getClass();
                    C0325.m955(c03252, null, null, this, 3);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            c0325.getClass();
            C0325.m955(c0325, null, null, this, 3);
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
