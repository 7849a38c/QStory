package top.suzhelan.qstory.hook.item.chat;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p053.AbstractC6557;
import p394.C9128;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子世楪兰苏哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5831 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Class f15970;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Class f15971;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Class f15972;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static void m11185(Object obj) {
        try {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            declaredFields.getClass();
            for (Field field : declaredFields) {
                if (AbstractC4394.m8917(field.getType(), Map.class)) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 == null || !obj2.getClass().equals(FakeMap.class)) {
                        field.set(obj, new FakeMap());
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        if (!AbstractC6557.m12012() && AbstractC6336.f17459 < 11820) {
            m11186();
            return;
        }
        try {
            C9128 c9128 = new C9128();
            c9128.m14696(AbstractC3056.m6668(-3540591205385785011L));
            Class clsM14698 = c9128.m14698();
            AbstractC3056.m6668(-3540660693661666995L);
            clsM14698.getClass();
            Constructor<?>[] declaredConstructors = clsM14698.getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors.getClass();
            ArrayList arrayList = new ArrayList();
            for (Constructor<?> constructor : declaredConstructors) {
                if (constructor.getParameterCount() >= 3) {
                    arrayList.add(constructor);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m11798((Constructor) it.next(), new C5864(5));
            }
        } catch (Exception unused) {
            m11186();
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540590445176573619L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) throws ClassNotFoundException {
        AbstractC3056.m6668(-3540610167666396851L);
        if (AbstractC6557.m12012() || AbstractC6336.f17459 >= 11820) {
            C9128 c9128 = new C9128();
            c9128.m14696(AbstractC3056.m6668(-3540591205385785011L));
            Class clsM14698 = c9128.m14698();
            AbstractC3056.m6668(-3540660693661666995L);
            clsM14698.getClass();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11186() {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540489174142701235L));
            AbstractC3056.m6668(-3540590883263237811L);
            clsM11833.getClass();
            this.f15971 = clsM11833;
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540487048133889715L));
            AbstractC3056.m6668(-3540590883263237811L);
            clsM118332.getClass();
            this.f15972 = clsM118332;
            Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540487159803039411L));
            AbstractC3056.m6668(-3540590883263237811L);
            clsM118333.getClass();
            this.f15970 = clsM118333;
            Class cls = this.f15971;
            if (cls == null) {
                AbstractC4394.m8918(AbstractC3056.m6668(-3540590805953826483L));
                throw null;
            }
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors.getClass();
            for (Constructor<?> constructor : declaredConstructors) {
                m11797(constructor, new C5864(6));
            }
            Class cls2 = this.f15972;
            if (cls2 == null) {
                AbstractC4394.m8918(AbstractC3056.m6668(-3540590754414218931L));
                throw null;
            }
            Constructor<?>[] declaredConstructors2 = cls2.getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors2.getClass();
            for (Constructor<?> constructor2 : declaredConstructors2) {
                m11797(constructor2, new C5864(this, 7));
            }
            Class cls3 = this.f15970;
            if (cls3 == null) {
                AbstractC4394.m8918(AbstractC3056.m6668(-3540591252630425267L));
                throw null;
            }
            Constructor<?>[] declaredConstructors3 = cls3.getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors3.getClass();
            for (Constructor<?> constructor3 : declaredConstructors3) {
                m11797(constructor3, new C5864(this, 8));
            }
        } catch (Exception unused) {
        }
    }
}
