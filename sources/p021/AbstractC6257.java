package p021;

import kotlin.jvm.internal.AbstractC4394;
import okio.ByteString;
import p005.C6120;
import p015.C6201;
import p017.AbstractC6235;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子楪哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6257 {
    static {
        ByteString.Companion.getClass();
        C6120.m11517("\"\\");
        C6120.m11517("\t ,=");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11744(p015.C6208 r35, p015.C6219 r36, p015.C6221 r37) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p021.AbstractC6257.m11744(飘花落叶言世兰楪子苏哲.飘花落叶言子楪世苏兰哲, 飘花落叶言世兰楪子苏哲.飘花落叶言子楪哲兰苏世, 飘花落叶言世兰楪子苏哲.飘花落叶言子楪哲苏兰世):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean m11745(C6201 c6201) {
        if (AbstractC4394.m8917(c6201.f17011.f16953, "HEAD")) {
            return false;
        }
        int i = c6201.f17004;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || AbstractC6235.m11702(c6201) != -1) {
            return true;
        }
        String strM11680 = c6201.f17007.m11680("Transfer-Encoding");
        if (strM11680 == null) {
            strM11680 = null;
        }
        return "chunked".equalsIgnoreCase(strM11680);
    }
}
