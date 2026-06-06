package kotlinx.coroutines;

/* JADX INFO: renamed from: kotlinx.coroutines.飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5419 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ThreadLocal f15059 = new ThreadLocal();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static AbstractC5393 m10515() {
        ThreadLocal threadLocal = f15059;
        AbstractC5393 abstractC5393 = (AbstractC5393) threadLocal.get();
        if (abstractC5393 != null) {
            return abstractC5393;
        }
        C5442 c5442 = new C5442(Thread.currentThread());
        threadLocal.set(c5442);
        return c5442;
    }
}
