package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子哲世兰苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8471 extends C8529 {
    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        abstractC2896.getClass();
        abstractC2896.mo5998(this.f23734, this.f23735);
        List list = this.f23720;
        int size = list.size();
        abstractC2896.mo5952();
        for (int i = 0; i < size; i++) {
            ((AbstractC8499) list.get(i)).mo13978(abstractC2896, obj);
        }
        abstractC2896.mo5949();
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (abstractC2896.f9169) {
            mo5633(abstractC2896, obj, obj2, type, j);
            return;
        }
        if (mo14076(abstractC2896)) {
            m14078(abstractC2896, obj, null, null, 0L);
            return;
        }
        abstractC2896.mo5952();
        if ((abstractC2896.m6032(j) & (JSONWriter$Feature.WriteClassName.mask | JSONWriter$Feature.WriteThrowableClassName.mask)) != 0) {
            m14079(abstractC2896);
        }
        Iterator it = this.f23720.iterator();
        while (it.hasNext()) {
            ((AbstractC8499) it.next()).mo13978(abstractC2896, obj);
        }
        abstractC2896.mo5949();
    }
}
