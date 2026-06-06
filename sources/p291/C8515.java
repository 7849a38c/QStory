package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.util.AbstractC2853;
import java.lang.reflect.Field;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8515 extends AbstractC8499 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8515(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Character.TYPE;
        super(str, i, j, str2, null, str3, cls, cls, field, null);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return Character.valueOf(m14068(obj));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final char m14068(Object obj) {
        String str = this.f23625;
        if (obj == null) {
            C2941.m6346(str, "field.get error, ");
            return (char) 0;
        }
        try {
            long j = this.f23609;
            return j != -1 ? AbstractC2853.f8919.getChar(obj, j) : this.f23620.getChar(obj);
        } catch (IllegalAccessException e) {
            e = e;
            C8173.m13645("field.get error, ", str, e);
            return (char) 0;
        } catch (IllegalArgumentException e2) {
            e = e2;
            C8173.m13645("field.get error, ", str, e);
            return (char) 0;
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        abstractC2896.mo5935(m14068(obj));
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        char cM14068 = m14068(obj);
        m14057(abstractC2896);
        abstractC2896.mo5935(cM14068);
        return true;
    }
}
