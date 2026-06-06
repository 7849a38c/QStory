package p257;

import android.animation.ValueAnimator;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8199 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8213 f22596;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22597;

    public /* synthetic */ C8199(C8213 c8213, int i) {
        this.f22597 = i;
        this.f22596 = c8213;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f22597;
        C8213 c8213 = this.f22596;
        switch (i) {
            case 0:
                ((C8196) c8213.f22672).f22587.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = ((C8196) c8213.f22672).f22587;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.m8087(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
        }
    }
}
