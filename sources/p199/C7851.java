package p199;

import p203.C7874;
import p203.C7878;

/* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7851 extends AbstractC7849 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public C7878 f21497;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f21498;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public int f21499;

    public boolean getAllowsGoneWidget() {
        return this.f21497.f21789;
    }

    public int getMargin() {
        return this.f21497.f21788;
    }

    public int getType() {
        return this.f21498;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f21497.f21789 = z;
    }

    public void setDpMargin(int i) {
        this.f21497.f21788 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f21497.f21788 = i;
    }

    public void setType(int i) {
        this.f21498 = i;
    }

    @Override // p199.AbstractC7849
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo3911(C7874 c7874, boolean z) {
        int i = this.f21498;
        this.f21499 = i;
        if (z) {
            if (i == 5) {
                this.f21499 = 1;
            } else if (i == 6) {
                this.f21499 = 0;
            }
        } else if (i == 5) {
            this.f21499 = 0;
        } else if (i == 6) {
            this.f21499 = 1;
        }
        if (c7874 instanceof C7878) {
            ((C7878) c7874).f21790 = this.f21499;
        }
    }
}
