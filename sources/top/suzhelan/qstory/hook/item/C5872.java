package top.suzhelan.qstory.hook.item;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世兰哲苏楪;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5872 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class cls = Boolean.TYPE;
        Class cls2 = Long.TYPE;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        if (AbstractC6336.f17459 < 11820) {
            return;
        }
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540635507973443251L));
            try {
                C6312 c6312M11821 = C6312.m11821(clsM11833);
                String strM6668 = AbstractC3056.m6668(-3540635258865340083L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{cls2, Integer.TYPE, cls2};
                c1245.f3616 = cls;
                XposedBridge.hookMethod(c6312M11821.m11822(), new C5906(17));
            } catch (Exception unused) {
            }
            C6312 c6312M118212 = C6312.m11821(clsM11833);
            String strM66682 = AbstractC3056.m6668(-3540635701246971571L);
            C1245 c12452 = c6312M118212.f17407;
            c12452.f3617 = strM66682;
            c12452.f3618 = new Class[]{cls2, String.class};
            c12452.f3616 = cls;
            XposedBridge.hookMethod(c6312M118212.m11822(), new C5906(18));
        } catch (Exception unused2) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540632896633327283L);
    }
}
