package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.InterfaceC1333;
import p052.InterfaceC6539;
import p112.C7325;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0902 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1333 f2553;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2554;

    public /* synthetic */ C0902(InterfaceC1333 interfaceC1333, int i) {
        this.f2554 = i;
        this.f2553 = interfaceC1333;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f2554;
        InterfaceC1333 interfaceC1333 = this.f2553;
        switch (i) {
            case 0:
                return SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1.invokeSuspend$lambda$0(interfaceC1333);
            default:
                return new C7325(((C7325) interfaceC1333.getValue()).f19545);
        }
    }
}
