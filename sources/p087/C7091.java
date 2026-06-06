package p087;

import java.util.Arrays;
import kotlin.C5181;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7091 extends AbstractC7124 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f19019;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int[] f19020;

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12368() {
        return this.f19019;
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12369(int i) {
        int[] iArr = this.f19020;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f19020 = Arrays.copyOf(iArr, i);
        }
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12370() {
        return new C5181(Arrays.copyOf(this.f19020, this.f19019));
    }
}
