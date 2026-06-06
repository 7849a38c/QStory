package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8528 {
    default long getFeatures() {
        return 0L;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    default void mo13998(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (abstractC2896.f9169) {
            mo13997(abstractC2896, obj, type, j);
            return;
        }
        List listMo14077 = mo14077();
        abstractC2896.mo5954();
        int i = 0;
        if (mo14076(abstractC2896)) {
            int size = listMo14077.size();
            while (i < size) {
                if (i != 0) {
                    abstractC2896.mo5937();
                }
                AbstractC8499 abstractC8499 = (AbstractC8499) listMo14077.get(i);
                Object objMo13974 = abstractC8499.mo13974(obj);
                if (objMo13974 == null) {
                    abstractC2896.mo5922();
                } else {
                    abstractC8499.mo13973(abstractC2896, objMo13974.getClass()).m14075(abstractC2896, objMo13974);
                }
                i++;
            }
        } else {
            int size2 = listMo14077.size();
            while (i < size2) {
                if (i != 0) {
                    abstractC2896.mo5937();
                }
                ((AbstractC8499) listMo14077.get(i)).mo13977(abstractC2896, obj);
                i++;
            }
        }
        abstractC2896.mo5950();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    default AbstractC8499 mo14070(long j) {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    default void m14075(AbstractC2896 abstractC2896, Object obj) {
        mo5634(abstractC2896, obj, null, null, 0L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    default boolean mo14076(AbstractC2896 abstractC2896) {
        return (abstractC2896.f9176.f9151 & JSONWriter$Feature.IgnoreNonFieldGetter.mask) != 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    default void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        mo5634(abstractC2896, obj, obj2, type, j);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    default void mo13997(AbstractC2896 abstractC2896, Object obj, Type type, long j) {
        List listMo14077 = mo14077();
        int size = listMo14077.size();
        abstractC2896.mo5995(size);
        for (int i = 0; i < size; i++) {
            ((AbstractC8499) listMo14077.get(i)).mo13977(abstractC2896, obj);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    default List mo14077() {
        return Collections.EMPTY_LIST;
    }
}
