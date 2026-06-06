package top.suzhelan.qstory.hook.item;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p391.C9111;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世苏兰哲楪;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5889 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Map f16061 = AbstractC4338.m8777(new Pair(AbstractC3056.m6668(-3540519904633704115L), 0), new Pair(AbstractC3056.m6668(-3540623602324098739L), 1), new Pair(AbstractC3056.m6668(-3540623589439196851L), 64), new Pair(AbstractC3056.m6668(-3540623593734164147L), 512), new Pair(AbstractC3056.m6668(-3540623580849262259L), 1024));

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C9111 f16062 = new C9111(AbstractC3056.m6668(-3540623550784491187L), 0);

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM11833;
        Class clsM118332;
        Class clsM118333;
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L));
        } catch (Throwable unused) {
            clsM11833 = null;
        }
        if (clsM11833 == null) {
            try {
                clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540623452000243379L));
            } catch (Throwable unused2) {
                clsM11833 = null;
            }
            if (clsM11833 == null) {
                return;
            }
        }
        try {
            clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L));
        } catch (Throwable unused3) {
            clsM118332 = null;
        }
        if (clsM118332 == null) {
            try {
                clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540623787007692467L));
            } catch (Throwable unused4) {
                clsM118332 = null;
            }
            if (clsM118332 == null) {
                return;
            }
        }
        try {
            clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540513754240536243L));
        } catch (Throwable unused5) {
            clsM118333 = null;
        }
        if (clsM118333 == null) {
            try {
                clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540624049000697523L));
            } catch (Throwable unused6) {
                clsM118333 = null;
            }
            if (clsM118333 == null) {
                return;
            }
        }
        C9122 c9122M14677 = C9122.m14677(clsM118333);
        c9122M14677.m14682(Long.TYPE, clsM11833, ArrayList.class, HashMap.class, clsM118332);
        c9122M14677.f25499 = AbstractC3056.m6668(-3540516765012610739L);
        c9122M14677.m14684();
        Method method = (Method) (c9122M14677.f25507.isEmpty() ? null : (Member) c9122M14677.f25507.get(0));
        if (method == null) {
            return;
        }
        m11798(method, new C5890(this));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        Object objM8831;
        String strM6668 = AbstractC3056.m6668(-3540626462772317875L);
        C9111 c9111 = this.f16062;
        c9111.getClass();
        int i = 0;
        int i2 = c9111.f25480.getInt(strM6668, 0);
        Set setKeySet = this.f16061.keySet();
        setKeySet.getClass();
        if (setKeySet instanceof List) {
            objM8831 = AbstractC4343.m8831(i2, (List) setKeySet);
        } else if (i2 < 0) {
            objM8831 = null;
        } else {
            for (Object obj : setKeySet) {
                int i3 = i + 1;
                if (i2 == i) {
                    objM8831 = obj;
                    break;
                }
                i = i3;
            }
            objM8831 = null;
        }
        if (((String) objM8831) == null) {
            AbstractC3056.m6668(-3540519904633704115L);
        }
        return AbstractC3056.m6668(-3540623499244883635L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 4);
    }
}
