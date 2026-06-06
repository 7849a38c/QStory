package p038;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p032.C6312;
import p035.C6335;
import p305.C8628;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6416 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        try {
            C6312 c6312M11821 = C6312.m11821(AbstractC6314.m11833(AbstractC3056.m6668(-3540531797398146739L)));
            String strM6668 = AbstractC3056.m6668(-3540463868195393203L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{View.class, Bundle.class};
            c1245.f3616 = Void.TYPE;
            m11798(c6312M11821.m11822(), new C6335(19));
        } catch (Exception unused) {
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540463769411145395L));
            C1245 c12452 = c6312M11820.f17407;
            c12452.f3616 = Boolean.TYPE;
            c12452.f3618 = new Class[]{Bundle.class};
            c6312M11820.f17407.f3617 = AbstractC3056.m6668(-3540507006846914227L);
            m11797(c6312M11820.m11822(), new C8628(28));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540531891887427251L);
    }
}
