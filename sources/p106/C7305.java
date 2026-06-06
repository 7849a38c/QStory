package p106;

import androidx.compose.ui.AbstractC2128;
import androidx.compose.ui.node.AbstractC1736;
import kotlin.Metadata;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"L飘花落叶言子世兰哲楪苏/飘花落叶言子楪世哲苏兰;", "Landroidx/compose/ui/node/飘花落叶言子世兰哲楪苏;", "L飘花落叶言子世兰哲楪苏/飘花落叶言子楪世兰哲苏;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C7305 extends AbstractC1736 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC6554 f19455;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6554 f19456;

    public C7305(InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542) {
        this.f19456 = interfaceC6554;
        this.f19455 = interfaceC65542;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7305)) {
            return false;
        }
        C7305 c7305 = (C7305) obj;
        return this.f19456 == c7305.f19456 && this.f19455 == c7305.f19455;
    }

    public final int hashCode() {
        InterfaceC6554 interfaceC6554 = this.f19456;
        int iHashCode = (interfaceC6554 != null ? interfaceC6554.hashCode() : 0) * 31;
        InterfaceC6554 interfaceC65542 = this.f19455;
        return iHashCode + (interfaceC65542 != null ? interfaceC65542.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.AbstractC1736
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo1095(AbstractC2128 abstractC2128) {
        C7302 c7302 = (C7302) abstractC2128;
        c7302.f19453 = this.f19456;
        c7302.f19454 = this.f19455;
    }

    @Override // androidx.compose.ui.node.AbstractC1736
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC2128 mo1096() {
        C7302 c7302 = new C7302();
        c7302.f19453 = this.f19456;
        c7302.f19454 = this.f19455;
        return c7302;
    }
}
