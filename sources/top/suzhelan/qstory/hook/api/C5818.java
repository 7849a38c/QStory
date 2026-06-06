package top.suzhelan.qstory.hook.api;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.api.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5818 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5817 f15950;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f15951;

    public /* synthetic */ C5818(C5817 c5817, int i) {
        this.f15951 = i;
        this.f15950 = c5817;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f15951;
        C5817 c5817 = this.f15950;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        switch (i) {
            case 0:
                C5817.m11174(c5817, methodHookParam);
                break;
            default:
                C5817.m11174(c5817, methodHookParam);
                break;
        }
    }
}
