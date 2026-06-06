package p212;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7937 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f21985;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f21986;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f21987;

    public C7937(int i, int i2, boolean z) {
        this.f21987 = i;
        this.f21986 = i2;
        this.f21985 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7937)) {
            return false;
        }
        C7937 c7937 = (C7937) obj;
        return this.f21987 == c7937.f21987 && this.f21986 == c7937.f21986 && this.f21985 == c7937.f21985;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21985) + AbstractC0053.m143(this.f21986, Integer.hashCode(this.f21987) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidiRun(start=");
        sb.append(this.f21987);
        sb.append(", end=");
        sb.append(this.f21986);
        sb.append(", isRtl=");
        return AbstractC0053.m150(sb, this.f21985, ')');
    }
}
