package p283;

import net.bytebuddy.pool.TypePool;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子世苏哲兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8379 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f23210;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f23211;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f23212;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f23213;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C8379 f23202 = new C8379(0, "VZCBSIFJD", 0, 1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C8379 f23201 = new C8379(1, "VZCBSIFJD", 1, 2);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C8379 f23205 = new C8379(2, "VZCBSIFJD", 2, 3);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C8379 f23204 = new C8379(3, "VZCBSIFJD", 3, 4);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final C8379 f23208 = new C8379(4, "VZCBSIFJD", 4, 5);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final C8379 f23209 = new C8379(5, "VZCBSIFJD", 5, 6);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final C8379 f23206 = new C8379(6, "VZCBSIFJD", 6, 7);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final C8379 f23207 = new C8379(7, "VZCBSIFJD", 7, 8);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final C8379 f23203 = new C8379(8, "VZCBSIFJD", 8, 9);

    public C8379(int i, String str, int i2, int i3) {
        this.f23213 = i;
        this.f23212 = str;
        this.f23211 = i2;
        this.f23210 = i3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C8379 m13922(int i, int i2, String str) {
        char cCharAt = str.charAt(i);
        if (cCharAt == '(') {
            return new C8379(11, str, i, i2);
        }
        if (cCharAt == 'F') {
            return f23206;
        }
        if (cCharAt == 'L') {
            return new C8379(10, str, i + 1, i2 - 1);
        }
        if (cCharAt == 'S') {
            return f23208;
        }
        if (cCharAt == 'V') {
            return f23202;
        }
        if (cCharAt == 'I') {
            return f23209;
        }
        if (cCharAt == 'J') {
            return f23207;
        }
        if (cCharAt == 'Z') {
            return f23201;
        }
        if (cCharAt == '[') {
            return new C8379(9, str, i, i2);
        }
        switch (cCharAt) {
            case 'B':
                return f23204;
            case 'C':
                return f23205;
            case 'D':
                return f23203;
            default:
                C5880.m11226();
                return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static int m13923(String str) {
        int i;
        char cCharAt = str.charAt(1);
        int i2 = 1;
        int i3 = 1;
        while (cCharAt != ')') {
            if (cCharAt == 'J' || cCharAt == 'D') {
                i2++;
                i3 += 2;
            } else {
                while (str.charAt(i2) == '[') {
                    i2++;
                }
                int i4 = i2 + 1;
                if (str.charAt(i2) == 'L') {
                    while (true) {
                        i = i4 + 1;
                        if (str.charAt(i4) == ';') {
                            break;
                        }
                        i4 = i;
                    }
                    i4 = i;
                }
                i3++;
                i2 = i4;
            }
            cCharAt = str.charAt(i2);
        }
        char cCharAt2 = str.charAt(i2 + 1);
        if (cCharAt2 == 'V') {
            return i3 << 2;
        }
        return (i3 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8379)) {
            return false;
        }
        C8379 c8379 = (C8379) obj;
        int i = this.f23213;
        if (i == 12) {
            i = 10;
        }
        int i2 = c8379.f23213;
        if (i != (i2 != 12 ? i2 : 10)) {
            return false;
        }
        int i3 = c8379.f23211;
        int i4 = c8379.f23210;
        int i5 = this.f23210;
        int i6 = this.f23211;
        if (i5 - i6 != i4 - i3) {
            return false;
        }
        while (i6 < i5) {
            if (this.f23212.charAt(i6) != c8379.f23212.charAt(i3)) {
                return false;
            }
            i6++;
            i3++;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.f23213;
        int iCharAt = (i == 12 ? 10 : i) * 13;
        if (i >= 9) {
            for (int i2 = this.f23211; i2 < this.f23210; i2++) {
                iCharAt = (this.f23212.charAt(i2) + iCharAt) * 17;
            }
        }
        return iCharAt;
    }

    public final String toString() {
        return m13924();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String m13924() {
        String str = this.f23212;
        int i = this.f23210;
        int i2 = this.f23211;
        int i3 = this.f23213;
        if (i3 == 10) {
            return str.substring(i2 - 1, i + 1);
        }
        if (i3 != 12) {
            return str.substring(i2, i);
        }
        StringBuilder sb = new StringBuilder("L");
        sb.append((CharSequence) str, i2, i);
        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.INDEXED_TYPE_DELIMITER);
        return sb.toString();
    }
}
