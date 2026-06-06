package p005;

import androidx.profileinstaller.AbstractC2442;
import com.android.dx.io.Opcodes;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.ByteString;
import okio.internal.AbstractC5571;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6105 implements InterfaceC6116 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6098 f16680;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f16681;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6107 f16682;

    public C6105(InterfaceC6107 interfaceC6107) {
        interfaceC6107.getClass();
        this.f16682 = interfaceC6107;
        this.f16680 = new C6098();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f16681) {
            return;
        }
        this.f16681 = true;
        this.f16682.close();
        this.f16680.m11481();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f16681;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C6098 c6098 = this.f16680;
        if (c6098.f16656 == 0 && this.f16682.mo10875(c6098, 8192L) == -1) {
            return -1;
        }
        return c6098.read(byteBuffer);
    }

    @Override // p005.InterfaceC6116
    public final byte readByte() throws EOFException {
        mo11493(1L);
        return this.f16680.readByte();
    }

    @Override // p005.InterfaceC6116
    public final int readInt() throws EOFException {
        mo11493(4L);
        return this.f16680.readInt();
    }

    @Override // p005.InterfaceC6116
    public final short readShort() throws EOFException {
        mo11493(2L);
        return this.f16680.readShort();
    }

    @Override // p005.InterfaceC6116
    public final void skip(long j) throws EOFException {
        if (this.f16681) {
            C5880.m11233("closed");
            return;
        }
        while (j > 0) {
            C6098 c6098 = this.f16680;
            if (c6098.f16656 == 0 && this.f16682.mo10875(c6098, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c6098.f16656);
            c6098.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.f16682 + ')';
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏 */
    public final ByteString mo11467() {
        InterfaceC6107 interfaceC6107 = this.f16682;
        C6098 c6098 = this.f16680;
        c6098.mo11495(interfaceC6107);
        return c6098.mo11487(c6098.f16656);
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰 */
    public final String mo11472(long j) throws EOFException {
        if (j < 0) {
            C5880.m11232(AbstractC2442.m4572(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jM11509 = m11509((byte) 10, 0L, j2);
        C6098 c6098 = this.f16680;
        if (jM11509 != -1) {
            return AbstractC5571.m10882(c6098, jM11509);
        }
        if (j2 < Long.MAX_VALUE && mo11479(j2) && c6098.m11492(j2 - 1) == 13 && mo11479(j2 + 1) && c6098.m11492(j2) == 10) {
            return AbstractC5571.m10882(c6098, j2);
        }
        C6098 c60982 = new C6098();
        c6098.m11491(c60982, 0L, Math.min(32L, c6098.f16656));
        throw new EOFException("\\n not found: limit=" + Math.min(c6098.f16656, j) + " content=" + c60982.mo11487(c60982.f16656).hex() + (char) 8230);
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪 */
    public final String mo11473(Charset charset) {
        charset.getClass();
        InterfaceC6107 interfaceC6107 = this.f16682;
        C6098 c6098 = this.f16680;
        c6098.mo11495(interfaceC6107);
        return c6098.m11485(c6098.f16656, charset);
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public final long mo11475(C6098 c6098) {
        C6098 c60982;
        long j = 0;
        while (true) {
            InterfaceC6107 interfaceC6107 = this.f16682;
            c60982 = this.f16680;
            if (interfaceC6107.mo10875(c60982, 8192L) == -1) {
                break;
            }
            long jM11478 = c60982.m11478();
            if (jM11478 > 0) {
                j += jM11478;
                c6098.mo10876(c60982, jM11478);
            }
        }
        long j2 = c60982.f16656;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        c6098.mo10876(c60982, j2);
        return j3;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final boolean mo11479(long j) {
        C6098 c6098;
        if (j < 0) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount < 0: "));
            return false;
        }
        if (this.f16681) {
            C5880.m11233("closed");
            return false;
        }
        do {
            c6098 = this.f16680;
            if (c6098.f16656 >= j) {
                return true;
            }
        } while (this.f16682.mo10875(c6098, 8192L) != -1);
        return false;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f16682.mo10874();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m11508() throws EOFException {
        mo11493(4L);
        int i = this.f16680.readInt();
        return ((i & Opcodes.CONST_METHOD_TYPE) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long m11509(byte b, long j, long j2) {
        if (this.f16681) {
            C5880.m11233("closed");
            return 0L;
        }
        if (0 > j2) {
            C5880.m11232(AbstractC2442.m4572(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            C6098 c6098 = this.f16680;
            byte b2 = b;
            long j3 = j2;
            long jM11488 = c6098.m11488(b2, jMax, j3);
            if (jM11488 != -1) {
                return jM11488;
            }
            long j4 = c6098.f16656;
            if (j4 >= j3 || this.f16682.mo10875(c6098, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // p005.InterfaceC6116, p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C6098 mo11482() {
        return this.f16680;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final boolean m11510() {
        if (this.f16681) {
            C5880.m11233("closed");
            return false;
        }
        C6098 c6098 = this.f16680;
        return c6098.m11483() && this.f16682.mo10875(c6098, 8192L) == -1;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) {
        c6098.getClass();
        if (j < 0) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f16681) {
            C5880.m11233("closed");
            return 0L;
        }
        C6098 c60982 = this.f16680;
        if (c60982.f16656 == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f16682.mo10875(c60982, 8192L) == -1) {
                return -1L;
            }
        }
        return c60982.mo10875(c6098, Math.min(j, c60982.f16656));
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final ByteString mo11487(long j) throws EOFException {
        mo11493(j);
        return this.f16680.mo11487(j);
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final int mo11490(C6115 c6115) throws EOFException {
        c6115.getClass();
        if (this.f16681) {
            C5880.m11233("closed");
            return 0;
        }
        while (true) {
            C6098 c6098 = this.f16680;
            int iM10881 = AbstractC5571.m10881(c6098, c6115, true);
            if (iM10881 != -2) {
                if (iM10881 != -1) {
                    c6098.skip(c6115.f16701[iM10881].size());
                    return iM10881;
                }
            } else if (this.f16682.mo10875(c6098, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final void mo11493(long j) throws EOFException {
        if (!mo11479(j)) {
            throw new EOFException();
        }
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲 */
    public final InputStream mo11497() {
        return new C6100(this, 1);
    }
}
