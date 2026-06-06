package p005;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6110 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f16686;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Inflater f16687;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f16688;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6105 f16689;

    public C6110(C6105 c6105, Inflater inflater) {
        this.f16689 = c6105;
        this.f16687 = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f16686) {
            return;
        }
        this.f16687.end();
        this.f16686 = true;
        this.f16689.close();
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f16689.f16682.mo10874();
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        long j2;
        Inflater inflater = this.f16687;
        c6098.getClass();
        while (!this.f16686) {
            try {
                C6104 c6104M11469 = c6098.m11469(1);
                int iMin = (int) Math.min(8192L, 8192 - c6104M11469.f16676);
                boolean zNeedsInput = inflater.needsInput();
                C6105 c6105 = this.f16689;
                if (zNeedsInput && !c6105.m11510()) {
                    C6104 c6104 = c6105.f16680.f16657;
                    c6104.getClass();
                    int i = c6104.f16676;
                    int i2 = c6104.f16677;
                    int i3 = i - i2;
                    this.f16688 = i3;
                    inflater.setInput(c6104.f16678, i2, i3);
                }
                int iInflate = inflater.inflate(c6104M11469.f16678, c6104M11469.f16676, iMin);
                int i4 = this.f16688;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.f16688 -= remaining;
                    c6105.skip(remaining);
                }
                if (iInflate > 0) {
                    c6104M11469.f16676 += iInflate;
                    j2 = iInflate;
                    c6098.f16656 += j2;
                } else {
                    if (c6104M11469.f16677 == c6104M11469.f16676) {
                        c6098.f16657 = c6104M11469.m11507();
                        AbstractC6108.m11512(c6104M11469);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (c6105.m11510()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        C5880.m11233("closed");
        return 0L;
    }
}
