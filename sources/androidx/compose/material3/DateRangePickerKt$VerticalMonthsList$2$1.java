package androidx.compose.material3;

import androidx.compose.foundation.lazy.C0741;
import androidx.compose.foundation.lazy.C0744;
import androidx.compose.material3.internal.AbstractC1136;
import androidx.compose.runtime.AbstractC1367;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p048.C6515;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", l = {901}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 0, 0})
final class DateRangePickerKt$VerticalMonthsList$2$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ AbstractC1136 $calendarModel;
    final /* synthetic */ C0741 $lazyListState;
    final /* synthetic */ InterfaceC6554 $onDisplayedMonthChange;
    final /* synthetic */ C6515 $yearRange;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerKt$VerticalMonthsList$2$1(C0741 c0741, InterfaceC6554 interfaceC6554, AbstractC1136 abstractC1136, C6515 c6515, InterfaceC4356<? super DateRangePickerKt$VerticalMonthsList$2$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$lazyListState = c0741;
        this.$onDisplayedMonthChange = interfaceC6554;
        this.$yearRange = c6515;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new DateRangePickerKt$VerticalMonthsList$2$1(this.$lazyListState, this.$onDisplayedMonthChange, null, this.$yearRange, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((DateRangePickerKt$VerticalMonthsList$2$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            C0741 c0741 = this.$lazyListState;
            InterfaceC6554 interfaceC6554 = this.$onDisplayedMonthChange;
            C6515 c6515 = this.$yearRange;
            this.label = 1;
            int i2 = AbstractC1187.f3391;
            Object objMo8463 = AbstractC1367.m2461(new C0744(c0741, 1)).mo8463(new C1182(c0741, interfaceC6554, c6515), this);
            if (objMo8463 != coroutineSingletons) {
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
