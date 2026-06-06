package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4455;
import p052.InterfaceC6554;
import p079.C6975;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class DescriptorUtilsKt$declaresOrInheritsDefaultValue$2 extends FunctionReferenceImpl implements InterfaceC6554 {
    public static final DescriptorUtilsKt$declaresOrInheritsDefaultValue$2 INSTANCE = new DescriptorUtilsKt$declaresOrInheritsDefaultValue$2();

    public DescriptorUtilsKt$declaresOrInheritsDefaultValue$2() {
        super(1, InterfaceC4455.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
    }

    @Override // p052.InterfaceC6554
    public final Boolean invoke(InterfaceC4455 interfaceC4455) {
        interfaceC4455.getClass();
        return Boolean.valueOf(((C6975) interfaceC4455).m12264());
    }
}
