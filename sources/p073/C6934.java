package p073;

import androidx.compose.animation.core.C0325;
import androidx.compose.foundation.text.C1012;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4409;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4462;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C4609;
import kotlin.reflect.jvm.internal.impl.load.java.C4619;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C4576;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4895;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4916;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC4859;
import p046.InterfaceC6475;
import p066.AbstractC6866;
import p079.AbstractC6985;
import p083.C7037;
import p097.InterfaceC7216;
import p097.InterfaceC7224;
import p098.C7235;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6934 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f18509;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AnnotationQualifierApplicabilityType f18510;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C0325 f18511;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f18512;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6475 f18513;

    public C6934(InterfaceC6475 interfaceC6475, boolean z, C0325 c0325, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z2) {
        c0325.getClass();
        annotationQualifierApplicabilityType.getClass();
        this.f18513 = interfaceC6475;
        this.f18512 = z;
        this.f18511 = c0325;
        this.f18510 = annotationQualifierApplicabilityType;
        this.f18509 = z2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static NullabilityQualifier m12205(InterfaceC7216 interfaceC7216) {
        AbstractC4877 abstractC4877M9716;
        AbstractC4877 abstractC4877M97162;
        interfaceC7216.getClass();
        AbstractC4895 abstractC4895M9717 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M9717 == null || (abstractC4877M9716 = AbstractC4859.m9677(abstractC4895M9717)) == null) {
            abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
            abstractC4877M9716.getClass();
        }
        if (AbstractC4859.m9693(abstractC4877M9716)) {
            return NullabilityQualifier.NULLABLE;
        }
        AbstractC4895 abstractC4895M97172 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M97172 == null || (abstractC4877M97162 = AbstractC4859.m9727(abstractC4895M97172)) == null) {
            abstractC4877M97162 = AbstractC4859.m9716(interfaceC7216);
            abstractC4877M97162.getClass();
        }
        if (AbstractC4859.m9693(abstractC4877M97162)) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static MutabilityQualifier m12206(InterfaceC7216 interfaceC7216) {
        AbstractC4877 abstractC4877M9716;
        AbstractC4877 abstractC4877M97162;
        String str = C4409.f12983;
        interfaceC7216.getClass();
        AbstractC4895 abstractC4895M9717 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M9717 == null || (abstractC4877M9716 = AbstractC4859.m9677(abstractC4895M9717)) == null) {
            abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
            abstractC4877M9716.getClass();
        }
        C7235 c7235 = AbstractC4916.f14243;
        InterfaceC4476 interfaceC4476Mo9221 = abstractC4877M9716.mo9732().mo9221();
        AbstractC6985 abstractC6985 = interfaceC4476Mo9221 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo9221 : null;
        if (C4409.f12989.containsKey(abstractC6985 != null ? AbstractC6866.m12074(abstractC6985) : null)) {
            return MutabilityQualifier.READ_ONLY;
        }
        AbstractC4895 abstractC4895M97172 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M97172 == null || (abstractC4877M97162 = AbstractC4859.m9727(abstractC4895M97172)) == null) {
            abstractC4877M97162 = AbstractC4859.m9716(interfaceC7216);
            abstractC4877M97162.getClass();
        }
        InterfaceC4476 interfaceC4476Mo92212 = abstractC4877M97162.mo9732().mo9221();
        AbstractC6985 abstractC69852 = interfaceC4476Mo92212 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo92212 : null;
        if (C4409.f12992.containsKey(abstractC69852 != null ? AbstractC6866.m12074(abstractC69852) : null)) {
            return MutabilityQualifier.MUTABLE;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12207(Object obj, ArrayList arrayList, C1012 c1012) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c1012.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m12207(it.next(), arrayList, c1012);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final ArrayList m12208(InterfaceC7216 interfaceC7216) {
        C0325 c0325 = this.f18511;
        C4619 c4619 = (C4619) ((InterfaceC5183) c0325.f1094).getValue();
        C4609 c4609 = ((C7037) c0325.f1095).f18907;
        interfaceC7216.getClass();
        C6924 c6924 = new C6924(interfaceC7216, C4609.m9228(c4609, c4619, ((AbstractC4881) interfaceC7216).getAnnotations()), null);
        C1012 c1012 = new C1012(this, 22);
        ArrayList arrayList = new ArrayList(1);
        m12207(c6924, arrayList, c1012);
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6927 m12209(InterfaceC7224 interfaceC7224) {
        List list;
        NullabilityQualifier nullabilityQualifier;
        interfaceC7224.getClass();
        if (!(interfaceC7224 instanceof C4576)) {
            return null;
        }
        List upperBounds = ((InterfaceC4462) interfaceC7224).getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!AbstractC4859.m9697((InterfaceC7216) it.next())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : upperBounds) {
                    if (m12205((InterfaceC7216) obj) != null) {
                        arrayList.add(obj);
                    }
                }
                InterfaceC5183 interfaceC5183M10211 = AbstractC5186.m10211(LazyThreadSafetyMode.NONE, new C6926(upperBounds, this));
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            ((InterfaceC7216) it2.next()).getClass();
                            list = upperBounds;
                        }
                    }
                    return new C6927(NullabilityQualifier.FORCE_FLEXIBILITY, false);
                }
                if (((List) interfaceC5183M10211.getValue()).isEmpty()) {
                    return null;
                }
                List list2 = (List) interfaceC5183M10211.getValue();
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    if (it3.hasNext()) {
                        ((InterfaceC7216) it3.next()).getClass();
                        list = (List) interfaceC5183M10211.getValue();
                    }
                }
                return new C6927(NullabilityQualifier.FORCE_FLEXIBILITY, true);
                if (list == null || !list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (!AbstractC4859.m9683((InterfaceC7216) it4.next())) {
                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                            break;
                        }
                    }
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                } else {
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                }
                return new C6927(nullabilityQualifier, list != upperBounds);
            }
        }
        return null;
    }
}
