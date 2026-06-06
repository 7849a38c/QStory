package p022;

import com.android.dx.io.Opcodes;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6259 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int[] f17240 = new int[10];

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f17241;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11746(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f17240;
            if (i >= iArr.length) {
                return;
            }
            this.f17241 = (1 << i) | this.f17241;
            iArr[i] = i2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m11747() {
        return (this.f17241 & 16) != 0 ? this.f17240[4] : Opcodes.MAX_VALUE;
    }
}
