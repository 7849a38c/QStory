package p232;

import androidx.compose.foundation.lazy.layout.C0734;
import p222.AbstractC7984;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8062 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8063 f22249;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ boolean f22250;

    public RunnableC8062(C8063 c8063, boolean z) {
        this.f22249 = c8063;
        this.f22250 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC7984.m13433();
        C0734 c0734 = this.f22249.f22251;
        boolean z = c0734.f2071;
        boolean z2 = this.f22250;
        c0734.f2071 = z2;
        if (z != z2) {
            ((C8058) c0734.f2070).mo6746(z2);
        }
    }
}
