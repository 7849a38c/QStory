package p205;

import androidx.activity.AbstractC0053;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7893 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21866;

    public /* synthetic */ C7893(long j) {
        this.f21866 = j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final boolean m13290(long j) {
        int i = (int) (3 & j);
        int iM11541 = (1 << AbstractC6133.m11541((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1;
        int i2 = ((int) (j >> 2)) & iM11541;
        int i3 = ((int) (j >> 33)) & iM11541;
        return i2 == (i3 == 0 ? Integer.MAX_VALUE : i3 - 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final boolean m13291(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = ((int) (j >> (i2 + 15))) & i3;
        int i5 = ((int) (j >> (i2 + 46))) & i3;
        return i4 == (i5 == 0 ? Integer.MAX_VALUE : i5 - 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final boolean m13292(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << AbstractC6133.m11541((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final boolean m13293(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return (((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final boolean m13294(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static long m13295(int i, int i2, int i3, int i4, int i5, long j) {
        if ((i5 & 1) != 0) {
            i = m13300(j);
        }
        if ((i5 & 2) != 0) {
            i2 = m13296(j);
        }
        if ((i5 & 4) != 0) {
            i3 = m13299(j);
        }
        if ((i5 & 8) != 0) {
            i4 = m13297(j);
        }
        if (i2 < i || i4 < i3 || i < 0 || i3 < 0) {
            AbstractC7902.m13319("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return AbstractC7892.m13285(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final int m13296(long j) {
        int i = (int) (3 & j);
        int i2 = (int) (j >> 33);
        int iM11541 = i2 & ((1 << AbstractC6133.m11541((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1);
        if (iM11541 == 0) {
            return Integer.MAX_VALUE;
        }
        return iM11541 - 1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final int m13297(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = ((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static String m13298(long j) {
        int iM13296 = m13296(j);
        String strValueOf = iM13296 == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM13296);
        int iM13297 = m13297(j);
        String strValueOf2 = iM13297 != Integer.MAX_VALUE ? String.valueOf(iM13297) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(m13300(j));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(m13299(j));
        sb.append(", maxHeight = ");
        return AbstractC0053.m155(sb, strValueOf2, ')');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final int m13299(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final int m13300(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << AbstractC6133.m11541((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7893) {
            return this.f21866 == ((C7893) obj).f21866;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21866);
    }

    public final String toString() {
        return m13298(this.f21866);
    }
}
