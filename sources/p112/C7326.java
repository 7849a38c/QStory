package p112;

import io.ktor.client.plugins.AbstractC3932;

/* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7326 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float f19549 = 0.0f;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f19548 = 0.0f;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f19547 = 0.0f;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f19546 = 0.0f;

    public final String toString() {
        return "MutableRect(" + AbstractC3932.m8302(this.f19549) + ", " + AbstractC3932.m8302(this.f19548) + ", " + AbstractC3932.m8302(this.f19547) + ", " + AbstractC3932.m8302(this.f19546) + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12507(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.f19549 += fIntBitsToFloat;
        this.f19548 += fIntBitsToFloat2;
        this.f19547 += fIntBitsToFloat;
        this.f19546 += fIntBitsToFloat2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m12508() {
        return (this.f19549 >= this.f19547) | (this.f19548 >= this.f19546);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12509(float f, float f2, float f3, float f4) {
        this.f19549 = Math.max(f, this.f19549);
        this.f19548 = Math.max(f2, this.f19548);
        this.f19547 = Math.min(f3, this.f19547);
        this.f19546 = Math.min(f4, this.f19546);
    }
}
