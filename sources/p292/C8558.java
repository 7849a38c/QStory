package p292;

import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8558 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f23871;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f23872;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f23873;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23874;

    public C8558(C8563 c8563, int i, int i2, int i3) {
        this.f23874 = c8563;
        this.f23872 = i;
        this.f23873 = i2;
        this.f23871 = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8558 c8558 = (C8558) obj;
        int i = c8558.f23872;
        int i2 = this.f23872;
        if (i2 != i) {
            return C8672.m14365(i2, i);
        }
        int i3 = c8558.f23871;
        int i4 = this.f23871;
        return i4 != i3 ? C8672.m14365(i4, i3) : C8672.m14365(this.f23873, c8558.f23873);
    }

    public final String toString() {
        int i = this.f23871;
        int i2 = this.f23873;
        C8563 c8563 = this.f23874;
        if (c8563 != null) {
            return ((String) c8563.f23892.get(i2)) + "." + ((String) c8563.f23894.get(i));
        }
        return this.f23872 + " " + i2 + " " + i;
    }
}
