package top.yukonga.miuix.kmp.utils;

import androidx.compose.runtime.InterfaceC1395;
import androidx.profileinstaller.AbstractC2442;
import java.util.Iterator;
import java.util.List;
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
@InterfaceC6862(c = "top.yukonga.miuix.kmp.utils.MiuixPopupUtils$Companion$DialogLayout$3$1", f = "MiuixPopupUtils.kt", l = {}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class MiuixPopupUtils$Companion$DialogLayout$3$1 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ List<AbstractC6071> $dialogStates;
    final /* synthetic */ AbstractC6071 $state;
    final /* synthetic */ InterfaceC1395 $visible;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiuixPopupUtils$Companion$DialogLayout$3$1(InterfaceC1395 interfaceC1395, List<AbstractC6071> list, AbstractC6071 abstractC6071, InterfaceC4357<? super MiuixPopupUtils$Companion$DialogLayout$3$1> interfaceC4357) {
        super(2, interfaceC4357);
        this.$visible = interfaceC1395;
        this.$dialogStates = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        return new MiuixPopupUtils$Companion$DialogLayout$3$1(this.$visible, this.$dialogStates, null, interfaceC4357);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC5401 interfaceC5401, InterfaceC4357<? super C5176> interfaceC4357) {
        return ((MiuixPopupUtils$Companion$DialogLayout$3$1) create(interfaceC5401, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5925.m11311("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5185.m10210(obj);
        if (((Boolean) this.$visible.getValue()).booleanValue()) {
            List<AbstractC6071> list = this.$dialogStates;
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                if (it.hasNext()) {
                    throw AbstractC2442.m4578(it);
                }
            }
            this.$dialogStates.add(null);
        }
        return C5176.f14739;
    }
}
