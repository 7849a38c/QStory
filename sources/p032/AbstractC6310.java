package p032;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import lin.util.ReflectUtils.ReflectException;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏楪兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6310 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final HashMap f17405 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static Method m11810(Class cls, Class cls2, String str, Class[] clsArr) {
        Method methodM11819;
        String strM11549 = AbstractC6133.m11549(cls2, m11815(cls, str, clsArr));
        HashMap map = f17405;
        if (map.containsKey(strM11549)) {
            return (Method) map.get(strM11549);
        }
        while (cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if ((method.getName().equals(str) || str == null) && method.getReturnType().equals(cls2) && (methodM11819 = m11819(clsArr, strM11549, method)) != null) {
                    return methodM11819;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new ReflectException("没有查找到方法 : ".concat(strM11549));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static Object m11811(Object obj, String str) {
        return m11816(obj.getClass(), str, new Class[0]).invoke(obj, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Object m11812(Object obj, String str, Class[] clsArr, Object... objArr) {
        return m11816(obj.getClass(), str, clsArr).invoke(obj, objArr);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static Object m11813(Class cls, String str, Object obj) {
        return m11810(obj.getClass(), cls, str, new Class[0]).invoke(obj, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Object m11814(Object obj, String str, Class cls, Class[] clsArr, Object... objArr) {
        return m11810(obj.getClass(), cls, str, clsArr).invoke(obj, objArr);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static StringBuilder m11815(Class cls, String str, Class[] clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append(".");
        sb.append(str);
        sb.append("(");
        for (Class cls2 : clsArr) {
            sb.append(cls2.getName());
            sb.append(",");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.delete(sb.length() - 1, sb.length());
        }
        sb.append(")");
        return sb;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static Method m11816(Class cls, String str, Class[] clsArr) {
        Method methodM11819;
        String string = m11815(cls, str, clsArr).toString();
        HashMap map = f17405;
        if (map.containsKey(string)) {
            return (Method) map.get(string);
        }
        while (cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals(str) && (methodM11819 = m11819(clsArr, string, method)) != null) {
                    return methodM11819;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new ReflectException("没有查找到未知类型返回的方法 : ".concat(string));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static Method m11817(String str, String str2, Class cls, Class[] clsArr) {
        return m11810(AbstractC6314.m11833(str), cls, str2, clsArr);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static Method[] m11818(Class cls, InterfaceC6311 interfaceC6311) {
        ArrayList arrayList = new ArrayList();
        Class superclass = cls;
        while (true) {
            if (superclass == Object.class) {
                break;
            }
            for (Method method : superclass.getDeclaredMethods()) {
                if (interfaceC6311.mo8287(method)) {
                    method.setAccessible(true);
                    arrayList.add(method);
                }
            }
            superclass = superclass.getSuperclass();
        }
        if (arrayList.isEmpty()) {
            throw new ReflectException("模糊查找方法异常(可能是没有查找到方法) : ".concat(cls.getName()));
        }
        return (Method[]) arrayList.toArray(new Method[0]);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11819(Class[] clsArr, String str, Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length != clsArr.length) {
            return null;
        }
        for (int i = 0; i < parameterTypes.length; i++) {
            if (!Objects.equals(parameterTypes[i], clsArr[i]) || !AbstractC4921.m9890(parameterTypes[i], clsArr[i])) {
                return null;
            }
        }
        method.setAccessible(true);
        f17405.put(str, method);
        return method;
    }
}
