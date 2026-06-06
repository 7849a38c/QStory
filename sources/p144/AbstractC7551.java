package p144;

import androidx.activity.C0031;
import kotlinx.coroutines.flow.C5266;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7551 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f20464;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C7546 f20465;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12748() {
        C7546 c7546 = this.f20465;
        if (c7546 == null) {
            C5880.m11233("This input is not added to any dispatcher.");
            return;
        }
        if (!this.f20464) {
            c7546.m12742(this, null);
        }
        if (c7546.f20442) {
            C7550 c7550 = c7546.f20441;
            C0031 c0031 = c7546.f20443;
            c7550.getClass();
            if (equals(c7550.f20458) && -1 == c7550.f20459) {
                AbstractC7544 abstractC7544M12745 = c7550.f20450;
                if (abstractC7544M12745 == null) {
                    abstractC7544M12745 = c7550.m12745(-1);
                }
                c7550.f20450 = null;
                c7550.f20459 = 0;
                c7550.f20458 = null;
                if (abstractC7544M12745 == null) {
                    c0031.f61.f51.run();
                } else {
                    abstractC7544M12745.mo68();
                }
                C5266 c5266 = c7550.f20455;
                c5266.getClass();
                c5266.m10307(null, C7554.f20470);
            }
        }
        this.f20464 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public void mo63(boolean z) {
    }
}
