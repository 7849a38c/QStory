package p191;

import com.bumptech.glide.AbstractC3056;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC7799 implements ThreadFactory {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AtomicInteger f21273;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f21274;

    public ThreadFactoryC7799(int i) {
        this.f21274 = i;
        switch (i) {
            case 1:
                this.f21273 = new AtomicInteger(1);
                break;
            default:
                this.f21273 = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.f21274;
        AtomicInteger atomicInteger = this.f21273;
        switch (i) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + atomicInteger.getAndIncrement());
                return thread;
            default:
                AbstractC3056.m6668(-3540650170991791795L);
                runnable.getClass();
                return new Thread(runnable, AbstractC3056.m6668(-3540650145221988019L) + atomicInteger.getAndIncrement());
        }
    }
}
