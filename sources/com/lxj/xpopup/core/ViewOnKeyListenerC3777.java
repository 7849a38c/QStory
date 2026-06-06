package com.lxj.xpopup.core;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: com.lxj.xpopup.core.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC3777 implements View.OnKeyListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3775 f11802;

    public ViewOnKeyListenerC3777(AbstractC3775 abstractC3775) {
        this.f11802 = abstractC3775;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return this.f11802.processKeyEvent(i, keyEvent);
    }
}
