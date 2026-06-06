package p128;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.davemorrissey.labs.subscaleview.R;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7477 extends AnimatorListenerAdapter implements InterfaceC7481 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f20242 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final View f20243;

    public C7477(View view) {
        this.f20243 = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AbstractC7464.f20211.mo9904(this.f20243, 1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.f20242;
        View view = this.f20243;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        C7468 c7468 = AbstractC7464.f20211;
        c7468.mo9904(view, 1.0f);
        c7468.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f20243;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f20242 = true;
            view.setLayerType(2, null);
        }
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12639() {
        this.f20243.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo12642() {
        View view = this.f20243;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? AbstractC7464.f20211.mo9908(view) : 0.0f));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo12640(AbstractC7479 abstractC7479) {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo12661(AbstractC7479 abstractC7479) {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo12641(AbstractC7479 abstractC7479) {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo12675(AbstractC7479 abstractC7479) {
    }
}
