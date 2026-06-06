package p037;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.util.List;
import p010.AbstractC6151;
import p025.InterfaceC6288;
import p026.AbstractC6294;
import p028.C6297;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C6363 extends AbstractC6294 implements InterfaceC6288 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public XC_MethodHook.Unhook f17498;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6297 f17499 = new C6297(getClass().getSimpleName());

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        String strM6668 = AbstractC3056.m6668(-3540469073695755955L);
        Boolean bool = Boolean.FALSE;
        C6297 c6297 = this.f17499;
        if (((Boolean) c6297.m11807(bool, strM6668)).booleanValue()) {
            ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540469077990723251L))).getClass();
            return;
        }
        C6312 c6312M11821 = C6312.m11821(AbstractC6314.m11833(AbstractC3056.m6668(-3540464967707020979L)));
        Class[] clsArr = {Integer.TYPE, Object.class, List.class, Bundle.class};
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        this.f17498 = XposedBridge.hookMethod(c6312M11821.m11822(), new C5811(this, 21));
    }

    @Override // p025.InterfaceC6288
    public final void run() {
        C6297 c6297 = this.f17499;
        c6297.getClass();
        c6297.f17380 = new JSONObject();
        c6297.mo11802();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11915(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getClass().getName().equals(AbstractC3056.m6668(-3540469065105821363L))) {
                int id = childAt.getId();
                String strM6668 = AbstractC3056.m6668(-3540469073695755955L);
                Boolean bool = Boolean.TRUE;
                C6297 c6297 = this.f17499;
                c6297.m11803(bool, strM6668);
                c6297.m11803(Integer.valueOf(id), AbstractC3056.m6668(-3540469077990723251L));
                c6297.m11803(AbstractC6336.f17460, AbstractC3056.m6668(-3540467042176224947L));
                c6297.mo11802();
                if (this.f17498 != null) {
                    ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540469077990723251L))).getClass();
                    this.f17498.unhook();
                }
                AbstractC6151.m11561(AbstractC3056.m6668(-3540467153845374643L));
                return;
            }
        }
    }
}
