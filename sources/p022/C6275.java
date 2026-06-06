package p022;

import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.ByteString;
import p005.C6096;
import p005.C6098;
import p005.InterfaceC6107;
import p005.InterfaceC6116;
import p017.AbstractC6230;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6275 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f17332;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f17333;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f17334;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f17335;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f17336;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6116 f17337;

    public C6275(InterfaceC6116 interfaceC6116) {
        interfaceC6116.getClass();
        this.f17337 = interfaceC6116;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f17337.mo10874();
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        int i;
        int i2;
        c6098.getClass();
        do {
            int i3 = this.f17332;
            InterfaceC6116 interfaceC6116 = this.f17337;
            if (i3 == 0) {
                interfaceC6116.skip(this.f17334);
                this.f17334 = 0;
                if ((this.f17336 & 4) == 0) {
                    i = this.f17333;
                    int iM11696 = AbstractC6230.m11696(interfaceC6116);
                    this.f17332 = iM11696;
                    this.f17335 = iM11696;
                    int i4 = interfaceC6116.readByte() & DefaultClassResolver.NAME;
                    this.f17336 = interfaceC6116.readByte() & DefaultClassResolver.NAME;
                    Logger logger = C6276.f17338;
                    if (logger.isLoggable(Level.FINE)) {
                        ByteString byteString = AbstractC6280.f17356;
                        logger.fine(AbstractC6280.m11793(true, this.f17333, this.f17335, i4, this.f17336));
                    }
                    i2 = interfaceC6116.readInt() & Integer.MAX_VALUE;
                    this.f17333 = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jMo10875 = interfaceC6116.mo10875(c6098, Math.min(8192L, i3));
                if (jMo10875 != -1) {
                    this.f17332 -= (int) jMo10875;
                    return jMo10875;
                }
            }
            return -1L;
        } while (i2 == i);
        C5880.m11229("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
