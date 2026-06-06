package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6293;
import p035.AbstractC6340;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世苏兰楪哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5890 extends AbstractC6293 {
    @Override // p026.AbstractC6296
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3937615941064721831L);
        classLoader.getClass();
        try {
            if (AbstractC6340.f17461 >= 6792) {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3937752611219047847L)).getMethod(AbstractC3056.m6668(-3937752353521010087L), Object.class), new C5891(this, 0));
                return;
            }
            try {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3937752611219047847L)).getMethod(AbstractC3056.m6668(-3937752061463233959L), classLoader.loadClass(AbstractC3056.m6668(-3937752314866304423L))), new C5891(this, 1));
            } catch (Exception unused) {
                XposedBridge.hookMethod(classLoader.loadClass(AbstractC3056.m6668(-3937752611219047847L)).getDeclaredMethod(AbstractC3056.m6668(-3937752061463233959L), Object.class), new C5891(this, 2));
            }
        } catch (Exception unused2) {
        }
    }

    @Override // p026.AbstractC6293
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11178() {
        return AbstractC3056.m6668(-3937568941237601703L);
    }
}
