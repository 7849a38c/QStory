package p005;

import com.bumptech.glide.AbstractC3055;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6100 extends InputStream {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6116 f16659;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16660;

    public /* synthetic */ C6100(InterfaceC6116 interfaceC6116, int i) {
        this.f16660 = i;
        this.f16659 = interfaceC6116;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i = this.f16660;
        InterfaceC6116 interfaceC6116 = this.f16659;
        switch (i) {
            case 0:
                return (int) Math.min(((C6098) interfaceC6116).f16656, 2147483647L);
            default:
                C6105 c6105 = (C6105) interfaceC6116;
                if (!c6105.f16681) {
                    return (int) Math.min(c6105.f16680.f16656, 2147483647L);
                }
                C5880.m11229("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f16660) {
            case 0:
                break;
            default:
                ((C6105) this.f16659).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.f16660;
        InterfaceC6116 interfaceC6116 = this.f16659;
        switch (i) {
            case 0:
                C6098 c6098 = (C6098) interfaceC6116;
                if (c6098.f16656 > 0) {
                    return c6098.readByte() & DefaultClassResolver.NAME;
                }
                return -1;
            default:
                C6105 c6105 = (C6105) interfaceC6116;
                C6098 c60982 = c6105.f16680;
                if (c6105.f16681) {
                    C5880.m11229("closed");
                    return 0;
                }
                if (c60982.f16656 == 0 && c6105.f16682.mo10875(c60982, 8192L) == -1) {
                    return -1;
                }
                return c60982.readByte() & DefaultClassResolver.NAME;
        }
    }

    public final String toString() {
        int i = this.f16660;
        InterfaceC6116 interfaceC6116 = this.f16659;
        switch (i) {
            case 0:
                return ((C6098) interfaceC6116) + ".inputStream()";
            default:
                return ((C6105) interfaceC6116) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.f16660) {
            case 1:
                outputStream.getClass();
                C6105 c6105 = (C6105) this.f16659;
                C6098 c6098 = c6105.f16680;
                if (c6105.f16681) {
                    C5880.m11229("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (c6098.f16656 == 0 && c6105.f16682.mo10875(c6098, 8192L) == -1) {
                        return j;
                    }
                    long j2 = c6098.f16656;
                    j += j2;
                    AbstractC3055.m6628(j2, 0L, j2);
                    C6104 c6104 = c6098.f16657;
                    while (j2 > 0) {
                        c6104.getClass();
                        int iMin = (int) Math.min(j2, c6104.f16676 - c6104.f16677);
                        outputStream.write(c6104.f16678, c6104.f16677, iMin);
                        int i = c6104.f16677 + iMin;
                        c6104.f16677 = i;
                        long j3 = iMin;
                        c6098.f16656 -= j3;
                        j2 -= j3;
                        if (i == c6104.f16676) {
                            C6104 c6104M11507 = c6104.m11507();
                            c6098.f16657 = c6104M11507;
                            AbstractC6108.m11512(c6104);
                            c6104 = c6104M11507;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    private final void m11500() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f16660;
        InterfaceC6116 interfaceC6116 = this.f16659;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((C6098) interfaceC6116).read(bArr, i, i2);
            default:
                C6105 c6105 = (C6105) interfaceC6116;
                C6098 c6098 = c6105.f16680;
                if (!c6105.f16681) {
                    AbstractC3055.m6628(bArr.length, i, i2);
                    if (c6098.f16656 == 0 && c6105.f16682.mo10875(c6098, 8192L) == -1) {
                        return -1;
                    }
                    return c6098.read(bArr, i, i2);
                }
                C5880.m11229("closed");
                return 0;
        }
    }
}
