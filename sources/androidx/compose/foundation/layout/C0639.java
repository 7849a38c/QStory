package androidx.compose.foundation.layout;

import androidx.compose.foundation.C1077;
import androidx.compose.ui.layout.InterfaceC1653;
import androidx.compose.ui.layout.InterfaceC1657;
import androidx.compose.ui.layout.InterfaceC1658;
import java.util.List;
import kotlin.collections.AbstractC4338;
import p205.C7893;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0639 implements InterfaceC1658 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f1795;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C0639 f1794 = new C0639(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C0639 f1793 = new C0639(1);

    public /* synthetic */ C0639(int i) {
        this.f1795 = i;
    }

    @Override // androidx.compose.ui.layout.InterfaceC1658
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC1657 mo1105(InterfaceC1653 interfaceC1653, List list, long j) {
        switch (this.f1795) {
            case 0:
                return interfaceC1653.mo1485(C7893.m13300(j), C7893.m13299(j), AbstractC4338.m8781(), new C1077(2));
            default:
                return interfaceC1653.mo1485(C7893.m13290(j) ? C7893.m13296(j) : 0, C7893.m13291(j) ? C7893.m13297(j) : 0, AbstractC4338.m8781(), new C1077(2));
        }
    }
}
