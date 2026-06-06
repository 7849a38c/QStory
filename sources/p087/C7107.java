package p087;

import p052.InterfaceC6550;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final long[] f19045 = new long[0];

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final long[] f19046;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public long f19047;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6550 f19048;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7187 f19049;

    public C7107(InterfaceC7187 interfaceC7187, InterfaceC6550 interfaceC6550) {
        interfaceC7187.getClass();
        this.f19049 = interfaceC7187;
        this.f19048 = interfaceC6550;
        int iMo12354 = interfaceC7187.mo12354();
        if (iMo12354 <= 64) {
            this.f19047 = iMo12354 != 64 ? (-1) << iMo12354 : 0L;
            this.f19046 = f19045;
            return;
        }
        this.f19047 = 0L;
        int i = (iMo12354 - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iMo12354 & 63) != 0) {
            jArr[i - 1] = (-1) << iMo12354;
        }
        this.f19046 = jArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m12377() {
        InterfaceC6550 interfaceC6550;
        int iNumberOfTrailingZeros;
        InterfaceC7187 interfaceC7187 = this.f19049;
        int iMo12354 = interfaceC7187.mo12354();
        do {
            long j = this.f19047;
            interfaceC6550 = this.f19048;
            if (j == -1) {
                if (iMo12354 <= 64) {
                    return -1;
                }
                long[] jArr = this.f19046;
                int length = jArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 * 64;
                    long j2 = jArr[i];
                    while (j2 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << iNumberOfTrailingZeros2;
                        int i4 = iNumberOfTrailingZeros2 + i3;
                        if (((Boolean) interfaceC6550.invoke(interfaceC7187, Integer.valueOf(i4))).booleanValue()) {
                            jArr[i] = j2;
                            return i4;
                        }
                    }
                    jArr[i] = j2;
                    i = i2;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            this.f19047 |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) interfaceC6550.invoke(interfaceC7187, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12378(int i) {
        if (i < 64) {
            this.f19047 = (1 << i) | this.f19047;
        } else {
            int i2 = (i >>> 6) - 1;
            long[] jArr = this.f19046;
            jArr[i2] = (1 << (i & 63)) | jArr[i2];
        }
    }
}
