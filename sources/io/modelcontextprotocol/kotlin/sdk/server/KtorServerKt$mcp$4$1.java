package io.modelcontextprotocol.kotlin.sdk.server;

import io.ktor.server.sse.InterfaceC4171;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p242.AbstractC8139;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.modelcontextprotocol.kotlin.sdk.server.KtorServerKt$mcp$4$1", f = "KtorServer.kt", l = {51}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/server/sse/飘花落叶言子楪世哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lio/ktor/server/sse/飘花落叶言子楪世哲兰苏;)V"}, k = 3, mv = {2, 1, 0})
final class KtorServerKt$mcp$4$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ InterfaceC6539 $block;
    final /* synthetic */ AbstractC8139 $transports;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtorServerKt$mcp$4$1(AbstractC8139 abstractC8139, InterfaceC6539 interfaceC6539, InterfaceC4356<? super KtorServerKt$mcp$4$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$transports = abstractC8139;
        this.$block = interfaceC6539;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        KtorServerKt$mcp$4$1 ktorServerKt$mcp$4$1 = new KtorServerKt$mcp$4$1(this.$transports, this.$block, interfaceC4356);
        ktorServerKt$mcp$4$1.L$0 = obj;
        return ktorServerKt$mcp$4$1;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC4171 interfaceC4171, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((KtorServerKt$mcp$4$1) create(interfaceC4171, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i != 0) {
            if (i == 1) {
                AbstractC5184.m10206(obj);
                return c5175;
            }
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        InterfaceC4171 interfaceC4171 = (InterfaceC4171) this.L$0;
        this.label = 1;
        AbstractC4291.m8741(interfaceC4171, "/message", this);
        return c5175 == coroutineSingletons ? coroutineSingletons : c5175;
    }
}
