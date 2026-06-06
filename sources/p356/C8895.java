package p356;

import androidx.compose.foundation.lazy.C0755;
import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import p217.AbstractC7960;
import p217.AbstractC7964;
import p355.C8890;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8895 extends AbstractC7960 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C0755 f25065;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final LinkedHashMap f25066 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public List f25067 = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public Map f25063 = AbstractC4338.m8781();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final LinkedHashMap f25062 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public String f25064 = AbstractC3056.m6668(-3540498958078201523L);

    public C8895() {
        this.f22039.put(1, new C8896(this, 0));
        this.f22039.put(2, new C8896(this, 1));
        this.f22040 = new C8890(1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14525() {
        List list;
        ArrayList arrayList = new ArrayList();
        if (this.f25064.length() == 0) {
            list = this.f25067;
        } else {
            String strM4563 = AbstractC2442.m4563(this.f25064, Locale.ROOT, -3540423362358824627L);
            List list2 = this.f25067;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                NewFriendInfo newFriendInfo = (NewFriendInfo) obj;
                String str = newFriendInfo.nickname;
                AbstractC3056.m6668(-3540398515973017267L);
                str.getClass();
                Locale locale = Locale.ROOT;
                if (!AbstractC5143.m10171(AbstractC2442.m4563(str, locale, -3540423362358824627L), strM4563, false)) {
                    String str2 = newFriendInfo.uin;
                    AbstractC3056.m6668(-3540525234688118451L);
                    str2.getClass();
                    if (!AbstractC5143.m10171(str2, this.f25064, false)) {
                        String str3 = newFriendInfo.remark;
                        AbstractC3056.m6668(-3540665211967262387L);
                        str3.getClass();
                        String lowerCase = str3.toLowerCase(locale);
                        AbstractC3056.m6668(-3540423362358824627L);
                        lowerCase.getClass();
                        if (AbstractC5143.m10171(lowerCase, strM4563, false)) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            list = arrayList2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            Integer numValueOf = Integer.valueOf(((NewFriendInfo) obj2).categoryId);
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        Iterator it = AbstractC4343.m8814(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List list3 = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (list3 != null && !list3.isEmpty()) {
                String str4 = (String) this.f25063.get(Integer.valueOf(iIntValue));
                if (str4 == null) {
                    str4 = AbstractC3056.m6668(-3540798244284288691L) + iIntValue;
                }
                boolean zM8917 = AbstractC4394.m8917(this.f25062.get(Integer.valueOf(iIntValue)), Boolean.FALSE);
                arrayList.add(new C8893(str4, iIntValue, list3.size(), !zM8917));
                if (!zM8917) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new C8894((NewFriendInfo) it2.next()));
                    }
                }
            }
        }
        AbstractC7964.m13418(this, arrayList);
    }
}
