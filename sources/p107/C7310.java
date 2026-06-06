package p107;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7310 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f19508;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public long f19509;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7310)) {
            return false;
        }
        C7310 c7310 = (C7310) obj;
        return this.f19509 == c7310.f19509 && Float.compare(this.f19508, c7310.f19508) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f19508) + (Long.hashCode(this.f19509) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f19509);
        sb.append(", dataPoint=");
        return AbstractC0053.m157(sb, this.f19508, ')');
    }
}
