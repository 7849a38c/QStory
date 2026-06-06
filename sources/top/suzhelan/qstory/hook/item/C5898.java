package top.suzhelan.qstory.hook.item;

import android.graphics.Bitmap;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XC_MethodHook;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p392.AbstractC9118;
import p394.C9124;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子哲楪兰苏世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5898 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ThreadLocal f16068 = new ThreadLocal();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public List f16069 = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11241() throws NoSuchMethodException {
        C9124 c9124 = new C9124();
        c9124.m14686(AbstractC3056.m6668(-3540581056378064563L));
        c9124.m14685(AbstractC3056.m6668(-3540579647628791475L), AbstractC3056.m6668(-3540579583204282035L));
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540579986931207859L));
        clsM14655.getClass();
        c9124.m14687(String.class, Bitmap.class, Integer.TYPE, String.class, clsM14655);
        Method methodM14689 = c9124.m14689();
        methodM14689.getClass();
        return methodM14689;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws NoSuchMethodException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        m11242();
        for (Method method : this.f16069) {
            final int i = 0;
            m11798(method, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰世苏

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C5898 f16066;

                {
                    this.f16066 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    String str;
                    int i2 = i;
                    C5898 c5898 = this.f16066;
                    switch (i2) {
                        case 0:
                            c5898.f16068.set(Boolean.TRUE);
                            break;
                        case 1:
                            c5898.f16068.set(Boolean.FALSE);
                            break;
                        case 2:
                            Object obj = methodHookParam.args[0];
                            str = obj instanceof String ? (String) obj : null;
                            if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                                c5898.f16068.set(Boolean.TRUE);
                            }
                            break;
                        case 3:
                            Object obj2 = methodHookParam.args[1];
                            str = obj2 instanceof String ? (String) obj2 : null;
                            if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                                c5898.f16068.set(Boolean.FALSE);
                            }
                            break;
                        default:
                            if (methodHookParam.args[0] == Bitmap.CompressFormat.JPEG && AbstractC4394.m8917(c5898.f16068.get(), Boolean.TRUE)) {
                                methodHookParam.args[0] = Bitmap.CompressFormat.PNG;
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            m11797(method, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰世苏

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C5898 f16066;

                {
                    this.f16066 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    String str;
                    int i22 = i2;
                    C5898 c5898 = this.f16066;
                    switch (i22) {
                        case 0:
                            c5898.f16068.set(Boolean.TRUE);
                            break;
                        case 1:
                            c5898.f16068.set(Boolean.FALSE);
                            break;
                        case 2:
                            Object obj = methodHookParam.args[0];
                            str = obj instanceof String ? (String) obj : null;
                            if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                                c5898.f16068.set(Boolean.TRUE);
                            }
                            break;
                        case 3:
                            Object obj2 = methodHookParam.args[1];
                            str = obj2 instanceof String ? (String) obj2 : null;
                            if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                                c5898.f16068.set(Boolean.FALSE);
                            }
                            break;
                        default:
                            if (methodHookParam.args[0] == Bitmap.CompressFormat.JPEG && AbstractC4394.m8917(c5898.f16068.get(), Boolean.TRUE)) {
                                methodHookParam.args[0] = Bitmap.CompressFormat.PNG;
                            }
                            break;
                    }
                }
            });
        }
        Method methodM11241 = m11241();
        final int i3 = 2;
        m11798(methodM11241, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5898 f16066;

            {
                this.f16066 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                String str;
                int i22 = i3;
                C5898 c5898 = this.f16066;
                switch (i22) {
                    case 0:
                        c5898.f16068.set(Boolean.TRUE);
                        break;
                    case 1:
                        c5898.f16068.set(Boolean.FALSE);
                        break;
                    case 2:
                        Object obj = methodHookParam.args[0];
                        str = obj instanceof String ? (String) obj : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.TRUE);
                        }
                        break;
                    case 3:
                        Object obj2 = methodHookParam.args[1];
                        str = obj2 instanceof String ? (String) obj2 : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.FALSE);
                        }
                        break;
                    default:
                        if (methodHookParam.args[0] == Bitmap.CompressFormat.JPEG && AbstractC4394.m8917(c5898.f16068.get(), Boolean.TRUE)) {
                            methodHookParam.args[0] = Bitmap.CompressFormat.PNG;
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        m11798(methodM11241, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5898 f16066;

            {
                this.f16066 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                String str;
                int i22 = i4;
                C5898 c5898 = this.f16066;
                switch (i22) {
                    case 0:
                        c5898.f16068.set(Boolean.TRUE);
                        break;
                    case 1:
                        c5898.f16068.set(Boolean.FALSE);
                        break;
                    case 2:
                        Object obj = methodHookParam.args[0];
                        str = obj instanceof String ? (String) obj : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.TRUE);
                        }
                        break;
                    case 3:
                        Object obj2 = methodHookParam.args[1];
                        str = obj2 instanceof String ? (String) obj2 : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.FALSE);
                        }
                        break;
                    default:
                        if (methodHookParam.args[0] == Bitmap.CompressFormat.JPEG && AbstractC4394.m8917(c5898.f16068.get(), Boolean.TRUE)) {
                            methodHookParam.args[0] = Bitmap.CompressFormat.PNG;
                        }
                        break;
                }
            }
        });
        final int i5 = 4;
        m11798(Bitmap.class.getDeclaredMethod(AbstractC3056.m6668(-3540581129392508595L), Bitmap.CompressFormat.class, Integer.TYPE, OutputStream.class), new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5898 f16066;

            {
                this.f16066 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                String str;
                int i22 = i5;
                C5898 c5898 = this.f16066;
                switch (i22) {
                    case 0:
                        c5898.f16068.set(Boolean.TRUE);
                        break;
                    case 1:
                        c5898.f16068.set(Boolean.FALSE);
                        break;
                    case 2:
                        Object obj = methodHookParam.args[0];
                        str = obj instanceof String ? (String) obj : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.TRUE);
                        }
                        break;
                    case 3:
                        Object obj2 = methodHookParam.args[1];
                        str = obj2 instanceof String ? (String) obj2 : null;
                        if (str != null && AbstractC5143.m10171(str, AbstractC3056.m6668(-3540579793657679539L), false)) {
                            c5898.f16068.set(Boolean.FALSE);
                        }
                        break;
                    default:
                        if (methodHookParam.args[0] == Bitmap.CompressFormat.JPEG && AbstractC4394.m8917(c5898.f16068.get(), Boolean.TRUE)) {
                            methodHookParam.args[0] = Bitmap.CompressFormat.PNG;
                        }
                        break;
                }
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540581258241527475L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) throws NoSuchMethodException {
        AbstractC3056.m6668(-3540610167666396851L);
        m11242();
        m11241();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m11242() {
        Class<?> declaringClass;
        if (this.f16069.isEmpty()) {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540579441470361267L));
            c9124.m14685(AbstractC3056.m6668(-3540579286851538611L));
            Method methodM14690 = c9124.m14690();
            if (methodM14690 == null) {
                C9124 c91242 = new C9124();
                c91242.m14686(AbstractC3056.m6668(-3540579441470361267L));
                c91242.m14685(AbstractC3056.m6668(-3540579209542127283L), AbstractC3056.m6668(-3540579712053300915L));
                methodM14690 = c91242.m14690();
            }
            if (methodM14690 == null || (declaringClass = methodM14690.getDeclaringClass()) == null) {
                return;
            }
            Method[] declaredMethods = declaringClass.getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                if (AbstractC4394.m8917(method.getName(), AbstractC3056.m6668(-3540579694873431731L))) {
                    arrayList.add(method);
                }
            }
            this.f16069 = arrayList;
        }
    }
}
