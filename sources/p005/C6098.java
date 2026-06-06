package p005;

import androidx.activity.AbstractC0053;
import androidx.profileinstaller.AbstractC2442;
import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3055;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.AbstractC4346;
import kotlin.text.AbstractC5131;
import okio.ByteString;
import okio.SegmentedByteString;
import okio.internal.AbstractC5571;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6098 implements InterfaceC6116, InterfaceC6117, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public long f16656;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C6104 f16657;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6098)) {
            return false;
        }
        long j = this.f16656;
        C6098 c6098 = (C6098) obj;
        if (j != c6098.f16656) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        C6104 c61042 = c6098.f16657;
        c61042.getClass();
        int i = c6104.f16677;
        int i2 = c61042.f16677;
        long j2 = 0;
        while (j2 < this.f16656) {
            long jMin = Math.min(c6104.f16676 - i, c61042.f16676 - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (c6104.f16678[i] != c61042.f16678[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == c6104.f16676) {
                c6104 = c6104.f16673;
                c6104.getClass();
                i = c6104.f16677;
            }
            if (i2 == c61042.f16676) {
                c61042 = c61042.f16673;
                c61042.getClass();
                i2 = c61042.f16677;
            }
            j2 += jMin;
        }
        return true;
    }

    public final int hashCode() {
        C6104 c6104 = this.f16657;
        if (c6104 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c6104.f16676;
            for (int i3 = c6104.f16677; i3 < i2; i3++) {
                i = (i * 31) + c6104.f16678[i3];
            }
            c6104 = c6104.f16673;
            c6104.getClass();
        } while (c6104 != this.f16657);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final int read(byte[] bArr, int i, int i2) {
        AbstractC3055.m6628(bArr.length, i, i2);
        C6104 c6104 = this.f16657;
        if (c6104 == null) {
            return -1;
        }
        int iMin = Math.min(i2, c6104.f16676 - c6104.f16677);
        byte[] bArr2 = c6104.f16678;
        int i3 = c6104.f16677;
        AbstractC4346.m8840(bArr2, i, bArr, i3, i3 + iMin);
        int i4 = c6104.f16677 + iMin;
        c6104.f16677 = i4;
        this.f16656 -= (long) iMin;
        if (i4 == c6104.f16676) {
            this.f16657 = c6104.m11507();
            AbstractC6108.m11512(c6104);
        }
        return iMin;
    }

    @Override // p005.InterfaceC6116
    public final byte readByte() throws EOFException {
        if (this.f16656 == 0) {
            throw new EOFException();
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        int i = c6104.f16677;
        int i2 = c6104.f16676;
        int i3 = i + 1;
        byte b = c6104.f16678[i];
        this.f16656--;
        if (i3 != i2) {
            c6104.f16677 = i3;
            return b;
        }
        this.f16657 = c6104.m11507();
        AbstractC6108.m11512(c6104);
        return b;
    }

    @Override // p005.InterfaceC6116
    public final int readInt() throws EOFException {
        if (this.f16656 < 4) {
            throw new EOFException();
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        int i = c6104.f16677;
        int i2 = c6104.f16676;
        if (i2 - i < 4) {
            return (readByte() & DefaultClassResolver.NAME) | ((readByte() & DefaultClassResolver.NAME) << 24) | ((readByte() & DefaultClassResolver.NAME) << 16) | ((readByte() & DefaultClassResolver.NAME) << 8);
        }
        byte[] bArr = c6104.f16678;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & DefaultClassResolver.NAME) << 16) | ((bArr[i] & DefaultClassResolver.NAME) << 24) | ((bArr[i + 2] & DefaultClassResolver.NAME) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & DefaultClassResolver.NAME) | i4;
        this.f16656 -= 4;
        if (i5 != i2) {
            c6104.f16677 = i5;
            return i6;
        }
        this.f16657 = c6104.m11507();
        AbstractC6108.m11512(c6104);
        return i6;
    }

    @Override // p005.InterfaceC6116
    public final short readShort() throws EOFException {
        if (this.f16656 < 2) {
            throw new EOFException();
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        int i = c6104.f16677;
        int i2 = c6104.f16676;
        if (i2 - i < 2) {
            return (short) ((readByte() & DefaultClassResolver.NAME) | ((readByte() & DefaultClassResolver.NAME) << 8));
        }
        byte[] bArr = c6104.f16678;
        int i3 = i + 1;
        int i4 = (bArr[i] & DefaultClassResolver.NAME) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & DefaultClassResolver.NAME) | i4;
        this.f16656 -= 2;
        if (i5 == i2) {
            this.f16657 = c6104.m11507();
            AbstractC6108.m11512(c6104);
        } else {
            c6104.f16677 = i5;
        }
        return (short) i6;
    }

    @Override // p005.InterfaceC6116
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            C6104 c6104 = this.f16657;
            if (c6104 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, c6104.f16676 - c6104.f16677);
            long j2 = iMin;
            this.f16656 -= j2;
            j -= j2;
            int i = c6104.f16677 + iMin;
            c6104.f16677 = i;
            if (i == c6104.f16676) {
                this.f16657 = c6104.m11507();
                AbstractC6108.m11512(c6104);
            }
        }
    }

    public final String toString() {
        long j = this.f16656;
        if (j <= 2147483647L) {
            return m11471((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f16656).toString());
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        AbstractC3055.m6628(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C6104 c6104M11469 = m11469(1);
            int iMin = Math.min(i3 - i, 8192 - c6104M11469.f16676);
            int i4 = i + iMin;
            AbstractC4346.m8840(bArr, c6104M11469.f16676, c6104M11469.f16678, i, i4);
            c6104M11469.f16676 += iMin;
            i = i4;
        }
        this.f16656 += j;
    }

    @Override // p005.InterfaceC6117
    public final /* bridge */ /* synthetic */ InterfaceC6117 writeByte(int i) {
        m11474(i);
        return this;
    }

    @Override // p005.InterfaceC6117
    public final /* bridge */ /* synthetic */ InterfaceC6117 writeInt(int i) {
        m11463(i);
        return this;
    }

    @Override // p005.InterfaceC6117
    public final /* bridge */ /* synthetic */ InterfaceC6117 writeShort(int i) {
        m11465(i);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void m11463(int i) {
        C6104 c6104M11469 = m11469(4);
        byte[] bArr = c6104M11469.f16678;
        int i2 = c6104M11469.f16676;
        bArr[i2] = (byte) ((i >>> 24) & Opcodes.CONST_METHOD_TYPE);
        bArr[i2 + 1] = (byte) ((i >>> 16) & Opcodes.CONST_METHOD_TYPE);
        bArr[i2 + 2] = (byte) ((i >>> 8) & Opcodes.CONST_METHOD_TYPE);
        bArr[i2 + 3] = (byte) (i & Opcodes.CONST_METHOD_TYPE);
        c6104M11469.f16676 = i2 + 4;
        this.f16656 += 4;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ InterfaceC6117 mo11464(ByteString byteString) {
        m11476(byteString);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final void m11465(int i) {
        C6104 c6104M11469 = m11469(2);
        byte[] bArr = c6104M11469.f16678;
        int i2 = c6104M11469.f16676;
        bArr[i2] = (byte) ((i >>> 8) & Opcodes.CONST_METHOD_TYPE);
        bArr[i2 + 1] = (byte) (i & Opcodes.CONST_METHOD_TYPE);
        c6104M11469.f16676 = i2 + 2;
        this.f16656 += 2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final void m11466(long j) {
        if (j == 0) {
            m11474(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        C6104 c6104M11469 = m11469(i);
        byte[] bArr = c6104M11469.f16678;
        int i2 = c6104M11469.f16676;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = AbstractC5571.f15354[(int) (15 & j)];
            j >>>= 4;
        }
        c6104M11469.f16676 += i;
        this.f16656 += (long) i;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public final ByteString mo11467() {
        return mo11487(this.f16656);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final void m11468(long j) {
        boolean z;
        if (j == 0) {
            m11474(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                m11498("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = AbstractC5571.f15354;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > AbstractC5571.f15353[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        C6104 c6104M11469 = m11469(i);
        byte[] bArr2 = c6104M11469.f16678;
        int i2 = c6104M11469.f16676 + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = AbstractC5571.f15354[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        c6104M11469.f16676 += i;
        this.f16656 += (long) i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final C6104 m11469(int i) {
        if (i < 1 || i > 8192) {
            C5880.m11230("unexpected capacity");
            return null;
        }
        C6104 c6104 = this.f16657;
        if (c6104 == null) {
            C6104 c6104M11511 = AbstractC6108.m11511();
            this.f16657 = c6104M11511;
            c6104M11511.f16679 = c6104M11511;
            c6104M11511.f16673 = c6104M11511;
            return c6104M11511;
        }
        C6104 c61042 = c6104.f16679;
        c61042.getClass();
        if (c61042.f16676 + i <= 8192 && c61042.f16674) {
            return c61042;
        }
        C6104 c6104M115112 = AbstractC6108.m11511();
        c61042.m11506(c6104M115112);
        return c6104M115112;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ InterfaceC6117 mo11470(byte[] bArr, int i) {
        write(bArr, 0, i);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final ByteString m11471(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        AbstractC3055.m6628(this.f16656, 0L, i);
        C6104 c6104 = this.f16657;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            c6104.getClass();
            int i5 = c6104.f16676;
            int i6 = c6104.f16677;
            if (i5 == i6) {
                C5880.m11224("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            c6104 = c6104.f16673;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        C6104 c61042 = this.f16657;
        int i7 = 0;
        while (i2 < i) {
            c61042.getClass();
            bArr[i7] = c61042.f16678;
            i2 += c61042.f16676 - c61042.f16677;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = c61042.f16677;
            c61042.f16675 = true;
            i7++;
            c61042 = c61042.f16673;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) {
        C6104 c6104M11511;
        c6098.getClass();
        if (c6098 == this) {
            C5880.m11230("source == this");
            return;
        }
        AbstractC3055.m6628(c6098.f16656, 0L, j);
        while (j > 0) {
            C6104 c6104 = c6098.f16657;
            c6104.getClass();
            int i = c6104.f16676;
            C6104 c61042 = c6098.f16657;
            c61042.getClass();
            long j2 = i - c61042.f16677;
            int i2 = 0;
            if (j < j2) {
                C6104 c61043 = this.f16657;
                C6104 c61044 = c61043 != null ? c61043.f16679 : null;
                if (c61044 != null && c61044.f16674) {
                    if ((((long) c61044.f16676) + j) - ((long) (c61044.f16675 ? 0 : c61044.f16677)) <= 8192) {
                        C6104 c61045 = c6098.f16657;
                        c61045.getClass();
                        c61045.m11504(c61044, (int) j);
                        c6098.f16656 -= j;
                        this.f16656 += j;
                        return;
                    }
                }
                C6104 c61046 = c6098.f16657;
                c61046.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > c61046.f16676 - c61046.f16677) {
                    C5880.m11230("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    c6104M11511 = c61046.m11505();
                } else {
                    c6104M11511 = AbstractC6108.m11511();
                    byte[] bArr = c61046.f16678;
                    byte[] bArr2 = c6104M11511.f16678;
                    int i4 = c61046.f16677;
                    AbstractC4346.m8833(bArr, i4, bArr2, i4 + i3, 2);
                }
                c6104M11511.f16676 = c6104M11511.f16677 + i3;
                c61046.f16677 += i3;
                C6104 c61047 = c61046.f16679;
                c61047.getClass();
                c61047.m11506(c6104M11511);
                c6098.f16657 = c6104M11511;
            }
            C6104 c61048 = c6098.f16657;
            c61048.getClass();
            long j3 = c61048.f16676 - c61048.f16677;
            c6098.f16657 = c61048.m11507();
            C6104 c61049 = this.f16657;
            if (c61049 == null) {
                this.f16657 = c61048;
                c61048.f16679 = c61048;
                c61048.f16673 = c61048;
            } else {
                C6104 c610410 = c61049.f16679;
                c610410.getClass();
                c610410.m11506(c61048);
                C6104 c610411 = c61048.f16679;
                if (c610411 == c61048) {
                    C5880.m11233("cannot compact");
                    return;
                }
                c610411.getClass();
                if (c610411.f16674) {
                    int i5 = c61048.f16676 - c61048.f16677;
                    C6104 c610412 = c61048.f16679;
                    c610412.getClass();
                    int i6 = 8192 - c610412.f16676;
                    C6104 c610413 = c61048.f16679;
                    c610413.getClass();
                    if (!c610413.f16675) {
                        C6104 c610414 = c61048.f16679;
                        c610414.getClass();
                        i2 = c610414.f16677;
                    }
                    if (i5 <= i6 + i2) {
                        C6104 c610415 = c61048.f16679;
                        c610415.getClass();
                        c61048.m11504(c610415, i5);
                        c61048.m11507();
                        AbstractC6108.m11512(c61048);
                    }
                }
            }
            c6098.f16656 -= j3;
            this.f16656 += j3;
            j -= j3;
        }
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final String mo11472(long j) throws EOFException {
        if (j < 0) {
            C5880.m11232(AbstractC2442.m4572(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jM11488 = m11488((byte) 10, 0L, j2);
        if (jM11488 != -1) {
            return AbstractC5571.m10882(this, jM11488);
        }
        if (j2 < this.f16656 && m11492(j2 - 1) == 13 && m11492(j2) == 10) {
            return AbstractC5571.m10882(this, j2);
        }
        C6098 c6098 = new C6098();
        m11491(c6098, 0L, Math.min(32L, this.f16656));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f16656, j) + " content=" + c6098.mo11487(c6098.f16656).hex() + (char) 8230);
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final String mo11473(Charset charset) {
        charset.getClass();
        return m11485(this.f16656, charset);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final void m11474(int i) {
        C6104 c6104M11469 = m11469(1);
        byte[] bArr = c6104M11469.f16678;
        int i2 = c6104M11469.f16676;
        c6104M11469.f16676 = i2 + 1;
        bArr[i2] = (byte) i;
        this.f16656++;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final long mo11475(C6098 c6098) {
        long j = this.f16656;
        if (j > 0) {
            c6098.mo10876(this, j);
        }
        return j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final void m11476(ByteString byteString) {
        byteString.getClass();
        byteString.write$okio(this, 0, byteString.size());
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ InterfaceC6117 mo11477(String str) {
        m11498(str);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final long m11478() {
        long j = this.f16656;
        if (j == 0) {
            return 0L;
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        C6104 c61042 = c6104.f16679;
        c61042.getClass();
        int i = c61042.f16676;
        return (i >= 8192 || !c61042.f16674) ? j : j - ((long) (i - c61042.f16677));
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean mo11479(long j) {
        return this.f16656 >= Long.MAX_VALUE;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return C6096.f16652;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C6098 clone() {
        C6098 c6098 = new C6098();
        if (this.f16656 == 0) {
            return c6098;
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        C6104 c6104M11505 = c6104.m11505();
        c6098.f16657 = c6104M11505;
        c6104M11505.f16679 = c6104M11505;
        c6104M11505.f16673 = c6104M11505;
        for (C6104 c61042 = c6104.f16673; c61042 != c6104; c61042 = c61042.f16673) {
            C6104 c61043 = c6104M11505.f16679;
            c61043.getClass();
            c61042.getClass();
            c61043.m11506(c61042.m11505());
        }
        c6098.f16656 = this.f16656;
        return c6098;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11481() throws EOFException {
        skip(this.f16656);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final boolean m11483() {
        return this.f16656 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:38:0x00a2 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m11484() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.f16656
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰世哲苏 r7 = r15.f16657
            r7.getClass()
            byte[] r8 = r7.f16678
            int r9 = r7.f16677
            int r10 = r7.f16676
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏 r15 = new 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏
            r15.<init>()
            r15.m11466(r4)
            r15.m11474(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r15 = r15.m11486()
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            int r1 = r11 >> 4
            r1 = r1 & 15
            char[] r2 = okio.internal.AbstractC5570.f15352
            char r1 = r2[r1]
            r3 = r11 & 15
            char r2 = r2[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r1
            r3[r6] = r2
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L8e:
            if (r9 != r10) goto L9a
            飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰世哲苏 r8 = r7.m11507()
            r15.f16657 = r8
            p005.AbstractC6108.m11512(r7)
            goto L9c
        L9a:
            r7.f16677 = r9
        L9c:
            if (r6 != 0) goto La2
            飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰世哲苏 r7 = r15.f16657
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.f16656
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f16656 = r2
            return r4
        La9:
            java.io.EOFException r15 = new java.io.EOFException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p005.C6098.m11484():long");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final String m11485(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount: "));
            return null;
        }
        if (this.f16656 < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        C6104 c6104 = this.f16657;
        c6104.getClass();
        int i = c6104.f16677;
        if (((long) i) + j > c6104.f16676) {
            return new String(m11489(j), charset);
        }
        int i2 = (int) j;
        String str = new String(c6104.f16678, i, i2, charset);
        int i3 = c6104.f16677 + i2;
        c6104.f16677 = i3;
        this.f16656 -= j;
        if (i3 == c6104.f16676) {
            this.f16657 = c6104.m11507();
            AbstractC6108.m11512(c6104);
        }
        return str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final String m11486() {
        return m11485(this.f16656, AbstractC5131.f14688);
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) {
        c6098.getClass();
        if (j < 0) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.f16656;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c6098.mo10876(this, j);
        return j;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final ByteString mo11487(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount: "));
            return null;
        }
        if (this.f16656 < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(m11489(j));
        }
        ByteString byteStringM11471 = m11471((int) j);
        skip(j);
        return byteStringM11471;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final long m11488(byte b, long j, long j2) {
        C6104 c6104;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.f16656 + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.f16656;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (c6104 = this.f16657) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                c6104 = c6104.f16679;
                c6104.getClass();
                j4 -= (long) (c6104.f16676 - c6104.f16677);
            }
            while (j4 < j2) {
                byte[] bArr = c6104.f16678;
                int iMin = (int) Math.min(c6104.f16676, (((long) c6104.f16677) + j2) - j4);
                for (int i = (int) ((((long) c6104.f16677) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - c6104.f16677)) + j4;
                    }
                }
                j4 += (long) (c6104.f16676 - c6104.f16677);
                c6104 = c6104.f16673;
                c6104.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (c6104.f16676 - c6104.f16677)) + j3;
            if (j5 > j) {
                break;
            }
            c6104 = c6104.f16673;
            c6104.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = c6104.f16678;
            int iMin2 = (int) Math.min(c6104.f16676, (((long) c6104.f16677) + j2) - j3);
            for (int i2 = (int) ((((long) c6104.f16677) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - c6104.f16677)) + j3;
                }
            }
            j3 += (long) (c6104.f16676 - c6104.f16677);
            c6104 = c6104.f16673;
            c6104.getClass();
            j = j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final byte[] m11489(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C5880.m11232(AbstractC2442.m4572(j, "byteCount: "));
            return null;
        }
        if (this.f16656 < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return bArr;
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int mo11490(C6115 c6115) throws EOFException {
        c6115.getClass();
        int iM10881 = AbstractC5571.m10881(this, c6115, false);
        if (iM10881 == -1) {
            return -1;
        }
        skip(c6115.f16701[iM10881].size());
        return iM10881;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11491(C6098 c6098, long j, long j2) {
        c6098.getClass();
        long j3 = j;
        AbstractC3055.m6628(this.f16656, j3, j2);
        if (j2 == 0) {
            return;
        }
        c6098.f16656 += j2;
        C6104 c6104 = this.f16657;
        while (true) {
            c6104.getClass();
            long j4 = c6104.f16676 - c6104.f16677;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            c6104 = c6104.f16673;
        }
        long j5 = j2;
        while (j5 > 0) {
            c6104.getClass();
            C6104 c6104M11505 = c6104.m11505();
            int i = c6104M11505.f16677 + ((int) j3);
            c6104M11505.f16677 = i;
            c6104M11505.f16676 = Math.min(i + ((int) j5), c6104M11505.f16676);
            C6104 c61042 = c6098.f16657;
            if (c61042 == null) {
                c6104M11505.f16679 = c6104M11505;
                c6104M11505.f16673 = c6104M11505;
                c6098.f16657 = c6104M11505;
            } else {
                C6104 c61043 = c61042.f16679;
                c61043.getClass();
                c61043.m11506(c6104M11505);
            }
            j5 -= (long) (c6104M11505.f16676 - c6104M11505.f16677);
            c6104 = c6104.f16673;
            j3 = 0;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final byte m11492(long j) {
        AbstractC3055.m6628(this.f16656, j, 1L);
        C6104 c6104 = this.f16657;
        c6104.getClass();
        long j2 = this.f16656;
        if (j2 - j < j) {
            while (j2 > j) {
                c6104 = c6104.f16679;
                c6104.getClass();
                j2 -= (long) (c6104.f16676 - c6104.f16677);
            }
            return c6104.f16678[(int) ((((long) c6104.f16677) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = c6104.f16676;
            int i2 = c6104.f16677;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return c6104.f16678[(int) ((((long) i2) + j) - j3)];
            }
            c6104 = c6104.f16673;
            c6104.getClass();
            j3 = j4;
        }
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void mo11493(long j) throws EOFException {
        if (this.f16656 < j) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public final void m11494(int i) {
        if (i < 128) {
            m11474(i);
            return;
        }
        if (i < 2048) {
            C6104 c6104M11469 = m11469(2);
            byte[] bArr = c6104M11469.f16678;
            int i2 = c6104M11469.f16676;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            c6104M11469.f16676 = i2 + 2;
            this.f16656 += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            m11474(63);
            return;
        }
        if (i < 65536) {
            C6104 c6104M114692 = m11469(3);
            byte[] bArr2 = c6104M114692.f16678;
            int i3 = c6104M114692.f16676;
            bArr2[i3] = (byte) ((i >> 12) | Opcodes.SHL_INT_LIT8);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            c6104M114692.f16676 = i3 + 3;
            this.f16656 += 3;
            return;
        }
        if (i > 1114111) {
            C5880.m11230("Unexpected code point: 0x".concat(AbstractC3055.m6627(i)));
            return;
        }
        C6104 c6104M114693 = m11469(4);
        byte[] bArr3 = c6104M114693.f16678;
        int i4 = c6104M114693.f16676;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        c6104M114693.f16676 = i4 + 4;
        this.f16656 += 4;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final long mo11495(InterfaceC6107 interfaceC6107) {
        interfaceC6107.getClass();
        long j = 0;
        while (true) {
            long jMo10875 = interfaceC6107.mo10875(this, 8192L);
            if (jMo10875 == -1) {
                return j;
            }
            j += jMo10875;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final void m11496(String str, int i, int i2, Charset charset) {
        str.getClass();
        if (i < 0) {
            C5880.m11232(AbstractC6133.m11556(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            C5880.m11232(AbstractC6133.m11559(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            C5880.m11234(AbstractC0053.m148(i2, "endIndex > string.length: ", " > "), str.length());
        } else {
            if (charset.equals(AbstractC5131.f14688)) {
                m11499(i, i2, str);
                return;
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            bytes.getClass();
            write(bytes, 0, bytes.length);
        }
    }

    @Override // p005.InterfaceC6116
    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final InputStream mo11497() {
        return new C6100(this, 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final void m11498(String str) {
        str.getClass();
        m11499(0, str.length(), str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final void m11499(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            C5880.m11232(AbstractC6133.m11556(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            C5880.m11232(AbstractC6133.m11559(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            C5880.m11234(AbstractC0053.m148(i2, "endIndex > string.length: ", " > "), str.length());
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                C6104 c6104M11469 = m11469(1);
                byte[] bArr = c6104M11469.f16678;
                int i3 = c6104M11469.f16676 - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = c6104M11469.f16676;
                int i6 = (i3 + i) - i5;
                c6104M11469.f16676 = i5 + i6;
                this.f16656 += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    C6104 c6104M114692 = m11469(2);
                    byte[] bArr2 = c6104M114692.f16678;
                    int i7 = c6104M114692.f16676;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c6104M114692.f16676 = i7 + 2;
                    this.f16656 += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C6104 c6104M114693 = m11469(3);
                    byte[] bArr3 = c6104M114693.f16678;
                    int i8 = c6104M114693.f16676;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | Opcodes.SHL_INT_LIT8);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c6104M114693.f16676 = i8 + 3;
                    this.f16656 += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m11474(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C6104 c6104M114694 = m11469(4);
                        byte[] bArr4 = c6104M114694.f16678;
                        int i11 = c6104M114694.f16676;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        c6104M114694.f16676 = i11 + 4;
                        this.f16656 += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p005.InterfaceC6109
    public final void close() {
    }

    @Override // p005.InterfaceC6117, p005.InterfaceC6109, java.io.Flushable
    public final void flush() {
    }

    @Override // p005.InterfaceC6116, p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6098 mo11482() {
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C6104 c6104M11469 = m11469(1);
            int iMin = Math.min(i, 8192 - c6104M11469.f16676);
            byteBuffer.get(c6104M11469.f16678, c6104M11469.f16676, iMin);
            i -= iMin;
            c6104M11469.f16676 += iMin;
        }
        this.f16656 += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C6104 c6104 = this.f16657;
        if (c6104 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c6104.f16676 - c6104.f16677);
        byteBuffer.put(c6104.f16678, c6104.f16677, iMin);
        int i = c6104.f16677 + iMin;
        c6104.f16677 = i;
        this.f16656 -= (long) iMin;
        if (i == c6104.f16676) {
            this.f16657 = c6104.m11507();
            AbstractC6108.m11512(c6104);
        }
        return iMin;
    }

    @Override // p005.InterfaceC6117
    public final InterfaceC6117 write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }
}
