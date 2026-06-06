package p305;

import androidx.fragment.app.C2358;
import com.google.android.material.button.MaterialButton;
import p033.AbstractC6321;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8651 extends AbstractC6321 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f24335;

    public C8651(int i) {
        this.f24335 = i;
    }

    @Override // p033.AbstractC6321
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public final void mo7073(InterfaceC8624 interfaceC8624, float f) {
        C8648 c8648 = (C8648) interfaceC8624;
        float[] fArr = c8648.f24305;
        if (fArr != null) {
            int i = this.f24335;
            if (fArr[i] != f) {
                fArr[i] = f;
                InterfaceC8650 interfaceC8650 = c8648.f24306;
                if (interfaceC8650 != null) {
                    float fM14324 = c8648.m14324();
                    MaterialButton materialButton = (MaterialButton) ((C2358) interfaceC8650).f6985;
                    int i2 = (int) (fM14324 * 0.11f);
                    if (materialButton.f10091 != i2) {
                        materialButton.f10091 = i2;
                        materialButton.m7058();
                        materialButton.invalidate();
                    }
                }
                c8648.invalidateSelf();
            }
        }
    }

    @Override // p033.AbstractC6321
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final float mo7074(InterfaceC8624 interfaceC8624) {
        float[] fArr = ((C8648) interfaceC8624).f24305;
        if (fArr != null) {
            return fArr[this.f24335];
        }
        return 0.0f;
    }
}
