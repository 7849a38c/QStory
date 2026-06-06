package com.lxj.xpopup.core;

/* JADX INFO: renamed from: com.lxj.xpopup.core.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3778 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3775 f11803;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f11804;

    public /* synthetic */ RunnableC3778(AbstractC3775 abstractC3775, int i) {
        this.f11804 = i;
        this.f11803 = abstractC3775;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11804;
        AbstractC3775 abstractC3775 = this.f11803;
        switch (i) {
            case 0:
                abstractC3775.delayDismiss(abstractC3775.getAnimationDuration() + 50);
                break;
            default:
                abstractC3775.dismiss();
                break;
        }
    }
}
