package io.modelcontextprotocol.kotlin.sdk.shared;

import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6550;
import p056.C6674;
import p056.InterfaceC6832;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.modelcontextprotocol.kotlin.sdk.shared.Protocol$request$5", f = "Protocol.kt", l = {395}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 1, 0})
final class Protocol$request$5 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ C6674 $message;
    final /* synthetic */ InterfaceC6832 $messageId;
    int label;
    final /* synthetic */ AbstractC4306 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Protocol$request$5(AbstractC4306 abstractC4306, C6674 c6674, InterfaceC6832 interfaceC6832, InterfaceC4356<? super Protocol$request$5> interfaceC4356) {
        super(2, interfaceC4356);
        this.this$0 = abstractC4306;
        this.$message = c6674;
        this.$messageId = interfaceC6832;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$lambda$0(InterfaceC6832 interfaceC6832) {
        return "Sending request message with id: " + interfaceC6832;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new Protocol$request$5(this.this$0, this.$message, this.$messageId, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((Protocol$request$5) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            AbstractC4310.f12887.mo9057(new C4307(this.$messageId, 0));
            InterfaceC4308 interfaceC4308 = this.this$0.f12878;
            if (interfaceC4308 == null) {
                return null;
            }
            C6674 c6674 = this.$message;
            this.label = 1;
            if (((AbstractC4309) interfaceC4308).m8752(c6674, this) == coroutineSingletons) {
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
