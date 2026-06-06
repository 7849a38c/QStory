package p257;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8206 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8213 f22647;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22648;

    public /* synthetic */ C8206(C8213 c8213, int i) {
        this.f22648 = i;
        this.f22647 = c8213;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f22648;
        C8213 c8213 = this.f22647;
        switch (i) {
            case 0:
                ((C8205) c8213.f22672).f22635.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((C8205) c8213.f22672).f22635.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
