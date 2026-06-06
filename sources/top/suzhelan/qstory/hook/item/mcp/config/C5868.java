package top.suzhelan.qstory.hook.item.mcp.config;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlinx.coroutines.AbstractC5398;
import p007.AbstractC6133;
import p024.AbstractC6287;
import p325.InterfaceC8758;
import p329.C8786;
import p391.C9111;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.mcp.config.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5868 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m11209(ArrayList arrayList) {
        AbstractC3056.m6668(-3540451052012981939L);
        HashSet hashSet = new HashSet();
        ArrayList<C5867> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((C5867) obj).f16038)) {
                arrayList2.add(obj);
            }
        }
        C9111 c9111 = C5866.f16028;
        String strM6668 = AbstractC3056.m6668(-3540601659336183475L);
        ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C5867) it.next()).f16038);
        }
        c9111.m14638(arrayList3, strM6668);
        for (C5867 c5867 : arrayList2) {
            C5866.f16028.m14638(Boolean.valueOf(c5867.f16035), AbstractC3056.m6668(-3540601594911674035L) + c5867.f16038);
        }
        ArrayList arrayList4 = C5866.f16026;
        ArrayList arrayList5 = new ArrayList(AbstractC4344.m8832(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((InterfaceC8758) it2.next()).getId());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            String str = (String) obj2;
            if (!arrayList2.isEmpty()) {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    if (AbstractC4394.m8917(((C5867) it3.next()).f16038, str)) {
                        break;
                    }
                }
            }
            arrayList6.add(obj2);
        }
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            C5866.f16028.m14638(Boolean.TRUE, AbstractC6133.m11557(-3540601594911674035L, new StringBuilder(), (String) it4.next()));
        }
        AbstractC5398.m10473(C5866.f16025, null, null, new McpServerManager$Companion$saveToolConfig$6(null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static void m11210(C5868 c5868) {
        c5868.getClass();
        AbstractC5398.m10473(C5866.f16025, null, null, new McpServerManager$Companion$run$1(9000, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m11211(C5868 c5868) {
        c5868.getClass();
        AbstractC5398.m10473(C5866.f16025, null, null, new McpServerManager$Companion$refreshServerForCurrentProcess$1(9000, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static boolean m11212(String str) {
        C9111 c9111 = C5866.f16028;
        String str2 = AbstractC3056.m6668(-3540601594911674035L) + str;
        c9111.getClass();
        return c9111.f25480.getBoolean(str2, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static ArrayList m11213() {
        ArrayList arrayListM14641 = C5866.f16028.m14641(String.class, AbstractC3056.m6668(-3540601659336183475L));
        ArrayList arrayList = C5866.f16026;
        int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(arrayList, 10));
        if (iM8779 < 16) {
            iM8779 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779);
        for (Object obj : arrayList) {
            linkedHashMap.put(((InterfaceC8758) obj).getId(), obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListM14641.iterator();
        while (it.hasNext()) {
            InterfaceC8758 interfaceC8758 = (InterfaceC8758) linkedHashMap.get((String) it.next());
            if (interfaceC8758 != null) {
                arrayList2.add(interfaceC8758);
            }
        }
        for (InterfaceC8758 interfaceC87582 : C5866.f16026) {
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC4394.m8917(((InterfaceC8758) it2.next()).getId(), interfaceC87582.getId())) {
                        break;
                    }
                }
            }
            arrayList2.add(interfaceC87582);
        }
        if (!arrayListM14641.isEmpty() && arrayList2.size() == AbstractC4343.m8804(AbstractC4343.m8801(arrayListM14641)).size()) {
            return arrayList2;
        }
        C9111 c9111 = C5866.f16028;
        String strM6668 = AbstractC3056.m6668(-3540601659336183475L);
        ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((InterfaceC8758) it3.next()).getId());
        }
        c9111.m14638(arrayList3, strM6668);
        return arrayList2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean m11214(C5868 c5868) {
        c5868.getClass();
        Object obj = AbstractC6287.f17373.get(C8786.class);
        C8786 c8786 = obj instanceof C8786 ? (C8786) obj : null;
        return c8786 != null && c8786.f17374.booleanValue();
    }
}
