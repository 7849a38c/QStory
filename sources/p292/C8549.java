package p292;

import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8549 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f23817;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23818;

    public C8549(C8563 c8563, int i) {
        this.f23818 = c8563;
        this.f23817 = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return C8672.m14365(this.f23817, ((C8549) obj).f23817);
    }

    public final String toString() {
        int i = this.f23817;
        C8563 c8563 = this.f23818;
        return c8563 == null ? String.valueOf(i) : ((C8557) c8563.f23899.get(i)).toString();
    }
}
