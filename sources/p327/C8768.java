package p327;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6292;
import p032.AbstractC6314;
import top.suzhelan.qstory.hook.item.chat.C5861;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子兰楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世哲子兰楪/飘花落叶言子楪世哲兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世哲苏兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8768 extends AbstractC6292 {
    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540599657881423539L));
        Method[] declaredMethods = clsM11833.getDeclaredMethods();
        AbstractC3056.m6668(-3540661110273494707L);
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            method.setAccessible(true);
            if (method.getParameterTypes().length >= 6 && AbstractC4394.m8917(method.getParameterTypes()[0], File.class)) {
                XposedBridge.hookMethod(method, new C5861(clsM11833, 1));
            }
        }
    }
}
