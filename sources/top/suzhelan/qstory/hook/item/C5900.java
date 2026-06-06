package top.suzhelan.qstory.hook.item;

import android.graphics.Bitmap;
import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p394.C9124;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子哲楪苏兰世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5900 extends AbstractC6289 implements InterfaceC6149 {
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static List m11243() {
        Object objM162;
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540580755730353843L));
            c9124.m14685(AbstractC3056.m6668(-3540580661241073331L));
            objM162 = Result.m8755constructorimpl(c9124.m14692());
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        if (Result.m8758exceptionOrNullimpl(objM162) != null) {
            objM162 = EmptyList.INSTANCE;
        }
        return (List) objM162;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static List m11244() {
        Object objM162;
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540581056378064563L));
            c9124.m14685(AbstractC3056.m6668(-3540580893169307315L));
            ArrayList arrayListM14692 = c9124.m14692();
            AbstractC3056.m6668(-3540618113355894451L);
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM14692) {
                Method method = (Method) obj;
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length >= 2 && AbstractC4394.m8917(parameterTypes[0], String.class) && Bitmap.class.isAssignableFrom(parameterTypes[1]) && AbstractC4394.m8917(method.getReturnType(), Boolean.TYPE)) {
                    arrayList.add(obj);
                }
            }
            objM162 = Result.m8755constructorimpl(arrayList);
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        if (Result.m8758exceptionOrNullimpl(objM162) != null) {
            objM162 = EmptyList.INSTANCE;
        }
        return (List) objM162;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Iterator it = m11243().iterator();
        while (it.hasNext()) {
            m11798((Method) it.next(), new C5880(this, 12));
        }
        Iterator it2 = m11244().iterator();
        while (it2.hasNext()) {
            m11798((Method) it2.next(), new C5880(13));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540580291873885875L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        m11243();
        m11244();
    }
}
