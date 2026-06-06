package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Method;
import kotlin.Metadata;
import lin.xposed.hook.javaplugin.C5553;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6310;
import p035.AbstractC6336;
import p053.AbstractC6557;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪哲世兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5913 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws NoSuchMethodException {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        boolean zM12012 = AbstractC6557.m12012();
        Class cls = Integer.TYPE;
        if (zM12012 && AbstractC6336.f17459 < 5626) {
            Method method = classLoader.loadClass(AbstractC3056.m6668(-3540614256475262643L)).getMethod(AbstractC3056.m6668(-3540612353804750515L), cls);
            AbstractC3056.m6668(-3540612246430568115L);
            method.getClass();
            m11798(method, new C5553(27));
            return;
        }
        Method methodM11817 = AbstractC6310.m11817(AbstractC3056.m6668(-3540612182006058675L), AbstractC3056.m6668(-3540612435409129139L), Void.TYPE, new Class[]{cls, Boolean.TYPE});
        AbstractC3056.m6668(-3540612877790760627L);
        methodM11817.getClass();
        m11798(methodM11817, new C5553(28));
    }
}
