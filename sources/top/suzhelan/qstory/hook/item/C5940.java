package top.suzhelan.qstory.hook.item;

import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏哲兰楪世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏哲兰楪世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5940 extends AbstractC6289 {
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11261(Class cls) {
        ArrayList arrayList = new ArrayList();
        Method[] declaredMethods = cls.getDeclaredMethods();
        AbstractC3056.m6668(-3540661110273494707L);
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (Modifier.isPublic(method.getModifiers())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                AbstractC3056.m6668(-3540611666609983155L);
                parameterTypes.getClass();
                if (parameterTypes.length == 0 && AbstractC4394.m8917(method.getReturnType(), Boolean.TYPE)) {
                    arrayList.add(method);
                }
            }
        }
        if (arrayList.size() > 1) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String name = ((Method) obj).getName();
                AbstractC3056.m6668(-3540617894312562355L);
                name.getClass();
                String strM4563 = AbstractC2442.m4563(name, Locale.ROOT, -3540423362358824627L);
                if (AbstractC5143.m10171(strM4563, AbstractC3056.m6668(-3540422043803864755L), false) || AbstractC5143.m10171(strM4563, AbstractC3056.m6668(-3540573626084642483L), false) || AbstractC5143.m10171(strM4563, AbstractC3056.m6668(-3540573608904773299L), false)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                return (Method) AbstractC4343.m8827(arrayList2);
            }
        }
        return (Method) AbstractC4343.m8830(arrayList);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            if (AbstractC6336.f17459 < 4852) {
                return;
            }
            Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540573368386604723L));
            clsLoadClass.getClass();
            Method methodM11261 = m11261(clsLoadClass);
            if (methodM11261 != null) {
                XposedBridge.hookMethod(methodM11261, new C5811(this, 9));
            }
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540572934594907827L);
    }
}
