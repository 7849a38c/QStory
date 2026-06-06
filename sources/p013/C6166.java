package p013;

import androidx.compose.foundation.lazy.layout.C0734;
import java.io.IOException;
import java.net.ProtocolException;
import p005.C6096;
import p005.C6098;
import p005.InterfaceC6109;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6166 implements InterfaceC6109 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f16822;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f16823;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ C0734 f16824;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f16825;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f16826;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final long f16827;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final boolean f16828;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6109 f16829;

    public C6166(C0734 c0734, InterfaceC6109 interfaceC6109, long j, boolean z) {
        interfaceC6109.getClass();
        this.f16824 = c0734;
        this.f16829 = interfaceC6109;
        this.f16827 = j;
        this.f16828 = z;
        this.f16825 = z;
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f16826) {
            return;
        }
        this.f16826 = true;
        long j = this.f16827;
        if (j != -1 && this.f16822 != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            m11599();
            m11598(null);
        } catch (IOException e) {
            IOException iOExceptionM11598 = m11598(e);
            iOExceptionM11598.getClass();
            throw iOExceptionM11598;
        }
    }

    @Override // p005.InterfaceC6109, java.io.Flushable
    public final void flush() throws IOException {
        try {
            m11597();
        } catch (IOException e) {
            IOException iOExceptionM11598 = m11598(e);
            iOExceptionM11598.getClass();
            throw iOExceptionM11598;
        }
    }

    public final String toString() {
        return C6166.class.getSimpleName() + '(' + this.f16829 + ')';
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) throws IOException {
        if (this.f16826) {
            C5880.m11233("closed");
            return;
        }
        long j2 = this.f16827;
        if (j2 != -1 && this.f16822 + j > j2) {
            throw new ProtocolException("expected " + j2 + " bytes but received " + (this.f16822 + j));
        }
        try {
            if (this.f16825) {
                this.f16825 = false;
            }
            this.f16829.mo10876(c6098, j);
            this.f16822 += j;
        } catch (IOException e) {
            IOException iOExceptionM11598 = m11598(e);
            iOExceptionM11598.getClass();
            throw iOExceptionM11598;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11597() {
        this.f16829.flush();
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10877() {
        return this.f16829.mo10877();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final IOException m11598(IOException iOException) {
        if (this.f16823) {
            return iOException;
        }
        this.f16823 = true;
        return C0734.m1526(this.f16824, this.f16828, iOException, 4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11599() {
        this.f16829.close();
    }
}
