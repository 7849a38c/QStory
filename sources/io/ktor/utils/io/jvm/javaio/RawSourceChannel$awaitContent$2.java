package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.C4236;
import java.io.EOFException;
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
@InterfaceC6858(c = "io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$2", f = "Reading.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 0, 0})
final class RawSourceChannel$awaitContent$2 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ int $min;
    int label;
    final /* synthetic */ C4221 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawSourceChannel$awaitContent$2(C4221 c4221, int i, InterfaceC4356<? super RawSourceChannel$awaitContent$2> interfaceC4356) {
        super(2, interfaceC4356);
        this.this$0 = c4221;
        this.$min = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new RawSourceChannel$awaitContent$2(this.this$0, this.$min, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((RawSourceChannel$awaitContent$2) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        long jMo10598 = 0;
        while (this.this$0.f12716.f15142 < this.$min && jMo10598 >= 0) {
            try {
                C4221 c4221 = this.this$0;
                jMo10598 = c4221.f12718.mo10598(c4221.f12716, Long.MAX_VALUE);
            } catch (EOFException unused) {
                jMo10598 = -1;
            }
        }
        if (jMo10598 == -1) {
            this.this$0.f12718.close();
            this.this$0.f12715.m10551();
            this.this$0.f12717 = new C4236(null);
        }
        return C5175.f14739;
    }
}
