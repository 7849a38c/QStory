package p015;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.AbstractC5186;
import kotlin.text.AbstractC5131;
import okio.ByteString;
import p005.C6098;
import p005.InterfaceC6116;
import p017.AbstractC6230;
import p017.AbstractC6235;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6198 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C6199 f16987;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C6200 f16988;

    static {
        ByteString byteString = ByteString.EMPTY;
        byteString.getClass();
        C6098 c6098 = new C6098();
        c6098.m11476(byteString);
        f16987 = new C6199(null, byteString.size(), c6098);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC6230.m11690(mo11109());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public abstract C6214 mo11107();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract long mo11108();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InputStream m11647() {
        return mo11109().mo11497();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final String m11648() {
        Charset charsetM11658;
        InterfaceC6116 interfaceC6116Mo11109 = mo11109();
        String th = null;
        try {
            C6214 c6214Mo11107 = mo11107();
            if (c6214Mo11107 == null || (charsetM11658 = C6214.m11658(c6214Mo11107)) == null) {
                charsetM11658 = AbstractC5131.f14688;
            }
            String strMo11473 = interfaceC6116Mo11109.mo11473(AbstractC6235.m11701(interfaceC6116Mo11109, charsetM11658));
            try {
                interfaceC6116Mo11109.close();
            } catch (Throwable th2) {
                th = th2;
            }
            String str = th;
            th = strMo11473;
            th = str;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC6116Mo11109 != null) {
                try {
                    interfaceC6116Mo11109.close();
                } catch (Throwable th4) {
                    AbstractC5186.m10212(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public abstract InterfaceC6116 mo11109();
}
