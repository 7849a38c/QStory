package p292;

import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8556 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f23863;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f23864;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f23865;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23866;

    public C8556(C8563 c8563, int i, int i2, int i3) {
        this.f23866 = c8563;
        this.f23864 = i;
        this.f23865 = i2;
        this.f23863 = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8556 c8556 = (C8556) obj;
        int i = c8556.f23864;
        int i2 = this.f23864;
        if (i2 != i) {
            return C8672.m14365(i2, i);
        }
        int i3 = c8556.f23863;
        int i4 = this.f23863;
        return i4 != i3 ? C8672.m14365(i4, i3) : C8672.m14365(this.f23865, c8556.f23865);
    }

    public final String toString() {
        int i = this.f23863;
        int i2 = this.f23865;
        int i3 = this.f23864;
        C8563 c8563 = this.f23866;
        if (c8563 == null) {
            return i3 + " " + i2 + " " + i;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((String) c8563.f23892.get(i3));
        sb.append(".");
        sb.append(c8563.f23894.m14116(i));
        int i4 = ((C8557) c8563.f23899.get(i2)).f23867;
        sb.append(i4 == 0 ? C8553.f23855 : c8563.m14112(i4).m14101());
        return sb.toString();
    }
}
