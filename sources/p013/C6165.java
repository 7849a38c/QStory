package p013;

import androidx.compose.foundation.lazy.layout.C0734;
import java.io.IOException;
import java.net.ProtocolException;
import p005.AbstractC6118;
import p005.C6098;
import p005.InterfaceC6107;
import p021.InterfaceC6250;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6165 extends AbstractC6118 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f16815;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f16816;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ C0734 f16817;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f16818;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f16819;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final long f16820;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final boolean f16821;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6165(C0734 c0734, InterfaceC6107 interfaceC6107, long j, boolean z) {
        super(interfaceC6107);
        interfaceC6107.getClass();
        this.f16817 = c0734;
        this.f16820 = j;
        this.f16821 = z;
        this.f16815 = true;
        if (j == 0) {
            m11596(null);
        }
    }

    @Override // p005.AbstractC6118, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f16819) {
            return;
        }
        this.f16819 = true;
        try {
            super.close();
            m11596(null);
        } catch (IOException e) {
            IOException iOExceptionM11596 = m11596(e);
            iOExceptionM11596.getClass();
            throw iOExceptionM11596;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final IOException m11596(IOException iOException) {
        if (this.f16818) {
            return iOException;
        }
        this.f16818 = true;
        if (iOException == null && this.f16815) {
            this.f16815 = false;
        }
        return C0734.m1526(this.f16817, this.f16821, iOException, 8);
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        C0734 c0734 = this.f16817;
        c6098.getClass();
        if (this.f16819) {
            C5880.m11233("closed");
            return 0L;
        }
        try {
            long jMo10875 = this.f16702.mo10875(c6098, 8192L);
            if (this.f16815) {
                this.f16815 = false;
            }
            if (jMo10875 == -1) {
                m11596(null);
                return -1L;
            }
            long j2 = this.f16816 + jMo10875;
            long j3 = this.f16820;
            if (j3 == -1 || j2 <= j3) {
                this.f16816 = j2;
                if (((InterfaceC6250) c0734.f2068).mo11730()) {
                    m11596(null);
                }
                return jMo10875;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            IOException iOExceptionM11596 = m11596(e);
            iOExceptionM11596.getClass();
            throw iOExceptionM11596;
        }
    }
}
