package p022;

import androidx.appcompat.app.C0061;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p005.InterfaceC6106;
import p005.InterfaceC6107;
import p005.InterfaceC6109;
import p015.C6221;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6272 implements InterfaceC6106 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public IOException f17290;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public ErrorCode f17291;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C6271 f17292;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C6271 f17293;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f17294;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f17295;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final C6267 f17296;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C6268 f17297;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final ArrayDeque f17298;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f17299;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6273 f17300;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C0061 f17301;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f17302;

    public C6272(int i, C6273 c6273, boolean z, boolean z2, C6221 c6221) {
        c6273.getClass();
        this.f17302 = i;
        this.f17300 = c6273;
        this.f17301 = new C0061(i);
        this.f17294 = c6273.f17317.m11747();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f17298 = arrayDeque;
        this.f17296 = new C6267(this, c6273.f17318.m11747(), z2);
        this.f17297 = new C6268(this, z);
        this.f17293 = new C6271(this);
        this.f17292 = new C6271(this);
        if (c6221 == null) {
            if (m11774()) {
                return;
            }
            C5880.m11233("remotely-initiated streams should have headers");
            throw null;
        }
        if (m11774()) {
            C5880.m11233("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(c6221);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11769(ErrorCode errorCode) {
        errorCode.getClass();
        if (m11770(errorCode, null)) {
            this.f17300.m11783(this.f17302, errorCode);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean m11770(ErrorCode errorCode, IOException iOException) {
        TimeZone timeZone = AbstractC6235.f17189;
        synchronized (this) {
            if (m11775() != null) {
                return false;
            }
            this.f17291 = errorCode;
            this.f17290 = iOException;
            notifyAll();
            if (this.f17296.f17273) {
                if (this.f17297.f17279) {
                    return false;
                }
            }
            this.f17300.m11778(this.f17302);
            return true;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m11771(ErrorCode errorCode, IOException iOException) {
        errorCode.getClass();
        if (m11770(errorCode, iOException)) {
            C6273 c6273 = this.f17300;
            c6273.getClass();
            c6273.f17304.m11765(this.f17302, errorCode);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11772() throws IOException {
        C6268 c6268 = this.f17297;
        if (c6268.f17278) {
            C5880.m11229("stream closed");
            return;
        }
        if (c6268.f17279) {
            C5880.m11229("stream finished");
            return;
        }
        if (m11775() != null) {
            IOException iOException = this.f17290;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCodeM11775 = m11775();
            errorCodeM11775.getClass();
            throw new StreamResetException(errorCodeM11775);
        }
    }

    @Override // p005.InterfaceC6106
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC6107 mo381() {
        return this.f17296;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11773() {
        /*
            r2 = this;
            java.util.TimeZone r0 = p017.AbstractC6235.f17189
            monitor-enter(r2)
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰世哲苏 r0 = r2.f17296     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.f17273     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1c
            boolean r0 = r0.f17270     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰世苏哲 r0 = r2.f17297     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.f17279     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            boolean r0 = r0.f17278     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            goto L1a
        L18:
            r0 = move-exception
            goto L35
        L1a:
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            boolean r1 = r2.m11776()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L2b
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.CANCEL
            r1 = 0
            r2.m11771(r0, r1)
            return
        L2b:
            if (r1 != 0) goto L34
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲世兰苏 r0 = r2.f17300
            int r2 = r2.f17302
            r0.m11778(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6272.m11773():void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m11774() {
        boolean z = (this.f17302 & 1) == 1;
        this.f17300.getClass();
        return true == z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ErrorCode m11775() {
        ErrorCode errorCode;
        synchronized (this) {
            errorCode = this.f17291;
        }
        return errorCode;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean m11776() {
        synchronized (this) {
            try {
                if (m11775() != null) {
                    return false;
                }
                C6267 c6267 = this.f17296;
                if (c6267.f17273 || c6267.f17270) {
                    C6268 c6268 = this.f17297;
                    if (c6268.f17279 || c6268.f17278) {
                        if (this.f17299) {
                            return false;
                        }
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11777(C6221 c6221, boolean z) {
        boolean zM11776;
        c6221.getClass();
        TimeZone timeZone = AbstractC6235.f17189;
        synchronized (this) {
            try {
                if (this.f17299 && c6221.m11680(":status") == null && c6221.m11680(":method") == null) {
                    this.f17296.getClass();
                } else {
                    this.f17299 = true;
                    this.f17298.add(c6221);
                }
                if (z) {
                    this.f17296.f17273 = true;
                }
                zM11776 = m11776();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM11776) {
            return;
        }
        this.f17300.m11778(this.f17302);
    }

    @Override // p005.InterfaceC6106
    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪 */
    public final InterfaceC6109 mo400() {
        return this.f17297;
    }
}
