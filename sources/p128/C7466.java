package p128;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import kotlin.reflect.jvm.internal.AbstractC5061;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7466 extends AnimatorListenerAdapter implements InterfaceC7481 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f20216;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ViewGroup f20218;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20219;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final View f20220;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean f20215 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f20217 = true;

    public C7466(View view, int i) {
        this.f20220 = view;
        this.f20219 = i;
        this.f20218 = (ViewGroup) view.getParent();
        m12662(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f20215 = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f20215) {
            AbstractC7464.m12659(this.f20220, this.f20219);
            ViewGroup viewGroup = this.f20218;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m12662(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            AbstractC7464.m12659(this.f20220, 0);
            ViewGroup viewGroup = this.f20218;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12639() {
        m12662(true);
        if (this.f20215) {
            return;
        }
        AbstractC7464.m12659(this.f20220, 0);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo12640(AbstractC7479 abstractC7479) {
        abstractC7479.mo12649(this);
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo12642() {
        m12662(false);
        if (this.f20215) {
            return;
        }
        AbstractC7464.m12659(this.f20220, this.f20219);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m12662(boolean z) {
        ViewGroup viewGroup;
        if (!this.f20217 || this.f20216 == z || (viewGroup = this.f20218) == null) {
            return;
        }
        this.f20216 = z;
        AbstractC5061.m10017(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f20215) {
            AbstractC7464.m12659(this.f20220, this.f20219);
            ViewGroup viewGroup = this.f20218;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m12662(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo12661(AbstractC7479 abstractC7479) {
    }

    @Override // p128.InterfaceC7481
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo12641(AbstractC7479 abstractC7479) {
    }
}
