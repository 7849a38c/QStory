package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6554;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class DescriptorRendererImpl$renderFlexibleType$3 extends FunctionReferenceImpl implements InterfaceC6554 {
    public DescriptorRendererImpl$renderFlexibleType$3(Object obj) {
        super(1, obj, C4743.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // p052.InterfaceC6554
    public final String invoke(String str) {
        str.getClass();
        C4743 c4743 = (C4743) this.receiver;
        int i = C4743.f13883;
        return c4743.m9488(str);
    }
}
