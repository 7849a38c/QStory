package lin.xposed.hook.util.qq;

import android.content.Context;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import p007.AbstractC6133;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p392.AbstractC9118;
import p392.C9114;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQEnvTool {
    public static boolean checkQQ(String str) {
        if (str == null || str.length() < 5 || str.length() > 12 || str.charAt(0) == '0') {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static int findResId(String str) {
        return AbstractC6336.f17458.getResources().getIdentifier(str, AbstractC3056.m6668(-3540469077990723251L), AbstractC6336.f17463);
    }

    public static Context getAppInterfaceContext() {
        Object objWaitAppInterface = waitAppInterface();
        C9122 c9122M14679 = C9122.m14679(objWaitAppInterface);
        c9122M14679.f25499 = AbstractC3056.m6668(-3540454771454660275L);
        return (Context) c9122M14679.m14680(objWaitAppInterface, new Object[0]);
    }

    public static Object getAppRuntime() {
        try {
            return AbstractC6310.m11814(AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540504412686667443L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540504412686667443L)), AbstractC3056.m6668(-3540450339048410803L), new Class[0]).invoke(null, null), AbstractC3056.m6668(-3540450257444032179L), AbstractC6314.m11833(AbstractC3056.m6668(-3540509845820296883L)), new Class[0], new Object[0]);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    public static String getCurrentAccountNickName() {
        try {
            Object appRuntime = getAppRuntime();
            if (appRuntime == null) {
                return null;
            }
            HashMap map = AbstractC6310.f17405;
            return (String) AbstractC6310.m11810(appRuntime.getClass(), String.class, AbstractC3056.m6668(-3540454900303679155L), new Class[0]).invoke(appRuntime, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getCurrentUin() {
        try {
            Object appRuntime = getAppRuntime();
            if (appRuntime == null) {
                return null;
            }
            HashMap map = AbstractC6310.f17405;
            return (String) AbstractC6310.m11810(appRuntime.getClass(), String.class, AbstractC3056.m6668(-3540453440014798515L), new Class[0]).invoke(appRuntime, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static long getGTK(String str) {
        int length = str.length();
        int iCharAt = 5381;
        for (int i = 0; i < length; i++) {
            iCharAt += str.charAt(i) + (iCharAt << 5);
        }
        return Integer.MAX_VALUE & iCharAt;
    }

    public static long getLongAccountUin() {
        try {
            Object appRuntime = getAppRuntime();
            if (appRuntime == null) {
                return 0L;
            }
            String strM6668 = AbstractC3056.m6668(-3540454530936491699L);
            HashMap map = AbstractC6310.f17405;
            return ((Long) AbstractC6310.m11810(appRuntime.getClass(), Long.TYPE, strM6668, new Class[0]).invoke(appRuntime, null)).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Object getManager(int i) {
        try {
            Object appRuntime = getAppRuntime();
            if (appRuntime == null) {
                return null;
            }
            String strM6668 = AbstractC3056.m6668(-3540453306870812339L);
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540454436447211187L));
            Class[] clsArr = {Integer.TYPE};
            Object[] objArr = {Integer.valueOf(i)};
            HashMap map = AbstractC6310.f17405;
            return AbstractC6310.m11810(appRuntime.getClass(), clsM11833, strM6668, clsArr).invoke(appRuntime, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getPSkey(String str) {
        try {
            return (String) AbstractC6310.m11814(getManager(2), AbstractC3056.m6668(-3540429040305589939L), String.class, new Class[]{String.class, String.class}, getCurrentUin(), str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object getQRouteApi(Class<?> cls) {
        String strM6668 = AbstractC3056.m6668(-3540454148684402355L);
        HashMap map = AbstractC6310.f17405;
        try {
            return AbstractC6310.m11816(AbstractC6314.m11833(strM6668), AbstractC3056.m6668(-3540454548116360883L), new Class[]{Class.class}).invoke(null, cls);
        } catch (IllegalAccessException e) {
            C5880.m11235(e);
            return null;
        } catch (InvocationTargetException e2) {
            C5880.m11235(e2);
            return null;
        }
    }

    public static String getRealSkey() {
        try {
            return (String) AbstractC6310.m11814(getManager(2), AbstractC3056.m6668(-3540428576449121971L), String.class, new Class[]{String.class}, getCurrentUin());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object getRunningService(Class<?> cls, String str) {
        try {
            return AbstractC6310.m11812(getAppRuntime(), AbstractC3056.m6668(-3540454286123355827L), new Class[]{Class.class, String.class}, cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object getRuntimeService(Class<?> cls, String str) {
        try {
            return AbstractC6310.m11812(peekAppRuntimeOrNull(), AbstractC3056.m6668(-3540454286123355827L), new Class[]{Class.class, String.class}, cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getUidFromUin(String str) {
        return (String) XposedHelpers.callMethod(AbstractC6133.m11554(-3540466187477733043L), AbstractC3056.m6668(-3540454191634075315L), new Object[]{str});
    }

    public static String getUinFromUid(String str) {
        return (String) XposedHelpers.callMethod(AbstractC6133.m11554(-3540466187477733043L), AbstractC3056.m6668(-3540466466650607283L), new Object[]{str});
    }

    public static Object peekAppRuntimeOrNull() {
        try {
            String strM6668 = AbstractC3056.m6668(-3540468330666413747L);
            int i = C9114.f25483;
            C9114 c9114M14646 = C9114.m14646(AbstractC9118.m14655(strM6668));
            c9114M14646.f25485 = AbstractC3056.m6668(-3540477457471917747L);
            Object objM14649 = c9114M14646.m14649(null);
            C9122 c9122M14679 = C9122.m14679(objM14649);
            c9122M14679.f25499 = AbstractC3056.m6668(-3540454835879169715L);
            return c9122M14679.m14680(objM14649, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object waitAppInterface() {
        for (int i = 0; i < 10; i++) {
            Object objPeekAppRuntimeOrNull = peekAppRuntimeOrNull();
            if (objPeekAppRuntimeOrNull != null) {
                return objPeekAppRuntimeOrNull;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        return null;
    }
}
