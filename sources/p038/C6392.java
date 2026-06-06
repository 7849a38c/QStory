package p038;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p394.C9124;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6392 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static Class f17541;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final AtomicReference f17542 = new AtomicReference();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f17543;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static Class m11921() {
        Class<?> declaringClass;
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540510773533232819L));
            c9124.m14685(AbstractC3056.m6668(-3540508939582197427L));
            declaringClass = c9124.m14690().getDeclaringClass();
        } catch (Exception unused) {
            declaringClass = null;
        }
        return declaringClass == null ? AbstractC6314.m11833(AbstractC3056.m6668(-3540508870862720691L)) : declaringClass;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Class m11922(Object obj) {
        Class cls = f17541;
        if (cls != null) {
            return cls;
        }
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Field field = declaredFields[i];
            try {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    try {
                        C6312 c6312M11821 = C6312.m11821(field.getType());
                        Class cls2 = Integer.TYPE;
                        Class[] clsArr = {cls2, Object.class, m11921(), cls2};
                        C1245 c1245 = c6312M11821.f17407;
                        c1245.f3618 = clsArr;
                        c1245.f3616 = Void.TYPE;
                        c6312M11821.m11822();
                        f17541 = field.getType();
                    } catch (Exception unused) {
                        if (obj2.getClass().getName().startsWith(AbstractC3056.m6668(-3540510477180489395L))) {
                            f17541 = field.getType();
                            break;
                        }
                        i++;
                    }
                }
                i++;
            } catch (IllegalAccessException e) {
                C5880.m11235(e);
                return null;
            }
        }
        return f17541;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        final int i;
        Member member;
        Class<?> type;
        Field[] declaredFields = AbstractC6314.m11833(AbstractC3056.m6668(-3540507522242989747L)).getSuperclass().getDeclaredFields();
        int length = declaredFields.length;
        final int i2 = 0;
        int i3 = 0;
        while (true) {
            i = 1;
            member = null;
            if (i3 >= length) {
                type = null;
                break;
            }
            Field field = declaredFields[i3];
            field.setAccessible(true);
            type = field.getType();
            if (type.getName().startsWith(AbstractC3056.m6668(-3540510034798857907L))) {
                break;
            } else {
                i3++;
            }
        }
        C6312 c6312M11821 = C6312.m11821(type);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = new Class[]{ViewGroup.class, List.class};
        c1245.f3616 = List.class;
        m11797(c6312M11821.m11822(), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6392 f17544;

            {
                this.f17544 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException, InvocationTargetException {
                Method method;
                int i4 = i2;
                C6392 c6392 = this.f17544;
                switch (i4) {
                    case 0:
                        if (c6392.f17543 == 0) {
                            for (View view : (List) methodHookParam.getResult()) {
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    if (textView.getText().toString().equals(AbstractC3056.m6668(-3540509519402782387L))) {
                                        c6392.f17543 = textView.getId();
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        AtomicReference atomicReference = C6392.f17542;
                        Integer num = (Integer) methodHookParam.args[2];
                        num.getClass();
                        Object obj = methodHookParam.args[1];
                        if (String.valueOf(obj).replace(AbstractC3056.m6668(-3540509128560758451L), AbstractC3056.m6668(-3540498958078201523L)).contains(AbstractC3056.m6668(-3540509566647422643L))) {
                            Object obj2 = methodHookParam.thisObject;
                            Object objM11825 = AbstractC6313.m11825(C6392.m11922(obj2), obj2);
                            Object obj3 = AbstractC6313.m11828(obj2.getClass(), C6392.m11921()).get(obj2);
                            int i5 = c6392.f17543;
                            AtomicReference atomicReference2 = C6392.f17542;
                            if (atomicReference2.get() == null) {
                                Class clsM11922 = C6392.m11922(obj2);
                                if (clsM11922 == null) {
                                    C2632.m5294(AbstractC3056.m6668(-3540510833662774963L));
                                } else {
                                    C6312 c6312M118212 = C6312.m11821(clsM11922);
                                    Class clsM11921 = C6392.m11921();
                                    Class cls = Integer.TYPE;
                                    Class[] clsArr = {cls, Object.class, clsM11921, cls};
                                    C1245 c12452 = c6312M118212.f17407;
                                    c12452.f3618 = clsArr;
                                    c12452.f3616 = Void.TYPE;
                                    atomicReference2.set(c6312M118212.m11822());
                                    method = (Method) atomicReference2.get();
                                }
                            } else {
                                method = (Method) atomicReference2.get();
                            }
                            method.invoke(objM11825, num, obj, obj3, Integer.valueOf(i5));
                        }
                        break;
                }
            }
        });
        Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540510408461012659L)).getDeclaredMethods();
        int length2 = declaredMethods.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                break;
            }
            Method method = declaredMethods[i4];
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 3 && parameterTypes[0].getName().startsWith(AbstractC3056.m6668(-3540510687633886899L)) && parameterTypes[1].getName().startsWith(AbstractC3056.m6668(-3540510034798857907L)) && parameterTypes[2] == Integer.TYPE) {
                method.setAccessible(true);
                member = method;
                break;
            }
            i4++;
        }
        m11798(member, new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6392 f17544;

            {
                this.f17544 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException, InvocationTargetException {
                Method method2;
                int i42 = i;
                C6392 c6392 = this.f17544;
                switch (i42) {
                    case 0:
                        if (c6392.f17543 == 0) {
                            for (View view : (List) methodHookParam.getResult()) {
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    if (textView.getText().toString().equals(AbstractC3056.m6668(-3540509519402782387L))) {
                                        c6392.f17543 = textView.getId();
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        AtomicReference atomicReference = C6392.f17542;
                        Integer num = (Integer) methodHookParam.args[2];
                        num.getClass();
                        Object obj = methodHookParam.args[1];
                        if (String.valueOf(obj).replace(AbstractC3056.m6668(-3540509128560758451L), AbstractC3056.m6668(-3540498958078201523L)).contains(AbstractC3056.m6668(-3540509566647422643L))) {
                            Object obj2 = methodHookParam.thisObject;
                            Object objM11825 = AbstractC6313.m11825(C6392.m11922(obj2), obj2);
                            Object obj3 = AbstractC6313.m11828(obj2.getClass(), C6392.m11921()).get(obj2);
                            int i5 = c6392.f17543;
                            AtomicReference atomicReference2 = C6392.f17542;
                            if (atomicReference2.get() == null) {
                                Class clsM11922 = C6392.m11922(obj2);
                                if (clsM11922 == null) {
                                    C2632.m5294(AbstractC3056.m6668(-3540510833662774963L));
                                } else {
                                    C6312 c6312M118212 = C6312.m11821(clsM11922);
                                    Class clsM11921 = C6392.m11921();
                                    Class cls = Integer.TYPE;
                                    Class[] clsArr = {cls, Object.class, clsM11921, cls};
                                    C1245 c12452 = c6312M118212.f17407;
                                    c12452.f3618 = clsArr;
                                    c12452.f3616 = Void.TYPE;
                                    atomicReference2.set(c6312M118212.m11822());
                                    method2 = (Method) atomicReference2.get();
                                }
                            } else {
                                method2 = (Method) atomicReference2.get();
                            }
                            method2.invoke(objM11825, num, obj, obj3, Integer.valueOf(i5));
                        }
                        break;
                }
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507560897695411L);
    }
}
