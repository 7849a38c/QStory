package p236;

import io.ktor.util.AbstractC4216;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.sequences.InterfaceC5126;
import kotlin.text.AbstractC5131;
import kotlin.text.AbstractC5143;
import p088.C7163;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8117 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC5183 f22419 = AbstractC5186.m10210(new C7163(11));

    static {
        AbstractC5186.m10210(new C7163(12));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8120 m13545(List list) {
        list.getClass();
        C8120 c8120 = (C8120) AbstractC4343.m8830(list);
        if (c8120 == null) {
            c8120 = AbstractC8104.f22395;
        }
        if (c8120.m13548(AbstractC8101.f22391)) {
            if (AbstractC5061.m10050(c8120) == null) {
                return AbstractC5061.m10013(c8120, AbstractC5131.f14688);
            }
        } else if (c8120.m13548(AbstractC8103.f22393)) {
            if (AbstractC5061.m10050(c8120) == null) {
                return AbstractC5061.m10013(c8120, AbstractC5131.f14688);
            }
        } else if (c8120.m13548(AbstractC8104.f22399) && ((c8120.m13548(AbstractC8104.f22398) || c8120.m13548(AbstractC8104.f22396) || c8120.m13548(AbstractC8104.f22394) || c8120.m13548(AbstractC8104.f22401) || c8120.m13548(AbstractC8104.f22400)) && AbstractC5061.m10050(c8120) == null)) {
            return AbstractC5061.m10013(c8120, AbstractC5131.f14688);
        }
        return c8120;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final LinkedHashMap m13546(InterfaceC5126 interfaceC5126) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : interfaceC5126) {
            Object first = ((Pair) obj).getFirst();
            Object arrayList = linkedHashMap.get(first);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(first, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC4338.m8779(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Pair) it.next()).getSecond());
            }
            linkedHashMap2.put(key, arrayList2);
        }
        return linkedHashMap2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final List m13547(String str) {
        C8120 c8120 = C8120.f22424;
        for (String strM8641 = AbstractC4216.m8641(AbstractC5143.m10160(str, ".")); strM8641.length() > 0; strM8641 = AbstractC5143.m10139(strM8641, ".", "")) {
            List list = (List) ((Map) f22419.getValue()).get(strM8641);
            if (list != null) {
                return list;
            }
        }
        return EmptyList.INSTANCE;
    }
}
