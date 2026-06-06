package kotlin.sequences;

import java.util.Iterator;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: kotlin.sequences.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5114 implements InterfaceC5126 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6554 f14644;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f14645;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5126 f14646;

    public C5114(InterfaceC5126 interfaceC5126, boolean z, InterfaceC6554 interfaceC6554) {
        interfaceC6554.getClass();
        this.f14646 = interfaceC5126;
        this.f14645 = z;
        this.f14644 = interfaceC6554;
    }

    @Override // kotlin.sequences.InterfaceC5126
    public final Iterator iterator() {
        return new C5115(this);
    }
}
