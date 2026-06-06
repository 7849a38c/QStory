package p095;

import androidx.activity.AbstractC0053;
import kotlinx.coroutines.AbstractC5398;

/* JADX INFO: renamed from: 飘花落叶言世苏哲楪子兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7212 extends AbstractRunnableC7208 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Runnable f19262;

    public C7212(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f19262 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19262.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f19262;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC5398.m10497(runnable));
        sb.append(", ");
        sb.append(this.f19253);
        sb.append(", ");
        return AbstractC0053.m155(sb, this.f19252 ? "Blocking" : "Non-blocking", ']');
    }
}
