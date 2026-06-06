package p037;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.android.AndroidClassLoadingStrategy;
import net.bytebuddy.implementation.FixedValue;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.matcher.ElementMatchers;
import p009.InterfaceC6149;
import p026.AbstractC6294;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6357 extends AbstractC6294 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static Method f17484;

    public C6357() {
        AbstractC3056.m6668(-3540462777273700019L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static Object m11914(Object obj, String str, int i, Callable callable) {
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        Class<?> declaringClass = f17484.getDeclaringClass();
        C6312 c6312M11821 = C6312.m11821(declaringClass);
        c6312M11821.f17407.f3616 = Void.TYPE;
        Method methodM11822 = c6312M11821.m11822();
        int i2 = AbstractC6336.f17459;
        try {
            return (i2 > 5028 ? i2 >= 6588 ? new ByteBuddy().subclass((Class) declaringClass).method(ElementMatchers.named(AbstractC3056.m6668(-3540462708554223283L))).intercept(FixedValue.value(str)).method(ElementMatchers.named(AbstractC3056.m6668(-3540525217508249267L))).intercept(FixedValue.value(str)).method(ElementMatchers.named(AbstractC3056.m6668(-3540530783785864883L))).intercept(FixedValue.value(Integer.valueOf(i))).method(ElementMatchers.is(methodM11822)).intercept(MethodCall.call(callable)).method(ElementMatchers.named(AbstractC3056.m6668(-3540525831688572595L))).intercept(FixedValue.value(Integer.valueOf(i))).make().load(declaringClass.getClassLoader(), new AndroidClassLoadingStrategy.Wrapping(AbstractC6336.f17458.getDir(AbstractC3056.m6668(-3540462682784419507L), 0))).getLoaded() : i2 >= 5844 ? new ByteBuddy().subclass((Class) declaringClass).method(ElementMatchers.named(AbstractC3056.m6668(-3540525217508249267L))).intercept(FixedValue.value(str)).method(ElementMatchers.named(AbstractC3056.m6668(-3540530783785864883L))).intercept(FixedValue.value(Integer.valueOf(i))).method(ElementMatchers.is(methodM11822)).intercept(MethodCall.call(callable)).method(ElementMatchers.named(AbstractC3056.m6668(-3540525831688572595L))).intercept(FixedValue.value(Integer.valueOf(i))).make().load(declaringClass.getClassLoader(), new AndroidClassLoadingStrategy.Wrapping(AbstractC6336.f17458.getDir(AbstractC3056.m6668(-3540462682784419507L), 0))).getLoaded() : new ByteBuddy().subclass((Class) declaringClass).method(ElementMatchers.returns((Class<?>) String.class)).intercept(FixedValue.value(str)).method(ElementMatchers.named(AbstractC3056.m6668(-3540530783785864883L))).intercept(FixedValue.value(Integer.valueOf(i))).method(ElementMatchers.is(methodM11822)).intercept(MethodCall.call(callable)).method(ElementMatchers.named(AbstractC3056.m6668(-3540525526745894579L))).intercept(FixedValue.value(Integer.valueOf(i))).make().load(declaringClass.getClassLoader(), new AndroidClassLoadingStrategy.Wrapping(AbstractC6336.f17458.getDir(AbstractC3056.m6668(-3540462682784419507L), 0))).getLoaded() : new ByteBuddy().subclass((Class) declaringClass).method(ElementMatchers.returns((Class<?>) String.class)).intercept(FixedValue.value(str)).method(ElementMatchers.returns((Class<?>) Integer.TYPE)).intercept(FixedValue.value(Integer.valueOf(i))).method(ElementMatchers.is(methodM11822)).intercept(MethodCall.call(callable)).make().load(declaringClass.getClassLoader(), new AndroidClassLoadingStrategy.Wrapping(AbstractC6336.f17458.getDir(AbstractC3056.m6668(-3540462682784419507L), 0))).getLoaded()).getDeclaredConstructor(clsM11833).newInstance(obj);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        f17484 = c3069.m6902(AbstractC3056.m6668(-3540462777273700019L));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        for (Method method : C3069.m6899(AbstractC3056.m6668(-3540462657014615731L))) {
            if (method.getDeclaringClass().getName().startsWith(AbstractC3056.m6668(-3540463099396247219L))) {
                c3069.m6900(method, AbstractC3056.m6668(-3540462777273700019L));
                return;
            }
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
    }
}
