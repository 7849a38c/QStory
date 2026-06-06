package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import androidx.appcompat.app.C0108;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4474;
import p035.C6335;
import p049.AbstractC6522;
import p052.InterfaceC6539;
import p079.C6984;
import p079.C7013;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C4420 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6984 f13023;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f13024;

    public /* synthetic */ C4420(C6984 c6984, int i) {
        this.f13024 = i;
        this.f13023 = c6984;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f13024;
        C6984 c6984 = this.f13023;
        switch (i) {
            case 0:
                return new C4424(c6984);
            case 1:
                return c6984.mo9072(AbstractC6522.f17857).f18818;
            default:
                C0108 c0108 = c6984.f18707;
                if (c0108 == null) {
                    String str = c6984.getName().f13701;
                    str.getClass();
                    C6335.m11891(str, "Dependencies of module ", " were not set before querying module content");
                    return null;
                }
                List list = (List) c0108.f319;
                c6984.m12279();
                list.contains(c6984);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C6984) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC4474 interfaceC4474 = ((C6984) it2.next()).f18704;
                    interfaceC4474.getClass();
                    arrayList.add(interfaceC4474);
                }
                return new C7013(arrayList, "CompositeProvider@ModuleDescriptor for " + c6984.getName());
        }
    }
}
