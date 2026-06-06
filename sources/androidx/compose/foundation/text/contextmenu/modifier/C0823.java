package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.C1030;
import androidx.compose.foundation.text.contextmenu.provider.InterfaceC0827;
import androidx.compose.foundation.text.selection.C0914;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1362;
import androidx.compose.ui.layout.InterfaceC1695;
import androidx.compose.ui.node.AbstractC1788;
import androidx.compose.ui.node.InterfaceC1783;
import kotlinx.coroutines.C5416;
import p052.InterfaceC6554;
import p112.C7324;
import p121.C7384;

/* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0823 extends AbstractC1788 implements InterfaceC1783, InterfaceC0827 {

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public C5416 f2341;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public C0914 f2342;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public InterfaceC6554 f2343;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public InterfaceC6554 f2344;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public C0824 f2345;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final C1362 f2340 = AbstractC1367.m2486(new C1030(this, 4));

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public C7324 f2339 = C7324.f19540;

    public C0823(C0824 c0824, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542, C0914 c0914) {
        this.f2345 = c0824;
        this.f2344 = interfaceC6554;
        this.f2343 = interfaceC65542;
        this.f2342 = c0914;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.InterfaceC0827
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public final C7384 mo1629() {
        return (C7384) this.f2340.getValue();
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.InterfaceC0827
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏 */
    public final long mo1630(InterfaceC1695 interfaceC1695) {
        return mo1631(interfaceC1695).m12492();
    }

    @Override // androidx.compose.ui.AbstractC2128
    /* JADX INFO: renamed from: 飘花落叶言子哲苏世楪兰 */
    public final void mo1125() {
        C0824 c0824 = this.f2345;
        c0824.f2346 = ToolbarHandlerState.Detached;
        c0824.f2347 = null;
    }

    @Override // androidx.compose.ui.AbstractC2128
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世 */
    public final void mo1100() {
        C0824 c0824 = this.f2345;
        c0824.f2346 = ToolbarHandlerState.Attached;
        c0824.f2347 = this;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.InterfaceC0827
    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪 */
    public final C7324 mo1631(InterfaceC1695 interfaceC1695) {
        if (!this.f6278) {
            return this.f2339;
        }
        C7324 c7324 = (C7324) this.f2342.invoke(interfaceC1695);
        if (c7324 == null) {
            return this.f2339;
        }
        this.f2339 = c7324;
        return c7324;
    }
}
