package p037;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import p026.AbstractC6294;
import p032.AbstractC6314;
import top.suzhelan.qstory.hook.item.C5906;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6356 extends AbstractC6294 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        XposedHelpers.findAndHookMethod(AbstractC3056.m6668(-3540463211065396915L), classLoader, AbstractC3056.m6668(-3540463679216832179L), new Object[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540463653447028403L)), new C5906(29)});
    }
}
