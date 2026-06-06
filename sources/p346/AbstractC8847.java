package p346;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p007.AbstractC6133;
import p010.RunnableC6152;
import p251.SharedPreferencesC8171;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8847 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9111 f24956 = new C9111(AbstractC3056.m6668(-3540417667232190131L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ScheduledExecutorService f24955 = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final HashMap f24954 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m14485(String str, ArrayList arrayList) {
        String strM11557 = AbstractC6133.m11557(-3540417761721470643L, new StringBuilder(), str);
        C9111 c9111 = f24956;
        c9111.m14638(arrayList, strM11557);
        c9111.m14638(Long.valueOf(System.currentTimeMillis()), strM11557.concat(AbstractC3056.m6668(-3540417710181863091L)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m14486(String str) {
        HashMap map = f24954;
        if (((ScheduledFuture) map.get(str)) != null) {
            return;
        }
        map.put(str, f24955.scheduleWithFixedDelay(new RunnableC6152(str, 2), 5L, 30L, TimeUnit.MINUTES));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m14487(String str) {
        String strM11557 = AbstractC6133.m11557(-3540417761721470643L, new StringBuilder(), str);
        String strConcat = strM11557.concat(AbstractC3056.m6668(-3540417710181863091L));
        C9111 c9111 = f24956;
        c9111.getClass();
        SharedPreferencesC8171 sharedPreferencesC8171 = c9111.f25480;
        if (sharedPreferencesC8171.contains(strConcat)) {
            return System.currentTimeMillis() - sharedPreferencesC8171.getLong(strM11557.concat(AbstractC3056.m6668(-3540417710181863091L)), 0L) < 1800000;
        }
        return false;
    }
}
