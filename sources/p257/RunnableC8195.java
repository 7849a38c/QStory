package p257;

import androidx.appcompat.app.RunnableC0062;
import com.kongzue.dialogx.interfaces.RunnableC3741;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8195 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ RunnableC3741 f22581;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22582;

    public /* synthetic */ RunnableC8195(RunnableC3741 runnableC3741, int i) {
        this.f22582 = i;
        this.f22581 = runnableC3741;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22582;
        RunnableC3741 runnableC3741 = this.f22581;
        switch (i) {
            case 0:
                C8217 c8217 = new C8217(5);
                C8196 c8196 = (C8196) runnableC3741.f11603;
                c8217.mo8079(c8196.f22592);
                c8196.m13697();
                long j = c8196.f22592.f22570;
                if (j > 0) {
                    c8196.f22584.postDelayed(new RunnableC0062(this, 27), j);
                }
                break;
            default:
                C8196 c81962 = (C8196) runnableC3741.f11603;
                if (c81962.f22592.f22578 > -1) {
                    c81962.m13699(null);
                }
                break;
        }
    }
}
