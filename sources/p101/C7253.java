package p101;

import androidx.compose.runtime.C1322;
import com.bumptech.glide.AbstractC3056;
import io.ktor.util.C4210;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4463;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import p035.C6335;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7253 implements InterfaceC7250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC5183 f19346;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public HashMap f19347;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4918 f19348;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7250 f19349;

    public C7253(InterfaceC7250 interfaceC7250, C4918 c4918) {
        interfaceC7250.getClass();
        c4918.getClass();
        this.f19349 = interfaceC7250;
        AbstractC5186.m10210(new C1322(c4918, 22));
        this.f19348 = new C4918(AbstractC3056.m6709(c4918.f14245));
        this.f19346 = AbstractC5186.m10210(new C1322(this, 23));
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final Collection mo9175(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return m12450(this.f19349.mo9175(c4690, noLookupLocation));
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo9176() {
        return this.f19349.mo9176();
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final Collection mo9177(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return m12450(this.f19349.mo9177(c4690, noLookupLocation));
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        InterfaceC4476 interfaceC4476Mo9165 = this.f19349.mo9165(c4690, noLookupLocation);
        if (interfaceC4476Mo9165 != null) {
            return (InterfaceC4476) m12451(interfaceC4476Mo9165);
        }
        return null;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo9178() {
        return this.f19349.mo9178();
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        return (Collection) this.f19346.getValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Collection m12450(Collection collection) {
        if (this.f19348.f14245.mo9744() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(m12451((InterfaceC4498) it.next()));
        }
        return linkedHashSet;
    }

    @Override // p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Set mo9182() {
        return this.f19349.mo9182();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final InterfaceC4498 m12451(InterfaceC4498 interfaceC4498) {
        C4918 c4918 = this.f19348;
        if (c4918.f14245.mo9744()) {
            return interfaceC4498;
        }
        if (this.f19347 == null) {
            this.f19347 = new HashMap();
        }
        HashMap map = this.f19347;
        map.getClass();
        Object objMo9015 = map.get(interfaceC4498);
        if (objMo9015 == null) {
            if (!(interfaceC4498 instanceof InterfaceC4463)) {
                C4210.m8602(interfaceC4498, "Unknown descriptor in scope: ");
                return null;
            }
            objMo9015 = ((InterfaceC4463) interfaceC4498).mo9015(c4918);
            if (objMo9015 == null) {
                C6335.m11891(interfaceC4498, "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ", " substitution fails");
                return null;
            }
            map.put(interfaceC4498, objMo9015);
        }
        return (InterfaceC4498) objMo9015;
    }
}
