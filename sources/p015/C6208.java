package p015;

import java.util.LinkedHashMap;
import kotlin.text.AbstractC5138;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6208 implements InterfaceC6191 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C6208 f17046 = new C6208();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C6208 f17045 = new C6208();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6223 m11654(C6208 c6208, String str) {
        C6223 c6223 = new C6223(str);
        C6223.f17142.put(str, c6223);
        return c6223;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public synchronized C6223 m11655(String str) {
        C6223 c6223;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = C6223.f17142;
            c6223 = (C6223) linkedHashMap.get(str);
            if (c6223 == null) {
                c6223 = (C6223) linkedHashMap.get(AbstractC5138.m10125(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : AbstractC5138.m10125(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (c6223 == null) {
                    c6223 = new C6223(str);
                }
                linkedHashMap.put(str, c6223);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c6223;
    }
}
