package p037;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import java.util.Stack;
import p009.InterfaceC6149;
import p026.AbstractC6294;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6359 extends AbstractC6294 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static Object f17488;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static Object f17489;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static Object f17490;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final Stack f17491 = new Stack();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f17492;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Method f17493;

    public C6359() {
        AbstractC3056.m6668(-3540468072968375987L);
        AbstractC3056.m6668(-3540467995658964659L);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        if (!AbstractC6557.m12012()) {
            XposedBridge.hookMethod(this.f17493, new C6353(6));
            return;
        }
        XposedBridge.hookMethod(this.f17492, new C6353(4));
        try {
            XposedHelpers.findAndHookMethod(AbstractC3056.m6668(-3540467931234455219L), classLoader, AbstractC3056.m6668(-3540470516804767411L), new Object[]{new C6353(5)});
        } catch (Exception unused) {
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        if (AbstractC6557.m12012()) {
            this.f17492 = c3069.m6902(AbstractC3056.m6668(-3540467995658964659L));
        } else {
            this.f17493 = c3069.m6902(AbstractC3056.m6668(-3540468072968375987L));
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        if (AbstractC6557.m12012()) {
            c3069.m6900(C3069.m6899(AbstractC3056.m6668(-3540470491034963635L))[0], AbstractC3056.m6668(-3540467995658964659L));
            return;
        }
        for (Method method : C3069.m6899(AbstractC3056.m6668(-3540468072968375987L))) {
            if (method.getDeclaringClass().getName().equals(AbstractC3056.m6668(-3540517611121168051L))) {
                c3069.m6900(method, AbstractC3056.m6668(-3540468072968375987L));
                return;
            }
        }
    }
}
