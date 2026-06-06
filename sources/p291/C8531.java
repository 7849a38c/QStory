package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8531 extends C8529 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final AbstractC8499 f23743;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final AbstractC8499 f23744;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final AbstractC8499 f23745;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final AbstractC8499 f23746;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final AbstractC8499 f23747;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final AbstractC8499 f23748;

    public C8531(Class cls, String str, String str2, long j, List list) {
        super(cls, str, str2, j, list);
        this.f23744 = (AbstractC8499) list.get(0);
        this.f23747 = (AbstractC8499) list.get(1);
        this.f23748 = (AbstractC8499) list.get(2);
        this.f23745 = (AbstractC8499) list.get(3);
        this.f23746 = (AbstractC8499) list.get(4);
        this.f23743 = (AbstractC8499) list.get(5);
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final AbstractC8499 mo14070(long j) {
        AbstractC8499 abstractC8499 = this.f23744;
        if (j == abstractC8499.f23607) {
            return abstractC8499;
        }
        AbstractC8499 abstractC84992 = this.f23747;
        if (j == abstractC84992.f23607) {
            return abstractC84992;
        }
        AbstractC8499 abstractC84993 = this.f23748;
        if (j == abstractC84993.f23607) {
            return abstractC84993;
        }
        AbstractC8499 abstractC84994 = this.f23745;
        if (j == abstractC84994.f23607) {
            return abstractC84994;
        }
        AbstractC8499 abstractC84995 = this.f23746;
        if (j == abstractC84995.f23607) {
            return abstractC84995;
        }
        AbstractC8499 abstractC84996 = this.f23743;
        if (j == abstractC84996.f23607) {
            return abstractC84996;
        }
        return null;
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        long j2 = j | this.f23725;
        long j3 = j2 | abstractC2896.f9176.f9151;
        boolean z = (JSONWriter$Feature.BeanToArray.mask & j3) != 0;
        if (abstractC2896.f9169) {
            if (z) {
                mo13997(abstractC2896, obj, type, j);
                return;
            } else {
                mo5633(abstractC2896, obj, obj2, type, j);
                return;
            }
        }
        if (z) {
            mo13998(abstractC2896, obj, obj2, type, j2);
            return;
        }
        if (!this.f23726) {
            if ((JSONWriter$Feature.ErrorOnNoneSerializable.mask & j3) != 0) {
                m14080();
                throw null;
            }
            if ((JSONWriter$Feature.IgnoreNoneSerializable.mask & j3) != 0) {
                abstractC2896.mo5922();
                return;
            }
        }
        if (mo14076(abstractC2896)) {
            m14078(abstractC2896, obj, obj2, type, 0L);
            return;
        }
        abstractC2896.mo5952();
        if ((JSONWriter$Feature.WriteClassName.mask & j2) != 0 || abstractC2896.m6013(obj, j)) {
            m14079(abstractC2896);
        }
        this.f23744.mo13978(abstractC2896, obj);
        this.f23747.mo13978(abstractC2896, obj);
        this.f23748.mo13978(abstractC2896, obj);
        this.f23745.mo13978(abstractC2896, obj);
        this.f23746.mo13978(abstractC2896, obj);
        this.f23743.mo13978(abstractC2896, obj);
        abstractC2896.mo5949();
    }
}
