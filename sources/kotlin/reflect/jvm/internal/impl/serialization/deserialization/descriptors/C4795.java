package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3064;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C4648;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4823;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4832;
import p015.C6227;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p070.AbstractC6899;
import p070.C6902;
import p070.InterfaceC6904;
import p079.AbstractC6982;
import p080.InterfaceC7018;
import p101.C7244;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4795 extends AbstractC4794 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final ProtoBuf$Package f13974;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC4465 f13975;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final String f13976;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C4686 f13977;

    public C4795(InterfaceC4465 interfaceC4465, ProtoBuf$Package protoBuf$Package, InterfaceC6904 interfaceC6904, AbstractC6899 abstractC6899, C4648 c4648, C4832 c4832, String str, InterfaceC6539 interfaceC6539) {
        interfaceC6904.getClass();
        abstractC6899.getClass();
        c4832.getClass();
        ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
        typeTable.getClass();
        C6227 c6227 = new C6227(typeTable);
        C6902 c6902 = C6902.f18425;
        ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Package.getVersionRequirementTable();
        versionRequirementTable.getClass();
        C6902 c6902M6644 = AbstractC3055.m6644(versionRequirementTable);
        c6902M6644.getClass();
        C4823 c4823 = new C4823(c4832, interfaceC6904, interfaceC4465, c6227, c6902M6644, abstractC6899, c4648, null, EmptyList.INSTANCE);
        List<ProtoBuf$Function> functionList = protoBuf$Package.getFunctionList();
        functionList.getClass();
        List<ProtoBuf$Property> propertyList = protoBuf$Package.getPropertyList();
        propertyList.getClass();
        List<ProtoBuf$TypeAlias> typeAliasList = protoBuf$Package.getTypeAliasList();
        typeAliasList.getClass();
        super(c4823, functionList, propertyList, typeAliasList, interfaceC6539);
        this.f13975 = interfaceC4465;
        this.f13974 = protoBuf$Package;
        this.f13976 = str;
        this.f13977 = ((AbstractC6982) interfaceC4465).f18691;
    }

    public final String toString() {
        return this.f13976;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794, p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        AbstractC3064.m6783(this.f13973.f14058.f14101, noLookupLocation, this.f13975, c4690);
        return super.mo9165(c4690, noLookupLocation);
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        List listM9543 = m9543(c7244, interfaceC6554, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterable = this.f13973.f14058.f14099;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC4343.m8794(((InterfaceC7018) it.next()).mo8976(this.f13977), arrayList);
        }
        return AbstractC4343.m8825(arrayList, listM9543);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final Set mo9534() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final boolean mo9536(C4690 c4690) {
        c4690.getClass();
        if (m9535().contains(c4690)) {
            return true;
        }
        Iterable iterable = this.f13973.f14058.f14099;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((InterfaceC7018) it.next()).mo8975(this.f13977, c4690)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final Set mo9538() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final Set mo9539() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final C4687 mo9542(C4690 c4690) {
        c4690.getClass();
        return new C4687(this.f13977, c4690);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.AbstractC4794
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo9540(ArrayList arrayList, InterfaceC6554 interfaceC6554) {
    }
}
