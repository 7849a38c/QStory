package lin.xposed.hook.util.qq;

import android.content.Context;
import android.os.Handler;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.javaplugin.bean.GroupBanInfo;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQNTTroopTool {
    private static Object getGroupGagInfo(String str, String str2) {
        Object runtimeService = getRuntimeService(AbstractC6314.m11833(AbstractC3056.m6668(-3540459251105550003L)));
        C6312 c6312M11821 = C6312.m11821(runtimeService.getClass());
        String strM6668 = AbstractC3056.m6668(-3540461716416777907L);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3617 = strM6668;
        c1245.f3618 = new Class[]{String.class, String.class};
        return c6312M11821.m11823(runtimeService, str, str2);
    }

    private static Object getGroupInfo(String str) {
        Object runtimeService = getRuntimeService(AbstractC6314.m11833(AbstractC3056.m6668(-3540459251105550003L)));
        C6312 c6312M11821 = C6312.m11821(runtimeService.getClass());
        String strM6668 = AbstractC3056.m6668(-3540461772251352755L);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3617 = strM6668;
        c1245.f3618 = new Class[]{String.class};
        return c6312M11821.m11823(runtimeService, str);
    }

    private static List<Object> getGroupListBy9_0_65() {
        return (ArrayList) XposedHelpers.callMethod(AbstractC6133.m11554(-3540461651992268467L), AbstractC3056.m6668(-3540462025654423219L), new Object[0]);
    }

    private static List<Object> getGroupListByOld() {
        return (ArrayList) XposedHelpers.callMethod(getRuntimeService(AbstractC6314.m11833(AbstractC3056.m6668(-3540459251105550003L))), AbstractC3056.m6668(-3540461905395338931L), new Object[0]);
    }

    public static String getGroupName(String str) {
        try {
            Object objInvoke = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540454148684402355L), AbstractC6314.f17409).getDeclaredMethod(AbstractC3056.m6668(-3540454548116360883L), Class.class).invoke(null, XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540392683407429299L), AbstractC6314.f17409));
            return String.valueOf(objInvoke.getClass().getDeclaredMethod(AbstractC3056.m6668(-3540393009824943795L), XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540393447911607987L), AbstractC6314.f17409), String.class, Boolean.TYPE).invoke(objInvoke, Hook_cookie.getRuntime(), str, Boolean.TRUE));
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540437647420051123L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return str;
        }
    }

    public static Object getMemberInfo(String str, String str2) {
        int i = 1;
        try {
            CompletableFuture completableFuture = new CompletableFuture();
            Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540462562525335219L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540394139401342643L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3616 = Void.TYPE;
            c6312M11821.f17407.f3618 = new Class[]{String.class, String.class, Boolean.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540394032027160243L)), String.class, Object.class};
            Method methodM11822 = c6312M11821.m11822();
            Class<?>[] parameterTypes = methodM11822.getParameterTypes();
            methodM11822.invoke(qRouteApi, str, str2, Boolean.TRUE, null, AbstractC3056.m6668(-3540394452933955251L), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new C5557(completableFuture, qRouteApi, i)));
            return completableFuture.get(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
            return null;
        }
    }

    public static String getMemberName(String str, String str2) {
        if (AbstractC6336.f17459 > 5844) {
            try {
                return (String) AbstractC6310.m11813(String.class, AbstractC3056.m6668(-3540394349854740147L), AbstractC6313.m11826(null, AbstractC3056.m6668(-3540460505236000435L), getMemberInfo(str, str2)));
            } catch (Exception e) {
                String strM6668 = AbstractC3056.m6668(-3540437647420051123L);
                String str3 = AbstractC6154.f16778;
                AbstractC6154.m11574(strM6668, e.toString(), e, true);
            }
        }
        try {
            Object runtimeService = getRuntimeService(XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540394298315132595L), AbstractC6314.f17409));
            return String.valueOf(runtimeService.getClass().getDeclaredMethod(AbstractC3056.m6668(-3540392395644620467L), String.class, String.class).invoke(runtimeService, str, str2));
        } catch (Exception e2) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e2.toString(), e2, true);
            return str2;
        }
    }

    public static List<GroupBanInfo> getProhibitList(String str) {
        long j;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i = AbstractC6336.f17459;
        Class cls = Boolean.TYPE;
        if (i > 5844) {
            try {
                CompletableFuture completableFuture = new CompletableFuture();
                Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540462562525335219L)));
                if (qRouteApi != null) {
                    C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
                    c6312M11821.f17407.f3618 = new Class[]{String.class, Object.class, cls, String.class, Object.class};
                    String strM6668 = AbstractC3056.m6668(-3540460668444757683L);
                    C1245 c1245 = c6312M11821.f17407;
                    c1245.f3617 = strM6668;
                    c1245.f3616 = Void.TYPE;
                    Method methodM11822 = c6312M11821.m11822();
                    Class<?>[] parameterTypes = methodM11822.getParameterTypes();
                    Class<?> cls2 = parameterTypes[parameterTypes.length - 1];
                    j = -3540437647420051123L;
                    try {
                        methodM11822.invoke(qRouteApi, str, null, Boolean.TRUE, AbstractC3056.m6668(-3540498958078201523L), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{cls2}, new C5557(completableFuture, qRouteApi, 0)));
                    } catch (Exception e) {
                        e = e;
                        String strM66682 = AbstractC3056.m6668(j);
                        String str2 = AbstractC6154.f16778;
                        AbstractC6154.m11574(strM66682, e.toString(), e, true);
                    }
                } else {
                    j = -3540437647420051123L;
                }
                arrayList = (ArrayList) completableFuture.get(5L, TimeUnit.SECONDS);
                arrayList2 = arrayList;
            } catch (Exception e2) {
                e = e2;
                j = -3540437647420051123L;
            }
        } else {
            j = -3540437647420051123L;
            try {
                arrayList = (ArrayList) AbstractC6310.m11814(QQEnvTool.getManager(((Integer) AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540458941867904691L)), Integer.TYPE, AbstractC3056.m6668(-3540460565365542579L))).intValue()), null, ArrayList.class, new Class[]{String.class, cls}, str, Boolean.TRUE);
                arrayList2 = arrayList;
            } catch (Exception e3) {
                String strM66683 = AbstractC3056.m6668(-3540437647420051123L);
                String str3 = AbstractC6154.f16778;
                AbstractC6154.m11574(strM66683, e3.toString(), e3, true);
            }
        }
        try {
            for (Object obj : arrayList2) {
                Object objM11831 = AbstractC6313.m11831(obj, AbstractC3056.m6668(-3540460505236000435L));
                GroupBanInfo groupBanInfo = new GroupBanInfo();
                groupBanInfo.UserUin = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540525234688118451L), objM11831);
                groupBanInfo.UserName = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540460449401425587L), objM11831);
                groupBanInfo.Endtime = ((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540460969092468403L), obj)).longValue() * 1000;
                arrayList3.add(groupBanInfo);
            }
            Collections.sort(arrayList3, new Comparator<GroupBanInfo>() { // from class: lin.xposed.hook.util.qq.QQNTTroopTool.1
                @Override // java.util.Comparator
                public int compare(GroupBanInfo groupBanInfo2, GroupBanInfo groupBanInfo3) {
                    return Long.compare(Long.parseLong(groupBanInfo2.UserUin), Long.parseLong(groupBanInfo3.UserUin));
                }
            });
        } catch (Exception e4) {
            String strM66684 = AbstractC3056.m6668(j);
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66684, e4.toString(), e4, true);
        }
        return arrayList3;
    }

    private static Object getRuntimeService(Class<?> cls) {
        try {
            return QQServiceTool.getService(cls);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    public static int getTROOP_GAG_MANAGER() {
        return ((Integer) XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540458941867904691L), AbstractC6314.f17409).getDeclaredField(AbstractC3056.m6668(-3540460565365542579L)).get(null)).intValue();
    }

    private static int getTROOP_MANAGER() {
        return ((Integer) XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540458941867904691L), AbstractC6314.f17409).getDeclaredField(AbstractC3056.m6668(-3540459294055222963L)).get(null)).intValue();
    }

    private static Object getTroopManager(int i) {
        return Hook_cookie.getTicketManager(i);
    }

    public static void groupClockIn(String str, String str2) {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540393843048599219L));
            AbstractC6310.m11814(AbstractC6084.m11389(new Object[]{Hook_cookie.getRuntime()}, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540393447911607987L))}, clsM11833), null, Void.TYPE, new Class[]{String.class, String.class}, str, str2);
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540437647420051123L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    public static boolean isShutUp(String str) {
        Object groupInfo = getGroupInfo(str);
        return ((Long) AbstractC6313.m11831(groupInfo, AbstractC3056.m6668(-3540461153776062131L))).longValue() == 0 && ((Long) AbstractC6313.m11827(groupInfo.getClass(), AbstractC3056.m6668(-3540461106531421875L)).get(groupInfo)).longValue() == 0;
    }

    public static void kickMember(String str, String str2, boolean z) {
        try {
            int i = AbstractC6336.f17459;
            Class cls = Boolean.TYPE;
            if (i < 6722) {
                Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540461329869721267L));
                Object objM11389 = AbstractC6084.m11389(new Object[]{Hook_cookie.getRuntime()}, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540393447911607987L))}, clsM11833);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(Long.parseLong(str2)));
                AbstractC6310.m11814(objM11389, null, Void.TYPE, new Class[]{Long.TYPE, List.class, cls, cls}, Long.valueOf(Long.parseLong(str)), arrayList, Boolean.valueOf(z), Boolean.FALSE);
                return;
            }
            final Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540460896078024371L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540461389999263411L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{Object.class, Object.class, String.class, Object.class};
            Method methodM11822 = c6312M11821.m11822();
            Class<?>[] parameterTypes = methodM11822.getParameterTypes();
            Object objNewInstance = parameterTypes[0].newInstance();
            HashMap map = AbstractC6313.f17408;
            AbstractC6313.m11828(objNewInstance.getClass(), String.class).set(objNewInstance, str);
            AbstractC6313.m11828(objNewInstance.getClass(), cls).set(objNewInstance, Boolean.valueOf(z));
            C6312 c6312M118212 = C6312.m11821(objNewInstance.getClass());
            c6312M118212.f17407.f3618 = new Class[]{String.class};
            c6312M118212.m11823(objNewInstance, str2);
            methodM11822.invoke(qRouteApi, objNewInstance, null, AbstractC3056.m6668(-3540498958078201523L), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQNTTroopTool.5
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (method.getReturnType() == Void.TYPE && method.getParameterTypes().length == 3) {
                        return null;
                    }
                    return method.invoke(qRouteApi, objArr);
                }
            }));
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getMemberInfo$1(CompletableFuture completableFuture, Object obj, Object obj2, Method method, Object[] objArr) {
        if (method.getReturnType() != Void.TYPE || method.getParameterTypes().length != 1) {
            return method.invoke(obj, objArr);
        }
        completableFuture.complete(objArr[0]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getProhibitList$0(CompletableFuture completableFuture, Object obj, Object obj2, Method method, Object[] objArr) {
        if (method.getReturnType() != Void.TYPE || method.getParameterTypes().length != 2) {
            return method.invoke(obj, objArr);
        }
        for (Object obj3 : objArr) {
            if (obj3 instanceof List) {
                completableFuture.complete((ArrayList) ((List) obj3));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$setGroupMemberTitle$2(Object obj, Method method, Object[] objArr) {
        return null;
    }

    public static void setGroupMemberTitle(String str, String str2, String str3) {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540392314040241843L));
            Class cls = Void.TYPE;
            Class[] clsArr = {AbstractC6314.m11833(AbstractC3056.m6668(-3540512491520151219L)), String.class, String.class, String.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))};
            AbstractC6310.m11810(clsM11833, cls, null, clsArr).invoke(null, Hook_cookie.getRuntime(), str, str2, str3, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540478269220736691L), AbstractC6314.f17409)}, new C5556(0)));
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540437647420051123L);
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    public static void shutUp(String str, String str2, long j) {
        try {
            if (AbstractC6336.f17459 < 6722) {
                AbstractC6310.m11814(getTroopManager(getTROOP_GAG_MANAGER()), null, Boolean.TYPE, new Class[]{String.class, String.class, Long.TYPE}, str, str2, Long.valueOf(j));
                return;
            }
            final Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540460896078024371L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540461222495538867L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String.class, String.class, Long.TYPE, Object.class, String.class, Object.class};
            c1245.f3616 = Void.TYPE;
            Method methodM11822 = c6312M11821.m11822();
            Class<?>[] parameterTypes = methodM11822.getParameterTypes();
            methodM11822.invoke(qRouteApi, str, QQEnvTool.getUidFromUin(str2), Long.valueOf(j), null, AbstractC3056.m6668(-3540498958078201523L), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQNTTroopTool.2
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (method.getName().equals(AbstractC3056.m6668(-3540458980522610355L))) {
                        return null;
                    }
                    return method.invoke(qRouteApi, objArr);
                }
            }));
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }

    public static void shutUpAll(String str, boolean z) {
        try {
            int i = AbstractC6336.f17459;
            Class cls = Void.TYPE;
            Class cls2 = Long.TYPE;
            if (i < 6722) {
                AbstractC6310.m11814(XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540493804117446323L), new Class[]{String.class}, new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540461484488543923L))}), null, cls, new Class[]{String.class, cls2}, str, Long.valueOf(z ? 268435455 : 0));
                return;
            }
            final Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540458748594376371L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540461012042141363L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String.class, cls2, Object.class, Object.class};
            c1245.f3616 = cls;
            Method methodM11822 = c6312M11821.m11822();
            Class<?>[] parameterTypes = methodM11822.getParameterTypes();
            methodM11822.invoke(qRouteApi, str, Long.valueOf(z ? 268435455 : 0), null, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQNTTroopTool.3
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (method.getName().equals(AbstractC3056.m6668(-3540458980522610355L))) {
                        return null;
                    }
                    return method.invoke(qRouteApi, objArr);
                }
            }));
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }

    public static void updateGetMemberList(String str) {
        try {
            Class clsFindClassIfExists = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540462326302133939L), AbstractC6314.f17409);
            clsFindClassIfExists.getDeclaredMethod(AbstractC3056.m6668(-3540517460797312691L), Boolean.TYPE).invoke(clsFindClassIfExists.getConstructor(XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540512491520151219L), AbstractC6314.f17409), Context.class, String.class, Handler.class).newInstance(Hook_cookie.getRuntime(), AbstractC6336.f17458, str, null), Boolean.TRUE);
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540437647420051123L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    public static void shutUpAll(String str, long j) {
        try {
            int i = AbstractC6336.f17459;
            Class cls = Void.TYPE;
            Class cls2 = Long.TYPE;
            if (i >= 6722) {
                final Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540458748594376371L)));
                C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
                String strM6668 = AbstractC3056.m6668(-3540461012042141363L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{String.class, cls2, Object.class, Object.class};
                c1245.f3616 = cls;
                Method methodM11822 = c6312M11821.m11822();
                Class<?>[] parameterTypes = methodM11822.getParameterTypes();
                methodM11822.invoke(qRouteApi, str, Long.valueOf(j), null, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQNTTroopTool.4
                    @Override // java.lang.reflect.InvocationHandler
                    public Object invoke(Object obj, Method method, Object[] objArr) {
                        if (method.getName().equals(AbstractC3056.m6668(-3540458980522610355L))) {
                            return null;
                        }
                        return method.invoke(qRouteApi, objArr);
                    }
                }));
                return;
            }
            AbstractC6310.m11814(XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540493804117446323L), new Class[]{String.class}, new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540461484488543923L))}), null, cls, new Class[]{String.class, cls2}, str, Long.valueOf(j));
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540437647420051123L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }
}
