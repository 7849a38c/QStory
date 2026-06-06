package p257;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8214 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8213 f22673;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22674;

    public /* synthetic */ C8214(C8213 c8213, int i) {
        this.f22674 = i;
        this.f22673 = c8213;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f22674;
        C8213 c8213 = this.f22673;
        switch (i) {
            case 0:
                ((C8235) c8213.f22672).f22740.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((C8235) c8213.f22672).f22740.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
