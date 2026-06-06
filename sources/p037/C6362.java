package p037;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.util.ArrayList;
import java.util.HashMap;
import p026.AbstractC6294;
import p032.AbstractC6314;
import p032.C6312;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6362 extends AbstractC6294 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (AbstractC6557.m12012()) {
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540513754240536243L));
            c6312M11820.f17407.f3617 = AbstractC3056.m6668(-3540516765012610739L);
            c6312M11820.f17407.f3618 = new Class[]{Long.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L)), ArrayList.class, HashMap.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))};
            XposedBridge.hookMethod(c6312M11820.m11822(), new C6353(3));
        }
    }
}
