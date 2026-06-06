package p205;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7899 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21874;

    public final boolean equals(Object obj) {
        if (obj instanceof C7899) {
            return this.f21874 == ((C7899) obj).f21874;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21874);
    }

    public final String toString() {
        long j = this.f21874;
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C7888.m13276(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) C7888.m13276(Float.intBitsToFloat((int) (4294967295L & j)))) + ')';
    }
}
