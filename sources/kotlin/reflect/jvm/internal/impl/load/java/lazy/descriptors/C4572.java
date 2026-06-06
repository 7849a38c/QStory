package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.Set;
import kotlin.C5175;
import p052.InterfaceC6554;
import p079.AbstractC6985;
import p101.InterfaceC7250;
import p103.AbstractC7271;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4572 extends AbstractC7271 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6554 f13323;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Set f13324;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6985 f13325;

    public C4572(AbstractC6985 abstractC6985, Set set, InterfaceC6554 interfaceC6554) {
        this.f13325 = abstractC6985;
        this.f13324 = set;
        this.f13323 = interfaceC6554;
    }

    @Override // p103.AbstractC7271
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo8965(Object obj) {
        AbstractC6985 abstractC6985 = (AbstractC6985) obj;
        abstractC6985.getClass();
        if (abstractC6985 == this.f13325) {
            return true;
        }
        InterfaceC7250 interfaceC7250Mo9016 = abstractC6985.mo9016();
        interfaceC7250Mo9016.getClass();
        if (!(interfaceC7250Mo9016 instanceof AbstractC4570)) {
            return true;
        }
        this.f13324.addAll((Collection) this.f13323.invoke(interfaceC7250Mo9016));
        return false;
    }

    @Override // p103.AbstractC7271
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final /* bridge */ /* synthetic */ Object mo8966() {
        return C5175.f14739;
    }
}
