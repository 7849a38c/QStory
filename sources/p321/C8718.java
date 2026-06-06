package p321;

import android.view.View;
import androidx.activity.AbstractC0053;
import androidx.compose.material.ripple.RunnableC1107;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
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

/* JADX INFO: renamed from: 飘花落叶言苏世兰子哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8718 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final /* synthetic */ int f24583 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f24584 = new C9111(AbstractC3056.m6668(-3540412040825032371L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final ScheduledExecutorService f24585 = Executors.newSingleThreadScheduledExecutor();

    static {
        AbstractC3056.m6668(-3540413299250450099L);
        AbstractC3056.m6668(-3540413045847379635L);
        AbstractC3056.m6668(-3540413037257445043L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static String m14395(String str, boolean z) {
        String strM6668 = z ? AbstractC3056.m6668(-3540463271194939059L) : AbstractC3056.m6668(-3540413587013258931L);
        String str2 = AbstractC3056.m6668(-3540413574128357043L) + Hook_cookie.getG_TK(AbstractC3056.m6668(-3540457511643795123L));
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin());
        sbM149.append(AbstractC3056.m6668(-3540457949730459315L));
        sbM149.append(Hook_cookie.getSkey());
        StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
        sbM1492.append(AbstractC3056.m6668(-3540457915370720947L));
        sbM1492.append(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        String string = sbM1492.toString();
        HashMap map = new HashMap();
        map.put(AbstractC3056.m6668(-3540413711567310515L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540414188308680371L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540414132474105523L), AbstractC3056.m6668(-3540498958078201523L));
        map.put(AbstractC3056.m6668(-3540414076639530675L), AbstractC3056.m6668(-3540498958078201523L));
        map.put(AbstractC3056.m6668(-3540414055164694195L), AbstractC3056.m6668(-3540498958078201523L));
        map.put(AbstractC3056.m6668(-3540414020804955827L), AbstractC3056.m6668(-3540498958078201523L));
        map.put(AbstractC3056.m6668(-3540412319997906611L), AbstractC3056.m6668(-3540498958078201523L));
        map.put(AbstractC3056.m6668(-3540412268458299059L), str);
        map.put(AbstractC3056.m6668(-3540412251278429875L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540467042176224947L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540412199738822323L), strM6668);
        map.put(AbstractC3056.m6668(-3540412139609280179L), AbstractC3056.m6668(-3540499731172314803L));
        map.put(AbstractC3056.m6668(-3540412105249541811L), QQEnvTool.getCurrentUin());
        map.put(AbstractC3056.m6668(-3540412070889803443L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540410275593473715L), AbstractC3056.m6668(-3540412564811042483L));
        map.put(AbstractC3056.m6668(-3540412551926140595L), AbstractC3056.m6668(-3540412521861369523L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540412405897252531L));
        return AbstractC6350.m11900(str2, string, map);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        this.f24585.scheduleWithFixedDelay(new RunnableC1107(this, 27), 0L, 5L, TimeUnit.MINUTES);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540413209056136883L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 23);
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
