package kotlin.reflect.jvm.internal;

import kotlin.C5175;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.InterfaceC5110;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子哲兰世楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4993 extends AbstractC4968 implements InterfaceC5110 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C4994 f14410;

    public C4993(C4994 c4994) {
        this.f14410 = c4994;
    }

    @Override // p052.InterfaceC6553
    public final Object invoke(Object obj, Object obj2) {
        this.f14410.set(obj, obj2);
        return C5175.f14739;
    }

    @Override // kotlin.reflect.InterfaceC5104
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC5087 mo9953() {
        return this.f14410;
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC4977
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final AbstractC4981 mo9962() {
        return this.f14410;
    }
}
