package p037;

import android.os.Bundle;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.util.HashMap;
import java.util.List;
import p026.AbstractC6294;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C6364 extends AbstractC6294 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final HashMap f17500 = new HashMap();

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        C6312 c6312M11821 = C6312.m11821(AbstractC6314.m11833(AbstractC3056.m6668(-3540464967707020979L)));
        Class[] clsArr = {Integer.TYPE, Object.class, List.class, Bundle.class};
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        XposedBridge.hookMethod(c6312M11821.m11822(), new C6360(this));
    }
}
