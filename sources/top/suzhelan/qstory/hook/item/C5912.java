package top.suzhelan.qstory.hook.item;

import android.widget.FrameLayout;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5912 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5909 f16096;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16097;

    public /* synthetic */ C5912(C5909 c5909, int i) {
        this.f16097 = i;
        this.f16096 = c5909;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f16097) {
            case 3:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (this.f16096.f17374.booleanValue()) {
                    Object obj = methodHookParam.thisObject;
                    FrameLayout frameLayout = obj instanceof FrameLayout ? (FrameLayout) obj : null;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
                        break;
                    }
                }
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fa, code lost:
    
        if (top.suzhelan.qstory.hook.item.C5909.m11246() == null) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void beforeHookedMethod(de.robv.android.xposed.XC_MethodHook.MethodHookParam r8) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.C5912.beforeHookedMethod(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
    }
}
