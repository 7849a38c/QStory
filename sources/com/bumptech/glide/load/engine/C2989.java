package com.bumptech.glide.load.engine;

import p193.C7823;
import p218.AbstractC7966;
import p218.C7965;
import p218.InterfaceC7967;
import p305.C8628;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2989 implements InterfaceC2988, InterfaceC7967 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C7823 f9459 = AbstractC7966.m13421(20, new C8628(15));

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f9460;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public InterfaceC2988 f9461;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f9462;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7965 f9463 = new C7965();

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final Object get() {
        return this.f9461.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final synchronized void recycle() {
        this.f9463.m13420();
        this.f9460 = true;
        if (!this.f9462) {
            this.f9461.recycle();
            this.f9461 = null;
            f9459.mo3979(this);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final synchronized void m6414() {
        this.f9463.m13420();
        if (!this.f9462) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f9462 = false;
        if (this.f9460) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Class mo6412() {
        return this.f9461.mo6412();
    }

    @Override // p218.InterfaceC7967
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7965 mo6415() {
        return this.f9463;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo6413() {
        return this.f9461.mo6413();
    }
}
