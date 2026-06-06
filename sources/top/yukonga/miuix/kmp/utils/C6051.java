package top.yukonga.miuix.kmp.utils;

import androidx.compose.foundation.InterfaceC1095;
import androidx.compose.foundation.interaction.InterfaceC0579;
import androidx.compose.ui.graphics.C1599;
import androidx.compose.ui.node.InterfaceC1787;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6051 implements InterfaceC1095 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f16550;

    public C6051(long j) {
        this.f16550 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6051) {
            return C1599.m2939(this.f16550, ((C6051) obj).f16550);
        }
        return false;
    }

    @Override // androidx.compose.foundation.InterfaceC1095
    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f16550);
    }

    @Override // androidx.compose.foundation.InterfaceC1095
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC1787 mo1934(InterfaceC0579 interfaceC0579) {
        interfaceC0579.getClass();
        return new C6052(interfaceC0579, this.f16550);
    }
}
