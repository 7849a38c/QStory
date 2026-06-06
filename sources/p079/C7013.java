package p079;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4490;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4474;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7013 implements InterfaceC4474 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18858;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18859;

    public C7013(List list, String str) {
        list.getClass();
        this.f18859 = list;
        this.f18858 = str;
        list.size();
        AbstractC4343.m8800(list).size();
    }

    public final String toString() {
        return this.f18858;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo8962(C4686 c4686) {
        c4686.getClass();
        List list = this.f18859;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC4490.m9091((InterfaceC4474) it.next(), c4686)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4474
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo8963(C4686 c4686, ArrayList arrayList) {
        c4686.getClass();
        for (InterfaceC4474 interfaceC4474 : this.f18859) {
            interfaceC4474.getClass();
            c4686.getClass();
            interfaceC4474.mo8963(c4686, arrayList);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4474
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Collection mo8964(C4686 c4686, InterfaceC6554 interfaceC6554) {
        c4686.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = this.f18859.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC4474) it.next()).mo8964(c4686, interfaceC6554));
        }
        return hashSet;
    }
}
