package p144;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7544 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C7546 f20433;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f20434;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f20435;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f20436;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f20437;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC0455 f20438;

    public AbstractC7544(AbstractC0455 abstractC0455, boolean z) {
        abstractC0455.getClass();
        this.f20438 = abstractC0455;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f20437 = emptyList;
        this.f20436 = emptyList;
        this.f20435 = z;
        this.f20434 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public abstract void mo66(C7547 c7547);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public abstract void mo67(C7547 c7547);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public abstract void mo68();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract void mo69();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m12736() {
        C7546 c7546 = this.f20433;
        if (c7546 == null || c7546.f20442) {
            return this.f20434;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m12737() {
        C7546 c7546 = this.f20433;
        if (c7546 == null || c7546.f20442) {
            return this.f20435;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m12738() {
        C7546 c7546 = this.f20433;
        if (c7546 == null || !c7546.f20440.remove(this)) {
            return;
        }
        C7550 c7550 = c7546.f20441;
        c7550.getClass();
        if (equals(c7550.f20450)) {
            if (c7550.f20459 == -1) {
                mo69();
            }
            c7550.f20450 = null;
            c7550.f20459 = 0;
            c7550.f20458 = null;
        }
        c7550.f20452.remove(this);
        c7550.f20451.remove(this);
        this.f20433 = null;
        c7550.m12746();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m12740(boolean z) {
        C7550 c7550;
        if (this.f20435 == z) {
            return;
        }
        this.f20435 = z;
        C7546 c7546 = this.f20433;
        if (c7546 == null || (c7550 = c7546.f20441) == null) {
            return;
        }
        c7550.m12746();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public void m12739() {
    }
}
