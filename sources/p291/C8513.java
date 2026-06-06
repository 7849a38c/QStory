package p291;

import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.util.AbstractC2853;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8513 extends AbstractC8494 {
    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return Boolean.valueOf(m14067(obj));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final boolean m14067(Object obj) {
        String str = this.f23625;
        if (obj == null) {
            C2941.m6346(str, "field.get error, ");
            return false;
        }
        try {
            long j = this.f23609;
            return j != -1 ? AbstractC2853.f8919.getBoolean(obj, j) : this.f23620.getBoolean(obj);
        } catch (IllegalAccessException e) {
            e = e;
            C8173.m13645("field.get error, ", str, e);
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            C8173.m13645("field.get error, ", str, e);
            return false;
        }
    }
}
