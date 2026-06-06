package androidx.compose.foundation;

import androidx.compose.runtime.snapshots.AbstractC1280;
import androidx.compose.runtime.snapshots.AbstractC1286;
import androidx.compose.runtime.snapshots.C1287;
import androidx.compose.ui.node.InterfaceC1764;
import com.materialkolor.dynamiccolor.C3805;
import p052.InterfaceC6554;
import p265.C8256;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.foundation.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1021 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6554 f2989;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2990;

    public /* synthetic */ C1021(InterfaceC6554 interfaceC6554, int i) {
        this.f2990 = i;
        this.f2989 = interfaceC6554;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        C3805 c3805;
        int i = this.f2990;
        InterfaceC6554 interfaceC6554 = this.f2989;
        switch (i) {
            case 0:
                InterfaceC1764 interfaceC1764 = (InterfaceC1764) obj;
                if (!(interfaceC1764 instanceof C1025)) {
                    C5880.m11233("Node is not a GestureNode instance");
                    return null;
                }
                Boolean bool = (Boolean) interfaceC6554.invoke(((C1025) interfaceC1764).f3002);
                bool.getClass();
                return bool;
            case 1:
                AbstractC1286 abstractC1286 = (AbstractC1286) interfaceC6554.invoke((C1287) obj);
                synchronized (AbstractC1280.f3744) {
                    AbstractC1280.f3743 = AbstractC1280.f3743.m2282(abstractC1286.mo2200());
                }
                return abstractC1286;
            default:
                C8256 c8256 = (C8256) obj;
                return Double.valueOf((c8256 == null || (c3805 = (C3805) interfaceC6554.invoke(c8256)) == null) ? 50.0d : c3805.m8149(c8256));
        }
    }
}
