package top.suzhelan.qstory.hook.item;

import android.widget.TextView;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.text.AbstractC5143;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p053.AbstractC6557;
import p253.AbstractC8186;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪兰世哲苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5907 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            int i = AbstractC6336.f17459;
            boolean zM12012 = AbstractC6557.m12012();
            if (i >= 5626) {
                try {
                    Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540614595777679027L));
                    XposedBridge.hookAllConstructors(clsLoadClass, new C5908(this, 0, clsLoadClass));
                    return;
                } catch (ClassNotFoundException unused) {
                    m11245(classLoader);
                    return;
                }
            }
            if (!zM12012) {
                m11245(classLoader);
                return;
            }
            try {
                Class<?> clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540614595777679027L));
                try {
                    XposedBridge.hookMethod(clsLoadClass2.getDeclaredMethod(AbstractC3056.m6668(-3540614359554477747L), null), new C5916(this, 2));
                } catch (NoSuchMethodException unused2) {
                }
                XposedBridge.hookMethod(clsLoadClass2.getDeclaredMethod(AbstractC3056.m6668(-3540614883540487859L), null), new C5916(this, 3));
            } catch (ClassNotFoundException unused3) {
                m11245(classLoader);
            }
        } catch (NoSuchMethodException | Exception unused4) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507560897695411L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11245(ClassLoader classLoader) {
        try {
            XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3540614793346174643L)).getDeclaredMethod(AbstractC3056.m6668(-3540615093993885363L), TextView.class), new C5916(this, 0));
        } catch (Exception unused) {
        }
        try {
            Iterator it = AbstractC8186.m13658(AbstractC3056.m6668(-3540615012389506739L), AbstractC3056.m6668(-3540615325922119347L)).iterator();
            while (it.hasNext()) {
                try {
                    Method[] declaredMethods = classLoader.loadClass((String) it.next()).getDeclaredMethods();
                    declaredMethods.getClass();
                    int length = declaredMethods.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Method method = declaredMethods[i];
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            if (parameterTypes.length == 2) {
                                Class<?> cls = parameterTypes[0];
                                Class<?> cls2 = parameterTypes[1];
                                String name = cls.getName();
                                AbstractC3056.m6668(-3540617894312562355L);
                                if (AbstractC5143.m10171(name, AbstractC3056.m6668(-3540617838477987507L), false)) {
                                    String name2 = cls2.getName();
                                    AbstractC3056.m6668(-3540617894312562355L);
                                    if (AbstractC5143.m10171(name2, AbstractC3056.m6668(-3540617791233347251L), false)) {
                                        XposedBridge.hookMethod(method, new C5916(this, 1));
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i++;
                        }
                    }
                } catch (ClassNotFoundException unused2) {
                }
            }
        } catch (Exception unused3) {
        }
    }
}
