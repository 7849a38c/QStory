package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import org.xmlpull.v1.XmlPullParser;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p053.AbstractC6557;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪兰哲苏世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5910 extends AbstractC6289 {
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11250(Class cls) {
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (AbstractC4394.m8917(method.getReturnType(), ArrayList.class) && method.getParameterTypes().length == 1 && AbstractC4394.m8917(method.getParameterTypes()[0], XmlPullParser.class)) {
                    return method;
                }
            }
        } catch (Exception unused) {
        }
        try {
            return cls.getDeclaredMethod(AbstractC3056.m6668(-3540619414730985139L), XmlPullParser.class);
        } catch (NoSuchMethodException unused2) {
            Iterator it = AbstractC8186.m13658(AbstractC3056.m6668(-3540619358896410291L), AbstractC3056.m6668(-3540619311651770035L), AbstractC3056.m6668(-3540619775508238003L)).iterator();
            while (it.hasNext()) {
                try {
                    return cls.getDeclaredMethod((String) it.next(), XmlPullParser.class);
                } catch (NoSuchMethodException unused3) {
                }
            }
            return null;
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            int i = AbstractC6336.f17459;
            Class<?> clsLoadClass = classLoader.loadClass(i >= 6458 ? AbstractC3056.m6668(-3540620896494702259L) : i >= 5626 ? AbstractC3056.m6668(-3540620698926206643L) : AbstractC6557.m12012() ? AbstractC3056.m6668(-3540618886450007731L) : AbstractC3056.m6668(-3540619139853078195L));
            clsLoadClass.getClass();
            Method methodM11250 = m11250(clsLoadClass);
            if (methodM11250 != null) {
                XposedBridge.hookMethod(methodM11250, new C5811(this, 3));
            }
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540620436933201587L);
    }
}
