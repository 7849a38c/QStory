package androidx.compose.ui.layout;

import androidx.compose.ui.InterfaceC2124;
import androidx.compose.ui.node.AbstractC1754;
import p205.AbstractC7892;

/* JADX INFO: renamed from: androidx.compose.ui.layout.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1668 extends InterfaceC2124 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    default int m3085(AbstractC1754 abstractC1754, InterfaceC1698 interfaceC1698, int i) {
        return mo1862(new C1690(abstractC1754, abstractC1754.getLayoutDirection()), new C1654(interfaceC1698, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), AbstractC7892.m13283(0, i, 0, 0, 13)).mo1464();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    default int m3086(AbstractC1754 abstractC1754, InterfaceC1698 interfaceC1698, int i) {
        return mo1862(new C1690(abstractC1754, abstractC1754.getLayoutDirection()), new C1654(interfaceC1698, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), AbstractC7892.m13283(0, 0, 0, i, 7)).mo1463();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    default int m3087(AbstractC1754 abstractC1754, InterfaceC1698 interfaceC1698, int i) {
        return mo1862(new C1690(abstractC1754, abstractC1754.getLayoutDirection()), new C1654(interfaceC1698, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), AbstractC7892.m13283(0, i, 0, 0, 13)).mo1464();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    default int m3088(AbstractC1754 abstractC1754, InterfaceC1698 interfaceC1698, int i) {
        return mo1862(new C1690(abstractC1754, abstractC1754.getLayoutDirection()), new C1654(interfaceC1698, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), AbstractC7892.m13283(0, 0, 0, i, 7)).mo1463();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    InterfaceC1657 mo1862(InterfaceC1653 interfaceC1653, InterfaceC1655 interfaceC1655, long j);
}
