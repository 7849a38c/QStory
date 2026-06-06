package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世楪苏哲兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5888 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class cls = Void.TYPE;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method method = null;
        try {
            XposedBridge.hookMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540619749738434227L)).getDeclaredMethod(AbstractC3056.m6668(-3540622292359073459L), null), new C5906(12));
        } catch (Exception unused) {
        }
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540622275179204275L));
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540622086200643251L));
            Method[] declaredMethods = clsM11833.getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Method method2 = declaredMethods[i];
                if (AbstractC4394.m8917(method2.getReturnType(), cls) && method2.getParameterCount() == 2 && AbstractC4394.m8917(method2.getParameterTypes()[0], String.class) && AbstractC4394.m8917(method2.getParameterTypes()[1], clsM118332)) {
                    method = method2;
                    break;
                }
                i++;
            }
            if (method != null) {
                XposedBridge.hookMethod(method, new C5906(13));
            }
        } catch (Exception unused2) {
        }
        try {
            Method[] declaredMethods2 = AbstractC6314.m11833(AbstractC3056.m6668(-3540622464157765299L)).getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods2.getClass();
            ArrayList arrayList = new ArrayList();
            for (Method method3 : declaredMethods2) {
                String name = method3.getName();
                AbstractC3056.m6668(-3540617894312562355L);
                name.getClass();
                if (AbstractC5138.m10125(name, AbstractC3056.m6668(-3540622764805476019L), false) && AbstractC4394.m8917(method3.getReturnType(), cls)) {
                    arrayList.add(method3);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                XposedBridge.hookMethod((Method) it.next(), new C5906(14));
            }
        } catch (Exception unused3) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507560897695411L);
    }
}
