package lin.xposed.hook.util.qq;

import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import p010.AbstractC6154;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class Hook_cookie {
    public static long getBkn(String str) {
        int length = str.length();
        int iCharAt = 5381;
        for (int i = 0; i < length; i++) {
            iCharAt += str.charAt(i) + (iCharAt << 5);
        }
        return Integer.MAX_VALUE & iCharAt;
    }

    public static String getG_TK(String str) {
        String pskey = getPskey(str);
        int iCharAt = 5381;
        for (int i = 0; i < pskey.length(); i++) {
            iCharAt += pskey.charAt(i) + (iCharAt << 5);
        }
        return String.valueOf(Integer.MAX_VALUE & iCharAt);
    }

    public static long getMyKey() {
        String binaryString = Long.toBinaryString(Long.parseLong(String.valueOf(XposedHelpers.callMethod(getRuntime(), AbstractC3056.m6668(-3540453440014798515L), new Object[0]))) * 2);
        String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
        for (int i = 0; i < binaryString.length(); i++) {
            char cCharAt = binaryString.charAt(i);
            StringBuilder sbM149 = AbstractC0053.m149(strM6668);
            sbM149.append((i != 0 && i % 2 == 0) ? AbstractC3056.m6668(cCharAt % 2 == 0 ? -3540463271194939059L : -3540499731172314803L) : Character.valueOf(cCharAt));
            strM6668 = sbM149.toString();
        }
        return Long.parseLong(strM6668, 2);
    }

    public static String getMyuin() {
        try {
            return (String) XposedHelpers.callMethod(getRuntime(), AbstractC3056.m6668(-3540453440014798515L), new Object[0]);
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540453349820485299L), String.valueOf(e));
            return null;
        }
    }

    public static String getMyuinO2() {
        String myuin = getMyuin();
        while (myuin.length() < 10) {
            myuin = AbstractC3056.m6668(-3540499731172314803L).concat(myuin);
        }
        return AbstractC3056.m6668(-3540450012630896307L).concat(myuin);
    }

    public static String getName(String str) {
        try {
            return (String) XposedHelpers.callMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540453246741270195L)).newInstance(), AbstractC3056.m6668(-3540453031992905395L), new Class[]{String.class}, new Object[]{str});
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540453487259438771L), String.valueOf(e));
            return str;
        }
    }

    public static String getPskey(String str) {
        try {
            Object runningService = QQEnvTool.getRunningService(AbstractC6314.m11833(AbstractC3056.m6668(-3540453654763163315L)), AbstractC3056.m6668(-3540451812222193331L));
            if (runningService == null) {
                return null;
            }
            C6312 c6312M11821 = C6312.m11821(runningService.getClass());
            String strM6668 = AbstractC3056.m6668(-3540429040305589939L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String[].class, Object.class};
            c1245.f3616 = Void.TYPE;
            Method methodM11822 = c6312M11821.m11822();
            CompletableFuture completableFuture = new CompletableFuture();
            methodM11822.invoke(runningService, new String[]{str}, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{methodM11822.getParameterTypes()[1]}, new C5558(completableFuture, 0)));
            return (String) ((Map) completableFuture.get(5L, TimeUnit.SECONDS)).get(str);
        } catch (Exception e) {
            AbstractC6154.m11573(e, AbstractC3056.m6668(-3540451795042324147L));
            return null;
        }
    }

    public static String getPt4Token(String str) {
        return (String) XposedHelpers.callMethod(getTicketManager(2), AbstractC3056.m6668(-3540451717732912819L), new Class[]{String.class, String.class}, new Object[]{getMyuin(), str});
    }

    public static Object getQQAppInterface() {
        try {
            return XposedHelpers.callStaticMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540452890258984627L)), AbstractC3056.m6668(-3540525526745894579L), new Object[0]);
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540452787179769523L), String.valueOf(e));
            return null;
        }
    }

    public static Object getRuntime() {
        try {
            return XposedHelpers.callMethod(XposedHelpers.callStaticMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540504412686667443L)), AbstractC3056.m6668(-3540450339048410803L), new Object[0]), AbstractC3056.m6668(-3540450257444032179L), new Object[0]);
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540452958978461363L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return null;
        }
    }

    public static String getSkey() {
        try {
            return (String) XposedHelpers.callMethod(getTicketManager(2), AbstractC3056.m6668(-3540429074665328307L), new Class[]{String.class}, new Object[]{getMyuin()});
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540453693417868979L), String.valueOf(e));
            return null;
        }
    }

    public static String getStweb() {
        try {
            return (String) XposedHelpers.callMethod(getTicketManager(2), AbstractC3056.m6668(-3540453809381985971L), new Class[]{String.class}, new Object[]{getMyuin()});
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540453770727280307L), String.valueOf(e));
            return null;
        }
    }

    public static Object getTicketManager(int i) {
        return XposedHelpers.callMethod(getRuntime(), AbstractC3056.m6668(-3540453306870812339L), new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getPskey$0(CompletableFuture completableFuture, Object obj, Method method, Object[] objArr) {
        if (method.getParameterTypes()[0] == Map.class) {
            completableFuture.complete((Map) objArr[0]);
            return null;
        }
        AbstractC6154.m11573(objArr[0], AbstractC3056.m6668(-3540451666193305267L));
        return null;
    }
}
