package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.C1719;
import com.bumptech.glide.load.engine.C3003;
import java.io.File;
import java.io.IOException;
import java.net.SocketException;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p013.C6174;
import p013.C6178;
import p013.InterfaceC6181;
import p015.C6202;
import p021.InterfaceC6250;
import p021.InterfaceC6251;
import p232.C8058;
import p232.C8063;
import p288.C8415;
import p288.C8416;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C0734 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public Object f2068;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public Object f2069;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f2070;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public boolean f2071;

    public C0734() {
        this.f2070 = new Object();
        this.f2069 = new ArrayList();
        this.f2068 = new ArrayList();
        this.f2071 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static IOException m1526(C0734 c0734, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            c0734.m1527(iOException);
        }
        return ((C6174) c0734.f2070).m11622(c0734, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public void m1527(IOException iOException) {
        this.f2071 = true;
        ((InterfaceC6250) this.f2068).mo11737().mo11601((C6174) this.f2070, iOException);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C6202 m1528(boolean z) throws IOException {
        try {
            C6202 c6202Mo11727 = ((InterfaceC6250) this.f2068).mo11727(z);
            if (c6202Mo11727 == null) {
                return c6202Mo11727;
            }
            c6202Mo11727.f17018 = this;
            return c6202Mo11727;
        } catch (IOException e) {
            m1527(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public File m1529() {
        File file;
        synchronized (((C8415) this.f2068)) {
            try {
                C8416 c8416 = (C8416) this.f2070;
                if (c8416.f23310 != this) {
                    throw new IllegalStateException();
                }
                if (!c8416.f23311) {
                    ((boolean[]) this.f2069)[0] = true;
                }
                file = c8416.f23312[0];
                ((C8415) this.f2068).f23309.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C6178 m1530() {
        InterfaceC6251 interfaceC6251Mo11737 = ((InterfaceC6250) this.f2068).mo11737();
        C6178 c6178 = interfaceC6251Mo11737 instanceof C6178 ? (C6178) interfaceC6251Mo11737 : null;
        if (c6178 != null) {
            return c6178;
        }
        C5880.m11233("no connection for CONNECT tunnels");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m1531() {
        C8415.m13958((C8415) this.f2068, this, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C4870 m1532() throws SocketException {
        C6174 c6174 = (C6174) this.f2070;
        if (c6174.f16876) {
            C5880.m11233("Check failed.");
            return null;
        }
        c6174.f16876 = true;
        c6174.f16874.m11502();
        synchronized (c6174) {
            if (c6174.f16871 == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (c6174.f16866 || c6174.f16865) {
                throw new IllegalStateException("Check failed.");
            }
            if (c6174.f16868) {
                throw new IllegalStateException("Check failed.");
            }
            if (!c6174.f16867) {
                throw new IllegalStateException("Check failed.");
            }
            c6174.f16867 = false;
            c6174.f16866 = true;
            c6174.f16865 = true;
        }
        InterfaceC6251 interfaceC6251Mo11737 = ((InterfaceC6250) this.f2068).mo11737();
        interfaceC6251Mo11737.getClass();
        C6178 c6178 = (C6178) interfaceC6251Mo11737;
        c6178.f16901.setSoTimeout(0);
        c6178.mo11602();
        return new C4870(this);
    }

    public C0734(C6174 c6174, InterfaceC6181 interfaceC6181, InterfaceC6250 interfaceC6250) {
        interfaceC6181.getClass();
        this.f2070 = c6174;
        this.f2069 = interfaceC6181;
        this.f2068 = interfaceC6250;
    }

    public C0734(C3003 c3003, C8058 c8058) {
        this.f2068 = new C8063(this);
        this.f2069 = c3003;
        this.f2070 = c8058;
    }

    public C0734(C0711 c0711, C1719 c1719, InterfaceC0735 interfaceC0735) {
        this.f2070 = c0711;
        this.f2069 = c1719;
        this.f2068 = interfaceC0735;
        this.f2071 = true;
    }

    public C0734(C8415 c8415, C8416 c8416) {
        this.f2068 = c8415;
        this.f2070 = c8416;
        this.f2069 = c8416.f23311 ? null : new boolean[c8415.f23306];
    }
}
