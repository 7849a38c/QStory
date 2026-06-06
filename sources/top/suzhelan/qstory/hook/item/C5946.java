package top.suzhelan.qstory.hook.item;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import lin.xposed.hook.view.main.itemview.C5564;
import net.bytebuddy.description.method.MethodDescription;
import p007.AbstractC6133;
import p026.AbstractC6289;
import p026.C6291;
import p032.AbstractC6314;
import p032.C6312;
import p253.AbstractC8186;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏楪兰哲世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5946 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static Object f16131;

    static {
        AbstractC3056.m6668(-3540636663319645875L);
        AbstractC3056.m6668(-3540636714859253427L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static void m11269(String str, int i, Object obj, Object obj2, Class cls, Class cls2) {
        try {
            Object objNewInstance = cls.newInstance();
            XposedHelpers.setIntField(objNewInstance, AbstractC3056.m6668(-3540515197349547699L), 4);
            XposedHelpers.setIntField(obj, AbstractC3056.m6668(-3540436234375810739L), 2);
            XposedHelpers.setIntField(obj, AbstractC3056.m6668(-3540570340434661043L), 0);
            XposedHelpers.setObjectField(objNewInstance, AbstractC3056.m6668(-3540637127176113843L), obj);
            XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540516765012610739L), new Object[]{cls2.getConstructor(Integer.TYPE, String.class, String.class).newInstance(Integer.valueOf(i == 0 ? 1 : 2), str, AbstractC3056.m6668(-3540498958078201523L)), AbstractC8186.m13669(objNewInstance), null});
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            AbstractC6133.m11544(-3540570271715184307L, sb, str);
            sb.append(AbstractC3056.m6668(-3540570198700740275L));
            sb.append(e.getMessage());
            XposedBridge.log(sb.toString());
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        String[] strArr = {AbstractC3056.m6668(-3540522790851727027L)};
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
        C6312 c6312M11821 = C6312.m11821(clsM118332);
        c6312M11821.f17407.f3616 = clsM11833;
        Method methodM11822 = c6312M11821.m11822();
        C6312 c6312M118212 = C6312.m11821(clsM118332);
        c6312M118212.f17407.f3616 = List.class;
        Method methodM118222 = c6312M118212.m11822();
        C6312 c6312M11820 = C6312.m11820(strArr[0]);
        String name = methodM118222.getName();
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3617 = name;
        c1245.f3616 = List.class;
        XposedBridge.hookMethod(c6312M11820.m11822(), new C6291(this, new C5564(methodM11822, clsM11833, this, 3)));
        try {
            Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540569657534860979L));
            Field declaredField = clsM118333.getDeclaredField(AbstractC3056.m6668(-3540570005427211955L));
            declaredField.setAccessible(true);
            String strM6668 = AbstractC3056.m6668(-3540569975362440883L);
            Class cls = Integer.TYPE;
            Method declaredMethod = clsM118333.getDeclaredMethod(strM6668, cls, String.class, cls);
            declaredMethod.setAccessible(true);
            XposedBridge.hookMethod(declaredMethod, new C5908(declaredField, this, classLoader));
        } catch (Exception e) {
            XposedBridge.log(AbstractC3056.m6668(-3540569906642964147L) + e.getMessage());
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540636650434743987L);
    }
}
