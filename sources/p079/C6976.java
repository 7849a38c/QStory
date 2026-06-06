package p079;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import p052.InterfaceC6554;
import p101.AbstractC7254;
import p101.C7244;
import p101.C7247;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6976 extends AbstractC7254 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4686 f18680;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC4485 f18681;

    public C6976(InterfaceC4485 interfaceC4485, C4686 c4686) {
        interfaceC4485.getClass();
        c4686.getClass();
        this.f18681 = interfaceC4485;
        this.f18680 = c4686;
    }

    public final String toString() {
        return "subpackages of " + this.f18680 + " from " + this.f18681;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo9176() {
        return EmptySet.INSTANCE;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        if (!c7244.m12448(C7244.f19324)) {
            return EmptyList.INSTANCE;
        }
        C4686 c4686 = this.f18680;
        if (c4686.f13692.m9324() && c7244.f19331.contains(C7247.f19334)) {
            return EmptyList.INSTANCE;
        }
        InterfaceC4485 interfaceC4485 = this.f18681;
        Collection collectionMo9073 = interfaceC4485.mo9073(c4686, interfaceC6554);
        ArrayList arrayList = new ArrayList(collectionMo9073.size());
        Iterator it = collectionMo9073.iterator();
        while (it.hasNext()) {
            C4690 c4690M9328 = ((C4686) it.next()).f13692.m9328();
            if (((Boolean) interfaceC6554.invoke(c4690M9328)).booleanValue()) {
                C7000 c7000 = null;
                if (!c4690M9328.f13700) {
                    C7000 c7000Mo9072 = interfaceC4485.mo9072(c4686.m9331(c4690M9328));
                    if (!((Boolean) AbstractC9121.m14670(c7000Mo9072.f18817, C7000.f18814[1])).booleanValue()) {
                        c7000 = c7000Mo9072;
                    }
                }
                if (c7000 != null) {
                    arrayList.add(c7000);
                }
            }
        }
        return arrayList;
    }
}
