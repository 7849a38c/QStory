package p007;

import android.view.View;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6139 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Ref$ObjectRef f16734;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6140 f16735;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16736;

    public /* synthetic */ RunnableC6139(Ref$ObjectRef ref$ObjectRef, C6140 c6140, int i) {
        this.f16736 = i;
        this.f16734 = ref$ObjectRef;
        this.f16735 = c6140;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16736;
        C6140 c6140 = this.f16735;
        Ref$ObjectRef ref$ObjectRef = this.f16734;
        switch (i) {
            case 0:
                AbstractComponentCallbacksC2338 abstractComponentCallbacksC2338 = (AbstractComponentCallbacksC2338) ref$ObjectRef.element;
                View view = abstractComponentCallbacksC2338.f6880;
                if (view != null) {
                    C6129 c6129 = C6129.f16714;
                    int i2 = c6140.f16739;
                    c6129.getClass();
                    C6129.m11526(i2, abstractComponentCallbacksC2338);
                } else if (view != null) {
                    view.postDelayed(new RunnableC6139(ref$ObjectRef, c6140, 1), 300L);
                }
                break;
            default:
                C6129 c61292 = C6129.f16714;
                AbstractComponentCallbacksC2338 abstractComponentCallbacksC23382 = (AbstractComponentCallbacksC2338) ref$ObjectRef.element;
                int i3 = c6140.f16739;
                c61292.getClass();
                C6129.m11526(i3, abstractComponentCallbacksC23382);
                break;
        }
    }
}
