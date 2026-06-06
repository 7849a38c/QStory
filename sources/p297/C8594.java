package p297;

import com.esotericsoftware.kryo.util.DefaultClassResolver;
import p230.C8048;
import p283.C8376;
import p283.C8378;

/* JADX INFO: renamed from: 飘花落叶言楪子苏兰世哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8594 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final C8594 f23960 = new C8594();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C8594 f23961;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C8376 f23962;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public short f23963;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int[] f23964;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f23965;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public short f23966;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C8594 f23967;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C8048 f23968;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m14187(byte[] bArr, int i) {
        this.f23966 = (short) (this.f23966 | 4);
        this.f23965 = i;
        int[] iArr = this.f23964;
        boolean z = false;
        if (iArr == null) {
            return false;
        }
        for (int i2 = iArr[0]; i2 > 0; i2 -= 2) {
            int[] iArr2 = this.f23964;
            int i3 = iArr2[i2 - 1];
            int i4 = iArr2[i2];
            int i5 = i - i3;
            int i6 = 268435455 & i4;
            if ((i4 & (-268435456)) != 268435456) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) (i5 >>> 24);
                i6 += 2;
                bArr[i7] = (byte) (i5 >>> 16);
            } else if (i5 < -32768 || i5 > 32767) {
                int i8 = bArr[i3] & DefaultClassResolver.NAME;
                if (i8 < 198) {
                    bArr[i3] = (byte) (i8 + 49);
                } else {
                    bArr[i3] = (byte) (i8 + 20);
                }
                z = true;
            }
            bArr[i6] = (byte) (i5 >>> 8);
            bArr[i6 + 1] = (byte) i5;
        }
        return z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14188(C8378 c8378, int i, boolean z) {
        if ((this.f23966 & 4) != 0) {
            int i2 = this.f23965;
            if (z) {
                c8378.m13921(i2 - i);
                return;
            } else {
                c8378.m13920(i2 - i);
                return;
            }
        }
        if (z) {
            m14189(i, 536870912, c8378.f23198);
            c8378.m13921(-1);
        } else {
            m14189(i, 268435456, c8378.f23198);
            c8378.m13920(-1);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14189(int i, int i2, int i3) {
        if (this.f23964 == null) {
            this.f23964 = new int[6];
        }
        int[] iArr = this.f23964;
        int i4 = iArr[0];
        int i5 = i4 + 2;
        if (i5 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f23964 = iArr2;
        }
        int[] iArr3 = this.f23964;
        iArr3[i4 + 1] = i;
        iArr3[i5] = i2 | i3;
        iArr3[0] = i5;
    }
}
