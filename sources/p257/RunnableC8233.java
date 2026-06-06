package p257;

import androidx.compose.animation.core.C0325;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8233 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8229 f22733;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22734;

    public /* synthetic */ RunnableC8233(C8229 c8229, int i) {
        this.f22734 = i;
        this.f22733 = c8229;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22734;
        C8229 c8229 = this.f22733;
        switch (i) {
            case 0:
                C0325 c0325 = c8229.f22718;
                if (c0325 != null) {
                    c0325.m992();
                }
                break;
            default:
                C0325 c03252 = c8229.f22718;
                if (c03252 != null) {
                    c03252.m978(null);
                    break;
                }
                break;
        }
    }
}
