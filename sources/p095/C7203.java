package p095;

import kotlin.coroutines.InterfaceC4359;
import kotlinx.coroutines.AbstractC5387;

/* JADX INFO: renamed from: 飘花落叶言世苏哲楪子兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7203 extends AbstractC5387 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C7203 f19227;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public ExecutorC7205 f19228;

    static {
        int i = AbstractC7213.f19266;
        int i2 = AbstractC7213.f19265;
        long j = AbstractC7213.f19264;
        String str = AbstractC7213.f19268;
        C7203 c7203 = new C7203();
        c7203.f19228 = new ExecutorC7205(i, i2, j, str);
        f19227 = c7203;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.AbstractC5431
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // kotlinx.coroutines.AbstractC5431
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo3448(InterfaceC4359 interfaceC4359, Runnable runnable) {
        ExecutorC7205.m12415(this.f19228, runnable, 6);
    }

    @Override // kotlinx.coroutines.AbstractC5431
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo10340(InterfaceC4359 interfaceC4359, Runnable runnable) {
        ExecutorC7205.m12415(this.f19228, runnable, 2);
    }
}
