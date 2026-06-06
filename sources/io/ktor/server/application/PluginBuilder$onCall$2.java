package io.ktor.server.application;

import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6547;
import p052.InterfaceC6548;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.application.PluginBuilder$onCall$2", f = "PluginBuilder.kt", l = {90}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "PluginConfig", "Lio/ktor/server/application/飘花落叶言子楪苏兰哲世;", "Lio/ktor/server/application/飘花落叶言子楪哲苏世兰;", "call", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<unused var>", "<anonymous>", "(Lio/ktor/server/application/OnCallContext;Lio/ktor/server/application/PipelineCall;V)V"}, k = 3, mv = {2, 0, 0})
final class PluginBuilder$onCall$2 extends SuspendLambda implements InterfaceC6548 {
    final /* synthetic */ InterfaceC6547 $block;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginBuilder$onCall$2(InterfaceC6547 interfaceC6547, InterfaceC4356<? super PluginBuilder$onCall$2> interfaceC4356) {
        super(4, interfaceC4356);
        this.$block = interfaceC6547;
    }

    @Override // p052.InterfaceC6548
    public final Object invoke(C4069 c4069, InterfaceC4064 interfaceC4064, C5175 c5175, InterfaceC4356<? super C5175> interfaceC4356) {
        PluginBuilder$onCall$2 pluginBuilder$onCall$2 = new PluginBuilder$onCall$2(this.$block, interfaceC4356);
        pluginBuilder$onCall$2.L$0 = c4069;
        pluginBuilder$onCall$2.L$1 = interfaceC4064;
        return pluginBuilder$onCall$2.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            C4069 c4069 = (C4069) this.L$0;
            InterfaceC4064 interfaceC4064 = (InterfaceC4064) this.L$1;
            InterfaceC6547 interfaceC6547 = this.$block;
            this.L$0 = null;
            this.label = 1;
            if (interfaceC6547.invoke(c4069, interfaceC4064, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC5184.m10206(obj);
        }
        return C5175.f14739;
    }
}
