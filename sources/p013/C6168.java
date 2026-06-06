package p013;

import androidx.appcompat.app.C0108;
import androidx.compose.animation.core.C0325;
import androidx.compose.foundation.C1030;
import androidx.compose.foundation.lazy.C0755;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5144;
import okhttp3.Protocol;
import p003.C6092;
import p005.C6105;
import p005.C6113;
import p007.AbstractC6133;
import p012.C6161;
import p015.C6190;
import p015.C6195;
import p015.C6196;
import p015.C6201;
import p015.C6202;
import p015.C6205;
import p015.C6209;
import p015.C6220;
import p015.C6222;
import p015.C6223;
import p017.AbstractC6230;
import p017.AbstractC6235;
import p019.AbstractC6238;
import p020.C6245;
import p020.C6249;
import p021.InterfaceC6251;
import p033.AbstractC6321;
import p055.C6564;
import p175.AbstractC7734;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6168 implements InterfaceC6171, InterfaceC6251 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f16831;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f16832;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f16833;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f16834;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6179 f16835;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6161 f16836;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public C0108 f16837;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Protocol f16838;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public C6178 f16839;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final boolean f16840;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final int f16841;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Socket f16842;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C6220 f16843;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public volatile boolean f16844;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Socket f16845;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6174 f16846;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f16847;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final List f16848;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C6195 f16849;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C6176 f16850;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C6190 f16851;

    public C6168(C6161 c6161, C6179 c6179, int i, int i2, int i3, int i4, boolean z, C6174 c6174, C6176 c6176, C6190 c6190, List list, C6195 c6195, int i5, boolean z2) {
        c6161.getClass();
        c6179.getClass();
        c6190.getClass();
        this.f16836 = c6161;
        this.f16835 = c6179;
        this.f16834 = i;
        this.f16833 = i2;
        this.f16832 = i3;
        this.f16831 = i4;
        this.f16847 = z;
        this.f16846 = c6174;
        this.f16850 = c6176;
        this.f16851 = c6190;
        this.f16848 = list;
        this.f16849 = c6195;
        this.f16841 = i5;
        this.f16840 = z2;
    }

    @Override // p013.InterfaceC6171, p021.InterfaceC6251
    public final void cancel() {
        this.f16844 = true;
        Socket socket = this.f16845;
        if (socket != null) {
            AbstractC6235.m11704(socket);
        }
    }

    @Override // p013.InterfaceC6171
    public final boolean isReady() {
        return this.f16838 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0139  */
    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p013.C6172 mo11600() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p013.C6168.mo11600():飘花落叶言世兰楪哲苏子.飘花落叶言子楪兰世苏哲");
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6172 mo11603() {
        Socket socket;
        Socket socket2;
        C6179 c6179 = this.f16835;
        C6190 c6190 = this.f16851;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f16846.f16870;
        if (this.f16845 != null) {
            C5880.m11233("TCP already connected");
            return null;
        }
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                c6190.f16938.getClass();
                c6179.getClass();
                m11606();
                z = true;
                C6172 c6172 = new C6172(this, (Throwable) null, 6);
                copyOnWriteArrayList.remove(this);
                return c6172;
            } catch (IOException e) {
                C6209 c6209 = c6190.f16940;
                if (c6190.f16939.type() != Proxy.Type.DIRECT) {
                    C6209 c62092 = c6190.f16940;
                    c62092.f17054.connectFailed(c62092.f17053.m11674(), c6190.f16939.address(), e);
                }
                c6190.f16938.getClass();
                c6179.getClass();
                C6172 c61722 = new C6172(this, e, 2);
                copyOnWriteArrayList.remove(this);
                if (!z && (socket2 = this.f16845) != null) {
                    AbstractC6235.m11704(socket2);
                }
                return c61722;
            }
        } catch (Throwable th) {
            copyOnWriteArrayList.remove(this);
            if (!z && (socket = this.f16845) != null) {
                AbstractC6235.m11704(socket);
            }
            throw th;
        }
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6178 mo11604() {
        C5851 c5851 = this.f16846.f16881.f16959;
        C6190 c6190 = this.f16851;
        synchronized (c5851) {
            c6190.getClass();
            ((LinkedHashSet) c5851.f16007).remove(c6190);
        }
        C6178 c6178 = this.f16839;
        c6178.getClass();
        this.f16851.getClass();
        C6177 c6177M11623 = this.f16850.m11623(this, this.f16848);
        if (c6177M11623 != null) {
            return c6177M11623.f16899;
        }
        synchronized (c6178) {
            C6179 c6179 = this.f16835;
            c6179.getClass();
            TimeZone timeZone = AbstractC6235.f17189;
            c6179.f16916.add(c6178);
            c6179.f16918.m11593(c6179.f16917, 0L);
            this.f16846.m11618(c6178);
        }
        return c6178;
    }

    @Override // p013.InterfaceC6171
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6171 mo11605() {
        return new C6168(this.f16836, this.f16835, this.f16834, this.f16833, this.f16832, this.f16831, this.f16847, this.f16846, this.f16850, this.f16851, this.f16848, this.f16849, this.f16841, this.f16840);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11606() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.f16851.f16939.type();
        int i = type == null ? -1 : AbstractC6169.f16852[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.f16851.f16940.f17051.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.f16851.f16939);
        }
        this.f16845 = socketCreateSocket;
        if (this.f16844) {
            C5880.m11229("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f16831);
        try {
            AbstractC6238 abstractC6238 = AbstractC6238.f17193;
            AbstractC6238.f17193.mo11716(socketCreateSocket, this.f16851.f16938, this.f16832);
            try {
                this.f16837 = new C0108(new C0325(socketCreateSocket));
            } catch (NullPointerException e) {
                if (AbstractC4394.m8917(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f16851.f16938);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C6190 mo11607() {
        return this.f16851;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C6168 m11608(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        list.getClass();
        int i = this.f16841;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            C6222 c6222 = (C6222) list.get(i2);
            c6222.getClass();
            if (c6222.f17139 && (((strArr = c6222.f17136) == null || AbstractC6230.m11687(strArr, sSLSocket.getEnabledProtocols(), C6564.f17941)) && ((strArr2 = c6222.f17137) == null || AbstractC6230.m11687(strArr2, sSLSocket.getEnabledCipherSuites(), C6223.f17143)))) {
                return new C6168(this.f16836, this.f16835, this.f16834, this.f16833, this.f16832, this.f16831, this.f16847, this.f16846, this.f16850, this.f16851, this.f16848, this.f16849, i2, i != -1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C6168 m11609(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        list.getClass();
        if (this.f16841 != -1) {
            return this;
        }
        C6168 c6168M11608 = m11608(list, sSLSocket);
        if (c6168M11608 != null) {
            return c6168M11608;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f16840);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m11610(SSLSocket sSLSocket, C6222 c6222) {
        String strMo11715;
        Protocol protocolM11645;
        C6209 c6209 = this.f16851.f16940;
        try {
            if (c6222.f17138) {
                AbstractC6238 abstractC6238 = AbstractC6238.f17193;
                AbstractC6238.f17193.mo11717(sSLSocket, c6209.f17053.f17119, c6209.f17055);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            C6220 c6220M13037 = AbstractC7734.m13037(session);
            HostnameVerifier hostnameVerifier = c6209.f17049;
            hostnameVerifier.getClass();
            if (hostnameVerifier.verify(c6209.f17053.f17119, session)) {
                C6205 c6205 = c6209.f17048;
                c6205.getClass();
                C6220 c6220 = new C6220(c6220M13037.f17129, c6220M13037.f17128, c6220M13037.f17127, new C0755(c6205, c6220M13037, c6209, 8));
                this.f16843 = c6220;
                c6205.m11653(c6209.f17053.f17119, new C1030(c6220, 25));
                if (c6222.f17138) {
                    AbstractC6238 abstractC62382 = AbstractC6238.f17193;
                    strMo11715 = AbstractC6238.f17193.mo11715(sSLSocket);
                } else {
                    strMo11715 = null;
                }
                this.f16842 = sSLSocket;
                this.f16837 = new C0108(new C0325(sSLSocket));
                if (strMo11715 != null) {
                    Protocol.Companion.getClass();
                    protocolM11645 = C6196.m11645(strMo11715);
                } else {
                    protocolM11645 = Protocol.HTTP_1_1;
                }
                this.f16838 = protocolM11645;
                AbstractC6238 abstractC62383 = AbstractC6238.f17193;
                AbstractC6238.f17193.getClass();
                return;
            }
            List listM11676 = c6220M13037.m11676();
            if (listM11676.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + c6209.f17053.f17119 + " not verified (no certificates)");
            }
            Object obj = listM11676.get(0);
            obj.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n            |Hostname ");
            sb.append(c6209.f17053.f17119);
            sb.append(" not verified:\n            |    certificate: ");
            C6205 c62052 = C6205.f17028;
            sb.append(AbstractC6321.m11848(x509Certificate));
            sb.append("\n            |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n            |    subjectAltNames: ");
            sb.append(AbstractC4343.m8825(C6092.m11450(x509Certificate, 2), C6092.m11450(x509Certificate, 7)));
            sb.append("\n            ");
            throw new SSLPeerUnverifiedException(AbstractC5144.m10173(sb.toString()));
        } catch (Throwable th) {
            AbstractC6238 abstractC62384 = AbstractC6238.f17193;
            AbstractC6238.f17193.getClass();
            AbstractC6235.m11704(sSLSocket);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C6172 m11611() throws IOException {
        C6195 c6195 = this.f16849;
        c6195.getClass();
        C6190 c6190 = this.f16851;
        String str = "CONNECT " + AbstractC6235.m11710(c6190.f16940.f17053, true) + " HTTP/1.1";
        C0108 c0108 = this.f16837;
        if (c0108 == null) {
            AbstractC4394.m8918("socket");
            throw null;
        }
        C6249 c6249 = new C6249(null, this, c0108);
        C0108 c01082 = this.f16837;
        if (c01082 == null) {
            AbstractC4394.m8918("socket");
            throw null;
        }
        ((C6105) c01082.f320).f16682.mo10874().mo11462(this.f16834);
        C0108 c01083 = this.f16837;
        if (c01083 == null) {
            AbstractC4394.m8918("socket");
            throw null;
        }
        ((C6113) c01083.f318).f16697.mo10877().mo11462(this.f16833);
        c6249.m11736(c6195.f16952, str);
        c6249.mo11731();
        C6202 c6202Mo11727 = c6249.mo11727(false);
        c6202Mo11727.getClass();
        c6202Mo11727.f17017 = c6195;
        C6201 c6201M11651 = c6202Mo11727.m11651();
        int i = c6201M11651.f17004;
        long jM11702 = AbstractC6235.m11702(c6201M11651);
        if (jM11702 != -1) {
            C6245 c6245M11735 = c6249.m11735(c6201M11651.f17011.f16954, jM11702);
            AbstractC6235.m11708(c6245M11735, Integer.MAX_VALUE);
            c6245M11735.close();
        }
        if (i == 200) {
            return new C6172(this, (Throwable) null, 6);
        }
        if (i != 407) {
            C5880.m11229(AbstractC6133.m11556(i, "Unexpected response code for CONNECT: "));
            return null;
        }
        c6190.f16940.f17047.getClass();
        C5880.m11229("Failed to authenticate with proxy");
        return null;
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo11602() {
    }

    @Override // p021.InterfaceC6251
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void mo11601(C6174 c6174, IOException iOException) {
    }
}
