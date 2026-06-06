package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;
import p164.C7660;

/* JADX INFO: renamed from: androidx.core.view.飘花落叶言子哲苏楪兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C2241 extends C2240 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final C2225 f6535 = C2225.m4053(null, WindowInsets.CONSUMED);

    public C2241(C2225 c2225, WindowInsets windowInsets) {
        super(c2225, windowInsets);
    }

    @Override // androidx.core.view.C2222, androidx.core.view.C2238
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public boolean mo4035(int i) {
        return this.f6507.isVisible(AbstractC2227.m4090(i));
    }

    @Override // androidx.core.view.C2222, androidx.core.view.C2238
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public C7660 mo4042(int i) {
        return C7660.m12896(this.f6507.getInsets(AbstractC2227.m4090(i)));
    }

    @Override // androidx.core.view.C2222, androidx.core.view.C2238
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public C7660 mo4043(int i) {
        return C7660.m12896(this.f6507.getInsetsIgnoringVisibility(AbstractC2227.m4090(i)));
    }

    public C2241(C2225 c2225, C2241 c2241) {
        super(c2225, c2241);
    }

    @Override // androidx.core.view.C2222, androidx.core.view.C2238
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo4031(View view) {
    }
}
