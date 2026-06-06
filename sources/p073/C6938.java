package p073;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4344;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6938 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6938 f18521;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f18522;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f18523;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6931 f18524;

    public C6938(C6931 c6931, List list, String str) {
        list.getClass();
        this.f18524 = c6931;
        this.f18523 = list;
        this.f18522 = str;
        C6938 c6938 = null;
        if (str != null) {
            C6931 c6931M12204 = c6931 != null ? c6931.m12204() : null;
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6931 c69312 = (C6931) it.next();
                arrayList.add(c69312 != null ? c69312.m12204() : null);
            }
            c6938 = new C6938(c6931M12204, arrayList, null);
        }
        this.f18521 = c6938;
    }
}
