package p375;

import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.nio.charset.Charset;
import p377.AbstractC8981;

/* JADX INFO: renamed from: 飘花落叶言苏子楪世兰哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8973 extends FilterInputStream {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public long f25215;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final byte[] f25216;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8973(BufferedInputStream bufferedInputStream, String str) {
        super(bufferedInputStream);
        int i = AbstractC8981.f25231;
        Charset charsetForName = str != null ? Charset.forName(str) : Charset.defaultCharset();
        this.f25216 = new byte[1];
        if (charsetForName == null) {
            Charset.defaultCharset();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        byte[] bArr = this.f25216;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & DefaultClassResolver.NAME;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14559(long j) {
        if (j != -1) {
            this.f25215 += j;
        }
    }
}
