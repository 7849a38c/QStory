package p275;

import android.view.View;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏兰世子.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8348 extends AbstractC8351 {
    @Override // p275.AbstractC8351
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo13845() {
        View view = this.f23034;
        view.getTranslationX();
        view.getTranslationY();
        int i = AbstractC8349.f23030[this.f23033.ordinal()];
        if (i == 1) {
            view.setTranslationX(view.getTranslationX() + (-view.getRight()));
        } else if (i == 2) {
            view.setTranslationY(view.getTranslationY() + (-view.getBottom()));
        } else if (i == 3) {
            view.setTranslationX(view.getTranslationX() + (((View) view.getParent()).getMeasuredWidth() - view.getLeft()));
        } else if (i == 4) {
            view.setTranslationY(view.getTranslationY() + (((View) view.getParent()).getMeasuredHeight() - view.getTop()));
        }
        view.getTranslationX();
        view.getTranslationY();
    }
}
