package p073;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C4619;
import kotlin.reflect.jvm.internal.impl.load.java.C4625;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6925 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ArrayList f18489;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f18490;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6934 f18491;

    public C6925(C6934 c6934, ArrayList arrayList, int i) {
        this.f18491 = c6934;
        this.f18489 = arrayList;
        this.f18490 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        C6924 c6924 = (C6924) this.f18489.get(this.f18490);
        boolean z = c6924.f18486 == null;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = this.f18491.f18510;
        boolean z2 = annotationQualifierApplicabilityType == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (!z && !z2) {
            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_USE;
        }
        C4619 c4619 = c6924.f18487;
        if (c4619 != null) {
            return (C4625) c4619.f13523.get(annotationQualifierApplicabilityType);
        }
        return null;
    }
}
