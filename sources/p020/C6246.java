package p020;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import p015.C6219;
import p017.AbstractC6235;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6246 extends AbstractC6248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f17208;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f17209;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ C6249 f17210;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6246(C6249 c6249, C6219 c6219) {
        super(c6249, c6219);
        c6219.getClass();
        this.f17210 = c6249;
        this.f17208 = -1L;
        this.f17209 = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM11708;
        if (this.f17216) {
            return;
        }
        if (this.f17209) {
            TimeZone timeZone = AbstractC6235.f17189;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zM11708 = AbstractC6235.m11708(this, 100);
            } catch (IOException unused) {
                zM11708 = false;
            }
            if (!zM11708) {
                this.f17210.f17222.mo11602();
                m11726(C6249.f17218);
            }
        }
        this.f17216 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
    
        if (r16.f17209 == false) goto L46;
     */
    @Override // p020.AbstractC6248, p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo10875(p005.C6098 r17, long r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p020.C6246.mo10875(飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏, long):long");
    }
}
