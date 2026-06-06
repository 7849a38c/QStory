package androidx.window.layout;

import android.os.Build;
import p134.C7504;
import p134.C7507;
import p134.InterfaceC7505;
import p253.AbstractC8186;

/* JADX INFO: renamed from: androidx.window.layout.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2593 implements InterfaceC2591 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7505 f7774;

    public C2593() {
        this.f7774 = Build.VERSION.SDK_INT >= 34 ? C7504.f20380 : C7507.f20383;
        AbstractC8186.m13669(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
