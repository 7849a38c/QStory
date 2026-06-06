package top.suzhelan.qstory.hook.item.chat;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import lin.xposed.hook.view.main.itemview.C5564;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪兰世苏哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5849 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        String[] strArr = {AbstractC3056.m6668(-3540515712745623219L), AbstractC3056.m6668(-3540516498724638387L)};
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
        C6312 c6312M11821 = C6312.m11821(clsM118332);
        c6312M11821.f17407.f3616 = clsM11833;
        Method methodM11822 = c6312M11821.m11822();
        C6312 c6312M118212 = C6312.m11821(clsM118332);
        c6312M118212.f17407.f3616 = List.class;
        Method methodM118222 = c6312M118212.m11822();
        for (int i = 0; i < 2; i++) {
            C6312 c6312M11820 = C6312.m11820(strArr[i]);
            String name = methodM118222.getName();
            C1245 c1245 = c6312M11820.f17407;
            c1245.f3617 = name;
            c1245.f3616 = List.class;
            m11797(c6312M11820.m11822(), new C5564(methodM11822, clsM11833, this, 4));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540589680672394931L);
    }
}
