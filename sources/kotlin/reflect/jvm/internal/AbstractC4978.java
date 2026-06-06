package kotlin.reflect.jvm.internal;

import androidx.activity.AbstractC0053;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5086;
import kotlin.reflect.InterfaceC5105;
import kotlin.reflect.jvm.internal.impl.km.C4534;
import p047.InterfaceC6485;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子兰楪哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4978 extends AbstractC4977 implements InterfaceC5105 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC5183 f14366 = AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C5011(this, 14));

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC4978) && AbstractC4394.m8917(mo9962(), ((AbstractC4978) obj).mo9962());
    }

    @Override // kotlin.reflect.InterfaceC5093
    public final String getName() {
        return AbstractC0053.m155(new StringBuilder("<get-"), mo9962().f14376.f13213, '>');
    }

    @Override // kotlin.reflect.InterfaceC5093
    public final List getParameters() {
        return mo9962().getParameters();
    }

    @Override // kotlin.reflect.InterfaceC5093
    public final InterfaceC5086 getReturnType() {
        return mo9962().getReturnType();
    }

    public final int hashCode() {
        return mo9962().hashCode();
    }

    public final String toString() {
        return "getter of " + mo9962();
    }

    @Override // kotlin.reflect.jvm.internal.InterfaceC5063
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC6485 mo9944() {
        return (InterfaceC6485) this.f14366.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.InterfaceC5063
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final List mo9964() {
        return mo9962().mo9964();
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC4977
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final C4534 mo9965() {
        return mo9962().f14376.f13212;
    }
}
