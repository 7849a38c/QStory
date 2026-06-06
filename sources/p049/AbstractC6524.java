package p049;

import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4414;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.storage.C4839;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.types.C4910;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p079.C6978;
import p079.C6983;
import p079.C7014;
import p098.C7236;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世子兰苏哲楪.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6524 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6983 f17918;

    static {
        C7236 c7236 = C7236.f19295;
        C4414 c4414 = new C4414(C7236.f19294, AbstractC6522.f17841, 1);
        ClassKind classKind = ClassKind.INTERFACE;
        C4690 c4690M9328 = AbstractC6522.f17854.f13692.m9328();
        C4839 c4839 = C4844.f14119;
        C6983 c6983 = new C6983(c4414, classKind, c4690M9328, c4839);
        Modality modality = Modality.ABSTRACT;
        if (modality == null) {
            C6983.m12278(6);
            throw null;
        }
        c6983.f18697 = modality;
        C4489 c4489 = AbstractC4488.f13112;
        if (c4489 == null) {
            C6983.m12278(9);
            throw null;
        }
        c6983.f18698 = c4489;
        List listM13659 = AbstractC8186.m13659(C6978.m12272(c6983, Variance.IN_VARIANCE, C4690.m9340("T"), 0, c4839));
        if (c6983.f18695 != null) {
            C4210.m8615(c6983.getName(), "Type parameters are already set for ");
            return;
        }
        ArrayList arrayList = new ArrayList(listM13659);
        c6983.f18695 = arrayList;
        c6983.f18696 = new C4910(c6983, arrayList, c6983.f18694, c6983.f18693);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C6983.m12278(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C7014) ((InterfaceC4483) it.next())).f18789 = c6983.mo9035();
        }
        f17918 = c6983;
    }
}
