package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC2216;
import androidx.core.view.AbstractC2267;
import androidx.core.view.C2215;

/* JADX INFO: renamed from: androidx.activity.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C0044 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public void mo31(C0013 c0013, C0013 c00132, Window window, View view, boolean z, boolean z2) {
        c0013.getClass();
        c00132.getClass();
        window.getClass();
        view.getClass();
        AbstractC2267.m4220(window, false);
        window.setStatusBarColor(z ? c0013.f30 : c0013.f31);
        window.setNavigationBarColor(z2 ? c00132.f30 : c00132.f31);
        AbstractC2216 abstractC2216 = new C2215(window, view).f6497;
        abstractC2216.mo4003(!z);
        abstractC2216.mo4004(!z2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo32(Window window) {
    }
}
