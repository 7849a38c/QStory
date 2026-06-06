package p232;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p222.AbstractC7984;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8058 implements InterfaceC8057 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C8060 f22242;

    public C8058(C8060 c8060) {
        this.f22242 = c8060;
    }

    @Override // p232.InterfaceC8057
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6746(boolean z) {
        ArrayList arrayList;
        AbstractC7984.m13433();
        synchronized (this.f22242) {
            arrayList = new ArrayList((HashSet) this.f22242.f22244);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC8057) it.next()).mo6746(z);
        }
    }
}
