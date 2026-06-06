package p293;

import androidx.collection.C0276;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Supplier;

/* JADX INFO: renamed from: 飘花落叶言楪子哲苏世兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8567 implements Supplier {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Method f23911;

    public C8567(Method method) {
        this.f23911 = method;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        try {
            return this.f23911.invoke(null, null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            C0276.m842("invoke error", e);
            return null;
        }
    }
}
