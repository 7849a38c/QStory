package p041;

import android.content.Intent;
import android.os.Bundle;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URLEncoder;
import lin.xposed.hook.util.qq.Hook_cookie;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p033.AbstractC6321;
import p034.C6331;

/* JADX INFO: renamed from: 飘花落叶言世哲苏子兰楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6435 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11938(final String str, String str2, final String str3, final String str4, final String str5) {
        final String myuin = Hook_cookie.getMyuin();
        final String skey = Hook_cookie.getSkey();
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540469408703205043L, sb, str3);
        AbstractC6133.m11544(-3540484569937759923L, sb, str);
        sb.append(AbstractC3056.m6668(-3540482615727640243L));
        sb.append(1);
        sb.append(AbstractC3056.m6668(-3540484544167956147L));
        sb.append(C6331.f17451);
        sb.append(AbstractC3056.m6668(-3540483526260706995L));
        sb.append(str4);
        sb.append(AbstractC3056.m6668(-3540483856973188787L));
        sb.append(0);
        AbstractC6133.m11544(-3540481237043138227L, sb, str4);
        AbstractC6133.m11544(-3540481103899152051L, sb, str2);
        sb.append(AbstractC3056.m6668(-3540483895627894451L));
        sb.append(URLEncoder.encode(Hook_cookie.getName(myuin)));
        AbstractC6133.m11544(-3540483865563123379L, sb, myuin);
        String strM11886 = C6331.m11886(AbstractC6133.m11557(-3540483702354366131L, sb, str5), AbstractC3056.m6668(-3540484191980637875L));
        Intent intentM11858 = AbstractC6321.m11858();
        Object objM11392 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540479652200206003L)), new Object[0]);
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540479781049224883L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{AbstractC3056.m6668(-3540479729509617331L)});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540484084606455475L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{strM11886});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540484600002530995L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{String.class}, new Object[]{Integer.toString(C6331.f17451)});
        XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540480193366085299L), objM11392), AbstractC3056.m6668(-3540479746689486515L), new Class[]{Integer.TYPE}, new Object[]{0});
        intentM11858.putExtra(AbstractC3056.m6668(-3540469292739088051L), C6331.m11888((byte[]) objM11392.getClass().getSuperclass().getDeclaredMethod(AbstractC3056.m6668(-3540480163301314227L), null).invoke(objM11392, null)));
        XposedHelpers.callMethod(intentM11858, AbstractC3056.m6668(-3540479970027785907L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new Object[]{Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540478269220736691L))}, new InvocationHandler() { // from class: 飘花落叶言世哲苏子兰楪.飘花落叶言子楪世哲苏兰
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws JSONException {
                byte[] byteArray = ((Bundle) objArr[2]).getByteArray(AbstractC3056.m6668(-3540469292739088051L));
                Object objM113922 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540480317920136883L)), new Object[0]);
                AbstractC6310.m11812(objM113922, AbstractC3056.m6668(-3540480648632618675L), new Class[]{byte[].class}, byteArray);
                JSONObject jSONObject = new JSONObject(C6331.m11887((String) XposedHelpers.callMethod(AbstractC6313.m11826(null, AbstractC3056.m6668(-3540484492628348595L), objM113922), AbstractC3056.m6668(-3540480592798043827L), new Object[0]), AbstractC3056.m6668(-3540479729509617331L)));
                if (jSONObject.optString(AbstractC3056.m6668(-3540479188343738035L)).equals(AbstractC3056.m6668(-3540499731172314803L)) && jSONObject.has(AbstractC3056.m6668(-3540484458268610227L))) {
                    String string = jSONObject.getString(AbstractC3056.m6668(-3540484458268610227L));
                    StringBuilder sb2 = new StringBuilder();
                    AbstractC6133.m11544(-3540481000819936947L, sb2, str);
                    String str6 = str4;
                    AbstractC6133.m11544(-3540482504058490547L, sb2, str6);
                    sb2.append(AbstractC3056.m6668(-3540481288582745779L));
                    sb2.append(0);
                    sb2.append(AbstractC3056.m6668(-3540483856973188787L));
                    sb2.append(0);
                    sb2.append(AbstractC3056.m6668(-3540481103899152051L));
                    sb2.append(1);
                    sb2.append(AbstractC3056.m6668(-3540484282174951091L));
                    sb2.append(URLEncoder.encode(string));
                    AbstractC6133.m11544(-3540483702354366131L, sb2, str5);
                    AbstractC6133.m11544(-3540483616455020211L, sb2, str3);
                    sb2.append(AbstractC3056.m6668(-3540473626361089715L));
                    String str7 = skey;
                    sb2.append(AbstractC3056.m6668(str7.length() <= 12 ? -3540463245425135283L : -3540499731172314803L));
                    sb2.append(AbstractC3056.m6668(-3540483577800314547L));
                    sb2.append(1);
                    AbstractC6133.m11544(-3540483526260706995L, sb2, str6);
                    sb2.append(AbstractC3056.m6668(-3540483895627894451L));
                    String str8 = myuin;
                    sb2.append(URLEncoder.encode(Hook_cookie.getName(str8)));
                    AbstractC6133.m11544(-3540483865563123379L, sb2, str8);
                    sb2.append(AbstractC3056.m6668(-3540474090217557683L));
                    sb2.append(str7);
                    C6331.f17451 = Integer.parseInt(new JSONObject(C6331.m11889(sb2.toString(), str7)).getString(AbstractC3056.m6668(-3540482641497444019L)));
                }
                return null;
            }
        })});
        XposedHelpers.callMethod(Hook_cookie.getRuntime(), AbstractC3056.m6668(-3540478123191848627L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540477002205384371L))}, new Object[]{intentM11858});
    }
}
