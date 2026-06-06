package androidx.compose.ui.platform;

import p052.InterfaceC6539;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1892 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6539 f5555;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f5556;

    public /* synthetic */ RunnableC1892(InterfaceC6539 interfaceC6539, int i) {
        this.f5556 = i;
        this.f5555 = interfaceC6539;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5556;
        InterfaceC6539 interfaceC6539 = this.f5555;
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
