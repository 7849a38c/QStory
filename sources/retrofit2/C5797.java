package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5797 extends AbstractC5776 {
    @Override // retrofit2.AbstractC5776
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC5795 mo11110(Type type, Annotation[] annotationArr) {
        if (AbstractC5784.m11129(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            C5880.m11233("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        int i = 0;
        Type typeM11130 = AbstractC5784.m11130(0, (ParameterizedType) type);
        if (AbstractC5784.m11129(typeM11130) != C5754.class) {
            return new C5799(i, typeM11130);
        }
        if (typeM11130 instanceof ParameterizedType) {
            return new C5799(1, AbstractC5784.m11130(0, (ParameterizedType) typeM11130));
        }
        C5880.m11233("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
