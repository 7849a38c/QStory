package p038;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import p032.AbstractC6310;
import p032.C6312;
import p035.C6335;
import p331.C8795;
import p336.AbstractC8801;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6389 extends AbstractC8801 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        try {
            m11797(AbstractC6310.m11817(AbstractC3056.m6668(-3540523271888064179L), AbstractC3056.m6668(-3540507006846914227L), Boolean.TYPE, new Class[]{Bundle.class}), new C6335(13));
        } catch (Exception unused) {
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540520797986901683L));
            String strM6668 = AbstractC3056.m6668(-3540523349197475507L);
            C1245 c1245 = c6312M11820.f17407;
            c1245.f3617 = strM6668;
            c1245.f3616 = Void.TYPE;
            c1245.f3618 = new Class[]{View.class, Bundle.class};
            m11797(c6312M11820.m11822(), new C6335(12));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540520892476182195L);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
