package p038;

import com.kongzue.dialogx.interfaces.AbstractC3737;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p257.C8208;
import p257.RunnableC8211;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6397 extends TimerTask {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f17555;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17556;

    public /* synthetic */ C6397(Object obj, int i) {
        this.f17556 = i;
        this.f17555 = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = this.f17556;
        int i2 = 1;
        Object obj = this.f17555;
        switch (i) {
            case 0:
                ((AtomicBoolean) obj).set(true);
                break;
            default:
                AbstractC3737.m8043(new RunnableC8211((C8208) obj, i2));
                break;
        }
    }
}
