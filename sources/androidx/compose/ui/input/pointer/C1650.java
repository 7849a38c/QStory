package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.AbstractC1785;
import androidx.compose.ui.platform.AbstractC1902;
import androidx.compose.ui.platform.C1826;
import androidx.compose.ui.platform.C1894;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1650 extends AbstractC1630 {
    @Override // androidx.compose.ui.input.pointer.AbstractC1630
    /* JADX INFO: renamed from: 飘花落叶言子兰楪世苏哲 */
    public final boolean mo2993(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    @Override // androidx.compose.ui.input.pointer.AbstractC1630
    /* JADX INFO: renamed from: 飘花落叶言子哲兰苏楪世 */
    public final void mo2994(InterfaceC1641 interfaceC1641) {
        InterfaceC1645 interfaceC1645 = (InterfaceC1645) AbstractC1785.m3346(this, AbstractC1902.f5580);
        if (interfaceC1645 != null) {
            C1894 c1894 = (C1894) interfaceC1645;
            if (interfaceC1641 == null) {
                InterfaceC1641.f4801.getClass();
                interfaceC1641 = AbstractC1646.f4825;
            }
            C1826.f5317.m3449(c1894.f5560, interfaceC1641);
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC1764
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final /* bridge */ /* synthetic */ Object mo1349() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
