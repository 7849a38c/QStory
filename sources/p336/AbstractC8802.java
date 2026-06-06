package p336;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.AbstractC4346;
import kotlin.reflect.jvm.internal.AbstractC5061;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p394.C9128;

/* JADX INFO: renamed from: 飘花落叶言苏世楪兰哲子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世楪兰哲子/飘花落叶言子楪世苏哲兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public abstract class AbstractC8802 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Method f24775 = AbstractC5061.m10016(AbstractC3056.m6668(-3540579999816109747L));

    @Override // p026.AbstractC6292
    public final void startLoadHook() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (AbstractC5061.m10016(AbstractC3056.m6668(-3540583272581189299L)).invoke(null, null) == null) {
            C9128 c9128 = new C9128();
            c9128.f25539.addAll(Arrays.asList(AbstractC3056.m6668(-3540582014155771571L)));
            c9128.f25540.addAll(Arrays.asList(AbstractC3056.m6668(-3540581949731262131L)));
            Constructor<?>[] declaredConstructors = c9128.m14698().getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors.getClass();
            AbstractC5061.m10016(AbstractC3056.m6668(-3540583302645960371L)).invoke(null, ((Constructor) AbstractC4346.m8849(declaredConstructors)).newInstance(null));
        }
        Object objInvoke = this.f24775.invoke(null, AbstractC6336.f17458, mo11222());
        AbstractC3056.m6668(-3540581717803028147L);
        objInvoke.getClass();
        loadHook((ClassLoader) objInvoke);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public abstract String mo11222();
}
