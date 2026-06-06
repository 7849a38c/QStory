package p015;

import okio.ByteString;
import p005.InterfaceC6117;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6193 extends AbstractC6203 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ ByteString f16945;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C6214 f16946;

    public C6193(C6214 c6214, ByteString byteString) {
        this.f16946 = c6214;
        this.f16945 = byteString;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11094(InterfaceC6117 interfaceC6117) {
        interfaceC6117.mo11464(this.f16945);
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6214 mo11095() {
        return this.f16946;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11096() {
        return this.f16945.size();
    }
}
