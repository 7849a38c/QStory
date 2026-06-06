package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.util.AbstractC2853;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8510 extends AbstractC8499 {
    public C8510(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, null, str3, Double.class, Double.class, field, null);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        String str = this.f23625;
        if (obj == null) {
            C2941.m6346(str, "field.get error, ");
            return null;
        }
        long j = this.f23609;
        if (j != -1) {
            try {
                if (!this.f23624.isPrimitive()) {
                    return AbstractC2853.f8919.getObject(obj, j);
                }
            } catch (IllegalAccessException e) {
                e = e;
                C8173.m13645("field.get error, ", str, e);
                return null;
            } catch (IllegalArgumentException e2) {
                e = e2;
                C8173.m13645("field.get error, ", str, e);
                return null;
            }
        }
        return this.f23620.get(obj);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        Double d = (Double) mo13974(obj);
        if (d == null) {
            abstractC2896.m6019();
            return;
        }
        double dDoubleValue = d.doubleValue();
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6024(dDoubleValue, decimalFormat);
        } else {
            abstractC2896.mo5946(dDoubleValue);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        Double d = (Double) mo13974(obj);
        if (d == null) {
            return m14056(abstractC2896);
        }
        m14057(abstractC2896);
        double dDoubleValue = d.doubleValue();
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6024(dDoubleValue, decimalFormat);
            return true;
        }
        abstractC2896.mo5946(dDoubleValue);
        return true;
    }
}
