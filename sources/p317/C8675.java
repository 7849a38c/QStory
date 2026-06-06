package p317;

import android.animation.TimeInterpolator;
import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言楪苏子哲世兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8675 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f24464;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f24465;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public TimeInterpolator f24466;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long f24467;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public long f24468;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8675)) {
            return false;
        }
        C8675 c8675 = (C8675) obj;
        if (this.f24468 == c8675.f24468 && this.f24467 == c8675.f24467 && this.f24465 == c8675.f24465 && this.f24464 == c8675.f24464) {
            return m14371().getClass().equals(c8675.m14371().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f24468;
        long j2 = this.f24467;
        return ((((m14371().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.f24465) * 31) + this.f24464;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(C8675.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f24468);
        sb.append(" duration: ");
        sb.append(this.f24467);
        sb.append(" interpolator: ");
        sb.append(m14371().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f24465);
        sb.append(" repeatMode: ");
        return AbstractC0053.m147(sb, "}\n", this.f24464);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final TimeInterpolator m14371() {
        TimeInterpolator timeInterpolator = this.f24466;
        return timeInterpolator != null ? timeInterpolator : AbstractC8677.f24473;
    }
}
