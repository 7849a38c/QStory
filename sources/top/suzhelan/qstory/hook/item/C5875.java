package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import p392.C9114;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5875 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5871 f16045;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16046;

    public /* synthetic */ C5875(C5871 c5871, int i) {
        this.f16046 = i;
        this.f16045 = c5871;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f16046;
        C5871 c5871 = this.f16045;
        switch (i) {
            case 0:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5871.f17374.booleanValue()) {
                    Object obj = methodHookParam.thisObject;
                    try {
                        C9114.m14647(obj, AbstractC3056.m6668(-3540530307044495027L), Boolean.FALSE);
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        C9114.m14647(obj, AbstractC3056.m6668(-3540443488575573683L), Boolean.FALSE);
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        C9114.m14647(obj, AbstractC3056.m6668(-3540633824346263219L), Boolean.FALSE);
                    } catch (Exception unused3) {
                        return;
                    }
                    break;
                }
                break;
            case 1:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5871.f17374.booleanValue()) {
                    Object obj2 = methodHookParam.args[0];
                    try {
                        C9122 c9122M14679 = C9122.m14679(obj2);
                        c9122M14679.f25499 = AbstractC3056.m6668(-3540633832936197811L);
                        c9122M14679.m14680(obj2, new Object[0]);
                    } catch (Exception unused4) {
                        return;
                    }
                    break;
                }
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f16046) {
            case 2:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (this.f16045.f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                    break;
                }
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }
}
