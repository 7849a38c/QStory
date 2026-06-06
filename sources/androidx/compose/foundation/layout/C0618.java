package androidx.compose.foundation.layout;

import androidx.compose.ui.AbstractC2128;
import androidx.compose.ui.node.AbstractC1736;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/飘花落叶言子哲楪兰苏世;", "Landroidx/compose/ui/node/飘花落叶言子世兰哲楪苏;", "Landroidx/compose/foundation/layout/飘花落叶言子哲世楪苏兰;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C0618 extends AbstractC1736 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6554 f1719;

    public C0618(InterfaceC6554 interfaceC6554) {
        this.f1719 = interfaceC6554;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0618) {
            return this.f1719 == ((C0618) obj).f1719;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1719.hashCode();
    }

    @Override // androidx.compose.ui.node.AbstractC1736
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo1095(AbstractC2128 abstractC2128) {
        C0610 c0610 = (C0610) abstractC2128;
        InterfaceC6554 interfaceC6554 = c0610.f1703;
        InterfaceC6554 interfaceC65542 = this.f1719;
        if (interfaceC6554 != interfaceC65542) {
            c0610.f1703 = interfaceC65542;
            C0625 c0625 = c0610.f1702;
            if (c0625 != null) {
                InterfaceC0608 interfaceC0608 = (InterfaceC0608) interfaceC65542.invoke(c0625);
                if (AbstractC4394.m8917(interfaceC0608, c0610.f1873)) {
                    return;
                }
                c0610.f1873 = interfaceC0608;
                c0610.mo1348();
            }
        }
    }

    @Override // androidx.compose.ui.node.AbstractC1736
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC2128 mo1096() {
        C0610 c0610 = new C0610(AbstractC0628.f1771);
        c0610.f1703 = this.f1719;
        return c0610;
    }
}
