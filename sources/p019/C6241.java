package p019;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import p003.InterfaceC6091;

/* JADX INFO: renamed from: 飘花落叶言世兰苏哲楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6241 implements InterfaceC6091 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Method f17197;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final X509TrustManager f17198;

    public C6241(X509TrustManager x509TrustManager, Method method) {
        this.f17198 = x509TrustManager;
        this.f17197 = method;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6241)) {
            return false;
        }
        C6241 c6241 = (C6241) obj;
        return this.f17198.equals(c6241.f17198) && this.f17197.equals(c6241.f17197);
    }

    public final int hashCode() {
        return this.f17197.hashCode() + (this.f17198.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f17198 + ", findByIssuerAndSignatureMethod=" + this.f17197 + ')';
    }

    @Override // p003.InterfaceC6091
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final X509Certificate mo11448(X509Certificate x509Certificate) {
        try {
            Object objInvoke = this.f17197.invoke(this.f17198, x509Certificate);
            objInvoke.getClass();
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }
}
