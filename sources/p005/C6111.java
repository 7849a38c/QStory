package p005;

import com.bumptech.glide.AbstractC3055;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.text.AbstractC5143;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6111 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final CRC32 f16690;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C6110 f16691;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6105 f16692;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Inflater f16693;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public byte f16694;

    public C6111(InterfaceC6116 interfaceC6116) {
        interfaceC6116.getClass();
        C6105 c6105 = new C6105(interfaceC6116);
        this.f16692 = c6105;
        Inflater inflater = new Inflater(true);
        this.f16693 = inflater;
        this.f16691 = new C6110(c6105, inflater);
        this.f16690 = new CRC32();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11513(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbM11553 = AbstractC6133.m11553(str, ": actual 0x");
        sbM11553.append(AbstractC5143.m10162(8, AbstractC3055.m6627(i2)));
        sbM11553.append(" != expected 0x");
        sbM11553.append(AbstractC5143.m10162(8, AbstractC3055.m6627(i)));
        throw new IOException(sbM11553.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f16691.close();
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f16692.f16682.mo10874();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11514(C6098 c6098, long j, long j2) {
        C6104 c6104 = c6098.f16657;
        c6104.getClass();
        while (true) {
            int i = c6104.f16676;
            int i2 = c6104.f16677;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c6104 = c6104.f16673;
            c6104.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c6104.f16677) + j);
            int iMin = (int) Math.min(c6104.f16676 - i3, j2);
            this.f16690.update(c6104.f16678, i3, iMin);
            j2 -= (long) iMin;
            c6104 = c6104.f16673;
            c6104.getClass();
            j = 0;
        }
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        long j2;
        C6111 c6111 = this;
        c6098.getClass();
        byte b = c6111.f16694;
        CRC32 crc32 = c6111.f16690;
        C6105 c6105 = c6111.f16692;
        if (b == 0) {
            c6105.mo11493(10L);
            C6098 c60982 = c6105.f16680;
            byte bM11492 = c60982.m11492(3L);
            boolean z = ((bM11492 >> 1) & 1) == 1;
            if (z) {
                c6111.m11514(c60982, 0L, 10L);
            }
            m11513(8075, c6105.readShort(), "ID1ID2");
            c6105.skip(8L);
            if (((bM11492 >> 2) & 1) == 1) {
                c6105.mo11493(2L);
                if (z) {
                    m11514(c60982, 0L, 2L);
                }
                short s = c60982.readShort();
                long j3 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                c6105.mo11493(j3);
                if (z) {
                    m11514(c60982, 0L, j3);
                }
                c6105.skip(j3);
            }
            if (((bM11492 >> 3) & 1) == 1) {
                long jM11509 = c6105.m11509((byte) 0, 0L, Long.MAX_VALUE);
                if (jM11509 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = 2;
                    m11514(c60982, 0L, jM11509 + 1);
                } else {
                    j2 = 2;
                }
                c6105.skip(jM11509 + 1);
            } else {
                j2 = 2;
            }
            if (((bM11492 >> 4) & 1) == 1) {
                long j4 = j2;
                long jM115092 = c6105.m11509((byte) 0, 0L, Long.MAX_VALUE);
                if (jM115092 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = j4;
                    c6111 = this;
                    c6111.m11514(c60982, 0L, jM115092 + 1);
                } else {
                    c6111 = this;
                    j2 = j4;
                }
                c6105.skip(jM115092 + 1);
            } else {
                c6111 = this;
            }
            if (z) {
                c6105.mo11493(j2);
                short s2 = c60982.readShort();
                m11513((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            c6111.f16694 = (byte) 1;
        }
        if (c6111.f16694 == 1) {
            long j5 = c6098.f16656;
            long jMo10875 = c6111.f16691.mo10875(c6098, 8192L);
            if (jMo10875 != -1) {
                c6111.m11514(c6098, j5, jMo10875);
                return jMo10875;
            }
            c6111.f16694 = (byte) 2;
        }
        if (c6111.f16694 == 2) {
            m11513(c6105.m11508(), (int) crc32.getValue(), "CRC");
            m11513(c6105.m11508(), (int) c6111.f16693.getBytesWritten(), "ISIZE");
            c6111.f16694 = (byte) 3;
            if (!c6105.m11510()) {
                C5880.m11229("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }
}
