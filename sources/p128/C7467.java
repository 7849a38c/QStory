package p128;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC2270;
import com.davemorrissey.labs.subscaleview.R;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7467 extends AnimatorListenerAdapter implements InterfaceC7481 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ C7476 f20221;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f20222 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final View f20223;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final View f20224;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ViewGroup f20225;

    public C7467(C7476 c7476, ViewGroup viewGroup, View view, View view2) {
        this.f20221 = c7476;
        this.f20225 = viewGroup;
        this.f20224 = view;
        this.f20223 = view2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        m12663();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f20225.getOverlay().remove(this.f20224);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f20224;
        if (view.getParent() == null) {
            AbstractC2270.m4228(this.f20225, view);
        } else {
            this.f20221.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.f20223;
            View view2 = this.f20224;
            view.setTag(R.id.save_overlay_view, view2);
            AbstractC2270.m4228(this.f20225, view2);
            this.f20222 = true;
        }
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo12640(AbstractC7479 abstractC7479) {
        abstractC7479.mo12649(this);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo12641(AbstractC7479 abstractC7479) {
        if (this.f20222) {
            m12663();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m12663() {
        this.f20223.setTag(R.id.save_overlay_view, null);
        this.f20225.getOverlay().remove(this.f20224);
        this.f20222 = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m12663();
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12639() {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo12642() {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo12661(AbstractC7479 abstractC7479) {
    }
}
