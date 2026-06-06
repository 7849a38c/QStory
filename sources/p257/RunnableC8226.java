package p257;

import androidx.appcompat.app.RunnableC0062;
import androidx.compose.animation.core.C0325;
import androidx.lifecycle.Lifecycle$State;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8226 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C0325 f22711;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22712;

    public /* synthetic */ RunnableC8226(C0325 c0325, int i) {
        this.f22712 = i;
        this.f22711 = c0325;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxRelativeLayout maxRelativeLayout;
        int i = this.f22712;
        C0325 c0325 = this.f22711;
        switch (i) {
            case 0:
                C8229 c8229 = (C8229) c0325.f1093;
                if (c8229.f22723 == null) {
                    c8229.f22723 = new C8213(c0325, 1);
                }
                C8213 c8213 = c8229.f22723;
                if (c8213 != null) {
                    if (c8213 == null) {
                        c8229.f22723 = new C8213(c0325, 1);
                    }
                    c8229.f22723.m13724(c8229);
                }
                C0325 c03252 = c8229.f22718;
                if (c03252 != null && (maxRelativeLayout = (MaxRelativeLayout) c03252.f1096) != null) {
                    maxRelativeLayout.setVisibility(0);
                }
                c8229.m8059(Lifecycle$State.RESUMED);
                break;
            default:
                C8229 c82292 = (C8229) c0325.f1093;
                if (c82292.f22723 == null) {
                    c82292.f22723 = new C8213(c0325, 1);
                }
                c82292.f22723.m13725(c82292);
                AbstractC3737.m8042(c0325.m962(null), new RunnableC0062(this, 20));
                break;
        }
    }
}
