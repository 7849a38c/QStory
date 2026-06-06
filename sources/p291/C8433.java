package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2941;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8433 extends AbstractC8440 {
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

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        List list = (List) mo13974(obj);
        if (list == null) {
            abstractC2896.mo5922();
        } else {
            m13990(abstractC2896, list);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        try {
            List list = (List) mo13974(obj);
            long j = abstractC2896.f9176.f9151 | this.f23618;
            if (list == null) {
                if (((JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask | JSONWriter$Feature.WriteNullListAsEmpty.mask) & j) == 0) {
                    return false;
                }
                m14057(abstractC2896);
                abstractC2896.mo5993(j);
                return true;
            }
            if ((j & JSONWriter$Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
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
        } catch (JSONException e) {
            if (abstractC2896.m6026()) {
                return false;
            }
            throw e;
        }
    }
}
