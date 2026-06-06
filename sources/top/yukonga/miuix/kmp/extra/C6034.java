package top.yukonga.miuix.kmp.extra;

import androidx.compose.runtime.InterfaceC1397;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.extra.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6034 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1397 f16514;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16515;

    public /* synthetic */ C6034(InterfaceC1397 interfaceC1397, int i) {
        this.f16515 = i;
        this.f16514 = interfaceC1397;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16515;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        InterfaceC1397 interfaceC1397 = this.f16514;
        switch (i) {
            case 0:
                return BottomSheetContentLayoutKt$BottomSheetContentLayout$resetGesture$1$1.invokeSuspend$lambda$0(interfaceC1397, fFloatValue, fFloatValue2);
            default:
                return DialogContentLayoutKt$DialogContentLayout$resetGesture$1$1.invokeSuspend$lambda$0(interfaceC1397, fFloatValue, fFloatValue2);
        }
    }
}
