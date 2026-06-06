package p346;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.util.qq.C5557;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p010.RunnableC6152;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p087.C7073;
import p087.C7131;
import p316.C8672;
import p391.C9111;
import p392.AbstractC9118;
import p392.AbstractC9121;
import p392.C9114;
import p392.C9116;
import p392.C9122;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8845 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Set f24950;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C9111 f24951;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8845 f24952;

    static {
        AbstractC3056.m6668(-3540782769517121203L);
        f24952 = new C8845();
        f24951 = new C9111(AbstractC3056.m6668(-3540781858984054451L), 0);
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        AbstractC3056.m6668(-3540781785969610419L);
        setNewSetFromMap.getClass();
        f24950 = setNewSetFromMap;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final String m14473(String str, String str2) {
        if (str != null && str2 != null) {
            C8845 c8845 = f24952;
            c8845.getClass();
            String strM14478 = m14478(str, str2);
            boolean zM8917 = AbstractC4394.m8917(new SimpleDateFormat(AbstractC3056.m6668(-3540413393739730611L), Locale.getDefault()).format(new Date()), f24951.m14639(m14480(str).concat(AbstractC3056.m6668(-3540417710181863091L)), AbstractC3056.m6668(-3540499731172314803L)));
            if (zM8917 && strM14478 != null) {
                return strM14478;
            }
            if (!zM8917) {
                if (f24950.add(str)) {
                    new Thread(new RunnableC6152(str, 3), AbstractC3056.m6668(-3540783181833981619L).concat(str)).start();
                }
                if (strM14478 != null) {
                    return strM14478;
                }
            }
            try {
                String strM14474 = m14474(m14477(str, str2));
                if (m14481(strM14474, str2)) {
                    strM14474.getClass();
                    c8845.m14482(str, str2, strM14474);
                    return strM14474;
                }
            } catch (Exception e) {
                String strM6668 = AbstractC3056.m6668(-3540782769517121203L);
                String str3 = AbstractC6154.f16778;
                AbstractC6154.m11574(strM6668, e.toString(), e, true);
            }
            String strM144782 = m14478(str, str2);
            if (strM144782 != null) {
                return strM144782;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m14474(Object obj) {
        if (obj != null) {
            Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540782941315813043L));
            clsM14655.getClass();
            Object objM14648 = C9114.m14648(clsM14655, AbstractC3056.m6668(-3540460505236000435L), obj);
            Object objM146482 = C9114.m14648(String.class, AbstractC3056.m6668(-3540783267733327539L), objM14648);
            String str = objM146482 instanceof String ? (String) objM146482 : null;
            if (str != null && str.length() != 0) {
                return str;
            }
            Object objM146483 = C9114.m14648(String.class, AbstractC3056.m6668(-3540783207603785395L), objM14648);
            String str2 = objM146483 instanceof String ? (String) objM146483 : null;
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            Object objM146484 = C9114.m14648(String.class, AbstractC3056.m6668(-3540460449401425587L), objM14648);
            String str3 = objM146484 instanceof String ? (String) objM146484 : null;
            if (str3 != null && str3.length() != 0) {
                return str3;
            }
            Object objM146485 = C9114.m14648(String.class, AbstractC3056.m6668(-3540525234688118451L), objM14648);
            if (objM146485 instanceof String) {
                return (String) objM146485;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Method m14475() {
        C9122 c9122M14677 = C9122.m14677(QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540462562525335219L))).getClass());
        c9122M14677.f25499 = AbstractC3056.m6668(-3540782842531565235L);
        c9122M14677.f25501 = Void.TYPE;
        c9122M14677.m14682(String.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540394032027160243L)), Boolean.TYPE, String.class, AbstractC9121.class);
        return (Method) c9122M14677.m14683();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01ca A[Catch: Exception -> 0x0197, TRY_LEAVE, TryCatch #2 {Exception -> 0x0197, blocks: (B:11:0x0079, B:14:0x0081, B:15:0x0090, B:17:0x009b, B:23:0x013f, B:22:0x0129, B:26:0x0199, B:27:0x01a8, B:29:0x01ae, B:31:0x01be, B:32:0x01c4, B:34:0x01ca, B:19:0x010d), top: B:42:0x0079, inners: #1 }] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList m14476(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p346.C8845.m14476(java.lang.String):java.util.ArrayList");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Object m14477(String str, String str2) {
        String str3;
        String str4;
        Exception e = null;
        int i = 1;
        while (i < 4) {
            try {
                CompletableFuture completableFuture = new CompletableFuture();
                Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540462562525335219L)));
                C9122 c9122M14677 = C9122.m14677(qRouteApi.getClass());
                c9122M14677.f25499 = AbstractC3056.m6668(-3540394139401342643L);
                c9122M14677.f25501 = Void.TYPE;
                c9122M14677.m14682(String.class, String.class, Boolean.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540394032027160243L)), String.class, AbstractC9121.class);
                Method method = (Method) c9122M14677.m14683();
                Class<?>[] parameterTypes = method.getParameterTypes();
                str3 = str;
                str4 = str2;
                try {
                    method.invoke(qRouteApi, str3, str4, Boolean.TRUE, null, AbstractC3056.m6668(-3540394452933955251L), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{parameterTypes[parameterTypes.length - 1]}, new C5557(completableFuture, qRouteApi, 3)));
                    return completableFuture.get(5L, TimeUnit.SECONDS);
                } catch (Exception e2) {
                    e = e2;
                    i++;
                    str = str3;
                    str2 = str4;
                }
            } catch (Exception e3) {
                e = e3;
                str3 = str;
                str4 = str2;
            }
        }
        if (e != null) {
            String strM6668 = AbstractC3056.m6668(-3540782769517121203L);
            String str5 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m14478(String str, String str2) {
        String str3;
        String strM14480 = m14480(str);
        C7131 c7131 = C7131.f19093;
        Map map = (Map) f24951.m14640(strM14480, C8672.m14353(new C7073(c7131, c7131, 1)));
        if (map == null || !map.containsKey(str2) || (str3 = (String) map.get(str2)) == null || str3.length() == 0) {
            return null;
        }
        return str3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final void m14479(String str, String str2) {
        AbstractC6133.m11546(-3540551717456465587L, -3540525234688118451L, str);
        str2.getClass();
        Object objWaitAppInterface = QQEnvTool.waitAppInterface();
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540393843048599219L));
        C9116 c9116 = new C9116();
        c9116.f25509 = clsM11833;
        if (c9116.f25508 == null) {
            c9116.f25508 = clsM11833.getName();
        }
        c9116.f25489 = new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540393447911607987L))};
        c9116.f25488 = 1;
        Object objM14654 = c9116.m14654(objWaitAppInterface);
        int i = AbstractC6336.f17459;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        if (i >= 13350) {
            C9122 c9122M14677 = C9122.m14677(clsM11833);
            c9122M14677.m14682(String.class, String.class, cls2, cls);
        } else if (i >= 12290) {
            C9122 c9122M146772 = C9122.m14677(clsM11833);
            c9122M146772.m14682(cls2, String.class, String.class, cls);
        } else {
            C9122 c9122M146773 = C9122.m14677(clsM11833);
            c9122M146773.m14682(String.class, String.class, cls2, cls);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static String m14480(String str) {
        return AbstractC6133.m11557(-3540783619920645811L, new StringBuilder(), str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static boolean m14481(String str, String str2) {
        return (str == null || str.length() == 0 || str.equals(str2)) ? false : true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14482(String str, String str2, String str3) {
        if (m14481(str3, str2)) {
            synchronized (this) {
                try {
                    C9111 c9111 = f24951;
                    f24952.getClass();
                    String strM14480 = m14480(str);
                    C7131 c7131 = C7131.f19093;
                    Map linkedHashMap = (Map) c9111.m14640(strM14480, C8672.m14353(new C7073(c7131, c7131, 1)));
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(str2, str3);
                    c9111.m14638(linkedHashMap, m14480(str));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
