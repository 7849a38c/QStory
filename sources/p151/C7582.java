package p151;

import java.util.ArrayList;
import java.util.List;
import p164.C7660;

/* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7582 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean f20559;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f20560;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C7660 f20561;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C7660 f20562;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7580 f20563;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f20564 = new ArrayList();

    public C7582(C7580 c7580, ArrayList arrayList) {
        C7660 c7660 = C7660.f20809;
        this.f20562 = c7660;
        this.f20561 = c7660;
        m12776(arrayList, false);
        m12776(arrayList, true);
        ArrayList arrayList2 = c7580.f20555;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            C7660 c76602 = c7580.f20554;
            C7660 c76603 = c7580.f20553;
            this.f20562 = c76602;
            this.f20561 = c76603;
            m12774();
            m12775(c7580.f20552);
        }
        this.f20563 = c7580;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12774() {
        ArrayList arrayList = this.f20564;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        AbstractC7584 abstractC7584 = (AbstractC7584) arrayList.get(size);
        C7660 c7660 = this.f20562;
        C7660 c76602 = this.f20561;
        abstractC7584.f20575 = c7660;
        abstractC7584.f20574 = c76602;
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12775(int i) {
        ArrayList arrayList = this.f20564;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC7584 abstractC7584 = (AbstractC7584) arrayList.get(size);
            if (!abstractC7584.f20572 && abstractC7584.f20571 != i) {
                abstractC7584.f20571 = i;
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12776(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC7584 abstractC7584 = (AbstractC7584) list.get(i);
            abstractC7584.getClass();
            if (true == z) {
                C7582 c7582 = abstractC7584.f20573;
                if (c7582 != null) {
                    throw new IllegalStateException(abstractC7584 + " (" + (i + 1) + "/" + size + ") is already controlled by " + c7582 + " but is still added to " + this);
                }
                abstractC7584.f20573 = this;
                this.f20564.add(abstractC7584);
            }
        }
    }
}
