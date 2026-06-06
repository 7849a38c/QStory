package p087;

import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7115 extends AbstractC7124 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f19059;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public byte[] f19060;

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12368() {
        return this.f19059;
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12369(int i) {
        byte[] bArr = this.f19060;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f19060 = Arrays.copyOf(bArr, i);
        }
    }

    @Override // p087.AbstractC7124
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12370() {
        return Arrays.copyOf(this.f19060, this.f19059);
    }
}
