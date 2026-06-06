package top.suzhelan.qstory.hook.api;

import android.os.Bundle;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p026.AbstractC6294;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p392.AbstractC9121;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.api.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Ltop/suzhelan/qstory/hook/api/飘花落叶言子楪苏世兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "飘花落叶言楪苏子兰哲世/飘花落叶言子楪世哲苏兰", "top/suzhelan/qstory/hook/api/飘花落叶言子楪世兰哲苏", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5817 extends AbstractC6294 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final HashMap f15949 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final void m11174(C5817 c5817, XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Object obj = methodHookParam.thisObject;
            C6312 c6312M11821 = C6312.m11821(obj.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540465843880349363L);
            View view = (View) c6312M11821.m11823(obj, new Object[0]);
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
            HashMap map = AbstractC6313.f17408;
            Object obj2 = AbstractC6313.m11828(obj.getClass(), clsM11833).get(obj);
            if (obj2 != null && view != null) {
                C6312 c6312M118212 = C6312.m11821(obj2.getClass());
                c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM11823 = c6312M118212.m11823(obj2, new Object[0]);
                for (Object obj3 : f15949.entrySet()) {
                    AbstractC3056.m6668(-3540420287162240691L);
                    obj3.getClass();
                    Map.Entry entry = (Map.Entry) obj3;
                    Object key = entry.getKey();
                    AbstractC3056.m6668(-3540662939929562803L);
                    key.getClass();
                    AbstractC6289 abstractC6289 = (AbstractC6289) key;
                    if (abstractC6289.f17374.booleanValue()) {
                        try {
                            Object value = entry.getValue();
                            AbstractC3056.m6668(-3540662858325184179L);
                            value.getClass();
                            objM11823.getClass();
                            ((InterfaceC5808) value).mo11171(objM11823, view);
                        } catch (Throwable th) {
                            abstractC6289.getExceptionCollectionToolInstance().m11799(th);
                        }
                    }
                }
            }
        } catch (Exception e) {
            c5817.getExceptionCollectionToolInstance().m11799(e);
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        int i = AbstractC6336.f17459;
        Class cls = Void.TYPE;
        if (i >= 12290) {
            C9122 c9122M14678 = C9122.m14678(AbstractC3056.m6668(-3540464967707020979L));
            c9122M14678.f25499 = AbstractC3056.m6668(-3540660646417026739L);
            c9122M14678.m14682(AbstractC6314.m11833(AbstractC3056.m6668(-3540660603467353779L)));
            c9122M14678.f25501 = cls;
            XposedBridge.hookMethod((Method) c9122M14678.m14683(), new C5818(this, 1));
            return;
        }
        C9122 c9122M14677 = C9122.m14677(AbstractC6314.m11833(AbstractC3056.m6668(-3540464967707020979L)));
        c9122M14677.m14682(Integer.TYPE, AbstractC9121.class, List.class, Bundle.class);
        c9122M14677.f25501 = cls;
        Member memberM14683 = c9122M14677.m14683();
        AbstractC3056.m6668(-3540660693661666995L);
        memberM14683.getClass();
        XposedBridge.hookMethod((Method) memberM14683, new C5818(this, 0));
    }
}
