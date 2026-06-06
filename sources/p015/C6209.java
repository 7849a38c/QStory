package p015;

import androidx.activity.AbstractC0053;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC4394;
import p004.AbstractC6095;
import p007.AbstractC6133;
import p017.AbstractC6231;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6209 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6208 f17047;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6205 f17048;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final HostnameVerifier f17049;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final SSLSocketFactory f17050;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final SocketFactory f17051;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6225 f17052;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6219 f17053;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ProxySelector f17054;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final List f17055;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final List f17056;

    public C6209(String str, int i, InterfaceC6225 interfaceC6225, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C6205 c6205, C6208 c6208, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        interfaceC6225.getClass();
        socketFactory.getClass();
        c6208.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.f17052 = interfaceC6225;
        this.f17051 = socketFactory;
        this.f17050 = sSLSocketFactory;
        this.f17049 = hostnameVerifier;
        this.f17048 = c6205;
        this.f17047 = c6208;
        this.f17054 = proxySelector;
        C6218 c6218 = new C6218(0);
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            c6218.f17111 = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                C5880.m11230("unexpected scheme: ".concat(str2));
                throw null;
            }
            c6218.f17111 = "https";
        }
        String strM11699 = AbstractC6231.m11699(AbstractC6095.m11452(0, 0, str, 7));
        if (strM11699 == null) {
            C5880.m11230("unexpected host: ".concat(str));
            throw null;
        }
        c6218.f17108 = strM11699;
        if (1 > i || i >= 65536) {
            C5880.m11232(AbstractC6133.m11556(i, "unexpected port: "));
            throw null;
        }
        c6218.f17112 = i;
        this.f17053 = c6218.m11664();
        this.f17055 = AbstractC6235.m11711(list);
        this.f17056 = AbstractC6235.m11711(list2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6209)) {
            return false;
        }
        C6209 c6209 = (C6209) obj;
        return AbstractC4394.m8917(this.f17053, c6209.f17053) && m11656(c6209);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f17048) + ((Objects.hashCode(this.f17049) + ((Objects.hashCode(this.f17050) + ((this.f17054.hashCode() + AbstractC0053.m159(this.f17056, AbstractC0053.m159(this.f17055, (this.f17047.hashCode() + ((this.f17052.hashCode() + AbstractC6133.m11539(527, 31, this.f17053.f17125)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        C6219 c6219 = this.f17053;
        sb.append(c6219.f17119);
        sb.append(':');
        sb.append(c6219.f17118);
        sb.append(", ");
        sb.append("proxySelector=" + this.f17054);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m11656(C6209 c6209) {
        c6209.getClass();
        return AbstractC4394.m8917(this.f17052, c6209.f17052) && AbstractC4394.m8917(this.f17047, c6209.f17047) && AbstractC4394.m8917(this.f17055, c6209.f17055) && AbstractC4394.m8917(this.f17056, c6209.f17056) && AbstractC4394.m8917(this.f17054, c6209.f17054) && AbstractC4394.m8917(this.f17050, c6209.f17050) && AbstractC4394.m8917(this.f17049, c6209.f17049) && AbstractC4394.m8917(this.f17048, c6209.f17048) && this.f17053.f17118 == c6209.f17053.f17118;
    }
}
