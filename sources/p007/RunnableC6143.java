package p007;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6143 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ View f16757;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Drawable f16758;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16759;

    public /* synthetic */ RunnableC6143(View view, Drawable drawable, int i) {
        this.f16759 = i;
        this.f16757 = view;
        this.f16758 = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16759;
        Drawable drawable = this.f16758;
        View view = this.f16757;
        switch (i) {
            case 0:
                view.animate().alpha(1.0f).setDuration(300L).withEndAction(new RunnableC6143(view, drawable, 2)).start();
                break;
            case 1:
                view.animate().alpha(1.0f).setDuration(300L).withEndAction(new RunnableC6143(view, drawable, 3)).start();
                break;
            case 2:
                view.setBackground(drawable);
                break;
            default:
                view.setBackground(drawable);
                break;
        }
    }
}
