package p205;

import androidx.activity.AbstractC0053;
import com.android.dx.io.Opcodes;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7892 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final int m13279(int i, long j) {
        int iM13299 = C7893.m13299(j);
        int iM13297 = C7893.m13297(j);
        if (i < iM13299) {
            i = iM13299;
        }
        return i > iM13297 ? iM13297 : i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final long m13280(long j, long j2) {
        int iM13300 = C7893.m13300(j);
        int iM13296 = C7893.m13296(j);
        int iM13299 = C7893.m13299(j);
        int iM13297 = C7893.m13297(j);
        int iM133002 = C7893.m13300(j2);
        if (iM133002 < iM13300) {
            iM133002 = iM13300;
        }
        if (iM133002 > iM13296) {
            iM133002 = iM13296;
        }
        int iM132962 = C7893.m13296(j2);
        if (iM132962 >= iM13300) {
            iM13300 = iM132962;
        }
        if (iM13300 <= iM13296) {
            iM13296 = iM13300;
        }
        int iM132992 = C7893.m13299(j2);
        if (iM132992 < iM13299) {
            iM132992 = iM13299;
        }
        if (iM132992 > iM13297) {
            iM132992 = iM13297;
        }
        int iM132972 = C7893.m13297(j2);
        if (iM132972 >= iM13299) {
            iM13299 = iM132972;
        }
        if (iM13299 <= iM13297) {
            iM13297 = iM13299;
        }
        return m13284(iM133002, iM13296, iM132992, iM13297);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final long m13281(long j, long j2) {
        int i = (int) (j2 >> 32);
        int iM13300 = C7893.m13300(j);
        int iM13296 = C7893.m13296(j);
        if (i < iM13300) {
            i = iM13300;
        }
        if (i <= iM13296) {
            iM13296 = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int iM13299 = C7893.m13299(j);
        int iM13297 = C7893.m13297(j);
        if (i2 < iM13299) {
            i2 = iM13299;
        }
        if (i2 <= iM13297) {
            iM13297 = i2;
        }
        return (((long) iM13296) << 32) | (((long) iM13297) & 4294967295L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final int m13282(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        if (i < 262143) {
            return 18;
        }
        return Opcodes.CONST_METHOD_TYPE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static /* synthetic */ long m13283(int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return m13284(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final long m13284(int i, int i2, int i3, int i4) {
        if (!((i3 >= 0) & (i2 >= i) & (i4 >= i3) & (i >= 0))) {
            AbstractC7902.m13319("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return m13285(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final long m13285(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iM13282 = m13282(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int iM132822 = m13282(i6);
        if (iM13282 + iM132822 > 31) {
            m13289(i6, i5);
        }
        int i7 = i2 + 1;
        int i8 = i4 + 1;
        int i9 = iM132822 - 13;
        return (((long) (i7 & (~(i7 >> 31)))) << 33) | ((long) ((i9 >> 1) + (i9 & 1))) | (((long) i) << 2) | (((long) i3) << (iM132822 + 2)) | (((long) (i8 & (~(i8 >> 31)))) << (iM132822 + 33));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final int m13286(int i, long j) {
        int iM13300 = C7893.m13300(j);
        int iM13296 = C7893.m13296(j);
        if (i < iM13300) {
            i = iM13300;
        }
        return i > iM13296 ? iM13296 : i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final Void m13287(int i) {
        throw new IllegalArgumentException(AbstractC0053.m161(i, "Can't represent a size of ", " in Constraints"));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final long m13288(int i, int i2, long j) {
        int iM13300 = C7893.m13300(j) + i;
        if (iM13300 < 0) {
            iM13300 = 0;
        }
        int iM13296 = C7893.m13296(j);
        if (iM13296 != Integer.MAX_VALUE && (iM13296 = iM13296 + i) < 0) {
            iM13296 = 0;
        }
        int iM13299 = C7893.m13299(j) + i2;
        if (iM13299 < 0) {
            iM13299 = 0;
        }
        int iM13297 = C7893.m13297(j);
        return m13284(iM13300, iM13296, iM13299, (iM13297 == Integer.MAX_VALUE || (iM13297 = iM13297 + i2) >= 0) ? iM13297 : 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final void m13289(int i, int i2) {
        throw new IllegalArgumentException("Can't represent a width of " + i + " and height of " + i2 + " in Constraints");
    }
}
