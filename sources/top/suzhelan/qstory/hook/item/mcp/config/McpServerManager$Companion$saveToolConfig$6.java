package top.suzhelan.qstory.hook.item.mcp.config;

import com.bumptech.glide.AbstractC3056;
import java.util.LinkedHashMap;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p088.C7148;
import p325.AbstractC8754;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.suzhelan.qstory.hook.item.mcp.config.McpServerManager$Companion$saveToolConfig$6", f = "McpServerManager.kt", l = {175}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class McpServerManager$Companion$saveToolConfig$6 extends SuspendLambda implements InterfaceC6550 {
    int label;

    public McpServerManager$Companion$saveToolConfig$6(InterfaceC4356<? super McpServerManager$Companion$saveToolConfig$6> interfaceC4356) {
        super(2, interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new McpServerManager$Companion$saveToolConfig$6(interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((McpServerManager$Companion$saveToolConfig$6) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C5175 c5175 = C5175.f14739;
        if (i != 0) {
            if (i == 1) {
                AbstractC5184.m10206(obj);
                return c5175;
            }
            C5880.m11233(AbstractC3056.m6668(-3540420471845834419L));
            return null;
        }
        AbstractC5184.m10206(obj);
        C5866 c5866 = C5866.f16027;
        if (c5866 != null) {
            this.label = 1;
            AbstractC3056.m6668(-3540547847690931891L);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AbstractC3056.m6668(-3540602977891143347L);
            String strM6668 = AbstractC3056.m6668(-3540602887696830131L);
            String strM66682 = AbstractC3056.m6668(-3540602853337091763L);
            AbstractC3056.m6668(-3540535808897601203L);
            linkedHashMap.put(strM6668, AbstractC8754.m14429(strM66682));
            String strM66683 = AbstractC3056.m6668(-3540534803875253939L);
            String strM66684 = AbstractC3056.m6668(-3540533966356631219L);
            AbstractC3056.m6668(-3540535808897601203L);
            linkedHashMap.put(strM66683, AbstractC8754.m14429(strM66684));
            Object objM11207 = c5866.m11207(AbstractC8754.m14428(new C7148(linkedHashMap)), this);
            if (objM11207 != coroutineSingletons) {
                objM11207 = c5175;
            }
            if (objM11207 == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return c5175;
    }
}
