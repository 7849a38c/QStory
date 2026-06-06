package androidx.compose.animation;

import androidx.compose.ui.graphics.drawscope.InterfaceC1504;
import androidx.compose.ui.graphics.drawscope.InterfaceC1506;
import androidx.compose.ui.node.C1758;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6554;
import p112.C7324;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/飘花落叶言子楪世兰苏哲;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/飘花落叶言子楪世兰苏哲;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class SharedBoundsNode$draw$2 extends Lambda implements InterfaceC6554 {
    final /* synthetic */ C7324 $bounds;
    final /* synthetic */ AbstractC0442 $sharedElement;
    final /* synthetic */ InterfaceC1506 $this_draw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedBoundsNode$draw$2(InterfaceC1506 interfaceC1506, C7324 c7324, AbstractC0442 abstractC0442) {
        super(1);
        this.$this_draw = interfaceC1506;
        this.$bounds = c7324;
        this.$sharedElement = abstractC0442;
    }

    @Override // p052.InterfaceC6554
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC1504) obj);
        return C5175.f14739;
    }

    public final void invoke(InterfaceC1504 interfaceC1504) {
        ((C1758) this.$this_draw).m3301();
    }
}
