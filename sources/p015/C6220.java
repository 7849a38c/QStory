package p015;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import okhttp3.TlsVersion;
import p052.InterfaceC6539;
import top.suzhelan.qstory.ui.components.C5961;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6220 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC5183 f17126;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f17127;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6223 f17128;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final TlsVersion f17129;

    public C6220(TlsVersion tlsVersion, C6223 c6223, List list, InterfaceC6539 interfaceC6539) {
        tlsVersion.getClass();
        list.getClass();
        this.f17129 = tlsVersion;
        this.f17128 = c6223;
        this.f17127 = list;
        this.f17126 = AbstractC5186.m10210(new C5961(interfaceC6539, 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6220)) {
            return false;
        }
        C6220 c6220 = (C6220) obj;
        return c6220.f17129 == this.f17129 && c6220.f17128 == this.f17128 && AbstractC4394.m8917(c6220.m11676(), m11676()) && AbstractC4394.m8917(c6220.f17127, this.f17127);
    }

    public final int hashCode() {
        return this.f17127.hashCode() + ((m11676().hashCode() + ((this.f17128.hashCode() + ((this.f17129.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listM11676 = m11676();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listM11676, 10));
        for (Certificate certificate : listM11676) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                type2.getClass();
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f17129);
        sb.append(" cipherSuite=");
        sb.append(this.f17128);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f17127;
        ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                type.getClass();
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List m11676() {
        return (List) this.f17126.getValue();
    }
}
