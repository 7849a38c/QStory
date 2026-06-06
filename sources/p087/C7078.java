package p087;

import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7078 extends AbstractC7124 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f18998;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float[] f18999;

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12368() {
        return this.f18998;
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12369(int i) {
        float[] fArr = this.f18999;
        if (fArr.length < i) {
            int length = fArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f18999 = Arrays.copyOf(fArr, i);
        }
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12370() {
        return Arrays.copyOf(this.f18999, this.f18998);
    }
}
