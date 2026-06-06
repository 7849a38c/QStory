package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪世苏兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5905 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540608569938562739L));
            C5906 c5906 = new C5906(0);
            XposedHelpers.findAndHookMethod(clsM11833, AbstractC3056.m6668(-3540608857701371571L), new Object[]{String.class, Boolean.TYPE, c5906});
            XposedHelpers.findAndHookMethod(clsM11833, AbstractC3056.m6668(-3540608776096992947L), new Object[]{String.class, c5906});
        } catch (Exception unused) {
        }
        try {
            XposedHelpers.findAndHookMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540608673017777843L)), AbstractC3056.m6668(-3540611417501879987L), new Object[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540611155508874931L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540611061019594419L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540611537760964275L)), new C5906(1)});
        } catch (Exception unused2) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540608131851898547L);
    }
}
