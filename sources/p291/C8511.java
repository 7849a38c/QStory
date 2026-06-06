package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2853;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8511 extends AbstractC8499 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8511(String str, int i, String str2, String str3, Field field) {
        Class cls = Double.TYPE;
        super(str, i, 0L, str2, null, str3, cls, cls, field, null);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return Double.valueOf(m14066(obj));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final double m14066(Object obj) {
        String str = this.f23625;
        if (obj == null) {
            C2941.m6346(str, "field.get error, ");
            return 0.0d;
        }
        try {
            long j = this.f23609;
            return j != -1 ? AbstractC2853.f8919.getDouble(obj, j) : this.f23620.getDouble(obj);
        } catch (IllegalAccessException e) {
            e = e;
            C8173.m13645("field.get error, ", str, e);
            return 0.0d;
        } catch (IllegalArgumentException e2) {
            e = e2;
            C8173.m13645("field.get error, ", str, e);
            return 0.0d;
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        double dM14066 = m14066(obj);
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6024(dM14066, decimalFormat);
        } else {
            abstractC2896.mo5946(dM14066);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        double dM14066 = m14066(obj);
        m14057(abstractC2896);
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6024(dM14066, decimalFormat);
            return true;
        }
        if ((JSONWriter$Feature.WriteNonStringValueAsString.mask & this.f23618) != 0) {
            abstractC2896.mo5972(Double.toString(dM14066));
            return true;
        }
        abstractC2896.mo5946(dM14066);
        return true;
    }
}
