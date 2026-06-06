package p205;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7890 implements InterfaceC7891 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final float f21864;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final float f21865;

    public C7890(float f, float f2) {
        this.f21865 = f;
        this.f21864 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7890)) {
            return false;
        }
        C7890 c7890 = (C7890) obj;
        return Float.compare(this.f21865, c7890.f21865) == 0 && Float.compare(this.f21864, c7890.f21864) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21864) + (Float.hashCode(this.f21865) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f21865);
        sb.append(", fontScale=");
        return AbstractC0053.m157(sb, this.f21864, ')');
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final float mo1246() {
        return this.f21865;
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public final float mo1247() {
        return this.f21864;
    }
}
