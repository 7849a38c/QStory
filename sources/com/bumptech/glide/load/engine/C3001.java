package com.bumptech.glide.load.engine;

import p222.AbstractC7984;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3001 implements InterfaceC2988 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final InterfaceC8389 f9520;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C3007 f9521;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f9522;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f9523;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final boolean f9524;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC2988 f9525;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final boolean f9526;

    public C3001(InterfaceC2988 interfaceC2988, boolean z, boolean z2, InterfaceC8389 interfaceC8389, C3007 c3007) {
        AbstractC7984.m13429(interfaceC2988, "Argument must not be null");
        this.f9525 = interfaceC2988;
        this.f9526 = z;
        this.f9524 = z2;
        this.f9520 = interfaceC8389;
        AbstractC7984.m13429(c3007, "Argument must not be null");
        this.f9521 = c3007;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final Object get() {
        return this.f9525.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final synchronized void recycle() {
        if (this.f9522 > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f9523) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f9523 = true;
        if (this.f9524) {
            this.f9525.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f9526 + ", listener=" + this.f9521 + ", key=" + this.f9520 + ", acquired=" + this.f9522 + ", isRecycled=" + this.f9523 + ", resource=" + this.f9525 + '}';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m6426() {
        boolean z;
        synchronized (this) {
            int i = this.f9522;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f9522 = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f9521.m6438(this.f9520, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Class mo6412() {
        return this.f9525.mo6412();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final synchronized void m6427() {
        if (this.f9523) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f9522++;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo6413() {
        return this.f9525.mo6413();
    }
}
