package top.yukonga.miuix.kmp.basic;

import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.runtime.InterfaceC1397;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.InterfaceC5400;
import kotlinx.coroutines.flow.C5244;
import kotlinx.coroutines.flow.C5283;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.ScrollBarKt$ScrollBar$3$1", f = "ScrollBar.kt", l = {303}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class ScrollBarKt$ScrollBar$3$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ InterfaceC5997 $adapter;
    final /* synthetic */ InterfaceC5400 $coroutineScope;
    final /* synthetic */ InterfaceC1395 $hideJob$delegate;
    final /* synthetic */ boolean $isHighlighted;
    final /* synthetic */ InterfaceC1397 $opacity$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollBarKt$ScrollBar$3$1(InterfaceC5997 interfaceC5997, boolean z, InterfaceC5400 interfaceC5400, InterfaceC1397 interfaceC1397, InterfaceC1395 interfaceC1395, InterfaceC4356<? super ScrollBarKt$ScrollBar$3$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$isHighlighted = z;
        this.$coroutineScope = interfaceC5400;
        this.$opacity$delegate = interfaceC1397;
        this.$hideJob$delegate = interfaceC1395;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new ScrollBarKt$ScrollBar$3$1(null, this.$isHighlighted, this.$coroutineScope, this.$opacity$delegate, this.$hideJob$delegate, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((ScrollBarKt$ScrollBar$3$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            C5283 c5283M2461 = AbstractC1367.m2461(new C5995(0));
            C5986 c5986 = new C5986(this.$isHighlighted, this.$coroutineScope, this.$opacity$delegate, this.$hideJob$delegate);
            this.label = 1;
            Object objMo8463 = c5283M2461.mo8463(new C5244(new Ref$IntRef(), c5986), this);
            if (objMo8463 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objMo8463 = c5175;
            }
            if (objMo8463 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC5184.m10206(obj);
        }
        return c5175;
    }
}
