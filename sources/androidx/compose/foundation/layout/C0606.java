package androidx.compose.foundation.layout;

import androidx.compose.ui.AbstractC2128;
import androidx.compose.ui.layout.AbstractC1724;
import androidx.compose.ui.layout.InterfaceC1653;
import androidx.compose.ui.layout.InterfaceC1655;
import androidx.compose.ui.layout.InterfaceC1657;
import androidx.compose.ui.node.InterfaceC1773;
import kotlin.collections.AbstractC4338;
import p205.AbstractC7892;
import p205.C7893;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0606 extends AbstractC2128 implements InterfaceC1773 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public Direction f1697;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public float f1698;

    @Override // androidx.compose.ui.node.InterfaceC1773
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final InterfaceC1657 mo1101(InterfaceC1653 interfaceC1653, InterfaceC1655 interfaceC1655, long j) {
        int iM13300;
        int iM13296;
        int iM13297;
        int i;
        if (!C7893.m13292(j) || this.f1697 == Direction.Vertical) {
            iM13300 = C7893.m13300(j);
            iM13296 = C7893.m13296(j);
        } else {
            int iRound = Math.round(C7893.m13296(j) * this.f1698);
            int iM133002 = C7893.m13300(j);
            iM13300 = C7893.m13296(j);
            if (iRound < iM133002) {
                iRound = iM133002;
            }
            if (iRound <= iM13300) {
                iM13300 = iRound;
            }
            iM13296 = iM13300;
        }
        if (!C7893.m13293(j) || this.f1697 == Direction.Horizontal) {
            int iM13299 = C7893.m13299(j);
            int iM132972 = C7893.m13297(j);
            iM13297 = iM13299;
            i = iM132972;
        } else {
            int iRound2 = Math.round(C7893.m13297(j) * this.f1698);
            int iM132992 = C7893.m13299(j);
            iM13297 = C7893.m13297(j);
            if (iRound2 < iM132992) {
                iRound2 = iM132992;
            }
            if (iRound2 <= iM13297) {
                iM13297 = iRound2;
            }
            i = iM13297;
        }
        AbstractC1724 abstractC1724Mo3045 = interfaceC1655.mo3045(AbstractC7892.m13284(iM13300, iM13296, iM13297, i));
        return interfaceC1653.mo1485(abstractC1724Mo3045.f4998, abstractC1724Mo3045.f4996, AbstractC4338.m8781(), new C0595(abstractC1724Mo3045, 0));
    }
}
