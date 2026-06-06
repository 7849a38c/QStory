package p037;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p009.InterfaceC6149;
import p026.AbstractC6294;
import p032.C6312;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6361 extends AbstractC6294 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final ArrayList f17495 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f17496;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Method f17497;

    public C6361() {
        AbstractC3056.m6668(-3540466385046228659L);
        AbstractC3056.m6668(-3540466312031784627L);
    }

    public static void addOnChatShowListener(InterfaceC6352 interfaceC6352) {
        if (interfaceC6352 != null) {
            f17495.add(interfaceC6352);
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (!AbstractC6557.m12012()) {
            XposedBridge.hookMethod(this.f17497, new C6353(1));
            XposedBridge.hookMethod(this.f17496, new C6353(2));
            return;
        }
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540466221837471411L));
        String strM6668 = AbstractC3056.m6668(-3540466539665051315L);
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3617 = strM6668;
        c1245.f3616 = Void.TYPE;
        Method methodM11822 = c6312M11820.m11822();
        XposedBridge.hookMethod(this.f17497, new C6354());
        XposedBridge.hookMethod(methodM11822, new C6353(0));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        if (AbstractC6557.m12012()) {
            this.f17497 = c3069.m6902(AbstractC3056.m6668(-3540466385046228659L));
        } else {
            if (AbstractC6557.m12012()) {
                return;
            }
            this.f17497 = c3069.m6902(AbstractC3056.m6668(-3540466385046228659L));
            this.f17496 = c3069.m6902(AbstractC3056.m6668(-3540466312031784627L));
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        String strM6668;
        String strM66682;
        if (AbstractC6557.m12012()) {
            strM6668 = AbstractC3056.m6668(-3540466492420411059L);
            strM66682 = AbstractC3056.m6668(-3540466930507075251L);
        } else {
            strM6668 = AbstractC3056.m6668(-3540466840312762035L);
            strM66682 = AbstractC3056.m6668(-3540465023541595827L);
        }
        c3069.m6900(C3069.m6899(strM6668)[0], AbstractC3056.m6668(-3540466385046228659L));
        Method[] methodArrM6899 = C3069.m6899(strM66682);
        if (AbstractC6557.m12012()) {
            c3069.m6900(methodArrM6899[0], AbstractC3056.m6668(-3540466312031784627L));
            return;
        }
        for (Method method : methodArrM6899) {
            if (method.getDeclaringClass().getName().equals(AbstractC3056.m6668(-3540517611121168051L))) {
                c3069.m6900(method, AbstractC3056.m6668(-3540466312031784627L));
                return;
            }
        }
    }
}
