package kotlin.sequences;

import java.util.Iterator;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: kotlin.sequences.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5123 implements InterfaceC5126 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6554 f14662;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6554 f14663;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5126 f14664;

    public C5123(InterfaceC5126 interfaceC5126, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542) {
        interfaceC5126.getClass();
        interfaceC6554.getClass();
        interfaceC65542.getClass();
        this.f14664 = interfaceC5126;
        this.f14663 = interfaceC6554;
        this.f14662 = interfaceC65542;
    }

    @Override // kotlin.sequences.InterfaceC5126
    public final Iterator iterator() {
        return new C5115(this);
    }
}
