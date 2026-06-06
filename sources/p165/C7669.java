package p165;

import android.view.View;
import p033.AbstractC6321;
import p305.InterfaceC8624;

/* JADX INFO: renamed from: 飘花落叶言子哲苏世兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7669 extends AbstractC6321 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f20831;

    public /* synthetic */ C7669(int i) {
        this.f20831 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033.AbstractC6321
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public final void mo7073(InterfaceC8624 interfaceC8624, float f) {
        switch (this.f20831) {
            case 0:
                ((View) interfaceC8624).setAlpha(f);
                break;
            case 1:
                ((View) interfaceC8624).setScaleX(f);
                break;
            case 2:
                ((View) interfaceC8624).setScaleY(f);
                break;
            case 3:
                ((View) interfaceC8624).setRotation(f);
                break;
            case 4:
                ((View) interfaceC8624).setRotationX(f);
                break;
            default:
                ((View) interfaceC8624).setRotationY(f);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033.AbstractC6321
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final float mo7074(InterfaceC8624 interfaceC8624) {
        switch (this.f20831) {
            case 0:
                return ((View) interfaceC8624).getAlpha();
            case 1:
                return ((View) interfaceC8624).getScaleX();
            case 2:
                return ((View) interfaceC8624).getScaleY();
            case 3:
                return ((View) interfaceC8624).getRotation();
            case 4:
                return ((View) interfaceC8624).getRotationX();
            default:
                return ((View) interfaceC8624).getRotationY();
        }
    }
}
