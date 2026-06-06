package p015;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import p017.AbstractC6231;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6190 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InetSocketAddress f16938;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Proxy f16939;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6209 f16940;

    public C6190(C6209 c6209, Proxy proxy, InetSocketAddress inetSocketAddress) {
        inetSocketAddress.getClass();
        this.f16940 = c6209;
        this.f16939 = proxy;
        this.f16938 = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6190)) {
            return false;
        }
        C6190 c6190 = (C6190) obj;
        return c6190.f16940.equals(this.f16940) && c6190.f16939.equals(this.f16939) && AbstractC4394.m8917(c6190.f16938, this.f16938);
    }

    public final int hashCode() {
        return this.f16938.hashCode() + ((this.f16939.hashCode() + ((this.f16940.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        C6219 c6219 = this.f16940.f17053;
        String str = c6219.f17119;
        InetSocketAddress inetSocketAddress = this.f16938;
        InetAddress address = inetSocketAddress.getAddress();
        String strM11699 = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : AbstractC6231.m11699(hostAddress);
        if (AbstractC5143.m10172(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (c6219.f17118 != inetSocketAddress.getPort() || str.equals(strM11699)) {
            sb.append(":");
            sb.append(c6219.f17118);
        }
        if (!str.equals(strM11699)) {
            if (this.f16939.equals(Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strM11699 == null) {
                sb.append("<unresolved>");
            } else if (AbstractC5143.m10172(strM11699, ':')) {
                sb.append("[");
                sb.append(strM11699);
                sb.append("]");
            } else {
                sb.append(strM11699);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        return sb.toString();
    }
}
