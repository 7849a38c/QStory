package io.ktor.server.engine;

import io.ktor.server.cio.C4080;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.engine.ApplicationEngine$startSuspend$2", f = "ApplicationEngine.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lio/ktor/server/engine/飘花落叶言子楪世苏哲兰;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)Lio/ktor/server/engine/飘花落叶言子楪世苏哲兰;"}, k = 3, mv = {2, 0, 0})
final class ApplicationEngine$startSuspend$2 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ boolean $wait;
    int label;
    final /* synthetic */ InterfaceC4093 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationEngine$startSuspend$2(InterfaceC4093 interfaceC4093, boolean z, InterfaceC4356<? super ApplicationEngine$startSuspend$2> interfaceC4356) {
        super(2, interfaceC4356);
        this.this$0 = interfaceC4093;
        this.$wait = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new ApplicationEngine$startSuspend$2(this.this$0, this.$wait, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super InterfaceC4093> interfaceC4356) {
        return ((ApplicationEngine$startSuspend$2) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        return ((C4080) this.this$0).m8492(this.$wait);
    }
}
