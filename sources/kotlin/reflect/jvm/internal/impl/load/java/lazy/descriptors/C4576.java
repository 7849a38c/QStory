package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import androidx.appcompat.app.C0108;
import androidx.compose.animation.core.C0325;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4499;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4437;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4449;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4916;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p073.C6922;
import p073.C6930;
import p073.C6934;
import p079.AbstractC6995;
import p083.C7035;
import p083.C7037;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4576 extends AbstractC6995 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final C4437 f13343;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C0325 f13344;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4576(C0325 c0325, C4437 c4437, int i, InterfaceC4499 interfaceC4499) {
        c4437.getClass();
        C7037 c7037 = (C7037) c0325.f1095;
        super(c7037.f18898, interfaceC4499, new C7035(c0325, c4437, false), C4690.m9340(c4437.f13063.getName()), Variance.INVARIANT, false, i, c7037.f18906);
        this.f13344 = c0325;
        this.f13343 = c4437;
    }

    @Override // p079.AbstractC7010
    /* JADX INFO: renamed from: 飘花落叶言子哲世兰苏楪, reason: contains not printable characters */
    public final List mo9183(List list) {
        C4576 c4576;
        C6922 c6922;
        AbstractC4881 abstractC4881;
        AbstractC4881 abstractC4881M12198;
        list.getClass();
        C0325 c0325 = this.f13344;
        C6922 c69222 = ((C7037) c0325.f1095).f18908;
        c69222.getClass();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC4881 abstractC48812 = (AbstractC4881) it.next();
            C6930 c6930 = C6930.f18502;
            abstractC48812.getClass();
            if (AbstractC4916.m9852(abstractC48812, c6930, null)) {
                c4576 = this;
                c6922 = c69222;
                abstractC4881 = abstractC48812;
            } else {
                c4576 = this;
                c6922 = c69222;
                abstractC4881 = abstractC48812;
                abstractC4881M12198 = c6922.m12198(new C6934(c4576, false, c0325, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false), abstractC4881, EmptyList.INSTANCE, null, false);
                if (abstractC4881M12198 == null) {
                }
                arrayList.add(abstractC4881M12198);
                this = c4576;
                c69222 = c6922;
            }
            abstractC4881M12198 = abstractC4881;
            arrayList.add(abstractC4881M12198);
            this = c4576;
            c69222 = c6922;
        }
        return arrayList;
    }

    @Override // p079.AbstractC7010
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪世兰, reason: contains not printable characters */
    public final List mo9184() {
        Type[] bounds = this.f13343.f13063.getBounds();
        bounds.getClass();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C4449(type));
        }
        C4449 c4449 = (C4449) AbstractC4343.m8815(arrayList);
        Collection collection = arrayList;
        if (AbstractC4394.m8917(c4449 != null ? c4449.f13075 : null, Object.class)) {
            collection = EmptyList.INSTANCE;
        }
        boolean zIsEmpty = collection.isEmpty();
        C0325 c0325 = this.f13344;
        if (zIsEmpty) {
            return AbstractC8186.m13659(AbstractC4892.m9815(((C7037) c0325.f1095).f18909.mo9071().m11983(), ((C7037) c0325.f1095).f18909.mo9071().m11991()));
        }
        ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0108) c0325.f1093).m356((C4449) it.next(), AbstractC4921.m9872(TypeUsage.COMMON, false, this, 3)));
        }
        return arrayList2;
    }
}
