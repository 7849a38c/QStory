package top.suzhelan.qstory.hook.item;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import kotlin.Result;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏兰哲世楪;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5933 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Object objM8755constructorimpl;
        Object objM8755constructorimpl2;
        Class cls = Integer.TYPE;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540575687668944563L));
            try {
                C6312 c6312M11821 = C6312.m11821(clsM11833);
                String strM6668 = AbstractC3056.m6668(-3540578256059387571L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{cls};
                c1245.f3616 = cls;
                objM8755constructorimpl = Result.m8755constructorimpl(XposedBridge.hookMethod(c6312M11821.m11822(), new C5906(22)));
            } catch (Throwable th) {
                objM8755constructorimpl = Result.m8755constructorimpl(new Result.Failure(th));
            }
            Result.m8758exceptionOrNullimpl(objM8755constructorimpl);
            try {
                C6312 c6312M118212 = C6312.m11821(clsM11833);
                String strM66682 = AbstractC3056.m6668(-3540578191634878131L);
                C1245 c12452 = c6312M118212.f17407;
                c12452.f3617 = strM66682;
                c12452.f3618 = new Class[]{cls, cls};
                c12452.f3616 = cls;
                objM8755constructorimpl2 = Result.m8755constructorimpl(XposedBridge.hookMethod(c6312M118212.m11822(), new C5906(23)));
            } catch (Throwable th2) {
                objM8755constructorimpl2 = Result.m8755constructorimpl(new Result.Failure(th2));
            }
            Result.m8758exceptionOrNullimpl(objM8755constructorimpl2);
        } catch (Exception unused) {
        }
    }
}
