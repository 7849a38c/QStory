package p079;

import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4496;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.name.C4685;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p046.C6478;
import p101.C7261;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7000 extends AbstractC7005 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f18814 = {new PropertyReference1Impl(C7000.class, "fragments", "getFragments()Ljava/util/List;", 0), new PropertyReference1Impl(C7000.class, "empty", "getEmpty()Z", 0)};

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C4846 f18815;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C4686 f18816;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final C4846 f18817;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C7261 f18818;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6984 f18819;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7000(C6984 c6984, C4686 c4686, C4844 c4844) {
        c4686.getClass();
        c4844.getClass();
        C4685 c4685 = c4686.f13692;
        super(C6478.f17771, c4685.m9324() ? C4685.f13685 : c4685.m9328());
        this.f18819 = c6984;
        this.f18816 = c4686;
        this.f18815 = new C4846(c4844, new C7003(this, 0));
        this.f18817 = new C4846(c4844, new C7003(this, 1));
        this.f18818 = new C7261(c4844, new C7003(this, 2));
    }

    public final boolean equals(Object obj) {
        C7000 c7000 = obj instanceof C7000 ? (C7000) obj : null;
        return c7000 != null && AbstractC4394.m8917(this.f18816, c7000.f18816) && AbstractC4394.m8917(this.f18819, c7000.f18819);
    }

    public final int hashCode() {
        return this.f18816.hashCode() + (this.f18819.hashCode() * 31);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final Object mo9037(InterfaceC4496 interfaceC4496, Object obj) {
        return interfaceC4496.mo283(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC4498 mo9038() {
        C4686 c4686 = this.f18816;
        if (c4686.f13692.m9324()) {
            return null;
        }
        return this.f18819.mo9072(c4686.m9330());
    }
}
