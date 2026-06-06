package p164;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7664 extends C7657 {
    @Override // p164.C7657
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪 */
    public final Typeface mo12886(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f20798, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f20801.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // p164.C7657
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世 */
    public final Method mo12889(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
