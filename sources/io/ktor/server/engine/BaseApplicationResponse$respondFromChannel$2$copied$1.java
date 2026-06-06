package io.ktor.server.engine;

import com.android.dx.io.Opcodes;
import io.ktor.utils.io.AbstractC4244;
import io.ktor.utils.io.InterfaceC4247;
import io.ktor.utils.io.InterfaceC4252;
import kotlin.AbstractC5185;
import kotlin.C5176;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5401;
import p052.InterfaceC6554;
import p063.InterfaceC6862;
import top.suzhelan.qstory.hook.item.C5925;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "io.ktor.server.engine.BaseApplicationResponse$respondFromChannel$2$copied$1", f = "BaseApplicationResponse.kt", l = {Opcodes.XOR_INT_LIT16}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)J"}, k = 3, mv = {2, 0, 0})
final class BaseApplicationResponse$respondFromChannel$2$copied$1 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ Long $length;
    final /* synthetic */ InterfaceC4252 $readChannel;
    final /* synthetic */ InterfaceC4247 $this_use;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseApplicationResponse$respondFromChannel$2$copied$1(InterfaceC4252 interfaceC4252, InterfaceC4247 interfaceC4247, Long l, InterfaceC4357<? super BaseApplicationResponse$respondFromChannel$2$copied$1> interfaceC4357) {
        super(2, interfaceC4357);
        this.$readChannel = interfaceC4252;
        this.$this_use = interfaceC4247;
        this.$length = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        return new BaseApplicationResponse$respondFromChannel$2$copied$1(this.$readChannel, this.$this_use, this.$length, interfaceC4357);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC5401 interfaceC5401, InterfaceC4357<? super Long> interfaceC4357) {
        return ((BaseApplicationResponse$respondFromChannel$2$copied$1) create(interfaceC5401, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC5185.m10210(obj);
                return obj;
            }
            C5925.m11311("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5185.m10210(obj);
        InterfaceC4252 interfaceC4252 = this.$readChannel;
        InterfaceC4247 interfaceC4247 = this.$this_use;
        Long l = this.$length;
        long jLongValue = l != null ? l.longValue() : Long.MAX_VALUE;
        this.label = 1;
        Object objM8663 = AbstractC4244.m8663(interfaceC4252, interfaceC4247, jLongValue, this);
        return objM8663 == coroutineSingletons ? coroutineSingletons : objM8663;
    }
}
