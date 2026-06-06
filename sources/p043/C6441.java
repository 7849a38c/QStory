package p043;

import com.bumptech.glide.AbstractC3056;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p331.C8795;
import p336.AbstractC8801;
import top.suzhelan.qstory.hook.api.C5815;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.C5820;
import top.suzhelan.qstory.hook.item.C5904;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6441 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Set f17670;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ExecutorService f17671 = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public HashMap f17672;

    public C6441() {
        AbstractC3056.m6668(-3540483375936851635L);
        AbstractC3056.m6668(-3540483311512342195L);
        this.f17672 = new HashMap();
        this.f17670 = new HashSet();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Set setM10020 = AbstractC5061.m10020(AbstractC3056.m6668(-3540483375936851635L));
        this.f17670 = setM10020;
        if (setM10020.size() == 0) {
            this.f17670.add(AbstractC3056.m6668(-3540484673016975027L));
            this.f17670.add(AbstractC3056.m6668(-3540484642952203955L));
        }
        this.f17672 = AbstractC5061.m10023(AbstractC3056.m6668(-3540483311512342195L));
        AbstractC5061.m10015(AbstractC3056.m6668(-3540483311512342195L), this.f17672);
        AbstractC5061.m10014(AbstractC3056.m6668(-3540483375936851635L), this.f17670);
        C5904 c5904 = new C5904(this, 3);
        C5820 c5820 = C5816.f15946;
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        C5816.f15943.add(new C5815(this, c5904));
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return c8795.f24756.intValue() >= 2;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 2;
    }
}
