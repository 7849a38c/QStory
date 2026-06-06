package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.ui.platform.C1899;
import androidx.compose.ui.platform.C1924;
import androidx.compose.ui.platform.InterfaceC1921;
import androidx.compose.ui.text.AbstractC2048;
import androidx.compose.ui.text.C2035;
import androidx.compose.ui.text.C2051;
import androidx.compose.ui.text.C2068;
import io.ktor.client.plugins.AbstractC3932;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p176.AbstractC7735;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", l = {971}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 1, 0})
final class TextFieldSelectionManager$cut$1 extends SuspendLambda implements InterfaceC6550 {
    int label;
    final /* synthetic */ C0882 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$cut$1(C0882 c0882, InterfaceC4356<? super TextFieldSelectionManager$cut$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.this$0 = c0882;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new TextFieldSelectionManager$cut$1(this.this$0, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((TextFieldSelectionManager$cut$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC1921 interfaceC1921;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        C2068 c2068M8312 = null;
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
        C0882 c0882 = this.this$0;
        if (!C2035.m3742(c0882.m1749().f5945) && c0882.m1760()) {
            c2068M8312 = AbstractC3932.m8312(c0882.m1749());
            C2068 c2068M8317 = AbstractC3932.m8317(c0882.m1749(), c0882.m1749().f5946.f6128.length());
            C2068 c2068M8316 = AbstractC3932.m8316(c0882.m1749(), c0882.m1749().f5946.f6128.length());
            C2051 c2051 = new C2051(c2068M8317);
            c2051.m3765(c2068M8316);
            C2068 c2068M3764 = c2051.m3764();
            int iM3747 = C2035.m3747(c0882.m1749().f5945);
            c0882.f2487.invoke(C0882.m1742(c2068M3764, AbstractC2048.m3760(iM3747, iM3747)));
            c0882.m1752(HandleState.None);
            c0882.f2489.f2749 = true;
        }
        if (c2068M8312 != null && (interfaceC1921 = this.this$0.f2503) != null) {
            C1924 c1924M13051 = AbstractC7735.m13051(c2068M8312);
            this.label = 1;
            ((C1899) interfaceC1921).m3583(c1924M13051);
            if (c5175 == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return c5175;
    }
}
