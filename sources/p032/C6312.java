package p032;

import androidx.compose.runtime.internal.C1245;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import lin.util.ReflectUtils.ReflectException;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏楪兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6312 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final HashMap f17406 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C1245 f17407;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C6312 m11820(String str) {
        C6312 c6312 = new C6312();
        C1245 c1245 = new C1245(8);
        c6312.f17407 = c1245;
        c1245.f3620 = str;
        return c6312;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C6312 m11821(Class cls) {
        C6312 c6312 = new C6312();
        C1245 c1245 = new C1245(8);
        c6312.f17407 = c1245;
        c1245.f3619 = cls;
        c1245.f3620 = cls.getName();
        return c6312;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Method m11822() {
        C1245 c1245 = this.f17407;
        String str = (String) c1245.f3620;
        String str2 = (String) c1245.f3617;
        Class[] clsArr = (Class[]) c1245.f3618;
        Class cls = (Class) c1245.f3616;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        sb.append("(");
        for (Class cls2 : clsArr) {
            sb.append(cls2.getName());
            sb.append(",");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.delete(sb.length() - 1, sb.length());
        }
        sb.append(")");
        if (cls != null) {
            sb.append(cls.getName());
        }
        String string = sb.toString();
        HashMap map = f17406;
        if (map.containsKey(string)) {
            return (Method) map.get(string);
        }
        Class superclass = (Class) c1245.f3619;
        if (superclass == null) {
            superclass = AbstractC6314.m11833((String) c1245.f3620);
        }
        while (superclass != Object.class) {
            for (Method method : superclass.getDeclaredMethods()) {
                if ((((String) c1245.f3617) == null || method.getName().equals((String) c1245.f3617)) && (((Class) c1245.f3616) == null || method.getReturnType().equals((Class) c1245.f3616))) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == ((Class[]) c1245.f3618).length) {
                        for (int i = 0; i < parameterTypes.length; i++) {
                            Class cls3 = ((Class[]) c1245.f3618)[i];
                            if (cls3 != Object.class && (!Objects.equals(parameterTypes[i], cls3) || !AbstractC4921.m9890(parameterTypes[i], ((Class[]) c1245.f3618)[i]))) {
                                break;
                            }
                        }
                        method.setAccessible(true);
                        map.put(string, method);
                        return method;
                    }
                    continue;
                }
            }
            superclass = superclass.getSuperclass();
        }
        throw new ReflectException("没有查找到方法 : ".concat(string));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m11823(Object obj, Object... objArr) {
        try {
            return m11822().invoke(obj, objArr);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }
}
