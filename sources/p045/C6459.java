package p045;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4455;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4461;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import p033.AbstractC6321;
import p046.C6478;
import p046.InterfaceC6477;
import p079.AbstractC6973;
import p079.AbstractC6998;
import p079.AbstractC7005;
import p079.C6975;
import p079.C6977;
import p079.C6999;
import p104.AbstractC7287;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲楪苏.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6459 extends C6977 {
    public C6459(InterfaceC4498 interfaceC4498, C6459 c6459, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z) {
        super(interfaceC4498, c6459, C6478.f17771, AbstractC7287.f19415, callableMemberDescriptor$Kind, InterfaceC4461.f13087);
        this.f18775 = true;
        this.f18779 = z;
        this.f18770 = false;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4486
    public final boolean isExternal() {
        return false;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483
    public final boolean isInline() {
        return false;
    }

    @Override // p079.AbstractC6998, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final boolean mo9049() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p079.AbstractC6998
    /* JADX INFO: renamed from: 飘花落叶言子哲苏世楪兰, reason: contains not printable characters */
    public final AbstractC6998 mo11948(C6999 c6999) throws Exception {
        C4690 c4690;
        C6459 c6459 = (C6459) super.mo11948(c6999);
        if (c6459 == null) {
            return null;
        }
        List listMo9045 = c6459.mo9045();
        listMo9045.getClass();
        if (listMo9045.isEmpty()) {
            return c6459;
        }
        Iterator it = listMo9045.iterator();
        while (it.hasNext()) {
            AbstractC4881 type = ((AbstractC6973) ((InterfaceC4455) it.next())).getType();
            type.getClass();
            if (AbstractC6321.m11867(type) != null) {
                List listMo90452 = c6459.mo9045();
                listMo90452.getClass();
                ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listMo90452, 10));
                Iterator it2 = listMo90452.iterator();
                while (it2.hasNext()) {
                    AbstractC4881 type2 = ((AbstractC6973) ((InterfaceC4455) it2.next())).getType();
                    type2.getClass();
                    arrayList.add(AbstractC6321.m11867(type2));
                }
                int size = c6459.mo9045().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List listMo90453 = c6459.mo9045();
                    listMo90453.getClass();
                    ArrayList<Pair> arrayListM8797 = AbstractC4343.m8797(arrayList, listMo90453);
                    if (arrayListM8797.isEmpty()) {
                        return c6459;
                    }
                    for (Pair pair : arrayListM8797) {
                        if (!AbstractC4394.m8917((C4690) pair.component1(), ((AbstractC7005) ((InterfaceC4455) pair.component2())).getName())) {
                        }
                    }
                    return c6459;
                }
                List<InterfaceC4455> listMo90454 = c6459.mo9045();
                listMo90454.getClass();
                ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(listMo90454, 10));
                for (InterfaceC4455 interfaceC4455 : listMo90454) {
                    C4690 name = ((AbstractC7005) interfaceC4455).getName();
                    name.getClass();
                    int i = ((C6975) interfaceC4455).f18678;
                    int i2 = i - size;
                    if (i2 >= 0 && (c4690 = (C4690) arrayList.get(i2)) != null) {
                        name = c4690;
                    }
                    arrayList2.add(interfaceC4455.mo9008(c6459, name, i));
                }
                C6999 c6999M12310 = c6459.m12310(C4918.f14244);
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((C4690) it3.next()) == null) {
                            break;
                        }
                    }
                    z = false;
                }
                c6999M12310.f18791 = Boolean.valueOf(z);
                c6999M12310.f18810 = arrayList2;
                c6999M12310.f18805 = c6459.mo9012();
                AbstractC6998 abstractC6998Mo11948 = super.mo11948(c6999M12310);
                abstractC6998Mo11948.getClass();
                return abstractC6998Mo11948;
            }
        }
        return c6459;
    }

    @Override // p079.C6977, p079.AbstractC6998
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世 */
    public final AbstractC6998 mo9154(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC4498 interfaceC4498, InterfaceC4483 interfaceC4483, InterfaceC4461 interfaceC4461, C4690 c4690, InterfaceC6477 interfaceC6477) {
        interfaceC4498.getClass();
        callableMemberDescriptor$Kind.getClass();
        interfaceC6477.getClass();
        return new C6459(interfaceC4498, (C6459) interfaceC4483, callableMemberDescriptor$Kind, this.f18779);
    }
}
