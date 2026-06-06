package top.suzhelan.qstory.hook.item.chat;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子世哲楪兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5826 extends AbstractC6289 {
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static boolean m11181(char c) {
        if ('A' <= c && c < '[') {
            return true;
        }
        if ('a' > c || c >= '{') {
            return '0' <= c && c < ':';
        }
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static boolean m11182(char c) {
        return c >= 0 && c < 'z' && !m11181(c);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        C9122 c9122M14678 = C9122.m14678(AbstractC3056.m6668(-3540513754240536243L));
        c9122M14678.f25499 = AbstractC3056.m6668(-3540516765012610739L);
        c9122M14678.m14682(Long.TYPE, classLoader.loadClass(AbstractC3056.m6668(-3540513286089100979L)), ArrayList.class, HashMap.class, classLoader.loadClass(AbstractC3056.m6668(-3540513999053672115L)));
        Member memberM14683 = c9122M14678.m14683();
        AbstractC3056.m6668(-3540660693661666995L);
        memberM14683.getClass();
        m11798((Method) memberM14683, new C5864(this, 10));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540595861130333875L);
    }
}
