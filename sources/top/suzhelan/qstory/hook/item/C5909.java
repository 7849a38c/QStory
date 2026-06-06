package top.suzhelan.qstory.hook.item;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.util.AttributeSet;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import org.json.JSONObject;
import p026.AbstractC6289;
import p032.AbstractC6314;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪兰哲世苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5909 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final ConcurrentHashMap f16095 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static String m11246() {
        Object next;
        try {
            int iMyPid = Process.myPid();
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540617606549753523L));
            Object objM11247 = m11247();
            if (objM11247 != null) {
                Object objInvoke = clsM11833.getMethod(AbstractC3056.m6668(-3540617486290669235L), null).invoke(objM11247, null);
                List list = objInvoke instanceof List ? (List) objInvoke : null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Field declaredField = next != null ? next.getClass().getDeclaredField(AbstractC3056.m6668(-3540619938716995251L)) : null;
                        if (declaredField != null) {
                            declaredField.setAccessible(true);
                        }
                        Object obj = declaredField != null ? declaredField.get(next) : null;
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        if (num != null && num.intValue() == iMyPid) {
                            break;
                        }
                    }
                    if (next != null) {
                        Field declaredField2 = next.getClass().getDeclaredField(AbstractC3056.m6668(-3540619921537126067L));
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(next);
                        if (obj2 instanceof String) {
                            return (String) obj2;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static Object m11247() {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540619869997518515L));
            Field declaredField = clsM11833.getDeclaredField(AbstractC3056.m6668(-3540620316674117299L));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            String str = obj instanceof String ? (String) obj : null;
            Context contextM11248 = m11248();
            if (contextM11248 != null) {
                return clsM11833.getMethod(AbstractC3056.m6668(-3540620243659673267L), String.class).invoke(contextM11248, str);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static Context m11248() {
        try {
            Object objInvoke = Class.forName(AbstractC3056.m6668(-3540620153465360051L)).getDeclaredMethod(AbstractC3056.m6668(-3540620548602351283L), null).invoke(null, null);
            Thread thread = objInvoke instanceof Thread ? (Thread) objInvoke : null;
            if (thread != null) {
                Field declaredField = thread.getClass().getDeclaredField(AbstractC3056.m6668(-3540620505652678323L));
                declaredField.setAccessible(true);
                Object obj = declaredField.get(thread);
                Method declaredMethod = obj != null ? obj.getClass().getDeclaredMethod(AbstractC3056.m6668(-3540450339048410803L), null) : null;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke2 = declaredMethod != null ? declaredMethod.invoke(obj, null) : null;
                if (objInvoke2 instanceof Context) {
                    return (Context) objInvoke2;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final String m11249(C5909 c5909, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(AbstractC3056.m6668(-3540617387506421427L), AbstractC3056.m6668(-3540498958078201523L));
            String strOptString2 = jSONObject.optString(AbstractC3056.m6668(-3540653826008960691L), AbstractC3056.m6668(-3540498958078201523L));
            String strM6668 = AbstractC3056.m6668(-3540620101925752499L);
            jSONObject.put(AbstractC3056.m6668(-3540617387506421427L), strOptString + strM6668);
            jSONObject.put(AbstractC3056.m6668(-3540653826008960691L), strOptString2 + AbstractC3056.m6668(-3540619994551570099L));
            String string = jSONObject.toString();
            string.getClass();
            return string;
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method method;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method method2 = null;
        try {
            Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540618628751969971L)).getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i];
                if (Modifier.isPublic(method.getModifiers()) && AbstractC4394.m8917(method.getName(), AbstractC3056.m6668(-3540507006846914227L)) && method.getParameterTypes().length == 1 && AbstractC4394.m8917(method.getParameterTypes()[0], Bundle.class)) {
                    break;
                } else {
                    i++;
                }
            }
            if (method != null) {
                XposedBridge.hookMethod(method, new C5912(this, 2));
            }
            XposedBridge.hookMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540616743261327027L)).getDeclaredConstructor(Context.class, AttributeSet.class), new C5912(this, 3));
        } catch (Exception unused) {
        }
        try {
            Method[] declaredMethods2 = AbstractC6314.m11833(AbstractC3056.m6668(-3540617039614070451L)).getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods2.getClass();
            int length2 = declaredMethods2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                Method method3 = declaredMethods2[i2];
                if (Modifier.isPublic(method3.getModifiers()) && AbstractC4394.m8917(method3.getReturnType(), Void.TYPE) && method3.getParameterTypes().length == 1 && method3.getParameterTypes()[0].getName().equals(AbstractC3056.m6668(-3540463653447028403L))) {
                    method2 = method3;
                    break;
                }
                i2++;
            }
            if (method2 != null) {
                XposedBridge.hookMethod(method2, new C5912(this, 1));
            }
        } catch (Exception unused2) {
        }
        try {
            XposedHelpers.findAndHookMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540617361736617651L)), AbstractC3056.m6668(-3540617159873154739L), new Object[]{String.class, byte[].class, new C5912(this, 0)});
        } catch (Exception unused3) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540618727536217779L);
    }
}
