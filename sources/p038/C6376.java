package p038;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.C6312;
import p037.C6353;
import p392.AbstractC9118;
import p392.C9122;
import p394.C9128;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6376 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f17517;

    public C6376() {
        AbstractC3056.m6668(-3540525200328380083L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11917() {
        C9128 c9128 = new C9128();
        c9128.f25539.addAll(Arrays.asList(AbstractC3056.m6668(-3540528000647057075L)));
        c9128.m14696(AbstractC3056.m6668(-3540527850323201715L), AbstractC3056.m6668(-3540528292704833203L));
        ArrayList arrayListM14697 = c9128.m14697();
        Class cls = arrayListM14697.isEmpty() ? null : (Class) arrayListM14697.get(0);
        if (cls != null) {
            try {
                C9122 c9122M14677 = C9122.m14677(cls);
                c9122M14677.f25501 = Void.TYPE;
                c9122M14677.m14682(AbstractC9118.m14655(AbstractC3056.m6668(-3540528172445748915L)));
                return (Method) c9122M14677.m14683();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM11917 = m11917();
        if (methodM11917 != null) {
            final int i = 0;
            m11797(methodM11917, new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲楪兰苏

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C6376 f17513;

                {
                    this.f17513 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i2 = i;
                    C6376 c6376 = this.f17513;
                    switch (i2) {
                        case 0:
                            Object obj = methodHookParam.args[0];
                            C9122 c9122M14679 = C9122.m14679(obj);
                            c9122M14679.f25501 = EditText.class;
                            EditText editText = (EditText) c9122M14679.m14680(obj, new Object[0]);
                            C9122 c9122M14677 = C9122.m14677(obj.getClass());
                            c9122M14677.f25501 = View.class;
                            ((View) c9122M14677.m14680(obj, new Object[0])).setOnLongClickListener(new ViewOnLongClickListenerC6377(c6376, editText, 0));
                            break;
                        default:
                            Object obj2 = methodHookParam.thisObject;
                            ((View) AbstractC6313.m11828(obj2.getClass(), Button.class).get(obj2)).setOnLongClickListener(new ViewOnLongClickListenerC6377(c6376, (EditText) AbstractC6313.m11825(EditText.class, obj2), 1));
                            break;
                    }
                }
            });
            return;
        }
        final int i2 = 1;
        m11797(this.f17517, new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲楪兰苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6376 f17513;

            {
                this.f17513 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i2;
                C6376 c6376 = this.f17513;
                switch (i22) {
                    case 0:
                        Object obj = methodHookParam.args[0];
                        C9122 c9122M14679 = C9122.m14679(obj);
                        c9122M14679.f25501 = EditText.class;
                        EditText editText = (EditText) c9122M14679.m14680(obj, new Object[0]);
                        C9122 c9122M14677 = C9122.m14677(obj.getClass());
                        c9122M14677.f25501 = View.class;
                        ((View) c9122M14677.m14680(obj, new Object[0])).setOnLongClickListener(new ViewOnLongClickListenerC6377(c6376, editText, 0));
                        break;
                    default:
                        Object obj2 = methodHookParam.thisObject;
                        ((View) AbstractC6313.m11828(obj2.getClass(), Button.class).get(obj2)).setOnLongClickListener(new ViewOnLongClickListenerC6377(c6376, (EditText) AbstractC6313.m11825(EditText.class, obj2), 1));
                        break;
                }
            }
        });
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540525084364263091L));
        c6312M11820.f17407.f3617 = AbstractC3056.m6668(-3540527519610719923L);
        XposedBridge.hookMethod(c6312M11820.m11822(), new C6353(this, 8));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540525131608903347L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        if (m11917() != null) {
            return;
        }
        this.f17517 = c3069.m6902(AbstractC3056.m6668(-3540525200328380083L));
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        if (m11917() != null) {
            return;
        }
        this.f17517 = C3069.m6899(AbstractC3056.m6668(-3540528580467642035L))[0];
        c3069.m6900(this.f17517, AbstractC3056.m6668(-3540525200328380083L));
    }
}
