package androidx.compose.material3.carousel;

import androidx.compose.animation.core.InterfaceC0349;
import androidx.compose.foundation.gestures.InterfaceC0507;
import androidx.compose.foundation.pager.C0769;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.material3.carousel.CarouselState$animateScrollToItem$2$1", f = "CarouselState.kt", l = {111}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/飘花落叶言子哲楪世苏兰;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Landroidx/compose/foundation/gestures/飘花落叶言子哲楪世苏兰;)V"}, k = 3, mv = {2, 0, 0})
final class CarouselState$animateScrollToItem$2$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ InterfaceC0349 $animationSpec;
    final /* synthetic */ int $targetPage;
    final /* synthetic */ AbstractC1113 $this_with;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselState$animateScrollToItem$2$1(AbstractC1113 abstractC1113, int i, InterfaceC0349 interfaceC0349, InterfaceC4356<? super CarouselState$animateScrollToItem$2$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$targetPage = i;
        this.$animationSpec = interfaceC0349;
    }

    private static final C5175 invokeSuspend$lambda$0(AbstractC1113 abstractC1113, InterfaceC0507 interfaceC0507, int i) {
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        CarouselState$animateScrollToItem$2$1 carouselState$animateScrollToItem$2$1 = new CarouselState$animateScrollToItem$2$1(null, this.$targetPage, this.$animationSpec, interfaceC4356);
        carouselState$animateScrollToItem$2$1.L$0 = obj;
        return carouselState$animateScrollToItem$2$1;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC0507 interfaceC0507, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((CarouselState$animateScrollToItem$2$1) create(interfaceC0507, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC5184.m10206(obj);
                return C5175.f14739;
            }
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        C0769 c0769 = new C0769((InterfaceC0507) this.L$0);
        int i2 = this.$targetPage;
        this.label = 1;
        invokeSuspend$lambda$0(null, c0769, new Integer(i2).intValue());
        throw null;
    }
}
