package p328;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p000.AbstractC6084;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8777 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f24721;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Method f24722;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (AbstractC6336.f17459 < 6368) {
            C8173 c8173 = new C8173(22);
            Method method = this.f24721;
            if (method != null) {
                m11798(method, c8173);
            }
            Method method2 = this.f24722;
            if (method2 != null) {
                m11798(method2, c8173);
                return;
            }
            return;
        }
        for (Constructor<?> constructor : classLoader.loadClass(AbstractC3056.m6668(-3540402059321036467L)).getDeclaredConstructors()) {
            m11798(constructor, new C8173(20));
        }
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540404546107100851L));
        Class cls = Integer.TYPE;
        m11798(AbstractC6084.m11403(clsM11833, new Class[]{String.class, cls, Boolean.TYPE, cls}), new C8173(21));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540401647004176051L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        this.f24721 = c3069.m6902(AbstractC3056.m6668(-3540404627711479475L));
        this.f24722 = c3069.m6902(AbstractC3056.m6668(-3540404924064222899L));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        for (Method method : C3069.m6899(AbstractC3056.m6668(-3540404382898343603L))) {
            String name = method.getDeclaringClass().getName();
            if (name.startsWith(AbstractC3056.m6668(-3540404838164876979L))) {
                c3069.m6900(method, AbstractC3056.m6668(-3540404627711479475L));
            }
            if (name.startsWith(AbstractC3056.m6668(-3540405125927685811L))) {
                c3069.m6900(method, AbstractC3056.m6668(-3540404924064222899L));
            }
        }
    }
}
