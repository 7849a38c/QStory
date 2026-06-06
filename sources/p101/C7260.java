package p101;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4495;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import p052.InterfaceC6554;
import p079.AbstractC6985;
import p079.AbstractC6992;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7260 extends AbstractC7254 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7250 f19363;

    public C7260(InterfaceC7250 interfaceC7250) {
        interfaceC7250.getClass();
        this.f19363 = interfaceC7250;
    }

    public final String toString() {
        return "Classes from " + this.f19363;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo9176() {
        return this.f19363.mo9176();
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        InterfaceC4476 interfaceC4476Mo9165 = this.f19363.mo9165(c4690, noLookupLocation);
        if (interfaceC4476Mo9165 != null) {
            AbstractC6985 abstractC6985 = interfaceC4476Mo9165 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo9165 : null;
            if (abstractC6985 != null) {
                return abstractC6985;
            }
            if (interfaceC4476Mo9165 instanceof AbstractC6992) {
                return (AbstractC6992) interfaceC4476Mo9165;
            }
        }
        return null;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo9178() {
        return this.f19363.mo9178();
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        int i = C7244.f19327 & c7244.f19330;
        C7244 c72442 = i == 0 ? null : new C7244(i, c7244.f19331);
        if (c72442 == null) {
            return EmptyList.INSTANCE;
        }
        Collection collectionMo9179 = this.f19363.mo9179(c72442, interfaceC6554);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo9179) {
            if (obj instanceof InterfaceC4495) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Set mo9182() {
        return this.f19363.mo9182();
    }
}
