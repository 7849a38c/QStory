package androidx.lifecycle;

import java.util.Iterator;
import p139.C7528;

/* JADX INFO: renamed from: androidx.lifecycle.飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2425 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7528 f7070 = new C7528();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m4512() {
        C7528 c7528 = this.f7070;
        if (c7528 != null && !c7528.f20415) {
            c7528.f20415 = true;
            synchronized (c7528.f20418) {
                try {
                    Iterator it = c7528.f20417.values().iterator();
                    while (it.hasNext()) {
                        C7528.m12728((AutoCloseable) it.next());
                    }
                    Iterator it2 = c7528.f20416.iterator();
                    while (it2.hasNext()) {
                        C7528.m12728((AutoCloseable) it2.next());
                    }
                    c7528.f20416.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mo3475();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public void mo3475() {
    }
}
