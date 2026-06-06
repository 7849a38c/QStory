package p181;

import p112.C7322;
import p176.AbstractC7736;
import p205.InterfaceC7891;

/* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7752 implements InterfaceC7754 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f21045;

    public C7752(float f) {
        this.f21045 = f;
        if (f < 0.0f || f > 100.0f) {
            AbstractC7736.m13056("The percent should be in the range of [0, 100]");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7752) && Float.compare(this.f21045, ((C7752) obj).f21045) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21045);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f21045 + "%)";
    }

    @Override // p181.InterfaceC7754
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float mo13072(long j, InterfaceC7891 interfaceC7891) {
        return (this.f21045 / 100.0f) * C7322.m12488(j);
    }
}
