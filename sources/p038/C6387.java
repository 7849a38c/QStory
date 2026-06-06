package p038;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p026.AbstractC6289;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p032.C6312;
import p035.C6335;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6387 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method method;
        if (AbstractC6557.m12012()) {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540522790851727027L));
            Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
            C6312 c6312M11821 = C6312.m11821(clsM118333);
            c6312M11821.f17407.f3616 = clsM11833;
            Method methodM11822 = c6312M11821.m11822();
            C6312 c6312M118212 = C6312.m11821(clsM118333);
            c6312M118212.f17407.f3616 = List.class;
            Method methodM118222 = c6312M118212.m11822();
            C6312 c6312M118213 = C6312.m11821(clsM118332);
            String name = methodM118222.getName();
            C1245 c1245 = c6312M118213.f17407;
            c1245.f3617 = name;
            c1245.f3616 = List.class;
            m11797(c6312M118213.m11822(), new C4870(methodM11822, 7, classLoader));
            return;
        }
        Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540523027074928307L)).getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i];
            if (method.getParameterTypes().length == 1 && method.getParameterTypes()[0] == View.class && method.getReturnType().isArray()) {
                break;
            } else {
                i++;
            }
        }
        Member memberM11810 = AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540523027074928307L)), Void.TYPE, AbstractC3056.m6668(-3540525526745894579L), new Class[]{Integer.TYPE, Context.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540525535335829171L))});
        m11797(method, new C6335(15));
        m11797(memberM11810, new C6335(16));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540522288340553395L);
    }
}
