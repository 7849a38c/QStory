package p037;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import p026.AbstractC6294;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6358 extends AbstractC6294 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static String f17485 = AbstractC3056.m6668(-3540466389341195955L);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static String f17486 = AbstractC3056.m6668(-3540466389341195955L);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static Long f17487;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540470439495356083L));
        String strM6668 = AbstractC3056.m6668(-3540470701488361139L);
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3617 = strM6668;
        c1245.f3618 = new Class[]{String.class, String.class};
        XposedBridge.hookMethod(c6312M11820.m11822(), new C6353(7));
    }
}
