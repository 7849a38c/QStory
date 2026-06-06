package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import androidx.compose.animation.core.C0325;
import androidx.compose.runtime.C1322;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4810;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4832;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C4795;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import p066.AbstractC6866;
import p070.AbstractC6899;
import p070.C6907;
import p074.C6942;
import p079.AbstractC6982;
import p101.InterfaceC7250;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4777 extends AbstractC6982 implements InterfaceC4465 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public C4795 f13912;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public ProtoBuf$PackageFragment f13913;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final C6907 f13914;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C0325 f13915;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final AbstractC6899 f13916;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4777(C4686 c4686, C4844 c4844, InterfaceC4485 interfaceC4485, ProtoBuf$PackageFragment protoBuf$PackageFragment, C6942 c6942) {
        super(interfaceC4485, c4686);
        c4686.getClass();
        interfaceC4485.getClass();
        c6942.getClass();
        this.f13916 = c6942;
        ProtoBuf$StringTable strings = protoBuf$PackageFragment.getStrings();
        strings.getClass();
        ProtoBuf$QualifiedNameTable qualifiedNames = protoBuf$PackageFragment.getQualifiedNames();
        qualifiedNames.getClass();
        C6907 c6907 = new C6907(strings, qualifiedNames);
        this.f13914 = c6907;
        this.f13915 = new C0325(protoBuf$PackageFragment, c6907, c6942, new C4810(this));
        this.f13913 = protoBuf$PackageFragment;
    }

    @Override // p079.AbstractC6982, p079.AbstractC7005
    public final String toString() {
        StringBuilder sb = new StringBuilder("builtins package fragment for ");
        sb.append(this.f18691);
        sb.append(" from ");
        int i = AbstractC4772.f13905;
        InterfaceC4485 interfaceC4485M12077 = AbstractC6866.m12077(this);
        interfaceC4485M12077.getClass();
        sb.append(interfaceC4485M12077);
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public final InterfaceC7250 mo8960() {
        C4795 c4795 = this.f13912;
        if (c4795 != null) {
            return c4795;
        }
        AbstractC4394.m8918("_memberScope");
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪世兰, reason: contains not printable characters */
    public final void m9519(C4832 c4832) {
        c4832.getClass();
        ProtoBuf$PackageFragment protoBuf$PackageFragment = this.f13913;
        if (protoBuf$PackageFragment == null) {
            C5880.m11233("Repeated call to DeserializedPackageFragmentImpl::initialize");
            return;
        }
        this.f13913 = null;
        ProtoBuf$Package protoBuf$Package = protoBuf$PackageFragment.getPackage();
        protoBuf$Package.getClass();
        this.f13912 = new C4795(this, protoBuf$Package, this.f13914, this.f13916, null, c4832, "scope of " + this, new C1322(this, 6));
    }
}
