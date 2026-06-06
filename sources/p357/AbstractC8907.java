package p357;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.zip.C5582;
import p355.C8890;
import p358.C8913;
import p358.InterfaceC8915;
import p377.AbstractC8982;

/* JADX INFO: renamed from: 飘花落叶言苏子世兰哲楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8907 extends FilterInputStream {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC8915 f25095;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C8913 f25096;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public volatile boolean f25097;

    public AbstractC8907(C5582 c5582) {
        super(c5582);
        this.f25095 = new C8890(3);
        this.f25096 = C8913.f25107;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (((FilterInputStream) this).in == null || this.f25097) {
            return 0;
        }
        try {
            return ((FilterInputStream) this).in.available();
        } catch (IOException e) {
            this.m14528(e);
            return 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = AbstractC8982.f25234;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                m14528(e);
            } catch (Exception e2) {
                m14528(new IOException(e2));
            }
        }
        this.f25097 = true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        if (((FilterInputStream) this).in != null) {
            ((FilterInputStream) this).in.mark(i);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in != null && ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        try {
            int i = ((FilterInputStream) this).in.read();
            mo14529(i != -1 ? 1 : -1);
            return i;
        } catch (IOException e) {
            m14528(e);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e) {
            m14528(e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        try {
            return ((FilterInputStream) this).in.skip(j);
        } catch (IOException e) {
            this.m14528(e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14528(IOException iOException) {
        this.f25095.accept(iOException);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void mo14529(int i) {
        this.f25096.getClass();
    }

    public AbstractC8907(InputStream inputStream, C8911 c8911) {
        super(inputStream);
        this.f25095 = new C8890(3);
        this.f25096 = C8913.f25107;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        try {
            byte[] bArr2 = AbstractC8982.f25234;
            int i = ((FilterInputStream) this).in.read(bArr);
            mo14529(i);
            return i;
        } catch (IOException e) {
            m14528(e);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            mo14529(i3);
            return i3;
        } catch (IOException e) {
            m14528(e);
            return -1;
        }
    }
}
