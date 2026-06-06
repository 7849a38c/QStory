package top.suzhelan.qstory.hook.item;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5948 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ Method f16137;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Class f16138;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Class f16139;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C5945 f16140;

    public C5948(C5945 c5945, Class cls, Class cls2, Method method) {
        this.f16140 = c5945;
        this.f16139 = cls;
        this.f16138 = cls2;
        this.f16137 = method;
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Method method;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        C5945 c5945 = this.f16140;
        if (c5945.f17374.booleanValue()) {
            try {
                Object obj = methodHookParam.args[0];
                AbstractC3056.m6668(-3540661913432379059L);
                obj.getClass();
                View view = (View) obj;
                Object tag = view.getTag();
                if (tag != null && this.f16139.isInstance(tag)) {
                    Object obj2 = methodHookParam.thisObject;
                    AbstractC3056.m6668(-3540625620958727859L);
                    obj2.getClass();
                    Object objM11266 = C5945.m11266(c5945, obj2, this.f16138);
                    if (objM11266 == null || (method = this.f16137) == null) {
                        return;
                    }
                    new Thread(new RunnableC5947(method, objM11266, tag, view, 0)).start();
                }
            } catch (Exception unused) {
            }
        }
    }
}
