package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5883 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5894 f16057;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16058;

    public /* synthetic */ C5883(C5894 c5894, int i) {
        this.f16058 = i;
        this.f16057 = c5894;
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f16058;
        C5894 c5894 = this.f16057;
        switch (i) {
            case 0:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5894.f17374.booleanValue()) {
                    Object[] objArr = methodHookParam.args;
                    AbstractC3056.m6668(-3540608187686473395L);
                    objArr.getClass();
                    if (objArr.length != 0) {
                        try {
                            Object obj = methodHookParam.args[0];
                            Field declaredField = obj.getClass().getDeclaredField(AbstractC3056.m6668(-3540624332468539059L));
                            Field declaredField2 = obj.getClass().getDeclaredField(AbstractC3056.m6668(-3540446104210656947L));
                            declaredField.setAccessible(true);
                            declaredField2.setAccessible(true);
                            declaredField.set(obj, 0);
                            declaredField2.set(obj, 0);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    }
                }
                break;
            case 1:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5894.f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
            default:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (c5894.f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
        }
    }
}
