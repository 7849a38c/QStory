package p339;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import top.suzhelan.qstory.hook.InjectHook;

/* JADX INFO: renamed from: 飘花落叶言苏世楪子哲兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8808 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ InjectHook f24794;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24795;

    public /* synthetic */ C8808(InjectHook injectHook, int i) {
        this.f24795 = i;
        this.f24794 = injectHook;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f24795;
        InjectHook injectHook = this.f24794;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        switch (i) {
            case 0:
                injectHook.injectOnce(methodHookParam);
                break;
            default:
                injectHook.injectOnce(methodHookParam);
                break;
        }
    }
}
