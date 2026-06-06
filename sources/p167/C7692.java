package p167;

import android.util.SparseArray;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7692 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C7694 f20883;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SparseArray f20884;

    public C7692(int i) {
        this.f20884 = new SparseArray(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12951(C7694 c7694, int i, int i2) {
        int iM12953 = c7694.m12953(i);
        SparseArray sparseArray = this.f20884;
        C7692 c7692 = sparseArray == null ? null : (C7692) sparseArray.get(iM12953);
        if (c7692 == null) {
            c7692 = new C7692(1);
            sparseArray.put(c7694.m12953(i), c7692);
        }
        if (i2 > i) {
            c7692.m12951(c7694, i + 1, i2);
        } else {
            c7692.f20883 = c7694;
        }
    }
}
