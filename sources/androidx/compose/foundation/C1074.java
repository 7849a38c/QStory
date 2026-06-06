package androidx.compose.foundation;

import androidx.compose.runtime.C1358;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: androidx.compose.foundation.飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1074 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f3191;

    public /* synthetic */ C1074(int i) {
        this.f3191 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        switch (this.f3191) {
            case 0:
                return MarqueeModifierNode$runAnimation$2.invokeSuspend$lambda$0(null);
            case 1:
                C1358 c1358 = AbstractC1092.f3220;
                return C1036.f3043;
            case 2:
                return new C1089();
            default:
                return new C1040(0);
        }
    }
}
