package p320;

import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.AbstractC5061;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p251.C8173;
import p394.C9124;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"L飘花落叶言苏世兰哲楪子/飘花落叶言子楪苏世兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8711 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f24576;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Method f24577;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method methodM14389 = m14389();
        if (methodM14389 != null) {
            AbstractC5061.m10019(methodM14389, new C2358(methodM14389, 26));
        }
        Method methodM14388 = m14388();
        if (methodM14388 != null) {
            AbstractC5061.m10019(methodM14388, new C8173(14));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540564181451558579L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        m14389();
        m14388();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final Method m14388() {
        Method methodM14690;
        Method method = this.f24577;
        if (method != null) {
            return method;
        }
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540564366135152307L));
            c9124.m14685(AbstractC3056.m6668(-3540564756977176243L));
            methodM14690 = c9124.m14690();
        } catch (Exception unused) {
            methodM14690 = null;
        }
        this.f24577 = methodM14690;
        return methodM14690;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Method m14389() {
        Method methodM14690;
        Method method = this.f24576;
        if (method != null) {
            return method;
        }
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540564117027049139L));
            c9124.m14685(AbstractC3056.m6668(-3540564494984171187L));
            methodM14690 = c9124.m14690();
        } catch (Exception unused) {
            methodM14690 = null;
        }
        this.f24576 = methodM14690;
        return methodM14690;
    }
}
