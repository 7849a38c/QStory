package io.ktor.server.response;

import io.ktor.utils.io.AbstractC4244;
import io.ktor.utils.io.AbstractC4246;
import io.ktor.utils.io.C4245;
import io.ktor.utils.io.C4249;
import io.ktor.utils.io.InterfaceC4247;
import kotlin.AbstractC5185;
import kotlin.C5176;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.io.InterfaceC5474;
import p052.InterfaceC6554;
import p063.InterfaceC6862;
import top.suzhelan.qstory.hook.item.C5925;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "io.ktor.server.response.ApplicationResponseFunctionsKt$respondSource$2", f = "ApplicationResponseFunctions.kt", l = {168}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/飘花落叶言子楪哲苏世兰;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lio/ktor/utils/io/飘花落叶言子楪哲苏世兰;)V"}, k = 3, mv = {2, 0, 0})
final class ApplicationResponseFunctionsKt$respondSource$2 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ InterfaceC5474 $source;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationResponseFunctionsKt$respondSource$2(InterfaceC5474 interfaceC5474, InterfaceC4357<? super ApplicationResponseFunctionsKt$respondSource$2> interfaceC4357) {
        super(2, interfaceC4357);
        this.$source = interfaceC5474;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        ApplicationResponseFunctionsKt$respondSource$2 applicationResponseFunctionsKt$respondSource$2 = new ApplicationResponseFunctionsKt$respondSource$2(this.$source, interfaceC4357);
        applicationResponseFunctionsKt$respondSource$2.L$0 = obj;
        return applicationResponseFunctionsKt$respondSource$2;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC4247 interfaceC4247, InterfaceC4357<? super C5176> interfaceC4357) {
        return ((ApplicationResponseFunctionsKt$respondSource$2) create(interfaceC4247, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5176 c5176 = C5176.f14739;
        if (i != 0) {
            if (i == 1) {
                AbstractC5185.m10210(obj);
                return c5176;
            }
            C5925.m11311("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5185.m10210(obj);
        InterfaceC4247 interfaceC4247 = (InterfaceC4247) this.L$0;
        InterfaceC5474 interfaceC5474 = this.$source;
        this.label = 1;
        C4245 c4245 = AbstractC4246.f12754;
        C4249 c4249 = (C4249) interfaceC4247;
        c4249.m8702().m10613(interfaceC5474);
        Object objM8686 = AbstractC4244.m8686(c4249, this);
        if (objM8686 != coroutineSingletons) {
            objM8686 = c5176;
        }
        return objM8686 == coroutineSingletons ? coroutineSingletons : c5176;
    }
}
