package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8532 extends C8529 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final AbstractC8499 f23749;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final AbstractC8499 f23750;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final AbstractC8499 f23751;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final AbstractC8499 f23752;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final AbstractC8499 f23753;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final AbstractC8499 f23754;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final AbstractC8499 f23755;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final AbstractC8499 f23756;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final AbstractC8499 f23757;

    public C8532(Class cls, String str, String str2, long j, List list) {
        super(cls, str, str2, j, list);
        this.f23753 = (AbstractC8499) list.get(0);
        this.f23756 = (AbstractC8499) list.get(1);
        this.f23757 = (AbstractC8499) list.get(2);
        this.f23754 = (AbstractC8499) list.get(3);
        this.f23755 = (AbstractC8499) list.get(4);
        this.f23752 = (AbstractC8499) list.get(5);
        this.f23751 = (AbstractC8499) list.get(6);
        this.f23750 = (AbstractC8499) list.get(7);
        this.f23749 = (AbstractC8499) list.get(8);
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final AbstractC8499 mo14070(long j) {
        AbstractC8499 abstractC8499 = this.f23753;
        if (j == abstractC8499.f23607) {
            return abstractC8499;
        }
        AbstractC8499 abstractC84992 = this.f23756;
        if (j == abstractC84992.f23607) {
            return abstractC84992;
        }
        AbstractC8499 abstractC84993 = this.f23757;
        if (j == abstractC84993.f23607) {
            return abstractC84993;
        }
        AbstractC8499 abstractC84994 = this.f23754;
        if (j == abstractC84994.f23607) {
            return abstractC84994;
        }
        AbstractC8499 abstractC84995 = this.f23755;
        if (j == abstractC84995.f23607) {
            return abstractC84995;
        }
        AbstractC8499 abstractC84996 = this.f23752;
        if (j == abstractC84996.f23607) {
            return abstractC84996;
        }
        AbstractC8499 abstractC84997 = this.f23751;
        if (j == abstractC84997.f23607) {
            return abstractC84997;
        }
        AbstractC8499 abstractC84998 = this.f23750;
        if (j == abstractC84998.f23607) {
            return abstractC84998;
        }
        AbstractC8499 abstractC84999 = this.f23749;
        if (j == abstractC84999.f23607) {
            return abstractC84999;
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
        this.f23753.mo13978(abstractC2896, obj);
        this.f23756.mo13978(abstractC2896, obj);
        this.f23757.mo13978(abstractC2896, obj);
        this.f23754.mo13978(abstractC2896, obj);
        this.f23755.mo13978(abstractC2896, obj);
        this.f23752.mo13978(abstractC2896, obj);
        this.f23751.mo13978(abstractC2896, obj);
        this.f23750.mo13978(abstractC2896, obj);
        this.f23749.mo13978(abstractC2896, obj);
        abstractC2896.mo5949();
    }
}
