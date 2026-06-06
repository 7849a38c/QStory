package p257;

import androidx.lifecycle.Lifecycle$State;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8220 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8219 f22694;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22695;

    public /* synthetic */ RunnableC8220(C8219 c8219, int i) {
        this.f22695 = i;
        this.f22694 = c8219;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22695;
        C8219 c8219 = this.f22694;
        switch (i) {
            case 0:
                c8219.f22683.setY(c8219.f22685.getHeight());
                C8223 c8223 = c8219.f22691;
                if (c8223.f22704 == null) {
                    c8223.f22704 = new C8213(c8219, 2);
                }
                c8223.f22704.m13724(c8223.f22701);
                c8223.m8059(Lifecycle$State.RESUMED);
                break;
            default:
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = c8219.f22685;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.setVisibility(8);
                }
                AbstractC3737.m8044(c8219.f22691.m8068());
                break;
        }
    }
}
