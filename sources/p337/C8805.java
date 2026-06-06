package p337;

import android.content.Context;
import android.content.Intent;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import de.robv.android.xposed.XposedHelpers;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Proxy;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import p000.AbstractC6084;
import p010.AbstractC6151;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p042.C6440;
import top.suzhelan.qstory.hook.item.C5920;

/* JADX INFO: renamed from: 飘花落叶言苏世楪哲兰子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8805 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public String f24784;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public String f24785;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public String f24786;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public String f24787;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f24788;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f24789 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540477650745446067L)), new Object[0]);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public String f24790;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public String f24791;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C5920 f24792;

    static {
        AbstractC3056.m6668(-3540481739554311859L);
        AbstractC3056.m6668(-3540474077332655795L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14449(C5920 c5920) {
        Class clsM11833;
        long j;
        String strM6668;
        long j2;
        this.f24792 = c5920;
        try {
            clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540401526745091763L));
        } catch (Exception unused) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540401367831301811L));
            clsM11833 = null;
        }
        String currentUin = QQEnvTool.getCurrentUin();
        String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AbstractC3056.m6668(-3540478084537142963L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478024407600819L), this.f24787);
        linkedHashMap.put(AbstractC3056.m6668(-3540478539803676339L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478505443937971L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478479674134195L), AbstractC3056.m6668(-3540499731172314803L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478441019428531L), this.f24784);
        linkedHashMap.put(AbstractC3056.m6668(-3540478406659690163L), String.valueOf(this.f24788));
        linkedHashMap.put(AbstractC3056.m6668(-3540484458268610227L), this.f24790);
        linkedHashMap.put(AbstractC3056.m6668(-3540478372299951795L), this.f24791);
        linkedHashMap.put(AbstractC3056.m6668(-3540478312170409651L), this.f24786);
        linkedHashMap.put(AbstractC3056.m6668(-3540478831861452467L), AbstractC3056.m6668(-3540463271194939059L));
        linkedHashMap.put(AbstractC3056.m6668(-3540478806091648691L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478750257073843L), this.f24785);
        linkedHashMap.put(AbstractC3056.m6668(-3540478720192302771L), this.f24791);
        linkedHashMap.put(AbstractC3056.m6668(-3540478681537597107L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478651472826035L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540478612818120371L), currentAccountNickName);
        linkedHashMap.put(AbstractC3056.m6668(-3540525234688118451L), currentUin);
        linkedHashMap.put(AbstractC3056.m6668(-3540478574163414707L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540479089559490227L), null);
        linkedHashMap.put(AbstractC3056.m6668(-3540479055199751859L), null);
        StringBuilder sb = new StringBuilder();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            j = -3540469374343466675L;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getValue();
            if (str != null) {
                if (sb.length() > 0) {
                    sb.append(AbstractC3056.m6668(-3540469374343466675L));
                }
                sb.append((String) entry.getKey());
                sb.append(AbstractC3056.m6668(-3540479042314849971L));
                sb.append(str);
            }
        }
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540481421726731955L));
        String str2 = (String) AbstractC6310.m11814(AbstractC6313.m11824(clsM118332, clsM118332, AbstractC3056.m6668(-3540481778209017523L)), AbstractC3056.m6668(-3540481670834835123L), String.class, new Class[]{String.class}, AbstractC3056.m6668(-3540474077332655795L));
        String myuin = Hook_cookie.getMyuin();
        Object objM11389 = AbstractC6084.m11389(new Object[]{AbstractC3056.m6668(-3540481739554311859L), str2, myuin}, new Class[]{String.class, String.class, String.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540476319305584307L)));
        Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540476319305584307L));
        Class clsM118334 = AbstractC6314.m11833(AbstractC3056.m6668(-3540476147506892467L));
        Class clsM118335 = AbstractC6314.m11833(AbstractC3056.m6668(-3540479016545046195L));
        String strM66682 = AbstractC3056.m6668(-3540481503331110579L);
        Class cls = Boolean.TYPE;
        String strM66683 = AbstractC3056.m6668(-3540474077332655795L);
        Boolean bool = Boolean.TRUE;
        Object objM11814 = AbstractC6310.m11814(this.f24789, strM66682, clsM118335, new Class[]{String.class, clsM118333, Map.class, cls, cls, clsM118334}, strM66683, objM11389, linkedHashMap, bool, bool, null);
        Map map = (Map) AbstractC6310.m11813(Map.class, AbstractC3056.m6668(-3540479153983999667L), objM11814);
        Object objM11392 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
        Class clsM118336 = AbstractC6314.m11833(AbstractC3056.m6668(-3540479458926677683L));
        String strM66684 = AbstractC3056.m6668(-3540479836883799731L);
        Class[] clsArr = {String.class};
        try {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry2 : map.entrySet()) {
                String str3 = (String) entry2.getValue();
                if (str3 != null) {
                    if (sb2.length() > 0) {
                        j2 = j;
                        sb2.append(AbstractC3056.m6668(j2));
                    } else {
                        j2 = j;
                    }
                    sb2.append((String) entry2.getKey());
                    sb2.append(AbstractC3056.m6668(-3540479042314849971L));
                    sb2.append(URLEncoder.encode(str3, AbstractC3056.m6668(-3540503364714647219L)));
                    j = j2;
                }
            }
            strM6668 = sb2.toString();
        } catch (UnsupportedEncodingException unused2) {
            strM6668 = AbstractC3056.m6668(-3540498958078201523L);
        }
        Object objInvoke = AbstractC6310.m11810(clsM118336, clsM118336, strM66684, clsArr).invoke(null, strM6668);
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479781049224883L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{AbstractC3056.m6668(-3540481739554311859L)});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479677970009779L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{clsM118336}, new Object[]{objInvoke});
        byte[] bArrM6834 = AbstractC3065.m6834((byte[]) AbstractC6310.m11813(byte[].class, AbstractC3056.m6668(-3540480163301314227L), objM11392));
        Intent intent = (Intent) AbstractC6084.m11389(new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540468330666413747L)), null, AbstractC3056.m6668(-3540477457471917747L)), clsM11833}, new Class[]{Context.class, Class.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L)));
        intent.putExtra(AbstractC3056.m6668(-3540477289968193203L), AbstractC3056.m6668(-3540477272788324019L));
        intent.putExtra(AbstractC3056.m6668(-3540469292739088051L), bArrM6834);
        intent.putExtra(AbstractC3056.m6668(-3540500495676493491L), 30000L);
        XposedHelpers.callMethod(intent, AbstractC3056.m6668(-3540479970027785907L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new Object[]{Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new C6440(this, clsM118336, objM11389, objM11814, 1))});
        XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540478123191848627L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L))}, new Object[]{intent});
    }
}
