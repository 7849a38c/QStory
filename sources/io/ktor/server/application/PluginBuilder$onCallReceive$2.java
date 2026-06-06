package io.ktor.server.application;

import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6548;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.application.PluginBuilder$onCallReceive$2", f = "PluginBuilder.kt", l = {109}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "PluginConfig", "Lio/ktor/server/application/飘花落叶言子楪哲世苏兰;", "Lio/ktor/server/application/飘花落叶言子楪哲苏世兰;", "call", "body", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lio/ktor/server/application/飘花落叶言子楪哲世苏兰;Lio/ktor/server/application/飘花落叶言子楪哲苏世兰;Ljava/lang/Object;)V"}, k = 3, mv = {2, 0, 0})
final class PluginBuilder$onCallReceive$2 extends SuspendLambda implements InterfaceC6548 {
    final /* synthetic */ InterfaceC6548 $block;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginBuilder$onCallReceive$2(InterfaceC6548 interfaceC6548, InterfaceC4356<? super PluginBuilder$onCallReceive$2> interfaceC4356) {
        super(4, interfaceC4356);
        this.$block = interfaceC6548;
    }

    @Override // p052.InterfaceC6548
    public final Object invoke(C4061 c4061, InterfaceC4064 interfaceC4064, Object obj, InterfaceC4356<? super C5175> interfaceC4356) {
        PluginBuilder$onCallReceive$2 pluginBuilder$onCallReceive$2 = new PluginBuilder$onCallReceive$2(this.$block, interfaceC4356);
        pluginBuilder$onCallReceive$2.L$0 = c4061;
        pluginBuilder$onCallReceive$2.L$1 = interfaceC4064;
        pluginBuilder$onCallReceive$2.L$2 = obj;
        return pluginBuilder$onCallReceive$2.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            C4061 c4061 = (C4061) this.L$0;
            InterfaceC4064 interfaceC4064 = (InterfaceC4064) this.L$1;
            Object obj2 = this.L$2;
            InterfaceC6548 interfaceC6548 = this.$block;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (interfaceC6548.invoke(c4061, interfaceC4064, obj2, this) == coroutineSingletons) {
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
