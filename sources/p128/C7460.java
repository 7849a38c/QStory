package p128;

import android.view.ViewGroup;
import kotlin.reflect.jvm.internal.AbstractC5061;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7460 extends AbstractC7471 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ViewGroup f20201;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public boolean f20202 = false;

    public C7460(ViewGroup viewGroup) {
        this.f20201 = viewGroup;
    }

    @Override // p128.AbstractC7471, p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void mo12639() {
        AbstractC5061.m10017(this.f20201, true);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void mo12640(AbstractC7479 abstractC7479) {
        if (!this.f20202) {
            AbstractC5061.m10017(this.f20201, false);
        }
        abstractC7479.mo12649(this);
    }

    @Override // p128.AbstractC7471, p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void mo12641(AbstractC7479 abstractC7479) {
        AbstractC5061.m10017(this.f20201, false);
        this.f20202 = true;
    }

    @Override // p128.AbstractC7471, p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo12642() {
        AbstractC5061.m10017(this.f20201, false);
    }
}
