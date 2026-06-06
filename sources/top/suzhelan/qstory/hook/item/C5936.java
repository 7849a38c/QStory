package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰楪哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5936 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5932 f16126;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16127;

    public /* synthetic */ C5936(C5932 c5932, int i) {
        this.f16127 = i;
        this.f16126 = c5932;
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f16127;
        C5932 c5932 = this.f16126;
        switch (i) {
            case 0:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5932.f17374.booleanValue()) {
                    Object[] objArr = methodHookParam.args;
                    if (objArr.length > 2) {
                        objArr[1] = 0L;
                        objArr[2] = 0L;
                    }
                }
                break;
            default:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5932.f17374.booleanValue()) {
                    Object[] objArr2 = methodHookParam.args;
                    if (objArr2.length > 6) {
                        objArr2[6] = 0;
                    }
                }
                break;
        }
    }
}
