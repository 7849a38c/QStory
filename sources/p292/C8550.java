package p292;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8550 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final byte f23819;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C8555 f23820;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23821;

    public C8550(C8563 c8563, byte b, C8555 c8555) {
        this.f23821 = c8563;
        this.f23819 = b;
        this.f23820 = c8555;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f23820.compareTo(((C8550) obj).f23820);
    }

    public final String toString() {
        C8555 c8555 = this.f23820;
        C8563 c8563 = this.f23821;
        byte b = this.f23819;
        if (c8563 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append((int) b);
            sb.append(" ");
            C8554 c8554 = new C8554(c8555, 29);
            c8554.m14094();
            sb.append(c8554.f23859);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) b);
        sb2.append(" ");
        C8565 c8565 = c8563.f23892;
        C8554 c85542 = new C8554(c8555, 29);
        c85542.m14094();
        sb2.append((String) c8565.get(c85542.f23859));
        return sb2.toString();
    }
}
