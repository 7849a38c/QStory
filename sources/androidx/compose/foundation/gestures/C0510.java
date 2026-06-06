package androidx.compose.foundation.gestures;

import androidx.compose.runtime.InterfaceC1395;
import kotlin.C5175;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p112.C7325;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.飘花落叶言子哲楪苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0510 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f1509;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1510;

    public /* synthetic */ C0510(Object obj, int i) {
        this.f1510 = i;
        this.f1509 = obj;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f1510;
        Object obj2 = this.f1509;
        switch (i) {
            case 0:
                return Scrollable2DNode$drag$2$1.invokeSuspend$lambda$0((InterfaceC0557) obj2, (C0480) obj);
            case 1:
                ((InterfaceC6539) obj2).invoke();
                return C5175.f14739;
            case 2:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((InterfaceC6554) ((InterfaceC1395) obj2).getValue()).invoke(f)).floatValue());
            default:
                C0502 c0502 = (C0502) obj2;
                return new C7325(c0502.m1255(c0502.f1495, ((C7325) obj).f19545, c0502.f1498));
        }
    }
}
