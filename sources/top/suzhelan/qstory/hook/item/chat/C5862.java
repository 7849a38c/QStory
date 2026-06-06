package top.suzhelan.qstory.hook.item.chat;

import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6310;
import p053.AbstractC6557;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪苏兰世哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5862 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        Member member = null;
        if (!AbstractC6557.m12012()) {
            Method methodM11817 = AbstractC6310.m11817(AbstractC3056.m6668(-3540517860229271219L), null, Void.TYPE, new Class[]{classLoader.loadClass(AbstractC3056.m6668(-3540517611121168051L))});
            methodM11817.setAccessible(true);
            m11797(methodM11817, new C5864(1));
            return;
        }
        Method[] declaredMethods = classLoader.loadClass(AbstractC3056.m6668(-3540517941833649843L)).getDeclaredMethods();
        AbstractC3056.m6668(-3540661110273494707L);
        declaredMethods.getClass();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Method method = declaredMethods[i];
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 3 && AbstractC4394.m8917(parameterTypes[0], Integer.TYPE) && AbstractC4394.m8917(parameterTypes[1], String.class)) {
                member = method;
                break;
            }
            i++;
        }
        if (member != null) {
            m11797(member, new C5864(0));
        } else {
            C2632.m5294(AbstractC3056.m6668(-3540518238186393267L));
        }
    }
}
