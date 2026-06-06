package p049;

import androidx.appcompat.app.C0108;
import java.util.Collections;
import java.util.List;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4685;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C4777;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C4778;
import kotlin.reflect.jvm.internal.impl.storage.C4836;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4916;
import kotlin.reflect.jvm.internal.impl.types.C4884;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC4872;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p045.C6463;
import p045.C6468;
import p046.C6472;
import p046.C6478;
import p046.InterfaceC6477;
import p066.AbstractC6866;
import p079.AbstractC6982;
import p079.AbstractC6985;
import p079.C6984;
import p079.C6986;
import p079.C6987;
import p080.C7020;
import p080.InterfaceC7017;
import p080.InterfaceC7019;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言世子兰苏哲楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6526 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C4690 f17923 = C4690.m9343("<built-ins module>");

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C4844 f17924;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4836 f17925;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C4846 f17926;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C6984 f17927;

    public AbstractC6526(C4844 c4844) {
        this.f17924 = c4844;
        c4844.m9590(new C6516(this, 0));
        int i = 1;
        this.f17926 = new C4846(c4844, new C6516(this, i));
        this.f17925 = c4844.m9589(new C6472(this, i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static boolean m11966(AbstractC4881 abstractC4881, C4685 c4685) {
        if (abstractC4881 == null) {
            m11978(105);
            throw null;
        }
        if (c4685 != null) {
            return !abstractC4881.mo9735() && m11969(abstractC4881, c4685);
        }
        m11978(106);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static boolean m11967(InterfaceC4483 interfaceC4483) {
        if (interfaceC4483.mo9012().getAnnotations().mo9528(AbstractC6523.f17896)) {
            return true;
        }
        if (!(interfaceC4483 instanceof InterfaceC4472)) {
            return false;
        }
        InterfaceC4472 interfaceC4472 = (InterfaceC4472) interfaceC4483;
        boolean zMo9005 = interfaceC4472.mo9005();
        C6987 getter = interfaceC4472.getGetter();
        C6986 setter = interfaceC4472.getSetter();
        if (getter == null || !m11967(getter)) {
            return false;
        }
        if (zMo9005) {
            return setter != null && m11967(setter);
        }
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static boolean m11968(AbstractC4881 abstractC4881, C4685 c4685) {
        if (c4685 != null) {
            return m11969(abstractC4881, c4685) && !abstractC4881.mo9735();
        }
        m11978(135);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static boolean m11969(AbstractC4881 abstractC4881, C4685 c4685) {
        if (abstractC4881 == null) {
            m11978(97);
            throw null;
        }
        if (c4685 != null) {
            return m11973(abstractC4881.mo9732(), c4685);
        }
        m11978(98);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static boolean m11970(InterfaceC4498 interfaceC4498) {
        if (interfaceC4498 != null) {
            return AbstractC6866.m12086(interfaceC4498, C4777.class, false) != null;
        }
        m11978(9);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static boolean m11971(AbstractC4881 abstractC4881) {
        if (abstractC4881 != null) {
            return m11969(abstractC4881, AbstractC6523.f17902);
        }
        m11978(88);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public static boolean m11972(InterfaceC4476 interfaceC4476) {
        if (interfaceC4476 == null) {
            m11978(10);
            throw null;
        }
        for (InterfaceC4498 interfaceC4498Mo9038 = interfaceC4476; interfaceC4498Mo9038 != null; interfaceC4498Mo9038 = interfaceC4498Mo9038.mo9038()) {
            if (interfaceC4498Mo9038 instanceof InterfaceC4465) {
                C4686 c4686 = ((AbstractC6982) ((InterfaceC4465) interfaceC4498Mo9038)).f18691;
                C4690 c4690 = AbstractC6522.f17855;
                c4686.getClass();
                c4690.getClass();
                return c4686.f13692.m9327(c4690);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static boolean m11973(InterfaceC4872 interfaceC4872, C4685 c4685) {
        if (interfaceC4872 == null) {
            m11978(101);
            throw null;
        }
        if (c4685 != null) {
            InterfaceC4476 interfaceC4476Mo9221 = interfaceC4872.mo9221();
            return (interfaceC4476Mo9221 instanceof AbstractC6985) && m11977((AbstractC6985) interfaceC4476Mo9221, c4685);
        }
        m11978(102);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static boolean m11974(AbstractC4881 abstractC4881) {
        return m11966(abstractC4881, AbstractC6523.f17883);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static boolean m11975(AbstractC4881 abstractC4881) {
        if (abstractC4881.mo9735()) {
            return false;
        }
        InterfaceC4476 interfaceC4476Mo9221 = abstractC4881.mo9732().mo9221();
        return (interfaceC4476Mo9221 instanceof AbstractC6985) && m11979((AbstractC6985) interfaceC4476Mo9221) != null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static boolean m11976(AbstractC4881 abstractC4881) {
        if (abstractC4881 != null) {
            return m11969(abstractC4881, AbstractC6523.f17887) && !AbstractC4916.m9850(abstractC4881);
        }
        m11978(136);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static boolean m11977(AbstractC6985 abstractC6985, C4685 c4685) {
        if (abstractC6985 == null) {
            m11978(103);
            throw null;
        }
        if (c4685 != null) {
            return abstractC6985.getName().equals(c4685.m9328()) && c4685.equals(AbstractC6866.m12074(abstractC6985));
        }
        m11978(104);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m11978(int r23) {
        /*
            Method dump skipped, instruction units count: 2222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p049.AbstractC6526.m11978(int):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static PrimitiveType m11979(AbstractC6985 abstractC6985) {
        if (AbstractC6523.f17910.contains(abstractC6985.getName())) {
            return (PrimitiveType) AbstractC6523.f17908.get(AbstractC6866.m12074(abstractC6985));
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static boolean m11980(AbstractC4881 abstractC4881) {
        if (abstractC4881 != null) {
            return m11969(abstractC4881, AbstractC6523.f17888);
        }
        m11978(139);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static PrimitiveType m11981(InterfaceC4476 interfaceC4476) {
        if (interfaceC4476 == null) {
            m11978(77);
            throw null;
        }
        if (AbstractC6523.f17909.contains(interfaceC4476.getName())) {
            return (PrimitiveType) AbstractC6523.f17907.get(AbstractC6866.m12074(interfaceC4476));
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final AbstractC4881 m11982(AbstractC4881 abstractC4881) {
        if (abstractC4881 == null) {
            m11978(68);
            throw null;
        }
        AbstractC4881 abstractC4881M11993 = m11993(abstractC4881);
        if (abstractC4881M11993 != null) {
            return abstractC4881M11993;
        }
        C8173.m13643(abstractC4881, "not array: ");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AbstractC4877 m11983() {
        AbstractC4877 abstractC4877Mo9035 = m11994("Any").mo9035();
        if (abstractC4877Mo9035 != null) {
            return abstractC4877Mo9035;
        }
        m11978(51);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public InterfaceC7019 mo8978() {
        return C7020.f18866;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11984(boolean z) {
        C4690 c4690 = f17923;
        c4690.getClass();
        C4844 c4844 = this.f17924;
        C6984 c6984 = new C6984(c4690, c4844, this, 48);
        this.f17927 = c6984;
        InterfaceC6519.f17835.getClass();
        c6984.f18704 = ((C4778) ((InterfaceC6519) C6520.f17836.getValue())).m9520(c4844, this.f17927, mo8979(), mo8958(), mo8978(), z);
        C6984 c69842 = this.f17927;
        c69842.getClass();
        List listM8850 = AbstractC4346.m8850(new C6984[]{c69842});
        listM8850.getClass();
        EmptySet emptySet = EmptySet.INSTANCE;
        emptySet.getClass();
        c69842.f18707 = new C0108(listM8850, emptySet, EmptyList.INSTANCE, emptySet);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final AbstractC4877 m11985(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m11978(54);
            throw null;
        }
        AbstractC4877 abstractC4877Mo9035 = m11994(primitiveType.getTypeName().m9345()).mo9035();
        if (abstractC4877Mo9035 != null) {
            return abstractC4877Mo9035;
        }
        m11978(55);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final AbstractC4877 m11986() {
        AbstractC4877 abstractC4877Mo9035 = m11994("Unit").mo9035();
        if (abstractC4877Mo9035 != null) {
            return abstractC4877Mo9035;
        }
        m11978(65);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final AbstractC4877 m11987() {
        AbstractC4877 abstractC4877Mo9035 = m11994("String").mo9035();
        if (abstractC4877Mo9035 != null) {
            return abstractC4877Mo9035;
        }
        m11978(66);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final AbstractC6985 m11988(int i) {
        AbstractC6985 abstractC6985M11997 = m11997(AbstractC6522.f17841.m9331(C4690.m9340(C6468.f17757.f17759 + i)));
        if (abstractC6985M11997 != null) {
            return abstractC6985M11997;
        }
        m11978(18);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final AbstractC4877 m11989() {
        AbstractC4877 abstractC4877Mo9035 = m11994("Nothing").mo9035();
        if (abstractC4877Mo9035 != null) {
            return abstractC4877Mo9035;
        }
        m11978(49);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public Iterable mo8979() {
        List listSingletonList = Collections.singletonList(new C6463(this.f17924, m11995()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        m11978(5);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AbstractC4877 m11990(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m11978(73);
            throw null;
        }
        AbstractC4877 abstractC4877 = (AbstractC4877) ((C6527) this.f17926.invoke()).f17929.get(primitiveType);
        if (abstractC4877 != null) {
            return abstractC4877;
        }
        m11978(74);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final AbstractC4877 m11991() {
        AbstractC4877 abstractC4877Mo9738 = m11983().mo9741(true);
        if (abstractC4877Mo9738 != null) {
            return abstractC4877Mo9738;
        }
        m11978(52);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public InterfaceC7017 mo8958() {
        return C7020.f18864;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final AbstractC4877 m11992(AbstractC4881 abstractC4881, Variance variance) {
        if (variance == null) {
            m11978(82);
            throw null;
        }
        if (abstractC4881 != null) {
            return m11996(variance, abstractC4881, C6478.f17771);
        }
        m11978(83);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[RETURN] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.types.AbstractC4881 m11993(kotlin.reflect.jvm.internal.impl.types.AbstractC4881 r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L90
            boolean r1 = m11971(r4)
            r2 = 0
            if (r1 == 0) goto L26
            java.util.List r3 = r4.mo9736()
            int r3 = r3.size()
            r1 = 1
            if (r3 == r1) goto L17
            goto L8f
        L17:
            java.util.List r3 = r4.mo9736()
            java.lang.Object r3 = r3.get(r2)
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世兰苏哲楪 r3 = (kotlin.reflect.jvm.internal.impl.types.AbstractC4869) r3
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世楪苏兰哲 r3 = r3.mo9751()
            return r3
        L26:
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子苏世楪哲兰 r4 = kotlin.reflect.jvm.internal.impl.types.AbstractC4916.m9856(r4, r2)
            kotlin.reflect.jvm.internal.impl.storage.飘花落叶言子楪苏哲世兰 r3 = r3.f17926
            java.lang.Object r3 = r3.invoke()
            飘花落叶言世子兰苏哲楪.飘花落叶言子楪苏世哲兰 r3 = (p049.C6527) r3
            java.util.HashMap r3 = r3.f17928
            java.lang.Object r3 = r3.get(r4)
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世楪苏兰哲 r3 = (kotlin.reflect.jvm.internal.impl.types.AbstractC4881) r3
            if (r3 == 0) goto L3d
            return r3
        L3d:
            int r3 = p066.AbstractC6866.f18316
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世哲兰苏楪 r3 = r4.mo9732()
            kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪世兰哲苏 r3 = r3.mo9221()
            if (r3 != 0) goto L4b
            r3 = r0
            goto L4f
        L4b:
            kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪兰哲苏世 r3 = p066.AbstractC6866.m12076(r3)
        L4f:
            if (r3 == 0) goto L8f
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世哲兰苏楪 r4 = r4.mo9732()
            kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪世兰哲苏 r4 = r4.mo9221()
            if (r4 != 0) goto L5d
        L5b:
            r3 = r0
            goto L8c
        L5d:
            java.util.Set r1 = p049.AbstractC6525.f17922
            kotlin.reflect.jvm.internal.impl.name.飘花落叶言子楪苏世哲兰 r1 = r4.getName()
            r1.getClass()
            java.util.LinkedHashSet r2 = p049.AbstractC6525.f17919
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L6f
            goto L5b
        L6f:
            kotlin.reflect.jvm.internal.impl.name.飘花落叶言子楪世苏兰哲 r4 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772.m9508(r4)
            if (r4 != 0) goto L76
            goto L5b
        L76:
            java.util.HashMap r1 = p049.AbstractC6525.f17921
            java.lang.Object r4 = r1.get(r4)
            kotlin.reflect.jvm.internal.impl.name.飘花落叶言子楪世苏兰哲 r4 = (kotlin.reflect.jvm.internal.impl.name.C4687) r4
            if (r4 != 0) goto L81
            goto L5b
        L81:
            飘花落叶言世楪子苏兰哲.飘花落叶言子世楪苏哲兰 r3 = kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490.m9087(r3, r4)
            if (r3 != 0) goto L88
            goto L5b
        L88:
            kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世楪兰哲苏 r3 = r3.mo9035()
        L8c:
            if (r3 == 0) goto L8f
            return r3
        L8f:
            return r0
        L90:
            r3 = 70
            m11978(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p049.AbstractC6526.m11993(kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世楪苏兰哲):kotlin.reflect.jvm.internal.impl.types.飘花落叶言子世楪苏兰哲");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final AbstractC6985 m11994(String str) {
        if (str != null) {
            return (AbstractC6985) this.f17925.invoke(C4690.m9340(str));
        }
        m11978(14);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C6984 m11995() {
        this.f17927.getClass();
        C6984 c6984 = this.f17927;
        if (c6984 != null) {
            return c6984;
        }
        m11978(7);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final AbstractC4877 m11996(Variance variance, AbstractC4881 abstractC4881, InterfaceC6477 interfaceC6477) {
        if (variance == null) {
            m11978(78);
            throw null;
        }
        if (abstractC4881 != null) {
            return AbstractC4892.m9820(AbstractC4892.m9805(interfaceC6477), m11994("Array"), Collections.singletonList(new C4884(abstractC4881, variance)));
        }
        m11978(79);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final AbstractC6985 m11997(C4686 c4686) {
        if (c4686 == null) {
            m11978(12);
            throw null;
        }
        AbstractC6985 abstractC6985M9090 = AbstractC4490.m9090(m11995(), c4686, NoLookupLocation.FROM_BUILTINS);
        if (abstractC6985M9090 != null) {
            return abstractC6985M9090;
        }
        m11978(13);
        throw null;
    }
}
