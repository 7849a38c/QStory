package p101;

import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4470;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C4800;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p052.InterfaceC6554;
import p079.AbstractC7005;
import p103.C7270;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7252 extends AbstractC7254 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f19341 = {new PropertyReference1Impl(C7252.class, "functions", "getFunctions()Ljava/util/List;", 0), new PropertyReference1Impl(C7252.class, "properties", "getProperties()Ljava/util/List;", 0)};

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C4846 f19342;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C4846 f19343;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f19344;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C4800 f19345;

    public C7252(C4844 c4844, C4800 c4800, boolean z) {
        c4844.getClass();
        this.f19345 = c4800;
        this.f19344 = z;
        ClassKind classKind = ClassKind.CLASS;
        this.f19343 = new C4846(c4844, new C7255(this, 0));
        this.f19342 = new C4846(c4844, new C7255(this, 1));
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final Collection mo9175(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        List list = (List) AbstractC9121.m14670(this.f19343, f19341[0]);
        C7270 c7270 = new C7270();
        for (Object obj : list) {
            if (AbstractC4394.m8917(((AbstractC7005) ((InterfaceC4470) obj)).getName(), c4690)) {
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
        List list = (List) AbstractC9121.m14670(this.f19342, f19341[1]);
        C7270 c7270 = new C7270();
        for (Object obj : list) {
            if (AbstractC4394.m8917(((InterfaceC4472) obj).getName(), c4690)) {
                c7270.add(obj);
            }
        }
        return c7270;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4476 mo9165(C4690 c4690, NoLookupLocation noLookupLocation) {
        c4690.getClass();
        noLookupLocation.getClass();
        return null;
    }

    @Override // p101.AbstractC7254, p101.InterfaceC7250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9179(C7244 c7244, InterfaceC6554 interfaceC6554) {
        c7244.getClass();
        InterfaceC5087[] interfaceC5087Arr = f19341;
        return AbstractC4343.m8825((List) AbstractC9121.m14670(this.f19342, interfaceC5087Arr[1]), (List) AbstractC9121.m14670(this.f19343, interfaceC5087Arr[0]));
    }
}
