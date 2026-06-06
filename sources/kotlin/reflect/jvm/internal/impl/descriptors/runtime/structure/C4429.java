package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import p053.AbstractC6557;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4429 extends AbstractC4440 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Annotation f13047;

    public C4429(Annotation annotation) {
        annotation.getClass();
        this.f13047 = annotation;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4429) {
            return this.f13047 == ((C4429) obj).f13047;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f13047);
    }

    public final String toString() {
        return C4429.class.getName() + ": " + this.f13047;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList m8983() throws IllegalAccessException, InvocationTargetException {
        Annotation annotation = this.f13047;
        Method[] declaredMethods = AbstractC6557.m12030(AbstractC6557.m12034(annotation)).getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            objInvoke.getClass();
            C4690 c4690M9340 = C4690.m9340(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = AbstractC4430.f13051;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new C4444(c4690M9340, (Enum) objInvoke) : objInvoke instanceof Annotation ? new C4447(c4690M9340, (Annotation) objInvoke) : objInvoke instanceof Object[] ? new C4446(c4690M9340, (Object[]) objInvoke) : objInvoke instanceof Class ? new C4448(c4690M9340, (Class) objInvoke) : new C4442(c4690M9340, objInvoke));
        }
        return arrayList;
    }
}
