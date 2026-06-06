package p037;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.util.qq.C5558;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p026.AbstractC6294;
import p032.AbstractC6314;
import p032.C6312;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6355 extends AbstractC6294 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final /* synthetic */ int f17482 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ExecutorService f17483 = Executors.newCachedThreadPool();

    static {
        AbstractC3056.m6668(-3540466389341195955L);
        AbstractC3056.m6668(-3540466389341195955L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static String m11912(String str) {
        if (str == null || str.isEmpty()) {
            return AbstractC3056.m6668(-3540498958078201523L);
        }
        try {
            CompletableFuture completableFuture = new CompletableFuture();
            Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540466187477733043L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540466466650607283L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            Class cls = Boolean.TYPE;
            c1245.f3618 = new Class[]{String.class, cls, cls, Object.class};
            Method methodM11822 = c6312M11821.m11822();
            methodM11822.invoke(qRouteApi, str, Boolean.FALSE, Boolean.TRUE, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{methodM11822.getParameterTypes()[3]}, new C5558(completableFuture, 1)));
            String str2 = (String) completableFuture.get(500L, TimeUnit.MILLISECONDS);
            if (m11913(str2)) {
                return str2;
            }
        } catch (Exception unused) {
        }
        return AbstractC3056.m6668(-3540498958078201523L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static boolean m11913(String str) {
        Object objM11554 = AbstractC6133.m11554(-3540466187477733043L);
        C6312 c6312M11821 = C6312.m11821(objM11554.getClass());
        String strM6668 = AbstractC3056.m6668(-3540465946959564467L);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3617 = strM6668;
        c1245.f3618 = new Class[]{String.class};
        return ((Boolean) c6312M11821.m11823(objM11554, str)).booleanValue();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        XposedHelpers.findAndHookMethod(AbstractC3056.m6668(-3540463211065396915L), classLoader, AbstractC3056.m6668(-3540463679216832179L), new Object[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540463653447028403L)), new C5811(this, 20)});
    }
}
