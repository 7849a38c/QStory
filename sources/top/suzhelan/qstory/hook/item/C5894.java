package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世苏楪哲兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5894 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            if (AbstractC6336.f17459 >= 6792) {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3540624280928931507L)).getMethod(AbstractC3056.m6668(-3540624572986707635L), Object.class), new C5883(this, 0));
                return;
            }
            try {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3540624280928931507L)).getMethod(AbstractC3056.m6668(-3540624830684745395L), classLoader.loadClass(AbstractC3056.m6668(-3540625023958273715L))), new C5883(this, 1));
            } catch (Exception unused) {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3540624280928931507L)).getDeclaredMethod(AbstractC3056.m6668(-3540624830684745395L), Object.class), new C5883(this, 2));
            }
        } catch (Exception unused2) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507560897695411L);
    }
}
