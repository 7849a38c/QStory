package p232;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p222.AbstractC7984;
import p225.InterfaceC7994;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8061 implements InterfaceC8068 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Set f22248 = Collections.newSetFromMap(new WeakHashMap());

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo6730() {
        Iterator it = AbstractC7984.m13434(this.f22248).iterator();
        while (it.hasNext()) {
            ((InterfaceC7994) it.next()).mo6730();
        }
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6732() {
        Iterator it = AbstractC7984.m13434(this.f22248).iterator();
        while (it.hasNext()) {
            ((InterfaceC7994) it.next()).mo6732();
        }
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo6734() {
        Iterator it = AbstractC7984.m13434(this.f22248).iterator();
        while (it.hasNext()) {
            ((InterfaceC7994) it.next()).mo6734();
        }
    }
}
