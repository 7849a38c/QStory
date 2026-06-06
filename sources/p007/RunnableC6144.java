package p007;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6144 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Drawable f16760;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ View f16761;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ ColorDrawable f16762;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16763;

    public /* synthetic */ RunnableC6144(View view, ColorDrawable colorDrawable, Drawable drawable, int i) {
        this.f16763 = i;
        this.f16761 = view;
        this.f16762 = colorDrawable;
        this.f16760 = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16763;
        Drawable drawable = this.f16760;
        ColorDrawable colorDrawable = this.f16762;
        View view = this.f16761;
        switch (i) {
            case 0:
                view.setBackground(colorDrawable);
                view.setAlpha(0.6f);
                view.postDelayed(new RunnableC6143(view, drawable, 1), 200L);
                break;
            default:
                view.setBackground(colorDrawable);
                view.setAlpha(0.6f);
                view.postDelayed(new RunnableC6143(view, drawable, 0), 200L);
                view.postDelayed(new RunnableC6144(view, colorDrawable, drawable, 0), 600L);
                break;
        }
    }
}
