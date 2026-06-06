package top.suzhelan.qstory.hook.item;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.RunnableC0062;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.PluginCallback;
import lin.xposed.hook.util.qq.QQEnvTool;
import p010.C6155;
import p032.AbstractC6313;
import p032.C6312;
import p035.C6337;
import p035.RunnableC6334;
import p349.C8861;
import top.suzhelan.qstory.hook.item.chat.C5828;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5906 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16091;

    public C5906(C5828 c5828) {
        this.f16091 = 25;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = 0;
        switch (this.f16091) {
            case 0:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object result = methodHookParam.getResult();
                if (result != null) {
                    try {
                        int intField = XposedHelpers.getIntField(result, AbstractC3056.m6668(-3540608303650590387L));
                        if (intField == 201 || intField == 202) {
                            XposedHelpers.setBooleanField(result, AbstractC3056.m6668(-3540608256405950131L), false);
                            XposedHelpers.setIntField(result, AbstractC3056.m6668(-3540608303650590387L), 0);
                        }
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            case 9:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(0);
                break;
            case 11:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540617739693739699L));
                AbstractC3056.m6668(-3540618113355894451L);
                String strM6668 = AbstractC3056.m6668(-3540618053226352307L);
                C1245 c1245 = c6312M11820.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{String.class};
                methodHookParam.setResult(c6312M11820.m11823(null, AbstractC3056.m6668(-3540618018866613939L)));
                break;
            case 24:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(AbstractC3056.m6668(-3540498958078201523L));
                break;
            case 26:
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6334(methodHookParam, i), 200L);
                break;
            case 27:
                C8861.m14505().m14500().mo11105(new C5851(new C6337(0), 5));
                break;
            case 28:
                new Handler(Looper.getMainLooper()).post(new RunnableC0062(methodHookParam, 15));
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f16091) {
            case 1:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object[] objArr = methodHookParam.args;
                AbstractC3056.m6668(-3540608187686473395L);
                objArr.getClass();
                Object objM8845 = AbstractC4346.m8845(1, objArr);
                if (objM8845 != null) {
                    try {
                        int intField = XposedHelpers.getIntField(objM8845, AbstractC3056.m6668(-3540608166211636915L));
                        if (intField == 201 || intField == 202) {
                            XposedHelpers.setIntField(objM8845, AbstractC3056.m6668(-3540608166211636915L), 0);
                        }
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            case 2:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj = methodHookParam.args[0];
                Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
                if (bundle != null && bundle.getInt(AbstractC3056.m6668(-3540486378118991539L), -1) == 0) {
                    int i = bundle.getInt(AbstractC3056.m6668(-3540612134761418419L), 0);
                    String string = bundle.getString(AbstractC3056.m6668(-3540612087516778163L));
                    if (i != 0 && string != null && string.length() != 0) {
                        bundle.putInt(AbstractC3056.m6668(-3540612134761418419L), 0);
                        bundle.putString(AbstractC3056.m6668(-3540612087516778163L), AbstractC3056.m6668(-3540498958078201523L));
                        break;
                    }
                }
                break;
            case 3:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 4:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 5:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 6:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 7:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 8:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 9:
            case 11:
            case 24:
            case 26:
            case 27:
            case 28:
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
            case 10:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(0);
                break;
            case 12:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 13:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 14:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 15:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj2 = methodHookParam.args[0];
                AbstractC3056.m6668(-3540621987416395443L);
                obj2.getClass();
                if (((Integer) obj2).intValue() > 0) {
                    methodHookParam.args[0] = 0;
                }
                break;
            case 16:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(Boolean.TRUE);
                break;
            case 17:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object[] objArr2 = methodHookParam.args;
                if (objArr2.length == 3) {
                    Object obj3 = objArr2[2];
                    AbstractC3056.m6668(-3540632557330910899L);
                    obj3.getClass();
                    if (!AbstractC4394.m8917(String.valueOf(((Long) obj3).longValue()), QQEnvTool.getCurrentUin())) {
                        methodHookParam.setResult(Boolean.FALSE);
                    }
                }
                break;
            case 18:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object[] objArr3 = methodHookParam.args;
                if (objArr3.length == 2) {
                    Object obj4 = objArr3[0];
                    AbstractC3056.m6668(-3540632557330910899L);
                    obj4.getClass();
                    if (!AbstractC4394.m8917(String.valueOf(((Long) obj4).longValue()), QQEnvTool.getCurrentUin())) {
                        methodHookParam.setResult(Boolean.FALSE);
                    }
                }
                break;
            case 19:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult((Object) null);
                break;
            case 20:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                try {
                    Object obj5 = methodHookParam.args[0];
                    AbstractC3056.m6668(-3540621987416395443L);
                    obj5.getClass();
                    int iIntValue = ((Integer) obj5).intValue();
                    Object obj6 = methodHookParam.thisObject;
                    try {
                        XposedHelpers.setIntField(obj6, AbstractC3056.m6668(-3540575889532407475L), iIntValue);
                        XposedHelpers.setObjectField(obj6, AbstractC3056.m6668(-3540576417813384883L), String.valueOf(iIntValue));
                        break;
                    } catch (NoSuchFieldError unused2) {
                    }
                    methodHookParam.setResult((Object) null);
                } catch (Exception unused3) {
                    return;
                }
                break;
            case 21:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.args[2] = Integer.MAX_VALUE;
                break;
            case 22:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(-1);
                break;
            case 23:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                methodHookParam.setResult(-1);
                break;
            case 25:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj7 = methodHookParam.args[0];
                AbstractC3056.m6668(-3540632557330910899L);
                obj7.getClass();
                long jLongValue = ((Long) obj7).longValue();
                if (jLongValue > 0) {
                    long j = jLongValue / 86400;
                    long j2 = (jLongValue % 86400) / 3600;
                    long j3 = (jLongValue % 3600) / 60;
                    long j4 = jLongValue % 60;
                    StringBuilder sb = new StringBuilder();
                    if (j > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(j);
                        sb2.append((char) 22825);
                        sb.append(sb2.toString());
                    }
                    if (j2 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(j2);
                        sb3.append((char) 26102);
                        sb.append(sb3.toString());
                    }
                    if (j3 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(j3);
                        sb4.append((char) 20998);
                        sb.append(sb4.toString());
                    }
                    if (j4 > 0 || sb.length() == 0) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(j4);
                        sb5.append((char) 31186);
                        sb.append(sb5.toString());
                    }
                    methodHookParam.setResult(sb.toString());
                } else {
                    methodHookParam.setResult(AbstractC3056.m6668(-3540596763073466035L));
                }
                break;
            case 29:
                Object obj8 = methodHookParam.args[0];
                if (AbstractC3056.m6668(-3540462927597555379L).equals((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462957662326451L), obj8))) {
                    C6155 c6155 = new C6155();
                    c6155.m11582(C6155.m11577((byte[]) AbstractC6313.m11826(byte[].class, AbstractC3056.m6668(-3540463296964742835L), obj8)));
                    JSONObject jSONObjectM11583 = c6155.m11583();
                    JSONObject jSONObject = jSONObjectM11583.getJSONObject(AbstractC3056.m6668(-3540463271194939059L)).getJSONObject(AbstractC3056.m6668(-3540463245425135283L));
                    if (jSONObject.getIntValue(AbstractC3056.m6668(-3540463271194939059L)) == 732 && jSONObject.getIntValue(AbstractC3056.m6668(-3540463245425135283L)) == 12) {
                        JSONObject jSONObject2 = jSONObjectM11583.getJSONObject(AbstractC3056.m6668(-3540463271194939059L)).getJSONObject(AbstractC3056.m6668(-3540463254015069875L)).getJSONObject(AbstractC3056.m6668(-3540463245425135283L));
                        String strValueOf = String.valueOf(jSONObject2.getIntValue(AbstractC3056.m6668(-3540463271194939059L)));
                        String string2 = jSONObject2.getString(AbstractC3056.m6668(-3540463228245266099L));
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(AbstractC3056.m6668(-3540463236835200691L)).getJSONObject(AbstractC3056.m6668(-3540463254015069875L));
                        PluginCallback.onTroopBanInfo(strValueOf, QQEnvTool.getUinFromUid(jSONObject3.getString(AbstractC3056.m6668(-3540463271194939059L))), QQEnvTool.getUinFromUid(string2), jSONObject3.getLong(AbstractC3056.m6668(-3540463245425135283L)).longValue());
                        break;
                    }
                }
                break;
        }
    }
}
