package p293;

import androidx.collection.C0276;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.BiFunction;

/* JADX INFO: renamed from: 飘花落叶言楪子哲苏世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8571 implements BiFunction {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Executable f23917;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f23918;

    public /* synthetic */ C8571(Executable executable, int i) {
        this.f23918 = i;
        this.f23917 = executable;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i = this.f23918;
        Executable executable = this.f23917;
        Object objInvoke = null;
        switch (i) {
            case 0:
                try {
                    return ((Constructor) executable).newInstance(obj, obj2);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                    C0276.m842("invoke error", e);
                    return null;
                }
            default:
                Method method = (Method) executable;
                try {
                    objInvoke = Modifier.isStatic(method.getModifiers()) ? method.invoke(null, obj, obj2) : method.invoke(obj, obj2);
                    break;
                } catch (IllegalAccessException e2) {
                    e = e2;
                    C0276.m842("invoke error", e);
                } catch (InvocationTargetException e3) {
                    e = e3;
                    C0276.m842("invoke error", e);
                }
                return objInvoke;
        }
    }
}
