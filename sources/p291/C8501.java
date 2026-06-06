package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8501 extends C8508 {
    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        try {
            return this.f23610.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            C2941.m6343("invoke getter method error, ", this.f23625, e);
            return null;
        }
    }

    @Override // p291.C8508, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        Enum r7 = (Enum) mo13974(obj);
        if (r7 != null) {
            m14064(abstractC2896, r7);
            return true;
        }
        if (((abstractC2896.f9176.f9151 | this.f23618) & JSONWriter$Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m14057(abstractC2896);
        abstractC2896.mo5922();
        return true;
    }
}
