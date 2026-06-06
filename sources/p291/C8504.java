package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2853;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8504 extends AbstractC8499 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8504(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Float.TYPE;
        super(str, i, j, str2, null, str3, cls, cls, field, null);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return Float.valueOf(m14060(obj));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final float m14060(Object obj) {
        String str = this.f23625;
        if (obj == null) {
            C2941.m6346(str, "field.get error, ");
            return 0.0f;
        }
        try {
            long j = this.f23609;
            return j != -1 ? AbstractC2853.f8919.getFloat(obj, j) : this.f23620.getFloat(obj);
        } catch (IllegalAccessException e) {
            e = e;
            C8173.m13645("field.get error, ", str, e);
            return 0.0f;
        } catch (IllegalArgumentException e2) {
            e = e2;
            C8173.m13645("field.get error, ", str, e);
            return 0.0f;
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        float fM14060 = m14060(obj);
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6021(fM14060, decimalFormat);
        } else {
            abstractC2896.mo5938(fM14060);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        float fM14060 = m14060(obj);
        m14057(abstractC2896);
        DecimalFormat decimalFormat = this.f23619;
        if (decimalFormat != null) {
            abstractC2896.m6021(fM14060, decimalFormat);
            return true;
        }
        if ((JSONWriter$Feature.WriteNonStringValueAsString.mask & this.f23618) != 0) {
            abstractC2896.mo5972(Float.toString(fM14060));
            return true;
        }
        abstractC2896.mo5938(fM14060);
        return true;
    }
}
