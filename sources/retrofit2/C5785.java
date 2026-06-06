package retrofit2;

import java.io.IOException;
import p005.AbstractC6118;
import p005.C6098;
import p005.InterfaceC6116;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5785 extends AbstractC6118 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C5769 f15881;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5785(C5769 c5769, InterfaceC6116 interfaceC6116) {
        super(interfaceC6116);
        this.f15881 = c5769;
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final long mo10875(C6098 c6098, long j) throws IOException {
        try {
            c6098.getClass();
            return this.f16702.mo10875(c6098, 8192L);
        } catch (IOException e) {
            this.f15881.f15839 = e;
            throw e;
        }
    }
}
