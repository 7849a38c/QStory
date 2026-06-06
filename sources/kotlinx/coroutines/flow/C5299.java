package kotlinx.coroutines.flow;

import kotlin.C5175;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbstractC5218;
import p052.InterfaceC6550;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5299 implements InterfaceC5318 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC6554 f14881;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC6550 f14882;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC5318 f14883;

    public C5299(InterfaceC5318 interfaceC5318, InterfaceC6554 interfaceC6554, InterfaceC6550 interfaceC6550) {
        this.f14883 = interfaceC5318;
        this.f14881 = interfaceC6554;
        this.f14882 = interfaceC6550;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪兰哲世苏] */
    @Override // kotlinx.coroutines.flow.InterfaceC5318
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo8463(InterfaceC5317 interfaceC5317, InterfaceC4356 interfaceC4356) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = AbstractC5218.f14807;
        Object objMo8463 = this.f14883.mo8463(new C5300(this, ref$ObjectRef, interfaceC5317), interfaceC4356);
        return objMo8463 == CoroutineSingletons.COROUTINE_SUSPENDED ? objMo8463 : C5175.f14739;
    }
}
