package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p392.AbstractC9118;
import p392.C9122;
import p394.C9124;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世兰哲楪苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5871 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM14655;
        Object next;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        try {
            Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540633721267048115L));
            if (clsM146552 == null) {
                clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540634073454366387L));
            }
            if (clsM146552 != null) {
                XposedBridge.hookAllConstructors(clsM146552, new C5875(this, 0));
                C9124 c9124 = new C9124();
                c9124.f25513 = clsM146552;
                c9124.m14685(AbstractC3056.m6668(-3540632222323461811L), AbstractC3056.m6668(-3540632145014050483L), AbstractC3056.m6668(-3540632106359344819L));
                ArrayList arrayListM14692 = c9124.m14692();
                AbstractC3056.m6668(-3540618113355894451L);
                Iterator it = arrayListM14692.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((Method) next).getParameterTypes().length == 3) {
                            break;
                        }
                    }
                }
                Method method = (Method) next;
                if (method != null) {
                    XposedBridge.hookMethod(method, new C5875(this, 1));
                }
            }
            Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540519492316843699L));
            if (clsM146553 != null) {
                C9124 c91242 = new C9124();
                c91242.f25513 = clsM146553;
                c91242.m14685(AbstractC3056.m6668(-3540632084884508339L), AbstractC3056.m6668(-3540631981805293235L), AbstractC3056.m6668(-3540632424186924723L));
                Method methodM14690 = c91242.m14690();
                if (methodM14690 == null && (clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540632316812742323L))) != null) {
                    C9122 c9122M14677 = C9122.m14677(clsM14655);
                    c9122M14677.f25499 = AbstractC3056.m6668(-3540632686179929779L);
                    Method method2 = (Method) c9122M14677.m14683();
                    if (method2 != null) {
                        C9124 c91243 = new C9124();
                        c91243.f25513 = clsM146553;
                        c91243.f25518.addAll(Arrays.asList(method2));
                        methodM14690 = c91243.m14690();
                    }
                }
                if (methodM14690 != null) {
                    XposedBridge.hookMethod(methodM14690, new C5875(this, 2));
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540633755626786483L);
    }
}
