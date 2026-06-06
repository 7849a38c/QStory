package p205;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7900 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7900 f21875 = new C7900(0, 0, 0, 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f21876;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f21877;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f21878;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f21879;

    public C7900(int i, int i2, int i3, int i4) {
        this.f21879 = i;
        this.f21878 = i2;
        this.f21877 = i3;
        this.f21876 = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7900)) {
            return false;
        }
        C7900 c7900 = (C7900) obj;
        return this.f21879 == c7900.f21879 && this.f21878 == c7900.f21878 && this.f21877 == c7900.f21877 && this.f21876 == c7900.f21876;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21876) + AbstractC0053.m143(this.f21877, AbstractC0053.m143(this.f21878, Integer.hashCode(this.f21879) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f21879);
        sb.append(", ");
        sb.append(this.f21878);
        sb.append(", ");
        sb.append(this.f21877);
        sb.append(", ");
        return AbstractC0053.m154(sb, this.f21876, ')');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long m13314() {
        return (((long) this.f21879) << 32) | (((long) this.f21878) & 4294967295L);
    }
}
