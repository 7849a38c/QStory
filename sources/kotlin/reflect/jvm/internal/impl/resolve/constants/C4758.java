package kotlin.reflect.jvm.internal.impl.resolve.constants;

import io.ktor.util.C4210;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.C4873;
import kotlin.reflect.jvm.internal.impl.types.C4884;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p049.AbstractC6523;
import p049.AbstractC6526;
import p079.AbstractC6985;
import p098.C7236;
import p175.AbstractC7734;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4758 extends AbstractC4767 {
    public C4758(C4687 c4687, int i) {
        super(new C4755(new C4748(c4687, i)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC4767
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC4881 mo9501(InterfaceC4485 interfaceC4485) {
        AbstractC4881 abstractC4881M12444;
        interfaceC4485.getClass();
        C4873.f14171.getClass();
        C4873 c4873 = C4873.f14172;
        AbstractC6526 abstractC6526Mo9071 = interfaceC4485.mo9071();
        abstractC6526Mo9071.getClass();
        AbstractC6985 abstractC6985M11997 = abstractC6526Mo9071.m11997(AbstractC6523.f17862.m9329());
        if (abstractC6985M11997 == null) {
            AbstractC6526.m11978(21);
            throw null;
        }
        Object obj = this.f13901;
        AbstractC4754 abstractC4754 = (AbstractC4754) obj;
        if (abstractC4754 instanceof C4763) {
            abstractC4881M12444 = ((C4763) obj).f13898;
        } else {
            if (!(abstractC4754 instanceof C4755)) {
                C4210.m8621();
                return null;
            }
            C4748 c4748 = ((C4755) obj).f13895;
            C4687 c4687 = c4748.f13892;
            int i = c4748.f13891;
            AbstractC6985 abstractC6985M9087 = AbstractC4490.m9087(interfaceC4485, c4687);
            if (abstractC6985M9087 == null) {
                abstractC4881M12444 = C7236.m12444(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, c4687.toString(), String.valueOf(i));
            } else {
                AbstractC4877 abstractC4877Mo9035 = abstractC6985M9087.mo9035();
                abstractC4877Mo9035.getClass();
                AbstractC4881 abstractC4881M13020 = AbstractC7734.m13020(abstractC4877Mo9035);
                for (int i2 = 0; i2 < i; i2++) {
                    abstractC4881M13020 = interfaceC4485.mo9071().m11992(abstractC4881M13020, Variance.INVARIANT);
                }
                abstractC4881M12444 = abstractC4881M13020;
            }
        }
        return AbstractC4892.m9820(c4873, abstractC6985M11997, AbstractC8186.m13659(new C4884(abstractC4881M12444)));
    }
}
