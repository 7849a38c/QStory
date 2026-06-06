package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8494 extends AbstractC8516 {
    @Override // p291.AbstractC8516, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        try {
            boolean zBooleanValue = ((Boolean) mo13974(obj)).booleanValue();
            if (!zBooleanValue) {
                long j = abstractC2896.f9176.f9151 | this.f23618;
                if (this.f23600 == null && (j & JSONWriter$Feature.NotWriteDefaultValue.mask) != 0) {
                    return false;
                }
            }
            m14069(abstractC2896, zBooleanValue);
            return true;
        } catch (RuntimeException e) {
            if (abstractC2896.m6026()) {
                return false;
            }
            throw e;
        }
    }
}
