package p357;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import p358.AbstractC8916;
import p358.C8913;
import p362.C8936;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏子世兰哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8910 extends AbstractC8907 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f25099;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f25100;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final boolean f25101;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final long f25102;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C8913 f25103;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8910(C8911 c8911) {
        C8936 c8936 = c8911.f25142;
        if (c8936 == null) {
            C5880.m11233("origin == null");
            throw null;
        }
        super(c8936.f25143, c8911);
        this.f25100 = 0L;
        this.f25102 = c8911.f25106;
        this.f25101 = c8911.f25104;
        this.f25103 = c8911.f25105;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static C8911 m14530() {
        C8911 c8911 = new C8911();
        Charset.defaultCharset();
        Charset.defaultCharset();
        c8911.f25106 = -1L;
        c8911.f25105 = AbstractC8916.f25108;
        c8911.f25104 = true;
        return c8911;
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (!m14531()) {
            return ((FilterInputStream) this).in.available();
        }
        m14532();
        this.f25103.getClass();
        return 0;
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f25101) {
            super.close();
        }
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.f25099 = this.f25100;
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (m14531()) {
            m14532();
            this.f25103.getClass();
            return -1;
        }
        long jMin = i2;
        long j = this.f25102;
        if (j >= 0) {
            jMin = Math.min(jMin, j - m14532());
        }
        return super.read(bArr, i, (int) jMin);
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.f25100 = this.f25099;
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        long j2 = this.f25102;
        if (j2 >= 0) {
            j = Math.min(j, j2 - m14532());
        }
        jSkip = super.skip(j);
        this.f25100 += jSkip;
        return jSkip;
    }

    public final String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    @Override // p357.AbstractC8907
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final synchronized void mo14529(int i) {
        if (i != -1) {
            try {
                this.f25100 += (long) i;
            } catch (Throwable th) {
                throw th;
            }
        }
        super.mo14529(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m14531() {
        long j = this.f25102;
        return j >= 0 && m14532() >= j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final synchronized long m14532() {
        return this.f25100;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8910(InputStream inputStream, long j) {
        C8911 c8911M14530 = m14530();
        c8911M14530.f25106 = Math.max(-1L, j);
        super(inputStream, c8911M14530);
        this.f25100 = 0L;
        this.f25102 = c8911M14530.f25106;
        this.f25101 = c8911M14530.f25104;
        this.f25103 = c8911M14530.f25105;
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // p357.AbstractC8907, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m14531()) {
            m14532();
            this.f25103.getClass();
            return -1;
        }
        return super.read();
    }
}
