package androidx.compose.ui.viewinterop;

import p052.InterfaceC6539;

/* JADX INFO: renamed from: androidx.compose.ui.viewinterop.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2078 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6539 f6173;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f6174;

    public /* synthetic */ RunnableC2078(InterfaceC6539 interfaceC6539, int i) {
        this.f6174 = i;
        this.f6173 = interfaceC6539;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6174;
        InterfaceC6539 interfaceC6539 = this.f6173;
        switch (i) {
            case 0:
                interfaceC6539.invoke();
                break;
            default:
                interfaceC6539.invoke();
                break;
        }
    }
}
