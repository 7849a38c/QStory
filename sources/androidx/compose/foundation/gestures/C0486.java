package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.C0345;
import kotlin.jvm.internal.Ref$FloatRef;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.飘花落叶言子兰世楪苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0486 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Ref$FloatRef f1458;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ long f1459;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1460;

    public /* synthetic */ C0486(Ref$FloatRef ref$FloatRef, long j, int i) {
        this.f1460 = i;
        this.f1458 = ref$FloatRef;
        this.f1459 = j;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        switch (this.f1460) {
            case 0:
                return TransformableStateKt$animateRotateBy$3.invokeSuspend$lambda$0(this.f1458, null, this.f1459, (C0345) obj);
            default:
                return TransformableStateKt$animateZoomBy$4.invokeSuspend$lambda$0(this.f1458, null, this.f1459, (C0345) obj);
        }
    }
}
