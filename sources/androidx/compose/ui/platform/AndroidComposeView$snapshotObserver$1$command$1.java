package androidx.compose.ui.platform;

import androidx.compose.ui.node.InterfaceC1798;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6542;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/飘花落叶言子楪兰苏哲世;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class AndroidComposeView$snapshotObserver$1$command$1 extends Lambda implements InterfaceC6542 {
    final /* synthetic */ InterfaceC6542 $command;
    final /* synthetic */ InterfaceC1798 $exceptionHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$snapshotObserver$1$command$1(InterfaceC6542 interfaceC6542, InterfaceC1798 interfaceC1798) {
        super(0);
        this.$command = interfaceC6542;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m3424invoke() {
        try {
            this.$command.invoke();
        } catch (Exception unused) {
            throw null;
        }
    }

    @Override // p052.InterfaceC6542
    public /* bridge */ /* synthetic */ Object invoke() {
        m3424invoke();
        return C5175.f14739;
    }
}
