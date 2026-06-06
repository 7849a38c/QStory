package p038;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p037.C6353;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C6366 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> clsLoadClass;
        Class<?> clsLoadClass2;
        int i = AbstractC6336.f17459;
        if (i >= 5282) {
            clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540529061503979187L));
            clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540528936949927603L)).getSuperclass();
        } else if (i >= 4938) {
            clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540529061503979187L));
            clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540529327791951539L));
        } else {
            clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540529684274237107L));
            clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540529521065479859L));
        }
        while (clsLoadClass != null) {
            for (Method method : clsLoadClass.getDeclaredMethods()) {
                method.setAccessible(true);
                if (method.getReturnType() == clsLoadClass2) {
                    XposedBridge.hookMethod(method, new C6353(10));
                    return;
                }
            }
            clsLoadClass = clsLoadClass.getSuperclass();
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540532037916315315L);
    }
}
