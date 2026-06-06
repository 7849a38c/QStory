package top.suzhelan.qstory.hook.item.chat;

import android.os.Bundle;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p392.AbstractC9118;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5908;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪世哲兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5844 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        try {
            Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540583925416218291L));
            if (clsM14655 != null) {
                C9122 c9122M14677 = C9122.m14677(clsM14655);
                c9122M14677.f25499 = AbstractC3056.m6668(-3540660646417026739L);
                Method method = (Method) c9122M14677.m14683();
                if (method != null) {
                    XposedBridge.hookMethod(method, new C5908(this, 3, clsM14655));
                }
            }
            Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540584243243798195L));
            if (clsM146552 != null) {
                String strM6668 = AbstractC6336.f17459 >= 9898 ? AbstractC3056.m6668(-3540499078337285811L) : AbstractC3056.m6668(-3540517435027508915L);
                C9122 c9122M146772 = C9122.m14677(clsM146552);
                c9122M146772.f25499 = strM6668;
                c9122M146772.f25501 = Boolean.TYPE;
                Method method2 = (Method) c9122M146772.m14683();
                if (method2 != null) {
                    XposedBridge.hookMethod(method2, new C5845(this, 0));
                }
            }
            Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540584634085822131L));
            if (clsM146553 != null) {
                C9122 c9122M146773 = C9122.m14677(clsM146553);
                c9122M146773.f25499 = AbstractC3056.m6668(-3540504794938756787L);
                c9122M146773.m14682(Bundle.class);
                Method method3 = (Method) c9122M146773.m14683();
                if (method3 != null) {
                    XposedBridge.hookMethod(method3, new C5845(this, 1));
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540583981250793139L);
    }
}
