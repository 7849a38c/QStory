package androidx.compose.foundation.gestures;

import p112.C7325;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.飘花落叶言子哲兰世苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0501 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long f1484;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Orientation f1485;

    public /* synthetic */ C0501(Orientation orientation, int i) {
        this(0L, (i & 1) != 0 ? null : orientation);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float m1250(long j) {
        return Float.intBitsToFloat((int) (this.f1485 == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long m1251(float f, long j, boolean z) {
        long jM12499;
        long j2 = this.f1484;
        if (z) {
            jM12499 = C7325.m12499(j2, j);
            this.f1484 = jM12499;
        } else {
            jM12499 = C7325.m12499(j2, j);
        }
        if ((this.f1485 == null ? C7325.m12501(jM12499) : Math.abs(m1250(jM12499))) < f) {
            return 9205357640488583168L;
        }
        Orientation orientation = this.f1485;
        long j3 = this.f1484;
        if (orientation == null) {
            return C7325.m12500(this.f1484, C7325.m12506(f, C7325.m12503(C7325.m12501(j3), j3)));
        }
        float fM1250 = m1250(j3) - (Math.signum(m1250(this.f1484)) * f);
        long j4 = this.f1484;
        Orientation orientation2 = this.f1485;
        Orientation orientation3 = Orientation.Horizontal;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (orientation2 == orientation3 ? j4 & 4294967295L : j4 >> 32));
        if (this.f1485 != orientation3) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fM1250)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(fM1250)) << 32);
    }

    public C0501(long j, Orientation orientation) {
        this.f1485 = orientation;
        this.f1484 = j;
    }
}
