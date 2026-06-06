package p229;

import com.kongzue.dialogx.interfaces.RunnableC3741;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p005.C6102;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲苏兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC8040 implements ThreadFactory {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f22210;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22212;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ThreadFactoryC8041 f22213;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AtomicInteger f22209 = new AtomicInteger();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8039 f22211 = C8039.f22208;

    public ThreadFactoryC8040(ThreadFactoryC8041 threadFactoryC8041, String str, boolean z) {
        this.f22213 = threadFactoryC8041;
        this.f22212 = str;
        this.f22210 = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        RunnableC3741 runnableC3741 = new RunnableC3741(this, 15, runnable);
        this.f22213.getClass();
        C6102 c6102 = new C6102(runnableC3741);
        c6102.setName("glide-" + this.f22212 + "-thread-" + this.f22209.getAndIncrement());
        return c6102;
    }
}
