package p257;

import androidx.appcompat.app.RunnableC0062;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.RunnableC3741;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8200 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8196 f22598;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22599;

    public /* synthetic */ RunnableC8200(C8196 c8196, int i) {
        this.f22599 = i;
        this.f22598 = c8196;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22599;
        C8196 c8196 = this.f22598;
        switch (i) {
            case 0:
                AbstractC3737.m8043(new RunnableC3741(c8196, 17, c8196.f22592.f22580));
                break;
            default:
                C8194 c8194 = c8196.f22592;
                if (c8194.f22572 == null) {
                    c8194.f22572 = new C8213(c8196, 5);
                }
                c8194.f22572.m13725(c8194);
                AbstractC3737.m8042(c8196.m13698(null), new RunnableC0062(this, 26));
                break;
        }
    }
}
