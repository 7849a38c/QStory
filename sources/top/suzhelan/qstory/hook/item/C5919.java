package top.suzhelan.qstory.hook.item;

import android.view.View;
import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.List;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.view.main.itemview.C5564;
import p028.C6298;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p331.C8795;
import p336.AbstractC8801;
import p337.C8803;
import p337.C8804;
import p337.C8805;
import top.suzhelan.qstory.hook.api.C5815;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.C5820;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C5919 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C6298 f16103;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (AbstractC6336.f17459 > 8708) {
            C2632.m5294(AbstractC3056.m6668(-3540397154468384435L));
            return;
        }
        if (LocalDate.now().isAfter(LocalDate.of(2026, 7, 1))) {
            C2632.m5294(AbstractC3056.m6668(-3540397132993547955L));
            return;
        }
        if (this.f16103 == null) {
            this.f16103 = new C6298(AbstractC3056.m6668(-3540397090043874995L), AbstractC3056.m6668(-3540397077158973107L));
        }
        C5904 c5904 = new C5904(this, 0);
        C5820 c5820 = C5816.f15946;
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        C5816.f15943.add(new C5815(this, c5904));
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        String strM6668 = AbstractC3056.m6668(-3540396999849561779L);
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
        C6312 c6312M11821 = C6312.m11821(clsM118332);
        c6312M11821.f17407.f3616 = clsM11833;
        Method methodM11822 = c6312M11821.m11822();
        C6312 c6312M118212 = C6312.m11821(clsM118332);
        c6312M118212.f17407.f3616 = List.class;
        Method methodM118222 = c6312M118212.m11822();
        C6312 c6312M11820 = C6312.m11820(strM6668);
        String name = methodM118222.getName();
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3617 = name;
        c1245.f3616 = List.class;
        m11797(c6312M11820.m11822(), new C5564(this, methodM11822, clsM11833, 2));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540396755036425907L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 3);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11256(Object obj, Object obj2) {
        String uinFromUid = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
        long jLongValue = ((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540482937850187443L), obj)).longValue();
        int iIntValue = ((Integer) XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540485132578475699L), new Object[0])).intValue();
        if (iIntValue == 100 || iIntValue == 1) {
            uinFromUid = QQEnvTool.getUinFromUid(uinFromUid);
        }
        String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540478024407600819L), obj2);
        String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540397339151978163L), obj2);
        Integer num = (Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540397291907337907L), obj2);
        String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540397206007991987L), AbstractC6313.m11826(null, AbstractC3056.m6668(-3540397244662697651L), obj2));
        C8804 c8804 = new C8804();
        String.valueOf(jLongValue);
        C8803 c8803 = new C8803();
        c8803.f24778 = String.valueOf(jLongValue);
        c8803.f24780 = str2;
        c8803.f24781 = str;
        c8803.f24782 = num.intValue();
        c8803.f24779 = uinFromUid;
        C8805 c8805 = new C8805();
        c8805.f24788 = num.intValue();
        c8805.f24787 = str;
        c8805.f24786 = str2;
        c8805.f24785 = str3;
        c8805.f24784 = uinFromUid;
        c8805.f24791 = String.valueOf(jLongValue);
        new Thread(new RunnableC5901(this, c8804, c8803, c8805)).start();
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
