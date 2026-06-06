package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import p052.InterfaceC6539;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言楪子苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C5073 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C5068 f14623 = new C5068();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public volatile SoftReference f14624;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6539 f14625;

    public C5073(InterfaceC6539 interfaceC6539, Object obj) {
        if (interfaceC6539 == null) {
            C5880.m11230("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            throw null;
        }
        this.f14624 = null;
        this.f14625 = interfaceC6539;
        if (obj != null) {
            this.f14624 = new SoftReference(obj);
        }
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        Object obj;
        Object obj2 = f14623;
        SoftReference softReference = this.f14624;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.f14625.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.f14624 = new SoftReference(obj2);
        return objInvoke;
    }
}
