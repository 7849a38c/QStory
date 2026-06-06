package androidx.compose.ui.platform;

import androidx.compose.ui.focus.C1452;
import androidx.compose.ui.focus.C1464;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6558;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/飘花落叶言子世楪兰苏哲;", "it", "", "invoke", "(Landroidx/compose/ui/focus/飘花落叶言子世楪兰苏哲;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidComposeView$RootModifierNode$onKeyEvent$focusWasMovedOrCancelled$2 extends Lambda implements InterfaceC6558 {
    final /* synthetic */ C1464 $focusDirection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$RootModifierNode$onKeyEvent$focusWasMovedOrCancelled$2(C1464 c1464) {
        super(1);
        this.$focusDirection = c1464;
    }

    @Override // p052.InterfaceC6558
    public final Boolean invoke(C1452 c1452) {
        return Boolean.valueOf(c1452.m2596(this.$focusDirection.f4161));
    }
}
