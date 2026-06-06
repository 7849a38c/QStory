package kotlinx.coroutines.flow;

import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", l = {189, 189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/飘花落叶言子楪苏世兰哲;", "it", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements InterfaceC6547 {
    final /* synthetic */ InterfaceC6550 $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MergeKt$flatMapLatest$1(InterfaceC6550 interfaceC6550, InterfaceC4356<? super FlowKt__MergeKt$flatMapLatest$1> interfaceC4356) {
        super(3, interfaceC4356);
        this.$transform = interfaceC6550;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(InterfaceC5317 interfaceC5317, Object obj, InterfaceC4356<? super C5175> interfaceC4356) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, interfaceC4356);
        flowKt__MergeKt$flatMapLatest$1.L$0 = interfaceC5317;
        flowKt__MergeKt$flatMapLatest$1.L$1 = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5317 interfaceC5317 = (InterfaceC5317) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            InterfaceC6550 interfaceC6550 = this.$transform;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = interfaceC5317;
            this.label = 1;
            obj = interfaceC6550.invoke(obj2, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                AbstractC5184.m10206(obj);
            }
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        interfaceC5317 = (InterfaceC5317) this.L$2;
        AbstractC5184.m10206(obj);
        InterfaceC5318 interfaceC5318 = (InterfaceC5318) obj;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
        if (interfaceC5317 instanceof AbstractC5274) {
            throw null;
        }
        Object objMo8463 = interfaceC5318.mo8463(interfaceC5317, this);
        if (objMo8463 != coroutineSingletons) {
            objMo8463 = c5175;
        }
        return objMo8463 == coroutineSingletons ? coroutineSingletons : c5175;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC5317 interfaceC5317 = (InterfaceC5317) this.L$0;
        InterfaceC5318 interfaceC5318 = (InterfaceC5318) this.$transform.invoke(this.L$1, this);
        if (interfaceC5317 instanceof AbstractC5274) {
            throw null;
        }
        interfaceC5318.mo8463(interfaceC5317, this);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return C5175.f14739;
    }
}
