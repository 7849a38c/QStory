package top.suzhelan.qstory.hook.item.chat;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪世兰苏哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5843 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        try {
            Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540522790851727027L)).getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            Method method = null;
            boolean z = false;
            for (Method method2 : declaredMethods) {
                Class<?> returnType = method2.getReturnType();
                Class cls = Boolean.TYPE;
                if (AbstractC4394.m8917(returnType, cls) && Arrays.equals(method2.getParameterTypes(), new Class[]{cls})) {
                    if (z) {
                        throw new IllegalArgumentException(AbstractC3056.m6668(-3540584440812293811L));
                    }
                    z = true;
                    method = method2;
                }
            }
            if (!z) {
                throw new NoSuchElementException(AbstractC3056.m6668(-3540586987727900339L));
            }
            XposedBridge.hookMethod(method, new C5811(this, 13));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
