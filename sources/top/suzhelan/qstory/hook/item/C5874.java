package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p000.AbstractC6084;
import p026.AbstractC6289;
import p032.AbstractC6314;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世兰楪苏哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5874 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws NoSuchMethodException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method declaredMethod = classLoader.loadClass(AbstractC3056.m6668(-3540629761307201203L)).getDeclaredMethod(AbstractC3056.m6668(-3540630092019682995L), null);
        AbstractC3056.m6668(-3540630027595173555L);
        declaredMethod.getClass();
        m11797(declaredMethod, new C5880(5));
        Constructor constructorM11403 = AbstractC6084.m11403(AbstractC6314.m11833(AbstractC3056.m6668(-3540630478566739635L)), new Class[]{Long.TYPE, String.class, String.class, Boolean.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540630779214450355L))});
        AbstractC3056.m6668(-3540633266000514739L);
        m11798(constructorM11403, new C5880(6));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540629812846808755L);
    }
}
