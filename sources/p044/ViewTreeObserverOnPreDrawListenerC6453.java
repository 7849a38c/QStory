package p044;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪子兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnPreDrawListenerC6453 implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6454 f17700;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6452 f17701;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17702;

    public ViewTreeObserverOnPreDrawListenerC6453(C6452 c6452, int i, C6454 c6454) {
        this.f17701 = c6452;
        this.f17702 = i;
        this.f17700 = c6454;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C6452 c6452 = this.f17701;
        c6452.getViewTreeObserver().removeOnPreDrawListener(this);
        for (int i = 0; i < this.f17702; i++) {
            c6452.f17696.add(new C6454(this.f17700.f17711, c6452.f17697, c6452.f17698));
        }
        c6452.invalidate();
        return true;
    }
}
