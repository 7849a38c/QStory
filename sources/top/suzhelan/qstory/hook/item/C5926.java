package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p392.AbstractC9118;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏世兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏世兰楪哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5926 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f16110;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method method = this.f16110;
        if (method != null) {
            m11798(method, new C5880(9));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540573840833007283L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        Method method;
        AbstractC3056.m6668(-3540610167666396851L);
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540571392701648563L));
        clsM14655.getClass();
        Method[] declaredMethods = clsM14655.getDeclaredMethods();
        AbstractC3056.m6668(-3540661110273494707L);
        declaredMethods.getClass();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i];
            boolean zM8917 = AbstractC4394.m8917(method.getReturnType(), Void.TYPE);
            boolean zIsPublic = Modifier.isPublic(method.getModifiers());
            Class<?>[] parameterTypes = method.getParameterTypes();
            boolean z = parameterTypes.length == 2;
            boolean zM89172 = AbstractC4394.m8917(AbstractC4346.m8845(1, parameterTypes), Long.TYPE);
            Class cls = (Class) AbstractC4346.m8845(0, parameterTypes);
            boolean zIsPrimitive = cls != null ? cls.isPrimitive() : true;
            if (zM8917 && zIsPublic && z && zM89172 && zIsPrimitive) {
                break;
            } else {
                i++;
            }
        }
        this.f16110 = method;
    }
}
