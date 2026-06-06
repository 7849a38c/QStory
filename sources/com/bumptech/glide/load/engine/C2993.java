package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2993 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8389 f9471;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8389 f9472;

    public C2993(InterfaceC8389 interfaceC8389, InterfaceC8389 interfaceC83892) {
        this.f9472 = interfaceC8389;
        this.f9471 = interfaceC83892;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C2993) {
            C2993 c2993 = (C2993) obj;
            if (this.f9472.equals(c2993.f9472) && this.f9471.equals(c2993.f9471)) {
                return true;
            }
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return this.f9471.hashCode() + (this.f9472.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f9472 + ", signature=" + this.f9471 + '}';
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        this.f9472.mo6410(messageDigest);
        this.f9471.mo6410(messageDigest);
    }
}
