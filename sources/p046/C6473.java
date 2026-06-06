package p046;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.renderer.C4743;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import net.bytebuddy.description.method.MethodDescription;
import p079.AbstractC6985;
import p098.C7236;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲苏楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6473 implements InterfaceC6474 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC4461 f17768;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Map f17769;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC4881 f17770;

    public C6473(AbstractC4877 abstractC4877, Map map, InterfaceC4461 interfaceC4461) {
        if (abstractC4877 == null) {
            m11952(0);
            throw null;
        }
        if (map == null) {
            m11952(1);
            throw null;
        }
        this.f17770 = abstractC4877;
        this.f17769 = map;
        this.f17768 = interfaceC4461;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m11952(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = MethodDescription.CONSTRUCTOR_INTERNAL_NAME;
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p046.InterfaceC6474
    public final AbstractC4881 getType() {
        AbstractC4881 abstractC4881 = this.f17770;
        if (abstractC4881 != null) {
            return abstractC4881;
        }
        m11952(3);
        throw null;
    }

    public final String toString() {
        return C4743.f13886.m9484(this, null);
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Map mo9186() {
        Map map = this.f17769;
        if (map != null) {
            return map;
        }
        m11952(4);
        throw null;
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC4461 mo9187() {
        return this.f17768;
    }

    @Override // p046.InterfaceC6474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C4686 mo9188() {
        AbstractC6985 abstractC6985M9510 = AbstractC4772.m9510(this);
        if (abstractC6985M9510 != null) {
            if (C7236.m12441(abstractC6985M9510)) {
                abstractC6985M9510 = null;
            }
            if (abstractC6985M9510 != null) {
                return AbstractC4772.m9511(abstractC6985M9510);
            }
        }
        return null;
    }
}
