package p205;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7896 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21871;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean m13305(long j, long j2) {
        return j == j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7896) {
            return this.f21871 == ((C7896) obj).f21871;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21871);
    }

    public final String toString() {
        long j = this.f21871;
        return m13305(j, 0L) ? "Unspecified" : m13305(j, 4294967296L) ? "Sp" : m13305(j, 8589934592L) ? "Em" : "Invalid";
    }
}
