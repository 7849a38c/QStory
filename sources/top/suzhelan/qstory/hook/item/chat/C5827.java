package top.suzhelan.qstory.hook.item.chat;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import org.luckypray.dexkit.query.enums.MatchType;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p392.AbstractC9118;
import p394.C9124;
import p394.C9125;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子世哲楪苏兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5827 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f15962;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static Method m11183() {
        C9124 c9124 = new C9124();
        c9124.m14686(AbstractC3056.m6668(-3540592687149502131L));
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540593103761329843L));
        clsM14655.getClass();
        c9124.m14687(clsM14655);
        c9124.m14685(AbstractC3056.m6668(-3540592944847539891L), AbstractC3056.m6668(-3540645760060378803L));
        Method methodM14690 = c9124.m14690();
        if (methodM14690 != null) {
            return methodM14690;
        }
        C9124 c91242 = new C9124();
        c91242.m14686(AbstractC3056.m6668(-3540592687149502131L));
        Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540511898814664371L));
        clsM146552.getClass();
        c91242.m14687(clsM146552);
        c91242.m14685(AbstractC3056.m6668(-3540592944847539891L), AbstractC3056.m6668(-3540645760060378803L));
        Method methodM146902 = c91242.m14690();
        if (methodM146902 != null) {
            return methodM146902;
        }
        C9124 c91243 = new C9124();
        c91243.m14686(AbstractC3056.m6668(-3540592687149502131L));
        Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540511898814664371L));
        clsM146553.getClass();
        c91243.m14687(clsM146553);
        c91243.m14685(AbstractC3056.m6668(-3540593438768778931L));
        return c91243.m14690();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m11184() throws NoSuchFieldException, NoSuchMethodException {
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540511898814664371L));
        clsM14655.getClass();
        Method method = clsM14655.getMethod(AbstractC3056.m6668(-3540515309018697395L), null);
        Field field = method.getReturnType().getField(AbstractC3056.m6668(-3540593318509694643L));
        C9124 c9124 = new C9124();
        c9124.m14686(AbstractC3056.m6668(-3540593245495250611L));
        c9124.f25511 = Boolean.TYPE;
        c9124.m14687(clsM14655);
        c9124.f25518.addAll(Arrays.asList(method));
        Field field2 = new Field[]{field}[0];
        C9125 c9125 = new C9125();
        c9125.f25526 = field2.getDeclaringClass();
        c9125.f25525 = field2.getName();
        c9125.f25524 = field2.getType();
        c9125.f25523 = field2.getModifiers();
        c9125.f25528 = MatchType.Equals;
        c9124.f25516.add(c9125);
        return c9124.m14690();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws NoSuchFieldException, NoSuchMethodException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method methodM11184 = m11184();
        Method methodM11183 = m11183();
        if (methodM11184 == null) {
            m11798(methodM11183, new C5864(9));
            return;
        }
        final int i = 0;
        m11798(methodM11183, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏兰哲楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5827 f15981;

            {
                this.f15981 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i2 = i;
                C5827 c5827 = this.f15981;
                switch (i2) {
                    case 0:
                        c5827.f15962 = true;
                        break;
                    case 1:
                        c5827.f15962 = false;
                        break;
                    default:
                        if (c5827.f15962) {
                            methodHookParam.setResult(Boolean.TRUE);
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m11797(methodM11183, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏兰哲楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5827 f15981;

            {
                this.f15981 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i2;
                C5827 c5827 = this.f15981;
                switch (i22) {
                    case 0:
                        c5827.f15962 = true;
                        break;
                    case 1:
                        c5827.f15962 = false;
                        break;
                    default:
                        if (c5827.f15962) {
                            methodHookParam.setResult(Boolean.TRUE);
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        m11798(methodM11184, new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏兰哲楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5827 f15981;

            {
                this.f15981 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i3;
                C5827 c5827 = this.f15981;
                switch (i22) {
                    case 0:
                        c5827.f15962 = true;
                        break;
                    case 1:
                        c5827.f15962 = false;
                        break;
                    default:
                        if (c5827.f15962) {
                            methodHookParam.setResult(Boolean.TRUE);
                        }
                        break;
                }
            }
        });
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) throws NoSuchFieldException, NoSuchMethodException {
        AbstractC3056.m6668(-3540610167666396851L);
        m11184();
        m11183();
    }
}
