package p147;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5092;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子兰苏哲世楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7560 implements InvocationHandler {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC6554 f20479;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC5092 f20480;

    public C7560(InterfaceC5092 interfaceC5092, InterfaceC6554 interfaceC6554) {
        interfaceC5092.getClass();
        this.f20480 = interfaceC5092;
        this.f20479 = interfaceC6554;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        boolean zM8917 = AbstractC4394.m8917(method.getName(), "accept");
        InterfaceC6554 interfaceC6554 = this.f20479;
        if (zM8917 && objArr != null && objArr.length == 1) {
            Object obj2 = objArr[0];
            InterfaceC5092 interfaceC5092 = this.f20480;
            interfaceC5092.getClass();
            if (interfaceC5092.isInstance(obj2)) {
                obj2.getClass();
                interfaceC6554.invoke(obj2);
                return C5175.f14739;
            }
            throw new ClassCastException("Value cannot be cast to " + interfaceC5092.mo8895());
        }
        if (AbstractC4394.m8917(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(obj == objArr[0]);
        }
        if (AbstractC4394.m8917(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(interfaceC6554.hashCode());
        }
        if (AbstractC4394.m8917(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
            return interfaceC6554.toString();
        }
        throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
    }
}
