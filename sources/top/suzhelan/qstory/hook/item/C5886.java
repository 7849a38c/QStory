package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p253.AbstractC8186;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世楪哲苏兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5886 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            if (AbstractC6336.f17459 < 5282) {
                return;
            }
            m11240(classLoader);
            m11239(classLoader);
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540622751920574131L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m11239(ClassLoader classLoader) {
        Iterator it = AbstractC8186.m13658(AbstractC3056.m6668(-3540621102653132467L), AbstractC3056.m6668(-3540621368941104819L)).iterator();
        while (it.hasNext()) {
            try {
                Class<?> clsLoadClass = classLoader.loadClass((String) it.next());
                Class<?> clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540613457611345587L));
                Method[] declaredMethods = clsLoadClass.getDeclaredMethods();
                AbstractC3056.m6668(-3540661110273494707L);
                declaredMethods.getClass();
                for (Method method : declaredMethods) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    parameterTypes.getClass();
                    if (parameterTypes.length != 0 && AbstractC4394.m8917(parameterTypes[0], clsLoadClass2)) {
                        XposedBridge.hookMethod(method, new C5887(this, 1));
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11240(ClassLoader classLoader) {
        Iterator it = AbstractC8186.m13658(AbstractC3056.m6668(-3540610979415215795L), AbstractC3056.m6668(-3540622687496064691L), AbstractC3056.m6668(-3540622983848808115L)).iterator();
        while (it.hasNext()) {
            try {
                Class<?> clsLoadClass = classLoader.loadClass((String) it.next());
                Class<?> clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540613457611345587L));
                Method[] declaredMethods = clsLoadClass.getDeclaredMethods();
                AbstractC3056.m6668(-3540661110273494707L);
                declaredMethods.getClass();
                for (Method method : declaredMethods) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    parameterTypes.getClass();
                    if (parameterTypes.length != 0 && AbstractC4394.m8917(parameterTypes[0], clsLoadClass2)) {
                        XposedBridge.hookMethod(method, new C5887(this, 0));
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
