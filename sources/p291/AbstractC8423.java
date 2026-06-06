package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8423 extends C8426 {

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final Type f23328;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final boolean f23329;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final Class f23330;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public volatile InterfaceC8528 f23331;

    public AbstractC8423(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, null, str3, type, cls, field, method);
        this.f23328 = type;
        this.f23330 = cls;
        this.f23329 = !C8544.m14084(cls);
    }

    @Override // p291.C8426, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC8528 mo13973(AbstractC2896 abstractC2896, Class cls) {
        if (this.f23330 != cls) {
            return super.mo13973(abstractC2896, cls);
        }
        if (this.f23331 != null) {
            return this.f23331;
        }
        InterfaceC8528 interfaceC8528Mo13973 = super.mo13973(abstractC2896, cls);
        this.f23331 = interfaceC8528Mo13973;
        return interfaceC8528Mo13973;
    }

    @Override // p291.C8426, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        AbstractC2896 abstractC28962;
        Object objMo13974 = mo13974(obj);
        if (objMo13974 == null) {
            abstractC2896.mo5922();
            return;
        }
        boolean z = this.f23329 && abstractC2896.m6028();
        if (z) {
            if (objMo13974 == obj) {
                abstractC2896.mo5975("..");
                return;
            }
            String strM6041 = abstractC2896.m6041(objMo13974, this.f23625);
            if (strM6041 != null) {
                abstractC2896.mo5975(strM6041);
                abstractC2896.m6037(objMo13974);
                return;
            }
        }
        InterfaceC8528 interfaceC8528Mo13973 = mo13973(abstractC2896, this.f23330);
        boolean z2 = (abstractC2896.m6032(this.f23618) & JSONWriter$Feature.BeanToArray.mask) != 0;
        boolean z3 = abstractC2896.f9169;
        String str = this.f23625;
        if (z3) {
            Type type = this.f23328;
            if (z2) {
                abstractC28962 = abstractC2896;
                interfaceC8528Mo13973.mo13997(abstractC28962, objMo13974, type, this.f23618);
            } else {
                abstractC28962 = abstractC2896;
                interfaceC8528Mo13973.mo5633(abstractC28962, objMo13974, str, type, this.f23618);
            }
        } else {
            Type type2 = this.f23328;
            if (z2) {
                abstractC28962 = abstractC2896;
                interfaceC8528Mo13973.mo13998(abstractC28962, objMo13974, str, type2, this.f23618);
            } else {
                abstractC28962 = abstractC2896;
                interfaceC8528Mo13973.mo5634(abstractC28962, objMo13974, str, type2, this.f23618);
            }
        }
        if (z) {
            abstractC28962.m6037(objMo13974);
        }
    }

    @Override // p291.C8426, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        AbstractC2896 abstractC28962;
        try {
            Object objMo13974 = mo13974(obj);
            Class cls = this.f23330;
            if (objMo13974 == null) {
                if (((abstractC2896.f9176.f9151 | this.f23618) & (JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask)) == 0) {
                    return false;
                }
                m14057(abstractC2896);
                if (cls.isArray()) {
                    abstractC2896.mo5994();
                    return true;
                }
                if (cls == StringBuffer.class || cls == StringBuilder.class) {
                    abstractC2896.mo6003();
                    return true;
                }
                abstractC2896.m6020(cls);
                return true;
            }
            InterfaceC8528 interfaceC8528Mo13973 = mo13973(abstractC2896, cls);
            if (this.f23336) {
                abstractC28962 = abstractC2896;
                if (C8426.m13980(abstractC28962, objMo13974, this.f23618, this.f23329, interfaceC8528Mo13973)) {
                    return true;
                }
            } else {
                abstractC28962 = abstractC2896;
            }
            m14057(abstractC28962);
            boolean z = abstractC28962.f9169;
            String str = this.f23625;
            Type type = this.f23328;
            if (z) {
                interfaceC8528Mo13973.mo5633(abstractC28962, objMo13974, str, type, this.f23618);
                return true;
            }
            interfaceC8528Mo13973.mo5634(abstractC28962, objMo13974, str, type, this.f23618);
            return true;
        } catch (RuntimeException e) {
            if (abstractC2896.m6026()) {
                return false;
            }
            throw e;
        }
    }
}
