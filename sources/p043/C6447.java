package p043;

import android.view.View;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Method;
import p032.C6312;
import p035.AbstractC6336;
import p035.C6335;
import p331.C8795;
import p336.AbstractC8801;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6447 extends AbstractC8801 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM11822;
        if (AbstractC6336.f17459 > 5028) {
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540511314699112115L));
            String strM6668 = AbstractC3056.m6668(-3540511632526692019L);
            C1245 c1245 = c6312M11820.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{Object.class, View.class};
            methodM11822 = c6312M11820.m11822();
        } else {
            C6312 c6312M118202 = C6312.m11820(AbstractC3056.m6668(-3540511598166953651L));
            String strM66682 = AbstractC3056.m6668(-3540511632526692019L);
            C1245 c12452 = c6312M118202.f17407;
            c12452.f3617 = strM66682;
            c12452.f3618 = new Class[]{Object.class};
            methodM11822 = c6312M118202.m11822();
        }
        m11798(methodM11822, new C6335(this));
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
