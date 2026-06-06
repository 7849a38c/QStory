package p101;

import androidx.compose.runtime.C1322;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4470;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p052.InterfaceC6554;
import p079.AbstractC6996;
import p079.AbstractC7005;
import p103.C7270;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7256 extends AbstractC7254 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f19352 = {new PropertyReference1Impl(AbstractC7256.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0)};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4846 f19353;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC6996 f19354;

    public AbstractC7256(C4844 c4844, AbstractC6996 abstractC6996) {
        c4844.getClass();
        this.f19354 = abstractC6996;
        this.f19353 = new C4846(c4844, new C1322(this, 20));
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final Collection mo9175(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        List list = (List) AbstractC9121.m14670(this.f19353, f19352[0]);
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        C7270 c7270 = new C7270();
        for (Object obj : list) {
            if ((obj instanceof InterfaceC4470) && AbstractC4394.m8917(((AbstractC7005) ((InterfaceC4470) obj)).getName(), c4690)) {
                c7270.add(obj);
            }
        }
        return c7270;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final Collection mo9177(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        List list = (List) AbstractC9121.m14670(this.f19353, f19352[0]);
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        C7270 c7270 = new C7270();
        for (Object obj : list) {
            if ((obj instanceof InterfaceC4472) && AbstractC4394.m8917(((InterfaceC4472) obj).getName(), c4690)) {
                c7270.add(obj);
            }
        }
        return c7270;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        if (!c7244.m12448(C7244.f19318.f19330)) {
            return EmptyList.INSTANCE;
        }
        return (List) AbstractC9121.m14670(this.f19353, f19352[0]);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public abstract List mo8959();
}
