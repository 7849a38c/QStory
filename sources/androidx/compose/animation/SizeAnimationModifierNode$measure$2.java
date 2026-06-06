package androidx.compose.animation;

import androidx.compose.ui.layout.AbstractC1708;
import androidx.compose.ui.layout.AbstractC1724;
import androidx.compose.ui.layout.InterfaceC1653;
import kotlin.C5176;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6558;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/飘花落叶言子苏世兰哲楪;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "invoke", "(Landroidx/compose/ui/layout/飘花落叶言子苏世兰哲楪;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class SizeAnimationModifierNode$measure$2 extends Lambda implements InterfaceC6558 {
    final /* synthetic */ int $height;
    final /* synthetic */ long $measuredSize;
    final /* synthetic */ AbstractC1724 $placeable;
    final /* synthetic */ InterfaceC1653 $this_measure;
    final /* synthetic */ int $width;
    final /* synthetic */ AbstractC0435 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SizeAnimationModifierNode$measure$2(AbstractC0435 abstractC0435, long j, int i, int i2, InterfaceC1653 interfaceC1653, AbstractC1724 abstractC1724) {
        super(1);
        this.$measuredSize = j;
        this.$width = i;
        this.$height = i2;
        this.$this_measure = interfaceC1653;
        this.$placeable = abstractC1724;
    }

    @Override // p052.InterfaceC6558
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AbstractC1708) obj);
        return C5176.f14739;
    }

    public final void invoke(AbstractC1708 abstractC1708) {
        throw null;
    }
}
