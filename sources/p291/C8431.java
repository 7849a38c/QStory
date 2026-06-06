package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2894;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8431 extends AbstractC8440 {
    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        String strM6041;
        List list = (List) mo13974(obj);
        if (list == null) {
            abstractC2896.mo5922();
            return;
        }
        boolean zM6028 = abstractC2896.m6028();
        if (zM6028 && (strM6041 = abstractC2896.m6041(list, this.f23625)) != null) {
            abstractC2896.mo5975(strM6041);
            abstractC2896.m6037(list);
        } else {
            m13990(abstractC2896, list);
            if (zM6028) {
                abstractC2896.m6037(list);
            }
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        List list = (List) mo13974(obj);
        C2894 c2894 = abstractC2896.f9176;
        if (list == null) {
            long j = this.f23618 | c2894.f9151;
            if (((JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask | JSONWriter$Feature.WriteNullListAsEmpty.mask) & j) == 0) {
                return false;
            }
            m14057(abstractC2896);
            abstractC2896.mo5993(j);
            return true;
        }
        String strM6042 = abstractC2896.m6042(this, list);
        if (strM6042 != null) {
            m14057(abstractC2896);
            abstractC2896.mo5975(strM6042);
            abstractC2896.m6037(list);
            return true;
        }
        if (this.f23353 == String.class) {
            m13991(abstractC2896, list);
        } else {
            m13993(abstractC2896, list);
        }
        abstractC2896.m6037(list);
        return true;
    }
}
