package p043;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import p331.C8795;
import p336.AbstractC8801;
import top.suzhelan.qstory.hook.api.C5815;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.C5820;
import top.suzhelan.qstory.hook.item.C5904;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6445 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Set f17682;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ExecutorService f17683 = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public HashMap f17684;

    public C6445() {
        AbstractC3056.m6668(-3540483375936851635L);
        AbstractC3056.m6668(-3540483311512342195L);
        this.f17684 = new HashMap();
        this.f17682 = new HashSet();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Set setM10020 = AbstractC5061.m10020(AbstractC3056.m6668(-3540483375936851635L));
        this.f17682 = setM10020;
        if (setM10020.size() == 0) {
            this.f17682.add(AbstractC3056.m6668(-3540484673016975027L));
            this.f17682.add(AbstractC3056.m6668(-3540484642952203955L));
        }
        this.f17684 = AbstractC5061.m10023(AbstractC3056.m6668(-3540483311512342195L));
        m11941();
        C5904 c5904 = new C5904(this, 2);
        C5820 c5820 = C5816.f15946;
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        C5816.f15943.add(new C5815(this, c5904));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540483290037505715L) + AbstractC5061.m10021() + AbstractC3056.m6668(-3540483375936851635L) + AbstractC3056.m6668(-3540485931442392755L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC5532(this);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11941() {
        AbstractC5061.m10015(AbstractC3056.m6668(-3540483311512342195L), this.f17684);
        AbstractC5061.m10014(AbstractC3056.m6668(-3540483375936851635L), this.f17682);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return true;
    }
}
