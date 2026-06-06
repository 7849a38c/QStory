package p292;

import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8557 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f23867;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f23868;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f23869;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23870;

    public C8557(C8563 c8563, int i, int i2, int i3) {
        this.f23870 = c8563;
        this.f23868 = i;
        this.f23869 = i2;
        this.f23867 = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8557 c8557 = (C8557) obj;
        int i = c8557.f23869;
        int i2 = this.f23869;
        return i2 != i ? C8672.m14365(i2, i) : C8672.m14365(this.f23867, c8557.f23867);
    }

    public final String toString() {
        int i = this.f23867;
        int i2 = this.f23869;
        int i3 = this.f23868;
        C8563 c8563 = this.f23870;
        if (c8563 == null) {
            return i3 + " " + i2 + " " + i;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c8563.f23894.m14116(i3));
        sb.append(": ");
        sb.append((String) c8563.f23892.get(i2));
        sb.append(" ");
        sb.append(i == 0 ? C8553.f23855 : c8563.m14112(i).m14101());
        return sb.toString();
    }
}
