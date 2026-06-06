package top.suzhelan.qstory.hook.item.chat;

import android.app.Activity;
import android.content.Intent;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5845 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5844 f16003;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16004;

    public /* synthetic */ C5845(C5844 c5844, int i) {
        this.f16004 = i;
        this.f16003 = c5844;
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Intent intent;
        int i = this.f16004;
        C5844 c5844 = this.f16003;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        switch (i) {
            case 0:
                if (c5844.f17374.booleanValue()) {
                    methodHookParam.setResult(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (c5844.f17374.booleanValue()) {
                    Object obj = methodHookParam.thisObject;
                    Activity activity = obj instanceof Activity ? (Activity) obj : null;
                    if (activity != null && (intent = activity.getIntent()) != null) {
                        intent.putExtra(AbstractC3056.m6668(-3540584062855171763L), true);
                        break;
                    }
                }
                break;
        }
    }
}
