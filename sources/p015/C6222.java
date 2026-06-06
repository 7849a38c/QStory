package p015;

import androidx.activity.AbstractC0053;
import androidx.appcompat.widget.C0140;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import okhttp3.TlsVersion;
import p017.AbstractC6230;
import p055.C6564;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6222 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final List f17132;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final List f17133;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C6222 f17134;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C6222 f17135;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String[] f17136;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String[] f17137;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f17138;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean f17139;

    static {
        C6223 c6223 = C6223.f17150;
        C6223 c62232 = C6223.f17146;
        C6223 c62233 = C6223.f17145;
        C6223 c62234 = C6223.f17156;
        C6223 c62235 = C6223.f17147;
        C6223 c62236 = C6223.f17148;
        C6223 c62237 = C6223.f17151;
        C6223 c62238 = C6223.f17149;
        C6223 c62239 = C6223.f17152;
        List listM13658 = AbstractC8186.m13658(c6223, c62232, c62233, c62234, c62235, c62236, c62237, c62238, c62239);
        f17133 = listM13658;
        List listM136582 = AbstractC8186.m13658(c6223, c62232, c62233, c62234, c62235, c62236, c62237, c62238, c62239, C6223.f17158, C6223.f17155, C6223.f17153, C6223.f17157, C6223.f17140, C6223.f17154, C6223.f17141);
        f17132 = listM136582;
        C0140 c0140 = new C0140();
        C6223[] c6223Arr = (C6223[]) listM13658.toArray(new C6223[0]);
        c0140.m593((C6223[]) Arrays.copyOf(c6223Arr, c6223Arr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        c0140.m595(tlsVersion, tlsVersion2);
        c0140.f601 = true;
        c0140.m594();
        C0140 c01402 = new C0140();
        C6223[] c6223Arr2 = (C6223[]) listM136582.toArray(new C6223[0]);
        c01402.m593((C6223[]) Arrays.copyOf(c6223Arr2, c6223Arr2.length));
        c01402.m595(tlsVersion, tlsVersion2);
        c01402.f601 = true;
        f17135 = c01402.m594();
        C0140 c01403 = new C0140();
        C6223[] c6223Arr3 = (C6223[]) listM136582.toArray(new C6223[0]);
        c01403.m593((C6223[]) Arrays.copyOf(c6223Arr3, c6223Arr3.length));
        c01403.m595(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        c01403.f601 = true;
        c01403.m594();
        f17134 = new C6222(false, false, null, null);
    }

    public C6222(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f17139 = z;
        this.f17138 = z2;
        this.f17137 = strArr;
        this.f17136 = strArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6222)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C6222 c6222 = (C6222) obj;
        boolean z = c6222.f17139;
        boolean z2 = this.f17139;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.f17137, c6222.f17137) && Arrays.equals(this.f17136, c6222.f17136) && this.f17138 == c6222.f17138;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f17139) {
            return 17;
        }
        String[] strArr = this.f17137;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f17136;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f17138 ? 1 : 0);
    }

    public final String toString() {
        if (!this.f17139) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(m11683(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(m11682(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return AbstractC0053.m150(sb, this.f17138, ')');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList m11682() {
        String[] strArr = this.f17136;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.Companion.getClass();
            arrayList.add(C6189.m11643(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList m11683() {
        String[] strArr = this.f17137;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C6223.f17144.m11655(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11684(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.f17137;
        if (strArr != null) {
            enabledCipherSuites = AbstractC6230.m11697(strArr, enabledCipherSuites, C6223.f17143);
        }
        String[] strArr2 = this.f17136;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = AbstractC6230.m11697(enabledProtocols2, strArr2, C6564.f17941);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        C6204 c6204 = C6223.f17143;
        byte[] bArr = AbstractC6230.f17180;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (c6204.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.f17139;
        if (!z2) {
            C5880.m11230("no cipher suites for cleartext connections");
            return;
        }
        if (strArr3.length == 0) {
            C5880.m11230("At least one cipher suite is required");
            return;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
        if (!z2) {
            C5880.m11230("no TLS versions for cleartext connections");
            return;
        }
        if (strArr5.length == 0) {
            C5880.m11230("At least one TLS version is required");
            return;
        }
        C6222 c6222 = new C6222(z2, this.f17138, strArr4, (String[]) Arrays.copyOf(strArr5, strArr5.length));
        if (c6222.m11682() != null) {
            sSLSocket.setEnabledProtocols(c6222.f17136);
        }
        if (c6222.m11683() != null) {
            sSLSocket.setEnabledCipherSuites(c6222.f17137);
        }
    }
}
