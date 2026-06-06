package p038;

import android.view.View;
import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import p026.AbstractC6289;
import p028.C6297;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6373 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String[] f17511 = {AbstractC3056.m6668(-3540513277499166387L), AbstractC3056.m6668(-3540513286089100979L), AbstractC3056.m6668(-3540513629686484659L), AbstractC3056.m6668(-3540513543787138739L), AbstractC3056.m6668(-3540513999053672115L)};

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6297 f17512 = new C6297(AbstractC3056.m6668(-3540526634847456947L));

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540513754240536243L));
        c6312M11820.f17407.f3617 = AbstractC3056.m6668(-3540516765012610739L);
        String[] strArr = this.f17511;
        Class[] clsArr = new Class[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            clsArr[i] = AbstractC6314.m11833(strArr[i]);
        }
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        m11798(c6312M11820.m11822(), new C2358(this, 16));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540526467343732403L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 16);
    }
}
