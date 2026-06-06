package p257;

import android.graphics.Rect;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3744;
import com.kongzue.dialogx.util.views.ActivityScreenShotImageView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.InterfaceC3756;
import com.kongzue.dialogx.util.views.InterfaceC3759;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8228 implements InterfaceC3756, InterfaceC3744, InterfaceC3759 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C8219 f22715;

    public /* synthetic */ C8228(C8219 c8219) {
        this.f22715 = c8219;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void m13734(float f) {
        int iM8062;
        C8219 c8219 = this.f22715;
        C8223 c8223 = c8219.f22691;
        ActivityScreenShotImageView activityScreenShotImageView = c8219.f22686;
        float top2 = f + c8219.f22683.getTop();
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = c8219.f22685;
        float height = 1.0f - ((dialogXBaseRelativeLayout.getHeight() - top2) * 2.0E-5f);
        activityScreenShotImageView.setScale(height <= 1.0f ? height : 1.0f);
        float fM13733 = c8223.m13733();
        float f2 = c8223.f22702;
        if (f2 < 0.0f) {
            if (f2 == -2.0f) {
                iM8062 = c8223.m13733();
            } else {
                f2 = c8223.f22703;
                if (f2 < 0.0f) {
                    iM8062 = c8223.m8062(15.0f);
                }
            }
            f2 = iM8062;
        }
        activityScreenShotImageView.setRadius(((f2 - fM13733) * ((dialogXBaseRelativeLayout.getHeight() - top2) / dialogXBaseRelativeLayout.getHeight())) + fM13733);
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3744
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo8076(Rect rect) {
        C8219 c8219 = this.f22715;
        c8219.f22693.set(rect);
        c8219.m13728();
        if (c8219.f22690 || c8219.m13729() == 0.0f) {
            return;
        }
        c8219.f22683.setY(c8219.m13729());
    }

    @Override // com.kongzue.dialogx.util.views.InterfaceC3756
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public boolean mo8096() {
        C8223 c8223 = this.f22715.f22691;
        int i = 1;
        if (c8223.f11580) {
            AbstractC3737.m8043(new RunnableC8230(c8223, i));
        }
        return true;
    }
}
