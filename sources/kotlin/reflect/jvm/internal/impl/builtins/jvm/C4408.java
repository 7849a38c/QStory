package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import kotlin.reflect.jvm.internal.impl.name.C4685;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import p066.AbstractC6866;
import p079.AbstractC6985;
import p103.InterfaceC7268;
import p355.C8890;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4408 implements InterfaceC7268 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C4408 f12977 = new C4408();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static AbstractC6985 m8948(AbstractC6985 abstractC6985) {
        C4685 c4685M12074 = AbstractC6866.m12074(abstractC6985);
        String str = C4409.f12983;
        C4686 c4686M8957 = C4409.m8957(c4685M12074);
        if (c4686M8957 == null) {
            C8890.m14524(abstractC6985, "Given class ", " is not a read-only collection");
            return null;
        }
        AbstractC6985 abstractC6985M11997 = AbstractC4772.m9509(abstractC6985).m11997(c4686M8957);
        abstractC6985M11997.getClass();
        return abstractC6985M11997;
    }

    @Override // p103.InterfaceC7268
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public Iterable mo4150(Object obj) {
        InterfaceC5087[] interfaceC5087Arr = C4419.f13015;
        return ((InterfaceC4479) obj).mo9012().mo9040();
    }
}
