package p079;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.storage.C4846;
import p052.InterfaceC6539;
import p101.C7251;
import p253.AbstractC8186;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C7003 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7000 f18829;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18830;

    public /* synthetic */ C7003(C7000 c7000, int i) {
        this.f18830 = i;
        this.f18829 = c7000;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f18830;
        C7000 c7000 = this.f18829;
        switch (i) {
            case 0:
                C6984 c6984 = c7000.f18819;
                c6984.m12279();
                C7013 c7013 = (C7013) c6984.f18700.getValue();
                C4686 c4686 = c7000.f18816;
                c7013.getClass();
                c4686.getClass();
                ArrayList arrayList = new ArrayList();
                c7013.mo8963(c4686, arrayList);
                return arrayList;
            case 1:
                C6984 c69842 = c7000.f18819;
                c69842.m12279();
                return Boolean.valueOf(AbstractC4490.m9091((C7013) c69842.f18700.getValue(), c7000.f18816));
            default:
                C4846 c4846 = c7000.f18817;
                InterfaceC5087[] interfaceC5087Arr = C7000.f18814;
                boolean zBooleanValue = ((Boolean) AbstractC9121.m14670(c4846, interfaceC5087Arr[1])).booleanValue();
                C4686 c46862 = c7000.f18816;
                C6984 c69843 = c7000.f18819;
                if (zBooleanValue) {
                    return C7251.f19340;
                }
                List list = (List) AbstractC9121.m14670(c7000.f18815, interfaceC5087Arr[0]);
                ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((InterfaceC4465) it.next()).mo8960());
                }
                return AbstractC8186.m13666("package view scope for " + c46862 + " in " + c69843.getName(), AbstractC4343.m8821(arrayList2, new C6976(c69843, c46862)));
        }
    }
}
