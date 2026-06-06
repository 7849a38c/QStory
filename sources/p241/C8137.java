package p241;

import io.ktor.client.plugins.sse.C3903;
import io.ktor.client.plugins.sse.C3905;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.content.AbstractC3986;
import io.ktor.util.C4208;
import io.ktor.utils.io.InterfaceC4251;
import java.util.List;
import kotlin.coroutines.InterfaceC4359;
import kotlin.jvm.internal.AbstractC4394;
import p236.AbstractC8101;
import p236.AbstractC8110;
import p236.C8092;
import p236.C8108;
import p236.C8112;
import p236.C8120;

/* JADX INFO: renamed from: 飘花落叶言楪兰世苏子哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8137 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C3905 m13555(C8134 c8134, C8092 c8092, C8112 c8112, InterfaceC4251 interfaceC4251, AbstractC3986 abstractC3986, InterfaceC4359 interfaceC4359) throws BadContentTypeFormatException {
        C8120 c8120;
        c8134.getClass();
        interfaceC4251.getClass();
        interfaceC4359.getClass();
        String[] strArr = AbstractC8110.f22413;
        String strMo8366 = c8112.mo8366("Content-Type");
        if (strMo8366 != null) {
            C8120 c81202 = C8120.f22424;
            c8120 = C8108.m13541(strMo8366);
        } else {
            c8120 = null;
        }
        C4208 c4208 = AbstractC8133.f22448;
        if ((c8134.f22451 instanceof C3903) && c8092.equals(C8092.f22351)) {
            if (c8120 == null) {
                c8120 = null;
            } else if (!((List) c8120.f232).isEmpty()) {
                c8120 = new C8120(c8120.f22426, c8120.f22425);
            }
            if (AbstractC4394.m8917(c8120, AbstractC8101.f22389)) {
                return new C3905((C3903) abstractC3986, interfaceC4251, interfaceC4359);
            }
        }
        return null;
    }
}
