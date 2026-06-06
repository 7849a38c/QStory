package androidx.compose.foundation.text.contextmenu.internal;

import p052.InterfaceC6539;

/* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0813 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f2317;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2318;

    public /* synthetic */ RunnableC0813(Object obj, int i) {
        this.f2318 = i;
        this.f2317 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2318;
        Object obj = this.f2317;
        switch (i) {
            case 0:
                AndroidTextContextMenuToolbarProvider$showTextContextMenu$2.invokeSuspend$lambda$2((C0814) obj);
                break;
            default:
                ((InterfaceC6539) obj).invoke();
                break;
        }
    }
}
