package androidx.appcompat.app;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.compose.C0002;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.lazy.C0763;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.compose.ui.contentcapture.ViewOnAttachStateChangeListenerC1421;
import androidx.fragment.app.C2349;
import androidx.fragment.app.C2357;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import androidx.fragment.app.strictmode.Violation;
import androidx.window.layout.C2597;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.AbstractC3120;
import com.google.android.material.datepicker.AbstractC3142;
import com.google.android.material.textfield.TextInputLayout;
import de.robv.android.xposed.XC_MethodHook;
import io.ktor.client.plugins.AbstractC3932;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.C5175;
import kotlinx.coroutines.C5443;
import kotlinx.coroutines.selects.C5372;
import kotlinx.coroutines.selects.InterfaceC5367;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import lin.xposed.hook.view.main.itemview.Update;
import p007.C6129;
import p007.C6140;
import p008.C6147;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p033.C6325;
import p034.C6331;
import p035.AbstractC6336;
import p035.C6333;
import p035.C6341;
import p036.AbstractC6350;
import p038.C6394;
import p038.ViewOnClickListenerC6418;
import p041.C6434;
import p075.C6957;
import p093.C7197;
import p136.C7520;
import p161.AbstractC7637;
import p175.AbstractC7734;
import p251.ExecutorC8174;
import p251.SharedPreferencesC8171;
import p253.AbstractC8186;
import p320.C8705;
import p320.C8707;
import p320.C8709;
import p330.C8789;
import p330.C8791;
import p330.C8793;
import p331.C8795;
import p346.C8845;
import p391.C9111;
import top.suzhelan.qstory.hook.item.C5876;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.C5919;

/* JADX INFO: renamed from: androidx.appcompat.app.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0099 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f279;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f280;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f281;

    public /* synthetic */ RunnableC0099(ArrayList arrayList, C2357 c2357, C2349 c2349) {
        this.f281 = 2;
        this.f279 = arrayList;
        this.f280 = c2357;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        MessageDigest messageDigest;
        ByteArrayInputStream byteArrayInputStream;
        int i = this.f281;
        String upperCase = null;
        Object obj = this.f280;
        Object obj2 = this.f279;
        switch (i) {
            case 0:
                ExecutorC0091 executorC0091 = (ExecutorC0091) obj2;
                try {
                    ((Runnable) obj).run();
                    return;
                } finally {
                    executorC0091.m322();
                }
            case 1:
                AbstractC7734.m13046((ViewOnAttachStateChangeListenerC1421) obj2, (LongSparseArray) obj);
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                C2357 c2357 = (C2357) obj;
                if (arrayList.contains(c2357)) {
                    arrayList.remove(c2357);
                    View view = c2357.f6980.f6880;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2357.f6982;
                    view.getClass();
                    specialEffectsController$Operation$State.applyState(view);
                    return;
                }
                return;
            case 3:
                MaterialButton materialButton = (MaterialButton) obj2;
                int[] iArr = MaterialButton.f10086;
                ((Runnable) obj).run();
                LinearLayout.LayoutParams layoutParams = materialButton.f10089;
                if (layoutParams != null) {
                    materialButton.setLayoutParams(layoutParams);
                    materialButton.f10089 = null;
                    materialButton.f10093 = -2.1474836E9f;
                }
                materialButton.requestLayout();
                return;
            case 4:
                AbstractC3142 abstractC3142 = (AbstractC3142) obj2;
                TextInputLayout textInputLayout = abstractC3142.f10368;
                SimpleDateFormat simpleDateFormat = abstractC3142.f10367;
                Context context = textInputLayout.getContext();
                textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), ((String) obj).replace(' ', (char) 160)) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(AbstractC3120.m7142().getTimeInMillis())).replace(' ', (char) 160)));
                abstractC3142.mo7150();
                return;
            case 5:
                ((InterfaceC5367) obj2).mo10408((C5372) obj, C5175.f14739);
                return;
            case 6:
                C5919 c5919 = (C5919) obj2;
                String str = (String) obj;
                try {
                    long j = Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398666296872627L))));
                    if (j > 0) {
                        TimeUnit.MILLISECONDS.sleep(j);
                    }
                    String strSubstring = (String) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398726426414771L));
                    if (strSubstring.endsWith(AbstractC3056.m6668(-3540397725699034803L))) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    List listAsList = Arrays.asList(strSubstring.split(AbstractC3056.m6668(-3540397734288969395L)));
                    QQNTSendMsgUtils.sendText(QQSessionUtils.QQNT.getContact(2, str), (String) listAsList.get(new Random().nextInt(listAsList.size())));
                    return;
                } catch (Exception e) {
                    c5919.getExceptionCollectionToolInstance().m11799(e);
                    return;
                }
            case 7:
                try {
                    ((C5876) obj2).m11221((LinearLayout) obj);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 8:
                C0002 c0002 = (C0002) obj2;
                C0763 c0763 = (C0763) obj;
                try {
                    Update.detectUpdates();
                    new Handler(Looper.getMainLooper()).post(new RunnableC0099(c0002, 9, C6957.m12247()));
                    return;
                } catch (Exception unused2) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1107(c0763, 15));
                    return;
                }
            case 9:
                ((C0002) obj2).invoke((C8795) obj);
                return;
            case 10:
                C6129 c6129 = C6129.f16714;
                int i2 = ((C6140) obj).f16739;
                c6129.getClass();
                C6129.m11526(i2, (C6147) obj2);
                return;
            case 11:
                C6325 c6325 = (C6325) obj2;
                RunnableC0099 runnableC0099 = (RunnableC0099) obj;
                try {
                    String str2 = AbstractC3932.m8321(AbstractC3056.m6668(-3540471109510254259L)) + AbstractC3056.m6668(-3540499374690029235L) + c6325.f17440;
                    if (c6325.f17440.equals(AbstractC8186.m13680(new File(str2)))) {
                        c6325.f17442 = str2;
                        new Handler(Looper.getMainLooper()).post(runnableC0099);
                    } else {
                        new File(str2).delete();
                        AbstractC6350.m11904(c6325.f17439, str2);
                        c6325.f17442 = str2;
                        new Handler(Looper.getMainLooper()).post(runnableC0099);
                    }
                    return;
                } catch (Throwable unused3) {
                    new Handler(Looper.getMainLooper()).post(runnableC0099);
                    return;
                }
            case 12:
                ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(((C6325) obj2).f17442)).m6554()).m6744((ImageView) obj);
                return;
            case 13:
                Throwable th = (Throwable) obj;
                String str3 = ((C6333) obj2).f17454;
                if (new File(str3).length() > 2097152) {
                    AbstractC0455.m1161(new File(str3));
                }
                AbstractC0455.m1145(str3, AbstractC6154.m11570(th), true);
                AbstractC6154.m11572(AbstractC3056.m6668(-3540505495018426035L));
                return;
            case 14:
                Throwable th2 = (Throwable) obj;
                String str4 = ((C6341) obj2).f17469;
                if (new File(str4).length() > 2097152) {
                    AbstractC0455.m1161(new File(str4));
                }
                AbstractC0455.m1145(str4, AbstractC6154.m11570(th2), true);
                AbstractC6154.m11572(AbstractC3056.m6668(-3540507277429853875L));
                return;
            case 15:
                ViewOnClickListenerC6418 viewOnClickListenerC6418 = (ViewOnClickListenerC6418) obj2;
                String str5 = (String) ((View) obj).getTag();
                String string = viewOnClickListenerC6418.f17584.getText().toString();
                if (string.isEmpty()) {
                    string = AbstractC3056.m6668(-3540530813850635955L);
                }
                try {
                    viewOnClickListenerC6418.f17585.dismiss();
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540531148858085043L));
                    String str6 = AbstractC3056.m6668(-3540531604124618419L) + URLEncoder.encode(str5) + AbstractC3056.m6668(-3540531475275599539L) + URLEncoder.encode(string);
                    String strM11903 = AbstractC6350.m11903(str6);
                    AbstractC6154.m11573(str6 + AbstractC3056.m6668(-3540531397966188211L) + strM11903, AbstractC3056.m6668(-3540531436620893875L));
                    QQNTSendMsgUtils.sendCard(QQSessionUtils.getCurrentContact(), strM11903);
                    return;
                } catch (Exception e2) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540531385081286323L) + e2);
                    String strM6668 = AbstractC3056.m6668(-3540531436620893875L);
                    String str7 = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM6668, e2.toString(), e2, true);
                    return;
                }
            case 16:
                String str8 = (String) obj;
                try {
                    AbstractC0455.m1170((String) obj2, C6394.f17548 + str8);
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540491480540139187L) + str8);
                    return;
                } catch (Exception e3) {
                    C5880.m11235(e3);
                    return;
                }
            case 17:
                C6434 c6434 = (C6434) obj2;
                String str9 = c6434.f17642;
                String str10 = c6434.f17641;
                String str11 = c6434.f17640;
                String str12 = c6434.f17639;
                String str13 = c6434.f17638;
                String str14 = c6434.f17637;
                String str15 = c6434.f17643;
                try {
                    String strM66682 = AbstractC3056.m6668(-3540482912080383667L);
                    Class cls = Long.TYPE;
                    long jLongValue = ((Long) AbstractC6313.m11826(cls, strM66682, obj)).longValue();
                    long jLongValue2 = ((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540482851950841523L), obj)).longValue();
                    StringBuilder sb = new StringBuilder();
                    sb.append(AbstractC3056.m6668(-3540481000819936947L));
                    sb.append(str9);
                    sb.append(AbstractC3056.m6668(-3540482826181037747L));
                    sb.append(str10);
                    sb.append(AbstractC3056.m6668(-3540481103899152051L));
                    sb.append(str11);
                    sb.append(AbstractC3056.m6668(-3540483616455020211L));
                    sb.append(str12);
                    sb.append(AbstractC3056.m6668(-3540473626361089715L));
                    sb.append(str13.length() > 12 ? AbstractC3056.m6668(-3540499731172314803L) : AbstractC3056.m6668(-3540463245425135283L));
                    sb.append(AbstractC3056.m6668(-3540483577800314547L));
                    sb.append(1);
                    sb.append(AbstractC3056.m6668(-3540482714511888051L));
                    sb.append(URLEncoder.encode(str14));
                    sb.append(AbstractC3056.m6668(-3540483526260706995L));
                    sb.append(str10);
                    sb.append(AbstractC3056.m6668(-3540483895627894451L));
                    sb.append(URLEncoder.encode(Hook_cookie.getName(str15)));
                    sb.append(AbstractC3056.m6668(-3540474090217557683L));
                    sb.append(str13);
                    sb.append(AbstractC3056.m6668(-3540483865563123379L));
                    sb.append(str15);
                    sb.append(AbstractC3056.m6668(-3540483225612996275L));
                    sb.append(jLongValue);
                    sb.append(AbstractC3056.m6668(-3540483204138159795L));
                    byte[] bytes = str14.getBytes(StandardCharsets.UTF_8);
                    byte[] bArr = new byte[1024];
                    try {
                        messageDigest = MessageDigest.getInstance(AbstractC3056.m6668(-3540497811321933491L));
                        byteArrayInputStream = new ByteArrayInputStream(bytes);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    while (true) {
                        int i3 = byteArrayInputStream.read(bArr, 0, 1024);
                        if (i3 != -1) {
                            messageDigest.update(bArr, 0, i3);
                        } else {
                            byteArrayInputStream.close();
                            upperCase = new BigInteger(1, messageDigest.digest()).toString(16).toUpperCase();
                        }
                        sb.append(upperCase.toLowerCase(Locale.ROOT));
                        sb.append(AbstractC3056.m6668(-3540483144008617651L));
                        sb.append(jLongValue2);
                        C6331.m11889(sb.toString(), str13);
                        return;
                    }
                } catch (Exception e5) {
                    Log.d(AbstractC3056.m6668(-3540483118238813875L), String.valueOf(e5));
                    return;
                }
            case 18:
                ((C5443) obj2).m10533((C7197) obj);
                return;
            case 19:
                ((C7520) obj2).f20397.accept((C2597) obj);
                return;
            case 20:
                Violation violation = (Violation) obj;
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in ".concat((String) obj2), violation);
                throw violation;
            case 21:
                ((AbstractC7637) obj2).mo735((Typeface) obj);
                return;
            case 22:
                SharedPreferencesC8171 sharedPreferencesC8171 = (SharedPreferencesC8171) obj2;
                AbstractC3065.m6832(new File(sharedPreferencesC8171.f22520 + sharedPreferencesC8171.f22519, (String) obj));
                return;
            case 23:
                ExecutorC8174 executorC8174 = (ExecutorC8174) obj2;
                try {
                    ((Runnable) obj).run();
                    return;
                } finally {
                    executorC8174.m13647();
                }
            case 24:
                int i4 = C8709.f24571;
                C9111 c9111 = ((C8709) obj2).f24573;
                HashSet hashSet = new HashSet(c9111.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L)));
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (String str16 : (List) obj) {
                    if (!hashSet.contains(str16)) {
                        C8845.m14479(str16, QQEnvTool.getCurrentUin());
                        arrayList2.add(str16);
                    }
                }
                c9111.m14638(arrayList2, AbstractC3056.m6668(-3540414652165148339L));
                return;
            case 25:
                C9111 c91112 = ((C8707) obj2).f24567;
                ArrayList arrayListM14641 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                for (String str17 : (List) obj) {
                    if (!arrayListM14641.contains(str17)) {
                        C8845.m14479(str17, QQEnvTool.getCurrentUin());
                        arrayListM14641.add(str17);
                    }
                }
                c91112.m14638(arrayListM14641, AbstractC3056.m6668(-3540414652165148339L));
                return;
            case 26:
                C9111 c91113 = ((C8705) obj2).f24563;
                ArrayList arrayListM146412 = c91113.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                for (String str18 : (List) obj) {
                    if (!arrayListM146412.contains(str18)) {
                        C8845.m14479(str18, QQEnvTool.getCurrentUin());
                        arrayListM146412.add(str18);
                    }
                }
                c91113.m14638(arrayListM146412, AbstractC3056.m6668(-3540414652165148339L));
                return;
            case 27:
                C8791 c8791 = (C8791) obj2;
                XC_MethodHook.MethodHookParam methodHookParam = (XC_MethodHook.MethodHookParam) obj;
                HashMap map = C8791.f24745;
                if (((Boolean) methodHookParam.args[0]).booleanValue()) {
                    c8791.m14445((Activity) methodHookParam.thisObject, true);
                    return;
                }
                return;
            case 28:
                C8789 c8789 = (C8789) obj2;
                XC_MethodHook.MethodHookParam methodHookParam2 = (XC_MethodHook.MethodHookParam) obj;
                HashMap map2 = C8789.f24741;
                if (((Boolean) methodHookParam2.args[0]).booleanValue()) {
                    c8789.m14444((Activity) methodHookParam2.thisObject, true);
                    return;
                }
                return;
            default:
                C8793 c8793 = (C8793) obj2;
                XC_MethodHook.MethodHookParam methodHookParam3 = (XC_MethodHook.MethodHookParam) obj;
                HashMap map3 = C8793.f24749;
                if (((Boolean) methodHookParam3.args[0]).booleanValue()) {
                    c8793.m14446((Activity) methodHookParam3.thisObject, true);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0099(Object obj, int i, Object obj2) {
        this.f281 = i;
        this.f279 = obj;
        this.f280 = obj2;
    }
}
