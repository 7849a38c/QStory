package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.jvm.internal.impl.descriptors.C4460;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC4806;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4809;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4823;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p046.C6478;
import p046.InterfaceC6477;
import p070.AbstractC6905;
import p079.AbstractC6995;
import p175.AbstractC7734;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4786 extends AbstractC6995 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final C4785 f13932;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final ProtoBuf$TypeParameter f13933;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C4823 f13934;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4786(C4823 c4823, ProtoBuf$TypeParameter protoBuf$TypeParameter, int i) {
        Variance variance;
        C4844 c4844 = c4823.f14058.f14088;
        InterfaceC4498 interfaceC4498 = c4823.f14056;
        C4690 c4690M13034 = AbstractC7734.m13034(c4823.f14057, protoBuf$TypeParameter.getName());
        ProtoBuf$TypeParameter.Variance variance2 = protoBuf$TypeParameter.getVariance();
        variance2.getClass();
        int i2 = AbstractC4806.f14010[variance2.ordinal()];
        if (i2 == 1) {
            variance = Variance.IN_VARIANCE;
        } else if (i2 == 2) {
            variance = Variance.OUT_VARIANCE;
        } else {
            if (i2 != 3) {
                C4210.m8621();
                throw null;
            }
            variance = Variance.INVARIANT;
        }
        Variance variance3 = variance;
        super(c4844, interfaceC4498, C6478.f17771, c4690M13034, variance3, protoBuf$TypeParameter.getReified(), i, C4460.f13085);
        this.f13934 = c4823;
        this.f13933 = protoBuf$TypeParameter;
        this.f13932 = new C4785(c4844, new C4781(this, 4));
    }

    @Override // androidx.compose.runtime.AbstractC1332, p046.InterfaceC6475
    public final InterfaceC6477 getAnnotations() {
        return this.f13932;
    }

    @Override // p079.AbstractC7010
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪世兰 */
    public final List mo9184() {
        C4823 c4823 = this.f13934;
        List listM12166 = AbstractC6905.m12166(this.f13933, c4823.f14055);
        if (listM12166.isEmpty()) {
            return AbstractC8186.m13659(AbstractC4772.m9509(this).m11991());
        }
        C4809 c4809 = c4823.f14059;
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listM12166, 10));
        Iterator it = listM12166.iterator();
        while (it.hasNext()) {
            arrayList.add(c4809.m9561((ProtoBuf$Type) it.next()));
        }
        return arrayList;
    }
}
