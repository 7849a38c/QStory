package lin.xposed.hook.util.qq;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQServiceTool {
    public static Object getMsgServiceOfKernel() {
        Object service = getService(AbstractC6314.m11833(AbstractC3056.m6668(-3540392953990368947L)));
        C6312 c6312M11821 = C6312.m11821(service.getClass());
        c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540393319062589107L);
        return c6312M11821.m11823(service, new Object[0]);
    }

    public static Object getRuntime() {
        return XposedHelpers.callMethod(XposedHelpers.callStaticMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540504412686667443L)), AbstractC3056.m6668(-3540450339048410803L), new Object[0]), AbstractC3056.m6668(-3540450257444032179L), new Object[0]);
    }

    public static Object getService(Class<?> cls, String str) {
        Object runtime = getRuntime();
        if (runtime == null) {
            return null;
        }
        C6312 c6312M11821 = C6312.m11821(runtime.getClass());
        String strM6668 = AbstractC3056.m6668(-3540454286123355827L);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3617 = strM6668;
        c1245.f3618 = new Class[]{Class.class, String.class};
        return c6312M11821.m11823(runtime, cls, str);
    }

    public static Object getService(Class<?> cls) {
        return getService(cls, AbstractC3056.m6668(-3540498958078201523L));
    }
}
