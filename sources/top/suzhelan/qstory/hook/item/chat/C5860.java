package top.suzhelan.qstory.hook.item.chat;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4387;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p392.AbstractC9118;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5906;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪苏世兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5860 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        final Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540587305555480243L));
        if (clsM14655 == null) {
            return;
        }
        try {
            Method[] declaredMethods = clsM14655.getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                String name = method.getName();
                AbstractC3056.m6668(-3540617894312562355L);
                name.getClass();
                if (AbstractC5138.m10125(name, AbstractC3056.m6668(-3540480592798043827L), false)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    AbstractC3056.m6668(-3540611666609983155L);
                    parameterTypes.getClass();
                    if (parameterTypes.length == 0 && AbstractC4394.m8917(method.getReturnType(), String.class)) {
                        arrayList.add(method);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                XposedBridge.hookMethod((Method) it.next(), new C5906(24));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540587644857896627L));
            if (clsM146552 != null) {
                Method[] declaredMethods2 = clsM146552.getDeclaredMethods();
                AbstractC3056.m6668(-3540661110273494707L);
                declaredMethods2.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Method method2 : declaredMethods2) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    AbstractC3056.m6668(-3540611666609983155L);
                    parameterTypes2.getClass();
                    if (AbstractC4346.m8843(clsM14655, parameterTypes2)) {
                        arrayList2.add(method2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    XposedBridge.hookMethod((Method) it2.next(), new C5861(clsM14655, 0));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540447250966924979L));
            final Class clsM146554 = AbstractC9118.m14655(AbstractC3056.m6668(-3540587644857896627L));
            if (clsM146553 == null || clsM146554 == null) {
                return;
            }
            C9122 c9122M14677 = C9122.m14677(clsM146553);
            c9122M14677.f25499 = AbstractC3056.m6668(-3540587421519597235L);
            c9122M14677.f25501 = List.class;
            Member memberM14683 = c9122M14677.m14683();
            AbstractC3056.m6668(-3540660693661666995L);
            memberM14683.getClass();
            m11797((Method) memberM14683, new InterfaceC6290() { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世兰哲苏
                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    Field field;
                    Class cls = clsM14655;
                    Object result = methodHookParam.getResult();
                    List list = AbstractC4387.m8903(result) ? (List) result : null;
                    if (list == null) {
                        return;
                    }
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (next != null && next.getClass().equals(clsM146554)) {
                            try {
                                Field[] declaredFields = next.getClass().getDeclaredFields();
                                AbstractC3056.m6668(-3540638097838722739L);
                                declaredFields.getClass();
                                int length = declaredFields.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        field = null;
                                        break;
                                    }
                                    field = declaredFields[i];
                                    if (AbstractC4394.m8917(field.getType(), cls)) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                                if (field != null) {
                                    field.setAccessible(true);
                                    if (field.get(next) != null) {
                                        it3.remove();
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            });
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
