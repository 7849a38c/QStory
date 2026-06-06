package p251;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.animation.core.InterfaceC0335;
import androidx.compose.foundation.text.selection.C0916;
import com.alibaba.fastjson2.AbstractC2904;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.android.dex.DexException;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.util.C3770;
import de.robv.android.xposed.XC_MethodHook;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.C5175;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4387;
import lin.xposed.hook.javaplugin.view.C5546;
import lin.xposed.hook.javaplugin.view.C5548;
import p010.C6155;
import p010.InterfaceC6156;
import p010.InterfaceC6158;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p037.C6357;
import p075.C6957;
import p175.AbstractC7734;
import p217.AbstractC7964;
import p217.InterfaceC7958;
import p257.C8204;
import p319.C8693;
import p321.C8716;
import p324.C8741;
import p324.C8745;
import p324.CallableC8744;
import p330.C8787;
import p330.C8789;
import p330.C8791;
import p330.C8793;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏哲世.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8173 implements InterfaceC7958, InterfaceC6158, InterfaceC6156, InterfaceC6290, InterfaceC0335 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22540;

    public /* synthetic */ C8173(int i) {
        this.f22540 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static /* synthetic */ void m13636(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m13637(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new RuntimeException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m13638(int i, Object obj, Object obj2, String str) {
        throw new JSONException(str + obj + obj2 + i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m13639(Object obj, String str) {
        throw new DexException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m13640(Object obj, String str) {
        throw new DexException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static /* synthetic */ void m13641(String str, Object obj, Object obj2, Object obj3) {
        throw new JSONException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m13642(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static /* synthetic */ void m13643(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static /* synthetic */ void m13644(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static /* synthetic */ void m13645(String str, Object obj, Throwable th) {
        throw new JSONException(str + obj, th);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static /* synthetic */ void m13646(StringBuilder sb, int i) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.compose.animation.core.InterfaceC0335
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public float mo850(float f) {
        return (float) Math.sin((float) ((((double) f) * 3.141592653589793d) / 2.0d));
    }

    @Override // p217.InterfaceC7958
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo13411(AbstractC7964 abstractC7964, View view, int i) {
        AbstractC3056.m6668(-3540562957385879219L);
        AbstractC3056.m6668(-3540420927112367795L);
        C8741 c8741 = (C8741) abstractC7964.f22043.get(i);
        int i2 = 2;
        C0916 c0916 = new C0916(abstractC7964, i, i2);
        AbstractC3056.m6668(-3540561604471180979L);
        c8741.getClass();
        AbstractC3056.m6668(-3540562102687387315L);
        Activity activityM13018 = AbstractC7734.m13018();
        if (activityM13018 == null) {
            return true;
        }
        ImageView imageView = new ImageView(activityM13018);
        int iM6267 = AbstractC2904.m6267(activityM13018, 40.0f);
        imageView.setPadding(iM6267, iM6267, iM6267, 0);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(c8741.f24647)).m6554()).m6744(imageView);
        int color = AbstractC6336.f17458.getColor(R.color.warning);
        C8204 c8204M13711 = C8204.m13711(AbstractC3056.m6668(-3540562012493074099L), AbstractC3056.m6668(-3540562033967910579L));
        c8204M13711.f22616 = new C8693(imageView, 0);
        c8204M13711.mo13703();
        c8204M13711.mo13701(AbstractC3056.m6668(-3540509519402782387L), new C5546(c8741, i2, c0916));
        C3770 c3770 = new C3770();
        c3770.f11737 = color;
        c3770.f11736 = true;
        c8204M13711.f22624 = c3770;
        c8204M13711.mo13703();
        String strM6668 = AbstractC3056.m6668(-3540436273030516403L);
        C5548 c5548 = new C5548(5);
        c8204M13711.f22629 = strM6668;
        c8204M13711.f22622 = c5548;
        c8204M13711.mo13703();
        return true;
    }

    @Override // p010.InterfaceC6156
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo8631(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = 1;
        switch (this.f22540) {
            case 14:
                methodHookParam.setResult(Boolean.FALSE);
                break;
            case 15:
            default:
                HashMap map = C8793.f24749;
                C8793.f24749.remove((Activity) methodHookParam.thisObject);
                System.gc();
                break;
            case 16:
                List list = C8716.f24581;
                try {
                    Object obj = methodHookParam.thisObject;
                    View view = obj instanceof View ? (View) obj : null;
                    if (view != null) {
                        view.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = 0;
                            layoutParams.height = 0;
                            view.setLayoutParams(layoutParams);
                        }
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 17:
                List list2 = C8716.f24581;
                methodHookParam.setResult(Boolean.TRUE);
                break;
            case 18:
                List list3 = C8716.f24581;
                Object obj2 = methodHookParam.args[0];
                if (obj2 != null) {
                    String[] strArr = {AbstractC3056.m6668(-3540556149862715059L), AbstractC3056.m6668(-3540556098323107507L), AbstractC3056.m6668(-3540556609424215731L), AbstractC3056.m6668(-3540556544999706291L), AbstractC3056.m6668(-3540556459100360371L), AbstractC3056.m6668(-3540556420445654707L)};
                    for (int i2 = 0; i2 < 6; i2++) {
                        String str = strArr[i2];
                        String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                        try {
                            Field declaredField = obj2.getClass().getDeclaredField(str);
                            declaredField.setAccessible(true);
                            declaredField.set(obj2, strM6668);
                        } catch (Throwable unused2) {
                        }
                    }
                    break;
                }
                break;
            case 19:
                C6957 c6957 = C8745.f24651;
                Object objM11825 = AbstractC6313.m11825(List.class, methodHookParam.args[0]);
                AbstractC3056.m6668(-3540568188656045747L);
                objM11825.getClass();
                List listM8901 = AbstractC4387.m8901(objM11825);
                Object objM118252 = AbstractC6313.m11825(AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L)), listM8901.get(0));
                AbstractC3056.m6668(-3540561028945563315L);
                objM118252.getClass();
                Object objM11914 = C6357.m11914(objM118252, AbstractC3056.m6668(-3540518448639790771L), R.mipmap.ic_launcher_round, new CallableC8744(objM118252, i));
                objM11914.getClass();
                listM8901.add(0, objM11914);
                break;
            case 20:
                Object[] objArr = methodHookParam.args;
                Object obj3 = objArr[0];
                if (obj3 != null) {
                    if (obj3 instanceof Integer) {
                        if (((Integer) obj3).intValue() == 1003) {
                            methodHookParam.args[0] = 2333;
                        }
                    } else if (((Integer) objArr[1]).intValue() == 1003) {
                        methodHookParam.args[1] = 2333;
                    }
                    break;
                }
                break;
            case 21:
                if (AbstractC3056.m6668(-3540405319201214131L).equals(methodHookParam.args[0]) && ((Integer) methodHookParam.args[1]).intValue() == 2333) {
                    methodHookParam.args[1] = 1003;
                    break;
                }
                break;
            case 22:
                if (AbstractC3056.m6668(-3540405448050233011L).equals((String) methodHookParam.args[0])) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
                break;
            case 23:
                methodHookParam.setResult(Boolean.FALSE);
                break;
            case 24:
                HashMap map2 = C8791.f24745;
                C8791.f24745.remove((Activity) methodHookParam.thisObject);
                System.gc();
                break;
            case 25:
                HashMap map3 = C8789.f24741;
                C8789.f24741.remove((Activity) methodHookParam.thisObject);
                System.gc();
                break;
            case 26:
                HashMap map4 = C8787.f24739;
                C8787.m14442((Activity) methodHookParam.thisObject, false);
                break;
            case 27:
                HashMap map5 = C8787.f24739;
                C8787.f24739.remove((Activity) methodHookParam.thisObject);
                System.gc();
                break;
        }
    }

    @Override // p010.InterfaceC6158
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public Object mo10831(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f22540) {
            case 13:
                Object[] objArr = methodHookParam.args;
                AbstractC3056.m6668(-3540608187686473395L);
                objArr.getClass();
                Object objM8855 = AbstractC4346.m8855(objArr);
                AbstractC3056.m6668(-3540563940933390003L);
                objM8855.getClass();
                C6155 c6155 = new C6155();
                c6155.m11582(AbstractC4343.m8802((ArrayList) objM8855));
                Object objM11583 = c6155.m11583();
                String[] strArr = {AbstractC3056.m6668(-3540463254015069875L), AbstractC3056.m6668(-3540463245425135283L), AbstractC3056.m6668(-3540564207221362355L), AbstractC3056.m6668(-3540463236835200691L), AbstractC3056.m6668(-3540463271194939059L)};
                int i = 0;
                while (true) {
                    if (i < 5) {
                        String str = strArr[i];
                        if (objM11583 instanceof JSONObject) {
                            objM11583 = ((JSONObject) objM11583).get(str);
                            i++;
                        } else {
                            objM11583 = null;
                        }
                    }
                }
                if ((objM11583 != null ? objM11583.toString() : null) != null) {
                    return null;
                }
                return C5175.f14739;
            default:
                return null;
        }
    }
}
