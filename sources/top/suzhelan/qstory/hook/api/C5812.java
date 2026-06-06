package top.suzhelan.qstory.hook.api;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p010.AbstractC6151;
import p025.InterfaceC6288;
import p026.AbstractC6294;
import p028.C6297;
import p032.C6312;
import p035.AbstractC6336;
import p392.AbstractC9118;
import p392.AbstractC9121;
import p392.C9114;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.api.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/api/飘花落叶言子楪世苏兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世苏哲兰;", "L飘花落叶言世哲兰苏子楪/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5812 extends AbstractC6294 implements InterfaceC6288 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static int f15936;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public XC_MethodHook.Unhook f15937;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6297 f15938 = new C6297(AbstractC3056.m6668(-3540662471778127539L));

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final void m11172(C5812 c5812, XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Object obj = methodHookParam.thisObject;
            int i = C9114.f25483;
            C9114 c9114M14646 = C9114.m14646(obj.getClass());
            c9114M14646.f25484 = View.class;
            View view = (View) c9114M14646.m14649(obj);
            Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540511898814664371L));
            C9114 c9114M146462 = C9114.m14646(obj.getClass());
            c9114M146462.f25484 = clsM14655;
            Object objM14649 = c9114M146462.m14649(obj);
            if (objM14649 != null && view != null) {
                C6312 c6312M11821 = C6312.m11821(objM14649.getClass());
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Iterator it = ((ArrayList) C9114.m14648(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), c6312M11821.m11823(objM14649, new Object[0]))).iterator();
                AbstractC3056.m6668(-3540419780356099763L);
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC3056.m6668(-3540420287162240691L);
                    next.getClass();
                    if (((Integer) C9114.m14648(Integer.TYPE, AbstractC3056.m6668(-3540515197349547699L), next)).intValue() <= 2) {
                        c5812.m11173((ViewGroup) view);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            c5812.getExceptionCollectionToolInstance().m11799(e);
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        String strM6668 = AbstractC3056.m6668(-3540469073695755955L);
        Boolean bool = Boolean.FALSE;
        C6297 c6297 = this.f15938;
        if (((Boolean) c6297.m11807(bool, strM6668)).booleanValue()) {
            Object objM11807 = c6297.m11807(0, AbstractC3056.m6668(-3540469077990723251L));
            AbstractC3056.m6668(-3540660732316372659L);
            objM11807.getClass();
            f15936 = ((Number) objM11807).intValue();
            return;
        }
        int i = AbstractC6336.f17459;
        Class cls = Void.TYPE;
        if (i >= 12290) {
            C9122 c9122M14678 = C9122.m14678(AbstractC3056.m6668(-3540464967707020979L));
            c9122M14678.f25499 = AbstractC3056.m6668(-3540660646417026739L);
            c9122M14678.m14682(AbstractC9118.m14655(AbstractC3056.m6668(-3540660603467353779L)));
            c9122M14678.f25501 = cls;
            XposedBridge.hookMethod((Method) c9122M14678.m14683(), new C5813(this, 1));
            return;
        }
        C9122 c9122M14677 = C9122.m14677(AbstractC9118.m14655(AbstractC3056.m6668(-3540464967707020979L)));
        c9122M14677.m14682(Integer.TYPE, AbstractC9121.class, List.class, Bundle.class);
        c9122M14677.f25501 = cls;
        Member memberM14683 = c9122M14677.m14683();
        AbstractC3056.m6668(-3540660693661666995L);
        memberM14683.getClass();
        this.f15937 = XposedBridge.hookMethod((Method) memberM14683, new C5813(this, 0));
    }

    @Override // p025.InterfaceC6288
    public final void run() {
        C6297 c6297 = this.f15938;
        c6297.getClass();
        c6297.f17380 = new JSONObject();
        c6297.mo11802();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m11173(ViewGroup viewGroup) {
        AbstractC3056.m6668(-3540424028078755507L);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getClass().getName().equals(AbstractC3056.m6668(-3540469065105821363L))) {
                int id = childAt.getId();
                String strM6668 = AbstractC3056.m6668(-3540469073695755955L);
                Boolean bool = Boolean.TRUE;
                C6297 c6297 = this.f15938;
                c6297.m11803(bool, strM6668);
                c6297.m11803(Integer.valueOf(id), AbstractC3056.m6668(-3540469077990723251L));
                c6297.m11803(AbstractC6336.f17460, AbstractC3056.m6668(-3540467042176224947L));
                c6297.mo11802();
                if (this.f15937 != null) {
                    Object objM11807 = c6297.m11807(0, AbstractC3056.m6668(-3540469077990723251L));
                    AbstractC3056.m6668(-3540660732316372659L);
                    objM11807.getClass();
                    int iIntValue = ((Number) objM11807).intValue();
                    f15936 = iIntValue;
                    if (iIntValue == 0) {
                        f15936 = childAt.getId();
                    }
                    XC_MethodHook.Unhook unhook = this.f15937;
                    unhook.getClass();
                    unhook.unhook();
                }
                AbstractC6151.m11561(AbstractC3056.m6668(-3540660998604345011L));
                return;
            }
        }
    }
}
