package p038;

import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6368 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f17505;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540530792375799475L));
        Class<?> clsLoadClass2 = classLoader.loadClass(AbstractC3056.m6668(-3540528863935483571L));
        C6312 c6312M11821 = C6312.m11821(clsLoadClass);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = new Class[]{clsLoadClass2};
        c1245.f3616 = Void.TYPE;
        m11798(c6312M11821.m11822(), new C2358(this, 17));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        this.f17505 = c3069.m6902(AbstractC3056.m6668(-3540528610532413107L));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        for (Method method : C3069.m6899(AbstractC3056.m6668(-3540528610532413107L))) {
            if (method.getDeclaringClass().getName().equals(AbstractC3056.m6668(-3540530792375799475L))) {
                this.f17505 = method;
                c3069.m6900(this.f17505, AbstractC3056.m6668(-3540528610532413107L));
                return;
            }
        }
    }
}
