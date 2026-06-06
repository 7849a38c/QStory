package p209;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7921 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f21950;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f21951;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7921 f21949 = new C7921(2, false);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7921 f21948 = new C7921(1, true);

    public C7921(int i, boolean z) {
        this.f21951 = i;
        this.f21950 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7921)) {
            return false;
        }
        C7921 c7921 = (C7921) obj;
        return this.f21951 == c7921.f21951 && this.f21950 == c7921.f21950;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21950) + (Integer.hashCode(this.f21951) * 31);
    }

    public final String toString() {
        return equals(f21949) ? "TextMotion.Static" : equals(f21948) ? "TextMotion.Animated" : "Invalid";
    }
}
