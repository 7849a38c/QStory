package p321;

import android.content.Context;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p032.C6312;
import p251.C8173;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言苏世兰子哲楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世兰子哲楪/飘花落叶言子楪世哲兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8716 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final List f24581 = AbstractC8186.m13658(AbstractC3056.m6668(-3540556373201014451L), AbstractC3056.m6668(-3540557176359898803L), AbstractC3056.m6668(-3540556922956828339L), AbstractC3056.m6668(-3540555527092457139L), AbstractC3056.m6668(-3540555754725723827L), AbstractC3056.m6668(-3540555978064023219L));

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Iterator it = f24581.iterator();
        while (it.hasNext()) {
            try {
                Class clsM11833 = AbstractC6314.m11833((String) it.next());
                if (clsM11833 != null) {
                    m11797(clsM11833.getDeclaredConstructor(Context.class), new C8173(16));
                }
            } catch (Throwable unused) {
            }
        }
        try {
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540552924342275763L));
            Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540553194925215411L));
            if (clsM118332 != null && clsM118333 != null) {
                C6312 c6312M11820 = C6312.m11820(clsM118332.getName());
                String strM6668 = AbstractC3056.m6668(-3540553491277958835L);
                C1245 c1245 = c6312M11820.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{clsM118333};
                m11798(c6312M11820.m11822(), new C8173(this, 18));
            }
        } catch (Throwable unused2) {
        }
        try {
            String strM66682 = AbstractC3056.m6668(-3540553431148416691L);
            String strM66683 = AbstractC3056.m6668(-3540553701731356339L);
            C6312 c6312M118202 = C6312.m11820(strM66682);
            c6312M118202.f17407.f3617 = AbstractC3056.m6668(-3540556222877159091L);
            Class[] clsArr = {AbstractC6314.m11833(strM66683)};
            C1245 c12452 = c6312M118202.f17407;
            c12452.f3618 = clsArr;
            c12452.f3616 = Boolean.TYPE;
            m11798(c6312M118202.m11822(), new C8173(17));
        } catch (Throwable unused3) {
        }
    }
}
