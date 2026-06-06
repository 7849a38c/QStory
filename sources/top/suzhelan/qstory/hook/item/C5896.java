package top.suzhelan.qstory.hook.item;

import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XposedHelpers;
import io.ktor.util.C4206;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.matchers.C5708;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p368.C8955;
import p392.C9122;
import p394.C9126;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子哲楪世苏兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5896 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Method f16064;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f16065 = AbstractC3056.m6668(-3540578406383242931L);

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        Class clsFindClassIfExists = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540578745685659315L), classLoader);
        if (clsFindClassIfExists == null && (clsFindClassIfExists = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540579063513239219L), classLoader)) == null) {
            return;
        }
        XposedHelpers.findAndHookMethod(clsFindClassIfExists, AbstractC3056.m6668(-3540577169432661683L), new Object[]{Integer.TYPE, View.class, ViewGroup.class, new C5811(this, 10)});
        Method method = this.f16064;
        if (method != null) {
            m11797(method, new C5880(11));
        } else {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540578380613439155L));
            throw null;
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540578861649776307L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        Method methodM6902 = c3069.m6902(this.f16065);
        AbstractC3056.m6668(-3540612246430568115L);
        methodM6902.getClass();
        AbstractC3056.m6668(-3540421691616546483L);
        this.f16064 = methodM6902;
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        DexKitBridge dexKitBridgeM14694 = C9126.m14694();
        C8955 c8955 = new C8955();
        AbstractC3056.m6668(-3540577474375339699L);
        C4206 c4206 = new C4206(15);
        C5708 c5708 = new C5708();
        c4206.invoke(c5708);
        c8955.f25184 = c5708;
        C9122 c9122M14678 = C9122.m14678(dexKitBridgeM14694.m11039(c8955).single().m11066().f15727);
        c9122M14678.m14682(Integer.TYPE, Object.class);
        Method method = (Method) c9122M14678.m14683();
        if (method != null) {
            c3069.m6900(method, this.f16065);
        }
    }
}
