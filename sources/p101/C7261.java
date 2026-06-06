package p101;

import androidx.compose.runtime.C1322;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p066.AbstractC6872;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7261 implements InterfaceC7250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f19364;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f19365 = 0;

    public C7261(C4844 c4844, InterfaceC6539 interfaceC6539) {
        c4844.getClass();
        this.f19364 = new C4846(c4844, new C1322(interfaceC6539, 21));
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public Collection mo9175(C4690 c4690, NoLookupLocation noLookupLocation) {
        switch (this.f19365) {
            case 1:
                c4690.getClass();
                noLookupLocation.getClass();
                return AbstractC6872.m12100(m12456(c4690, noLookupLocation), C7258.f19360);
            default:
                return m12456(c4690, noLookupLocation);
        }
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo9176() {
        return m12454().mo9176();
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public Collection mo9177(C4690 c4690, NoLookupLocation noLookupLocation) {
        switch (this.f19365) {
            case 1:
                c4690.getClass();
                noLookupLocation.getClass();
                return AbstractC6872.m12100(m12453(c4690, noLookupLocation), C7258.f19358);
            default:
                return m12453(c4690, noLookupLocation);
        }
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return m12454().mo9165(c4690, noLookupLocation);
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo9178() {
        return m12454().mo9178();
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        switch (this.f19365) {
            case 1:
                c7244.getClass();
                Collection collectionM12455 = m12455(c7244, interfaceC6554);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionM12455) {
                    if (((InterfaceC4498) obj) instanceof InterfaceC4480) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                List list = (List) pair.component1();
                List list2 = (List) pair.component2();
                list.getClass();
                return AbstractC4343.m8825(list2, AbstractC6872.m12100(list, C7258.f19357));
            default:
                return m12455(c7244, interfaceC6554);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final InterfaceC7250 m12452() {
        if (!(m12454() instanceof C7261)) {
            return m12454();
        }
        InterfaceC7250 interfaceC7250M12454 = m12454();
        interfaceC7250M12454.getClass();
        return ((C7261) interfaceC7250M12454).m12452();
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Set mo9182() {
        return m12454().mo9182();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final Collection m12453(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return m12454().mo9177(c4690, noLookupLocation);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final InterfaceC7250 m12454() {
        switch (this.f19365) {
            case 0:
                return (InterfaceC7250) ((C4846) this.f19364).invoke();
            default:
                return (InterfaceC7250) this.f19364;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Collection m12455(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        return m12454().mo9179(c7244, interfaceC6554);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Collection m12456(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return m12454().mo9175(c4690, noLookupLocation);
    }

    public C7261(InterfaceC7250 interfaceC7250) {
        this.f19364 = interfaceC7250;
    }
}
