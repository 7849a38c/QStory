package top.suzhelan.qstory.hook.item;

import android.app.Activity;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p026.InterfaceC6290;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏兰哲楪世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5934 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String[][] f16125 = {new String[]{AbstractC3056.m6668(-3540575240992345779L), AbstractC3056.m6668(-3540575228107443891L)}, new String[]{AbstractC3056.m6668(-3540575133618163379L), AbstractC3056.m6668(-3540575103553392307L)}};

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        String strM6668 = AbstractC3056.m6668(-3540575842287767219L);
        Class cls = Integer.TYPE;
        final int i = 0;
        m11798(Activity.class.getMethod(strM6668, String.class, cls, cls), new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰世哲楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5934 f16123;

            {
                this.f16123 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i2 = i;
                C5934 c5934 = this.f16123;
                switch (i2) {
                    case 0:
                        Object obj = methodHookParam.args[0];
                        AbstractC3056.m6668(-3540664284254326451L);
                        obj.getClass();
                        String str = (String) obj;
                        for (String[] strArr : c5934.f16125) {
                            if (AbstractC4394.m8917(strArr[1], str)) {
                                methodHookParam.setResult(0);
                            }
                            break;
                        }
                        break;
                    default:
                        Object obj2 = methodHookParam.args[0];
                        AbstractC3056.m6668(-3540664284254326451L);
                        obj2.getClass();
                        String str2 = (String) obj2;
                        for (String[] strArr2 : c5934.f16125) {
                            if (AbstractC4394.m8917(strArr2[1], str2)) {
                                methodHookParam.setResult(0);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m11798(Activity.class.getMethod(AbstractC3056.m6668(-3540575773568290483L), String.class), new InterfaceC6290(this) { // from class: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰世哲楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C5934 f16123;

            {
                this.f16123 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i2;
                C5934 c5934 = this.f16123;
                switch (i22) {
                    case 0:
                        Object obj = methodHookParam.args[0];
                        AbstractC3056.m6668(-3540664284254326451L);
                        obj.getClass();
                        String str = (String) obj;
                        for (String[] strArr : c5934.f16125) {
                            if (AbstractC4394.m8917(strArr[1], str)) {
                                methodHookParam.setResult(0);
                            }
                            break;
                        }
                        break;
                    default:
                        Object obj2 = methodHookParam.args[0];
                        AbstractC3056.m6668(-3540664284254326451L);
                        obj2.getClass();
                        String str2 = (String) obj2;
                        for (String[] strArr2 : c5934.f16125) {
                            if (AbstractC4394.m8917(strArr2[1], str2)) {
                                methodHookParam.setResult(0);
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540575515870252723L);
    }
}
