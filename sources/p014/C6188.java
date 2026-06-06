package p014;

import java.net.UnknownHostException;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p015.InterfaceC6225;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子哲苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6188 implements InterfaceC6225 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f16936;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f16937;

    public C6188(String str, List list) {
        str.getClass();
        list.getClass();
        this.f16937 = str;
        this.f16936 = list;
    }

    @Override // p015.InterfaceC6225
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final List mo11642(String str) throws UnknownHostException {
        str.getClass();
        String str2 = this.f16937;
        if (AbstractC4394.m8917(str2, str)) {
            return this.f16936;
        }
        throw new UnknownHostException(AbstractC6133.m11548("BootstrapDns called for ", str, " instead of ", str2));
    }
}
