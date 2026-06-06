package p328;

import android.text.TextUtils;
import android.view.View;
import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p028.C6298;
import p032.AbstractC6313;
import p035.AbstractC6336;
import p042.RunnableC6439;
import p331.C8795;
import p336.AbstractC8801;
import top.suzhelan.qstory.hook.api.C5815;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.C5820;
import top.suzhelan.qstory.hook.item.C5904;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8781 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C6298 f24732;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (AbstractC6336.f17459 >= 5626) {
            return;
        }
        this.f24732 = new C6298(AbstractC3056.m6668(-3540407681433226931L), AbstractC3056.m6668(-3540397077158973107L));
        C5904 c5904 = new C5904(this, 4);
        C5820 c5820 = C5816.f15946;
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        C5816.f15943.add(new C5815(this, c5904));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540407788807409331L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC5532(18);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m14441(Object obj, Object obj2) {
        long j;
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
        if (num.intValue() == 1) {
            if (!((Boolean) this.f24732.m11807(Boolean.TRUE, AbstractC3056.m6668(-3540396888180412083L))).booleanValue()) {
                return;
            }
        }
        if (num.intValue() == 32) {
            if (!((Boolean) this.f24732.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540408162469564083L))).booleanValue()) {
                return;
            }
        }
        if (num.intValue() == 1024) {
            if (!((Boolean) this.f24732.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540396832345837235L))).booleanValue()) {
                return;
            }
        }
        String str4 = (String) this.f24732.m11807(null, AbstractC3056.m6668(-3540398850980466355L));
        if (str4 != null) {
            j = -3540498958078201523L;
            if (uinFromUid.matches(str4.replace(AbstractC3056.m6668(-3540445567339744947L), AbstractC3056.m6668(-3540498958078201523L)))) {
                return;
            }
        } else {
            j = -3540498958078201523L;
        }
        String strM160 = (String) this.f24732.m11807(null, AbstractC3056.m6668(-3540398769376087731L));
        if (!TextUtils.isEmpty(strM160)) {
            if (strM160.endsWith(AbstractC3056.m6668(-3540397725699034803L))) {
                strM160 = AbstractC0053.m160(1, 0, strM160);
            }
            String[] strArrSplit = strM160.split(AbstractC3056.m6668(-3540397734288969395L));
            if (strArrSplit != null) {
                for (String str5 : strArrSplit) {
                    if (str3.contains(str5)) {
                        return;
                    }
                }
            }
        }
        if (((Boolean) this.f24732.m11807(Boolean.TRUE, AbstractC3056.m6668(-3540396913950215859L))).booleanValue() && (num.intValue() == 1 || num.intValue() == 32)) {
            String str6 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492309468827315L), obj);
            String str7 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492206389612211L), obj);
            StringBuilder sb = new StringBuilder();
            AbstractC6133.m11544(-3540408076570218163L, sb, str6);
            AbstractC6133.m11544(-3540526136631250611L, sb, uinFromUid);
            AbstractC6133.m11544(-3540408033620545203L, sb, str7);
            sb.append(AbstractC3056.m6668(-3540526136631250611L));
            sb.append(jLongValue);
            sb.append(AbstractC3056.m6668(-3540524461594005171L));
            AbstractC6151.m11561(sb.toString());
        }
        RunnableC6439 runnableC6439 = new RunnableC6439();
        runnableC6439.f17663 = str;
        runnableC6439.f17659 = str2;
        runnableC6439.f17660 = uinFromUid;
        runnableC6439.f17661 = String.valueOf(jLongValue);
        runnableC6439.f17662 = num.intValue();
        if (num.intValue() == 32) {
            runnableC6439.f17658 = str3.replace(AbstractC3056.m6668(-3540482418159144627L), AbstractC3056.m6668(j));
        }
        new Thread(new RunnableC8778(this, uinFromUid, jLongValue, str, str2, num, str3)).start();
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
