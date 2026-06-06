package top.yukonga.miuix.kmp.extra;

import androidx.compose.animation.core.C0331;
import androidx.compose.ui.graphics.C1573;
import androidx.compose.ui.graphics.InterfaceC1580;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.C5175;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.extra.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6035 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16516;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16517;

    public /* synthetic */ C6035(Object obj, int i) {
        this.f16517 = i;
        this.f16516 = obj;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f16517;
        Object obj2 = this.f16516;
        switch (i) {
            case 0:
                return BottomSheetContentLayoutKt$BottomSheetContent$performSettle$1$1$1.invokeSuspend$lambda$4((InterfaceC6554) obj2, (C0331) obj);
            case 1:
                return BottomSheetContentLayoutKt$BottomSheetContent$performSettle$1$1$1$settleJob$1.invokeSuspend$lambda$0((InterfaceC6554) obj2, (C0331) obj);
            default:
                LayoutDirection layoutDirection = (LayoutDirection) obj2;
                InterfaceC1580 interfaceC1580 = (InterfaceC1580) obj;
                interfaceC1580.getClass();
                ((C1573) interfaceC1580).m2855(layoutDirection == LayoutDirection.Rtl ? -1.0f : 1.0f);
                return C5175.f14739;
        }
    }
}
