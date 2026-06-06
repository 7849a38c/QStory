package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;
import p222.AbstractC7984;
import p286.C8393;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2997 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Class f9486;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Class f9487;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f9488;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f9489;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f9490;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Map f9491;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC8389 f9492;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8393 f9493;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f9494;

    public C2997(Object obj, InterfaceC8389 interfaceC8389, int i, int i2, Map map, Class cls, Class cls2, C8393 c8393) {
        AbstractC7984.m13429(obj, "Argument must not be null");
        this.f9490 = obj;
        AbstractC7984.m13429(interfaceC8389, "Signature must not be null");
        this.f9492 = interfaceC8389;
        this.f9489 = i;
        this.f9488 = i2;
        AbstractC7984.m13429(map, "Argument must not be null");
        this.f9491 = map;
        AbstractC7984.m13429(cls, "Resource class must not be null");
        this.f9487 = cls;
        AbstractC7984.m13429(cls2, "Transcode class must not be null");
        this.f9486 = cls2;
        AbstractC7984.m13429(c8393, "Argument must not be null");
        this.f9493 = c8393;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C2997) {
            C2997 c2997 = (C2997) obj;
            if (this.f9490.equals(c2997.f9490) && this.f9492.equals(c2997.f9492) && this.f9488 == c2997.f9488 && this.f9489 == c2997.f9489 && this.f9491.equals(c2997.f9491) && this.f9487.equals(c2997.f9487) && this.f9486.equals(c2997.f9486) && this.f9493.equals(c2997.f9493)) {
                return true;
            }
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        if (this.f9494 == 0) {
            int iHashCode = this.f9490.hashCode();
            this.f9494 = iHashCode;
            int iHashCode2 = ((((this.f9492.hashCode() + (iHashCode * 31)) * 31) + this.f9489) * 31) + this.f9488;
            this.f9494 = iHashCode2;
            int iHashCode3 = this.f9491.hashCode() + (iHashCode2 * 31);
            this.f9494 = iHashCode3;
            int iHashCode4 = this.f9487.hashCode() + (iHashCode3 * 31);
            this.f9494 = iHashCode4;
            int iHashCode5 = this.f9486.hashCode() + (iHashCode4 * 31);
            this.f9494 = iHashCode5;
            this.f9494 = this.f9493.f23271.hashCode() + (iHashCode5 * 31);
        }
        return this.f9494;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f9490 + ", width=" + this.f9489 + ", height=" + this.f9488 + ", resourceClass=" + this.f9487 + ", transcodeClass=" + this.f9486 + ", signature=" + this.f9492 + ", hashCode=" + this.f9494 + ", transformations=" + this.f9491 + ", options=" + this.f9493 + '}';
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
