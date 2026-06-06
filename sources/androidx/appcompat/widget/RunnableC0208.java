package androidx.appcompat.widget;

import android.view.View;
import p190.InterfaceC7792;
import p190.MenuC7797;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0208 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C0197 f810;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C0203 f811;

    public RunnableC0208(C0197 c0197, C0203 c0203) {
        this.f810 = c0197;
        this.f811 = c0203;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC7792 interfaceC7792;
        C0197 c0197 = this.f810;
        MenuC7797 menuC7797 = c0197.f795;
        if (menuC7797 != null && (interfaceC7792 = menuC7797.f21262) != null) {
            interfaceC7792.mo203(menuC7797);
        }
        View view = (View) c0197.f790;
        if (view != null && view.getWindowToken() != null) {
            C0203 c0203 = this.f811;
            if (c0203.m13104()) {
                c0197.f784 = c0203;
            } else if (c0203.f21185 != null) {
                c0203.m13103(0, 0, false, false);
                c0197.f784 = c0203;
            }
        }
        c0197.f782 = null;
    }
}
