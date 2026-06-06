package p013;

import androidx.appcompat.app.C0108;
import androidx.compose.runtime.internal.C1245;
import com.android.dx.io.Opcodes;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p005.C6105;
import p012.C6161;
import p012.C6162;
import p015.C6190;
import p015.C6197;
import p015.C6209;
import p015.C6220;
import p017.AbstractC6235;
import p021.InterfaceC6251;
import p022.AbstractC6280;
import p022.AbstractC6282;
import p022.C6259;
import p022.C6265;
import p022.C6269;
import p022.C6272;
import p022.C6273;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6178 extends AbstractC6282 implements InterfaceC6251 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6220 f16900;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Socket f16901;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Socket f16902;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6190 f16903;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6161 f16904;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public int f16905;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public int f16906;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public long f16907;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f16908;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f16909;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C0108 f16910;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Protocol f16911;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public boolean f16912;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f16913;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C6273 f16914;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public boolean f16915;

    public C6178(C6161 c6161, C6179 c6179, C6190 c6190, Socket socket, Socket socket2, C6220 c6220, Protocol protocol, C0108 c0108) {
        c6161.getClass();
        c6179.getClass();
        c6190.getClass();
        socket.getClass();
        socket2.getClass();
        protocol.getClass();
        c0108.getClass();
        this.f16904 = c6161;
        this.f16903 = c6190;
        this.f16902 = socket;
        this.f16901 = socket2;
        this.f16900 = c6220;
        this.f16911 = protocol;
        this.f16910 = c0108;
        this.f16908 = 1;
        this.f16909 = new ArrayList();
        this.f16907 = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m11627(C6197 c6197, C6190 c6190, IOException iOException) {
        c6197.getClass();
        c6190.getClass();
        iOException.getClass();
        if (c6190.f16939.type() != Proxy.Type.DIRECT) {
            C6209 c6209 = c6190.f16940;
            c6209.f17054.connectFailed(c6209.f17053.m11674(), c6190.f16939.address(), iOException);
        }
        C5851 c5851 = c6197.f16959;
        synchronized (c5851) {
            ((LinkedHashSet) c5851.f16007).add(c6190);
        }
    }

    @Override // p021.InterfaceC6251
    public final void cancel() {
        AbstractC6235.m11704(this.f16902);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        C6190 c6190 = this.f16903;
        sb.append(c6190.f16940.f17053.f17119);
        sb.append(':');
        sb.append(c6190.f16940.f17053.f17118);
        sb.append(", proxy=");
        sb.append(c6190.f16939);
        sb.append(" hostAddress=");
        sb.append(c6190.f16938);
        sb.append(" cipherSuite=");
        C6220 c6220 = this.f16900;
        sb.append(c6220 != null ? c6220.f17128 : "none");
        sb.append(" protocol=");
        sb.append(this.f16911);
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m11628(p015.C6209 r10, java.util.List r11) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p013.C6178.m11628(飘花落叶言世兰楪子苏哲.飘花落叶言子楪世苏哲兰, java.util.List):boolean");
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo11601(C6174 c6174, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(this.f16914 != null) || (iOException instanceof ConnectionShutdownException)) {
                        this.f16915 = true;
                        if (this.f16906 == 0) {
                            if (iOException != null) {
                                m11627(c6174.f16881, this.f16903, iOException);
                            }
                            this.f16913++;
                        }
                    }
                } else if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i = this.f16905 + 1;
                    this.f16905 = i;
                    if (i > 1) {
                        this.f16915 = true;
                        this.f16913++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !c6174.f16872) {
                    this.f16915 = true;
                    this.f16913++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11602() {
        synchronized (this) {
            this.f16915 = true;
        }
    }

    @Override // p022.AbstractC6282
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo11629(C6272 c6272) {
        c6272.m11771(ErrorCode.REFUSED_STREAM, null);
    }

    @Override // p022.AbstractC6282
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo11630(C6273 c6273, C6259 c6259) {
        c6259.getClass();
        synchronized (this) {
            this.f16908 = (c6259.f17241 & 8) != 0 ? c6259.f17240[3] : Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m11631(boolean z) {
        long j;
        TimeZone timeZone = AbstractC6235.f17189;
        long jNanoTime = System.nanoTime();
        if (this.f16902.isClosed() || this.f16901.isClosed() || this.f16901.isInputShutdown() || this.f16901.isOutputShutdown()) {
            return false;
        }
        C6273 c6273 = this.f16914;
        if (c6273 != null) {
            synchronized (c6273) {
                if (c6273.f17324) {
                    return false;
                }
                if (c6273.f17309 < c6273.f17310) {
                    if (jNanoTime >= c6273.f17308) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.f16907;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.f16901;
        C6105 c6105 = (C6105) this.f16910.f320;
        socket.getClass();
        c6105.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !c6105.m11510();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final C6190 mo11607() {
        return this.f16903;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m11632() throws SocketException {
        this.f16907 = System.nanoTime();
        Protocol protocol = this.f16911;
        if (protocol == Protocol.HTTP_2 || protocol == Protocol.H2_PRIOR_KNOWLEDGE) {
            this.f16901.setSoTimeout(0);
            C6265 c6265 = C6265.f17269;
            C1245 c1245 = new C1245(this.f16904);
            C0108 c0108 = this.f16910;
            String str = this.f16903.f16940.f17053.f17119;
            c0108.getClass();
            str.getClass();
            c1245.f3620 = c0108;
            c1245.f3617 = AbstractC6235.f17188 + ' ' + str;
            c1245.f3616 = this;
            c1245.f3618 = c6265;
            C6273 c6273 = new C6273(c1245);
            this.f16914 = c6273;
            C6259 c6259 = C6273.f17303;
            this.f16908 = (c6259.f17241 & 8) != 0 ? c6259.f17240[3] : Integer.MAX_VALUE;
            C6269 c6269 = c6273.f17304;
            synchronized (c6269) {
                try {
                    if (c6269.f17282) {
                        throw new IOException("closed");
                    }
                    Logger logger = C6269.f17280;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(AbstractC6235.m11703(">> CONNECTION " + AbstractC6280.f17356.hex(), new Object[0]));
                    }
                    c6269.f17285.mo11464(AbstractC6280.f17356);
                    c6269.f17285.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C6269 c62692 = c6273.f17304;
            C6259 c62592 = c6273.f17318;
            c62692.getClass();
            c62592.getClass();
            synchronized (c62692) {
                try {
                    if (c62692.f17282) {
                        throw new IOException("closed");
                    }
                    c62692.m11760(0, Integer.bitCount(c62592.f17241) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        boolean z = true;
                        if (((1 << i) & c62592.f17241) == 0) {
                            z = false;
                        }
                        if (z) {
                            c62692.f17285.writeShort(i);
                            c62692.f17285.writeInt(c62592.f17240[i]);
                        }
                    }
                    c62692.f17285.flush();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (c6273.f17318.m11747() != 65535) {
                c6273.f17304.m11766(0, r7 - Opcodes.MAX_VALUE);
            }
            C6162.m11590(c6273.f17325.m11587(), c6273.f17327, c6273.f17307);
        }
    }
}
