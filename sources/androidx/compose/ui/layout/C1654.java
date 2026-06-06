package androidx.compose.ui.layout;

import net.bytebuddy.asm.Advice;
import p205.C7893;

/* JADX INFO: renamed from: androidx.compose.ui.layout.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1654 implements InterfaceC1655 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Enum f4852;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC1698 f4853;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Enum f4854;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f4855;

    public /* synthetic */ C1654(InterfaceC1698 interfaceC1698, Enum r2, Enum r3, int i) {
        this.f4855 = i;
        this.f4853 = interfaceC1698;
        this.f4854 = r2;
        this.f4852 = r3;
    }

    @Override // androidx.compose.ui.layout.InterfaceC1698
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final int mo3044(int i) {
        switch (this.f4855) {
        }
        return this.f4853.mo3044(i);
    }

    @Override // androidx.compose.ui.layout.InterfaceC1655
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final AbstractC1724 mo3045(long j) {
        switch (this.f4855) {
            case 0:
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight = (MeasuringIntrinsics$IntrinsicWidthHeight) this.f4852;
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight2 = MeasuringIntrinsics$IntrinsicWidthHeight.Width;
                MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax = (MeasuringIntrinsics$IntrinsicMinMax) this.f4854;
                int iM13296 = Advice.MethodSizeHandler.UNDEFINED_SIZE;
                InterfaceC1698 interfaceC1698 = this.f4853;
                if (measuringIntrinsics$IntrinsicWidthHeight == measuringIntrinsics$IntrinsicWidthHeight2) {
                    int iMo3048 = measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC1698.mo3048(C7893.m13297(j)) : interfaceC1698.mo3049(C7893.m13297(j));
                    if (C7893.m13293(j)) {
                        iM13296 = C7893.m13297(j);
                    }
                    return new C1705(iMo3048, iM13296, 1);
                }
                int iMo3047 = measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC1698.mo3047(C7893.m13296(j)) : interfaceC1698.mo3044(C7893.m13296(j));
                if (C7893.m13292(j)) {
                    iM13296 = C7893.m13296(j);
                }
                return new C1705(iM13296, iMo3047, 1);
            default:
                IntrinsicWidthHeight intrinsicWidthHeight = (IntrinsicWidthHeight) this.f4852;
                IntrinsicWidthHeight intrinsicWidthHeight2 = IntrinsicWidthHeight.Width;
                IntrinsicMinMax intrinsicMinMax = (IntrinsicMinMax) this.f4854;
                int iM132962 = Advice.MethodSizeHandler.UNDEFINED_SIZE;
                InterfaceC1698 interfaceC16982 = this.f4853;
                if (intrinsicWidthHeight == intrinsicWidthHeight2) {
                    int iMo30482 = intrinsicMinMax == IntrinsicMinMax.Max ? interfaceC16982.mo3048(C7893.m13297(j)) : interfaceC16982.mo3049(C7893.m13297(j));
                    if (C7893.m13293(j)) {
                        iM132962 = C7893.m13297(j);
                    }
                    return new C1705(iMo30482, iM132962, 0);
                }
                int iMo30472 = intrinsicMinMax == IntrinsicMinMax.Max ? interfaceC16982.mo3047(C7893.m13296(j)) : interfaceC16982.mo3044(C7893.m13296(j));
                if (C7893.m13292(j)) {
                    iM132962 = C7893.m13296(j);
                }
                return new C1705(iM132962, iMo30472, 0);
        }
    }

    @Override // androidx.compose.ui.layout.InterfaceC1698
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final Object mo3046() {
        switch (this.f4855) {
        }
        return this.f4853.mo3046();
    }

    @Override // androidx.compose.ui.layout.InterfaceC1698
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int mo3047(int i) {
        switch (this.f4855) {
        }
        return this.f4853.mo3047(i);
    }

    @Override // androidx.compose.ui.layout.InterfaceC1698
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int mo3048(int i) {
        switch (this.f4855) {
        }
        return this.f4853.mo3048(i);
    }

    @Override // androidx.compose.ui.layout.InterfaceC1698
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final int mo3049(int i) {
        switch (this.f4855) {
        }
        return this.f4853.mo3049(i);
    }
}
