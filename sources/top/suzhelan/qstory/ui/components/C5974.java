package top.suzhelan.qstory.ui.components;

import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.ui.InterfaceC2129;
import java.util.List;
import kotlin.C5175;
import kotlin.InterfaceC5167;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p354.C8883;
import p354.C8886;
import p354.InterfaceC8882;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5974 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC2129 f16241;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ boolean f16242;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC5167 f16243;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ int f16244;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC8882 f16245;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ List f16246;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f16247;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16248;

    public /* synthetic */ C5974(InterfaceC8882 interfaceC8882, List list, int i, boolean z, InterfaceC2129 interfaceC2129, InterfaceC5167 interfaceC5167, int i2, int i3) {
        this.f16248 = i3;
        this.f16245 = interfaceC8882;
        this.f16246 = list;
        this.f16247 = i;
        this.f16242 = z;
        this.f16241 = interfaceC2129;
        this.f16243 = interfaceC5167;
        this.f16244 = i2;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16248;
        C5175 c5175 = C5175.f14739;
        int i2 = this.f16244;
        InterfaceC5167 interfaceC5167 = this.f16243;
        InterfaceC8882 interfaceC8882 = this.f16245;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iM2460 = AbstractC1367.m2460(i2 | 1);
                AbstractC5960.m11285((C8886) interfaceC8882, this.f16246, this.f16247, this.f16242, this.f16241, (InterfaceC6539) interfaceC5167, (InterfaceC1373) obj, iM2460);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM24602 = AbstractC1367.m2460(i2 | 1);
                AbstractC5960.m11290((C8883) interfaceC8882, this.f16246, this.f16247, this.f16242, this.f16241, (InterfaceC6550) interfaceC5167, (InterfaceC1373) obj, iM24602);
                break;
        }
        return c5175;
    }
}
