package p321;

import android.util.Pair;
import androidx.activity.AbstractC0053;
import androidx.compose.material.ripple.RunnableC1107;
import bsh.C2632;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import p036.AbstractC6350;
import p331.C8795;
import p336.AbstractC8801;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世兰子哲楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8719 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f24586 = new C9111(AbstractC3056.m6668(-3540412040825032371L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final ScheduledExecutorService f24587 = Executors.newSingleThreadScheduledExecutor();

    static {
        AbstractC3056.m6668(-3540413299250450099L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static boolean m14396(String str, String str2) {
        String str3 = AbstractC3056.m6668(-3540411937745817267L) + Hook_cookie.getG_TK(AbstractC3056.m6668(-3540457511643795123L));
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin());
        sbM149.append(AbstractC3056.m6668(-3540457447219285683L));
        sbM149.append(QQEnvTool.getCurrentUin());
        StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
        sbM1492.append(AbstractC3056.m6668(-3540457949730459315L));
        sbM1492.append(Hook_cookie.getSkey());
        StringBuilder sbM1493 = AbstractC0053.m149(sbM1492.toString());
        sbM1493.append(AbstractC3056.m6668(-3540457915370720947L));
        sbM1493.append(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        String string = sbM1493.toString();
        HashMap map = new HashMap();
        map.put(AbstractC3056.m6668(-3540409893341384371L), QQEnvTool.getCurrentUin());
        map.put(AbstractC3056.m6668(-3540409850391711411L), str);
        map.put(AbstractC3056.m6668(-3540410370082754227L), str2);
        map.put(AbstractC3056.m6668(-3540410357197852339L), AbstractC3056.m6668(-3540410314248179379L));
        map.put(AbstractC3056.m6668(-3540410297068310195L), AbstractC3056.m6668(-3540457275420593843L));
        map.put(AbstractC3056.m6668(-3540410275593473715L), AbstractC3056.m6668(-3540410228348833459L));
        return InterfaceC2915.m6316(AbstractC6350.m11900(str3, string, map)).getIntValue(AbstractC3056.m6668(-3540469309918957235L)) == 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static Pair m14397() {
        String str = AbstractC3056.m6668(-3540410206873996979L) + Hook_cookie.getG_TK(AbstractC3056.m6668(-3540457511643795123L));
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin());
        sbM149.append(AbstractC3056.m6668(-3540457447219285683L));
        sbM149.append(QQEnvTool.getCurrentUin());
        StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
        sbM1492.append(AbstractC3056.m6668(-3540457949730459315L));
        sbM1492.append(Hook_cookie.getSkey());
        StringBuilder sbM1493 = AbstractC0053.m149(sbM1492.toString());
        sbM1493.append(AbstractC3056.m6668(-3540457915370720947L));
        sbM1493.append(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        String string = sbM1493.toString();
        HashMap map = new HashMap();
        map.put(AbstractC3056.m6668(-3540410438802230963L), AbstractC3056.m6668(-3540499731172314803L));
        map.put(AbstractC3056.m6668(-3540410400147525299L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540410275593473715L), AbstractC3056.m6668(-3540410911248633523L));
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(AbstractC6350.m11900(str, string, map));
        if (jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540469309918957235L), -1) != 0) {
            throw new RuntimeException(AbstractC3056.m6668(-3540410696500268723L) + jSONObjectM6316);
        }
        JSONArray jSONArray = jSONObjectM6316.getJSONObject(AbstractC3056.m6668(-3540469292739088051L)).getJSONArray(AbstractC3056.m6668(-3540410889773797043L));
        if (jSONArray.isEmpty()) {
            C2632.m5294(AbstractC3056.m6668(-3540410859709025971L));
            return null;
        }
        JSONObject jSONObject = jSONArray.getJSONObject(0).getJSONObject(AbstractC3056.m6668(-3540410812464385715L));
        return new Pair(jSONObject.getString(AbstractC3056.m6668(-3540410808169418419L)), jSONObject.getString(AbstractC3056.m6668(-3540410743744908979L)));
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        this.f24587.scheduleWithFixedDelay(new RunnableC1107(this, 26), 0L, 5L, TimeUnit.MINUTES);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540411997875359411L);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
