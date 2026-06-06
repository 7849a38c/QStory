package p046;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p035.C6335;
import p049.AbstractC6522;
import p049.AbstractC6526;
import p052.InterfaceC6554;
import p079.AbstractC6985;
import p079.C6984;
import p101.C7261;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲苏楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6472 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AbstractC6526 f17766;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17767;

    public /* synthetic */ C6472(AbstractC6526 abstractC6526, int i) {
        this.f17767 = i;
        this.f17766 = abstractC6526;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f17767;
        AbstractC6526 abstractC6526 = this.f17766;
        switch (i) {
            case 0:
                InterfaceC4485 interfaceC4485 = (InterfaceC4485) obj;
                interfaceC4485.getClass();
                return interfaceC4485.mo9071().m11992(abstractC6526.m11987(), Variance.INVARIANT);
            default:
                C4690 c4690 = (C4690) obj;
                C6984 c6984M11995 = abstractC6526.m11995();
                C4686 c4686 = AbstractC6522.f17856;
                C7261 c7261 = c6984M11995.mo9072(c4686).f18818;
                if (c7261 == null) {
                    AbstractC6526.m11978(11);
                    throw null;
                }
                InterfaceC4476 interfaceC4476Mo9165 = c7261.mo9165(c4690, NoLookupLocation.FROM_BUILTINS);
                if (interfaceC4476Mo9165 == null) {
                    C6335.m11891(c4686.m9331(c4690), "Built-in class ", " is not found");
                    return null;
                }
                if (interfaceC4476Mo9165 instanceof AbstractC6985) {
                    return (AbstractC6985) interfaceC4476Mo9165;
                }
                throw new AssertionError("Must be a class descriptor " + c4690 + ", but was " + interfaceC4476Mo9165);
        }
    }
}
