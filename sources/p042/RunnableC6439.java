package p042;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Proxy;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import lin.xposed.hook.util.qq.Hook_cookie;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p034.C6331;

/* JADX INFO: renamed from: 飘花落叶言世哲苏子楪兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC6439 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final String f17657 = AbstractC3056.m6668(-3540474077332655795L);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public String f17658;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public String f17659;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public String f17660;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public String f17661;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f17662;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public String f17663;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object f17664 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540477650745446067L)), new Object[0]);

    public RunnableC6439() {
        AbstractC3056.m6668(-3540477981457927859L);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        try {
            m11940();
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540481615000260275L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540481619295227571L));
        sb.append(this.f17664);
        sb.append(AbstractC3056.m6668(-3540482005842284211L));
        AbstractC6133.m11533(sb, this.f17662, -3540481950007709363L);
        sb.append(this.f17663);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540481898468101811L));
        sb.append(this.f17659);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540482379504438963L));
        sb.append(this.f17658);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540482285015158451L));
        sb.append(this.f17660);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540482229180583603L));
        sb.append(this.f17661);
        sb.append('\'');
        sb.append(AbstractC3056.m6668(-3540482186230910643L));
        sb.append("null'");
        sb.append(AbstractC3056.m6668(-3540480489718828723L));
        sb.append("null'");
        return AbstractC6133.m11557(-3540480425294319283L, sb, "null'}");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11940() throws Throwable {
        String strEncode;
        String myuin = Hook_cookie.getMyuin();
        String name = Hook_cookie.getName(myuin);
        HashMap map = new HashMap();
        map.put(AbstractC3056.m6668(-3540478084537142963L), null);
        map.put(AbstractC3056.m6668(-3540478024407600819L), this.f17663);
        map.put(AbstractC3056.m6668(-3540478539803676339L), AbstractC3056.m6668(-3540499731172314803L));
        map.put(AbstractC3056.m6668(-3540478505443937971L), AbstractC3056.m6668(-3540499731172314803L));
        map.put(AbstractC3056.m6668(-3540478479674134195L), AbstractC3056.m6668(-3540499731172314803L));
        map.put(AbstractC3056.m6668(-3540478441019428531L), this.f17660);
        map.put(AbstractC3056.m6668(-3540478406659690163L), String.valueOf(this.f17662));
        map.put(AbstractC3056.m6668(-3540478372299951795L), this.f17661);
        map.put(AbstractC3056.m6668(-3540478312170409651L), this.f17659);
        map.put(AbstractC3056.m6668(-3540478831861452467L), AbstractC3056.m6668(-3540463271194939059L));
        map.put(AbstractC3056.m6668(-3540478806091648691L), null);
        map.put(AbstractC3056.m6668(-3540478750257073843L), this.f17658);
        map.put(AbstractC3056.m6668(-3540478720192302771L), this.f17661);
        map.put(AbstractC3056.m6668(-3540478681537597107L), null);
        map.put(AbstractC3056.m6668(-3540478651472826035L), null);
        map.put(AbstractC3056.m6668(-3540478612818120371L), name);
        map.put(AbstractC3056.m6668(-3540525234688118451L), myuin);
        map.put(AbstractC3056.m6668(-3540478574163414707L), null);
        map.put(AbstractC3056.m6668(-3540479089559490227L), null);
        map.put(AbstractC3056.m6668(-3540479055199751859L), null);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getValue();
            if (str != null) {
                if (sb.length() > 0) {
                    sb.append(AbstractC3056.m6668(-3540469374343466675L));
                }
                AbstractC6133.m11531(sb, (String) entry.getKey(), -3540479042314849971L);
                sb.append(URLEncoder.encode(str, AbstractC3056.m6668(-3540503364714647219L)));
            }
        }
        String strM6668 = AbstractC3056.m6668(-3540474077332655795L);
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540481421726731955L));
        Object objM11824 = AbstractC6313.m11824(clsM11833, clsM11833, AbstractC3056.m6668(-3540481778209017523L));
        Object[] objArr = {AbstractC3056.m6668(-3540481739554311859L), (String) AbstractC6310.m11814(objM11824, AbstractC3056.m6668(-3540481670834835123L), String.class, new Class[]{String.class}, strM6668), Hook_cookie.getMyuin()};
        Object objM11389 = AbstractC6084.m11389(objArr, new Class[]{String.class, String.class, String.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540476319305584307L)));
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540476319305584307L));
        Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540476147506892467L));
        Class clsM118334 = AbstractC6314.m11833(AbstractC3056.m6668(-3540479016545046195L));
        String strM66682 = AbstractC3056.m6668(-3540481503331110579L);
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.TRUE;
        Object[] objArr2 = {f17657, objM11389, map, bool, bool, null};
        Object objM11814 = AbstractC6310.m11814(this.f17664, strM66682, clsM118334, new Class[]{String.class, clsM118332, Map.class, cls, cls, clsM118333}, objArr2);
        Map map2 = (Map) AbstractC6310.m11813(Map.class, AbstractC3056.m6668(-3540479153983999667L), objM11814);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getValue();
            if (str2 != null) {
                if (sb2.length() > 0) {
                    sb2.append(AbstractC3056.m6668(-3540469374343466675L));
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    Charset charset = StandardCharsets.UTF_8;
                    strEncode = URLEncoder.encode(str2, StandardCharsets.UTF_8);
                } else {
                    strEncode = URLEncoder.encode(str2, AbstractC3056.m6668(-3540503364714647219L));
                }
                sb2.append((String) entry2.getKey());
                sb2.append(AbstractC3056.m6668(-3540479042314849971L));
                sb2.append(strEncode);
            }
        }
        String string = sb2.toString();
        Object objM11392 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
        Class clsM118335 = AbstractC6314.m11833(AbstractC3056.m6668(-3540479458926677683L));
        Object objInvoke = AbstractC6310.m11810(clsM118335, clsM118335, AbstractC3056.m6668(-3540479836883799731L), new Class[]{String.class}).invoke(null, string);
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479781049224883L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{AbstractC3056.m6668(-3540479729509617331L)});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479677970009779L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{clsM118335}, new Object[]{objInvoke});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540480193366085299L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{Integer.TYPE}, new Object[]{1});
        byte[] bArrM11888 = C6331.m11888((byte[]) AbstractC6310.m11813(byte[].class, AbstractC3056.m6668(-3540480163301314227L), objM11392));
        Class clsM118336 = AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L));
        Intent intent = (Intent) AbstractC6084.m11389(new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540468330666413747L)), null, AbstractC3056.m6668(-3540477457471917747L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540480111761706675L))}, new Class[]{Context.class, Class.class}, clsM118336);
        intent.putExtra(AbstractC3056.m6668(-3540477289968193203L), AbstractC3056.m6668(-3540477272788324019L));
        intent.putExtra(AbstractC3056.m6668(-3540469292739088051L), bArrM11888);
        XposedHelpers.callMethod(intent, AbstractC3056.m6668(-3540479970027785907L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new Object[]{Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new C6440(this, clsM118335, objM11389, objM11814, 0))});
        XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540478123191848627L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L))}, new Object[]{intent});
    }
}
