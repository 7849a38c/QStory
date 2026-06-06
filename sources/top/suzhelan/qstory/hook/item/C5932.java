package top.suzhelan.qstory.hook.item;

import android.content.Context;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p394.C9128;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏兰世楪哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5932 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM14698;
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            try {
                C9128 c9128 = new C9128();
                c9128.m14696(AbstractC3056.m6668(-3540574983294308019L));
                c9128.m14696(AbstractC3056.m6668(-3540575309711822515L));
                c9128.m14696(AbstractC3056.m6668(-3540575288236986035L));
                clsM14698 = c9128.m14698();
            } catch (Exception e) {
                e.printStackTrace();
                clsM14698 = null;
            }
            if (clsM14698 != null) {
                Constructor<?>[] declaredConstructors = clsM14698.getDeclaredConstructors();
                declaredConstructors.getClass();
                for (Constructor<?> constructor : declaredConstructors) {
                    XposedBridge.hookMethod(constructor, new C5936(this, 0));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            Class clsFindClassIfExists = XposedHelpers.findClassIfExists(AbstractC3056.m6668(-3540576890259787443L), classLoader);
            if (clsFindClassIfExists != null) {
                String strM6668 = AbstractC3056.m6668(-3540576744230899379L);
                Class cls = Boolean.TYPE;
                Class cls2 = Integer.TYPE;
                XposedHelpers.findAndHookMethod(clsFindClassIfExists, strM6668, new Object[]{Context.class, String.class, CharSequence.class, String.class, String.class, cls, cls2, cls2, View.OnClickListener.class, View.OnClickListener.class, new C5936(this, 1)});
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
