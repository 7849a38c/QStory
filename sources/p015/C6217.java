package p015;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;
import p005.C6098;
import p005.InterfaceC6117;
import p017.AbstractC6235;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6217 extends AbstractC6203 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6214 f17105;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f17106;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f17107;

    static {
        Regex regex = C6214.f17097;
        f17105 = AbstractC8186.m13678("application/x-www-form-urlencoded");
    }

    public C6217(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.getClass();
        arrayList2.getClass();
        this.f17107 = AbstractC6235.m11711(arrayList);
        this.f17106 = AbstractC6235.m11711(arrayList2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long m11659(InterfaceC6117 interfaceC6117, boolean z) throws EOFException {
        C6098 c6098Mo11482;
        if (z) {
            c6098Mo11482 = new C6098();
        } else {
            interfaceC6117.getClass();
            c6098Mo11482 = interfaceC6117.mo11482();
        }
        List list = this.f17107;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                c6098Mo11482.m11474(38);
            }
            c6098Mo11482.m11498((String) list.get(i));
            c6098Mo11482.m11474(61);
            c6098Mo11482.m11498((String) this.f17106.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = c6098Mo11482.f16656;
        c6098Mo11482.m11481();
        return j;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11094(InterfaceC6117 interfaceC6117) throws EOFException {
        m11659(interfaceC6117, false);
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6214 mo11095() {
        return f17105;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11096() {
        return m11659(null, true);
    }
}
