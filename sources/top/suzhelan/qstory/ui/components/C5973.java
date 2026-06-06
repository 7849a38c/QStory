package top.suzhelan.qstory.ui.components;

import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.ui.InterfaceC2129;
import java.util.List;
import kotlin.C5175;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p354.C8884;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5973 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ int f16234;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f16235;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ Object f16236;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ Object f16237;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC2129 f16238;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ boolean f16239;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16240 = 1;

    public /* synthetic */ C5973(String str, InterfaceC2129 interfaceC2129, boolean z, InterfaceC6539 interfaceC6539, int i, int i2) {
        this.f16236 = str;
        this.f16238 = interfaceC2129;
        this.f16239 = z;
        this.f16237 = interfaceC6539;
        this.f16235 = i;
        this.f16234 = i2;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16240;
        C5175 c5175 = C5175.f14739;
        Object obj3 = this.f16237;
        Object obj4 = this.f16236;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iM2460 = AbstractC1367.m2460(this.f16234 | 1);
                AbstractC5960.m11283((C8884) obj4, (List) obj3, this.f16235, this.f16239, this.f16238, (InterfaceC1373) obj, iM2460);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM24602 = AbstractC1367.m2460(this.f16235 | 1);
                AbstractC5960.m11288((String) obj4, this.f16238, this.f16239, (InterfaceC6539) obj3, (InterfaceC1373) obj, iM24602, this.f16234);
                break;
        }
        return c5175;
    }

    public /* synthetic */ C5973(C8884 c8884, List list, int i, boolean z, InterfaceC2129 interfaceC2129, int i2) {
        this.f16236 = c8884;
        this.f16237 = list;
        this.f16235 = i;
        this.f16239 = z;
        this.f16238 = interfaceC2129;
        this.f16234 = i2;
    }
}
