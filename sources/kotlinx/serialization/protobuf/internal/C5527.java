package kotlinx.serialization.protobuf.internal;

import androidx.core.view.C2242;
import kotlinx.serialization.SerializationException;
import p030.C6304;
import p090.InterfaceC7184;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.protobuf.internal.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5527 extends C5512 {
    public C5527(long j, C2242 c2242, C6304 c6304, InterfaceC7187 interfaceC7187) {
        C5515 c5515 = new C5515();
        c6304.getClass();
        c2242.getClass();
        interfaceC7187.getClass();
        super(c6304, c2242, j, interfaceC7187, c5515);
    }

    @Override // kotlinx.serialization.protobuf.internal.C5512, kotlinx.serialization.protobuf.internal.C5519
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏 */
    public final long mo10702(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return 19500L;
    }

    @Override // kotlinx.serialization.protobuf.internal.C5512, kotlinx.serialization.protobuf.internal.C5519
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世苏兰 */
    public final void mo10703(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (this.f15238.f15244 > 0) {
            super.mo10703(interfaceC7187);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.C5519, p090.InterfaceC7182
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7184 mo6800(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        throw new SerializationException("Packing only supports primitive number types");
    }

    @Override // kotlinx.serialization.protobuf.internal.C5519, p090.InterfaceC7182
    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰 */
    public final InterfaceC7184 mo10712(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        throw new SerializationException("Packing only supports primitive number types");
    }

    @Override // kotlinx.serialization.protobuf.internal.C5519
    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪 */
    public final void mo10715(long j, String str) {
        str.getClass();
        throw new SerializationException("Packing only supports primitive number types");
    }
}
