package p350;

import bsh.C2660;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Proxy;
import lin.xposed.hook.util.qq.QQServiceTool;
import p000.AbstractC6084;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p032.AbstractC6314;

/* JADX INFO: renamed from: 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8862 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static Object m14508() {
        try {
            return QQServiceTool.getMsgServiceOfKernel();
        } catch (Exception e) {
            String str = AbstractC3056.m6668(-3540567076259516083L) + e.getMessage();
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(str, e.toString(), e, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Object m14509(int i, Object obj) {
        Object[] objArr = new Object[0];
        Object objM11389 = AbstractC6084.m11389(objArr, new Class[0], AbstractC6314.m11833(AbstractC3056.m6668(-3540568171476176563L)));
        AbstractC6313.m11832(objM11389, AbstractC3056.m6668(-3540566956000431795L), obj);
        AbstractC6313.m11832(objM11389, AbstractC3056.m6668(-3540566934525595315L), Integer.valueOf(i));
        AbstractC6313.m11832(objM11389, AbstractC3056.m6668(-3540566917345726131L), 1);
        String strM6668 = AbstractC3056.m6668(-3540566887280955059L);
        Boolean bool = Boolean.TRUE;
        AbstractC6313.m11832(objM11389, strM6668, bool);
        AbstractC6313.m11832(objM11389, AbstractC3056.m6668(-3540566822856445619L), bool);
        AbstractC6313.m11832(objM11389, AbstractC3056.m6668(-3540780626328440499L), Boolean.FALSE);
        return objM11389;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Object m14510(C8863 c8863) {
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540567965317746355L));
        Object objNewProxyInstance = Proxy.newProxyInstance(clsM11833.getClassLoader(), new Class[]{clsM11833}, new C2660(c8863, 5));
        AbstractC3056.m6668(-3540667101752872627L);
        objNewProxyInstance.getClass();
        return objNewProxyInstance;
    }
}
