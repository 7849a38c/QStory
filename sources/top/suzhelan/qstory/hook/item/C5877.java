package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p035.AbstractC6336;
import p038.C6408;
import p316.C8672;
import top.suzhelan.qstory.hook.api.C5817;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世哲兰楪苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5877 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final HashSet f16047 = new HashSet();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f16048 = 682529568;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540447250966924979L));
        final int i = 1;
        if (AbstractC6336.f17459 >= 5626) {
            final int i2 = 0;
            m11797(classLoader.loadClass(AbstractC3056.m6668(-3540511898814664371L)).getDeclaredMethod(AbstractC3056.m6668(-3540515309018697395L), null), new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子世哲苏兰楪

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C5877 f16053;

                {
                    this.f16053 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i3 = i2;
                    Class cls = Long.TYPE;
                    C5877 c5877 = this.f16053;
                    switch (i3) {
                        case 0:
                            Object result = methodHookParam.getResult();
                            Integer num = (Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540628137809563315L), result);
                            if (num != null && num.intValue() == 8194) {
                                AbstractC6313.m11832(result, AbstractC3056.m6668(-3540628137809563315L), 2);
                                c5877.f16047.add((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), result));
                            }
                            break;
                        default:
                            Object result2 = methodHookParam.getResult();
                            AbstractC3056.m6668(-3540621987416395443L);
                            result2.getClass();
                            if (((Integer) result2).intValue() == 8194) {
                                methodHookParam.setResult(2);
                                c5877.f16047.add((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), methodHookParam.thisObject));
                            }
                            break;
                    }
                }
            });
        } else {
            m11797(clsLoadClass.getDeclaredMethod(AbstractC3056.m6668(-3540627815687016115L), null), new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子世哲苏兰楪

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C5877 f16053;

                {
                    this.f16053 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i3 = i;
                    Class cls = Long.TYPE;
                    C5877 c5877 = this.f16053;
                    switch (i3) {
                        case 0:
                            Object result = methodHookParam.getResult();
                            Integer num = (Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540628137809563315L), result);
                            if (num != null && num.intValue() == 8194) {
                                AbstractC6313.m11832(result, AbstractC3056.m6668(-3540628137809563315L), 2);
                                c5877.f16047.add((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), result));
                            }
                            break;
                        default:
                            Object result2 = methodHookParam.getResult();
                            AbstractC3056.m6668(-3540621987416395443L);
                            result2.getClass();
                            if (((Integer) result2).intValue() == 8194) {
                                methodHookParam.setResult(2);
                                c5877.f16047.add((Long) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540511538037411507L), methodHookParam.thisObject));
                            }
                            break;
                    }
                }
            });
        }
        HashMap map = C5817.f15949;
        C8672.m14349(this, new C6408(this, i));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540629576623607475L);
    }
}
