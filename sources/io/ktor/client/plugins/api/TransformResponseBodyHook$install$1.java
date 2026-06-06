package io.ktor.client.plugins.api;

import io.ktor.client.call.C3867;
import io.ktor.client.statement.C3944;
import io.ktor.http.content.C3991;
import io.ktor.util.pipeline.AbstractC4193;
import io.ktor.utils.io.InterfaceC4251;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import lin.xposed.hook.javaplugin.C5553;
import p052.InterfaceC6541;
import p052.InterfaceC6547;
import p059.C6853;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", l = {104, 111}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/飘花落叶言子楪世哲兰苏;", "Lio/ktor/client/statement/飘花落叶言子楪世苏兰哲;", "Lio/ktor/client/call/飘花落叶言子楪世苏哲兰;", "it", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lio/ktor/util/pipeline/飘花落叶言子楪世哲兰苏;Lio/ktor/client/statement/飘花落叶言子楪世苏兰哲;)V"}, k = 3, mv = {2, 0, 0})
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements InterfaceC6547 {
    final /* synthetic */ InterfaceC6541 $handler;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformResponseBodyHook$install$1(InterfaceC6541 interfaceC6541, InterfaceC4356<? super TransformResponseBodyHook$install$1> interfaceC4356) {
        super(3, interfaceC4356);
        this.$handler = interfaceC6541;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(AbstractC4193 abstractC4193, C3944 c3944, InterfaceC4356<? super C5175> interfaceC4356) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1(this.$handler, interfaceC4356);
        transformResponseBodyHook$install$1.L$0 = abstractC4193;
        return transformResponseBodyHook$install$1.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            AbstractC4193 abstractC4193 = (AbstractC4193) this.L$0;
            C3944 c3944 = (C3944) abstractC4193.mo8577();
            C6853 c6853 = c3944.f12154;
            if (c3944.f12153 instanceof InterfaceC4251) {
                ((C3867) abstractC4193.f12660).m8263();
                throw null;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC5184.m10206(obj);
                    return c5175;
                }
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C6853 c68532 = (C6853) this.L$1;
            AbstractC4193 abstractC41932 = (AbstractC4193) this.L$0;
            AbstractC5184.m10206(obj);
            if (obj != null) {
                if (!(obj instanceof C3991) && !c68532.f18302.isInstance(obj)) {
                    C5553.m10829("transformResponseBody returned ", obj, " but expected value of type ", c68532);
                    return null;
                }
                C3944 c39442 = new C3944(c68532, obj);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (abstractC41932.mo8580(c39442, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return c5175;
    }
}
