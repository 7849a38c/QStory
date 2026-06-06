package p087;

import java.util.Arrays;
import kotlin.C5174;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子哲世楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7087 extends AbstractC7124 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f19012;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public short[] f19013;

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12368() {
        return this.f19012;
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12369(int i) {
        short[] sArr = this.f19013;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f19013 = Arrays.copyOf(sArr, i);
        }
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12370() {
        return new C5174(Arrays.copyOf(this.f19013, this.f19012));
    }
}
