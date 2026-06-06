package p205;

import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7894 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21869;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7896[] f21868 = {new C7896(0), new C7896(4294967296L), new C7896(8589934592L)};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final long f21867 = AbstractC9121.m14665(Float.NaN, 0);

    public /* synthetic */ C7894(long j) {
        this.f21869 = j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static String m13301(long j) {
        long jM13303 = m13303(j);
        if (C7896.m13305(jM13303, 0L)) {
            return "Unspecified";
        }
        if (C7896.m13305(jM13303, 4294967296L)) {
            return m13302(j) + ".sp";
        }
        if (!C7896.m13305(jM13303, 8589934592L)) {
            return "Invalid";
        }
        return m13302(j) + ".em";
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final float m13302(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final long m13303(long j) {
        return f21868[(int) ((j & 1095216660480L) >>> 32)].f21871;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean m13304(long j, long j2) {
        return j == j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7894) {
            return this.f21869 == ((C7894) obj).f21869;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21869);
    }

    public final String toString() {
        return m13301(this.f21869);
    }
}
