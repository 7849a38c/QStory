package p066;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.text.C1012;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.AbstractC4689;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.name.C4692;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.C4873;
import kotlin.reflect.jvm.internal.impl.types.C4884;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC4872;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.text.Regex;
import p046.C6478;
import p046.InterfaceC6477;
import p049.AbstractC6522;
import p052.InterfaceC6554;
import p079.AbstractC6985;
import p079.AbstractC6992;
import p079.C6975;
import p079.C6977;
import p079.C6986;
import p079.C6987;
import p079.C6988;
import p079.C7002;
import p100.C7242;
import p100.C7243;
import p101.C7244;
import p101.InterfaceC7250;
import p103.AbstractC7271;
import p103.C7269;

/* JADX INFO: renamed from: 飘花落叶言世楪兰子哲苏.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6872 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C4484 f18321;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4484 f18322;

    static {
        int i = 0;
        f18322 = new C4484("ResolutionAnchorProvider", i);
        f18321 = new C4484("StdlibClassFinder", i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static C6987 m12096(InterfaceC4472 interfaceC4472, InterfaceC6477 interfaceC6477) {
        return m12105(interfaceC4472, interfaceC6477, true, interfaceC4472.mo9036());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static C7002 m12097(InterfaceC4480 interfaceC4480, AbstractC4881 abstractC4881, C4690 c4690, InterfaceC6477 interfaceC6477, int i) {
        if (interfaceC4480 == null) {
            m12099(32);
            throw null;
        }
        if (interfaceC6477 == null) {
            m12099(33);
            throw null;
        }
        if (abstractC4881 == null) {
            return null;
        }
        C7243 c7243 = new C7243(interfaceC4480, abstractC4881, c4690);
        Regex regex = AbstractC4689.f13699;
        return new C7002(interfaceC4480, c7243, interfaceC6477, C4690.m9340(AbstractC4689.f13698 + '_' + i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final void m12098(AbstractC6985 abstractC6985, LinkedHashSet linkedHashSet, InterfaceC7250 interfaceC7250, boolean z) {
        for (InterfaceC4498 interfaceC4498 : AbstractC0455.m1162(interfaceC7250, C7244.f19322, 2)) {
            if (interfaceC4498 instanceof AbstractC6985) {
                AbstractC6985 abstractC6985Mo9529 = (AbstractC6985) interfaceC4498;
                if (abstractC6985Mo9529.mo9018()) {
                    C4690 name = abstractC6985Mo9529.getName();
                    name.getClass();
                    InterfaceC4476 interfaceC4476Mo9165 = interfaceC7250.mo9165(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    abstractC6985Mo9529 = interfaceC4476Mo9165 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo9165 : interfaceC4476Mo9165 instanceof AbstractC6992 ? ((AbstractC6992) interfaceC4476Mo9165).mo9529() : null;
                }
                if (abstractC6985Mo9529 != null) {
                    int i = AbstractC6866.f18316;
                    Iterator it = abstractC6985Mo9529.mo9011().mo9504().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC6866.m12080((AbstractC4881) it.next(), abstractC6985.mo9012())) {
                                linkedHashSet.add(abstractC6985Mo9529);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z) {
                        InterfaceC7250 interfaceC7250Mo9225 = abstractC6985Mo9529.mo9225();
                        interfaceC7250Mo9225.getClass();
                        m12098(abstractC6985, linkedHashSet, interfaceC7250Mo9225, z);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m12099(int i) {
        String str = (i == 12 || i == 23 || i == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 12 || i == 23 || i == 25) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i == 12) {
            objArr[1] = "createSetter";
        } else if (i == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 12 && i != 23 && i != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final Collection m12100(Collection collection, InterfaceC6554 interfaceC6554) {
        collection.getClass();
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i = C7269.f19374;
        C7269 c7269M12463 = AbstractC7271.m12463();
        while (!linkedList.isEmpty()) {
            Object objM8827 = AbstractC4343.m8827(linkedList);
            int i2 = C7269.f19374;
            C7269 c7269M124632 = AbstractC7271.m12463();
            ArrayList arrayListM12119 = C6873.m12119(objM8827, linkedList, interfaceC6554, new C1012(c7269M124632, 21));
            if (arrayListM12119.size() == 1 && c7269M124632.isEmpty()) {
                Object objM8822 = AbstractC4343.m8822(arrayListM12119);
                objM8822.getClass();
                c7269M12463.add(objM8822);
            } else {
                Object objM12114 = C6873.m12114(arrayListM12119, interfaceC6554);
                InterfaceC4480 interfaceC4480 = (InterfaceC4480) interfaceC6554.invoke(objM12114);
                for (Object obj : arrayListM12119) {
                    obj.getClass();
                    if (!C6873.m12120(interfaceC4480, (InterfaceC4480) interfaceC6554.invoke(obj))) {
                        c7269M124632.add(obj);
                    }
                }
                if (!c7269M124632.isEmpty()) {
                    c7269M12463.addAll(c7269M124632);
                }
                c7269M12463.add(objM12114);
            }
        }
        return c7269M12463;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static C6986 m12101(InterfaceC4472 interfaceC4472, InterfaceC6477 interfaceC6477, InterfaceC6477 interfaceC64772, boolean z, C4489 c4489, InterfaceC4461 interfaceC4461) {
        if (interfaceC6477 == null) {
            m12099(8);
            throw null;
        }
        if (interfaceC64772 == null) {
            m12099(9);
            throw null;
        }
        if (c4489 == null) {
            m12099(10);
            throw null;
        }
        if (interfaceC4461 == null) {
            m12099(11);
            throw null;
        }
        C6986 c6986 = new C6986(interfaceC4472, interfaceC6477, interfaceC4472.mo9019(), c4489, z, false, false, CallableMemberDescriptor$Kind.DECLARATION, null, interfaceC4461);
        c6986.f18710 = C6986.m12284(c6986, interfaceC4472.getType(), interfaceC64772);
        return c6986;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C6988 m12102(AbstractC6985 abstractC6985) {
        if (abstractC6985 == null) {
            m12099(26);
            throw null;
        }
        InterfaceC4485 interfaceC4485M12077 = AbstractC6866.m12077(abstractC6985);
        interfaceC4485M12077.getClass();
        AbstractC6985 abstractC6985M9087 = AbstractC4490.m9087(interfaceC4485M12077, C4692.f13709);
        if (abstractC6985M9087 == null) {
            return null;
        }
        Modality modality = Modality.FINAL;
        C4489 c4489 = AbstractC4488.f13112;
        C4690 c4690 = AbstractC6522.f17845;
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = CallableMemberDescriptor$Kind.SYNTHESIZED;
        C6988 c6988M12291 = C6988.m12291(abstractC6985, modality, c4489, false, c4690, callableMemberDescriptor$Kind, abstractC6985.mo9036());
        C6987 c6987 = new C6987(c6988M12291, C6478.f17771, modality, c4489, false, false, false, callableMemberDescriptor$Kind, null, abstractC6985.mo9036());
        c6988M12291.m12295(c6987, null, null, null);
        C4873.f14171.getClass();
        C4873 c4873 = C4873.f14172;
        InterfaceC4872 interfaceC4872Mo9011 = abstractC6985M9087.mo9011();
        List listSingletonList = Collections.singletonList(new C4884(abstractC6985.mo9035()));
        c4873.getClass();
        interfaceC4872Mo9011.getClass();
        listSingletonList.getClass();
        AbstractC4877 abstractC4877M9824 = AbstractC4892.m9824(listSingletonList, c4873, interfaceC4872Mo9011, false);
        List list = Collections.EMPTY_LIST;
        c6988M12291.m12294(abstractC4877M9824, list, null, null, list);
        c6987.m12288(c6988M12291.getReturnType());
        return c6988M12291;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static C6986 m12103(InterfaceC4472 interfaceC4472, InterfaceC6477 interfaceC6477) {
        InterfaceC4461 interfaceC4461Mo9036 = interfaceC4472.mo9036();
        if (interfaceC4461Mo9036 != null) {
            return m12101(interfaceC4472, interfaceC6477, C6478.f17771, true, interfaceC4472.getVisibility(), interfaceC4461Mo9036);
        }
        m12099(6);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static C7002 m12104(InterfaceC4480 interfaceC4480, AbstractC4881 abstractC4881, InterfaceC6477 interfaceC6477) {
        if (abstractC4881 == null) {
            return null;
        }
        return new C7002(interfaceC4480, new C7242(interfaceC4480, abstractC4881), interfaceC6477);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static C6987 m12105(InterfaceC4472 interfaceC4472, InterfaceC6477 interfaceC6477, boolean z, InterfaceC4461 interfaceC4461) {
        if (interfaceC6477 == null) {
            m12099(18);
            throw null;
        }
        if (interfaceC4461 != null) {
            return new C6987(interfaceC4472, interfaceC6477, interfaceC4472.mo9019(), interfaceC4472.getVisibility(), z, false, false, CallableMemberDescriptor$Kind.DECLARATION, null, interfaceC4461);
        }
        m12099(19);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static C6977 m12106(AbstractC6985 abstractC6985) {
        if (abstractC6985 == null) {
            m12099(24);
            throw null;
        }
        C6977 c6977M12267 = C6977.m12267(abstractC6985, AbstractC6522.f17844, CallableMemberDescriptor$Kind.SYNTHESIZED, abstractC6985.mo9036());
        C6975 c6975 = new C6975(c6977M12267, null, 0, C6478.f17771, C4690.m9340("value"), AbstractC4772.m9509(abstractC6985).m11987(), false, false, false, null, abstractC6985.mo9036());
        List list = Collections.EMPTY_LIST;
        return c6977M12267.mo12271(null, null, list, list, Collections.singletonList(c6975), abstractC6985.mo9035(), Modality.FINAL, AbstractC4488.f13112);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static C6977 m12107(AbstractC6985 abstractC6985) {
        if (abstractC6985 == null) {
            m12099(22);
            throw null;
        }
        C6977 c6977M12267 = C6977.m12267(abstractC6985, AbstractC6522.f17846, CallableMemberDescriptor$Kind.SYNTHESIZED, abstractC6985.mo9036());
        List list = Collections.EMPTY_LIST;
        return c6977M12267.mo12271(null, null, list, list, list, AbstractC4772.m9509(abstractC6985).m11992(abstractC6985.mo9035(), Variance.INVARIANT), Modality.FINAL, AbstractC4488.f13112);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public abstract void mo9547(InterfaceC4479 interfaceC4479, InterfaceC4479 interfaceC44792);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract void mo9548(InterfaceC4479 interfaceC4479);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public void mo12108(InterfaceC4479 interfaceC4479, Collection collection) {
        interfaceC4479.getClass();
        interfaceC4479.mo9041(collection);
    }
}
