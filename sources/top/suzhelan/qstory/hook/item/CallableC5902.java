package top.suzhelan.qstory.hook.item;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p175.AbstractC7734;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC5902 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f16074;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f16075;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16076;

    public /* synthetic */ CallableC5902(Object obj, XC_MethodHook.MethodHookParam methodHookParam, C5946 c5946) {
        this.f16076 = 1;
        this.f16075 = obj;
        this.f16074 = methodHookParam;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws ClassNotFoundException {
        int iIntValue;
        int i = this.f16076;
        Object obj = this.f16075;
        Object obj2 = this.f16074;
        switch (i) {
            case 0:
                C5919 c5919 = (C5919) obj2;
                for (Object obj3 : (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)) {
                    if (((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540515197349547699L), obj3)).intValue() == 9 && (iIntValue = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue()) != 1 && iIntValue != 100) {
                        c5919.m11256(obj, XposedHelpers.callMethod(obj3, AbstractC3056.m6668(-3540400036391440051L), new Object[0]));
                    }
                }
                break;
            case 1:
                XC_MethodHook.MethodHookParam methodHookParam = (XC_MethodHook.MethodHookParam) obj2;
                C5946.f16131 = obj;
                Object objectField = XposedHelpers.getObjectField(obj, AbstractC3056.m6668(-3540495212866719411L));
                String strM6668 = objectField instanceof String ? (String) objectField : null;
                if (strM6668 == null) {
                    strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                }
                Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, AbstractC3056.m6668(-3540570155751067315L), new Object[0]);
                AbstractC3056.m6668(-3540570104211459763L);
                objCallMethod.getClass();
                Context context = (Context) objCallMethod;
                try {
                    Intent intent = new Intent(context, (Class<?>) AbstractC6314.m11833(AbstractC3056.m6668(-3540489174142701235L)));
                    intent.putExtra(AbstractC3056.m6668(-3540488731761069747L), 2);
                    intent.putExtra(AbstractC3056.m6668(-3540637097111342771L), false);
                    intent.putExtra(AbstractC3056.m6668(-3540636959672389299L), strM6668);
                    intent.putExtra(AbstractC3056.m6668(-3540637436413759155L), -1);
                    intent.putExtra(AbstractC3056.m6668(-3540637380579184307L), true);
                    intent.putExtra(AbstractC3056.m6668(-3540636714859253427L), AbstractC3056.m6668(-3540636663319645875L));
                    intent.putExtra(AbstractC3056.m6668(-3540637320449642163L), AbstractC3056.m6668(-3540637268910034611L));
                    intent.putExtra(AbstractC3056.m6668(-3540637195895590579L), false);
                    intent.putExtra(AbstractC3056.m6668(-3540569532980809395L), false);
                    intent.putExtra(AbstractC3056.m6668(-3540569468556299955L), true);
                    intent.putExtra(AbstractC3056.m6668(-3540569386951921331L), AbstractC3056.m6668(-3540569318232444595L));
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                    XposedBridge.log(AbstractC3056.m6668(-3540569296757608115L));
                } catch (Exception e) {
                    XposedBridge.log(AbstractC3056.m6668(-3540569773498977971L) + e.getMessage());
                }
                break;
            default:
                Class<?> clsLoadClass = ((ClassLoader) obj2).loadClass(AbstractC3056.m6668(-3540522009167679155L));
                C6312 c6312M11821 = C6312.m11821(obj.getClass());
                c6312M11821.f17407.f3616 = clsLoadClass;
                Object objM11823 = c6312M11821.m11823(obj, new Object[0]);
                C6312 c6312M118212 = C6312.m11821(objM11823.getClass());
                String strM66682 = AbstractC3056.m6668(-3540522339880160947L);
                C1245 c1245 = c6312M118212.f17407;
                c1245.f3617 = strM66682;
                c1245.f3616 = String.class;
                AbstractC3065.m6835(AbstractC7734.m13018(), (String) c6312M118212.m11823(objM11823, new Object[0]));
                break;
        }
        return null;
        return null;
    }

    public /* synthetic */ CallableC5902(Object obj, int i, Object obj2) {
        this.f16076 = i;
        this.f16074 = obj;
        this.f16075 = obj2;
    }
}
