package androidx.compose.material3;

import androidx.compose.animation.core.C0331;
import androidx.compose.foundation.interaction.InterfaceC0582;
import androidx.compose.runtime.AbstractC1347;
import com.google.protobuf.DescriptorProtos$Edition;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6553;
import p063.InterfaceC6861;
import p205.C7892;
import top.suzhelan.qstory.hook.item.C5919;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6861(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", l = {DescriptorProtos$Edition.EDITION_PROTO2_VALUE, 1007}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 0, 0})
final class ButtonElevation$animateElevation$2$1 extends SuspendLambda implements InterfaceC6553 {
    final /* synthetic */ C0331 $animatable;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ InterfaceC0582 $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ AbstractC1175 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonElevation$animateElevation$2$1(C0331 c0331, float f, boolean z, AbstractC1175 abstractC1175, InterfaceC0582 interfaceC0582, InterfaceC4356<? super ButtonElevation$animateElevation$2$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$animatable = c0331;
        this.$target = f;
        this.$enabled = z;
        this.$interaction = interfaceC0582;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new ButtonElevation$animateElevation$2$1(this.$animatable, this.$target, this.$enabled, null, this.$interaction, interfaceC4356);
    }

    @Override // p052.InterfaceC6553
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((ButtonElevation$animateElevation$2$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            if (!C7892.m13290(((C7892) ((AbstractC1347) this.$animatable.f1125).getValue()).f21862, this.$target)) {
                boolean z = this.$enabled;
                C0331 c0331 = this.$animatable;
                if (z) {
                    float f = ((C7892) ((AbstractC1347) c0331.f1125).getValue()).f21862;
                    throw null;
                }
                C7892 c7892 = new C7892(this.$target);
                this.label = 1;
                if (c0331.m1030(c7892, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                C5919.m11250("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC5184.m10206(obj);
        }
        return C5175.f14739;
    }
}
