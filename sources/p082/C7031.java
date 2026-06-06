package p082;

import androidx.collection.C0276;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.renderer.C4731;
import kotlin.reflect.jvm.internal.impl.renderer.C4743;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4869;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4895;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import kotlin.reflect.jvm.internal.impl.types.C4873;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC4860;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4850;
import kotlin.text.AbstractC5143;
import org.slf4j.Marker;
import p079.AbstractC6985;
import p101.InterfaceC7250;
import p175.AbstractC7734;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世楪苏兰子哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7031 extends AbstractC4895 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7031(AbstractC4877 abstractC4877, AbstractC4877 abstractC48772) {
        super(abstractC4877, abstractC48772);
        abstractC4877.getClass();
        abstractC48772.getClass();
        InterfaceC4850.f14129.m9608(abstractC4877, abstractC48772);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
    public static final String m12345(String str, String str2) {
        if (!AbstractC5143.m10172(str, '<')) {
            return str;
        }
        return AbstractC5143.m10137(str, '<') + '<' + str2 + '>' + AbstractC5143.m10142(str, '>');
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
    public static final ArrayList m12346(C4743 c4743, AbstractC4881 abstractC4881) throws IOException {
        List<AbstractC4869> listMo9736 = abstractC4881.mo9736();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listMo9736, 10));
        for (AbstractC4869 abstractC4869 : listMo9736) {
            abstractC4869.getClass();
            StringBuilder sb = new StringBuilder();
            AbstractC4343.m8829(AbstractC8186.m13659(abstractC4869), sb, ", ", null, null, new C4731(c4743, 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4881
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public final AbstractC4881 mo9731(AbstractC4860 abstractC4860) {
        abstractC4860.getClass();
        AbstractC4877 abstractC4877 = this.f14212;
        abstractC4877.getClass();
        AbstractC4877 abstractC48772 = this.f14213;
        abstractC48772.getClass();
        return new C7031(abstractC4877, abstractC48772);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4895, kotlin.reflect.jvm.internal.impl.types.AbstractC4881
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public final InterfaceC7250 mo9734() {
        InterfaceC4476 interfaceC4476Mo9221 = mo9732().mo9221();
        AbstractC6985 abstractC6985 = interfaceC4476Mo9221 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo9221 : null;
        if (abstractC6985 == null) {
            C0276.m844(mo9732().mo9221(), "Incorrect classifier: ");
            return null;
        }
        InterfaceC7250 interfaceC7250Mo12283 = abstractC6985.mo12283(new C7025());
        interfaceC7250Mo12283.getClass();
        return interfaceC7250Mo12283;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4895
    /* JADX INFO: renamed from: 飘花落叶言子苏世兰哲楪 */
    public final String mo9841(C4743 c4743, C4743 c47432) throws IOException {
        AbstractC4877 abstractC4877 = this.f14212;
        String strM9496 = c4743.m9496(abstractC4877);
        AbstractC4877 abstractC48772 = this.f14213;
        String strM94962 = c4743.m9496(abstractC48772);
        if (c47432.f13888.m9452()) {
            return "raw (" + strM9496 + ".." + strM94962 + ')';
        }
        if (abstractC48772.mo9736().isEmpty()) {
            return c4743.m9479(strM9496, strM94962, AbstractC7734.m13040(this));
        }
        ArrayList arrayListM12346 = m12346(c4743, abstractC4877);
        ArrayList arrayListM123462 = m12346(c4743, abstractC48772);
        String strM8813 = AbstractC4343.m8813(arrayListM12346, ", ", null, null, C7032.f18884, 30);
        ArrayList<Pair> arrayListM8797 = AbstractC4343.m8797(arrayListM12346, arrayListM123462);
        if (arrayListM8797.isEmpty()) {
            strM94962 = m12345(strM94962, strM8813);
        } else {
            for (Pair pair : arrayListM8797) {
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!AbstractC4394.m8917(str, AbstractC5143.m10160(str2, "out ")) && !str2.equals(Marker.ANY_MARKER)) {
                    break;
                }
            }
            strM94962 = m12345(strM94962, strM8813);
        }
        String strM12345 = m12345(strM9496, strM8813);
        return strM12345.equals(strM94962) ? strM12345 : c4743.m9479(strM12345, strM94962, AbstractC7734.m13040(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4895
    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲 */
    public final AbstractC4877 mo9842() {
        return this.f14212;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4913
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public final AbstractC4913 mo9731(AbstractC4860 abstractC4860) {
        abstractC4860.getClass();
        AbstractC4877 abstractC4877 = this.f14212;
        abstractC4877.getClass();
        AbstractC4877 abstractC48772 = this.f14213;
        abstractC48772.getClass();
        return new C7031(abstractC4877, abstractC48772);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4913
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰 */
    public final AbstractC4913 mo9741(boolean z) {
        return new C7031(this.f14212.mo9741(z), this.f14213.mo9741(z));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4913
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰 */
    public final AbstractC4913 mo9776(C4873 c4873) {
        c4873.getClass();
        return new C7031(this.f14212.mo9776(c4873), this.f14213.mo9776(c4873));
    }
}
