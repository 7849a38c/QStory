package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8520 extends C8529 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ int f23662 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final Comparable f23663;

    public C8520(Class cls, String str, String str2, String str3, long j, ArrayList arrayList) {
        super(cls, str, str2, j, arrayList);
        this.f23663 = str3;
    }

    @Override // p291.C8529
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public JSONObject mo14071(Object obj, long j) {
        switch (this.f23662) {
            case 1:
                return JSONObject.of((String) this.f23663, (Object) super.mo14071(obj, j));
            default:
                return super.mo14071(obj, j);
        }
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public AbstractC8499 mo14070(long j) {
        switch (this.f23662) {
            case 0:
                AbstractC8499 abstractC8499 = (AbstractC8499) this.f23663;
                if (j == abstractC8499.f23607) {
                    return abstractC8499;
                }
                return null;
            default:
                return super.mo14070(j);
        }
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        switch (this.f23662) {
            case 1:
                abstractC2896.mo5952();
                abstractC2896.mo5986((String) this.f23663);
                super.mo5633(abstractC2896, obj, obj2, type, j);
                abstractC2896.mo5949();
                break;
            default:
                super.mo5633(abstractC2896, obj, obj2, type, j);
                break;
        }
    }

    @Override // p291.C8529, p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        int i = this.f23662;
        Comparable comparable = this.f23663;
        switch (i) {
            case 0:
                long j2 = j | this.f23725;
                long j3 = abstractC2896.f9176.f9151 | j2;
                if (abstractC2896.f9169) {
                    if ((JSONWriter$Feature.BeanToArray.mask & j3) != 0) {
                        mo13997(abstractC2896, obj, type, j);
                        return;
                    } else {
                        mo5633(abstractC2896, obj, obj2, type, j);
                        return;
                    }
                }
                if ((JSONWriter$Feature.BeanToArray.mask & j3) != 0) {
                    mo13998(abstractC2896, obj, obj2, type, j);
                    return;
                }
                if (!this.f23726) {
                    if ((JSONWriter$Feature.ErrorOnNoneSerializable.mask & j3) != 0) {
                        m14080();
                        throw null;
                    }
                    if ((j3 & JSONWriter$Feature.IgnoreNoneSerializable.mask) != 0) {
                        abstractC2896.mo5922();
                        return;
                    }
                }
                if (mo14076(abstractC2896)) {
                    m14078(abstractC2896, obj, obj2, type, 0L);
                    return;
                }
                abstractC2896.mo5952();
                if ((j2 & JSONWriter$Feature.WriteClassName.mask) != 0 || abstractC2896.m6013(obj, j)) {
                    m14079(abstractC2896);
                }
                ((AbstractC8499) comparable).mo13978(abstractC2896, obj);
                abstractC2896.mo5949();
                return;
            default:
                abstractC2896.mo5952();
                abstractC2896.mo5986((String) comparable);
                abstractC2896.mo5934();
                super.mo5634(abstractC2896, obj, obj2, type, j);
                abstractC2896.mo5949();
                return;
        }
    }

    public C8520(Class cls, String str, String str2, long j, List list) {
        super(cls, str, str2, j, list);
        this.f23663 = (AbstractC8499) list.get(0);
    }
}
