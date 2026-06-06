package androidx.compose.animation;

import androidx.compose.ui.layout.AbstractC1708;
import androidx.compose.ui.layout.AbstractC1724;
import androidx.compose.ui.layout.InterfaceC1653;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6554;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/飘花落叶言子苏世兰哲楪;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "invoke", "(Landroidx/compose/ui/layout/飘花落叶言子苏世兰哲楪;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class RenderInTransitionOverlayNode$measure$1$1 extends Lambda implements InterfaceC6554 {
    final /* synthetic */ InterfaceC1653 $this_measure;
    final /* synthetic */ AbstractC1724 $this_run;
    final /* synthetic */ AbstractC0379 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderInTransitionOverlayNode$measure$1$1(InterfaceC1653 interfaceC1653, AbstractC0379 abstractC0379, AbstractC1724 abstractC1724) {
        super(1);
        this.$this_measure = interfaceC1653;
        this.$this_run = abstractC1724;
    }

    public final void invoke(AbstractC1708 abstractC1708) {
        if (!this.$this_measure.mo1487()) {
            throw null;
        }
        abstractC1708.m3125(this.$this_run, 0, 0, 0.0f);
    }

    @Override // p052.InterfaceC6554
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AbstractC1708) obj);
        return C5175.f14739;
    }
}
