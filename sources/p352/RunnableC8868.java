package p352;

import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.AbstractC3056;
import p010.AbstractC6154;
import p257.C8204;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8868 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8204 f25004;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25005;

    public /* synthetic */ RunnableC8868(C8204 c8204, int i) {
        this.f25005 = i;
        this.f25004 = c8204;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f25005;
        C8204 c8204 = this.f25004;
        int i2 = 1;
        switch (i) {
            case 0:
                try {
                    Thread.sleep(5000L);
                    new Handler(Looper.getMainLooper()).post(new RunnableC8868(c8204, i2));
                } catch (Exception e) {
                    String strM6668 = AbstractC3056.m6668(-3540767131541196467L);
                    String str = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM6668, e.toString(), e, true);
                    return;
                }
                break;
            default:
                c8204.mo13702(true);
                break;
        }
    }
}
