package p020;

import androidx.activity.AbstractC0053;
import androidx.appcompat.app.C0108;
import androidx.appcompat.widget.C0137;
import androidx.recyclerview.widget.C2496;
import io.ktor.client.plugins.AbstractC3932;
import io.ktor.util.C4210;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import kotlin.jvm.internal.AbstractC4394;
import okhttp3.Protocol;
import p005.C6105;
import p005.C6113;
import p005.InterfaceC6106;
import p005.InterfaceC6107;
import p005.InterfaceC6109;
import p005.InterfaceC6116;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6202;
import p015.C6219;
import p015.C6221;
import p017.AbstractC6235;
import p021.AbstractC6257;
import p021.InterfaceC6250;
import p021.InterfaceC6251;
import p251.AbstractC8170;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6249 implements InterfaceC6250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C6221 f17218;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C2496 f17219;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f17220;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C0108 f17221;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6251 f17222;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6197 f17223;

    static {
        C6221 c6221 = C6221.f17130;
        f17218 = AbstractC8170.m13599("OkHttp-Response-Body", "Truncated");
    }

    public C6249(C6197 c6197, InterfaceC6251 interfaceC6251, C0108 c0108) {
        c0108.getClass();
        this.f17223 = c6197;
        this.f17222 = interfaceC6251;
        this.f17221 = c0108;
        this.f17219 = new C2496((C6105) c0108.f320);
    }

    @Override // p021.InterfaceC6250
    public final void cancel() {
        this.f17222.cancel();
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6202 mo11727(boolean z) {
        C2496 c2496 = this.f17219;
        int i = this.f17220;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            C4210.m8622(this.f17220, "state: ");
            return null;
        }
        try {
            String strMo11472 = ((InterfaceC6116) c2496.f7473).mo11472(c2496.f7474);
            c2496.f7474 -= (long) strMo11472.length();
            C0137 c0137M8301 = AbstractC3932.m8301(strMo11472);
            int i2 = c0137M8301.f596;
            C6202 c6202 = new C6202();
            Protocol protocol = (Protocol) c0137M8301.f595;
            protocol.getClass();
            c6202.f17016 = protocol;
            c6202.f17015 = i2;
            c6202.f17014 = (String) c0137M8301.f594;
            c6202.f17012 = c2496.m4940().m11678();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.f17220 = 3;
                return c6202;
            }
            if (102 > i2 || i2 >= 200) {
                this.f17220 = 4;
                return c6202;
            }
            this.f17220 = 3;
            return c6202;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.f17222.mo11607().f16940.f17053.m11675()), e);
        }
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC6107 mo11728(C6201 c6201) {
        C6195 c6195 = c6201.f17011;
        if (!AbstractC6257.m11745(c6201)) {
            return m11735(c6195.f16954, 0L);
        }
        String strM11680 = c6201.f17007.m11680("Transfer-Encoding");
        if (strM11680 == null) {
            strM11680 = null;
        }
        if ("chunked".equalsIgnoreCase(strM11680)) {
            C6219 c6219 = c6195.f16954;
            if (this.f17220 == 4) {
                this.f17220 = 5;
                return new C6246(this, c6219);
            }
            C4210.m8622(this.f17220, "state: ");
            return null;
        }
        long jM11702 = AbstractC6235.m11702(c6201);
        if (jM11702 != -1) {
            return m11735(c6195.f16954, jM11702);
        }
        C6219 c62192 = c6195.f16954;
        if (this.f17220 != 4) {
            C4210.m8622(this.f17220, "state: ");
            return null;
        }
        this.f17220 = 5;
        this.f17222.mo11602();
        c62192.getClass();
        return new C6243(this, c62192);
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6109 mo11729(C6195 c6195, long j) {
        if ("chunked".equalsIgnoreCase(c6195.f16952.m11680("Transfer-Encoding"))) {
            if (this.f17220 == 1) {
                this.f17220 = 2;
                return new C6247(this);
            }
            C4210.m8622(this.f17220, "state: ");
            return null;
        }
        if (j == -1) {
            C5880.m11233("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.f17220 == 1) {
            this.f17220 = 2;
            return new C6244(this);
        }
        C4210.m8622(this.f17220, "state: ");
        return null;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean mo11730() {
        return this.f17220 == 6;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo11731() {
        ((C6113) this.f17221.f318).flush();
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long mo11732(C6201 c6201) {
        if (!AbstractC6257.m11745(c6201)) {
            return 0L;
        }
        String strM11680 = c6201.f17007.m11680("Transfer-Encoding");
        if (strM11680 == null) {
            strM11680 = null;
        }
        if ("chunked".equalsIgnoreCase(strM11680)) {
            return -1L;
        }
        return AbstractC6235.m11702(c6201);
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final InterfaceC6106 mo11733() {
        return this.f17221;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void mo11734() {
        ((C6113) this.f17221.f318).flush();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C6245 m11735(C6219 c6219, long j) {
        if (this.f17220 == 4) {
            this.f17220 = 5;
            return new C6245(this, c6219, j);
        }
        C4210.m8622(this.f17220, "state: ");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11736(C6221 c6221, String str) {
        c6221.getClass();
        if (this.f17220 != 0) {
            C4210.m8622(this.f17220, "state: ");
            return;
        }
        C0108 c0108 = this.f17221;
        C6113 c6113 = (C6113) c0108.f318;
        c6113.mo11477(str);
        c6113.mo11477("\r\n");
        int size = c6221.size();
        int i = 0;
        while (true) {
            C6113 c61132 = (C6113) c0108.f318;
            if (i >= size) {
                c61132.mo11477("\r\n");
                this.f17220 = 1;
                return;
            } else {
                c61132.mo11477(c6221.m11679(i));
                c61132.mo11477(": ");
                c61132.mo11477(c6221.m11681(i));
                c61132.mo11477("\r\n");
                i++;
            }
        }
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final InterfaceC6251 mo11737() {
        return this.f17222;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void mo11738(C6195 c6195) {
        Proxy.Type type = this.f17222.mo11607().f16939.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(c6195.f16953);
        sb.append(' ');
        C6219 c6219 = c6195.f16954;
        if (AbstractC4394.m8917(c6219.f17122, "https") || type != Proxy.Type.HTTP) {
            String strM11672 = c6219.m11672();
            String strM11670 = c6219.m11670();
            if (strM11670 != null) {
                strM11672 = AbstractC0053.m163('?', strM11672, strM11670);
            }
            sb.append(strM11672);
        } else {
            sb.append(c6219);
        }
        sb.append(" HTTP/1.1");
        m11736(c6195.f16952, sb.toString());
    }
}
