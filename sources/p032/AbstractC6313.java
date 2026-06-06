package p032;

import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import lin.util.ReflectUtils.ReflectException;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏楪兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6313 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final HashMap f17408 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static Object m11824(Class cls, Class cls2, String str) {
        try {
            return m11829(cls, cls2, str).get(null);
        } catch (IllegalAccessException e) {
            C5880.m11235(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static Object m11825(Class cls, Object obj) {
        return m11828(obj.getClass(), cls).get(obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Object m11826(Class cls, String str, Object obj) {
        try {
            return m11829(obj.getClass(), cls, str).get(obj);
        } catch (IllegalAccessException e) {
            C5880.m11235(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static Field m11827(Class cls, String str) {
        String str2 = cls.getName() + " " + str;
        HashMap map = f17408;
        if (map.containsKey(str2)) {
            return (Field) map.get(str2);
        }
        while (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.getName().equals(str)) {
                    field.setAccessible(true);
                    map.put(str2, field);
                    return field;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new ReflectException("查找不到未知类型但有字段名的字段 ".concat(str2));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Field m11828(Class cls, Class cls2) {
        String str = cls.getName() + " type= " + cls2.getName();
        HashMap map = f17408;
        if (map.containsKey(str)) {
            return (Field) map.get(str);
        }
        while (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType() == cls2) {
                    field.setAccessible(true);
                    map.put(str, field);
                    return field;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new ReflectException("查找不到唯一此类型的字段 : ".concat(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Field m11829(Class cls, Class cls2, String str) {
        if (cls2 == null) {
            return m11827(cls, str);
        }
        if (str == null) {
            return m11828(cls, cls2);
        }
        String str2 = cls.getName() + " " + cls2.getName() + " " + str;
        HashMap map = f17408;
        if (map.containsKey(str2)) {
            return (Field) map.get(str2);
        }
        while (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.getName().equals(str) && AbstractC4921.m9890(field.getType(), cls2)) {
                    field.setAccessible(true);
                    map.put(str2, field);
                    return field;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new ReflectException("查找不到字段 : ".concat(str2));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static void m11830(Object obj, String str, Class cls, Object obj2) {
        m11829(obj.getClass(), cls, str).set(obj, obj2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static Object m11831(Object obj, String str) {
        return m11827(obj.getClass(), str).get(obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static void m11832(Object obj, String str, Object obj2) {
        m11829(obj.getClass(), obj2.getClass(), str).set(obj, obj2);
    }
}
