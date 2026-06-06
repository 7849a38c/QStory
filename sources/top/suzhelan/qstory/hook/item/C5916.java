package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5916 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5907 f16099;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16100;

    public /* synthetic */ C5916(C5907 c5907, int i) {
        this.f16100 = i;
        this.f16099 = c5907;
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f16100;
        C5907 c5907 = this.f16099;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        switch (i) {
            case 0:
                if (c5907.f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
            case 1:
                if (c5907.f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
            case 2:
                if (c5907.f17374.booleanValue()) {
                    methodHookParam.setResult(0);
                }
                break;
            default:
                if (c5907.f17374.booleanValue()) {
                    methodHookParam.setResult(0);
                }
                break;
        }
    }
}
