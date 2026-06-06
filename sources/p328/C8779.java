package p328;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.util.ArrayList;
import p026.AbstractC6292;
import p032.AbstractC6310;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(since = "弃用")
public class C8779 extends AbstractC6292 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f24731 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final CountDownTimerC8772 f24730 = new CountDownTimerC8772(this);

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        this.f24730.start();
        this.f24731.add(XposedBridge.hookMethod(AbstractC6310.m11810(ClassLoader.class, Class.class, AbstractC3056.m6668(-3540407848936951475L), new Class[]{String.class}), new C5811(this, 23)));
    }
}
