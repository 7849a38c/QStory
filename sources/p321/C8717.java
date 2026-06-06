package p321;

import androidx.activity.AbstractC0053;
import com.alibaba.fastjson2.InterfaceC2915;
import com.bumptech.glide.AbstractC3056;
import java.util.HashMap;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import p036.AbstractC6350;
import p331.C8795;
import p336.AbstractC8801;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏世兰子哲楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8717 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final /* synthetic */ int f24582 = 0;

    static {
        AbstractC3056.m6668(-3540413299250450099L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static void m14394(String str) {
        int iIndexOf = str.indexOf(AbstractC3056.m6668(-3540413024372543155L));
        if (iIndexOf == -1) {
            C5880.m11230(AbstractC3056.m6668(-3540412908408426163L));
            return;
        }
        String string = InterfaceC2915.m6316(str.substring(str.indexOf(123, iIndexOf), str.lastIndexOf(125) + 1)).getString(AbstractC3056.m6668(-3540415588468018867L));
        String str2 = AbstractC3056.m6668(-3540415558403247795L) + Hook_cookie.getG_TK(AbstractC3056.m6668(-3540457511643795123L));
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC3056.m6668(-3540457455809220275L) + QQEnvTool.getCurrentUin());
        sbM149.append(AbstractC3056.m6668(-3540457949730459315L));
        sbM149.append(Hook_cookie.getSkey());
        StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
        sbM1492.append(AbstractC3056.m6668(-3540457915370720947L));
        sbM1492.append(Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)));
        String string2 = sbM1492.toString();
        HashMap map = new HashMap();
        map.put(AbstractC3056.m6668(-3540415717317037747L), string);
        map.put(AbstractC3056.m6668(-3540415700137168563L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540412105249541811L), QQEnvTool.getCurrentUin());
        map.put(AbstractC3056.m6668(-3540412070889803443L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540410275593473715L), AbstractC3056.m6668(-3540412564811042483L));
        map.put(AbstractC3056.m6668(-3540412551926140595L), AbstractC3056.m6668(-3540412521861369523L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540412405897252531L));
        AbstractC6350.m11900(str2, string2, map);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540415640007626419L);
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

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
    }
}
