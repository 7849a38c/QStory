package top.suzhelan.qstory.hook.item;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.activity.AbstractC0053;
import bsh.C2660;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Proxy;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p337.C8803;
import p337.C8804;
import p337.C8805;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC5901 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ C8805 f16070;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C5919 f16071;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C8803 f16072;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16073 = 1;

    public /* synthetic */ RunnableC5901(C5919 c5919, C8804 c8804, C8803 c8803, C8805 c8805) {
        this.f16071 = c5919;
        this.f16072 = c8803;
        this.f16070 = c8805;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Class clsM11833;
        long j;
        int i = this.f16073;
        Intent intent = null;
        C8805 c8805 = this.f16070;
        C8803 c8803 = this.f16072;
        C5919 c5919 = this.f16071;
        switch (i) {
            case 0:
                int i2 = c8805.f24788;
                String str = c8805.f24784;
                String str2 = c8805.f24785;
                if (i2 == 1) {
                    if (!((Boolean) c5919.f16103.m11807(Boolean.TRUE, AbstractC3056.m6668(-3540396888180412083L))).booleanValue()) {
                    }
                }
                if (i2 == 1024) {
                    if (!((Boolean) c5919.f16103.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540396832345837235L))).booleanValue()) {
                    }
                }
                String str3 = (String) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398850980466355L));
                if (TextUtils.isEmpty(str3) || !str.matches(str3.replace(AbstractC3056.m6668(-3540445567339744947L), AbstractC3056.m6668(-3540498958078201523L)))) {
                    String strM160 = (String) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398769376087731L));
                    if (!TextUtils.isEmpty(strM160)) {
                        if (strM160.endsWith(AbstractC3056.m6668(-3540397725699034803L))) {
                            strM160 = AbstractC0053.m160(1, 0, strM160);
                        }
                        for (String str4 : strM160.split(AbstractC3056.m6668(-3540397734288969395L))) {
                            if (str2.contains(str4)) {
                            }
                        }
                    }
                    new Thread(new RunnableC5901(c5919, c8803, c8805)).start();
                }
                break;
            default:
                c8803.f24777 = new C5920(c5919, c8805, 0);
                try {
                    clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540401526745091763L));
                } catch (Exception unused) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540401367831301811L));
                    clsM11833 = null;
                }
                if (clsM11833 == null) {
                    j = -3540477002205384371L;
                } else {
                    Object objM11554 = AbstractC6133.m11554(-3540474193296772787L);
                    C6312 c6312M11821 = C6312.m11821(objM11554.getClass());
                    c6312M11821.f17407.f3616 = String.class;
                    c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540474536894156467L);
                    String str5 = (String) c6312M11821.m11823(objM11554, new Object[0]);
                    String pSkey = QQEnvTool.getPSkey(AbstractC3056.m6668(-3540474489649516211L));
                    String currentUin = QQEnvTool.getCurrentUin();
                    String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
                    StringBuilder sb = new StringBuilder();
                    j = -3540477002205384371L;
                    AbstractC6133.m11547(-3540478312170409651L, sb, -3540479042314849971L);
                    AbstractC6133.m11531(sb, c8803.f24780, -3540403249026977459L);
                    sb.append(AbstractC3056.m6668(-3540479042314849971L));
                    AbstractC6133.m11533(sb, c8803.f24782, -3540403210372271795L);
                    sb.append(AbstractC3056.m6668(-3540479042314849971L));
                    AbstractC6133.m11531(sb, c8803.f24779, -3540403154537696947L);
                    AbstractC6133.m11547(-3540479042314849971L, sb, -3540463271194939059L);
                    AbstractC6133.m11547(-3540403124472925875L, sb, -3540479042314849971L);
                    AbstractC6133.m11531(sb, c8803.f24779, -3540403064343383731L);
                    AbstractC6133.m11544(-3540479042314849971L, sb, currentAccountNickName);
                    AbstractC6133.m11547(-3540403055753449139L, sb, -3540479042314849971L);
                    AbstractC6133.m11547(-3540499731172314803L, sb, -3540402995623906995L);
                    sb.append(AbstractC3056.m6668(-3540479042314849971L));
                    AbstractC6133.m11531(sb, c8803.f24781, -3540401324881628851L);
                    AbstractC6133.m11544(-3540479042314849971L, sb, currentUin);
                    AbstractC6133.m11547(-3540401303406792371L, sb, -3540479042314849971L);
                    AbstractC6133.m11531(sb, c8803.f24778, -3540401256162152115L);
                    AbstractC6133.m11547(-3540479042314849971L, sb, -3540463271194939059L);
                    AbstractC6133.m11547(-3540401191737642675L, sb, -3540479042314849971L);
                    sb.append(AbstractC3056.m6668(-3540499731172314803L));
                    String string = sb.toString();
                    Object objM11389 = AbstractC6084.m11389(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540474369390431923L)));
                    C6312 c6312M118212 = C6312.m11821(objM11389.getClass());
                    Class cls = Integer.TYPE;
                    c6312M118212.f17407.f3618 = new Class[]{String.class, String.class, cls, String.class, String.class, String.class};
                    c6312M118212.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540401170262806195L));
                    c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540474502534418099L);
                    String strM6668 = AbstractC3056.m6668(-3540484191980637875L);
                    int i3 = C8803.f24776;
                    String str6 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540477191183945395L), c6312M118212.m11823(objM11389, currentUin, strM6668, Integer.valueOf(i3), string, pSkey, str5));
                    Object objM11392 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
                    XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479781049224883L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{AbstractC3056.m6668(-3540479729509617331L)});
                    XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540484084606455475L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{str6});
                    XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540484600002530995L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{Integer.toString(i3)});
                    XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540480193366085299L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{cls}, new Object[]{0});
                    byte[] bArrM6834 = AbstractC3065.m6834((byte[]) XposedHelpers.callMethod(objM11392, AbstractC3056.m6668(-3540480163301314227L), new Object[0]));
                    intent = (Intent) AbstractC6084.m11389(new Object[]{AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540468330666413747L)), null, AbstractC3056.m6668(-3540477457471917747L)), clsM11833}, new Class[]{Context.class, Class.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L)));
                    intent.putExtra(AbstractC3056.m6668(-3540477289968193203L), AbstractC3056.m6668(-3540477272788324019L));
                    intent.putExtra(AbstractC3056.m6668(-3540469292739088051L), bArrM6834);
                    intent.putExtra(AbstractC3056.m6668(-3540500495676493491L), 30000L);
                    XposedHelpers.callMethod(intent, AbstractC3056.m6668(-3540479970027785907L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new Object[]{Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new C2660(c8803, 4))});
                }
                if (intent != null) {
                    XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540478123191848627L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(j))}, new Object[]{intent});
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC5901(C5919 c5919, C8803 c8803, C8805 c8805) {
        this.f16071 = c5919;
        this.f16072 = c8803;
        this.f16070 = c8805;
    }
}
