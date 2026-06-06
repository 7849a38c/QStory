package androidx.compose.runtime.snapshots;

import kotlin.C5175;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1288 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6554 f3768;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6554 f3769;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f3770;

    public /* synthetic */ C1288(InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542, int i) {
        this.f3770 = i;
        this.f3768 = interfaceC6554;
        this.f3769 = interfaceC65542;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f3770;
        C5175 c5175 = C5175.f14739;
        InterfaceC6554 interfaceC6554 = this.f3769;
        InterfaceC6554 interfaceC65542 = this.f3768;
        switch (i) {
            case 0:
                interfaceC65542.invoke(obj);
                interfaceC6554.invoke(obj);
                break;
            default:
                interfaceC65542.invoke(obj);
                interfaceC6554.invoke(obj);
                break;
        }
        return c5175;
    }
}
