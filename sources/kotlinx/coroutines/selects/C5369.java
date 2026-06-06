package kotlinx.coroutines.selects;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import kotlinx.coroutines.InterfaceC5397;
import kotlinx.coroutines.internal.AbstractC5360;
import p052.InterfaceC6547;

/* JADX INFO: renamed from: kotlinx.coroutines.selects.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5369 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final InterfaceC6547 f14971;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final SuspendLambda f14972;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Object f14973;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6547 f14974;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6547 f14975;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f14976;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f14977 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public Object f14978;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ C5368 f14979;

    public C5369(C5368 c5368, Object obj, InterfaceC6547 interfaceC6547, InterfaceC6547 interfaceC65472, C4484 c4484, SuspendLambda suspendLambda, InterfaceC6547 interfaceC65473) {
        this.f14979 = c5368;
        this.f14976 = obj;
        this.f14975 = interfaceC6547;
        this.f14974 = interfaceC65472;
        this.f14973 = c4484;
        this.f14972 = suspendLambda;
        this.f14971 = interfaceC65473;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m10421() {
        Object obj = this.f14978;
        if (obj instanceof AbstractC5360) {
            ((AbstractC5360) obj).mo10263(this.f14977, this.f14979.f14970);
            return;
        }
        InterfaceC5397 interfaceC5397 = obj instanceof InterfaceC5397 ? (InterfaceC5397) obj : null;
        if (interfaceC5397 != null) {
            interfaceC5397.dispose();
        }
    }
}
