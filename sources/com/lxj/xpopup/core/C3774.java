package com.lxj.xpopup.core;

import com.lxj.xpopup.widget.InterfaceC3788;
import p275.C8350;

/* JADX INFO: renamed from: com.lxj.xpopup.core.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3774 implements InterfaceC3788 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3775 f11800;

    public /* synthetic */ C3774(AbstractC3775 abstractC3775) {
        this.f11800 = abstractC3775;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m8111(float f) {
        AbstractC3780 abstractC3780 = (AbstractC3780) this.f11800;
        C3783 c3783 = abstractC3780.popupInfo;
        if (c3783 == null) {
            return;
        }
        c3783.getClass();
        abstractC3780.popupInfo.getClass();
        C8350 c8350 = abstractC3780.shadowBgAnimator;
        abstractC3780.setBackgroundColor(((Integer) c8350.f23032.evaluate(f, 0, Integer.valueOf(c8350.f23031))).intValue());
    }
}
