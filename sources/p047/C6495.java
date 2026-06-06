package p047;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.AbstractC4346;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6495 extends AbstractC6492 {
    public C6495(Method method) {
        super(method, AbstractC8186.m13659(method.getDeclaringClass()));
    }

    @Override // p047.InterfaceC6485
    public final Object call(Object[] objArr) {
        objArr.getClass();
        m11957(objArr);
        Object obj = objArr[0];
        Object[] objArrM8862 = objArr.length <= 1 ? new Object[0] : AbstractC4346.m8862(objArr, 1, objArr.length);
        return this.f17806.invoke(obj, Arrays.copyOf(objArrM8862, objArrM8862.length));
    }
}
