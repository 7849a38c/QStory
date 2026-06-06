package p010;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.provider.Settings;
import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.compose.material.ripple.RunnableC1107;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.bean.GroupMemberInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import p035.AbstractC6336;
import p087.C7073;
import p087.C7131;
import p175.AbstractC7734;
import p316.C8672;
import p346.AbstractC8847;
import p346.C8845;
import p349.C8861;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言世兰子苏哲楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6152 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f16775;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16776;

    public /* synthetic */ RunnableC6152(String str, int i) {
        this.f16776 = i;
        this.f16775 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zCanDrawOverlays;
        int i = this.f16776;
        String str = this.f16775;
        switch (i) {
            case 0:
                Context context = AbstractC6336.f17458;
                try {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                    if (AbstractC7734.m13018() != null) {
                        try {
                            Toast toast = AbstractC6151.f16771;
                            if (toast != null) {
                                toast.cancel();
                            }
                            Context contextM13018 = AbstractC7734.m13018();
                            if (contextM13018 == null) {
                                contextM13018 = context;
                            }
                            Toast toast2 = new Toast(contextM13018);
                            AbstractC6151.f16771 = toast2;
                            toast2.setGravity(48, 0, AbstractC6151.m11562(contextM13018, 80.0f));
                            AbstractC6151.f16771.setDuration(0);
                            AbstractC6151.f16771.setView(AbstractC6151.m11563(contextM13018, str));
                            AbstractC6151.f16771.show();
                            return;
                        } catch (Exception unused2) {
                            Toast.makeText(context, str, 0).show();
                            return;
                        }
                    }
                    try {
                        zCanDrawOverlays = Settings.canDrawOverlays(context);
                    } catch (Exception unused3) {
                        zCanDrawOverlays = false;
                    }
                    if (!zCanDrawOverlays) {
                        Toast.makeText(context, str, 0).show();
                        return;
                    }
                    Handler handler = AbstractC6151.f16774;
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService(AbstractC3056.m6668(-3540449256716652211L));
                        if (windowManager == null) {
                            Toast.makeText(context, str, 0).show();
                            return;
                        }
                        WeakReference weakReference = AbstractC6151.f16773;
                        if (weakReference != null && weakReference.get() != null) {
                            try {
                                windowManager.removeView((View) AbstractC6151.f16773.get());
                                break;
                            } catch (Exception unused4) {
                            }
                        }
                        RunnableC1107 runnableC1107 = AbstractC6151.f16772;
                        if (runnableC1107 != null) {
                            handler.removeCallbacks(runnableC1107);
                        }
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        layoutParams.type = 2038;
                        layoutParams.flags = 168;
                        layoutParams.format = -3;
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                        layoutParams.gravity = 49;
                        layoutParams.y = AbstractC6151.m11562(context, 80.0f);
                        layoutParams.windowAnimations = R.style.Animation.Toast;
                        LinearLayout linearLayoutM11563 = AbstractC6151.m11563(context, str);
                        windowManager.addView(linearLayoutM11563, layoutParams);
                        AbstractC6151.f16773 = new WeakReference(linearLayoutM11563);
                        RunnableC1107 runnableC11072 = new RunnableC1107(windowManager, 16);
                        AbstractC6151.f16772 = runnableC11072;
                        handler.postDelayed(runnableC11072, 3000L);
                        return;
                    } catch (Exception unused5) {
                        Toast.makeText(context, str, 0).show();
                        return;
                    }
                    break;
                } catch (Exception unused6) {
                    return;
                }
                return;
            case 1:
                C8845.m14476(str);
                return;
            case 2:
                ArrayList arrayList = new ArrayList();
                for (GroupMemberInfo groupMemberInfo : C8845.m14476(str)) {
                    if (groupMemberInfo.IsAdmin) {
                        arrayList.add(groupMemberInfo.UserUin);
                    }
                }
                AbstractC8847.m14485(str, arrayList);
                AbstractC8847.m14486(str);
                return;
            case 3:
                C9111 c9111 = C8845.f24951;
                Set set = C8845.f24950;
                try {
                    try {
                        C8845.f24952.getClass();
                        String strM14480 = C8845.m14480(str);
                        C7131 c7131 = C7131.f19093;
                        Map linkedHashMap = (Map) c9111.m14640(strM14480, C8672.m14353(new C7073(c7131, c7131, 1)));
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        Iterator it = C8845.m14476(str).iterator();
                        AbstractC3056.m6668(-3540419780356099763L);
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            AbstractC3056.m6668(-3540420287162240691L);
                            next.getClass();
                            GroupMemberInfo groupMemberInfo2 = (GroupMemberInfo) next;
                            String str2 = groupMemberInfo2.NickName;
                            String str3 = groupMemberInfo2.UserUin;
                            AbstractC3056.m6668(-3540781953473334963L);
                            str3.getClass();
                            if (C8845.m14481(str2, str3)) {
                                linkedHashMap.put(groupMemberInfo2.UserUin, groupMemberInfo2.NickName);
                            }
                        }
                        c9111.m14638(linkedHashMap, C8845.m14480(str));
                        String strConcat = C8845.m14480(str).concat(AbstractC3056.m6668(-3540417710181863091L));
                        String str4 = new SimpleDateFormat(AbstractC3056.m6668(-3540413393739730611L), Locale.getDefault()).format(new Date());
                        AbstractC3056.m6668(-3540781919113596595L);
                        str4.getClass();
                        c9111.m14638(str4, strConcat);
                        break;
                    } catch (Exception e) {
                        String strM6668 = AbstractC3056.m6668(-3540782769517121203L);
                        String str5 = AbstractC6154.f16778;
                        AbstractC6154.m11574(strM6668, e.toString(), e, true);
                        break;
                    }
                    set.remove(str);
                    return;
                } catch (Throwable th) {
                    set.remove(str);
                    throw th;
                }
            default:
                try {
                    JSONObject jSONObjectM10039 = AbstractC5061.m10039();
                    jSONObjectM10039.put(AbstractC3056.m6668(-3540785788879130291L), QQEnvTool.getCurrentUin());
                    jSONObjectM10039.put(AbstractC3056.m6668(-3540785771699261107L), QQEnvTool.getCurrentAccountNickName());
                    Pair pairM8323 = AbstractC3932.m8323();
                    if (pairM8323 != null) {
                        jSONObjectM10039.put(AbstractC3056.m6668(-3540785715864686259L), pairM8323.first);
                        jSONObjectM10039.put(AbstractC3056.m6668(-3540785720159653555L), pairM8323.second);
                    }
                    if (str.length() > 0) {
                        jSONObjectM10039.put(AbstractC3056.m6668(-3540785672915013299L), str);
                        jSONObjectM10039.put(AbstractC3056.m6668(-3540785634260307635L), AbstractC3056.m6668(-3540785621375405747L));
                    }
                    C8861.m14503().m14492(jSONObjectM10039).execute();
                    return;
                } catch (Exception e2) {
                    AbstractC6154.m11574(AbstractC3056.m6668(-3540783911978421939L), e2.toString(), e2, true);
                    return;
                }
        }
    }
}
