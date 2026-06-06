package androidx.appcompat.widget;

import p190.C7795;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子兰世苏哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0142 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Toolbar f604;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f605;

    public /* synthetic */ RunnableC0142(Toolbar toolbar, int i) {
        this.f605 = i;
        this.f604 = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f605;
        Toolbar toolbar = this.f604;
        switch (i) {
            case 0:
                C0159 c0159 = toolbar.f522;
                C7795 c7795 = c0159 == null ? null : c0159.f643;
                if (c7795 != null) {
                    c7795.collapseActionView();
                }
                break;
            default:
                toolbar.m503();
                break;
        }
    }
}
