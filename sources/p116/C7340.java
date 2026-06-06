package p116;

import androidx.appcompat.app.C0108;
import androidx.collection.AbstractC0290;
import androidx.collection.C0236;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7340 implements InterfaceC7341 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C0236 f19574;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C0236 f19575;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6554 f19576;

    public C7340(Map map, InterfaceC6554 interfaceC6554) {
        C0236 c0236;
        this.f19576 = interfaceC6554;
        if (map == null || map.isEmpty()) {
            c0236 = null;
        } else {
            c0236 = new C0236(map.size());
            for (Map.Entry entry : map.entrySet()) {
                c0236.m754(entry.getKey(), entry.getValue());
            }
        }
        this.f19574 = c0236;
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC7334 mo1471(String str, InterfaceC6539 interfaceC6539) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!AbstractC3056.m6673(str.charAt(i))) {
                C0236 c0236 = this.f19575;
                if (c0236 == null) {
                    long[] jArr = AbstractC0290.f1007;
                    c0236 = new C0236();
                    this.f19575 = c0236;
                }
                Object objM756 = c0236.m756(str);
                if (objM756 == null) {
                    objM756 = new ArrayList();
                    c0236.m754(str, objM756);
                }
                ((List) objM756).add(interfaceC6539);
                return new C0108(c0236, str, interfaceC6539, 26);
            }
        }
        C5880.m11230("Registered key is empty or blank");
        return null;
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Object mo1473(String str) {
        C0236 c0236 = this.f19574;
        List list = c0236 != null ? (List) c0236.m757(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && c0236 != null) {
            List listSubList = list.subList(1, list.size());
            int iM748 = c0236.m748(str);
            if (iM748 < 0) {
                iM748 = ~iM748;
            }
            Object[] objArr = c0236.f879;
            Object obj = objArr[iM748];
            c0236.f880[iM748] = str;
            objArr[iM748] = listSubList;
        }
        return list.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map mo1474() {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p116.C7340.mo1474():java.util.Map");
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo1475(Object obj) {
        return ((Boolean) this.f19576.invoke(obj)).booleanValue();
    }
}
