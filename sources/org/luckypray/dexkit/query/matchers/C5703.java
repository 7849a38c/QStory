package org.luckypray.dexkit.query.matchers;

import com.google.flatbuffers.C3218;
import java.nio.ByteBuffer;
import p364.InterfaceC8939;

/* JADX INFO: renamed from: org.luckypray.dexkit.query.matchers.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5703 extends AbstractC5707 implements InterfaceC8939 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f15643;

    public C5703(int i) {
        this.f15643 = i;
    }

    @Override // com.bumptech.glide.AbstractC3055
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final int mo6650(C3218 c3218) {
        c3218.m7312(1);
        int i = this.f15643;
        if (i != 0) {
            c3218.m7311(4, 0);
            ByteBuffer byteBuffer = c3218.f10856;
            int i2 = c3218.f10855 - 4;
            c3218.f10855 = i2;
            byteBuffer.putInt(i2, i);
            c3218.m7310(0);
        }
        int iM7318 = c3218.m7318();
        c3218.m7316(iM7318);
        return iM7318;
    }
}
