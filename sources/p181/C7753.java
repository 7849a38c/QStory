package p181;

import p205.C7888;
import p205.InterfaceC7891;

/* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7753 implements InterfaceC7754 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f21046;

    public C7753(float f) {
        this.f21046 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7753) && C7888.m13277(this.f21046, ((C7753) obj).f21046);
    }

    public final int hashCode() {
        return Float.hashCode(this.f21046);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f21046 + ".dp)";
    }

    @Override // p181.InterfaceC7754
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo13072(long j, InterfaceC7891 interfaceC7891) {
        return interfaceC7891.mo1334(this.f21046);
    }
}
