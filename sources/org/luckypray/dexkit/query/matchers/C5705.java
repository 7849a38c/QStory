package org.luckypray.dexkit.query.matchers;

import com.google.flatbuffers.C3218;
import java.nio.ByteBuffer;
import p364.InterfaceC8939;

/* JADX INFO: renamed from: org.luckypray.dexkit.query.matchers.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5705 extends AbstractC5707 implements InterfaceC8939 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final double f15645;

    public C5705(double d) {
        this.f15645 = d;
    }

    @Override // com.bumptech.glide.AbstractC3055
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final int mo6650(C3218 c3218) {
        c3218.m7312(1);
        double d = this.f15645;
        if (d != 0.0d) {
            c3218.m7311(8, 0);
            ByteBuffer byteBuffer = c3218.f10856;
            int i = c3218.f10855 - 8;
            c3218.f10855 = i;
            byteBuffer.putDouble(i, d);
            c3218.m7310(0);
        }
        int iM7318 = c3218.m7318();
        c3218.m7316(iM7318);
        return iM7318;
    }
}
