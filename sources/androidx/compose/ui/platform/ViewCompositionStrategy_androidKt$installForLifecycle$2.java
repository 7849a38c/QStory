package androidx.compose.ui.platform;

import androidx.lifecycle.AbstractC2402;
import androidx.lifecycle.InterfaceC2380;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/飘花落叶言子楪兰苏哲世;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ViewCompositionStrategy_androidKt$installForLifecycle$2 extends Lambda implements InterfaceC6539 {
    final /* synthetic */ AbstractC2402 $lifecycle;
    final /* synthetic */ InterfaceC2380 $observer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy_androidKt$installForLifecycle$2(AbstractC2402 abstractC2402, InterfaceC2380 interfaceC2380) {
        super(0);
        this.$lifecycle = abstractC2402;
        this.$observer = interfaceC2380;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m3435invoke() {
        this.$lifecycle.mo4492(this.$observer);
    }

    @Override // p052.InterfaceC6539
    public /* bridge */ /* synthetic */ Object invoke() {
        m3435invoke();
        return C5175.f14739;
    }
}
