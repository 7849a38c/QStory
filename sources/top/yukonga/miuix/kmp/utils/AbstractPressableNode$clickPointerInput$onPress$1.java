package top.yukonga.miuix.kmp.utils;

import androidx.compose.foundation.gestures.InterfaceC0552;
import androidx.compose.foundation.interaction.InterfaceC0580;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.AbstractC5398;
import p052.InterfaceC6547;
import p063.InterfaceC6858;
import p112.C7325;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.utils.AbstractPressableNode$clickPointerInput$onPress$1", f = "Pressable.kt", l = {365}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/飘花落叶言子苏兰楪世哲;", "L飘花落叶言子世哲兰楪苏/飘花落叶言子楪世苏兰哲;", "offset", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Landroidx/compose/foundation/gestures/飘花落叶言子苏兰楪世哲;L飘花落叶言子世哲兰楪苏/飘花落叶言子楪世苏兰哲;)V"}, k = 3, mv = {2, 3, 0})
final class AbstractPressableNode$clickPointerInput$onPress$1 extends SuspendLambda implements InterfaceC6547 {
    /* synthetic */ long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC6054 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPressableNode$clickPointerInput$onPress$1(AbstractC6054 abstractC6054, InterfaceC4356<? super AbstractPressableNode$clickPointerInput$onPress$1> interfaceC4356) {
        super(3, interfaceC4356);
        this.this$0 = abstractC6054;
    }

    @Override // p052.InterfaceC6547
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m11346invoked4ec7I((InterfaceC0552) obj, ((C7325) obj2).f19545, (InterfaceC4356) obj3);
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m11346invoked4ec7I(InterfaceC0552 interfaceC0552, long j, InterfaceC4356<? super C5175> interfaceC4356) {
        AbstractPressableNode$clickPointerInput$onPress$1 abstractPressableNode$clickPointerInput$onPress$1 = new AbstractPressableNode$clickPointerInput$onPress$1(this.this$0, interfaceC4356);
        abstractPressableNode$clickPointerInput$onPress$1.L$0 = interfaceC0552;
        abstractPressableNode$clickPointerInput$onPress$1.J$0 = j;
        return abstractPressableNode$clickPointerInput$onPress$1.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10503;
        InterfaceC0552 interfaceC0552 = (InterfaceC0552) this.L$0;
        long j = this.J$0;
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
        AbstractC6054 abstractC6054 = this.this$0;
        if (abstractC6054.f16569) {
            this.L$0 = null;
            this.J$0 = j;
            this.label = 1;
            InterfaceC0580 interfaceC0580 = abstractC6054.f16571;
            if (interfaceC0580 == null || (objM10503 = AbstractC5398.m10503(new AbstractPressableNode$handlePressInteraction$2$1(interfaceC0552, j, interfaceC0580, abstractC6054, null), this)) != coroutineSingletons) {
                objM10503 = c5175;
            }
            if (objM10503 == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return c5175;
    }
}
