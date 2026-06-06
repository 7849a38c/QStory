package p356;

import androidx.compose.foundation.lazy.C0755;
import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import p217.AbstractC7960;
import p217.AbstractC7964;
import p355.C8890;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8904 extends AbstractC7960 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public C0755 f25088;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final LinkedHashMap f25089 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public List f25090 = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final LinkedHashMap f25087 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public String f25086 = AbstractC3056.m6668(-3540498958078201523L);

    public C8904() {
        this.f22039.put(1, new C8903(this, 0));
        this.f22039.put(2, new C8903(this, 1));
        this.f22040 = new C8890(2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14526() {
        List list;
        ArrayList arrayList = new ArrayList();
        if (this.f25086.length() == 0) {
            list = this.f25090;
        } else {
            String strM4563 = AbstractC2442.m4563(this.f25086, Locale.ROOT, -3540423362358824627L);
            List list2 = this.f25090;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                C8898 c8898 = (C8898) obj;
                String str = c8898.f25075.GroupName;
                AbstractC3056.m6668(-3540798532047097523L);
                str.getClass();
                if (!AbstractC5143.m10171(AbstractC2442.m4563(str, Locale.ROOT, -3540423362358824627L), strM4563, false)) {
                    String str2 = c8898.f25075.GroupUin;
                    AbstractC3056.m6668(-3540653160289029811L);
                    str2.getClass();
                    if (AbstractC5143.m10171(str2, this.f25086, false)) {
                    }
                }
                arrayList2.add(obj);
            }
            list = arrayList2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C8898 c88982 = (C8898) next;
            if (c88982.f25074) {
                i = 0;
            } else if (!c88982.f25075.IsOwnerOrAdmin) {
                i = 2;
            }
            Integer numValueOf = Integer.valueOf(i);
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(next);
        }
        Iterator it2 = AbstractC4343.m8814(linkedHashMap.keySet()).iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            List list3 = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (list3 != null && !list3.isEmpty()) {
                String strM6668 = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? AbstractC3056.m6668(-3540798948658925235L) : AbstractC3056.m6668(-3540798957248859827L) : AbstractC3056.m6668(-3540799000198532787L) : AbstractC3056.m6668(-3540799008788467379L);
                boolean zM8917 = AbstractC4394.m8917(this.f25087.get(Integer.valueOf(iIntValue)), Boolean.FALSE);
                arrayList.add(new C8899(strM6668, iIntValue, list3.size(), !zM8917));
                if (!zM8917) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add((C8898) it3.next());
                    }
                }
            }
        }
        AbstractC7964.m13418(this, arrayList);
    }
}
