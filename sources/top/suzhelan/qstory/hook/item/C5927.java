package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏世哲兰楪;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5927 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM11833;
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540570662557208243L));
        } catch (Throwable unused) {
            clsM11833 = null;
        }
        if (clsM11833 == null) {
            return;
        }
        C9122 c9122M14677 = C9122.m14677(clsM11833);
        c9122M14677.f25499 = AbstractC3056.m6668(-3540508505790500531L);
        c9122M14677.m14682(Boolean.TYPE);
        c9122M14677.m14684();
        Method method = (Method) (c9122M14677.f25507.isEmpty() ? null : (Member) c9122M14677.f25507.get(0));
        if (method == null) {
            return;
        }
        m11798(method, new C5880(8));
    }
}
