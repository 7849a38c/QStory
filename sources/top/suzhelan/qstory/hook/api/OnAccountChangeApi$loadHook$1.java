package top.suzhelan.qstory.hook.api;

import kotlin.AbstractC5185;
import kotlin.C5176;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.AbstractC5399;
import kotlinx.coroutines.InterfaceC5401;
import lin.xposed.hook.util.qq.QQEnvTool;
import p052.InterfaceC6554;
import p063.InterfaceC6862;
import p287.AbstractC8405;
import top.suzhelan.qstory.hook.item.C5925;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "top.suzhelan.qstory.hook.api.OnAccountChangeApi$loadHook$1", f = "OnAccountChangeApi.kt", l = {33}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class OnAccountChangeApi$loadHook$1 extends SuspendLambda implements InterfaceC6554 {
    int label;
    final /* synthetic */ C5811 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnAccountChangeApi$loadHook$1(C5811 c5811, InterfaceC4357<? super OnAccountChangeApi$loadHook$1> interfaceC4357) {
        super(2, interfaceC4357);
        this.this$0 = c5811;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        return new OnAccountChangeApi$loadHook$1(this.this$0, interfaceC4357);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC5401 interfaceC5401, InterfaceC4357<? super C5176> interfaceC4357) {
        return ((OnAccountChangeApi$loadHook$1) create(interfaceC5401, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0 && i != 1) {
            C5925.m11311(AbstractC8405.m13972(1261));
            return null;
        }
        AbstractC5185.m10210(obj);
        do {
            C5811 c5811 = this.this$0;
            if (c5811.f15933 != null) {
                return C5176.f14739;
            }
            c5811.f15933 = QQEnvTool.getCurrentUin();
            this.label = 1;
        } while (AbstractC5399.m10499(1000L, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
