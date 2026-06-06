package kotlinx.coroutines;

/* JADX INFO: renamed from: kotlinx.coroutines.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5388 extends AbstractRunnableC5391 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Runnable f15018;

    public C5388(long j, Runnable runnable) {
        super(j);
        this.f15018 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15018.run();
    }

    @Override // kotlinx.coroutines.AbstractRunnableC5391
    public final String toString() {
        return super.toString() + this.f15018;
    }
}
