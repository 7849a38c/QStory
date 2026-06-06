package p079;

import androidx.compose.runtime.AbstractC1332;
import bsh.C2632;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.C4460;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4455;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4472;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4915;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p046.InterfaceC6477;
import p052.InterfaceC6539;
import p100.C7242;
import p100.C7243;
import p103.AbstractC7271;
import p103.C7269;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6989 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public CallableMemberDescriptor$Kind f18735;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C4489 f18737;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public Modality f18738;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public InterfaceC4498 f18739;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C7002 f18740;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final /* synthetic */ C6988 f18742;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C4690 f18743;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final AbstractC4881 f18744;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public InterfaceC4472 f18736 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public AbstractC4915 f18734 = AbstractC4915.f14239;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public boolean f18741 = true;

    public C6989(C6988 c6988) {
        this.f18742 = c6988;
        this.f18739 = c6988.mo9038();
        this.f18738 = c6988.mo9019();
        this.f18737 = c6988.getVisibility();
        this.f18735 = c6988.getKind();
        this.f18740 = c6988.f18725;
        this.f18743 = c6988.getName();
        this.f18744 = c6988.getType();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m12297(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i == 1) {
            objArr[1] = "setOwner";
        } else if (i == 2) {
            objArr[1] = "setOriginal";
        } else if (i == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i == 5) {
            objArr[1] = "setReturnType";
        } else if (i == 7) {
            objArr[1] = "setModality";
        } else if (i == 9) {
            objArr[1] = "setVisibility";
        } else if (i == 11) {
            objArr[1] = "setKind";
        } else if (i == 19) {
            objArr[1] = "setName";
        } else if (i == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i == 16) {
            objArr[1] = "setSubstitution";
        } else if (i != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6988 m12298() throws Exception {
        C7002 c7002;
        C7002 c70022;
        C6987 c6987;
        C6986 c6986;
        C4918 c4918;
        InterfaceC6539 interfaceC6539;
        C7002 c70023;
        C7002 c70024;
        InterfaceC4498 interfaceC4498 = this.f18739;
        Modality modality = this.f18738;
        C4489 c4489 = this.f18737;
        InterfaceC4472 interfaceC4472 = this.f18736;
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = this.f18735;
        C4690 c4690 = this.f18743;
        C6988 c6988 = this.f18742;
        C6988 c6988Mo9149 = c6988.mo9149(interfaceC4498, modality, c4489, interfaceC4472, callableMemberDescriptor$Kind, c4690);
        List typeParameters = c6988.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        C4918 c4918M9808 = AbstractC4892.m9808(typeParameters, this.f18734, c6988Mo9149, arrayList);
        Variance variance = Variance.OUT_VARIANCE;
        AbstractC4881 abstractC4881 = this.f18744;
        AbstractC4881 abstractC4881M9868 = c4918M9808.m9868(abstractC4881, variance);
        if (abstractC4881M9868 != null) {
            Variance variance2 = Variance.IN_VARIANCE;
            AbstractC4881 abstractC4881M98682 = c4918M9808.m9868(abstractC4881, variance2);
            if (abstractC4881M98682 != null) {
                c6988Mo9149.mo9148(abstractC4881M98682);
            }
            C7002 c70025 = this.f18740;
            if (c70025 != null) {
                C7002 c7002Mo9015 = c70025.mo9015(c4918M9808);
                c7002 = c7002Mo9015 != null ? c7002Mo9015 : null;
            }
            C7002 c70026 = c6988.f18724;
            if (c70026 != null) {
                AbstractC4881 abstractC4881M98683 = c4918M9808.m9868(c70026.getType(), variance2);
                if (abstractC4881M98683 == null) {
                    c70024 = null;
                } else {
                    c70026.m12318();
                    c70024 = new C7002(c6988Mo9149, new C7242(c6988Mo9149, abstractC4881M98683), c70026.getAnnotations());
                }
                c70022 = c70024;
            } else {
                c70022 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (C7002 c70027 : c6988.f18726) {
                AbstractC4881 abstractC4881M98684 = c4918M9808.m9868(c70027.getType(), Variance.IN_VARIANCE);
                if (abstractC4881M98684 == null) {
                    c70023 = null;
                } else {
                    C4690 c4690M12447 = ((C7243) c70027.m12318()).m12447();
                    c70027.m12318();
                    c70023 = new C7002(c6988Mo9149, new C7243(c6988Mo9149, abstractC4881M98684, c4690M12447), c70027.getAnnotations());
                }
                if (c70023 != null) {
                    arrayList2.add(c70023);
                }
            }
            c6988Mo9149.m12294(abstractC4881M9868, arrayList, c7002, c70022, arrayList2);
            C6987 c69872 = c6988.f18714;
            C4460 c4460 = InterfaceC4461.f13087;
            if (c69872 == null) {
                c6987 = null;
            } else {
                InterfaceC6477 annotations = c69872.getAnnotations();
                Modality modality2 = this.f18738;
                C4489 visibility = c6988.f18714.getVisibility();
                if (this.f18735 == CallableMemberDescriptor$Kind.FAKE_OVERRIDE && AbstractC4488.m9077(AbstractC4488.m9082(visibility.f13127.mo9108()))) {
                    visibility = AbstractC4488.f13120;
                }
                C4489 c44892 = visibility;
                C6987 c69873 = c6988.f18714;
                boolean z = c69873.f18748;
                boolean z2 = c69873.f18751;
                boolean z3 = c69873.f18750;
                CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = this.f18735;
                InterfaceC4472 interfaceC44722 = this.f18736;
                c6987 = new C6987(c6988Mo9149, annotations, modality2, c44892, z, z2, z3, callableMemberDescriptor$Kind2, interfaceC44722 == null ? null : interfaceC44722.getGetter(), c4460);
            }
            if (c6987 != null) {
                C6987 c69874 = c6988.f18714;
                AbstractC4881 abstractC48812 = c69874.f18712;
                c6987.f18745 = C6988.m12290(c4918M9808, c69874);
                c6987.m12288(abstractC48812 != null ? c4918M9808.m9868(abstractC48812, Variance.OUT_VARIANCE) : null);
            }
            C6986 c69862 = c6988.f18717;
            if (c69862 == null) {
                c6986 = null;
            } else {
                InterfaceC6477 annotations2 = c69862.getAnnotations();
                Modality modality3 = this.f18738;
                C4489 visibility2 = c6988.f18717.getVisibility();
                if (this.f18735 == CallableMemberDescriptor$Kind.FAKE_OVERRIDE && AbstractC4488.m9077(AbstractC4488.m9082(visibility2.f13127.mo9108()))) {
                    visibility2 = AbstractC4488.f13120;
                }
                C4489 c44893 = visibility2;
                C6986 c69863 = c6988.f18717;
                boolean z4 = c69863.f18748;
                boolean z5 = c69863.f18751;
                boolean z6 = c69863.f18750;
                CallableMemberDescriptor$Kind callableMemberDescriptor$Kind3 = this.f18735;
                InterfaceC4472 interfaceC44723 = this.f18736;
                c6986 = new C6986(c6988Mo9149, annotations2, modality3, c44893, z4, z5, z6, callableMemberDescriptor$Kind3, interfaceC44723 == null ? null : interfaceC44723.getSetter(), c4460);
            }
            if (c6986 != null) {
                c4918 = c4918M9808;
                List listM12305 = AbstractC6998.m12305(c6986, c6988.f18717.mo9045(), c4918, false, false, null);
                if (listM12305 == null) {
                    listM12305 = Collections.singletonList(C6986.m12284(c6986, AbstractC4772.m9509(this.f18739).m11989(), ((AbstractC1332) ((InterfaceC4455) c6988.f18717.mo9045().get(0))).getAnnotations()));
                }
                if (listM12305.size() != 1) {
                    C2632.m5296();
                    return null;
                }
                c6986.f18745 = C6988.m12290(c4918, c6988.f18717);
                InterfaceC4455 interfaceC4455 = (InterfaceC4455) listM12305.get(0);
                if (interfaceC4455 == null) {
                    C6986.m12285(6);
                    throw null;
                }
                c6986.f18710 = interfaceC4455;
            } else {
                c4918 = c4918M9808;
            }
            C7007 c7007 = c6988.f18716;
            C7007 c70072 = c7007 == null ? null : new C7007(c7007.getAnnotations(), c6988Mo9149);
            C7007 c70073 = c6988.f18713;
            c6988Mo9149.m12295(c6987, c6986, c70072, c70073 != null ? new C7007(c70073.getAnnotations(), c6988Mo9149) : null);
            if (this.f18741) {
                int i = C7269.f19374;
                C7269 c7269M12463 = AbstractC7271.m12463();
                Iterator it = c6988.mo9040().iterator();
                while (it.hasNext()) {
                    c7269M12463.add(((InterfaceC4472) it.next()).mo9015(c4918));
                }
                c6988Mo9149.f18722 = c7269M12463;
            }
            if (c6988.isConst() && (interfaceC6539 = c6988.f18730) != null) {
                c6988Mo9149.m12296(c6988.f18733, interfaceC6539);
            }
            return c6988Mo9149;
        }
        return null;
    }
}
