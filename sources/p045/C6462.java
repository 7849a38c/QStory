package p045;

import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.C4460;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4462;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4893;
import kotlin.reflect.jvm.internal.impl.types.C4873;
import kotlin.reflect.jvm.internal.impl.types.C4884;
import p049.AbstractC6522;
import p079.AbstractC6982;
import p079.AbstractC6985;
import p102.AbstractC7262;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲楪苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6462 extends AbstractC4893 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6461 f17747;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6462(C6461 c6461) {
        super(c6461.f17742);
        this.f17747 = c6461;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC4872
    public final List getParameters() {
        return this.f17747.f17740;
    }

    public final String toString() {
        return this.f17747.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4908
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C4460 mo9219() {
        return C4460.f13085;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4908
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo9220() {
        List<C4687> listM13658;
        C6461 c6461 = this.f17747;
        int i = c6461.f17743;
        AbstractC6469 abstractC6469 = c6461.f17746;
        C6458 c6458 = C6458.f17737;
        if (AbstractC4394.m8917(abstractC6469, c6458)) {
            listM13658 = AbstractC8186.m13659(C6461.f17739);
        } else if (AbstractC4394.m8917(abstractC6469, C6465.f17751)) {
            listM13658 = AbstractC8186.m13658(C6461.f17738, new C4687(AbstractC6522.f17856, c6458.m11950(i)));
        } else {
            C6468 c6468 = C6468.f17757;
            if (AbstractC4394.m8917(abstractC6469, c6468)) {
                listM13658 = AbstractC8186.m13659(C6461.f17739);
            } else {
                if (!AbstractC4394.m8917(abstractC6469, C6464.f17750)) {
                    int i2 = AbstractC7262.f19366;
                    C5880.m11233("should not be called");
                    return null;
                }
                listM13658 = AbstractC8186.m13658(C6461.f17738, new C4687(AbstractC6522.f17841, c6468.m11950(i)));
            }
        }
        InterfaceC4485 interfaceC4485Mo9038 = ((AbstractC6982) c6461.f17745).mo9038();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listM13658, 10));
        for (C4687 c4687 : listM13658) {
            AbstractC6985 abstractC6985M9087 = AbstractC4490.m9087(interfaceC4485Mo9038, c4687);
            if (abstractC6985M9087 == null) {
                C4210.m8629(c4687, "Built-in class ", " not found");
                return null;
            }
            List listM8803 = AbstractC4343.m8803(abstractC6985M9087.mo9011().getParameters().size(), c6461.f17740);
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(listM8803, 10));
            Iterator it = listM8803.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C4884(((InterfaceC4462) it.next()).mo9035()));
            }
            C4873.f14171.getClass();
            arrayList.add(AbstractC4892.m9820(C4873.f14172, abstractC6985M9087, arrayList2));
        }
        return AbstractC4343.m8804(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4893, kotlin.reflect.jvm.internal.impl.types.InterfaceC4872
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final InterfaceC4476 mo9221() {
        return this.f17747;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC4872
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final boolean mo9222() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4893
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final AbstractC6985 mo9221() {
        return this.f17747;
    }
}
