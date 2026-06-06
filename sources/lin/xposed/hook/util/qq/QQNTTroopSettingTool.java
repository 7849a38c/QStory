package lin.xposed.hook.util.qq;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import p010.AbstractC6154;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQNTTroopSettingTool {
    public static void quitGroup(String str) {
        try {
            Object qRouteApi = QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540458748594376371L)));
            C6312 c6312M11821 = C6312.m11821(qRouteApi.getClass());
            String strM6668 = AbstractC3056.m6668(-3540458568205749939L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String.class, Boolean.TYPE, Object.class, String.class, Object.class};
            c1245.f3616 = Void.TYPE;
            c6312M11821.m11823(qRouteApi, str, Boolean.FALSE, null, AbstractC3056.m6668(-3540458508076207795L), null);
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540458568205749939L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }
}
