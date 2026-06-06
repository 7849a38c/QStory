package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5941 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5942 f16128;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16129;

    public /* synthetic */ C5941(C5942 c5942, int i) {
        this.f16129 = i;
        this.f16128 = c5942;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object result;
        int i = this.f16129;
        int i2 = 0;
        AbstractC3056.m6668(-3540643140130328243L);
        methodHookParam.getClass();
        switch (i) {
            case 0:
                if (this.f16128.f17374.booleanValue() && (result = methodHookParam.getResult()) != null) {
                    try {
                        try {
                            XposedHelpers.setIntField(result, AbstractC3056.m6668(-3540574369113984691L), 0);
                        } catch (NoSuchFieldError unused) {
                            XposedHelpers.setLongField(result, AbstractC3056.m6668(-3540574369113984691L), 0L);
                        }
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
            default:
                if (this.f16128.f17374.booleanValue()) {
                    Object obj = methodHookParam.args[1];
                    String str = obj instanceof String ? (String) obj : null;
                    Object result2 = methodHookParam.getResult();
                    ClassLoader classLoader = result2 instanceof ClassLoader ? (ClassLoader) result2 : null;
                    if (AbstractC4394.m8917(str, AbstractC3056.m6668(-3540627180031856307L)) && classLoader != null && !this.f16128.f16130) {
                        this.f16128.f16130 = true;
                        C5942 c5942 = this.f16128;
                        try {
                            Class clsFindClassIfExists = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540574570977447603L), classLoader);
                            if (clsFindClassIfExists != null) {
                                Method[] declaredMethods = clsFindClassIfExists.getDeclaredMethods();
                                AbstractC3056.m6668(-3540661110273494707L);
                                declaredMethods.getClass();
                                for (Method method : declaredMethods) {
                                    Class<?>[] parameterTypes = method.getParameterTypes();
                                    if (method.getReturnType().getName().equals(AbstractC3056.m6668(-3540572827220725427L)) && parameterTypes.length == 2) {
                                        Class<?> cls = parameterTypes[0];
                                        Class cls2 = Long.TYPE;
                                        if (AbstractC4394.m8917(cls, cls2) || AbstractC4394.m8917(parameterTypes[0], cls2)) {
                                            Class<?> cls3 = parameterTypes[1];
                                            Class cls4 = Boolean.TYPE;
                                            if (AbstractC4394.m8917(cls3, cls4) || AbstractC4394.m8917(parameterTypes[1], cls4)) {
                                                XposedBridge.hookMethod(method, new C5941(c5942, i2));
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Exception unused3) {
                            return;
                        }
                        break;
                    }
                }
                break;
        }
    }
}
