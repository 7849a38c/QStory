package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世哲兰苏楪;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5878 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f16049 = AbstractC3056.m6668(-3540628382622699187L);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f16050 = AbstractC3056.m6668(-3540630929538305715L);

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        C5811 c5811 = new C5811(this, 5);
        XposedBridge.hookAllMethods(classLoader.loadClass(AbstractC3056.m6668(-3540631629617974963L)), AbstractC3056.m6668(-3540631513653857971L), c5811);
        XposedBridge.hookAllMethods(classLoader.loadClass(AbstractC3056.m6668(-3540631629617974963L)), AbstractC3056.m6668(-3540631436344446643L), c5811);
        XposedBridge.hookAllMethods(classLoader.loadClass(AbstractC3056.m6668(-3540631887316012723L)), AbstractC3056.m6668(-3540631513653857971L), c5811);
        XposedBridge.hookAllMethods(classLoader.loadClass(AbstractC3056.m6668(-3540631887316012723L)), AbstractC3056.m6668(-3540631436344446643L), c5811);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540631161466539699L);
    }
}
